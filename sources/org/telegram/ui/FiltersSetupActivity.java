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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class FiltersSetupActivity extends org.telegram.ui.ActionBar.e implements m28 {
    public cw a;
    public wp4 b;
    public c76 c;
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
        hashSet.add(Integer.valueOf(fqd.e7));
        hashSet.add(Integer.valueOf(fqd.H6));
        hashSet.add(Integer.valueOf(fqd.i6));
        hashSet.add(Integer.valueOf(fqd.Di));
        hashSet.add(Integer.valueOf(fqd.t6));
        hashSet.add(Integer.valueOf(fqd.A6));
        hashSet.add(Integer.valueOf(fqd.F6));
        hashSet.add(Integer.valueOf(fqd.X6));
        hashSet.add(Integer.valueOf(fqd.c6));
        hashSet.add(Integer.valueOf(fqd.n8));
        hashSet.add(Integer.valueOf(fqd.u8));
        hashSet.add(Integer.valueOf(fqd.p8));
        hashSet.add(Integer.valueOf(fqd.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(oo6.M0(2131750614, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new rk2(this, (byte) 18));
        ww5 ww5Var = this.parentLayout;
        if (ww5Var != null && ((ActionBarLayout) ww5Var).X0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        cw cwVar = new cw((byte) 21, context, (Object) this);
        this.a = cwVar;
        cwVar.z1();
        this.a.setClipChildren(false);
        kh3 kh3Var = new kh3();
        kh3Var.n(350L);
        kh3Var.o(c93.h);
        kh3Var.C = false;
        kh3Var.m = false;
        this.a.setItemAnimator(kh3Var);
        this.a.setSectionsDrawBackground(true);
        ((kh3) this.a.getItemAnimator()).C = false;
        this.a.setLayoutManager(new vh6(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        c76 c76Var = new c76(new qo4(this));
        this.c = c76Var;
        c76Var.h(this.a);
        frameLayout.addView(this.a, hyg.c(-1.0f, -1));
        cw cwVar2 = this.a;
        wp4 wp4Var = new wp4(this, context);
        this.b = wp4Var;
        cwVar2.setAdapter(wp4Var);
        this.a.setOnItemClickListener(new i04(this, context, (byte) 4));
        if (this.f) {
            o0(false);
            this.f = false;
            this.a.B0(this.b.b() - 1);
            an.i3(new qp4(this, b), 200L);
        }
        return this.fragmentView;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.P2) {
            o0(true);
        } else if (i == q28.T2) {
            o0(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final pn9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new jrd(this.a, 16, new Class[]{mr5.class, yp4.class, xp4.class}, (Paint) null, (Drawable[]) null, (ird) null, fqd.X5));
        arrayList.add(new jrd(this.a, 196608, new Class[]{sp4.class}, new String[]{"optionsImageView"}, (Drawable[]) null, (ird) null, fqd.Ei));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void k0(ww5 ww5Var) {
        int size = getMessagesController().V0().size();
        if ((size - 1 >= getMessagesController().r4.p1.f() && !getUserConfig().p()) || size >= getMessagesController().r4.q1.f()) {
            showDialog(new ih6(3, this.currentAccount, null, getParentActivity(), this));
        } else if (ww5Var != null) {
            ((ActionBarLayout) ww5Var).S(new yn4(null, null));
        }
    }

    public final UndoView l0() {
        if (getParentActivity() == null) {
            return null;
        }
        if (this.d == null) {
            FrameLayout frameLayout = (FrameLayout) this.fragmentView;
            UndoView undoView = new UndoView(getParentActivity());
            this.d = undoView;
            frameLayout.addView(undoView, hyg.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
            this.d.setTranslationY(-getBottomInset());
        }
        return this.d;
    }

    public final void m0(Context context, View view, int i) {
        up4 up4Var;
        if (i >= 0) {
            ArrayList arrayList = this.n;
            if (i >= arrayList.size() || (up4Var = (up4) arrayList.get(i)) == null) {
                return;
            }
            int i2 = up4Var.a;
            if (i2 != 6) {
                if (i2 != 2) {
                    if (i2 == 4) {
                        k0(getParentLayout());
                        return;
                    }
                    return;
                }
                cp7 cp7Var = up4Var.d;
                if (cp7Var == null || cp7Var.d()) {
                    return;
                }
                if (cp7Var.p) {
                    showDialog(new ih6(3, this.currentAccount, null, context, this));
                    return;
                } else {
                    presentFragment(new yn4(cp7Var, null));
                    return;
                }
            }
            if (!getUserConfig().p()) {
                showDialog(new w09((org.telegram.ui.ActionBar.e) this, 35, true));
                return;
            }
            kad kadVar = new kad();
            kadVar.enabled = !getMessagesController().s4;
            wp7 messagesController = getMessagesController();
            boolean z = kadVar.enabled;
            SharedPreferences.Editor edit = messagesController.d4.edit();
            messagesController.s4 = z;
            edit.putBoolean("folderTags", z).apply();
            getConnectionsManager().sendRequest(kadVar, new k34(this, kadVar, (byte) 5));
            ((cnd) view).setChecked(getMessagesController().s4);
            wp4 wp4Var = this.b;
            int i3 = this.s;
            wp4Var.m(i3, this.w - i3);
        }
    }

    public final void n0(qp4 qp4Var) {
        if (!this.e) {
            if (qp4Var != null) {
                qp4Var.run();
                return;
            }
            return;
        }
        int i = 0;
        this.e = false;
        getNotificationCenter().k(q28.P2, new Object[0]);
        getMessagesStorage().D1();
        yad yadVar = new yad();
        ArrayList V0 = getMessagesController().V0();
        int size = V0.size();
        while (i < size) {
            cp7 cp7Var = (cp7) V0.get(i);
            i = cz6.f(cp7Var.a, i, 1, yadVar.order);
        }
        getConnectionsManager().sendRequest(yadVar, new sg(qp4Var, (byte) 27));
    }

    public final void o0(boolean z) {
        this.showTagsRow = -1;
        cw cwVar = this.a;
        if (cwVar != null) {
            ArrayList arrayList = cwVar.O2;
            if (arrayList == null) {
                cwVar.O2 = new ArrayList();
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
        arrayList3.add(new up4(1, false));
        if (!arrayList4.isEmpty() && V0.size() < 10) {
            int size = arrayList3.size();
            String M0 = oo6.M0(2131750639, null);
            up4 up4Var = new up4(0, false);
            up4Var.c = M0;
            arrayList3.add(up4Var);
            for (int i = 0; i < arrayList4.size(); i++) {
                g1c g1cVar = (g1c) arrayList4.get(i);
                up4 up4Var2 = new up4(5, false);
                up4Var2.e = g1cVar;
                arrayList3.add(up4Var2);
            }
            cw cwVar2 = this.a;
            if (cwVar2 != null) {
                cwVar2.O2.add(Long.valueOf(an.y2(size, arrayList3.size() - 1)));
            }
            up4 up4Var3 = new up4(3, false);
            up4Var3.c = null;
            arrayList3.add(up4Var3);
        }
        if (V0.isEmpty()) {
            this.w = -1;
            this.s = -1;
        } else {
            this.s = arrayList3.size();
            String M02 = oo6.M0(2131750614, null);
            up4 up4Var4 = new up4(0, false);
            up4Var4.c = M02;
            arrayList3.add(up4Var4);
            this.r = arrayList3.size();
            for (int i2 = 0; i2 < V0.size(); i2++) {
                cp7 cp7Var = (cp7) V0.get(i2);
                up4 up4Var5 = new up4(2, false);
                up4Var5.d = cp7Var;
                arrayList3.add(up4Var5);
                if (wp7.w1(this.currentAccount).s4 && ((cp7) V0.get(i2)).m >= 0) {
                    this.y = true;
                }
            }
            int size2 = arrayList3.size();
            this.w = size2;
            cw cwVar3 = this.a;
            if (cwVar3 != null) {
                cwVar3.O2.add(Long.valueOf(an.y2(this.s, (size2 - 1) + (V0.size() >= getMessagesController().r4.q1.f() ? 0 : 1))));
            }
        }
        if (V0.size() < getMessagesController().r4.q1.f()) {
            String M03 = oo6.M0(2131751639, null);
            up4 up4Var6 = new up4(4, false);
            up4Var6.c = M03;
            arrayList3.add(up4Var6);
        }
        up4 up4Var7 = new up4(3, false);
        up4Var7.c = null;
        arrayList3.add(up4Var7);
        this.x = arrayList3.size();
        this.showTagsRow = arrayList3.size();
        String M04 = oo6.M0(2131750543, null);
        up4 up4Var8 = new up4(6, false);
        up4Var8.c = M04;
        arrayList3.add(up4Var8);
        CharSequence S2 = !getUserConfig().p() ? an.S2(oo6.M0(2131750541, null), fqd.F6, 2, new qp4(this, b), null) : oo6.M0(2131750542, null);
        up4 up4Var9 = new up4(3, false);
        up4Var9.c = S2;
        arrayList3.add(up4Var9);
        wp4 wp4Var = this.b;
        if (wp4Var != null) {
            if (z) {
                wp4Var.E(arrayList2, arrayList3);
            } else {
                wp4Var.f();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        o0(false);
        getMessagesController().p3(true, null);
        getNotificationCenter().b(this, q28.P2);
        getNotificationCenter().b(this, q28.T2);
        if (getMessagesController().R0.isEmpty()) {
            getMessagesController().q3();
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, q28.P2);
        getNotificationCenter().n(this, q28.T2);
        n0(null);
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
        wp4 wp4Var = this.b;
        if (wp4Var != null) {
            wp4Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
