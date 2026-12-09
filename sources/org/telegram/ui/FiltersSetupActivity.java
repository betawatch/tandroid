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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public class FiltersSetupActivity extends org.telegram.ui.ActionBar.e implements zu7 {
    public cv a;
    public uk4 b;
    public c06 c;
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
        hashSet.add(Integer.valueOf(nwb.k7));
        hashSet.add(Integer.valueOf(nwb.N6));
        hashSet.add(Integer.valueOf(nwb.o6));
        hashSet.add(Integer.valueOf(nwb.Ji));
        hashSet.add(Integer.valueOf(nwb.z6));
        hashSet.add(Integer.valueOf(nwb.G6));
        hashSet.add(Integer.valueOf(nwb.L6));
        hashSet.add(Integer.valueOf(nwb.d7));
        hashSet.add(Integer.valueOf(nwb.i6));
        hashSet.add(Integer.valueOf(nwb.t8));
        hashSet.add(Integer.valueOf(nwb.A8));
        hashSet.add(Integer.valueOf(nwb.v8));
        hashSet.add(Integer.valueOf(nwb.s8));
    }

    public final void c0(jq5 jq5Var) {
        int size = getMessagesController().T0().size();
        if ((size - 1 >= getMessagesController().n4.k1.f() && !getUserConfig().p()) || size >= getMessagesController().n4.l1.f()) {
            showDialog(new fa6(3, this.currentAccount, null, getParentActivity(), this));
        } else if (jq5Var != null) {
            ((ActionBarLayout) jq5Var).S(new zi4(null, null));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(kh6.M0(2131750649, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new op2(this, (byte) 17));
        jq5 jq5Var = this.parentLayout;
        if (jq5Var != null && ((ActionBarLayout) jq5Var).U0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        cv cvVar = new cv((byte) 21, context, (Object) this);
        this.a = cvVar;
        cvVar.y1();
        this.a.setClipChildren(false);
        je3 je3Var = new je3();
        je3Var.n(350L);
        je3Var.o(t63.h);
        je3Var.C = false;
        je3Var.m = false;
        this.a.setItemAnimator(je3Var);
        this.a.setSectionsDrawBackground(true);
        ((je3) this.a.getItemAnimator()).C = false;
        this.a.setLayoutManager(new ra6(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        c06 c06Var = new c06(new qj4(this));
        this.c = c06Var;
        c06Var.h(this.a);
        frameLayout.addView(this.a, k1f.c(-1.0f, -1));
        cv cvVar2 = this.a;
        uk4 uk4Var = new uk4(this, context);
        this.b = uk4Var;
        cvVar2.setAdapter(uk4Var);
        this.a.setOnItemClickListener(new g64(this, context, (byte) 2));
        if (this.f) {
            g0(false);
            this.f = false;
            this.a.z0(this.b.b() - 1);
            bm.g3(new nk4(this, b), 200L);
        }
        return this.fragmentView;
    }

    public final UndoView d0() {
        if (getParentActivity() == null) {
            return null;
        }
        if (this.d == null) {
            FrameLayout frameLayout = (FrameLayout) this.fragmentView;
            UndoView undoView = new UndoView(getParentActivity());
            this.d = undoView;
            frameLayout.addView(undoView, k1f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
            this.d.setTranslationY(-getBottomInset());
        }
        return this.d;
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == dv7.P2) {
            g0(true);
        } else if (i == dv7.T2) {
            g0(true);
        }
    }

    public final void e0(Context context, View view, int i) {
        sk4 sk4Var;
        if (i >= 0) {
            ArrayList arrayList = this.n;
            if (i >= arrayList.size() || (sk4Var = (sk4) arrayList.get(i)) == null) {
                return;
            }
            int i2 = sk4Var.a;
            byte b = 4;
            if (i2 != 6) {
                if (i2 != 2) {
                    if (i2 == 4) {
                        c0(getParentLayout());
                        return;
                    }
                    return;
                }
                di7 di7Var = sk4Var.d;
                if (di7Var == null || di7Var.d()) {
                    return;
                }
                if (di7Var.p) {
                    showDialog(new fa6(3, this.currentAccount, null, context, this));
                    return;
                } else {
                    presentFragment(new zi4(di7Var, null));
                    return;
                }
            }
            if (!getUserConfig().p()) {
                showDialog(new ys8((org.telegram.ui.ActionBar.e) this, 35, true));
                return;
            }
            TLRPC.TL_messages_toggleDialogFilterTags tL_messages_toggleDialogFilterTags = new TLRPC.TL_messages_toggleDialogFilterTags();
            tL_messages_toggleDialogFilterTags.enabled = !getMessagesController().o4;
            xi7 messagesController = getMessagesController();
            boolean z = tL_messages_toggleDialogFilterTags.enabled;
            SharedPreferences.Editor edit = messagesController.a4.edit();
            messagesController.o4 = z;
            edit.putBoolean("folderTags", z).apply();
            getConnectionsManager().sendRequest(tL_messages_toggleDialogFilterTags, new zy3(this, tL_messages_toggleDialogFilterTags, b));
            ((ktb) view).setChecked(getMessagesController().o4);
            uk4 uk4Var = this.b;
            int i3 = this.s;
            uk4Var.m(i3, this.w - i3);
        }
    }

    public final void f0(nk4 nk4Var) {
        if (!this.e) {
            if (nk4Var != null) {
                nk4Var.run();
                return;
            }
            return;
        }
        int i = 0;
        this.e = false;
        getNotificationCenter().k(dv7.P2, new Object[0]);
        getMessagesStorage().A1();
        TLRPC.TL_messages_updateDialogFiltersOrder tL_messages_updateDialogFiltersOrder = new TLRPC.TL_messages_updateDialogFiltersOrder();
        ArrayList T0 = getMessagesController().T0();
        int size = T0.size();
        while (i < size) {
            di7 di7Var = (di7) T0.get(i);
            i = bh4.g(di7Var.a, i, 1, tL_messages_updateDialogFiltersOrder.order);
        }
        getConnectionsManager().sendRequest(tL_messages_updateDialogFiltersOrder, new tf(nk4Var, (byte) 28));
    }

    public final void g0(boolean z) {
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
        arrayList3.add(new sk4(1, false));
        if (!arrayList4.isEmpty() && T0.size() < 10) {
            int size = arrayList3.size();
            String M0 = kh6.M0(2131750674, null);
            sk4 sk4Var = new sk4(0, false);
            sk4Var.c = M0;
            arrayList3.add(sk4Var);
            for (int i = 0; i < arrayList4.size(); i++) {
                TLRPC.TL_dialogFilterSuggested tL_dialogFilterSuggested = (TLRPC.TL_dialogFilterSuggested) arrayList4.get(i);
                sk4 sk4Var2 = new sk4(5, false);
                sk4Var2.e = tL_dialogFilterSuggested;
                arrayList3.add(sk4Var2);
            }
            cv cvVar2 = this.a;
            if (cvVar2 != null) {
                cvVar2.L2.add(Long.valueOf(bm.x2(size, arrayList3.size() - 1)));
            }
            sk4 sk4Var3 = new sk4(3, false);
            sk4Var3.c = null;
            arrayList3.add(sk4Var3);
        }
        if (T0.isEmpty()) {
            this.w = -1;
            this.s = -1;
        } else {
            this.s = arrayList3.size();
            String M02 = kh6.M0(2131750649, null);
            sk4 sk4Var4 = new sk4(0, false);
            sk4Var4.c = M02;
            arrayList3.add(sk4Var4);
            this.r = arrayList3.size();
            for (int i2 = 0; i2 < T0.size(); i2++) {
                di7 di7Var = (di7) T0.get(i2);
                sk4 sk4Var5 = new sk4(2, false);
                sk4Var5.d = di7Var;
                arrayList3.add(sk4Var5);
                if (xi7.s1(this.currentAccount).o4 && ((di7) T0.get(i2)).m >= 0) {
                    this.y = true;
                }
            }
            int size2 = arrayList3.size();
            this.w = size2;
            cv cvVar3 = this.a;
            if (cvVar3 != null) {
                cvVar3.L2.add(Long.valueOf(bm.x2(this.s, (size2 - 1) + (T0.size() >= getMessagesController().n4.l1.f() ? 0 : 1))));
            }
        }
        if (T0.size() < getMessagesController().n4.l1.f()) {
            String M03 = kh6.M0(2131751674, null);
            sk4 sk4Var6 = new sk4(4, false);
            sk4Var6.c = M03;
            arrayList3.add(sk4Var6);
        }
        sk4 sk4Var7 = new sk4(3, false);
        sk4Var7.c = null;
        arrayList3.add(sk4Var7);
        this.x = arrayList3.size();
        this.showTagsRow = arrayList3.size();
        String M04 = kh6.M0(2131750578, null);
        sk4 sk4Var8 = new sk4(6, false);
        sk4Var8.c = M04;
        arrayList3.add(sk4Var8);
        CharSequence Q2 = !getUserConfig().p() ? bm.Q2(kh6.M0(2131750576, null), nwb.L6, 2, new nk4(this, b), null) : kh6.M0(2131750577, null);
        sk4 sk4Var9 = new sk4(3, false);
        sk4Var9.c = Q2;
        arrayList3.add(sk4Var9);
        uk4 uk4Var = this.b;
        if (uk4Var != null) {
            if (z) {
                uk4Var.E(arrayList2, arrayList3);
            } else {
                uk4Var.f();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final hf9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new nxb(this.a, 16, new Class[]{zk5.class, wk4.class, vk4.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.d6));
        arrayList.add(new nxb(this.a, 196608, new Class[]{qk4.class}, new String[]{"optionsImageView"}, (Drawable[]) null, (mxb) null, nwb.Ki));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        g0(false);
        getMessagesController().k3(true, null);
        getNotificationCenter().b(this, dv7.P2);
        getNotificationCenter().b(this, dv7.T2);
        if (getMessagesController().O0.isEmpty()) {
            getMessagesController().l3();
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, dv7.P2);
        getNotificationCenter().n(this, dv7.T2);
        f0(null);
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
        uk4 uk4Var = this.b;
        if (uk4Var != null) {
            uk4Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
