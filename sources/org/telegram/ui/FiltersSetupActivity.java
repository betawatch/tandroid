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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class FiltersSetupActivity extends org.telegram.ui.ActionBar.e implements uv7 {
    public ov a;
    public dm4 b;
    public m16 c;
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
        hashSet.add(Integer.valueOf(aje.e7));
        hashSet.add(Integer.valueOf(aje.H6));
        hashSet.add(Integer.valueOf(aje.i6));
        hashSet.add(Integer.valueOf(aje.Di));
        hashSet.add(Integer.valueOf(aje.t6));
        hashSet.add(Integer.valueOf(aje.A6));
        hashSet.add(Integer.valueOf(aje.F6));
        hashSet.add(Integer.valueOf(aje.X6));
        hashSet.add(Integer.valueOf(aje.c6));
        hashSet.add(Integer.valueOf(aje.n8));
        hashSet.add(Integer.valueOf(aje.u8));
        hashSet.add(Integer.valueOf(aje.p8));
        hashSet.add(Integer.valueOf(aje.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(ki6.M0(2131750614, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new fi2(this, (byte) 18));
        jr5 jr5Var = this.parentLayout;
        if (jr5Var != null && ((ActionBarLayout) jr5Var).X0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        ov ovVar = new ov((byte) 21, context, (Object) this);
        this.a = ovVar;
        ovVar.z1();
        this.a.setClipChildren(false);
        qe3 qe3Var = new qe3();
        qe3Var.n(350L);
        qe3Var.o(h63.h);
        qe3Var.C = false;
        qe3Var.m = false;
        this.a.setItemAnimator(qe3Var);
        this.a.setSectionsDrawBackground(true);
        ((qe3) this.a.getItemAnimator()).C = false;
        this.a.setLayoutManager(new tb6(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        m16 m16Var = new m16(new al4(this));
        this.c = m16Var;
        m16Var.h(this.a);
        frameLayout.addView(this.a, nqh.c(-1.0f, -1));
        ov ovVar2 = this.a;
        dm4 dm4Var = new dm4(this, context);
        this.b = dm4Var;
        ovVar2.setAdapter(dm4Var);
        this.a.setOnItemClickListener(new ix3(this, context, (byte) 4));
        if (this.f) {
            o0(false);
            this.f = false;
            this.a.B0(this.b.b() - 1);
            nm.i3(new xl4(this, b), 200L);
        }
        return this.fragmentView;
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.P2) {
            o0(true);
        } else if (i == yv7.T2) {
            o0(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final kf9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new eke(this.a, 16, new Class[]{zl5.class, fm4.class, em4.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.X5));
        arrayList.add(new eke(this.a, 196608, new Class[]{zl4.class}, new String[]{"optionsImageView"}, (Drawable[]) null, (dke) null, aje.Ei));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void k0(jr5 jr5Var) {
        int size = getMessagesController().V0().size();
        if ((size - 1 >= getMessagesController().r4.p1.f() && !getUserConfig().p()) || size >= getMessagesController().r4.q1.f()) {
            showDialog(new gb6(3, this.currentAccount, null, getParentActivity(), this));
        } else if (jr5Var != null) {
            ((ActionBarLayout) jr5Var).S(new hk4(null, null));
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
            frameLayout.addView(undoView, nqh.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
            this.d.setTranslationY(-getBottomInset());
        }
        return this.d;
    }

    public final void m0(Context context, View view, int i) {
        bm4 bm4Var;
        if (i >= 0) {
            ArrayList arrayList = this.n;
            if (i >= arrayList.size() || (bm4Var = (bm4) arrayList.get(i)) == null) {
                return;
            }
            int i2 = bm4Var.a;
            if (i2 != 6) {
                if (i2 != 2) {
                    if (i2 == 4) {
                        k0(getParentLayout());
                        return;
                    }
                    return;
                }
                ni7 ni7Var = bm4Var.d;
                if (ni7Var == null || ni7Var.d()) {
                    return;
                }
                if (ni7Var.p) {
                    showDialog(new gb6(3, this.currentAccount, null, context, this));
                    return;
                } else {
                    presentFragment(new hk4(ni7Var, null));
                    return;
                }
            }
            if (!getUserConfig().p()) {
                showDialog(new lt8((org.telegram.ui.ActionBar.e) this, 35, true));
                return;
            }
            s3e s3eVar = new s3e();
            s3eVar.enabled = !getMessagesController().s4;
            gj7 messagesController = getMessagesController();
            boolean z = s3eVar.enabled;
            SharedPreferences.Editor edit = messagesController.d4.edit();
            messagesController.s4 = z;
            edit.putBoolean("folderTags", z).apply();
            getConnectionsManager().sendRequest(s3eVar, new i04(this, s3eVar, (byte) 5));
            ((xfe) view).setChecked(getMessagesController().s4);
            dm4 dm4Var = this.b;
            int i3 = this.s;
            dm4Var.m(i3, this.w - i3);
        }
    }

    public final void n0(xl4 xl4Var) {
        if (!this.e) {
            if (xl4Var != null) {
                xl4Var.run();
                return;
            }
            return;
        }
        int i = 0;
        this.e = false;
        getNotificationCenter().k(yv7.P2, new Object[0]);
        getMessagesStorage().D1();
        g4e g4eVar = new g4e();
        ArrayList V0 = getMessagesController().V0();
        int size = V0.size();
        while (i < size) {
            ni7 ni7Var = (ni7) V0.get(i);
            i = ss6.g(ni7Var.a, i, 1, g4eVar.order);
        }
        getConnectionsManager().sendRequest(g4eVar, new fg(xl4Var, (byte) 26));
    }

    public final void o0(boolean z) {
        this.showTagsRow = -1;
        ov ovVar = this.a;
        if (ovVar != null) {
            ArrayList arrayList = ovVar.O2;
            if (arrayList == null) {
                ovVar.O2 = new ArrayList();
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
        arrayList3.add(new bm4(1, false));
        if (!arrayList4.isEmpty() && V0.size() < 10) {
            int size = arrayList3.size();
            String M0 = ki6.M0(2131750639, null);
            bm4 bm4Var = new bm4(0, false);
            bm4Var.c = M0;
            arrayList3.add(bm4Var);
            for (int i = 0; i < arrayList4.size(); i++) {
                ayb aybVar = (ayb) arrayList4.get(i);
                bm4 bm4Var2 = new bm4(5, false);
                bm4Var2.e = aybVar;
                arrayList3.add(bm4Var2);
            }
            ov ovVar2 = this.a;
            if (ovVar2 != null) {
                ovVar2.O2.add(Long.valueOf(nm.y2(size, arrayList3.size() - 1)));
            }
            bm4 bm4Var3 = new bm4(3, false);
            bm4Var3.c = null;
            arrayList3.add(bm4Var3);
        }
        if (V0.isEmpty()) {
            this.w = -1;
            this.s = -1;
        } else {
            this.s = arrayList3.size();
            String M02 = ki6.M0(2131750614, null);
            bm4 bm4Var4 = new bm4(0, false);
            bm4Var4.c = M02;
            arrayList3.add(bm4Var4);
            this.r = arrayList3.size();
            for (int i2 = 0; i2 < V0.size(); i2++) {
                ni7 ni7Var = (ni7) V0.get(i2);
                bm4 bm4Var5 = new bm4(2, false);
                bm4Var5.d = ni7Var;
                arrayList3.add(bm4Var5);
                if (gj7.w1(this.currentAccount).s4 && ((ni7) V0.get(i2)).m >= 0) {
                    this.y = true;
                }
            }
            int size2 = arrayList3.size();
            this.w = size2;
            ov ovVar3 = this.a;
            if (ovVar3 != null) {
                ovVar3.O2.add(Long.valueOf(nm.y2(this.s, (size2 - 1) + (V0.size() >= getMessagesController().r4.q1.f() ? 0 : 1))));
            }
        }
        if (V0.size() < getMessagesController().r4.q1.f()) {
            String M03 = ki6.M0(2131751639, null);
            bm4 bm4Var6 = new bm4(4, false);
            bm4Var6.c = M03;
            arrayList3.add(bm4Var6);
        }
        bm4 bm4Var7 = new bm4(3, false);
        bm4Var7.c = null;
        arrayList3.add(bm4Var7);
        this.x = arrayList3.size();
        this.showTagsRow = arrayList3.size();
        String M04 = ki6.M0(2131750543, null);
        bm4 bm4Var8 = new bm4(6, false);
        bm4Var8.c = M04;
        arrayList3.add(bm4Var8);
        CharSequence S2 = !getUserConfig().p() ? nm.S2(ki6.M0(2131750541, null), aje.F6, 2, new xl4(this, b), null) : ki6.M0(2131750542, null);
        bm4 bm4Var9 = new bm4(3, false);
        bm4Var9.c = S2;
        arrayList3.add(bm4Var9);
        dm4 dm4Var = this.b;
        if (dm4Var != null) {
            if (z) {
                dm4Var.E(arrayList2, arrayList3);
            } else {
                dm4Var.f();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        o0(false);
        getMessagesController().p3(true, null);
        getNotificationCenter().b(this, yv7.P2);
        getNotificationCenter().b(this, yv7.T2);
        if (getMessagesController().R0.isEmpty()) {
            getMessagesController().q3();
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, yv7.P2);
        getNotificationCenter().n(this, yv7.T2);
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
        dm4 dm4Var = this.b;
        if (dm4Var != null) {
            dm4Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
