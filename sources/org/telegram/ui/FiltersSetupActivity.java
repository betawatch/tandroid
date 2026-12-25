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
import org.telegram.tlgen.TLMethod_messages_toggleDialogFilterTags;
import org.telegram.tlgen.TLMethod_messages_updateDialogFiltersOrder;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class FiltersSetupActivity extends org.telegram.ui.ActionBar.e implements r28 {
    public ew a;
    public eq4 b;
    public j76 c;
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
        hashSet.add(Integer.valueOf(d7c.e7));
        hashSet.add(Integer.valueOf(d7c.H6));
        hashSet.add(Integer.valueOf(d7c.i6));
        hashSet.add(Integer.valueOf(d7c.Di));
        hashSet.add(Integer.valueOf(d7c.t6));
        hashSet.add(Integer.valueOf(d7c.A6));
        hashSet.add(Integer.valueOf(d7c.F6));
        hashSet.add(Integer.valueOf(d7c.X6));
        hashSet.add(Integer.valueOf(d7c.c6));
        hashSet.add(Integer.valueOf(d7c.n8));
        hashSet.add(Integer.valueOf(d7c.u8));
        hashSet.add(Integer.valueOf(d7c.p8));
        hashSet.add(Integer.valueOf(d7c.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(uo6.M0(2131750614, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new zk2(this, (byte) 18));
        dx5 dx5Var = this.parentLayout;
        if (dx5Var != null && ((ActionBarLayout) dx5Var).X0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        ew ewVar = new ew((byte) 21, context, (Object) this);
        this.a = ewVar;
        ewVar.z1();
        this.a.setClipChildren(false);
        rh3 rh3Var = new rh3();
        rh3Var.n(350L);
        rh3Var.o(k93.h);
        rh3Var.C = false;
        rh3Var.m = false;
        this.a.setItemAnimator(rh3Var);
        this.a.setSectionsDrawBackground(true);
        ((rh3) this.a.getItemAnimator()).C = false;
        this.a.setLayoutManager(new bi6(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        j76 j76Var = new j76(new zo4(this));
        this.c = j76Var;
        j76Var.h(this.a);
        frameLayout.addView(this.a, eff.c(-1.0f, -1));
        ew ewVar2 = this.a;
        eq4 eq4Var = new eq4(this, context);
        this.b = eq4Var;
        ewVar2.setAdapter(eq4Var);
        this.a.setOnItemClickListener(new v44(this, context, (byte) 3));
        if (this.f) {
            n0(false);
            this.f = false;
            this.a.B0(this.b.b() - 1);
            cn.h3(new yp4(this, b), 200L);
        }
        return this.fragmentView;
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.P2) {
            n0(true);
        } else if (i == v28.T2) {
            n0(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final un9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new h8c(this.a, 16, new Class[]{tr5.class, gq4.class, fq4.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.X5));
        arrayList.add(new h8c(this.a, 196608, new Class[]{aq4.class}, new String[]{"optionsImageView"}, (Drawable[]) null, (g8c) null, d7c.Ei));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(dx5 dx5Var) {
        int size = getMessagesController().V0().size();
        if ((size - 1 >= getMessagesController().r4.o1.f() && !getUserConfig().p()) || size >= getMessagesController().r4.p1.f()) {
            showDialog(new ph6(3, this.currentAccount, null, getParentActivity(), this));
        } else if (dx5Var != null) {
            ((ActionBarLayout) dx5Var).S(new eo4(null, null));
        }
    }

    public final UndoView k0() {
        if (getParentActivity() == null) {
            return null;
        }
        if (this.d == null) {
            FrameLayout frameLayout = (FrameLayout) this.fragmentView;
            UndoView undoView = new UndoView(getParentActivity());
            this.d = undoView;
            frameLayout.addView(undoView, eff.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
            this.d.setTranslationY(-getBottomInset());
        }
        return this.d;
    }

    public final void l0(Context context, View view, int i) {
        cq4 cq4Var;
        if (i >= 0) {
            ArrayList arrayList = this.n;
            if (i >= arrayList.size() || (cq4Var = (cq4) arrayList.get(i)) == null) {
                return;
            }
            int i2 = cq4Var.a;
            if (i2 != 6) {
                if (i2 != 2) {
                    if (i2 == 4) {
                        j0(getParentLayout());
                        return;
                    }
                    return;
                }
                ip7 ip7Var = cq4Var.d;
                if (ip7Var == null || ip7Var.d()) {
                    return;
                }
                if (ip7Var.p) {
                    showDialog(new ph6(3, this.currentAccount, null, context, this));
                    return;
                } else {
                    presentFragment(new eo4(ip7Var, null));
                    return;
                }
            }
            if (!getUserConfig().p()) {
                showDialog(new a19((org.telegram.ui.ActionBar.e) this, 35, true));
                return;
            }
            TLMethod_messages_toggleDialogFilterTags tLMethod_messages_toggleDialogFilterTags = new TLMethod_messages_toggleDialogFilterTags();
            tLMethod_messages_toggleDialogFilterTags.enabled = !getMessagesController().s4;
            cq7 messagesController = getMessagesController();
            boolean z = tLMethod_messages_toggleDialogFilterTags.enabled;
            SharedPreferences.Editor edit = messagesController.d4.edit();
            messagesController.s4 = z;
            edit.putBoolean("folderTags", z).apply();
            getConnectionsManager().sendRequest(tLMethod_messages_toggleDialogFilterTags, new o34(this, tLMethod_messages_toggleDialogFilterTags, (byte) 5));
            ((a4c) view).setChecked(getMessagesController().s4);
            eq4 eq4Var = this.b;
            int i3 = this.s;
            eq4Var.m(i3, this.w - i3);
        }
    }

    public final void m0(yp4 yp4Var) {
        if (!this.e) {
            if (yp4Var != null) {
                yp4Var.run();
                return;
            }
            return;
        }
        int i = 0;
        this.e = false;
        getNotificationCenter().k(v28.P2, new Object[0]);
        getMessagesStorage().C1();
        TLMethod_messages_updateDialogFiltersOrder tLMethod_messages_updateDialogFiltersOrder = new TLMethod_messages_updateDialogFiltersOrder();
        ArrayList V0 = getMessagesController().V0();
        int size = V0.size();
        while (i < size) {
            ip7 ip7Var = (ip7) V0.get(i);
            i = jz6.f(ip7Var.a, i, 1, tLMethod_messages_updateDialogFiltersOrder.order);
        }
        getConnectionsManager().sendRequest(tLMethod_messages_updateDialogFiltersOrder, new ug(yp4Var, (byte) 27));
    }

    public final void n0(boolean z) {
        this.showTagsRow = -1;
        ew ewVar = this.a;
        if (ewVar != null) {
            ArrayList arrayList = ewVar.O2;
            if (arrayList == null) {
                ewVar.O2 = new ArrayList();
            } else {
                arrayList.clear();
            }
        }
        ArrayList arrayList2 = this.h;
        arrayList2.clear();
        ArrayList arrayList3 = this.n;
        arrayList2.addAll(arrayList3);
        arrayList3.clear();
        ArrayList arrayList4 = getMessagesController().R0;
        ArrayList V0 = getMessagesController().V0();
        byte b = 0;
        arrayList3.add(new cq4(1, false));
        if (!arrayList4.isEmpty() && V0.size() < 10) {
            int size = arrayList3.size();
            String M0 = uo6.M0(2131750639, null);
            cq4 cq4Var = new cq4(0, false);
            cq4Var.c = M0;
            arrayList3.add(cq4Var);
            for (int i = 0; i < arrayList4.size(); i++) {
                TLRPC.TL_dialogFilterSuggested tL_dialogFilterSuggested = (TLRPC.TL_dialogFilterSuggested) arrayList4.get(i);
                cq4 cq4Var2 = new cq4(5, false);
                cq4Var2.e = tL_dialogFilterSuggested;
                arrayList3.add(cq4Var2);
            }
            ew ewVar2 = this.a;
            if (ewVar2 != null) {
                ewVar2.O2.add(Long.valueOf(cn.y2(size, arrayList3.size() - 1)));
            }
            cq4 cq4Var3 = new cq4(3, false);
            cq4Var3.c = null;
            arrayList3.add(cq4Var3);
        }
        if (V0.isEmpty()) {
            this.w = -1;
            this.s = -1;
        } else {
            this.s = arrayList3.size();
            String M02 = uo6.M0(2131750614, null);
            cq4 cq4Var4 = new cq4(0, false);
            cq4Var4.c = M02;
            arrayList3.add(cq4Var4);
            this.r = arrayList3.size();
            for (int i2 = 0; i2 < V0.size(); i2++) {
                ip7 ip7Var = (ip7) V0.get(i2);
                cq4 cq4Var5 = new cq4(2, false);
                cq4Var5.d = ip7Var;
                arrayList3.add(cq4Var5);
                if (cq7.w1(this.currentAccount).s4 && ((ip7) V0.get(i2)).m >= 0) {
                    this.y = true;
                }
            }
            int size2 = arrayList3.size();
            this.w = size2;
            ew ewVar3 = this.a;
            if (ewVar3 != null) {
                ewVar3.O2.add(Long.valueOf(cn.y2(this.s, (size2 - 1) + (V0.size() >= getMessagesController().r4.p1.f() ? 0 : 1))));
            }
        }
        if (V0.size() < getMessagesController().r4.p1.f()) {
            String M03 = uo6.M0(2131751639, null);
            cq4 cq4Var6 = new cq4(4, false);
            cq4Var6.c = M03;
            arrayList3.add(cq4Var6);
        }
        cq4 cq4Var7 = new cq4(3, false);
        cq4Var7.c = null;
        arrayList3.add(cq4Var7);
        this.x = arrayList3.size();
        this.showTagsRow = arrayList3.size();
        String M04 = uo6.M0(2131750543, null);
        cq4 cq4Var8 = new cq4(6, false);
        cq4Var8.c = M04;
        arrayList3.add(cq4Var8);
        CharSequence R2 = !getUserConfig().p() ? cn.R2(uo6.M0(2131750541, null), d7c.F6, 2, new yp4(this, b), null) : uo6.M0(2131750542, null);
        cq4 cq4Var9 = new cq4(3, false);
        cq4Var9.c = R2;
        arrayList3.add(cq4Var9);
        eq4 eq4Var = this.b;
        if (eq4Var != null) {
            if (z) {
                eq4Var.E(arrayList2, arrayList3);
            } else {
                eq4Var.f();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        n0(false);
        getMessagesController().p3(true, null);
        getNotificationCenter().b(this, v28.P2);
        getNotificationCenter().b(this, v28.T2);
        if (getMessagesController().R0.isEmpty()) {
            getMessagesController().q3();
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, v28.P2);
        getNotificationCenter().n(this, v28.T2);
        m0(null);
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
        eq4 eq4Var = this.b;
        if (eq4Var != null) {
            eq4Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
