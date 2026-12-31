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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class LanguageSelectActivity extends org.telegram.ui.ActionBar.e implements ss7 {
    public d36 a;
    private int autoTranslationPosition;
    public rb9 b;
    public d36 c;
    public j44 d;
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
        hashSet.add(Integer.valueOf(ave.u6));
        hashSet.add(Integer.valueOf(ave.A6));
        hashSet.add(Integer.valueOf(ave.V6));
        hashSet.add(Integer.valueOf(ave.X6));
        hashSet.add(Integer.valueOf(ave.c6));
        hashSet.add(Integer.valueOf(ave.n8));
        hashSet.add(Integer.valueOf(ave.u8));
        hashSet.add(Integer.valueOf(ave.p8));
        hashSet.add(Integer.valueOf(ave.m8));
        hashSet.add(Integer.valueOf(ave.X5));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        char c = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(rf6.M0(2131748696, null));
        fo5 fo5Var = this.parentLayout;
        if (fo5Var != null && ((ActionBarLayout) fo5Var).X0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new uv5(this, b));
        woa a = this.simpleActionBar.E().a(0, R.drawable.outline_header_search);
        a.O();
        a.H0 = new n30(this, (byte) 14);
        a.setSearchFieldHint(rf6.M0(2131745365, null));
        this.a = new d36(this, context, false, 0 == true ? 1 : 0);
        this.c = new d36(this, context, c == true ? 1 : 0, 0 == true ? 1 : 0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        j44 j44Var = new j44(context, null);
        this.d = j44Var;
        j44Var.setText(rf6.M0(2131747703, null));
        this.d.c();
        this.d.setShowAtCenter(true);
        rb9 rb9Var = new rb9(context, null);
        this.b = rb9Var;
        rb9Var.z1();
        this.b.setEmptyView(this.d);
        this.b.setLayoutManager(new l86(1, false));
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        c36 c36Var = new c36(this);
        c36Var.n(400L);
        c36Var.C = false;
        c36Var.o(t43.h);
        this.b.setItemAnimator(c36Var);
        frameLayout.addView(this.b, g2i.c(-1.0f, -1));
        frameLayout.addView(this.d, g2i.c(-1.0f, -1));
        this.b.setOnItemClickListener(new si4(this, (byte) 10));
        this.b.setOnItemLongClickListener(new dz4((Object) this, (byte) 28));
        this.b.setOnScrollListener(new qo2(this, (byte) 27));
        return this.fragmentView;
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != ws7.H4 || this.a == null) {
            return;
        }
        i0();
        pm.h3(new y26(this, (byte) 1));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final rb9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new dwe(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.W6));
        arrayList.add(new dwe(this.b, 0, new Class[]{p26.class}, new String[]{"checkImage"}, (Drawable[]) null, (cwe) null, ave.vi));
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void i0() {
        z26 z26Var = new z26(rf6.D0().B, 0 == true ? 1 : 0);
        this.f = new ArrayList();
        this.h = new ArrayList(rf6.D0().K);
        ArrayList arrayList = rf6.D0().J;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            of6 of6Var = (of6) arrayList.get(i);
            if (of6Var.k != Integer.MAX_VALUE) {
                this.f.add(of6Var);
            } else {
                this.h.add(of6Var);
            }
        }
        Collections.sort(this.f, z26Var);
        Collections.sort(this.h, z26Var);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        this.simpleActionBar.y(true);
        q0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k0(int i, View view) {
        of6 of6Var;
        byte b = 1;
        try {
            if (this.b.getAdapter() != this.c && i == this.n) {
                presentFragment(new asa());
                return;
            }
            if (this.b.getAdapter() != this.c && i == this.r) {
                presentFragment(new ute());
                return;
            }
            vre vreVar = null;
            Object[] objArr = 0;
            if (view instanceof vre) {
                boolean z = getMessagesController().o4.w() || getMessagesController().o4.y();
                int i2 = this.manualTranslationPosition;
                int i3 = ws7.F1;
                if (i == i2) {
                    boolean z2 = !getMessagesController().o4.w();
                    getMessagesController().o4.R(z2);
                    ((vre) view).setChecked(z2);
                    ws7.f(this.currentAccount).k(i3, new Object[0]);
                } else if (i == this.autoTranslationPosition) {
                    boolean y = getMessagesController().o4.y();
                    boolean z3 = !y;
                    if (!y && !getUserConfig().p()) {
                        showDialog(new gq8((org.telegram.ui.ActionBar.e) this, 13, false));
                        return;
                    } else {
                        getMessagesController().o4.Q(z3);
                        ws7.f(this.currentAccount).k(i3, new Object[0]);
                        ((vre) view).setChecked(z3);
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
                        if (RecyclerView.U(childAt) == i4 && (childAt instanceof vre)) {
                            vreVar = (vre) childAt;
                        }
                    }
                    if (vreVar != null) {
                        vreVar.setDivider(z4);
                    }
                    d36 d36Var = this.a;
                    int i6 = i4 + 1;
                    if (z4) {
                        d36Var.i(i6);
                        return;
                    } else {
                        d36Var.s(i6);
                        return;
                    }
                }
                return;
            }
            if (view instanceof pte) {
                presentFragment(new mi9());
                return;
            }
            if (getParentActivity() == null || this.parentLayout == null || !(view instanceof use)) {
                return;
            }
            Object[] objArr2 = this.b.getAdapter() == this.c;
            if (objArr2 == false) {
                i -= this.s;
            }
            if (objArr2 == true) {
                of6Var = (of6) this.e.get(i);
            } else if (this.h.isEmpty() || i < 0 || i >= this.h.size()) {
                if (!this.h.isEmpty()) {
                    i -= this.h.size() + 1;
                }
                of6Var = (of6) this.f.get(i);
            } else {
                of6Var = (of6) this.h.get(i);
            }
            of6 of6Var2 = of6Var;
            if (of6Var2 != null) {
                of6 of6Var3 = rf6.D0().B;
                boolean z5 = of6Var3 == of6Var2;
                bf bfVar = new bf(3, null, getParentActivity());
                if (!z5) {
                    bfVar.r(500L);
                }
                ecf ecfVar = getMessagesController().o4;
                ecfVar.c.clear();
                ecfVar.e.clear();
                int c = rf6.D0().c(of6Var2, true, false, false, true, this.currentAccount, new kd7((Object) this, (Object) bfVar, z5, (byte) 26));
                if (c != 0) {
                    bfVar.setOnCancelListener(new r11(c, b));
                }
                String str = of6Var2.f;
                String str2 = of6Var3.f;
                HashSet j0 = mi9.j0();
                HashSet hashSet = new HashSet(j0);
                if (j0.contains(str2) && !j0.contains(str)) {
                    Collection.-EL.removeIf(hashSet, new a36(str2, objArr == true ? 1 : 0));
                }
                if (str != null && !"null".equals(str)) {
                    hashSet.add(str);
                }
                mi9.m0(hashSet, Boolean.FALSE);
                gg7.w1(this.currentAccount).o4.i();
                gg7.w1(this.currentAccount).o4.k();
                ecf.Y = null;
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public final void l0(of6 of6Var) {
        rf6 D0 = rf6.D0();
        int i = this.currentAccount;
        if (of6Var.d != null) {
            if (!of6Var.i() || of6Var.k == Integer.MAX_VALUE) {
                if (D0.B == of6Var) {
                    of6 F0 = D0.z.getLanguage() != null ? D0.F0(D0.z.getLanguage()) : null;
                    if (F0 == null) {
                        F0 = D0.F0(rf6.H0(D0.z));
                    }
                    if (F0 == null) {
                        F0 = D0.F0("en");
                    }
                    D0.d(F0, true, false, i);
                }
                D0.K.remove(of6Var);
                D0.L.remove(of6Var);
                D0.M.remove(of6Var.b());
                D0.O.remove(of6Var);
                D0.J.remove(of6Var);
                D0.N.remove(of6Var.b());
                new File(of6Var.d).delete();
                D0.a1();
                i0();
                ArrayList arrayList = this.e;
                if (arrayList != null) {
                    arrayList.remove(of6Var);
                }
                d36 d36Var = this.a;
                if (d36Var != null) {
                    d36Var.f();
                }
                d36 d36Var2 = this.c;
                if (d36Var2 != null) {
                    d36Var2.f();
                }
            }
        }
    }

    public final boolean m0(int i, View view) {
        of6 of6Var;
        try {
            if (getParentActivity() != null && this.parentLayout != null && (view instanceof use)) {
                boolean z = this.b.getAdapter() == this.c;
                if (!z) {
                    i -= this.s;
                }
                if (z) {
                    of6Var = (of6) this.e.get(i);
                } else if (this.h.isEmpty() || i < 0 || i >= this.h.size()) {
                    if (!this.h.isEmpty()) {
                        i -= this.h.size() + 1;
                    }
                    of6Var = (of6) this.f.get(i);
                } else {
                    of6Var = (of6) this.h.get(i);
                }
                if (of6Var != null && of6Var.d != null && (!of6Var.i() || of6Var.k == Integer.MAX_VALUE)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    bf bfVar = alertDialog$Builder.a;
                    bfVar.V = rf6.M0(2131751454, null);
                    bfVar.X = pm.X2(rf6.a0("DeleteLocalizationText", null, 2131751455, of6Var.a));
                    alertDialog$Builder.j(rf6.M0(2131751521, null), new sv3(this, of6Var, (byte) 14));
                    alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                    showDialog(bfVar);
                    TextView textView = (TextView) bfVar.d(-1);
                    if (textView != null) {
                        bwe.X(textView, ave.k7, null);
                    }
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            qe4.g(e, true);
            return true;
        }
    }

    public final /* synthetic */ void n0() {
        if (this.isPaused) {
            return;
        }
        q0();
    }

    public final void o0(String str) {
        if (str != null) {
            Utilities.g.b(new b36(this, str, (byte) 0));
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
        rf6 D0 = rf6.D0();
        int i = this.currentAccount;
        byte b = 0;
        y26 y26Var = new y26(this, b);
        String j0 = rf6.j0();
        if (gg7.w1(i).r4.L1.f() > 0) {
            if (gg7.g1().getBoolean("langpack_patched" + j0, false) || D0.Q) {
                return;
            }
            D0.Q = true;
            D0.Z0(i, null, true, new hf6(D0, j0, y26Var, b));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        i0();
        rf6.D0().V0(this.currentAccount, false);
        ws7.e().b(this, ws7.H4);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ws7.e().n(this, ws7.H4);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        d36 d36Var = this.a;
        if (d36Var != null) {
            d36Var.f();
        }
    }

    public final boolean p0() {
        return ("disabled".equals((String) getMessagesController().r4.b3.g) && "disabled".equals((String) getMessagesController().r4.c3.g) && !LocalTranslate.h()) ? false : true;
    }

    public final void q0() {
        if (this.simpleActionBar != null) {
            String M0 = rf6.M0(2131748696, null);
            if (!TextUtils.equals(this.simpleActionBar.getTitle(), M0)) {
                poa poaVar = this.simpleActionBar;
                t43 t43Var = t43.h;
                if (poaVar.N()) {
                    poaVar.c.f(M0, true, 350L, t43Var);
                } else {
                    poaVar.setTitle(M0);
                }
            }
        }
        d36 d36Var = this.a;
        if (d36Var != null) {
            d36Var.m(0, d36Var.b());
        }
    }

    public final void r0() {
        this.n = DictationAsr.Z() ? 0 : -1;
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
