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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class LanguageSelectActivity extends org.telegram.ui.ActionBar.e implements ax7 {
    public o66 a;
    private int autoTranslationPosition;
    public ch9 b;
    public o66 c;
    public h64 d;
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
        hashSet.add(Integer.valueOf(yle.u6));
        hashSet.add(Integer.valueOf(yle.A6));
        hashSet.add(Integer.valueOf(yle.V6));
        hashSet.add(Integer.valueOf(yle.X6));
        hashSet.add(Integer.valueOf(yle.c6));
        hashSet.add(Integer.valueOf(yle.n8));
        hashSet.add(Integer.valueOf(yle.u8));
        hashSet.add(Integer.valueOf(yle.p8));
        hashSet.add(Integer.valueOf(yle.m8));
        hashSet.add(Integer.valueOf(yle.X5));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        char c = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(fj6.M0(2131748696, null));
        lr5 lr5Var = this.parentLayout;
        if (lr5Var != null && ((ActionBarLayout) lr5Var).X0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new gz5(this, b));
        nva a = this.simpleActionBar.E().a(0, R.drawable.outline_header_search);
        a.O();
        a.H0 = new s30(this, (byte) 14);
        a.setSearchFieldHint(fj6.M0(2131745365, null));
        this.a = new o66(this, context, false, 0 == true ? 1 : 0);
        this.c = new o66(this, context, c == true ? 1 : 0, 0 == true ? 1 : 0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        h64 h64Var = new h64(context, null);
        this.d = h64Var;
        h64Var.setText(fj6.M0(2131747703, null));
        this.d.c();
        this.d.setShowAtCenter(true);
        ch9 ch9Var = new ch9(context, null);
        this.b = ch9Var;
        ch9Var.z1();
        this.b.setEmptyView(this.d);
        this.b.setLayoutManager(new xb6(1, false));
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        n66 n66Var = new n66(this);
        n66Var.n(400L);
        n66Var.C = false;
        n66Var.o(i63.h);
        this.b.setItemAnimator(n66Var);
        frameLayout.addView(this.b, euh.c(-1.0f, -1));
        frameLayout.addView(this.d, euh.c(-1.0f, -1));
        this.b.setOnItemClickListener(new el4(this, (byte) 10));
        this.b.setOnItemLongClickListener(new t15((Object) this, (byte) 28));
        this.b.setOnScrollListener(new fq2(this, (byte) 26));
        return this.fragmentView;
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != ex7.H4 || this.a == null) {
            return;
        }
        j0();
        nm.h3(new j66(this, (byte) 1));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ch9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new cne(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.W6));
        arrayList.add(new cne(this.b, 0, new Class[]{a66.class}, new String[]{"checkImage"}, (Drawable[]) null, (bne) null, yle.vi));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j0() {
        k66 k66Var = new k66(fj6.D0().B, 0 == true ? 1 : 0);
        this.f = new ArrayList();
        this.h = new ArrayList(fj6.D0().K);
        ArrayList arrayList = fj6.D0().J;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            cj6 cj6Var = (cj6) arrayList.get(i);
            if (cj6Var.k != Integer.MAX_VALUE) {
                this.f.add(cj6Var);
            } else {
                this.h.add(cj6Var);
            }
        }
        Collections.sort(this.f, k66Var);
        Collections.sort(this.h, k66Var);
    }

    public final void k0() {
        this.simpleActionBar.y(true);
        r0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void l0(int i, View view) {
        cj6 cj6Var;
        byte b = 1;
        try {
            if (this.b.getAdapter() != this.c && i == this.n) {
                presentFragment(new sya());
                return;
            }
            if (this.b.getAdapter() != this.c && i == this.r) {
                presentFragment(new ske());
                return;
            }
            tie tieVar = null;
            Object[] objArr = 0;
            if (view instanceof tie) {
                boolean z = getMessagesController().o4.w() || getMessagesController().o4.y();
                int i2 = this.manualTranslationPosition;
                int i3 = ex7.F1;
                if (i == i2) {
                    boolean z2 = !getMessagesController().o4.w();
                    getMessagesController().o4.R(z2);
                    ((tie) view).setChecked(z2);
                    ex7.f(this.currentAccount).k(i3, new Object[0]);
                } else if (i == this.autoTranslationPosition) {
                    boolean y = getMessagesController().o4.y();
                    boolean z3 = !y;
                    if (!y && !getUserConfig().p()) {
                        showDialog(new dv8((org.telegram.ui.ActionBar.e) this, 13, false));
                        return;
                    } else {
                        getMessagesController().o4.Q(z3);
                        ex7.f(this.currentAccount).k(i3, new Object[0]);
                        ((tie) view).setChecked(z3);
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
                        if (RecyclerView.U(childAt) == i4 && (childAt instanceof tie)) {
                            tieVar = (tie) childAt;
                        }
                    }
                    if (tieVar != null) {
                        tieVar.setDivider(z4);
                    }
                    o66 o66Var = this.a;
                    int i6 = i4 + 1;
                    if (z4) {
                        o66Var.i(i6);
                        return;
                    } else {
                        o66Var.s(i6);
                        return;
                    }
                }
                return;
            }
            if (view instanceof nke) {
                presentFragment(new zn9());
                return;
            }
            if (getParentActivity() == null || this.parentLayout == null || !(view instanceof sje)) {
                return;
            }
            Object[] objArr2 = this.b.getAdapter() == this.c;
            if (objArr2 == false) {
                i -= this.s;
            }
            if (objArr2 == true) {
                cj6Var = (cj6) this.e.get(i);
            } else if (this.h.isEmpty() || i < 0 || i >= this.h.size()) {
                if (!this.h.isEmpty()) {
                    i -= this.h.size() + 1;
                }
                cj6Var = (cj6) this.f.get(i);
            } else {
                cj6Var = (cj6) this.h.get(i);
            }
            cj6 cj6Var2 = cj6Var;
            if (cj6Var2 != null) {
                cj6 cj6Var3 = fj6.D0().B;
                boolean z5 = cj6Var3 == cj6Var2;
                ze zeVar = new ze(3, null, getParentActivity());
                if (!z5) {
                    zeVar.r(500L);
                }
                x3f x3fVar = getMessagesController().o4;
                x3fVar.c.clear();
                x3fVar.e.clear();
                int c = fj6.D0().c(cj6Var2, true, false, false, true, this.currentAccount, new lh7((Object) this, (Object) zeVar, z5, (byte) 26));
                if (c != 0) {
                    zeVar.setOnCancelListener(new c21(c, b));
                }
                String str = cj6Var2.f;
                String str2 = cj6Var3.f;
                HashSet k0 = zn9.k0();
                HashSet hashSet = new HashSet(k0);
                if (k0.contains(str2) && !k0.contains(str)) {
                    Collection.-EL.removeIf(hashSet, new l66(str2, objArr == true ? 1 : 0));
                }
                if (str != null && !"null".equals(str)) {
                    hashSet.add(str);
                }
                zn9.n0(hashSet, Boolean.FALSE);
                mk7.w1(this.currentAccount).o4.i();
                mk7.w1(this.currentAccount).o4.k();
                x3f.Y = null;
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    public final void m0(cj6 cj6Var) {
        fj6 D0 = fj6.D0();
        int i = this.currentAccount;
        if (cj6Var.d != null) {
            if (!cj6Var.i() || cj6Var.k == Integer.MAX_VALUE) {
                if (D0.B == cj6Var) {
                    cj6 F0 = D0.z.getLanguage() != null ? D0.F0(D0.z.getLanguage()) : null;
                    if (F0 == null) {
                        F0 = D0.F0(fj6.H0(D0.z));
                    }
                    if (F0 == null) {
                        F0 = D0.F0("en");
                    }
                    D0.d(F0, true, false, i);
                }
                D0.K.remove(cj6Var);
                D0.L.remove(cj6Var);
                D0.M.remove(cj6Var.b());
                D0.O.remove(cj6Var);
                D0.J.remove(cj6Var);
                D0.N.remove(cj6Var.b());
                new File(cj6Var.d).delete();
                D0.a1();
                j0();
                ArrayList arrayList = this.e;
                if (arrayList != null) {
                    arrayList.remove(cj6Var);
                }
                o66 o66Var = this.a;
                if (o66Var != null) {
                    o66Var.f();
                }
                o66 o66Var2 = this.c;
                if (o66Var2 != null) {
                    o66Var2.f();
                }
            }
        }
    }

    public final boolean n0(int i, View view) {
        cj6 cj6Var;
        try {
            if (getParentActivity() != null && this.parentLayout != null && (view instanceof sje)) {
                boolean z = this.b.getAdapter() == this.c;
                if (!z) {
                    i -= this.s;
                }
                if (z) {
                    cj6Var = (cj6) this.e.get(i);
                } else if (this.h.isEmpty() || i < 0 || i >= this.h.size()) {
                    if (!this.h.isEmpty()) {
                        i -= this.h.size() + 1;
                    }
                    cj6Var = (cj6) this.f.get(i);
                } else {
                    cj6Var = (cj6) this.h.get(i);
                }
                if (cj6Var != null && cj6Var.d != null && (!cj6Var.i() || cj6Var.k == Integer.MAX_VALUE)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    ze zeVar = alertDialog$Builder.a;
                    zeVar.V = fj6.M0(2131751454, null);
                    zeVar.X = nm.X2(fj6.a0("DeleteLocalizationText", null, 2131751455, cj6Var.a));
                    alertDialog$Builder.j(fj6.M0(2131751521, null), new jx3(this, cj6Var, (byte) 14));
                    alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                    showDialog(zeVar);
                    TextView textView = (TextView) zeVar.d(-1);
                    if (textView != null) {
                        ane.X(textView, yle.k7, null);
                    }
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            ug4.g(e, true);
            return true;
        }
    }

    public final /* synthetic */ void o0() {
        if (this.isPaused) {
            return;
        }
        r0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        fj6 D0 = fj6.D0();
        int i = this.currentAccount;
        byte b = 0;
        j66 j66Var = new j66(this, b);
        String j0 = fj6.j0();
        if (mk7.w1(i).r4.L1.f() > 0) {
            if (mk7.g1().getBoolean("langpack_patched" + j0, false) || D0.Q) {
                return;
            }
            D0.Q = true;
            D0.Z0(i, null, true, new vi6(D0, j0, j66Var, b));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        j0();
        fj6.D0().V0(this.currentAccount, false);
        ex7.e().b(this, ex7.H4);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ex7.e().n(this, ex7.H4);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        o66 o66Var = this.a;
        if (o66Var != null) {
            o66Var.f();
        }
    }

    public final void p0(String str) {
        if (str != null) {
            Utilities.g.b(new m66(this, str, (byte) 0));
            return;
        }
        this.e = null;
        if (this.b != null) {
            this.d.setVisibility(8);
            this.b.setAdapter(this.a);
        }
    }

    public final boolean q0() {
        return ("disabled".equals((String) getMessagesController().r4.b3.g) && "disabled".equals((String) getMessagesController().r4.c3.g) && !LocalTranslate.h()) ? false : true;
    }

    public final void r0() {
        if (this.simpleActionBar != null) {
            String M0 = fj6.M0(2131748696, null);
            if (!TextUtils.equals(this.simpleActionBar.getTitle(), M0)) {
                gva gvaVar = this.simpleActionBar;
                i63 i63Var = i63.h;
                if (gvaVar.O()) {
                    gvaVar.c.f(M0, true, 350L, i63Var);
                } else {
                    gvaVar.setTitle(M0);
                }
            }
        }
        o66 o66Var = this.a;
        if (o66Var != null) {
            o66Var.m(0, o66Var.b());
        }
    }

    public final void s0() {
        this.n = DictationAsr.Z() ? 0 : -1;
        this.r = q0() ? this.n + 1 : -1;
        this.doNotTranslatePosition = -1;
        this.autoTranslationPosition = -1;
        this.manualTranslationPosition = -1;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
