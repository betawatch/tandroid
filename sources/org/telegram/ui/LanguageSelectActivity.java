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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public class LanguageSelectActivity extends org.telegram.ui.ActionBar.e implements as7 {
    public l36 a;
    private int autoTranslationPosition;
    public mc9 b;
    public l36 c;
    public f54 d;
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
        this.simpleActionBar.setTitle(qf6.M0(2131748800, null));
        so5 so5Var = this.parentLayout;
        if (so5Var != null && ((ActionBarLayout) so5Var).U0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new zv5(this, b));
        ira a = this.simpleActionBar.C().a(0, R.drawable.outline_header_search);
        a.N();
        a.E0 = new p20(this, (byte) 14);
        a.setSearchFieldHint(qf6.M0(2131745548, null));
        this.a = new l36(this, context, false, 0 == true ? 1 : 0);
        this.c = new l36(this, context, c == true ? 1 : 0, 0 == true ? 1 : 0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        f54 f54Var = new f54(context, null);
        this.d = f54Var;
        f54Var.setText(qf6.M0(2131747885, null));
        this.d.c();
        this.d.setShowAtCenter(true);
        mc9 mc9Var = new mc9(context, null);
        this.b = mc9Var;
        mc9Var.y1();
        this.b.setEmptyView(this.d);
        this.b.setLayoutManager(new w86(1, false));
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        k36 k36Var = new k36(this);
        k36Var.n(400L);
        k36Var.C = false;
        k36Var.o(k63.h);
        this.b.setItemAnimator(k36Var);
        frameLayout.addView(this.b, sye.c(-1.0f, -1));
        frameLayout.addView(this.d, sye.c(-1.0f, -1));
        this.b.setOnItemClickListener(new vj4(this, (byte) 8));
        this.b.setOnItemLongClickListener(new p35((Object) this, (byte) 22));
        this.b.setOnScrollListener(new hq2(this, (byte) 23));
        return this.fragmentView;
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != es7.B4 || this.a == null) {
            return;
        }
        e0();
        pl.e3(new h36(this, (byte) 1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e0() {
        i36 i36Var = new i36(qf6.D0().B, 0 == true ? 1 : 0);
        this.f = new ArrayList();
        this.h = new ArrayList(qf6.D0().K);
        ArrayList arrayList = qf6.D0().J;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            nf6 nf6Var = (nf6) arrayList.get(i);
            if (nf6Var.k != Integer.MAX_VALUE) {
                this.f.add(nf6Var);
            } else {
                this.h.add(nf6Var);
            }
        }
        Collections.sort(this.f, i36Var);
        Collections.sort(this.h, i36Var);
    }

    public final boolean f0() {
        return getMessagesController().l4.t();
    }

    public final boolean g0() {
        return getMessagesController().l4.r();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final mc9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new wub(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.c7));
        arrayList.add(new wub(this.b, 0, new Class[]{a36.class}, new String[]{"checkImage"}, (Drawable[]) null, (vub) null, wtb.Di));
        return arrayList;
    }

    public final void h0() {
        this.simpleActionBar.w(true);
        n0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void i0(int i, View view) {
        nf6 nf6Var;
        byte b = 1;
        try {
            uqb uqbVar = null;
            Object[] objArr = 0;
            if (view instanceof uqb) {
                boolean z = g0() || f0();
                int i2 = this.manualTranslationPosition;
                int i3 = es7.D1;
                if (i == i2) {
                    boolean z2 = !g0();
                    zac zacVar = getMessagesController().l4;
                    SharedPreferences.Editor edit = zacVar.n.a4.edit();
                    zacVar.s = Boolean.valueOf(z2);
                    edit.putBoolean("translate_button", z2).apply();
                    ((uqb) view).setChecked(z2);
                    es7.f(this.currentAccount).k(i3, new Object[0]);
                } else if (i == this.autoTranslationPosition) {
                    boolean f0 = f0();
                    boolean z3 = !f0;
                    if (!f0 && !getUserConfig().p()) {
                        showDialog(new dq8((org.telegram.ui.ActionBar.e) this, 13, false));
                        return;
                    }
                    zac zacVar2 = getMessagesController().l4;
                    SharedPreferences.Editor edit2 = zacVar2.n.a4.edit();
                    zacVar2.r = Boolean.valueOf(z3);
                    edit2.putBoolean("translate_chat_button", z3).apply();
                    es7.f(this.currentAccount).k(i3, new Object[0]);
                    ((uqb) view).setChecked(z3);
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
                        if (RecyclerView.S(childAt) == i4 && (childAt instanceof uqb)) {
                            uqbVar = (uqb) childAt;
                        }
                    }
                    if (uqbVar != null) {
                        uqbVar.setDivider(z4);
                    }
                    l36 l36Var = this.a;
                    int i6 = i4 + 1;
                    if (z4) {
                        l36Var.i(i6);
                        return;
                    } else {
                        l36Var.s(i6);
                        return;
                    }
                }
                return;
            }
            if (view instanceof osb) {
                presentFragment(new pj9());
                return;
            }
            if (getParentActivity() == null || this.parentLayout == null || !(view instanceof trb)) {
                return;
            }
            Object[] objArr2 = this.b.getAdapter() == this.c;
            if (objArr2 == false) {
                i -= this.r;
            }
            if (objArr2 == true) {
                nf6Var = (nf6) this.e.get(i);
            } else if (this.h.isEmpty() || i < 0 || i >= this.h.size()) {
                if (!this.h.isEmpty()) {
                    i -= this.h.size() + 1;
                }
                nf6Var = (nf6) this.f.get(i);
            } else {
                nf6Var = (nf6) this.h.get(i);
            }
            nf6 nf6Var2 = nf6Var;
            if (nf6Var2 != null) {
                nf6 nf6Var3 = qf6.D0().B;
                boolean z5 = nf6Var3 == nf6Var2;
                qd qdVar = new qd(3, null, getParentActivity());
                if (!z5) {
                    qdVar.q(500L);
                }
                zac zacVar3 = getMessagesController().l4;
                zacVar3.c.clear();
                zacVar3.e.clear();
                int c = qf6.D0().c(nf6Var2, true, false, false, true, this.currentAccount, new ie7((Object) this, (Object) qdVar, z5, (byte) 25));
                if (c != 0) {
                    qdVar.setOnCancelListener(new i11(c, b));
                }
                String str = nf6Var2.f;
                String str2 = nf6Var3.f;
                HashSet c0 = pj9.c0();
                HashSet hashSet = new HashSet(c0);
                if (c0.contains(str2) && !c0.contains(str)) {
                    Collection.-EL.removeIf(hashSet, new j36(str2, objArr == true ? 1 : 0));
                }
                if (str != null && !"null".equals(str)) {
                    hashSet.add(str);
                }
                pj9.f0(hashSet, Boolean.FALSE);
                ah7.s1(this.currentAccount).l4.f();
                ah7.s1(this.currentAccount).l4.h();
                zac.P = null;
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(nf6 nf6Var) {
        qf6 D0 = qf6.D0();
        int i = this.currentAccount;
        if (nf6Var.d != null) {
            if (!nf6Var.i() || nf6Var.k == Integer.MAX_VALUE) {
                if (D0.B == nf6Var) {
                    nf6 F0 = D0.z.getLanguage() != null ? D0.F0(D0.z.getLanguage()) : null;
                    if (F0 == null) {
                        F0 = D0.F0(qf6.H0(D0.z));
                    }
                    if (F0 == null) {
                        F0 = D0.F0("en");
                    }
                    D0.d(F0, true, false, i);
                }
                D0.K.remove(nf6Var);
                D0.L.remove(nf6Var);
                D0.M.remove(nf6Var.b());
                D0.O.remove(nf6Var);
                D0.J.remove(nf6Var);
                D0.N.remove(nf6Var.b());
                new File(nf6Var.d).delete();
                D0.a1();
                e0();
                ArrayList arrayList = this.e;
                if (arrayList != null) {
                    arrayList.remove(nf6Var);
                }
                l36 l36Var = this.a;
                if (l36Var != null) {
                    l36Var.f();
                }
                l36 l36Var2 = this.c;
                if (l36Var2 != null) {
                    l36Var2.f();
                }
            }
        }
    }

    public final boolean k0(int i, View view) {
        nf6 nf6Var;
        try {
            if (getParentActivity() != null && this.parentLayout != null && (view instanceof trb)) {
                boolean z = this.b.getAdapter() == this.c;
                if (!z) {
                    i -= this.r;
                }
                if (z) {
                    nf6Var = (nf6) this.e.get(i);
                } else if (this.h.isEmpty() || i < 0 || i >= this.h.size()) {
                    if (!this.h.isEmpty()) {
                        i -= this.h.size() + 1;
                    }
                    nf6Var = (nf6) this.f.get(i);
                } else {
                    nf6Var = (nf6) this.h.get(i);
                }
                if (nf6Var != null && nf6Var.d != null && (!nf6Var.i() || nf6Var.k == Integer.MAX_VALUE)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    qd qdVar = alertDialog$Builder.a;
                    qdVar.S = qf6.M0(2131751488, null);
                    qdVar.U = pl.U2(qf6.a0("DeleteLocalizationText", null, 2131751489, nf6Var.a));
                    alertDialog$Builder.j(qf6.M0(2131751555, null), new y54(this, nf6Var, (byte) 10));
                    alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                    showDialog(qdVar);
                    TextView textView = (TextView) qdVar.c(-1);
                    if (textView != null) {
                        uub.X(textView, wtb.q7, null);
                    }
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            ve4.g(e, true);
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
            Utilities.g.b(new pk5(this, str, (byte) 17));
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
            String M0 = qf6.M0(2131748800, null);
            if (!TextUtils.equals(this.simpleActionBar.getTitle(), M0)) {
                bra braVar = this.simpleActionBar;
                k63 k63Var = k63.h;
                if (braVar.N()) {
                    braVar.c.e(M0, true, 350L, k63Var);
                } else {
                    braVar.setTitle(M0);
                }
            }
        }
        l36 l36Var = this.a;
        if (l36Var != null) {
            l36Var.m(0, l36Var.b());
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        qf6 D0 = qf6.D0();
        int i = this.currentAccount;
        byte b = 0;
        h36 h36Var = new h36(this, b);
        String j0 = qf6.j0();
        if (ah7.s1(i).n4.D1.f() > 0) {
            if (ah7.e1().getBoolean("langpack_patched" + j0, false) || D0.Q) {
                return;
            }
            D0.Q = true;
            D0.Z0(i, null, true, new gf6(D0, j0, h36Var, b));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        e0();
        qf6.D0().V0(this.currentAccount, false);
        es7.e().b(this, es7.B4);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        es7.e().n(this, es7.B4);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        l36 l36Var = this.a;
        if (l36Var != null) {
            l36Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
