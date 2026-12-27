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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public class FiltersSetupActivity extends org.telegram.ui.ActionBar.e implements a38 {
    public cw a;
    public xp4 b;
    public e76 c;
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
        hashSet.add(Integer.valueOf(ord.e7));
        hashSet.add(Integer.valueOf(ord.H6));
        hashSet.add(Integer.valueOf(ord.i6));
        hashSet.add(Integer.valueOf(ord.Di));
        hashSet.add(Integer.valueOf(ord.t6));
        hashSet.add(Integer.valueOf(ord.A6));
        hashSet.add(Integer.valueOf(ord.F6));
        hashSet.add(Integer.valueOf(ord.X6));
        hashSet.add(Integer.valueOf(ord.c6));
        hashSet.add(Integer.valueOf(ord.n8));
        hashSet.add(Integer.valueOf(ord.u8));
        hashSet.add(Integer.valueOf(ord.p8));
        hashSet.add(Integer.valueOf(ord.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(qo6.M0(2131750614, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new sk2(this, (byte) 18));
        yw5 yw5Var = this.parentLayout;
        if (yw5Var != null && ((ActionBarLayout) yw5Var).X0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        cw cwVar = new cw((byte) 21, context, (Object) this);
        this.a = cwVar;
        cwVar.z1();
        this.a.setClipChildren(false);
        lh3 lh3Var = new lh3();
        lh3Var.n(350L);
        lh3Var.o(d93.h);
        lh3Var.C = false;
        lh3Var.m = false;
        this.a.setItemAnimator(lh3Var);
        this.a.setSectionsDrawBackground(true);
        ((lh3) this.a.getItemAnimator()).C = false;
        this.a.setLayoutManager(new xh6(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        e76 e76Var = new e76(new ro4(this));
        this.c = e76Var;
        e76Var.h(this.a);
        frameLayout.addView(this.a, tzg.c(-1.0f, -1));
        cw cwVar2 = this.a;
        xp4 xp4Var = new xp4(this, context);
        this.b = xp4Var;
        cwVar2.setAdapter(xp4Var);
        this.a.setOnItemClickListener(new j04(this, context, (byte) 4));
        if (this.f) {
            o0(false);
            this.f = false;
            this.a.B0(this.b.b() - 1);
            an.i3(new rp4(this, b), 200L);
        }
        return this.fragmentView;
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.P2) {
            o0(true);
        } else if (i == e38.T2) {
            o0(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final oo9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ssd(this.a, 16, new Class[]{or5.class, zp4.class, yp4.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.X5));
        arrayList.add(new ssd(this.a, 196608, new Class[]{tp4.class}, new String[]{"optionsImageView"}, (Drawable[]) null, (rsd) null, ord.Ei));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void k0(yw5 yw5Var) {
        int size = getMessagesController().V0().size();
        if ((size - 1 >= getMessagesController().r4.q1.f() && !getUserConfig().p()) || size >= getMessagesController().r4.r1.f()) {
            showDialog(new kh6(3, this.currentAccount, null, getParentActivity(), this));
        } else if (yw5Var != null) {
            ((ActionBarLayout) yw5Var).S(new zn4(null, null));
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
            frameLayout.addView(undoView, tzg.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
            this.d.setTranslationY(-getBottomInset());
        }
        return this.d;
    }

    public final void m0(Context context, View view, int i) {
        vp4 vp4Var;
        if (i >= 0) {
            ArrayList arrayList = this.n;
            if (i >= arrayList.size() || (vp4Var = (vp4) arrayList.get(i)) == null) {
                return;
            }
            int i2 = vp4Var.a;
            if (i2 != 6) {
                if (i2 != 2) {
                    if (i2 == 4) {
                        k0(getParentLayout());
                        return;
                    }
                    return;
                }
                qp7 qp7Var = vp4Var.d;
                if (qp7Var == null || qp7Var.d()) {
                    return;
                }
                if (qp7Var.p) {
                    showDialog(new kh6(3, this.currentAccount, null, context, this));
                    return;
                } else {
                    presentFragment(new zn4(qp7Var, null));
                    return;
                }
            }
            if (!getUserConfig().p()) {
                showDialog(new w19((org.telegram.ui.ActionBar.e) this, 35, true));
                return;
            }
            ubd ubdVar = new ubd();
            ubdVar.enabled = !getMessagesController().s4;
            kq7 messagesController = getMessagesController();
            boolean z = ubdVar.enabled;
            SharedPreferences.Editor edit = messagesController.d4.edit();
            messagesController.s4 = z;
            edit.putBoolean("folderTags", z).apply();
            getConnectionsManager().sendRequest(ubdVar, new l34(this, ubdVar, (byte) 5));
            ((lod) view).setChecked(getMessagesController().s4);
            xp4 xp4Var = this.b;
            int i3 = this.s;
            xp4Var.m(i3, this.w - i3);
        }
    }

    public final void n0(rp4 rp4Var) {
        if (!this.e) {
            if (rp4Var != null) {
                rp4Var.run();
                return;
            }
            return;
        }
        int i = 0;
        this.e = false;
        getNotificationCenter().k(e38.P2, new Object[0]);
        getMessagesStorage().D1();
        icd icdVar = new icd();
        ArrayList V0 = getMessagesController().V0();
        int size = V0.size();
        while (i < size) {
            qp7 qp7Var = (qp7) V0.get(i);
            i = qz6.f(qp7Var.a, i, 1, icdVar.order);
        }
        getConnectionsManager().sendRequest(icdVar, new sg(rp4Var, (byte) 27));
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
        arrayList3.add(new vp4(1, false));
        if (!arrayList4.isEmpty() && V0.size() < 10) {
            int size = arrayList3.size();
            String M0 = qo6.M0(2131750639, null);
            vp4 vp4Var = new vp4(0, false);
            vp4Var.c = M0;
            arrayList3.add(vp4Var);
            for (int i = 0; i < arrayList4.size(); i++) {
                n2c n2cVar = (n2c) arrayList4.get(i);
                vp4 vp4Var2 = new vp4(5, false);
                vp4Var2.e = n2cVar;
                arrayList3.add(vp4Var2);
            }
            cw cwVar2 = this.a;
            if (cwVar2 != null) {
                cwVar2.O2.add(Long.valueOf(an.y2(size, arrayList3.size() - 1)));
            }
            vp4 vp4Var3 = new vp4(3, false);
            vp4Var3.c = null;
            arrayList3.add(vp4Var3);
        }
        if (V0.isEmpty()) {
            this.w = -1;
            this.s = -1;
        } else {
            this.s = arrayList3.size();
            String M02 = qo6.M0(2131750614, null);
            vp4 vp4Var4 = new vp4(0, false);
            vp4Var4.c = M02;
            arrayList3.add(vp4Var4);
            this.r = arrayList3.size();
            for (int i2 = 0; i2 < V0.size(); i2++) {
                qp7 qp7Var = (qp7) V0.get(i2);
                vp4 vp4Var5 = new vp4(2, false);
                vp4Var5.d = qp7Var;
                arrayList3.add(vp4Var5);
                if (kq7.w1(this.currentAccount).s4 && ((qp7) V0.get(i2)).m >= 0) {
                    this.y = true;
                }
            }
            int size2 = arrayList3.size();
            this.w = size2;
            cw cwVar3 = this.a;
            if (cwVar3 != null) {
                cwVar3.O2.add(Long.valueOf(an.y2(this.s, (size2 - 1) + (V0.size() >= getMessagesController().r4.r1.f() ? 0 : 1))));
            }
        }
        if (V0.size() < getMessagesController().r4.r1.f()) {
            String M03 = qo6.M0(2131751639, null);
            vp4 vp4Var6 = new vp4(4, false);
            vp4Var6.c = M03;
            arrayList3.add(vp4Var6);
        }
        vp4 vp4Var7 = new vp4(3, false);
        vp4Var7.c = null;
        arrayList3.add(vp4Var7);
        this.x = arrayList3.size();
        this.showTagsRow = arrayList3.size();
        String M04 = qo6.M0(2131750543, null);
        vp4 vp4Var8 = new vp4(6, false);
        vp4Var8.c = M04;
        arrayList3.add(vp4Var8);
        CharSequence S2 = !getUserConfig().p() ? an.S2(qo6.M0(2131750541, null), ord.F6, 2, new rp4(this, b), null) : qo6.M0(2131750542, null);
        vp4 vp4Var9 = new vp4(3, false);
        vp4Var9.c = S2;
        arrayList3.add(vp4Var9);
        xp4 xp4Var = this.b;
        if (xp4Var != null) {
            if (z) {
                xp4Var.E(arrayList2, arrayList3);
            } else {
                xp4Var.f();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        o0(false);
        getMessagesController().p3(true, null);
        getNotificationCenter().b(this, e38.P2);
        getNotificationCenter().b(this, e38.T2);
        if (getMessagesController().R0.isEmpty()) {
            getMessagesController().q3();
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, e38.P2);
        getNotificationCenter().n(this, e38.T2);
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
        xp4 xp4Var = this.b;
        if (xp4Var != null) {
            xp4Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
