package org.telegram.ui;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public class FiltersSetupActivity extends org.telegram.ui.ActionBar.e implements ov7 {
    public cv a;
    public il4 b;
    public z06 c;
    public UndoView d;
    public boolean e;
    public boolean f;
    public final ArrayList h;
    public final ArrayList n;
    public int r;
    public int s;
    private int showTagsRow;
    public int w;
    public int x;
    public boolean y;

    public FiltersSetupActivity() {
        super(null);
        this.h = new ArrayList();
        this.n = new ArrayList();
        this.s = -1;
        this.w = -1;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(eyb.e7));
        hashSet.add(Integer.valueOf(eyb.H6));
        hashSet.add(Integer.valueOf(eyb.i6));
        hashSet.add(Integer.valueOf(eyb.Di));
        hashSet.add(Integer.valueOf(eyb.t6));
        hashSet.add(Integer.valueOf(eyb.A6));
        hashSet.add(Integer.valueOf(eyb.F6));
        hashSet.add(Integer.valueOf(eyb.X6));
        hashSet.add(Integer.valueOf(eyb.c6));
        hashSet.add(Integer.valueOf(eyb.n8));
        hashSet.add(Integer.valueOf(eyb.u8));
        hashSet.add(Integer.valueOf(eyb.p8));
        hashSet.add(Integer.valueOf(eyb.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(ii6.M0(2131750650, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ui2(this, (byte) 18));
        gr5 gr5Var = this.parentLayout;
        if (gr5Var != null && ((ActionBarLayout) gr5Var).U0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        cv cvVar = new cv((byte) 22, context, (Object) this);
        this.a = cvVar;
        cvVar.y1();
        this.a.setClipChildren(false);
        ve3 ve3Var = new ve3();
        ve3Var.n(350L);
        ve3Var.o(f73.h);
        ve3Var.C = false;
        ve3Var.m = false;
        this.a.setItemAnimator(ve3Var);
        this.a.setSectionsDrawBackground(true);
        ((ve3) this.a.getItemAnimator()).C = false;
        this.a.setLayoutManager(new ob6(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        z06 z06Var = new z06(new fk4(this));
        this.c = z06Var;
        z06Var.h(this.a);
        frameLayout.addView(this.a, j3f.c(-1.0f, -1));
        cv cvVar2 = this.a;
        il4 il4Var = new il4(this, context);
        this.b = il4Var;
        cvVar2.setAdapter(il4Var);
        this.a.setOnItemClickListener(new v64(this, context, (byte) 2));
        if (this.f) {
            h0(false);
            this.f = false;
            this.a.A0(this.b.b() - 1);
            bm.g3(new cl4(this, b), 200L);
        }
        return this.fragmentView;
    }

    public final void d0(gr5 gr5Var) {
        int size = getMessagesController().T0().size();
        if ((size - 1 >= getMessagesController().n4.i1.f() && !getUserConfig().p()) || size >= getMessagesController().n4.j1.f()) {
            showDialog(new cb6(3, this.currentAccount, null, getParentActivity(), this));
        } else if (gr5Var != null) {
            ((ActionBarLayout) gr5Var).R(new nj4(null, null));
        }
    }

    @Override // ov7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == sv7.P2) {
            h0(true);
        } else if (i == sv7.T2) {
            h0(true);
        }
    }

    public final UndoView e0() {
        if (getParentActivity() == null) {
            return null;
        }
        if (this.d == null) {
            FrameLayout frameLayout = (FrameLayout) this.fragmentView;
            UndoView undoView = new UndoView(getParentActivity());
            this.d = undoView;
            frameLayout.addView(undoView, j3f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
            this.d.setTranslationY(-getBottomInset());
        }
        return this.d;
    }

    public final void f0(Context context, View view, int i) {
        gl4 gl4Var;
        if (i >= 0) {
            ArrayList arrayList = this.n;
            if (i >= arrayList.size() || (gl4Var = (gl4) arrayList.get(i)) == null) {
                return;
            }
            int i2 = gl4Var.a;
            byte b = 4;
            if (i2 != 6) {
                if (i2 != 2) {
                    if (i2 == 4) {
                        d0(getParentLayout());
                        return;
                    }
                    return;
                }
                ri7 ri7Var = gl4Var.d;
                if (ri7Var == null || ri7Var.d()) {
                    return;
                }
                if (ri7Var.p) {
                    showDialog(new cb6(3, this.currentAccount, null, context, this));
                    return;
                } else {
                    presentFragment(new nj4(ri7Var, null));
                    return;
                }
            }
            if (!getUserConfig().p()) {
                showDialog(new st8((org.telegram.ui.ActionBar.e) this, 35, true));
                return;
            }
            TLRPC.TL_messages_toggleDialogFilterTags tL_messages_toggleDialogFilterTags = new TLRPC.TL_messages_toggleDialogFilterTags();
            tL_messages_toggleDialogFilterTags.enabled = !getMessagesController().o4;
            mj7 messagesController = getMessagesController();
            boolean z = tL_messages_toggleDialogFilterTags.enabled;
            SharedPreferences.Editor edit = messagesController.a4.edit();
            messagesController.o4 = z;
            edit.putBoolean("folderTags", z).apply();
            getConnectionsManager().sendRequest(tL_messages_toggleDialogFilterTags, new oz3(this, tL_messages_toggleDialogFilterTags, b));
            ((cvb) view).setChecked(getMessagesController().o4);
            il4 il4Var = this.b;
            int i3 = this.s;
            il4Var.m(i3, this.w - i3);
        }
    }

    public final void g0(cl4 cl4Var) {
        if (!this.e) {
            if (cl4Var != null) {
                cl4Var.run();
                return;
            }
            return;
        }
        int i = 0;
        this.e = false;
        getNotificationCenter().k(sv7.P2, new Object[0]);
        getMessagesStorage().C1();
        TLRPC.TL_messages_updateDialogFiltersOrder tL_messages_updateDialogFiltersOrder = new TLRPC.TL_messages_updateDialogFiltersOrder();
        ArrayList T0 = getMessagesController().T0();
        int size = T0.size();
        while (i < size) {
            ri7 ri7Var = (ri7) T0.get(i);
            i = jo4.g(ri7Var.a, i, 1, tL_messages_updateDialogFiltersOrder.order);
        }
        getConnectionsManager().sendRequest(tL_messages_updateDialogFiltersOrder, new tf(cl4Var, (byte) 28));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final eg9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new izb(this.a, 16, new Class[]{wl5.class, kl4.class, jl4.class}, (Paint) null, (Drawable[]) null, (hzb) null, eyb.X5));
        arrayList.add(new izb(this.a, 196608, new Class[]{el4.class}, new String[]{"optionsImageView"}, (Drawable[]) null, (hzb) null, eyb.Ei));
        return arrayList;
    }

    public final void h0(boolean z) {
        this.showTagsRow = -1;
        cv cvVar = this.a;
        if (cvVar != null) {
            ArrayList arrayList = cvVar.L2;
            if (arrayList == null) {
                cvVar.L2 = new ArrayList();
            } else {
                arrayList.clear();
            }
        }
        ArrayList arrayList2 = this.h;
        arrayList2.clear();
        ArrayList arrayList3 = this.n;
        arrayList2.addAll(arrayList3);
        arrayList3.clear();
        ArrayList arrayList4 = getMessagesController().O0;
        ArrayList T0 = getMessagesController().T0();
        byte b = 0;
        arrayList3.add(new gl4(1, false));
        if (!arrayList4.isEmpty() && T0.size() < 10) {
            int size = arrayList3.size();
            String M0 = ii6.M0(2131750675, null);
            gl4 gl4Var = new gl4(0, false);
            gl4Var.c = M0;
            arrayList3.add(gl4Var);
            for (int i = 0; i < arrayList4.size(); i++) {
                TLRPC.TL_dialogFilterSuggested tL_dialogFilterSuggested = (TLRPC.TL_dialogFilterSuggested) arrayList4.get(i);
                gl4 gl4Var2 = new gl4(5, false);
                gl4Var2.e = tL_dialogFilterSuggested;
                arrayList3.add(gl4Var2);
            }
            cv cvVar2 = this.a;
            if (cvVar2 != null) {
                cvVar2.L2.add(Long.valueOf(bm.x2(size, arrayList3.size() - 1)));
            }
            gl4 gl4Var3 = new gl4(3, false);
            gl4Var3.c = null;
            arrayList3.add(gl4Var3);
        }
        if (T0.isEmpty()) {
            this.w = -1;
            this.s = -1;
        } else {
            this.s = arrayList3.size();
            String M02 = ii6.M0(2131750650, null);
            gl4 gl4Var4 = new gl4(0, false);
            gl4Var4.c = M02;
            arrayList3.add(gl4Var4);
            this.r = arrayList3.size();
            for (int i2 = 0; i2 < T0.size(); i2++) {
                ri7 ri7Var = (ri7) T0.get(i2);
                gl4 gl4Var5 = new gl4(2, false);
                gl4Var5.d = ri7Var;
                arrayList3.add(gl4Var5);
                if (mj7.s1(this.currentAccount).o4 && ((ri7) T0.get(i2)).m >= 0) {
                    this.y = true;
                }
            }
            int size2 = arrayList3.size();
            this.w = size2;
            cv cvVar3 = this.a;
            if (cvVar3 != null) {
                cvVar3.L2.add(Long.valueOf(bm.x2(this.s, (size2 - 1) + (T0.size() >= getMessagesController().n4.j1.f() ? 0 : 1))));
            }
        }
        if (T0.size() < getMessagesController().n4.j1.f()) {
            String M03 = ii6.M0(2131751675, null);
            gl4 gl4Var6 = new gl4(4, false);
            gl4Var6.c = M03;
            arrayList3.add(gl4Var6);
        }
        gl4 gl4Var7 = new gl4(3, false);
        gl4Var7.c = null;
        arrayList3.add(gl4Var7);
        this.x = arrayList3.size();
        this.showTagsRow = arrayList3.size();
        String M04 = ii6.M0(2131750579, null);
        gl4 gl4Var8 = new gl4(6, false);
        gl4Var8.c = M04;
        arrayList3.add(gl4Var8);
        CharSequence Q2 = !getUserConfig().p() ? bm.Q2(ii6.M0(2131750577, null), eyb.F6, 2, new cl4(this, b), null) : ii6.M0(2131750578, null);
        gl4 gl4Var9 = new gl4(3, false);
        gl4Var9.c = Q2;
        arrayList3.add(gl4Var9);
        il4 il4Var = this.b;
        if (il4Var != null) {
            if (z) {
                il4Var.E(arrayList2, arrayList3);
            } else {
                il4Var.f();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        h0(false);
        getMessagesController().k3(true, null);
        getNotificationCenter().b(this, sv7.P2);
        getNotificationCenter().b(this, sv7.T2);
        if (getMessagesController().O0.isEmpty()) {
            getMessagesController().l3();
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, sv7.P2);
        getNotificationCenter().n(this, sv7.T2);
        g0(null);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        UndoView undoView = this.d;
        if (undoView != null) {
            undoView.setTranslationY(-i4);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        il4 il4Var = this.b;
        if (il4Var != null) {
            il4Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
