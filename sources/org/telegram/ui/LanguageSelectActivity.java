package org.telegram.ui;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.Collection;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public class LanguageSelectActivity extends org.telegram.ui.ActionBar.e implements zr7 {
    public j36 a;
    private int autoTranslationPosition;
    public lc9 b;
    public j36 c;
    public e54 d;
    private int doNotTranslatePosition;
    public ArrayList e;
    public ArrayList f;
    public ArrayList h;
    private int manualTranslationPosition;
    public int n;
    public int r;

    public LanguageSelectActivity() {
        super(null);
        this.manualTranslationPosition = -1;
        this.autoTranslationPosition = -1;
        this.doNotTranslatePosition = -1;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(wtb.A6));
        hashSet.add(Integer.valueOf(wtb.G6));
        hashSet.add(Integer.valueOf(wtb.b7));
        hashSet.add(Integer.valueOf(wtb.d7));
        hashSet.add(Integer.valueOf(wtb.i6));
        hashSet.add(Integer.valueOf(wtb.t8));
        hashSet.add(Integer.valueOf(wtb.A8));
        hashSet.add(Integer.valueOf(wtb.v8));
        hashSet.add(Integer.valueOf(wtb.s8));
        hashSet.add(Integer.valueOf(wtb.d6));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        char c = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(of6.M0(2131748800, null));
        qo5 qo5Var = this.parentLayout;
        if (qo5Var != null && ((ActionBarLayout) qo5Var).U0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new xv5(this, b));
        hra a = this.simpleActionBar.E().a(0, R.drawable.outline_header_search);
        a.N();
        a.E0 = new o20(this, (byte) 14);
        a.setSearchFieldHint(of6.M0(2131745551, null));
        this.a = new j36(this, context, false, 0 == true ? 1 : 0);
        this.c = new j36(this, context, c == true ? 1 : 0, 0 == true ? 1 : 0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        e54 e54Var = new e54(context, null);
        this.d = e54Var;
        e54Var.setText(of6.M0(2131747885, null));
        this.d.c();
        this.d.setShowAtCenter(true);
        lc9 lc9Var = new lc9(context, null);
        this.b = lc9Var;
        lc9Var.y1();
        this.b.setEmptyView(this.d);
        this.b.setLayoutManager(new u86(1, false));
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        i36 i36Var = new i36(this);
        i36Var.n(400L);
        i36Var.C = false;
        i36Var.o(j63.h);
        this.b.setItemAnimator(i36Var);
        frameLayout.addView(this.b, sye.c(-1.0f, -1));
        frameLayout.addView(this.d, sye.c(-1.0f, -1));
        this.b.setOnItemClickListener(new uj4(this, (byte) 8));
        this.b.setOnItemLongClickListener(new n35((Object) this, (byte) 22));
        this.b.setOnScrollListener(new gq2(this, (byte) 23));
        return this.fragmentView;
    }

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != ds7.B4 || this.a == null) {
            return;
        }
        e0();
        ol.d3(new f36(this, (byte) 1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e0() {
        g36 g36Var = new g36(of6.D0().B, 0 == true ? 1 : 0);
        this.f = new ArrayList();
        this.h = new ArrayList(of6.D0().K);
        ArrayList arrayList = of6.D0().J;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            lf6 lf6Var = (lf6) arrayList.get(i);
            if (lf6Var.k != Integer.MAX_VALUE) {
                this.f.add(lf6Var);
            } else {
                this.h.add(lf6Var);
            }
        }
        Collections.sort(this.f, g36Var);
        Collections.sort(this.h, g36Var);
    }

    public final boolean f0() {
        return getMessagesController().j4.t();
    }

    public final boolean g0() {
        return getMessagesController().j4.r();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final lc9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new wub(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.c7));
        arrayList.add(new wub(this.b, 0, new Class[]{y26.class}, new String[]{"checkImage"}, (Drawable[]) null, (vub) null, wtb.Di));
        return arrayList;
    }

    public final void h0() {
        this.simpleActionBar.w(true);
        n0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void i0(int i, View view) {
        lf6 lf6Var;
        byte b = 1;
        try {
            tqb tqbVar = null;
            Object[] objArr = 0;
            if (view instanceof tqb) {
                boolean z = g0() || f0();
                int i2 = this.manualTranslationPosition;
                int i3 = ds7.D1;
                if (i == i2) {
                    boolean z2 = !g0();
                    yac yacVar = getMessagesController().j4;
                    SharedPreferences.Editor edit = yacVar.n.Y3.edit();
                    yacVar.s = Boolean.valueOf(z2);
                    edit.putBoolean("translate_button", z2).apply();
                    ((tqb) view).setChecked(z2);
                    ds7.f(this.currentAccount).k(i3, new Object[0]);
                } else if (i == this.autoTranslationPosition) {
                    boolean f0 = f0();
                    boolean z3 = !f0;
                    if (!f0 && !getUserConfig().p()) {
                        showDialog(new cq8((org.telegram.ui.ActionBar.e) this, 13, false));
                        return;
                    }
                    yac yacVar2 = getMessagesController().j4;
                    SharedPreferences.Editor edit2 = yacVar2.n.Y3.edit();
                    yacVar2.r = Boolean.valueOf(z3);
                    edit2.putBoolean("translate_chat_button", z3).apply();
                    ds7.f(this.currentAccount).k(i3, new Object[0]);
                    ((tqb) view).setChecked(z3);
                }
                boolean z4 = g0() || f0();
                if (z4 != z) {
                    int i4 = this.autoTranslationPosition;
                    if (i4 < 0) {
                        i4 = this.manualTranslationPosition;
                    }
                    for (int i5 = 0; i5 < this.b.getChildCount(); i5++) {
                        View childAt = this.b.getChildAt(i5);
                        this.b.getClass();
                        if (RecyclerView.S(childAt) == i4 && (childAt instanceof tqb)) {
                            tqbVar = (tqb) childAt;
                        }
                    }
                    if (tqbVar != null) {
                        tqbVar.setDivider(z4);
                    }
                    j36 j36Var = this.a;
                    int i6 = i4 + 1;
                    if (z4) {
                        j36Var.i(i6);
                        return;
                    } else {
                        j36Var.s(i6);
                        return;
                    }
                }
                return;
            }
            if (view instanceof nsb) {
                presentFragment(new oj9());
                return;
            }
            if (getParentActivity() == null || this.parentLayout == null || !(view instanceof srb)) {
                return;
            }
            Object[] objArr2 = this.b.getAdapter() == this.c;
            if (objArr2 == false) {
                i -= this.r;
            }
            if (objArr2 == true) {
                lf6Var = (lf6) this.e.get(i);
            } else if (this.h.isEmpty() || i < 0 || i >= this.h.size()) {
                if (!this.h.isEmpty()) {
                    i -= this.h.size() + 1;
                }
                lf6Var = (lf6) this.f.get(i);
            } else {
                lf6Var = (lf6) this.h.get(i);
            }
            lf6 lf6Var2 = lf6Var;
            if (lf6Var2 != null) {
                lf6 lf6Var3 = of6.D0().B;
                boolean z5 = lf6Var3 == lf6Var2;
                pd pdVar = new pd(3, null, getParentActivity());
                if (!z5) {
                    pdVar.q(500L);
                }
                yac yacVar3 = getMessagesController().j4;
                yacVar3.c.clear();
                yacVar3.e.clear();
                int c = of6.D0().c(lf6Var2, true, false, false, true, this.currentAccount, new ce7((Object) this, (Object) pdVar, z5, (byte) 25));
                if (c != 0) {
                    pdVar.setOnCancelListener(new h11(c, b));
                }
                String str = lf6Var2.f;
                String str2 = lf6Var3.f;
                HashSet c0 = oj9.c0();
                HashSet hashSet = new HashSet(c0);
                if (c0.contains(str2) && !c0.contains(str)) {
                    Collection.-EL.removeIf(hashSet, new h36(str2, objArr == true ? 1 : 0));
                }
                if (str != null && !"null".equals(str)) {
                    hashSet.add(str);
                }
                oj9.f0(hashSet, Boolean.FALSE);
                yg7.s1(this.currentAccount).j4.f();
                yg7.s1(this.currentAccount).j4.h();
                yac.P = null;
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(lf6 lf6Var) {
        of6 D0 = of6.D0();
        int i = this.currentAccount;
        if (lf6Var.d != null) {
            if (!lf6Var.i() || lf6Var.k == Integer.MAX_VALUE) {
                if (D0.B == lf6Var) {
                    lf6 F0 = D0.z.getLanguage() != null ? D0.F0(D0.z.getLanguage()) : null;
                    if (F0 == null) {
                        F0 = D0.F0(of6.H0(D0.z));
                    }
                    if (F0 == null) {
                        F0 = D0.F0("en");
                    }
                    D0.d(F0, true, false, i);
                }
                D0.K.remove(lf6Var);
                D0.L.remove(lf6Var);
                D0.M.remove(lf6Var.b());
                D0.O.remove(lf6Var);
                D0.J.remove(lf6Var);
                D0.N.remove(lf6Var.b());
                new File(lf6Var.d).delete();
                D0.a1();
                e0();
                ArrayList arrayList = this.e;
                if (arrayList != null) {
                    arrayList.remove(lf6Var);
                }
                j36 j36Var = this.a;
                if (j36Var != null) {
                    j36Var.f();
                }
                j36 j36Var2 = this.c;
                if (j36Var2 != null) {
                    j36Var2.f();
                }
            }
        }
    }

    public final boolean k0(int i, View view) {
        lf6 lf6Var;
        try {
            if (getParentActivity() != null && this.parentLayout != null && (view instanceof srb)) {
                boolean z = this.b.getAdapter() == this.c;
                if (!z) {
                    i -= this.r;
                }
                if (z) {
                    lf6Var = (lf6) this.e.get(i);
                } else if (this.h.isEmpty() || i < 0 || i >= this.h.size()) {
                    if (!this.h.isEmpty()) {
                        i -= this.h.size() + 1;
                    }
                    lf6Var = (lf6) this.f.get(i);
                } else {
                    lf6Var = (lf6) this.h.get(i);
                }
                if (lf6Var != null && lf6Var.d != null && (!lf6Var.i() || lf6Var.k == Integer.MAX_VALUE)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    pd pdVar = alertDialog$Builder.a;
                    pdVar.S = of6.M0(2131751488, null);
                    pdVar.U = ol.T2(of6.a0("DeleteLocalizationText", null, 2131751489, lf6Var.a));
                    alertDialog$Builder.j(of6.M0(2131751555, null), new x54(this, lf6Var, (byte) 10));
                    alertDialog$Builder.g(of6.M0(2131752562, null), null);
                    showDialog(pdVar);
                    TextView textView = (TextView) pdVar.c(-1);
                    if (textView != null) {
                        uub.X(textView, wtb.q7, null);
                    }
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            ue4.g(e, true);
            return true;
        }
    }

    public final /* synthetic */ void l0() {
        if (this.isPaused) {
            return;
        }
        n0();
    }

    public final void m0(String str) {
        if (str != null) {
            Utilities.g.c(new nk5(this, str, (byte) 17));
            return;
        }
        this.e = null;
        if (this.b != null) {
            this.d.setVisibility(8);
            this.b.setAdapter(this.a);
        }
    }

    public final void n0() {
        if (this.simpleActionBar != null) {
            String M0 = of6.M0(2131748800, null);
            if (!TextUtils.equals(this.simpleActionBar.getTitle(), M0)) {
                ara araVar = this.simpleActionBar;
                j63 j63Var = j63.h;
                if (araVar.O()) {
                    araVar.c.e(M0, true, 350L, j63Var);
                } else {
                    araVar.setTitle(M0);
                }
            }
        }
        j36 j36Var = this.a;
        if (j36Var != null) {
            j36Var.m(0, j36Var.b());
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        of6 D0 = of6.D0();
        int i = this.currentAccount;
        byte b = 0;
        f36 f36Var = new f36(this, b);
        String j0 = of6.j0();
        if (yg7.s1(i).l4.D1.f() > 0) {
            if (yg7.e1().getBoolean("langpack_patched" + j0, false) || D0.Q) {
                return;
            }
            D0.Q = true;
            D0.Z0(i, null, true, new ef6(D0, j0, f36Var, b));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        e0();
        of6.D0().V0(this.currentAccount, false);
        ds7.e().b(this, ds7.B4);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ds7.e().n(this, ds7.B4);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        j36 j36Var = this.a;
        if (j36Var != null) {
            j36Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
