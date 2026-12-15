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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public class LanguageSelectActivity extends org.telegram.ui.ActionBar.e implements qv7 {
    public d66 a;
    private int autoTranslationPosition;
    public gg9 b;
    public d66 c;
    public c64 d;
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
        hashSet.add(Integer.valueOf(gyb.u6));
        hashSet.add(Integer.valueOf(gyb.A6));
        hashSet.add(Integer.valueOf(gyb.V6));
        hashSet.add(Integer.valueOf(gyb.X6));
        hashSet.add(Integer.valueOf(gyb.c6));
        hashSet.add(Integer.valueOf(gyb.n8));
        hashSet.add(Integer.valueOf(gyb.u8));
        hashSet.add(Integer.valueOf(gyb.p8));
        hashSet.add(Integer.valueOf(gyb.m8));
        hashSet.add(Integer.valueOf(gyb.X5));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        char c = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(ki6.M0(2131748775, null));
        ir5 ir5Var = this.parentLayout;
        if (ir5Var != null && ((ActionBarLayout) ir5Var).U0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new qy5(this, b));
        lva a = this.simpleActionBar.D().a(0, R.drawable.outline_header_search);
        a.N();
        a.E0 = new y20(this, (byte) 14);
        a.setSearchFieldHint(ki6.M0(2131745476, null));
        this.a = new d66(this, context, false, 0 == true ? 1 : 0);
        this.c = new d66(this, context, c == true ? 1 : 0, 0 == true ? 1 : 0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        c64 c64Var = new c64(context, null);
        this.d = c64Var;
        c64Var.setText(ki6.M0(2131747813, null));
        this.d.c();
        this.d.setShowAtCenter(true);
        gg9 gg9Var = new gg9(context, null);
        this.b = gg9Var;
        gg9Var.y1();
        this.b.setEmptyView(this.d);
        this.b.setLayoutManager(new qb6(1, false));
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        c66 c66Var = new c66(this);
        c66Var.n(400L);
        c66Var.C = false;
        c66Var.o(f73.h);
        this.b.setItemAnimator(c66Var);
        frameLayout.addView(this.b, l3f.c(-1.0f, -1));
        frameLayout.addView(this.d, l3f.c(-1.0f, -1));
        this.b.setOnItemClickListener(new al4(this, (byte) 9));
        this.b.setOnItemLongClickListener(new c65((Object) this, (byte) 22));
        this.b.setOnScrollListener(new br2(this, (byte) 24));
        return this.fragmentView;
    }

    @Override // qv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != uv7.D4 || this.a == null) {
            return;
        }
        f0();
        bm.f3(new z56(this, (byte) 1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f0() {
        a66 a66Var = new a66(ki6.D0().B, 0 == true ? 1 : 0);
        this.f = new ArrayList();
        this.h = new ArrayList(ki6.D0().K);
        ArrayList arrayList = ki6.D0().J;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            hi6 hi6Var = (hi6) arrayList.get(i);
            if (hi6Var.k != Integer.MAX_VALUE) {
                this.f.add(hi6Var);
            } else {
                this.h.add(hi6Var);
            }
        }
        Collections.sort(this.f, a66Var);
        Collections.sort(this.h, a66Var);
    }

    public final boolean g0() {
        return getMessagesController().l4.u();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final gg9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new kzb(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.W6));
        arrayList.add(new kzb(this.b, 0, new Class[]{s56.class}, new String[]{"checkImage"}, (Drawable[]) null, (jzb) null, gyb.vi));
        return arrayList;
    }

    public final boolean h0() {
        return getMessagesController().l4.s();
    }

    public final void i0() {
        this.simpleActionBar.x(true);
        o0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j0(int i, View view) {
        hi6 hi6Var;
        byte b = 1;
        try {
            evb evbVar = null;
            Object[] objArr = 0;
            if (view instanceof evb) {
                boolean z = h0() || g0();
                int i2 = this.manualTranslationPosition;
                int i3 = uv7.F1;
                if (i == i2) {
                    boolean z2 = !h0();
                    lfc lfcVar = getMessagesController().l4;
                    SharedPreferences.Editor edit = lfcVar.n.a4.edit();
                    lfcVar.s = Boolean.valueOf(z2);
                    edit.putBoolean("translate_button", z2).apply();
                    ((evb) view).setChecked(z2);
                    uv7.f(this.currentAccount).k(i3, new Object[0]);
                } else if (i == this.autoTranslationPosition) {
                    boolean g0 = g0();
                    boolean z3 = !g0;
                    if (!g0 && !getUserConfig().p()) {
                        showDialog(new ut8((org.telegram.ui.ActionBar.e) this, 13, false));
                        return;
                    }
                    lfc lfcVar2 = getMessagesController().l4;
                    SharedPreferences.Editor edit2 = lfcVar2.n.a4.edit();
                    lfcVar2.r = Boolean.valueOf(z3);
                    edit2.putBoolean("translate_chat_button", z3).apply();
                    uv7.f(this.currentAccount).k(i3, new Object[0]);
                    ((evb) view).setChecked(z3);
                }
                boolean z4 = h0() || g0();
                if (z4 != z) {
                    int i4 = this.autoTranslationPosition;
                    if (i4 < 0) {
                        i4 = this.manualTranslationPosition;
                    }
                    for (int i5 = 0; i5 < this.b.getChildCount(); i5++) {
                        View childAt = this.b.getChildAt(i5);
                        this.b.getClass();
                        if (RecyclerView.T(childAt) == i4 && (childAt instanceof evb)) {
                            evbVar = (evb) childAt;
                        }
                    }
                    if (evbVar != null) {
                        evbVar.setDivider(z4);
                    }
                    d66 d66Var = this.a;
                    int i6 = i4 + 1;
                    if (z4) {
                        d66Var.i(i6);
                        return;
                    } else {
                        d66Var.s(i6);
                        return;
                    }
                }
                return;
            }
            if (view instanceof ywb) {
                presentFragment(new bn9());
                return;
            }
            if (getParentActivity() == null || this.parentLayout == null || !(view instanceof dwb)) {
                return;
            }
            Object[] objArr2 = this.b.getAdapter() == this.c;
            if (objArr2 == false) {
                i -= this.r;
            }
            if (objArr2 == true) {
                hi6Var = (hi6) this.e.get(i);
            } else if (this.h.isEmpty() || i < 0 || i >= this.h.size()) {
                if (!this.h.isEmpty()) {
                    i -= this.h.size() + 1;
                }
                hi6Var = (hi6) this.f.get(i);
            } else {
                hi6Var = (hi6) this.h.get(i);
            }
            hi6 hi6Var2 = hi6Var;
            if (hi6Var2 != null) {
                hi6 hi6Var3 = ki6.D0().B;
                boolean z5 = hi6Var3 == hi6Var2;
                de deVar = new de(3, null, getParentActivity());
                if (!z5) {
                    deVar.r(500L);
                }
                lfc lfcVar3 = getMessagesController().l4;
                lfcVar3.c.clear();
                lfcVar3.e.clear();
                int c = ki6.D0().c(hi6Var2, true, false, false, true, this.currentAccount, new sg7((Object) this, (Object) deVar, z5, (byte) 25));
                if (c != 0) {
                    deVar.setOnCancelListener(new s11(c, b));
                }
                String str = hi6Var2.f;
                String str2 = hi6Var3.f;
                HashSet d0 = bn9.d0();
                HashSet hashSet = new HashSet(d0);
                if (d0.contains(str2) && !d0.contains(str)) {
                    Collection.-EL.removeIf(hashSet, new b66(str2, objArr == true ? 1 : 0));
                }
                if (str != null && !"null".equals(str)) {
                    hashSet.add(str);
                }
                bn9.g0(hashSet, Boolean.FALSE);
                oj7.s1(this.currentAccount).l4.g();
                oj7.s1(this.currentAccount).l4.i();
                lfc.Q = null;
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    public final void k0(hi6 hi6Var) {
        ki6 D0 = ki6.D0();
        int i = this.currentAccount;
        if (hi6Var.d != null) {
            if (!hi6Var.i() || hi6Var.k == Integer.MAX_VALUE) {
                if (D0.B == hi6Var) {
                    hi6 F0 = D0.z.getLanguage() != null ? D0.F0(D0.z.getLanguage()) : null;
                    if (F0 == null) {
                        F0 = D0.F0(ki6.H0(D0.z));
                    }
                    if (F0 == null) {
                        F0 = D0.F0("en");
                    }
                    D0.d(F0, true, false, i);
                }
                D0.K.remove(hi6Var);
                D0.L.remove(hi6Var);
                D0.M.remove(hi6Var.b());
                D0.O.remove(hi6Var);
                D0.J.remove(hi6Var);
                D0.N.remove(hi6Var.b());
                new File(hi6Var.d).delete();
                D0.a1();
                f0();
                ArrayList arrayList = this.e;
                if (arrayList != null) {
                    arrayList.remove(hi6Var);
                }
                d66 d66Var = this.a;
                if (d66Var != null) {
                    d66Var.f();
                }
                d66 d66Var2 = this.c;
                if (d66Var2 != null) {
                    d66Var2.f();
                }
            }
        }
    }

    public final boolean l0(int i, View view) {
        hi6 hi6Var;
        try {
            if (getParentActivity() != null && this.parentLayout != null && (view instanceof dwb)) {
                boolean z = this.b.getAdapter() == this.c;
                if (!z) {
                    i -= this.r;
                }
                if (z) {
                    hi6Var = (hi6) this.e.get(i);
                } else if (this.h.isEmpty() || i < 0 || i >= this.h.size()) {
                    if (!this.h.isEmpty()) {
                        i -= this.h.size() + 1;
                    }
                    hi6Var = (hi6) this.f.get(i);
                } else {
                    hi6Var = (hi6) this.h.get(i);
                }
                if (hi6Var != null && hi6Var.d != null && (!hi6Var.i() || hi6Var.k == Integer.MAX_VALUE)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    de deVar = alertDialog$Builder.a;
                    deVar.S = ki6.M0(2131751490, null);
                    deVar.U = bm.V2(ki6.a0("DeleteLocalizationText", null, 2131751491, hi6Var.a));
                    alertDialog$Builder.j(ki6.M0(2131751557, null), new v64(this, hi6Var, (byte) 11));
                    alertDialog$Builder.g(ki6.M0(2131752564, null), null);
                    showDialog(deVar);
                    TextView textView = (TextView) deVar.d(-1);
                    if (textView != null) {
                        izb.X(textView, gyb.k7, null);
                    }
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            cg4.g(e, true);
            return true;
        }
    }

    public final /* synthetic */ void m0() {
        if (this.isPaused) {
            return;
        }
        o0();
    }

    public final void n0(String str) {
        if (str != null) {
            Utilities.g.b(new uj5(this, str, (byte) 21));
            return;
        }
        this.e = null;
        if (this.b != null) {
            this.d.setVisibility(8);
            this.b.setAdapter(this.a);
        }
    }

    public final void o0() {
        if (this.simpleActionBar != null) {
            String M0 = ki6.M0(2131748775, null);
            if (!TextUtils.equals(this.simpleActionBar.getTitle(), M0)) {
                eva evaVar = this.simpleActionBar;
                f73 f73Var = f73.h;
                if (evaVar.N()) {
                    evaVar.c.f(M0, true, 350L, f73Var);
                } else {
                    evaVar.setTitle(M0);
                }
            }
        }
        d66 d66Var = this.a;
        if (d66Var != null) {
            d66Var.m(0, d66Var.b());
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        ki6 D0 = ki6.D0();
        int i = this.currentAccount;
        byte b = 0;
        z56 z56Var = new z56(this, b);
        String j0 = ki6.j0();
        if (oj7.s1(i).n4.C1.f() > 0) {
            if (oj7.e1().getBoolean("langpack_patched" + j0, false) || D0.Q) {
                return;
            }
            D0.Q = true;
            D0.Z0(i, null, true, new ai6(D0, j0, z56Var, b));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        f0();
        ki6.D0().V0(this.currentAccount, false);
        uv7.e().b(this, uv7.D4);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        uv7.e().n(this, uv7.D4);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        d66 d66Var = this.a;
        if (d66Var != null) {
            d66Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
