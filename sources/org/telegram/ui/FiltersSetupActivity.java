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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class FiltersSetupActivity extends org.telegram.ui.ActionBar.e implements r18 {
    public ev a;
    public zo4 b;
    public e66 c;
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
        hashSet.add(Integer.valueOf(j6c.e7));
        hashSet.add(Integer.valueOf(j6c.H6));
        hashSet.add(Integer.valueOf(j6c.i6));
        hashSet.add(Integer.valueOf(j6c.Di));
        hashSet.add(Integer.valueOf(j6c.t6));
        hashSet.add(Integer.valueOf(j6c.A6));
        hashSet.add(Integer.valueOf(j6c.F6));
        hashSet.add(Integer.valueOf(j6c.X6));
        hashSet.add(Integer.valueOf(j6c.c6));
        hashSet.add(Integer.valueOf(j6c.n8));
        hashSet.add(Integer.valueOf(j6c.u8));
        hashSet.add(Integer.valueOf(j6c.p8));
        hashSet.add(Integer.valueOf(j6c.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(on6.M0(2131750650, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new xj2(this, (byte) 18));
        aw5 aw5Var = this.parentLayout;
        if (aw5Var != null && ((ActionBarLayout) aw5Var).X0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        ev evVar = new ev((byte) 21, context, (Object) this);
        this.a = evVar;
        evVar.y1();
        this.a.setClipChildren(false);
        pg3 pg3Var = new pg3();
        pg3Var.n(350L);
        pg3Var.o(i83.h);
        pg3Var.C = false;
        pg3Var.m = false;
        this.a.setItemAnimator(pg3Var);
        this.a.setSectionsDrawBackground(true);
        ((pg3) this.a.getItemAnimator()).C = false;
        this.a.setLayoutManager(new ug6(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        e66 e66Var = new e66(new vn4(this));
        this.c = e66Var;
        e66Var.h(this.a);
        frameLayout.addView(this.a, zdf.c(-1.0f, -1));
        ev evVar2 = this.a;
        zo4 zo4Var = new zo4(this, context);
        this.b = zo4Var;
        evVar2.setAdapter(zo4Var);
        this.a.setOnItemClickListener(new p34(this, context, (byte) 3));
        if (this.f) {
            n0(false);
            this.f = false;
            this.a.B0(this.b.b() - 1);
            cm.g3(new to4(this, b), 200L);
        }
        return this.fragmentView;
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.P2) {
            n0(true);
        } else if (i == v18.T2) {
            n0(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final bn9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new o7c(this.a, 16, new Class[]{qq5.class, bp4.class, ap4.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.X5));
        arrayList.add(new o7c(this.a, 196608, new Class[]{vo4.class}, new String[]{"optionsImageView"}, (Drawable[]) null, (n7c) null, j6c.Ei));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(aw5 aw5Var) {
        int size = getMessagesController().T0().size();
        if ((size - 1 >= getMessagesController().q4.j1.f() && !getUserConfig().p()) || size >= getMessagesController().q4.k1.f()) {
            showDialog(new ig6(3, this.currentAccount, null, getParentActivity(), this));
        } else if (aw5Var != null) {
            ((ActionBarLayout) aw5Var).R(new bn4(null, null));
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
            frameLayout.addView(undoView, zdf.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
            this.d.setTranslationY(-getBottomInset());
        }
        return this.d;
    }

    public final void l0(Context context, View view, int i) {
        xo4 xo4Var;
        if (i >= 0) {
            ArrayList arrayList = this.n;
            if (i >= arrayList.size() || (xo4Var = (xo4) arrayList.get(i)) == null) {
                return;
            }
            int i2 = xo4Var.a;
            byte b = 4;
            if (i2 != 6) {
                if (i2 != 2) {
                    if (i2 == 4) {
                        j0(getParentLayout());
                        return;
                    }
                    return;
                }
                ko7 ko7Var = xo4Var.d;
                if (ko7Var == null || ko7Var.d()) {
                    return;
                }
                if (ko7Var.p) {
                    showDialog(new ig6(3, this.currentAccount, null, context, this));
                    return;
                } else {
                    presentFragment(new bn4(ko7Var, null));
                    return;
                }
            }
            if (!getUserConfig().p()) {
                showDialog(new m09((org.telegram.ui.ActionBar.e) this, 35, true));
                return;
            }
            TLRPC.TL_messages_toggleDialogFilterTags tL_messages_toggleDialogFilterTags = new TLRPC.TL_messages_toggleDialogFilterTags();
            tL_messages_toggleDialogFilterTags.enabled = !getMessagesController().r4;
            ep7 messagesController = getMessagesController();
            boolean z = tL_messages_toggleDialogFilterTags.enabled;
            SharedPreferences.Editor edit = messagesController.d4.edit();
            messagesController.r4 = z;
            edit.putBoolean("folderTags", z).apply();
            getConnectionsManager().sendRequest(tL_messages_toggleDialogFilterTags, new i24(this, tL_messages_toggleDialogFilterTags, b));
            ((f3c) view).setChecked(getMessagesController().r4);
            zo4 zo4Var = this.b;
            int i3 = this.s;
            zo4Var.m(i3, this.w - i3);
        }
    }

    public final void m0(to4 to4Var) {
        if (!this.e) {
            if (to4Var != null) {
                to4Var.run();
                return;
            }
            return;
        }
        int i = 0;
        this.e = false;
        getNotificationCenter().k(v18.P2, new Object[0]);
        getMessagesStorage().C1();
        TLRPC.TL_messages_updateDialogFiltersOrder tL_messages_updateDialogFiltersOrder = new TLRPC.TL_messages_updateDialogFiltersOrder();
        ArrayList T0 = getMessagesController().T0();
        int size = T0.size();
        while (i < size) {
            ko7 ko7Var = (ko7) T0.get(i);
            i = ny6.e(ko7Var.a, i, 1, tL_messages_updateDialogFiltersOrder.order);
        }
        getConnectionsManager().sendRequest(tL_messages_updateDialogFiltersOrder, new uf(to4Var, (byte) 28));
    }

    public final void n0(boolean z) {
        this.showTagsRow = -1;
        ev evVar = this.a;
        if (evVar != null) {
            ArrayList arrayList = evVar.O2;
            if (arrayList == null) {
                evVar.O2 = new ArrayList();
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
        ArrayList T0 = getMessagesController().T0();
        byte b = 0;
        arrayList3.add(new xo4(1, false));
        if (!arrayList4.isEmpty() && T0.size() < 10) {
            int size = arrayList3.size();
            String M0 = on6.M0(2131750675, null);
            xo4 xo4Var = new xo4(0, false);
            xo4Var.c = M0;
            arrayList3.add(xo4Var);
            for (int i = 0; i < arrayList4.size(); i++) {
                TLRPC.TL_dialogFilterSuggested tL_dialogFilterSuggested = (TLRPC.TL_dialogFilterSuggested) arrayList4.get(i);
                xo4 xo4Var2 = new xo4(5, false);
                xo4Var2.e = tL_dialogFilterSuggested;
                arrayList3.add(xo4Var2);
            }
            ev evVar2 = this.a;
            if (evVar2 != null) {
                evVar2.O2.add(Long.valueOf(cm.x2(size, arrayList3.size() - 1)));
            }
            xo4 xo4Var3 = new xo4(3, false);
            xo4Var3.c = null;
            arrayList3.add(xo4Var3);
        }
        if (T0.isEmpty()) {
            this.w = -1;
            this.s = -1;
        } else {
            this.s = arrayList3.size();
            String M02 = on6.M0(2131750650, null);
            xo4 xo4Var4 = new xo4(0, false);
            xo4Var4.c = M02;
            arrayList3.add(xo4Var4);
            this.r = arrayList3.size();
            for (int i2 = 0; i2 < T0.size(); i2++) {
                ko7 ko7Var = (ko7) T0.get(i2);
                xo4 xo4Var5 = new xo4(2, false);
                xo4Var5.d = ko7Var;
                arrayList3.add(xo4Var5);
                if (ep7.s1(this.currentAccount).r4 && ((ko7) T0.get(i2)).m >= 0) {
                    this.y = true;
                }
            }
            int size2 = arrayList3.size();
            this.w = size2;
            ev evVar3 = this.a;
            if (evVar3 != null) {
                evVar3.O2.add(Long.valueOf(cm.x2(this.s, (size2 - 1) + (T0.size() >= getMessagesController().q4.k1.f() ? 0 : 1))));
            }
        }
        if (T0.size() < getMessagesController().q4.k1.f()) {
            String M03 = on6.M0(2131751675, null);
            xo4 xo4Var6 = new xo4(4, false);
            xo4Var6.c = M03;
            arrayList3.add(xo4Var6);
        }
        xo4 xo4Var7 = new xo4(3, false);
        xo4Var7.c = null;
        arrayList3.add(xo4Var7);
        this.x = arrayList3.size();
        this.showTagsRow = arrayList3.size();
        String M04 = on6.M0(2131750579, null);
        xo4 xo4Var8 = new xo4(6, false);
        xo4Var8.c = M04;
        arrayList3.add(xo4Var8);
        CharSequence Q2 = !getUserConfig().p() ? cm.Q2(on6.M0(2131750577, null), j6c.F6, 2, new to4(this, b), null) : on6.M0(2131750578, null);
        xo4 xo4Var9 = new xo4(3, false);
        xo4Var9.c = Q2;
        arrayList3.add(xo4Var9);
        zo4 zo4Var = this.b;
        if (zo4Var != null) {
            if (z) {
                zo4Var.E(arrayList2, arrayList3);
            } else {
                zo4Var.f();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        n0(false);
        getMessagesController().k3(true, null);
        getNotificationCenter().b(this, v18.P2);
        getNotificationCenter().b(this, v18.T2);
        if (getMessagesController().R0.isEmpty()) {
            getMessagesController().l3();
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, v18.P2);
        getNotificationCenter().n(this, v18.T2);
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
        zo4 zo4Var = this.b;
        if (zo4Var != null) {
            zo4Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
