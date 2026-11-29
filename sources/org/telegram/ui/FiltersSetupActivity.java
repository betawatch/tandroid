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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class FiltersSetupActivity extends org.telegram.ui.ActionBar.e implements kp7 {
    public fv a;
    public ni4 b;
    public hw5 c;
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
        hashSet.add(Integer.valueOf(brb.k7));
        hashSet.add(Integer.valueOf(brb.N6));
        hashSet.add(Integer.valueOf(brb.o6));
        hashSet.add(Integer.valueOf(brb.Li));
        hashSet.add(Integer.valueOf(brb.z6));
        hashSet.add(Integer.valueOf(brb.G6));
        hashSet.add(Integer.valueOf(brb.L6));
        hashSet.add(Integer.valueOf(brb.d7));
        hashSet.add(Integer.valueOf(brb.i6));
        hashSet.add(Integer.valueOf(brb.t8));
        hashSet.add(Integer.valueOf(brb.A8));
        hashSet.add(Integer.valueOf(brb.v8));
        hashSet.add(Integer.valueOf(brb.s8));
    }

    public final void c0(qm5 qm5Var) {
        int size = getMessagesController().U0().size();
        if ((size - 1 >= getMessagesController().m4.h1.f() && !getUserConfig().p()) || size >= getMessagesController().m4.i1.f()) {
            showDialog(new j66(3, this.currentAccount, null, getParentActivity(), this));
        } else if (qm5Var != null) {
            ((ActionBarLayout) qm5Var).S(new rg4(null, null));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(nd6.M0(2131750624, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new qh2(this, (byte) 18));
        qm5 qm5Var = this.parentLayout;
        if (qm5Var != null && ((ActionBarLayout) qm5Var).U0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        fv fvVar = new fv((byte) 21, context, (Object) this);
        this.a = fvVar;
        fvVar.t1();
        this.a.setClipChildren(false);
        hd3 hd3Var = new hd3();
        hd3Var.n(350L);
        hd3Var.o(r53.h);
        hd3Var.C = false;
        hd3Var.m = false;
        this.a.setItemAnimator(hd3Var);
        this.a.setSectionsDrawBackground(true);
        ((hd3) this.a.getItemAnimator()).C = false;
        this.a.setLayoutManager(new v66(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        hw5 hw5Var = new hw5(new jh4(this));
        this.c = hw5Var;
        hw5Var.h(this.a);
        frameLayout.addView(this.a, dve.c(-1.0f, -1));
        fv fvVar2 = this.a;
        ni4 ni4Var = new ni4(this, context);
        this.b = ni4Var;
        fvVar2.setAdapter(ni4Var);
        this.a.setOnItemClickListener(new z44(this, context, (byte) 2));
        if (this.f) {
            g0(false);
            this.f = false;
            this.a.x0(this.b.b() - 1);
            hm.d3(new hi4(this, b), 200L);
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
            frameLayout.addView(undoView, dve.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
            this.d.setTranslationY(-getBottomInset());
        }
        return this.d;
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.N2) {
            g0(true);
        } else if (i == op7.R2) {
            g0(true);
        }
    }

    public final void e0(Context context, View view, int i) {
        li4 li4Var;
        if (i >= 0) {
            ArrayList arrayList = this.n;
            if (i >= arrayList.size() || (li4Var = (li4) arrayList.get(i)) == null) {
                return;
            }
            int i2 = li4Var.a;
            byte b = 4;
            if (i2 != 6) {
                if (i2 != 2) {
                    if (i2 == 4) {
                        c0(getParentLayout());
                        return;
                    }
                    return;
                }
                ee7 ee7Var = li4Var.d;
                if (ee7Var == null || ee7Var.d()) {
                    return;
                }
                if (ee7Var.p) {
                    showDialog(new j66(3, this.currentAccount, null, context, this));
                    return;
                } else {
                    presentFragment(new rg4(ee7Var, null));
                    return;
                }
            }
            if (!getUserConfig().p()) {
                showDialog(new jn8((org.telegram.ui.ActionBar.e) this, 35, true));
                return;
            }
            TLRPC.TL_messages_toggleDialogFilterTags tL_messages_toggleDialogFilterTags = new TLRPC.TL_messages_toggleDialogFilterTags();
            tL_messages_toggleDialogFilterTags.enabled = !getMessagesController().n4;
            ye7 messagesController = getMessagesController();
            boolean z = tL_messages_toggleDialogFilterTags.enabled;
            SharedPreferences.Editor edit = messagesController.Y3.edit();
            messagesController.n4 = z;
            edit.putBoolean("folderTags", z).apply();
            getConnectionsManager().sendRequest(tL_messages_toggleDialogFilterTags, new sx3(this, tL_messages_toggleDialogFilterTags, b));
            ((xnb) view).setChecked(getMessagesController().n4);
            ni4 ni4Var = this.b;
            int i3 = this.s;
            ni4Var.l(i3, this.w - i3);
        }
    }

    public final void f0(hi4 hi4Var) {
        if (!this.e) {
            if (hi4Var != null) {
                hi4Var.run();
                return;
            }
            return;
        }
        int i = 0;
        this.e = false;
        getNotificationCenter().k(op7.N2, new Object[0]);
        getMessagesStorage().z1();
        TLRPC.TL_messages_updateDialogFiltersOrder tL_messages_updateDialogFiltersOrder = new TLRPC.TL_messages_updateDialogFiltersOrder();
        ArrayList U0 = getMessagesController().U0();
        int size = U0.size();
        while (i < size) {
            ee7 ee7Var = (ee7) U0.get(i);
            i = te4.g(ee7Var.a, i, 1, tL_messages_updateDialogFiltersOrder.order);
        }
        getConnectionsManager().sendRequest(tL_messages_updateDialogFiltersOrder, new zf(hi4Var, (byte) 28));
    }

    public final void g0(boolean z) {
        this.showTagsRow = -1;
        fv fvVar = this.a;
        if (fvVar != null) {
            ArrayList arrayList = fvVar.L2;
            if (arrayList == null) {
                fvVar.L2 = new ArrayList();
            } else {
                arrayList.clear();
            }
        }
        ArrayList arrayList2 = this.h;
        arrayList2.clear();
        ArrayList arrayList3 = this.n;
        arrayList2.addAll(arrayList3);
        arrayList3.clear();
        ArrayList arrayList4 = getMessagesController().M0;
        ArrayList U0 = getMessagesController().U0();
        byte b = 0;
        arrayList3.add(new li4(1, false));
        if (!arrayList4.isEmpty() && U0.size() < 10) {
            int size = arrayList3.size();
            String M0 = nd6.M0(2131750649, null);
            li4 li4Var = new li4(0, false);
            li4Var.c = M0;
            arrayList3.add(li4Var);
            for (int i = 0; i < arrayList4.size(); i++) {
                TLRPC.TL_dialogFilterSuggested tL_dialogFilterSuggested = (TLRPC.TL_dialogFilterSuggested) arrayList4.get(i);
                li4 li4Var2 = new li4(5, false);
                li4Var2.e = tL_dialogFilterSuggested;
                arrayList3.add(li4Var2);
            }
            fv fvVar2 = this.a;
            if (fvVar2 != null) {
                fvVar2.L2.add(Long.valueOf(hm.u2(size, arrayList3.size() - 1)));
            }
            li4 li4Var3 = new li4(3, false);
            li4Var3.c = null;
            arrayList3.add(li4Var3);
        }
        if (U0.isEmpty()) {
            this.w = -1;
            this.s = -1;
        } else {
            this.s = arrayList3.size();
            String M02 = nd6.M0(2131750624, null);
            li4 li4Var4 = new li4(0, false);
            li4Var4.c = M02;
            arrayList3.add(li4Var4);
            this.r = arrayList3.size();
            for (int i2 = 0; i2 < U0.size(); i2++) {
                ee7 ee7Var = (ee7) U0.get(i2);
                li4 li4Var5 = new li4(2, false);
                li4Var5.d = ee7Var;
                arrayList3.add(li4Var5);
                if (ye7.t1(this.currentAccount).n4 && ((ee7) U0.get(i2)).m >= 0) {
                    this.y = true;
                }
            }
            int size2 = arrayList3.size();
            this.w = size2;
            fv fvVar3 = this.a;
            if (fvVar3 != null) {
                fvVar3.L2.add(Long.valueOf(hm.u2(this.s, (size2 - 1) + (U0.size() >= getMessagesController().m4.i1.f() ? 0 : 1))));
            }
        }
        if (U0.size() < getMessagesController().m4.i1.f()) {
            String M03 = nd6.M0(2131751649, null);
            li4 li4Var6 = new li4(4, false);
            li4Var6.c = M03;
            arrayList3.add(li4Var6);
        }
        li4 li4Var7 = new li4(3, false);
        li4Var7.c = null;
        arrayList3.add(li4Var7);
        this.x = arrayList3.size();
        this.showTagsRow = arrayList3.size();
        String M04 = nd6.M0(2131750553, null);
        li4 li4Var8 = new li4(6, false);
        li4Var8.c = M04;
        arrayList3.add(li4Var8);
        CharSequence N2 = !getUserConfig().p() ? hm.N2(nd6.M0(2131750551, null), brb.L6, 2, new hi4(this, b), null) : nd6.M0(2131750552, null);
        li4 li4Var9 = new li4(3, false);
        li4Var9.c = N2;
        arrayList3.add(li4Var9);
        ni4 ni4Var = this.b;
        if (ni4Var != null) {
            if (z) {
                ni4Var.E(arrayList2, arrayList3);
            } else {
                ni4Var.f();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final u99 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new csb(this.a, 16, new Class[]{fh5.class, pi4.class, oi4.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.d6));
        arrayList.add(new csb(this.a, 196608, new Class[]{ji4.class}, new String[]{"optionsImageView"}, (Drawable[]) null, (bsb) null, brb.Mi));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        g0(false);
        getMessagesController().l3(true, null);
        getNotificationCenter().b(this, op7.N2);
        getNotificationCenter().b(this, op7.R2);
        if (getMessagesController().M0.isEmpty()) {
            getMessagesController().m3();
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, op7.N2);
        getNotificationCenter().n(this, op7.R2);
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
        ni4 ni4Var = this.b;
        if (ni4Var != null) {
            ni4Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
