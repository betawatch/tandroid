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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public class FiltersSetupActivity extends org.telegram.ui.ActionBar.e implements kv7 {
    public cv a;
    public fl4 b;
    public w06 c;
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
        hashSet.add(Integer.valueOf(vxb.e7));
        hashSet.add(Integer.valueOf(vxb.H6));
        hashSet.add(Integer.valueOf(vxb.i6));
        hashSet.add(Integer.valueOf(vxb.Di));
        hashSet.add(Integer.valueOf(vxb.t6));
        hashSet.add(Integer.valueOf(vxb.A6));
        hashSet.add(Integer.valueOf(vxb.F6));
        hashSet.add(Integer.valueOf(vxb.X6));
        hashSet.add(Integer.valueOf(vxb.c6));
        hashSet.add(Integer.valueOf(vxb.n8));
        hashSet.add(Integer.valueOf(vxb.u8));
        hashSet.add(Integer.valueOf(vxb.p8));
        hashSet.add(Integer.valueOf(vxb.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(fi6.M0(2131750650, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ui2(this, (byte) 18));
        dr5 dr5Var = this.parentLayout;
        if (dr5Var != null && ((ActionBarLayout) dr5Var).U0) {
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
        this.a.setLayoutManager(new lb6(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        w06 w06Var = new w06(new ck4(this));
        this.c = w06Var;
        w06Var.h(this.a);
        frameLayout.addView(this.a, x2f.c(-1.0f, -1));
        cv cvVar2 = this.a;
        fl4 fl4Var = new fl4(this, context);
        this.b = fl4Var;
        cvVar2.setAdapter(fl4Var);
        this.a.setOnItemClickListener(new s64(this, context, (byte) 2));
        if (this.f) {
            h0(false);
            this.f = false;
            this.a.A0(this.b.b() - 1);
            bm.g3(new zk4(this, b), 200L);
        }
        return this.fragmentView;
    }

    public final void d0(dr5 dr5Var) {
        int size = getMessagesController().T0().size();
        if ((size - 1 >= getMessagesController().n4.i1.f() && !getUserConfig().p()) || size >= getMessagesController().n4.j1.f()) {
            showDialog(new za6(3, this.currentAccount, null, getParentActivity(), this));
        } else if (dr5Var != null) {
            ((ActionBarLayout) dr5Var).R(new kj4(null, null));
        }
    }

    @Override // kv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ov7.P2) {
            h0(true);
        } else if (i == ov7.T2) {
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
            frameLayout.addView(undoView, x2f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
            this.d.setTranslationY(-getBottomInset());
        }
        return this.d;
    }

    public final void f0(Context context, View view, int i) {
        dl4 dl4Var;
        if (i >= 0) {
            ArrayList arrayList = this.n;
            if (i >= arrayList.size() || (dl4Var = (dl4) arrayList.get(i)) == null) {
                return;
            }
            int i2 = dl4Var.a;
            byte b = 4;
            if (i2 != 6) {
                if (i2 != 2) {
                    if (i2 == 4) {
                        d0(getParentLayout());
                        return;
                    }
                    return;
                }
                ni7 ni7Var = dl4Var.d;
                if (ni7Var == null || ni7Var.d()) {
                    return;
                }
                if (ni7Var.p) {
                    showDialog(new za6(3, this.currentAccount, null, context, this));
                    return;
                } else {
                    presentFragment(new kj4(ni7Var, null));
                    return;
                }
            }
            if (!getUserConfig().p()) {
                showDialog(new ot8((org.telegram.ui.ActionBar.e) this, 35, true));
                return;
            }
            TLRPC.TL_messages_toggleDialogFilterTags tL_messages_toggleDialogFilterTags = new TLRPC.TL_messages_toggleDialogFilterTags();
            tL_messages_toggleDialogFilterTags.enabled = !getMessagesController().o4;
            ij7 messagesController = getMessagesController();
            boolean z = tL_messages_toggleDialogFilterTags.enabled;
            SharedPreferences.Editor edit = messagesController.a4.edit();
            messagesController.o4 = z;
            edit.putBoolean("folderTags", z).apply();
            getConnectionsManager().sendRequest(tL_messages_toggleDialogFilterTags, new lz3(this, tL_messages_toggleDialogFilterTags, b));
            ((tub) view).setChecked(getMessagesController().o4);
            fl4 fl4Var = this.b;
            int i3 = this.s;
            fl4Var.m(i3, this.w - i3);
        }
    }

    public final void g0(zk4 zk4Var) {
        if (!this.e) {
            if (zk4Var != null) {
                zk4Var.run();
                return;
            }
            return;
        }
        int i = 0;
        this.e = false;
        getNotificationCenter().k(ov7.P2, new Object[0]);
        getMessagesStorage().B1();
        TLRPC.TL_messages_updateDialogFiltersOrder tL_messages_updateDialogFiltersOrder = new TLRPC.TL_messages_updateDialogFiltersOrder();
        ArrayList T0 = getMessagesController().T0();
        int size = T0.size();
        while (i < size) {
            ni7 ni7Var = (ni7) T0.get(i);
            i = go4.g(ni7Var.a, i, 1, tL_messages_updateDialogFiltersOrder.order);
        }
        getConnectionsManager().sendRequest(tL_messages_updateDialogFiltersOrder, new tf(zk4Var, (byte) 28));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ag9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new zyb(this.a, 16, new Class[]{tl5.class, hl4.class, gl4.class}, (Paint) null, (Drawable[]) null, (yyb) null, vxb.X5));
        arrayList.add(new zyb(this.a, 196608, new Class[]{bl4.class}, new String[]{"optionsImageView"}, (Drawable[]) null, (yyb) null, vxb.Ei));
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
        arrayList3.add(new dl4(1, false));
        if (!arrayList4.isEmpty() && T0.size() < 10) {
            int size = arrayList3.size();
            String M0 = fi6.M0(2131750675, null);
            dl4 dl4Var = new dl4(0, false);
            dl4Var.c = M0;
            arrayList3.add(dl4Var);
            for (int i = 0; i < arrayList4.size(); i++) {
                TLRPC.TL_dialogFilterSuggested tL_dialogFilterSuggested = (TLRPC.TL_dialogFilterSuggested) arrayList4.get(i);
                dl4 dl4Var2 = new dl4(5, false);
                dl4Var2.e = tL_dialogFilterSuggested;
                arrayList3.add(dl4Var2);
            }
            cv cvVar2 = this.a;
            if (cvVar2 != null) {
                cvVar2.L2.add(Long.valueOf(bm.x2(size, arrayList3.size() - 1)));
            }
            dl4 dl4Var3 = new dl4(3, false);
            dl4Var3.c = null;
            arrayList3.add(dl4Var3);
        }
        if (T0.isEmpty()) {
            this.w = -1;
            this.s = -1;
        } else {
            this.s = arrayList3.size();
            String M02 = fi6.M0(2131750650, null);
            dl4 dl4Var4 = new dl4(0, false);
            dl4Var4.c = M02;
            arrayList3.add(dl4Var4);
            this.r = arrayList3.size();
            for (int i2 = 0; i2 < T0.size(); i2++) {
                ni7 ni7Var = (ni7) T0.get(i2);
                dl4 dl4Var5 = new dl4(2, false);
                dl4Var5.d = ni7Var;
                arrayList3.add(dl4Var5);
                if (ij7.s1(this.currentAccount).o4 && ((ni7) T0.get(i2)).m >= 0) {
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
            String M03 = fi6.M0(2131751675, null);
            dl4 dl4Var6 = new dl4(4, false);
            dl4Var6.c = M03;
            arrayList3.add(dl4Var6);
        }
        dl4 dl4Var7 = new dl4(3, false);
        dl4Var7.c = null;
        arrayList3.add(dl4Var7);
        this.x = arrayList3.size();
        this.showTagsRow = arrayList3.size();
        String M04 = fi6.M0(2131750579, null);
        dl4 dl4Var8 = new dl4(6, false);
        dl4Var8.c = M04;
        arrayList3.add(dl4Var8);
        CharSequence Q2 = !getUserConfig().p() ? bm.Q2(fi6.M0(2131750577, null), vxb.F6, 2, new zk4(this, b), null) : fi6.M0(2131750578, null);
        dl4 dl4Var9 = new dl4(3, false);
        dl4Var9.c = Q2;
        arrayList3.add(dl4Var9);
        fl4 fl4Var = this.b;
        if (fl4Var != null) {
            if (z) {
                fl4Var.E(arrayList2, arrayList3);
            } else {
                fl4Var.f();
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
        getNotificationCenter().b(this, ov7.P2);
        getNotificationCenter().b(this, ov7.T2);
        if (getMessagesController().O0.isEmpty()) {
            getMessagesController().l3();
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, ov7.P2);
        getNotificationCenter().n(this, ov7.T2);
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
        fl4 fl4Var = this.b;
        if (fl4Var != null) {
            fl4Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
