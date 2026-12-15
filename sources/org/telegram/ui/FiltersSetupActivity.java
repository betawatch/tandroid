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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public class FiltersSetupActivity extends org.telegram.ui.ActionBar.e implements nv7 {
    public cv a;
    public hl4 b;
    public y06 c;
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
        hashSet.add(Integer.valueOf(cyb.e7));
        hashSet.add(Integer.valueOf(cyb.H6));
        hashSet.add(Integer.valueOf(cyb.i6));
        hashSet.add(Integer.valueOf(cyb.Di));
        hashSet.add(Integer.valueOf(cyb.t6));
        hashSet.add(Integer.valueOf(cyb.A6));
        hashSet.add(Integer.valueOf(cyb.F6));
        hashSet.add(Integer.valueOf(cyb.X6));
        hashSet.add(Integer.valueOf(cyb.c6));
        hashSet.add(Integer.valueOf(cyb.n8));
        hashSet.add(Integer.valueOf(cyb.u8));
        hashSet.add(Integer.valueOf(cyb.p8));
        hashSet.add(Integer.valueOf(cyb.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(hi6.M0(2131750650, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ui2(this, (byte) 18));
        fr5 fr5Var = this.parentLayout;
        if (fr5Var != null && ((ActionBarLayout) fr5Var).U0) {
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
        this.a.setLayoutManager(new nb6(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        y06 y06Var = new y06(new ek4(this));
        this.c = y06Var;
        y06Var.h(this.a);
        frameLayout.addView(this.a, h3f.c(-1.0f, -1));
        cv cvVar2 = this.a;
        hl4 hl4Var = new hl4(this, context);
        this.b = hl4Var;
        cvVar2.setAdapter(hl4Var);
        this.a.setOnItemClickListener(new u64(this, context, (byte) 2));
        if (this.f) {
            h0(false);
            this.f = false;
            this.a.A0(this.b.b() - 1);
            bm.g3(new bl4(this, b), 200L);
        }
        return this.fragmentView;
    }

    public final void d0(fr5 fr5Var) {
        int size = getMessagesController().T0().size();
        if ((size - 1 >= getMessagesController().n4.i1.f() && !getUserConfig().p()) || size >= getMessagesController().n4.j1.f()) {
            showDialog(new bb6(3, this.currentAccount, null, getParentActivity(), this));
        } else if (fr5Var != null) {
            ((ActionBarLayout) fr5Var).R(new mj4(null, null));
        }
    }

    @Override // nv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rv7.P2) {
            h0(true);
        } else if (i == rv7.T2) {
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
            frameLayout.addView(undoView, h3f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
            this.d.setTranslationY(-getBottomInset());
        }
        return this.d;
    }

    public final void f0(Context context, View view, int i) {
        fl4 fl4Var;
        if (i >= 0) {
            ArrayList arrayList = this.n;
            if (i >= arrayList.size() || (fl4Var = (fl4) arrayList.get(i)) == null) {
                return;
            }
            int i2 = fl4Var.a;
            byte b = 4;
            if (i2 != 6) {
                if (i2 != 2) {
                    if (i2 == 4) {
                        d0(getParentLayout());
                        return;
                    }
                    return;
                }
                qi7 qi7Var = fl4Var.d;
                if (qi7Var == null || qi7Var.d()) {
                    return;
                }
                if (qi7Var.p) {
                    showDialog(new bb6(3, this.currentAccount, null, context, this));
                    return;
                } else {
                    presentFragment(new mj4(qi7Var, null));
                    return;
                }
            }
            if (!getUserConfig().p()) {
                showDialog(new rt8((org.telegram.ui.ActionBar.e) this, 35, true));
                return;
            }
            TLRPC.TL_messages_toggleDialogFilterTags tL_messages_toggleDialogFilterTags = new TLRPC.TL_messages_toggleDialogFilterTags();
            tL_messages_toggleDialogFilterTags.enabled = !getMessagesController().o4;
            lj7 messagesController = getMessagesController();
            boolean z = tL_messages_toggleDialogFilterTags.enabled;
            SharedPreferences.Editor edit = messagesController.a4.edit();
            messagesController.o4 = z;
            edit.putBoolean("folderTags", z).apply();
            getConnectionsManager().sendRequest(tL_messages_toggleDialogFilterTags, new nz3(this, tL_messages_toggleDialogFilterTags, b));
            ((avb) view).setChecked(getMessagesController().o4);
            hl4 hl4Var = this.b;
            int i3 = this.s;
            hl4Var.m(i3, this.w - i3);
        }
    }

    public final void g0(bl4 bl4Var) {
        if (!this.e) {
            if (bl4Var != null) {
                bl4Var.run();
                return;
            }
            return;
        }
        int i = 0;
        this.e = false;
        getNotificationCenter().k(rv7.P2, new Object[0]);
        getMessagesStorage().C1();
        TLRPC.TL_messages_updateDialogFiltersOrder tL_messages_updateDialogFiltersOrder = new TLRPC.TL_messages_updateDialogFiltersOrder();
        ArrayList T0 = getMessagesController().T0();
        int size = T0.size();
        while (i < size) {
            qi7 qi7Var = (qi7) T0.get(i);
            i = io4.g(qi7Var.a, i, 1, tL_messages_updateDialogFiltersOrder.order);
        }
        getConnectionsManager().sendRequest(tL_messages_updateDialogFiltersOrder, new tf(bl4Var, (byte) 28));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final dg9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new gzb(this.a, 16, new Class[]{vl5.class, jl4.class, il4.class}, (Paint) null, (Drawable[]) null, (fzb) null, cyb.X5));
        arrayList.add(new gzb(this.a, 196608, new Class[]{dl4.class}, new String[]{"optionsImageView"}, (Drawable[]) null, (fzb) null, cyb.Ei));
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
        arrayList3.add(new fl4(1, false));
        if (!arrayList4.isEmpty() && T0.size() < 10) {
            int size = arrayList3.size();
            String M0 = hi6.M0(2131750675, null);
            fl4 fl4Var = new fl4(0, false);
            fl4Var.c = M0;
            arrayList3.add(fl4Var);
            for (int i = 0; i < arrayList4.size(); i++) {
                TLRPC.TL_dialogFilterSuggested tL_dialogFilterSuggested = (TLRPC.TL_dialogFilterSuggested) arrayList4.get(i);
                fl4 fl4Var2 = new fl4(5, false);
                fl4Var2.e = tL_dialogFilterSuggested;
                arrayList3.add(fl4Var2);
            }
            cv cvVar2 = this.a;
            if (cvVar2 != null) {
                cvVar2.L2.add(Long.valueOf(bm.x2(size, arrayList3.size() - 1)));
            }
            fl4 fl4Var3 = new fl4(3, false);
            fl4Var3.c = null;
            arrayList3.add(fl4Var3);
        }
        if (T0.isEmpty()) {
            this.w = -1;
            this.s = -1;
        } else {
            this.s = arrayList3.size();
            String M02 = hi6.M0(2131750650, null);
            fl4 fl4Var4 = new fl4(0, false);
            fl4Var4.c = M02;
            arrayList3.add(fl4Var4);
            this.r = arrayList3.size();
            for (int i2 = 0; i2 < T0.size(); i2++) {
                qi7 qi7Var = (qi7) T0.get(i2);
                fl4 fl4Var5 = new fl4(2, false);
                fl4Var5.d = qi7Var;
                arrayList3.add(fl4Var5);
                if (lj7.s1(this.currentAccount).o4 && ((qi7) T0.get(i2)).m >= 0) {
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
            String M03 = hi6.M0(2131751675, null);
            fl4 fl4Var6 = new fl4(4, false);
            fl4Var6.c = M03;
            arrayList3.add(fl4Var6);
        }
        fl4 fl4Var7 = new fl4(3, false);
        fl4Var7.c = null;
        arrayList3.add(fl4Var7);
        this.x = arrayList3.size();
        this.showTagsRow = arrayList3.size();
        String M04 = hi6.M0(2131750579, null);
        fl4 fl4Var8 = new fl4(6, false);
        fl4Var8.c = M04;
        arrayList3.add(fl4Var8);
        CharSequence Q2 = !getUserConfig().p() ? bm.Q2(hi6.M0(2131750577, null), cyb.F6, 2, new bl4(this, b), null) : hi6.M0(2131750578, null);
        fl4 fl4Var9 = new fl4(3, false);
        fl4Var9.c = Q2;
        arrayList3.add(fl4Var9);
        hl4 hl4Var = this.b;
        if (hl4Var != null) {
            if (z) {
                hl4Var.E(arrayList2, arrayList3);
            } else {
                hl4Var.f();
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
        getNotificationCenter().b(this, rv7.P2);
        getNotificationCenter().b(this, rv7.T2);
        if (getMessagesController().O0.isEmpty()) {
            getMessagesController().l3();
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, rv7.P2);
        getNotificationCenter().n(this, rv7.T2);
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
        hl4 hl4Var = this.b;
        if (hl4Var != null) {
            hl4Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
