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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class LanguageSelectActivity extends org.telegram.ui.ActionBar.e implements m28 {
    public hc6 a;
    private int autoTranslationPosition;
    public pn9 b;
    public hc6 c;
    public v94 d;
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
        hashSet.add(Integer.valueOf(fqd.u6));
        hashSet.add(Integer.valueOf(fqd.A6));
        hashSet.add(Integer.valueOf(fqd.V6));
        hashSet.add(Integer.valueOf(fqd.X6));
        hashSet.add(Integer.valueOf(fqd.c6));
        hashSet.add(Integer.valueOf(fqd.n8));
        hashSet.add(Integer.valueOf(fqd.u8));
        hashSet.add(Integer.valueOf(fqd.p8));
        hashSet.add(Integer.valueOf(fqd.m8));
        hashSet.add(Integer.valueOf(fqd.X5));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        char c = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(oo6.M0(2131748696, null));
        ww5 ww5Var = this.parentLayout;
        if (ww5Var != null && ((ActionBarLayout) ww5Var).X0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new r46(this, b));
        v3b a = this.simpleActionBar.E().a(0, R.drawable.outline_header_search);
        a.N();
        a.H0 = new h40(this, (byte) 14);
        a.setSearchFieldHint(oo6.M0(2131745398, null));
        this.a = new hc6(this, context, false, 0 == true ? 1 : 0);
        this.c = new hc6(this, context, c == true ? 1 : 0, 0 == true ? 1 : 0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        v94 v94Var = new v94(context, null);
        this.d = v94Var;
        v94Var.setText(oo6.M0(2131747736, null));
        this.d.c();
        this.d.setShowAtCenter(true);
        pn9 pn9Var = new pn9(context, null);
        this.b = pn9Var;
        pn9Var.z1();
        this.b.setEmptyView(this.d);
        this.b.setLayoutManager(new vh6(1, false));
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        gc6 gc6Var = new gc6(this);
        gc6Var.n(400L);
        gc6Var.C = false;
        gc6Var.o(c93.h);
        this.b.setItemAnimator(gc6Var);
        frameLayout.addView(this.b, hyg.c(-1.0f, -1));
        frameLayout.addView(this.d, hyg.c(-1.0f, -1));
        this.b.setOnItemClickListener(new to4(this, (byte) 10));
        this.b.setOnItemLongClickListener(new s55((Object) this, (byte) 26));
        this.b.setOnScrollListener(new ss2(this, (byte) 25));
        return this.fragmentView;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != q28.H4 || this.a == null) {
            return;
        }
        m0();
        an.h3(new cc6(this, (byte) 1));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final pn9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new jrd(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.W6));
        arrayList.add(new jrd(this.b, 0, new Class[]{vb6.class}, new String[]{"checkImage"}, (Drawable[]) null, (ird) null, fqd.vi));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m0() {
        dc6 dc6Var = new dc6(oo6.D0().B, 0 == true ? 1 : 0);
        this.f = new ArrayList();
        this.h = new ArrayList(oo6.D0().K);
        ArrayList arrayList = oo6.D0().J;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            lo6 lo6Var = (lo6) arrayList.get(i);
            if (lo6Var.k != Integer.MAX_VALUE) {
                this.f.add(lo6Var);
            } else {
                this.h.add(lo6Var);
            }
        }
        Collections.sort(this.f, dc6Var);
        Collections.sort(this.h, dc6Var);
    }

    public final boolean n0() {
        return getMessagesController().o4.v();
    }

    public final boolean o0() {
        return getMessagesController().o4.t();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        oo6 D0 = oo6.D0();
        int i = this.currentAccount;
        byte b = 0;
        cc6 cc6Var = new cc6(this, b);
        String j0 = oo6.j0();
        if (wp7.w1(i).r4.J1.f() > 0) {
            if (wp7.g1().getBoolean("langpack_patched" + j0, false) || D0.Q) {
                return;
            }
            D0.Q = true;
            D0.Z0(i, null, true, new eo6(D0, j0, cc6Var, b));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        m0();
        oo6.D0().V0(this.currentAccount, false);
        q28.e().b(this, q28.H4);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        q28.e().n(this, q28.H4);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        hc6 hc6Var = this.a;
        if (hc6Var != null) {
            hc6Var.f();
        }
    }

    public final void p0() {
        this.simpleActionBar.y(true);
        v0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void q0(int i, View view) {
        lo6 lo6Var;
        byte b = 1;
        try {
            cnd cndVar = null;
            Object[] objArr = 0;
            if (view instanceof cnd) {
                boolean z = o0() || n0();
                int i2 = this.manualTranslationPosition;
                int i3 = q28.F1;
                if (i == i2) {
                    boolean z2 = !o0();
                    z7e z7eVar = getMessagesController().o4;
                    SharedPreferences.Editor edit = z7eVar.n.d4.edit();
                    z7eVar.s = Boolean.valueOf(z2);
                    edit.putBoolean("translate_button", z2).apply();
                    ((cnd) view).setChecked(z2);
                    q28.f(this.currentAccount).k(i3, new Object[0]);
                } else if (i == this.autoTranslationPosition) {
                    boolean n0 = n0();
                    boolean z3 = !n0;
                    if (!n0 && !getUserConfig().p()) {
                        showDialog(new w09((org.telegram.ui.ActionBar.e) this, 13, false));
                        return;
                    }
                    z7e z7eVar2 = getMessagesController().o4;
                    SharedPreferences.Editor edit2 = z7eVar2.n.d4.edit();
                    z7eVar2.r = Boolean.valueOf(z3);
                    edit2.putBoolean("translate_chat_button", z3).apply();
                    q28.f(this.currentAccount).k(i3, new Object[0]);
                    ((cnd) view).setChecked(z3);
                }
                boolean z4 = o0() || n0();
                if (z4 != z) {
                    int i4 = this.autoTranslationPosition;
                    if (i4 < 0) {
                        i4 = this.manualTranslationPosition;
                    }
                    for (int i5 = 0; i5 < this.b.getChildCount(); i5++) {
                        View childAt = this.b.getChildAt(i5);
                        this.b.getClass();
                        if (RecyclerView.U(childAt) == i4 && (childAt instanceof cnd)) {
                            cndVar = (cnd) childAt;
                        }
                    }
                    if (cndVar != null) {
                        cndVar.setDivider(z4);
                    }
                    hc6 hc6Var = this.a;
                    int i6 = i4 + 1;
                    if (z4) {
                        hc6Var.i(i6);
                        return;
                    } else {
                        hc6Var.s(i6);
                        return;
                    }
                }
                return;
            }
            if (view instanceof wod) {
                presentFragment(new nu9());
                return;
            }
            if (getParentActivity() == null || this.parentLayout == null || !(view instanceof bod)) {
                return;
            }
            Object[] objArr2 = this.b.getAdapter() == this.c;
            if (objArr2 == false) {
                i -= this.r;
            }
            if (objArr2 == true) {
                lo6Var = (lo6) this.e.get(i);
            } else if (this.h.isEmpty() || i < 0 || i >= this.h.size()) {
                if (!this.h.isEmpty()) {
                    i -= this.h.size() + 1;
                }
                lo6Var = (lo6) this.f.get(i);
            } else {
                lo6Var = (lo6) this.h.get(i);
            }
            lo6 lo6Var2 = lo6Var;
            if (lo6Var2 != null) {
                lo6 lo6Var3 = oo6.D0().B;
                boolean z5 = lo6Var3 == lo6Var2;
                df dfVar = new df(3, null, getParentActivity());
                if (!z5) {
                    dfVar.r(500L);
                }
                z7e z7eVar3 = getMessagesController().o4;
                z7eVar3.c.clear();
                z7eVar3.e.clear();
                int c = oo6.D0().c(lo6Var2, true, false, false, true, this.currentAccount, new an7((Object) this, (Object) dfVar, z5, (byte) 26));
                if (c != 0) {
                    dfVar.setOnCancelListener(new c31(c, b));
                }
                String str = lo6Var2.f;
                String str2 = lo6Var3.f;
                HashSet k0 = nu9.k0();
                HashSet hashSet = new HashSet(k0);
                if (k0.contains(str2) && !k0.contains(str)) {
                    Collection.-EL.removeIf(hashSet, new ec6(str2, objArr == true ? 1 : 0));
                }
                if (str != null && !"null".equals(str)) {
                    hashSet.add(str);
                }
                nu9.n0(hashSet, Boolean.FALSE);
                wp7.w1(this.currentAccount).o4.g();
                wp7.w1(this.currentAccount).o4.i();
                z7e.U = null;
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    public final void r0(lo6 lo6Var) {
        oo6 D0 = oo6.D0();
        int i = this.currentAccount;
        if (lo6Var.d != null) {
            if (!lo6Var.i() || lo6Var.k == Integer.MAX_VALUE) {
                if (D0.B == lo6Var) {
                    lo6 F0 = D0.z.getLanguage() != null ? D0.F0(D0.z.getLanguage()) : null;
                    if (F0 == null) {
                        F0 = D0.F0(oo6.H0(D0.z));
                    }
                    if (F0 == null) {
                        F0 = D0.F0("en");
                    }
                    D0.d(F0, true, false, i);
                }
                D0.K.remove(lo6Var);
                D0.L.remove(lo6Var);
                D0.M.remove(lo6Var.b());
                D0.O.remove(lo6Var);
                D0.J.remove(lo6Var);
                D0.N.remove(lo6Var.b());
                new File(lo6Var.d).delete();
                D0.a1();
                m0();
                ArrayList arrayList = this.e;
                if (arrayList != null) {
                    arrayList.remove(lo6Var);
                }
                hc6 hc6Var = this.a;
                if (hc6Var != null) {
                    hc6Var.f();
                }
                hc6 hc6Var2 = this.c;
                if (hc6Var2 != null) {
                    hc6Var2.f();
                }
            }
        }
    }

    public final boolean s0(int i, View view) {
        lo6 lo6Var;
        try {
            if (getParentActivity() != null && this.parentLayout != null && (view instanceof bod)) {
                boolean z = this.b.getAdapter() == this.c;
                if (!z) {
                    i -= this.r;
                }
                if (z) {
                    lo6Var = (lo6) this.e.get(i);
                } else if (this.h.isEmpty() || i < 0 || i >= this.h.size()) {
                    if (!this.h.isEmpty()) {
                        i -= this.h.size() + 1;
                    }
                    lo6Var = (lo6) this.f.get(i);
                } else {
                    lo6Var = (lo6) this.h.get(i);
                }
                if (lo6Var != null && lo6Var.d != null && (!lo6Var.i() || lo6Var.k == Integer.MAX_VALUE)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    df dfVar = alertDialog$Builder.a;
                    dfVar.V = oo6.M0(2131751454, null);
                    dfVar.X = an.X2(oo6.a0("DeleteLocalizationText", null, 2131751455, lo6Var.a));
                    alertDialog$Builder.j(oo6.M0(2131751521, null), new i04(this, lo6Var, (byte) 14));
                    alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                    showDialog(dfVar);
                    TextView textView = (TextView) dfVar.d(-1);
                    if (textView != null) {
                        hrd.X(textView, fqd.k7, null);
                    }
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            lk4.g(e, true);
            return true;
        }
    }

    public final /* synthetic */ void t0() {
        if (this.isPaused) {
            return;
        }
        v0();
    }

    public final void u0(String str) {
        if (str != null) {
            Utilities.g.b(new fc6(this, str, (byte) 0));
            return;
        }
        this.e = null;
        if (this.b != null) {
            this.d.setVisibility(8);
            this.b.setAdapter(this.a);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0() {
        if (this.simpleActionBar != null) {
            String M0 = oo6.M0(2131748696, null);
            if (!TextUtils.equals(this.simpleActionBar.getTitle(), M0)) {
                o3b o3bVar = this.simpleActionBar;
                c93 c93Var = c93.h;
                if (o3bVar.N()) {
                    o3bVar.c.f(M0, true, 350L, c93Var);
                } else {
                    o3bVar.setTitle(M0);
                }
            }
        }
        hc6 hc6Var = this.a;
        if (hc6Var != null) {
            hc6Var.m(0, hc6Var.b());
        }
    }
}
