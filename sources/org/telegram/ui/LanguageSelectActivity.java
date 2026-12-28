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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class LanguageSelectActivity extends org.telegram.ui.ActionBar.e implements uv7 {
    public l66 a;
    private int autoTranslationPosition;
    public kf9 b;
    public l66 c;
    public g64 d;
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
        hashSet.add(Integer.valueOf(aje.u6));
        hashSet.add(Integer.valueOf(aje.A6));
        hashSet.add(Integer.valueOf(aje.V6));
        hashSet.add(Integer.valueOf(aje.X6));
        hashSet.add(Integer.valueOf(aje.c6));
        hashSet.add(Integer.valueOf(aje.n8));
        hashSet.add(Integer.valueOf(aje.u8));
        hashSet.add(Integer.valueOf(aje.p8));
        hashSet.add(Integer.valueOf(aje.m8));
        hashSet.add(Integer.valueOf(aje.X5));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        char c = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(ki6.M0(2131748696, null));
        jr5 jr5Var = this.parentLayout;
        if (jr5Var != null && ((ActionBarLayout) jr5Var).X0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new fz5(this, b));
        tta a = this.simpleActionBar.E().a(0, R.drawable.outline_header_search);
        a.N();
        a.H0 = new s30(this, (byte) 14);
        a.setSearchFieldHint(ki6.M0(2131745398, null));
        this.a = new l66(this, context, false, 0 == true ? 1 : 0);
        this.c = new l66(this, context, c == true ? 1 : 0, 0 == true ? 1 : 0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        g64 g64Var = new g64(context, null);
        this.d = g64Var;
        g64Var.setText(ki6.M0(2131747736, null));
        this.d.c();
        this.d.setShowAtCenter(true);
        kf9 kf9Var = new kf9(context, null);
        this.b = kf9Var;
        kf9Var.z1();
        this.b.setEmptyView(this.d);
        this.b.setLayoutManager(new tb6(1, false));
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        k66 k66Var = new k66(this);
        k66Var.n(400L);
        k66Var.C = false;
        k66Var.o(h63.h);
        this.b.setItemAnimator(k66Var);
        frameLayout.addView(this.b, nqh.c(-1.0f, -1));
        frameLayout.addView(this.d, nqh.c(-1.0f, -1));
        this.b.setOnItemClickListener(new dl4(this, (byte) 10));
        byte b2 = 26;
        this.b.setOnItemLongClickListener(new s15(this, b2));
        this.b.setOnScrollListener(new eq2(this, b2));
        return this.fragmentView;
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != yv7.H4 || this.a == null) {
            return;
        }
        m0();
        nm.h3(new g66(this, (byte) 1));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final kf9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new eke(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.W6));
        arrayList.add(new eke(this.b, 0, new Class[]{z56.class}, new String[]{"checkImage"}, (Drawable[]) null, (dke) null, aje.vi));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m0() {
        h66 h66Var = new h66(ki6.D0().B, 0 == true ? 1 : 0);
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
        Collections.sort(this.f, h66Var);
        Collections.sort(this.h, h66Var);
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
        ki6 D0 = ki6.D0();
        int i = this.currentAccount;
        byte b = 0;
        g66 g66Var = new g66(this, b);
        String j0 = ki6.j0();
        if (gj7.w1(i).r4.J1.f() > 0) {
            if (gj7.g1().getBoolean("langpack_patched" + j0, false) || D0.Q) {
                return;
            }
            D0.Q = true;
            D0.Z0(i, null, true, new ai6(D0, j0, g66Var, b));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        m0();
        ki6.D0().V0(this.currentAccount, false);
        yv7.e().b(this, yv7.H4);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        yv7.e().n(this, yv7.H4);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        l66 l66Var = this.a;
        if (l66Var != null) {
            l66Var.f();
        }
    }

    public final void p0() {
        this.simpleActionBar.y(true);
        v0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void q0(int i, View view) {
        hi6 hi6Var;
        byte b = 1;
        try {
            xfe xfeVar = null;
            Object[] objArr = 0;
            if (view instanceof xfe) {
                boolean z = o0() || n0();
                int i2 = this.manualTranslationPosition;
                int i3 = yv7.F1;
                if (i == i2) {
                    boolean z2 = !o0();
                    i0f i0fVar = getMessagesController().o4;
                    SharedPreferences.Editor edit = i0fVar.n.d4.edit();
                    i0fVar.s = Boolean.valueOf(z2);
                    edit.putBoolean("translate_button", z2).apply();
                    ((xfe) view).setChecked(z2);
                    yv7.f(this.currentAccount).k(i3, new Object[0]);
                } else if (i == this.autoTranslationPosition) {
                    boolean n0 = n0();
                    boolean z3 = !n0;
                    if (!n0 && !getUserConfig().p()) {
                        showDialog(new lt8((org.telegram.ui.ActionBar.e) this, 13, false));
                        return;
                    }
                    i0f i0fVar2 = getMessagesController().o4;
                    SharedPreferences.Editor edit2 = i0fVar2.n.d4.edit();
                    i0fVar2.r = Boolean.valueOf(z3);
                    edit2.putBoolean("translate_chat_button", z3).apply();
                    yv7.f(this.currentAccount).k(i3, new Object[0]);
                    ((xfe) view).setChecked(z3);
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
                        if (RecyclerView.U(childAt) == i4 && (childAt instanceof xfe)) {
                            xfeVar = (xfe) childAt;
                        }
                    }
                    if (xfeVar != null) {
                        xfeVar.setDivider(z4);
                    }
                    l66 l66Var = this.a;
                    int i6 = i4 + 1;
                    if (z4) {
                        l66Var.i(i6);
                        return;
                    } else {
                        l66Var.s(i6);
                        return;
                    }
                }
                return;
            }
            if (view instanceof rhe) {
                presentFragment(new gm9());
                return;
            }
            if (getParentActivity() == null || this.parentLayout == null || !(view instanceof wge)) {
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
                ze zeVar = new ze(3, null, getParentActivity());
                if (!z5) {
                    zeVar.r(500L);
                }
                i0f i0fVar3 = getMessagesController().o4;
                i0fVar3.c.clear();
                i0fVar3.e.clear();
                int c = ki6.D0().c(hi6Var2, true, false, false, true, this.currentAccount, new eg7((Object) this, (Object) zeVar, z5, (byte) 26));
                if (c != 0) {
                    zeVar.setOnCancelListener(new b21(c, b));
                }
                String str = hi6Var2.f;
                String str2 = hi6Var3.f;
                HashSet k0 = gm9.k0();
                HashSet hashSet = new HashSet(k0);
                if (k0.contains(str2) && !k0.contains(str)) {
                    Collection.-EL.removeIf(hashSet, new i66(str2, objArr == true ? 1 : 0));
                }
                if (str != null && !"null".equals(str)) {
                    hashSet.add(str);
                }
                gm9.n0(hashSet, Boolean.FALSE);
                gj7.w1(this.currentAccount).o4.g();
                gj7.w1(this.currentAccount).o4.i();
                i0f.U = null;
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    public final void r0(hi6 hi6Var) {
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
                m0();
                ArrayList arrayList = this.e;
                if (arrayList != null) {
                    arrayList.remove(hi6Var);
                }
                l66 l66Var = this.a;
                if (l66Var != null) {
                    l66Var.f();
                }
                l66 l66Var2 = this.c;
                if (l66Var2 != null) {
                    l66Var2.f();
                }
            }
        }
    }

    public final boolean s0(int i, View view) {
        hi6 hi6Var;
        try {
            if (getParentActivity() != null && this.parentLayout != null && (view instanceof wge)) {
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
                    ze zeVar = alertDialog$Builder.a;
                    zeVar.V = ki6.M0(2131751454, null);
                    zeVar.X = nm.X2(ki6.a0("DeleteLocalizationText", null, 2131751455, hi6Var.a));
                    alertDialog$Builder.j(ki6.M0(2131751521, null), new ix3(this, hi6Var, (byte) 14));
                    alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                    showDialog(zeVar);
                    TextView textView = (TextView) zeVar.d(-1);
                    if (textView != null) {
                        cke.X(textView, aje.k7, null);
                    }
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            tg4.g(e, true);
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
            Utilities.g.b(new j66(this, str, (byte) 0));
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
            String M0 = ki6.M0(2131748696, null);
            if (!TextUtils.equals(this.simpleActionBar.getTitle(), M0)) {
                mta mtaVar = this.simpleActionBar;
                h63 h63Var = h63.h;
                if (mtaVar.O()) {
                    mtaVar.c.f(M0, true, 350L, h63Var);
                } else {
                    mtaVar.setTitle(M0);
                }
            }
        }
        l66 l66Var = this.a;
        if (l66Var != null) {
            l66Var.m(0, l66Var.b());
        }
    }
}
