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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public class LanguageSelectActivity extends org.telegram.ui.ActionBar.e implements a38 {
    public jc6 a;
    private int autoTranslationPosition;
    public oo9 b;
    public jc6 c;
    public w94 d;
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
        hashSet.add(Integer.valueOf(ord.u6));
        hashSet.add(Integer.valueOf(ord.A6));
        hashSet.add(Integer.valueOf(ord.V6));
        hashSet.add(Integer.valueOf(ord.X6));
        hashSet.add(Integer.valueOf(ord.c6));
        hashSet.add(Integer.valueOf(ord.n8));
        hashSet.add(Integer.valueOf(ord.u8));
        hashSet.add(Integer.valueOf(ord.p8));
        hashSet.add(Integer.valueOf(ord.m8));
        hashSet.add(Integer.valueOf(ord.X5));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        char c = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(qo6.M0(2131748696, null));
        yw5 yw5Var = this.parentLayout;
        if (yw5Var != null && ((ActionBarLayout) yw5Var).X0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new t46(this, b));
        u4b a = this.simpleActionBar.E().a(0, R.drawable.outline_header_search);
        a.N();
        a.H0 = new h40(this, (byte) 14);
        a.setSearchFieldHint(qo6.M0(2131745398, null));
        this.a = new jc6(this, context, false, 0 == true ? 1 : 0);
        this.c = new jc6(this, context, c == true ? 1 : 0, 0 == true ? 1 : 0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        w94 w94Var = new w94(context, null);
        this.d = w94Var;
        w94Var.setText(qo6.M0(2131747736, null));
        this.d.c();
        this.d.setShowAtCenter(true);
        oo9 oo9Var = new oo9(context, null);
        this.b = oo9Var;
        oo9Var.z1();
        this.b.setEmptyView(this.d);
        this.b.setLayoutManager(new xh6(1, false));
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        ic6 ic6Var = new ic6(this);
        ic6Var.n(400L);
        ic6Var.C = false;
        ic6Var.o(d93.h);
        this.b.setItemAnimator(ic6Var);
        frameLayout.addView(this.b, tzg.c(-1.0f, -1));
        frameLayout.addView(this.d, tzg.c(-1.0f, -1));
        this.b.setOnItemClickListener(new uo4(this, (byte) 10));
        this.b.setOnItemLongClickListener(new t55((Object) this, (byte) 26));
        this.b.setOnScrollListener(new ts2(this, (byte) 25));
        return this.fragmentView;
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != e38.H4 || this.a == null) {
            return;
        }
        m0();
        an.h3(new ec6(this, (byte) 1));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final oo9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ssd(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.W6));
        arrayList.add(new ssd(this.b, 0, new Class[]{xb6.class}, new String[]{"checkImage"}, (Drawable[]) null, (rsd) null, ord.vi));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m0() {
        fc6 fc6Var = new fc6(qo6.D0().B, 0 == true ? 1 : 0);
        this.f = new ArrayList();
        this.h = new ArrayList(qo6.D0().K);
        ArrayList arrayList = qo6.D0().J;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            no6 no6Var = (no6) arrayList.get(i);
            if (no6Var.k != Integer.MAX_VALUE) {
                this.f.add(no6Var);
            } else {
                this.h.add(no6Var);
            }
        }
        Collections.sort(this.f, fc6Var);
        Collections.sort(this.h, fc6Var);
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
        qo6 D0 = qo6.D0();
        int i = this.currentAccount;
        byte b = 0;
        ec6 ec6Var = new ec6(this, b);
        String j0 = qo6.j0();
        if (kq7.w1(i).r4.K1.f() > 0) {
            if (kq7.g1().getBoolean("langpack_patched" + j0, false) || D0.Q) {
                return;
            }
            D0.Q = true;
            D0.Z0(i, null, true, new go6(D0, j0, ec6Var, b));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        m0();
        qo6.D0().V0(this.currentAccount, false);
        e38.e().b(this, e38.H4);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        e38.e().n(this, e38.H4);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        jc6 jc6Var = this.a;
        if (jc6Var != null) {
            jc6Var.f();
        }
    }

    public final void p0() {
        this.simpleActionBar.y(true);
        v0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void q0(int i, View view) {
        no6 no6Var;
        byte b = 1;
        try {
            lod lodVar = null;
            Object[] objArr = 0;
            if (view instanceof lod) {
                boolean z = o0() || n0();
                int i2 = this.manualTranslationPosition;
                int i3 = e38.F1;
                if (i == i2) {
                    boolean z2 = !o0();
                    l9e l9eVar = getMessagesController().o4;
                    SharedPreferences.Editor edit = l9eVar.n.d4.edit();
                    l9eVar.s = Boolean.valueOf(z2);
                    edit.putBoolean("translate_button", z2).apply();
                    ((lod) view).setChecked(z2);
                    e38.f(this.currentAccount).k(i3, new Object[0]);
                } else if (i == this.autoTranslationPosition) {
                    boolean n0 = n0();
                    boolean z3 = !n0;
                    if (!n0 && !getUserConfig().p()) {
                        showDialog(new w19((org.telegram.ui.ActionBar.e) this, 13, false));
                        return;
                    }
                    l9e l9eVar2 = getMessagesController().o4;
                    SharedPreferences.Editor edit2 = l9eVar2.n.d4.edit();
                    l9eVar2.r = Boolean.valueOf(z3);
                    edit2.putBoolean("translate_chat_button", z3).apply();
                    e38.f(this.currentAccount).k(i3, new Object[0]);
                    ((lod) view).setChecked(z3);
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
                        if (RecyclerView.U(childAt) == i4 && (childAt instanceof lod)) {
                            lodVar = (lod) childAt;
                        }
                    }
                    if (lodVar != null) {
                        lodVar.setDivider(z4);
                    }
                    jc6 jc6Var = this.a;
                    int i6 = i4 + 1;
                    if (z4) {
                        jc6Var.i(i6);
                        return;
                    } else {
                        jc6Var.s(i6);
                        return;
                    }
                }
                return;
            }
            if (view instanceof fqd) {
                presentFragment(new mv9());
                return;
            }
            if (getParentActivity() == null || this.parentLayout == null || !(view instanceof kpd)) {
                return;
            }
            Object[] objArr2 = this.b.getAdapter() == this.c;
            if (objArr2 == false) {
                i -= this.r;
            }
            if (objArr2 == true) {
                no6Var = (no6) this.e.get(i);
            } else if (this.h.isEmpty() || i < 0 || i >= this.h.size()) {
                if (!this.h.isEmpty()) {
                    i -= this.h.size() + 1;
                }
                no6Var = (no6) this.f.get(i);
            } else {
                no6Var = (no6) this.h.get(i);
            }
            no6 no6Var2 = no6Var;
            if (no6Var2 != null) {
                no6 no6Var3 = qo6.D0().B;
                boolean z5 = no6Var3 == no6Var2;
                df dfVar = new df(3, null, getParentActivity());
                if (!z5) {
                    dfVar.r(500L);
                }
                l9e l9eVar3 = getMessagesController().o4;
                l9eVar3.c.clear();
                l9eVar3.e.clear();
                int c = qo6.D0().c(no6Var2, true, false, false, true, this.currentAccount, new pn7((Object) this, (Object) dfVar, z5, (byte) 26));
                if (c != 0) {
                    dfVar.setOnCancelListener(new d31(c, b));
                }
                String str = no6Var2.f;
                String str2 = no6Var3.f;
                HashSet k0 = mv9.k0();
                HashSet hashSet = new HashSet(k0);
                if (k0.contains(str2) && !k0.contains(str)) {
                    Collection.-EL.removeIf(hashSet, new gc6(str2, objArr == true ? 1 : 0));
                }
                if (str != null && !"null".equals(str)) {
                    hashSet.add(str);
                }
                mv9.n0(hashSet, Boolean.FALSE);
                kq7.w1(this.currentAccount).o4.g();
                kq7.w1(this.currentAccount).o4.i();
                l9e.U = null;
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    public final void r0(no6 no6Var) {
        qo6 D0 = qo6.D0();
        int i = this.currentAccount;
        if (no6Var.d != null) {
            if (!no6Var.i() || no6Var.k == Integer.MAX_VALUE) {
                if (D0.B == no6Var) {
                    no6 F0 = D0.z.getLanguage() != null ? D0.F0(D0.z.getLanguage()) : null;
                    if (F0 == null) {
                        F0 = D0.F0(qo6.H0(D0.z));
                    }
                    if (F0 == null) {
                        F0 = D0.F0("en");
                    }
                    D0.d(F0, true, false, i);
                }
                D0.K.remove(no6Var);
                D0.L.remove(no6Var);
                D0.M.remove(no6Var.b());
                D0.O.remove(no6Var);
                D0.J.remove(no6Var);
                D0.N.remove(no6Var.b());
                new File(no6Var.d).delete();
                D0.a1();
                m0();
                ArrayList arrayList = this.e;
                if (arrayList != null) {
                    arrayList.remove(no6Var);
                }
                jc6 jc6Var = this.a;
                if (jc6Var != null) {
                    jc6Var.f();
                }
                jc6 jc6Var2 = this.c;
                if (jc6Var2 != null) {
                    jc6Var2.f();
                }
            }
        }
    }

    public final boolean s0(int i, View view) {
        no6 no6Var;
        try {
            if (getParentActivity() != null && this.parentLayout != null && (view instanceof kpd)) {
                boolean z = this.b.getAdapter() == this.c;
                if (!z) {
                    i -= this.r;
                }
                if (z) {
                    no6Var = (no6) this.e.get(i);
                } else if (this.h.isEmpty() || i < 0 || i >= this.h.size()) {
                    if (!this.h.isEmpty()) {
                        i -= this.h.size() + 1;
                    }
                    no6Var = (no6) this.f.get(i);
                } else {
                    no6Var = (no6) this.h.get(i);
                }
                if (no6Var != null && no6Var.d != null && (!no6Var.i() || no6Var.k == Integer.MAX_VALUE)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    df dfVar = alertDialog$Builder.a;
                    dfVar.V = qo6.M0(2131751454, null);
                    dfVar.X = an.X2(qo6.a0("DeleteLocalizationText", null, 2131751455, no6Var.a));
                    alertDialog$Builder.j(qo6.M0(2131751521, null), new j04(this, no6Var, (byte) 14));
                    alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                    showDialog(dfVar);
                    TextView textView = (TextView) dfVar.d(-1);
                    if (textView != null) {
                        qsd.X(textView, ord.k7, null);
                    }
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            mk4.g(e, true);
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
            Utilities.g.b(new hc6(this, str, (byte) 0));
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
            String M0 = qo6.M0(2131748696, null);
            if (!TextUtils.equals(this.simpleActionBar.getTitle(), M0)) {
                n4b n4bVar = this.simpleActionBar;
                d93 d93Var = d93.h;
                if (n4bVar.N()) {
                    n4bVar.c.f(M0, true, 350L, d93Var);
                } else {
                    n4bVar.setTitle(M0);
                }
            }
        }
        jc6 jc6Var = this.a;
        if (jc6Var != null) {
            jc6Var.m(0, jc6Var.b());
        }
    }
}
