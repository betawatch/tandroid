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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class FiltersSetupActivity extends org.telegram.ui.ActionBar.e implements fq7 {
    public pv a;
    public z71 b;
    public zv5 c;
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
        hashSet.add(Integer.valueOf(eve.e7));
        hashSet.add(Integer.valueOf(eve.H6));
        hashSet.add(Integer.valueOf(eve.i6));
        hashSet.add(Integer.valueOf(eve.Di));
        hashSet.add(Integer.valueOf(eve.t6));
        hashSet.add(Integer.valueOf(eve.A6));
        hashSet.add(Integer.valueOf(eve.F6));
        hashSet.add(Integer.valueOf(eve.X6));
        hashSet.add(Integer.valueOf(eve.c6));
        hashSet.add(Integer.valueOf(eve.n8));
        hashSet.add(Integer.valueOf(eve.u8));
        hashSet.add(Integer.valueOf(eve.p8));
        hashSet.add(Integer.valueOf(eve.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(md6.M0(2131750614, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new yf2(this, (byte) 19));
        hm5 hm5Var = this.parentLayout;
        if (hm5Var != null && ((ActionBarLayout) hm5Var).X0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        pv pvVar = new pv((byte) 21, context, (Object) this);
        this.a = pvVar;
        pvVar.z1();
        this.a.setClipChildren(false);
        wb3 wb3Var = new wb3();
        wb3Var.n(350L);
        wb3Var.o(q33.h);
        wb3Var.C = false;
        wb3Var.m = false;
        this.a.setItemAnimator(wb3Var);
        this.a.setSectionsDrawBackground(true);
        ((wb3) this.a.getItemAnimator()).C = false;
        this.a.setLayoutManager(new h66(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        zv5 zv5Var = new zv5(new xg4(this));
        this.c = zv5Var;
        zv5Var.h(this.a);
        frameLayout.addView(this.a, f2i.c(-1.0f, -1));
        pv pvVar2 = this.a;
        z71 z71Var = new z71(this, context, (byte) 2);
        this.b = z71Var;
        pvVar2.setAdapter(z71Var);
        this.a.setOnItemClickListener(new ju3(this, context, (byte) 4));
        if (this.f) {
            m0(false);
            this.f = false;
            this.a.B0(this.b.b() - 1);
            pm.i3(new rh4(this, b), 200L);
        }
        return this.fragmentView;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.P2) {
            m0(true);
        } else if (i == jq7.T2) {
            m0(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final a89 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new hwe(this.a, 16, new Class[]{bh5.class, zh4.class, yh4.class}, (Paint) null, (Drawable[]) null, (gwe) null, eve.X5));
        arrayList.add(new hwe(this.a, 196608, new Class[]{uh4.class}, new String[]{"optionsImageView"}, (Drawable[]) null, (gwe) null, eve.Ei));
        return arrayList;
    }

    public final void i0(hm5 hm5Var) {
        int size = getMessagesController().V0().size();
        if ((size - 1 >= getMessagesController().r4.r1.f() && !getUserConfig().p()) || size >= getMessagesController().r4.s1.f()) {
            showDialog(new u56(3, this.currentAccount, null, getParentActivity(), this));
        } else if (hm5Var != null) {
            ((ActionBarLayout) hm5Var).S(new fg4(null, null));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final UndoView j0() {
        if (getParentActivity() == null) {
            return null;
        }
        if (this.d == null) {
            FrameLayout frameLayout = (FrameLayout) this.fragmentView;
            UndoView undoView = new UndoView(getParentActivity());
            this.d = undoView;
            frameLayout.addView(undoView, f2i.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
            this.d.setTranslationY(-getBottomInset());
        }
        return this.d;
    }

    public final void k0(Context context, View view, int i) {
        wh4 wh4Var;
        if (i >= 0) {
            ArrayList arrayList = this.n;
            if (i >= arrayList.size() || (wh4Var = (wh4) arrayList.get(i)) == null) {
                return;
            }
            int i2 = wh4Var.a;
            if (i2 != 6) {
                if (i2 != 2) {
                    if (i2 == 4) {
                        i0(getParentLayout());
                        return;
                    }
                    return;
                }
                xc7 xc7Var = wh4Var.d;
                if (xc7Var == null || xc7Var.d()) {
                    return;
                }
                if (xc7Var.p) {
                    showDialog(new u56(3, this.currentAccount, null, context, this));
                    return;
                } else {
                    presentFragment(new fg4(xc7Var, null));
                    return;
                }
            }
            if (!getUserConfig().p()) {
                showDialog(new gn8((org.telegram.ui.ActionBar.e) this, 35, true));
                return;
            }
            yfe yfeVar = new yfe();
            yfeVar.enabled = !getMessagesController().s4;
            rd7 messagesController = getMessagesController();
            boolean z = yfeVar.enabled;
            SharedPreferences.Editor edit = messagesController.d4.edit();
            messagesController.s4 = z;
            edit.putBoolean("folderTags", z).apply();
            getConnectionsManager().sendRequest(yfeVar, new fx3(this, yfeVar, (byte) 5));
            ((ase) view).setChecked(getMessagesController().s4);
            z71 z71Var = this.b;
            int i3 = this.s;
            z71Var.m(i3, this.w - i3);
        }
    }

    public final void l0(rh4 rh4Var) {
        if (!this.e) {
            if (rh4Var != null) {
                rh4Var.run();
                return;
            }
            return;
        }
        int i = 0;
        this.e = false;
        getNotificationCenter().k(jq7.P2, new Object[0]);
        getMessagesStorage().E1();
        mge mgeVar = new mge();
        ArrayList V0 = getMessagesController().V0();
        int size = V0.size();
        while (i < size) {
            xc7 xc7Var = (xc7) V0.get(i);
            i = tm6.i(xc7Var.a, i, 1, mgeVar.order);
        }
        getConnectionsManager().sendRequest(mgeVar, new jg(rh4Var, (byte) 26));
    }

    public final void m0(boolean z) {
        this.showTagsRow = -1;
        pv pvVar = this.a;
        if (pvVar != null) {
            ArrayList arrayList = pvVar.O2;
            if (arrayList == null) {
                pvVar.O2 = new ArrayList();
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
        arrayList3.add(new wh4(1, false));
        if (!arrayList4.isEmpty() && V0.size() < 10) {
            int size = arrayList3.size();
            String M0 = md6.M0(2131750639, null);
            wh4 wh4Var = new wh4(0, false);
            wh4Var.c = M0;
            arrayList3.add(wh4Var);
            for (int i = 0; i < arrayList4.size(); i++) {
                mrb mrbVar = (mrb) arrayList4.get(i);
                wh4 wh4Var2 = new wh4(5, false);
                wh4Var2.e = mrbVar;
                arrayList3.add(wh4Var2);
            }
            pv pvVar2 = this.a;
            if (pvVar2 != null) {
                pvVar2.O2.add(Long.valueOf(pm.y2(size, arrayList3.size() - 1)));
            }
            wh4 wh4Var3 = new wh4(3, false);
            wh4Var3.c = null;
            arrayList3.add(wh4Var3);
        }
        if (V0.isEmpty()) {
            this.w = -1;
            this.s = -1;
        } else {
            this.s = arrayList3.size();
            String M02 = md6.M0(2131750614, null);
            wh4 wh4Var4 = new wh4(0, false);
            wh4Var4.c = M02;
            arrayList3.add(wh4Var4);
            this.r = arrayList3.size();
            for (int i2 = 0; i2 < V0.size(); i2++) {
                xc7 xc7Var = (xc7) V0.get(i2);
                wh4 wh4Var5 = new wh4(2, false);
                wh4Var5.d = xc7Var;
                arrayList3.add(wh4Var5);
                if (rd7.w1(this.currentAccount).s4 && ((xc7) V0.get(i2)).m >= 0) {
                    this.y = true;
                }
            }
            int size2 = arrayList3.size();
            this.w = size2;
            pv pvVar3 = this.a;
            if (pvVar3 != null) {
                pvVar3.O2.add(Long.valueOf(pm.y2(this.s, (size2 - 1) + (V0.size() >= getMessagesController().r4.s1.f() ? 0 : 1))));
            }
        }
        if (V0.size() < getMessagesController().r4.s1.f()) {
            String M03 = md6.M0(2131751639, null);
            wh4 wh4Var6 = new wh4(4, false);
            wh4Var6.c = M03;
            arrayList3.add(wh4Var6);
        }
        wh4 wh4Var7 = new wh4(3, false);
        wh4Var7.c = null;
        arrayList3.add(wh4Var7);
        this.x = arrayList3.size();
        this.showTagsRow = arrayList3.size();
        String M04 = md6.M0(2131750543, null);
        wh4 wh4Var8 = new wh4(6, false);
        wh4Var8.c = M04;
        arrayList3.add(wh4Var8);
        CharSequence S2 = !getUserConfig().p() ? pm.S2(md6.M0(2131750541, null), eve.F6, 2, new rh4(this, b), null) : md6.M0(2131750542, null);
        wh4 wh4Var9 = new wh4(3, false);
        wh4Var9.c = S2;
        arrayList3.add(wh4Var9);
        z71 z71Var = this.b;
        if (z71Var != null) {
            if (z) {
                z71Var.E(arrayList2, arrayList3);
            } else {
                z71Var.f();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        m0(false);
        getMessagesController().n3(true, null);
        getNotificationCenter().b(this, jq7.P2);
        getNotificationCenter().b(this, jq7.T2);
        if (getMessagesController().R0.isEmpty()) {
            getMessagesController().o3();
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, jq7.P2);
        getNotificationCenter().n(this, jq7.T2);
        l0(null);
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
        z71 z71Var = this.b;
        if (z71Var != null) {
            z71Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
