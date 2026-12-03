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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public class FiltersSetupActivity extends org.telegram.ui.ActionBar.e implements zr7 {
    public ru a;
    public ck4 b;
    public hy5 c;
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
        hashSet.add(Integer.valueOf(wtb.k7));
        hashSet.add(Integer.valueOf(wtb.N6));
        hashSet.add(Integer.valueOf(wtb.o6));
        hashSet.add(Integer.valueOf(wtb.Li));
        hashSet.add(Integer.valueOf(wtb.z6));
        hashSet.add(Integer.valueOf(wtb.G6));
        hashSet.add(Integer.valueOf(wtb.L6));
        hashSet.add(Integer.valueOf(wtb.d7));
        hashSet.add(Integer.valueOf(wtb.i6));
        hashSet.add(Integer.valueOf(wtb.t8));
        hashSet.add(Integer.valueOf(wtb.A8));
        hashSet.add(Integer.valueOf(wtb.v8));
        hashSet.add(Integer.valueOf(wtb.s8));
    }

    public final void c0(qo5 qo5Var) {
        int size = getMessagesController().T0().size();
        if ((size - 1 >= getMessagesController().l4.j1.f() && !getUserConfig().p()) || size >= getMessagesController().l4.k1.f()) {
            showDialog(new i86(3, this.currentAccount, null, getParentActivity(), this));
        } else if (qo5Var != null) {
            ((ActionBarLayout) qo5Var).S(new gi4(null, null));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(of6.M0(2131750648, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ep2(this, (byte) 17));
        qo5 qo5Var = this.parentLayout;
        if (qo5Var != null && ((ActionBarLayout) qo5Var).U0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        ru ruVar = new ru((byte) 21, context, (Object) this);
        this.a = ruVar;
        ruVar.y1();
        this.a.setClipChildren(false);
        yd3 yd3Var = new yd3();
        yd3Var.n(350L);
        yd3Var.o(j63.h);
        yd3Var.C = false;
        yd3Var.m = false;
        this.a.setItemAnimator(yd3Var);
        this.a.setSectionsDrawBackground(true);
        ((yd3) this.a.getItemAnimator()).C = false;
        this.a.setLayoutManager(new u86(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        hy5 hy5Var = new hy5(new yi4(this));
        this.c = hy5Var;
        hy5Var.h(this.a);
        frameLayout.addView(this.a, sye.c(-1.0f, -1));
        ru ruVar2 = this.a;
        ck4 ck4Var = new ck4(this, context);
        this.b = ck4Var;
        ruVar2.setAdapter(ck4Var);
        this.a.setOnItemClickListener(new x54(this, context, (byte) 2));
        if (this.f) {
            g0(false);
            this.f = false;
            this.a.z0(this.b.b() - 1);
            ol.e3(new wj4(this, b), 200L);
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
            frameLayout.addView(undoView, sye.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
            this.d.setTranslationY(-getBottomInset());
        }
        return this.d;
    }

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ds7.N2) {
            g0(true);
        } else if (i == ds7.R2) {
            g0(true);
        }
    }

    public final void e0(Context context, View view, int i) {
        ak4 ak4Var;
        if (i >= 0) {
            ArrayList arrayList = this.n;
            if (i >= arrayList.size() || (ak4Var = (ak4) arrayList.get(i)) == null) {
                return;
            }
            int i2 = ak4Var.a;
            byte b = 4;
            if (i2 != 6) {
                if (i2 != 2) {
                    if (i2 == 4) {
                        c0(getParentLayout());
                        return;
                    }
                    return;
                }
                eg7 eg7Var = ak4Var.d;
                if (eg7Var == null || eg7Var.d()) {
                    return;
                }
                if (eg7Var.p) {
                    showDialog(new i86(3, this.currentAccount, null, context, this));
                    return;
                } else {
                    presentFragment(new gi4(eg7Var, null));
                    return;
                }
            }
            if (!getUserConfig().p()) {
                showDialog(new cq8((org.telegram.ui.ActionBar.e) this, 35, true));
                return;
            }
            TLRPC.TL_messages_toggleDialogFilterTags tL_messages_toggleDialogFilterTags = new TLRPC.TL_messages_toggleDialogFilterTags();
            tL_messages_toggleDialogFilterTags.enabled = !getMessagesController().m4;
            yg7 messagesController = getMessagesController();
            boolean z = tL_messages_toggleDialogFilterTags.enabled;
            SharedPreferences.Editor edit = messagesController.Y3.edit();
            messagesController.m4 = z;
            edit.putBoolean("folderTags", z).apply();
            getConnectionsManager().sendRequest(tL_messages_toggleDialogFilterTags, new py3(this, tL_messages_toggleDialogFilterTags, b));
            ((tqb) view).setChecked(getMessagesController().m4);
            ck4 ck4Var = this.b;
            int i3 = this.s;
            ck4Var.m(i3, this.w - i3);
        }
    }

    public final void f0(wj4 wj4Var) {
        if (!this.e) {
            if (wj4Var != null) {
                wj4Var.run();
                return;
            }
            return;
        }
        int i = 0;
        this.e = false;
        getNotificationCenter().k(ds7.N2, new Object[0]);
        getMessagesStorage().z1();
        TLRPC.TL_messages_updateDialogFiltersOrder tL_messages_updateDialogFiltersOrder = new TLRPC.TL_messages_updateDialogFiltersOrder();
        ArrayList T0 = getMessagesController().T0();
        int size = T0.size();
        while (i < size) {
            eg7 eg7Var = (eg7) T0.get(i);
            i = ig4.g(eg7Var.a, i, 1, tL_messages_updateDialogFiltersOrder.order);
        }
        getConnectionsManager().sendRequest(tL_messages_updateDialogFiltersOrder, new ff(wj4Var, (byte) 28));
    }

    public final void g0(boolean z) {
        this.showTagsRow = -1;
        ru ruVar = this.a;
        if (ruVar != null) {
            ArrayList arrayList = ruVar.L2;
            if (arrayList == null) {
                ruVar.L2 = new ArrayList();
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
        ArrayList T0 = getMessagesController().T0();
        byte b = 0;
        arrayList3.add(new ak4(1, false));
        if (!arrayList4.isEmpty() && T0.size() < 10) {
            int size = arrayList3.size();
            String M0 = of6.M0(2131750673, null);
            ak4 ak4Var = new ak4(0, false);
            ak4Var.c = M0;
            arrayList3.add(ak4Var);
            for (int i = 0; i < arrayList4.size(); i++) {
                TLRPC.TL_dialogFilterSuggested tL_dialogFilterSuggested = (TLRPC.TL_dialogFilterSuggested) arrayList4.get(i);
                ak4 ak4Var2 = new ak4(5, false);
                ak4Var2.e = tL_dialogFilterSuggested;
                arrayList3.add(ak4Var2);
            }
            ru ruVar2 = this.a;
            if (ruVar2 != null) {
                ruVar2.L2.add(Long.valueOf(ol.v2(size, arrayList3.size() - 1)));
            }
            ak4 ak4Var3 = new ak4(3, false);
            ak4Var3.c = null;
            arrayList3.add(ak4Var3);
        }
        if (T0.isEmpty()) {
            this.w = -1;
            this.s = -1;
        } else {
            this.s = arrayList3.size();
            String M02 = of6.M0(2131750648, null);
            ak4 ak4Var4 = new ak4(0, false);
            ak4Var4.c = M02;
            arrayList3.add(ak4Var4);
            this.r = arrayList3.size();
            for (int i2 = 0; i2 < T0.size(); i2++) {
                eg7 eg7Var = (eg7) T0.get(i2);
                ak4 ak4Var5 = new ak4(2, false);
                ak4Var5.d = eg7Var;
                arrayList3.add(ak4Var5);
                if (yg7.s1(this.currentAccount).m4 && ((eg7) T0.get(i2)).m >= 0) {
                    this.y = true;
                }
            }
            int size2 = arrayList3.size();
            this.w = size2;
            ru ruVar3 = this.a;
            if (ruVar3 != null) {
                ruVar3.L2.add(Long.valueOf(ol.v2(this.s, (size2 - 1) + (T0.size() >= getMessagesController().l4.k1.f() ? 0 : 1))));
            }
        }
        if (T0.size() < getMessagesController().l4.k1.f()) {
            String M03 = of6.M0(2131751673, null);
            ak4 ak4Var6 = new ak4(4, false);
            ak4Var6.c = M03;
            arrayList3.add(ak4Var6);
        }
        ak4 ak4Var7 = new ak4(3, false);
        ak4Var7.c = null;
        arrayList3.add(ak4Var7);
        this.x = arrayList3.size();
        this.showTagsRow = arrayList3.size();
        String M04 = of6.M0(2131750577, null);
        ak4 ak4Var8 = new ak4(6, false);
        ak4Var8.c = M04;
        arrayList3.add(ak4Var8);
        CharSequence O2 = !getUserConfig().p() ? ol.O2(of6.M0(2131750575, null), wtb.L6, 2, new wj4(this, b), null) : of6.M0(2131750576, null);
        ak4 ak4Var9 = new ak4(3, false);
        ak4Var9.c = O2;
        arrayList3.add(ak4Var9);
        ck4 ck4Var = this.b;
        if (ck4Var != null) {
            if (z) {
                ck4Var.E(arrayList2, arrayList3);
            } else {
                ck4Var.f();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final lc9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new wub(this.a, 16, new Class[]{fj5.class, ek4.class, dk4.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.d6));
        arrayList.add(new wub(this.a, 196608, new Class[]{yj4.class}, new String[]{"optionsImageView"}, (Drawable[]) null, (vub) null, wtb.Mi));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        g0(false);
        getMessagesController().j3(true, null);
        getNotificationCenter().b(this, ds7.N2);
        getNotificationCenter().b(this, ds7.R2);
        if (getMessagesController().M0.isEmpty()) {
            getMessagesController().k3();
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, ds7.N2);
        getNotificationCenter().n(this, ds7.R2);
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
        ck4 ck4Var = this.b;
        if (ck4Var != null) {
            ck4Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
