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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class FiltersSetupActivity extends org.telegram.ui.ActionBar.e implements f38 {
    public ew a;
    public gq4 b;
    public m76 c;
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
        hashSet.add(Integer.valueOf(l8c.e7));
        hashSet.add(Integer.valueOf(l8c.H6));
        hashSet.add(Integer.valueOf(l8c.i6));
        hashSet.add(Integer.valueOf(l8c.Di));
        hashSet.add(Integer.valueOf(l8c.t6));
        hashSet.add(Integer.valueOf(l8c.A6));
        hashSet.add(Integer.valueOf(l8c.F6));
        hashSet.add(Integer.valueOf(l8c.X6));
        hashSet.add(Integer.valueOf(l8c.c6));
        hashSet.add(Integer.valueOf(l8c.n8));
        hashSet.add(Integer.valueOf(l8c.u8));
        hashSet.add(Integer.valueOf(l8c.p8));
        hashSet.add(Integer.valueOf(l8c.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(xo6.M0(2131750614, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new bl2(this, (byte) 18));
        hx5 hx5Var = this.parentLayout;
        if (hx5Var != null && ((ActionBarLayout) hx5Var).X0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        ew ewVar = new ew((byte) 21, context, (Object) this);
        this.a = ewVar;
        ewVar.z1();
        this.a.setClipChildren(false);
        th3 th3Var = new th3();
        th3Var.n(350L);
        th3Var.o(m93.h);
        th3Var.C = false;
        th3Var.m = false;
        this.a.setItemAnimator(th3Var);
        this.a.setSectionsDrawBackground(true);
        ((th3) this.a.getItemAnimator()).C = false;
        this.a.setLayoutManager(new di6(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        m76 m76Var = new m76(new ap4(this));
        this.c = m76Var;
        m76Var.h(this.a);
        frameLayout.addView(this.a, mgf.c(-1.0f, -1));
        ew ewVar2 = this.a;
        gq4 gq4Var = new gq4(this, context);
        this.b = gq4Var;
        ewVar2.setAdapter(gq4Var);
        this.a.setOnItemClickListener(new x44(this, context, (byte) 3));
        if (this.f) {
            n0(false);
            this.f = false;
            this.a.B0(this.b.b() - 1);
            cn.h3(new aq4(this, b), 200L);
        }
        return this.fragmentView;
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.P2) {
            n0(true);
        } else if (i == j38.T2) {
            n0(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final uo9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new p9c(this.a, 16, new Class[]{xr5.class, iq4.class, hq4.class}, (Paint) null, (Drawable[]) null, (o9c) null, l8c.X5));
        arrayList.add(new p9c(this.a, 196608, new Class[]{cq4.class}, new String[]{"optionsImageView"}, (Drawable[]) null, (o9c) null, l8c.Ei));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(hx5 hx5Var) {
        int size = getMessagesController().U0().size();
        if ((size - 1 >= getMessagesController().r4.o1.f() && !getUserConfig().p()) || size >= getMessagesController().r4.p1.f()) {
            showDialog(new rh6(3, this.currentAccount, null, getParentActivity(), this));
        } else if (hx5Var != null) {
            ((ActionBarLayout) hx5Var).S(new go4(null, null));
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
            frameLayout.addView(undoView, mgf.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
            this.d.setTranslationY(-getBottomInset());
        }
        return this.d;
    }

    public final void l0(Context context, View view, int i) {
        eq4 eq4Var;
        if (i >= 0) {
            ArrayList arrayList = this.n;
            if (i >= arrayList.size() || (eq4Var = (eq4) arrayList.get(i)) == null) {
                return;
            }
            int i2 = eq4Var.a;
            if (i2 != 6) {
                if (i2 != 2) {
                    if (i2 == 4) {
                        j0(getParentLayout());
                        return;
                    }
                    return;
                }
                vp7 vp7Var = eq4Var.d;
                if (vp7Var == null || vp7Var.d()) {
                    return;
                }
                if (vp7Var.p) {
                    showDialog(new rh6(3, this.currentAccount, null, context, this));
                    return;
                } else {
                    presentFragment(new go4(vp7Var, null));
                    return;
                }
            }
            if (!getUserConfig().p()) {
                showDialog(new z19((org.telegram.ui.ActionBar.e) this, 35, true));
                return;
            }
            TLMethod_messages_toggleDialogFilterTags tLMethod_messages_toggleDialogFilterTags = new TLMethod_messages_toggleDialogFilterTags();
            tLMethod_messages_toggleDialogFilterTags.enabled = !getMessagesController().s4;
            pq7 messagesController = getMessagesController();
            boolean z = tLMethod_messages_toggleDialogFilterTags.enabled;
            SharedPreferences.Editor edit = messagesController.d4.edit();
            messagesController.s4 = z;
            edit.putBoolean("folderTags", z).apply();
            getConnectionsManager().sendRequest(tLMethod_messages_toggleDialogFilterTags, new q34(this, tLMethod_messages_toggleDialogFilterTags, (byte) 5));
            ((g5c) view).setChecked(getMessagesController().s4);
            gq4 gq4Var = this.b;
            int i3 = this.s;
            gq4Var.m(i3, this.w - i3);
        }
    }

    public final void m0(aq4 aq4Var) {
        if (!this.e) {
            if (aq4Var != null) {
                aq4Var.run();
                return;
            }
            return;
        }
        int i = 0;
        this.e = false;
        getNotificationCenter().k(j38.P2, new Object[0]);
        getMessagesStorage().C1();
        TLMethod_messages_updateDialogFiltersOrder tLMethod_messages_updateDialogFiltersOrder = new TLMethod_messages_updateDialogFiltersOrder();
        ArrayList U0 = getMessagesController().U0();
        int size = U0.size();
        while (i < size) {
            vp7 vp7Var = (vp7) U0.get(i);
            i = yz6.e(vp7Var.a, i, 1, tLMethod_messages_updateDialogFiltersOrder.order);
        }
        getConnectionsManager().sendRequest(tLMethod_messages_updateDialogFiltersOrder, new ug(aq4Var, (byte) 27));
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
        ArrayList U0 = getMessagesController().U0();
        byte b = 0;
        arrayList3.add(new eq4(1, false));
        if (!arrayList4.isEmpty() && U0.size() < 10) {
            int size = arrayList3.size();
            String M0 = xo6.M0(2131750639, null);
            eq4 eq4Var = new eq4(0, false);
            eq4Var.c = M0;
            arrayList3.add(eq4Var);
            for (int i = 0; i < arrayList4.size(); i++) {
                TLRPC.TL_dialogFilterSuggested tL_dialogFilterSuggested = (TLRPC.TL_dialogFilterSuggested) arrayList4.get(i);
                eq4 eq4Var2 = new eq4(5, false);
                eq4Var2.e = tL_dialogFilterSuggested;
                arrayList3.add(eq4Var2);
            }
            ew ewVar2 = this.a;
            if (ewVar2 != null) {
                ewVar2.O2.add(Long.valueOf(cn.y2(size, arrayList3.size() - 1)));
            }
            eq4 eq4Var3 = new eq4(3, false);
            eq4Var3.c = null;
            arrayList3.add(eq4Var3);
        }
        if (U0.isEmpty()) {
            this.w = -1;
            this.s = -1;
        } else {
            this.s = arrayList3.size();
            String M02 = xo6.M0(2131750614, null);
            eq4 eq4Var4 = new eq4(0, false);
            eq4Var4.c = M02;
            arrayList3.add(eq4Var4);
            this.r = arrayList3.size();
            for (int i2 = 0; i2 < U0.size(); i2++) {
                vp7 vp7Var = (vp7) U0.get(i2);
                eq4 eq4Var5 = new eq4(2, false);
                eq4Var5.d = vp7Var;
                arrayList3.add(eq4Var5);
                if (pq7.v1(this.currentAccount).s4 && ((vp7) U0.get(i2)).m >= 0) {
                    this.y = true;
                }
            }
            int size2 = arrayList3.size();
            this.w = size2;
            ew ewVar3 = this.a;
            if (ewVar3 != null) {
                ewVar3.O2.add(Long.valueOf(cn.y2(this.s, (size2 - 1) + (U0.size() >= getMessagesController().r4.p1.f() ? 0 : 1))));
            }
        }
        if (U0.size() < getMessagesController().r4.p1.f()) {
            String M03 = xo6.M0(2131751639, null);
            eq4 eq4Var6 = new eq4(4, false);
            eq4Var6.c = M03;
            arrayList3.add(eq4Var6);
        }
        eq4 eq4Var7 = new eq4(3, false);
        eq4Var7.c = null;
        arrayList3.add(eq4Var7);
        this.x = arrayList3.size();
        this.showTagsRow = arrayList3.size();
        String M04 = xo6.M0(2131750543, null);
        eq4 eq4Var8 = new eq4(6, false);
        eq4Var8.c = M04;
        arrayList3.add(eq4Var8);
        CharSequence R2 = !getUserConfig().p() ? cn.R2(xo6.M0(2131750541, null), l8c.F6, 2, new aq4(this, b), null) : xo6.M0(2131750542, null);
        eq4 eq4Var9 = new eq4(3, false);
        eq4Var9.c = R2;
        arrayList3.add(eq4Var9);
        gq4 gq4Var = this.b;
        if (gq4Var != null) {
            if (z) {
                gq4Var.E(arrayList2, arrayList3);
            } else {
                gq4Var.f();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        n0(false);
        getMessagesController().o3(true, null);
        getNotificationCenter().b(this, j38.P2);
        getNotificationCenter().b(this, j38.T2);
        if (getMessagesController().R0.isEmpty()) {
            getMessagesController().p3();
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, j38.P2);
        getNotificationCenter().n(this, j38.T2);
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
        gq4 gq4Var = this.b;
        if (gq4Var != null) {
            gq4Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
