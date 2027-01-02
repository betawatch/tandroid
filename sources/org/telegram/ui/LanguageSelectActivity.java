package org.telegram.ui;

import android.content.Context;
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
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LocalTranslate.LocalTranslate;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class LanguageSelectActivity extends org.telegram.ui.ActionBar.e implements fq7 {
    public gd2 a;
    private int autoTranslationPosition;
    public a89 b;
    public gd2 c;
    public q24 d;
    private int doNotTranslatePosition;
    public ArrayList e;
    public ArrayList f;
    public ArrayList h;
    private int manualTranslationPosition;
    public int n;
    public int r;
    public int s;

    public LanguageSelectActivity() {
        super(null);
        this.n = -1;
        this.r = -1;
        this.manualTranslationPosition = -1;
        this.autoTranslationPosition = -1;
        this.doNotTranslatePosition = -1;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(eve.u6));
        hashSet.add(Integer.valueOf(eve.A6));
        hashSet.add(Integer.valueOf(eve.V6));
        hashSet.add(Integer.valueOf(eve.X6));
        hashSet.add(Integer.valueOf(eve.c6));
        hashSet.add(Integer.valueOf(eve.n8));
        hashSet.add(Integer.valueOf(eve.u8));
        hashSet.add(Integer.valueOf(eve.p8));
        hashSet.add(Integer.valueOf(eve.m8));
        hashSet.add(Integer.valueOf(eve.X5));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        char c = 1;
        char c2 = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(md6.M0(2131748696, null));
        hm5 hm5Var = this.parentLayout;
        if (hm5Var != null && ((ActionBarLayout) hm5Var).X0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new kn5(this, (byte) 2));
        zja a = this.simpleActionBar.E().a(0, R.drawable.outline_header_search);
        a.O();
        a.H0 = new m30(this, (byte) 14);
        a.setSearchFieldHint(md6.M0(2131745365, null));
        this.a = new gd2(this, context, false, b);
        this.c = new gd2(this, context, c2 == true ? 1 : 0, c == true ? 1 : 0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        q24 q24Var = new q24(context, null);
        this.d = q24Var;
        q24Var.setText(md6.M0(2131747703, null));
        this.d.c();
        this.d.setShowAtCenter(true);
        a89 a89Var = new a89(context, null);
        this.b = a89Var;
        a89Var.z1();
        this.b.setEmptyView(this.d);
        this.b.setLayoutManager(new h66(1, false));
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        z06 z06Var = new z06(this);
        z06Var.n(400L);
        z06Var.C = false;
        z06Var.o(q33.h);
        this.b.setItemAnimator(z06Var);
        frameLayout.addView(this.b, f2i.c(-1.0f, -1));
        frameLayout.addView(this.d, f2i.c(-1.0f, -1));
        this.b.setOnItemClickListener(new ah4(this, (byte) 10));
        this.b.setOnItemLongClickListener(new ix4((Object) this, (byte) 28));
        this.b.setOnScrollListener(new un2(this, (byte) 27));
        return this.fragmentView;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != jq7.H4 || this.a == null) {
            return;
        }
        h0();
        pm.h3(new v06(this, (byte) 1));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final a89 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new hwe(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.W6));
        arrayList.add(new hwe(this.b, 0, new Class[]{m06.class}, new String[]{"checkImage"}, (Drawable[]) null, (gwe) null, eve.vi));
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void h0() {
        w06 w06Var = new w06(md6.D0().B, 0 == true ? 1 : 0);
        this.f = new ArrayList();
        this.h = new ArrayList(md6.D0().K);
        ArrayList arrayList = md6.D0().J;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            jd6 jd6Var = (jd6) arrayList.get(i);
            if (jd6Var.k != Integer.MAX_VALUE) {
                this.f.add(jd6Var);
            } else {
                this.h.add(jd6Var);
            }
        }
        Collections.sort(this.f, w06Var);
        Collections.sort(this.h, w06Var);
    }

    public final void i0() {
        this.simpleActionBar.y(true);
        r0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j0(int i, View view) {
        jd6 jd6Var;
        byte b = 1;
        try {
            if (this.b.getAdapter() != this.c && i == this.n) {
                presentFragment(new ena());
                return;
            }
            if (this.b.getAdapter() != this.c && i == this.r) {
                presentFragment(new yte());
                return;
            }
            ase aseVar = null;
            Object[] objArr = 0;
            if (view instanceof ase) {
                boolean z = getMessagesController().o4.w() || getMessagesController().o4.y();
                int i2 = this.manualTranslationPosition;
                int i3 = jq7.F1;
                if (i == i2) {
                    boolean z2 = !getMessagesController().o4.w();
                    getMessagesController().o4.R(z2);
                    ((ase) view).setChecked(z2);
                    jq7.f(this.currentAccount).k(i3, new Object[0]);
                } else if (i == this.autoTranslationPosition) {
                    boolean y = getMessagesController().o4.y();
                    boolean z3 = !y;
                    if (!y && !getUserConfig().p()) {
                        showDialog(new gn8((org.telegram.ui.ActionBar.e) this, 13, false));
                        return;
                    } else {
                        getMessagesController().o4.Q(z3);
                        jq7.f(this.currentAccount).k(i3, new Object[0]);
                        ((ase) view).setChecked(z3);
                    }
                }
                boolean z4 = getMessagesController().o4.w() || getMessagesController().o4.y();
                if (z4 != z) {
                    int i4 = this.autoTranslationPosition;
                    if (i4 < 0) {
                        i4 = this.manualTranslationPosition;
                    }
                    for (int i5 = 0; i5 < this.b.getChildCount(); i5++) {
                        View childAt = this.b.getChildAt(i5);
                        this.b.getClass();
                        if (RecyclerView.U(childAt) == i4 && (childAt instanceof ase)) {
                            aseVar = (ase) childAt;
                        }
                    }
                    if (aseVar != null) {
                        aseVar.setDivider(z4);
                    }
                    gd2 gd2Var = this.a;
                    int i6 = i4 + 1;
                    if (z4) {
                        gd2Var.i(i6);
                        return;
                    } else {
                        gd2Var.s(i6);
                        return;
                    }
                }
                return;
            }
            if (view instanceof tte) {
                presentFragment(new re9());
                return;
            }
            if (getParentActivity() == null || this.parentLayout == null || !(view instanceof zse)) {
                return;
            }
            Object[] objArr2 = this.b.getAdapter() == this.c;
            if (objArr2 == false) {
                i -= this.s;
            }
            if (objArr2 == true) {
                jd6Var = (jd6) this.e.get(i);
            } else if (this.h.isEmpty() || i < 0 || i >= this.h.size()) {
                if (!this.h.isEmpty()) {
                    i -= this.h.size() + 1;
                }
                jd6Var = (jd6) this.f.get(i);
            } else {
                jd6Var = (jd6) this.h.get(i);
            }
            jd6 jd6Var2 = jd6Var;
            if (jd6Var2 != null) {
                jd6 jd6Var3 = md6.D0().B;
                boolean z5 = jd6Var3 == jd6Var2;
                bf bfVar = new bf(3, null, getParentActivity());
                if (!z5) {
                    bfVar.r(500L);
                }
                fcf fcfVar = getMessagesController().o4;
                fcfVar.c.clear();
                fcfVar.e.clear();
                int c = md6.D0().c(jd6Var2, true, false, false, true, this.currentAccount, new xa7((Object) this, (Object) bfVar, z5, (byte) 26));
                if (c != 0) {
                    bfVar.setOnCancelListener(new m11(c, b));
                }
                String str = jd6Var2.f;
                String str2 = jd6Var3.f;
                HashSet i0 = re9.i0();
                HashSet hashSet = new HashSet(i0);
                if (i0.contains(str2) && !i0.contains(str)) {
                    Collection.-EL.removeIf(hashSet, new x06(str2, objArr == true ? 1 : 0));
                }
                if (str != null && !"null".equals(str)) {
                    hashSet.add(str);
                }
                re9.l0(hashSet, Boolean.FALSE);
                rd7.w1(this.currentAccount).o4.i();
                rd7.w1(this.currentAccount).o4.k();
                fcf.Y = null;
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    public final void k0(jd6 jd6Var) {
        md6 D0 = md6.D0();
        int i = this.currentAccount;
        if (jd6Var.d != null) {
            if (!jd6Var.i() || jd6Var.k == Integer.MAX_VALUE) {
                if (D0.B == jd6Var) {
                    jd6 F0 = D0.z.getLanguage() != null ? D0.F0(D0.z.getLanguage()) : null;
                    if (F0 == null) {
                        F0 = D0.F0(md6.H0(D0.z));
                    }
                    if (F0 == null) {
                        F0 = D0.F0("en");
                    }
                    D0.d(F0, true, false, i);
                }
                D0.K.remove(jd6Var);
                D0.L.remove(jd6Var);
                D0.M.remove(jd6Var.b());
                D0.O.remove(jd6Var);
                D0.J.remove(jd6Var);
                D0.N.remove(jd6Var.b());
                new File(jd6Var.d).delete();
                D0.a1();
                h0();
                ArrayList arrayList = this.e;
                if (arrayList != null) {
                    arrayList.remove(jd6Var);
                }
                gd2 gd2Var = this.a;
                if (gd2Var != null) {
                    gd2Var.f();
                }
                gd2 gd2Var2 = this.c;
                if (gd2Var2 != null) {
                    gd2Var2.f();
                }
            }
        }
    }

    public final boolean l0(int i, View view) {
        jd6 jd6Var;
        try {
            if (getParentActivity() != null && this.parentLayout != null && (view instanceof zse)) {
                boolean z = this.b.getAdapter() == this.c;
                if (!z) {
                    i -= this.s;
                }
                if (z) {
                    jd6Var = (jd6) this.e.get(i);
                } else if (this.h.isEmpty() || i < 0 || i >= this.h.size()) {
                    if (!this.h.isEmpty()) {
                        i -= this.h.size() + 1;
                    }
                    jd6Var = (jd6) this.f.get(i);
                } else {
                    jd6Var = (jd6) this.h.get(i);
                }
                if (jd6Var != null && jd6Var.d != null && (!jd6Var.i() || jd6Var.k == Integer.MAX_VALUE)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    bf bfVar = alertDialog$Builder.a;
                    bfVar.V = md6.M0(2131751454, null);
                    bfVar.X = pm.X2(md6.a0("DeleteLocalizationText", null, 2131751455, jd6Var.a));
                    alertDialog$Builder.j(md6.M0(2131751521, null), new ju3(this, jd6Var, (byte) 14));
                    alertDialog$Builder.g(md6.M0(2131752532, null), null);
                    showDialog(bfVar);
                    TextView textView = (TextView) bfVar.d(-1);
                    if (textView != null) {
                        fwe.X(textView, eve.k7, null);
                    }
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            xc4.g(e, true);
            return true;
        }
    }

    public final /* synthetic */ void m0() {
        if (this.isPaused) {
            return;
        }
        r0();
    }

    public final void n0(String str) {
        if (str != null) {
            Utilities.g.b(new y06(this, str, (byte) 0));
            return;
        }
        this.e = null;
        if (this.b != null) {
            this.d.setVisibility(8);
            this.b.setAdapter(this.a);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        md6 D0 = md6.D0();
        int i = this.currentAccount;
        byte b = 0;
        v06 v06Var = new v06(this, b);
        String j0 = md6.j0();
        if (rd7.w1(i).r4.L1.f() > 0) {
            if (rd7.g1().getBoolean("langpack_patched" + j0, false) || D0.Q) {
                return;
            }
            D0.Q = true;
            D0.Z0(i, null, true, new cd6(D0, j0, v06Var, b));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        h0();
        md6.D0().V0(this.currentAccount, false);
        jq7.e().b(this, jq7.H4);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        jq7.e().n(this, jq7.H4);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        gd2 gd2Var = this.a;
        if (gd2Var != null) {
            gd2Var.f();
        }
    }

    public final boolean p0() {
        return ("disabled".equals((String) getMessagesController().r4.b3.g) && "disabled".equals((String) getMessagesController().r4.c3.g) && !LocalTranslate.h()) ? false : true;
    }

    public final void r0() {
        if (this.simpleActionBar != null) {
            String M0 = md6.M0(2131748696, null);
            if (!TextUtils.equals(this.simpleActionBar.getTitle(), M0)) {
                sja sjaVar = this.simpleActionBar;
                q33 q33Var = q33.h;
                if (sjaVar.O()) {
                    sjaVar.c.f(M0, true, 350L, q33Var);
                } else {
                    sjaVar.setTitle(M0);
                }
            }
        }
        gd2 gd2Var = this.a;
        if (gd2Var != null) {
            gd2Var.m(0, gd2Var.b());
        }
    }

    public final void s0() {
        this.n = DictationAsr.Y() ? 0 : -1;
        this.r = p0() ? this.n + 1 : -1;
        this.doNotTranslatePosition = -1;
        this.autoTranslationPosition = -1;
        this.manualTranslationPosition = -1;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
