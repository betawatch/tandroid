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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public class LanguageSelectActivity extends org.telegram.ui.ActionBar.e implements nv7 {
    public a66 a;
    private int autoTranslationPosition;
    public dg9 b;
    public a66 c;
    public b64 d;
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
        hashSet.add(Integer.valueOf(cyb.u6));
        hashSet.add(Integer.valueOf(cyb.A6));
        hashSet.add(Integer.valueOf(cyb.V6));
        hashSet.add(Integer.valueOf(cyb.X6));
        hashSet.add(Integer.valueOf(cyb.c6));
        hashSet.add(Integer.valueOf(cyb.n8));
        hashSet.add(Integer.valueOf(cyb.u8));
        hashSet.add(Integer.valueOf(cyb.p8));
        hashSet.add(Integer.valueOf(cyb.m8));
        hashSet.add(Integer.valueOf(cyb.X5));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        char c = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(hi6.M0(2131748775, null));
        fr5 fr5Var = this.parentLayout;
        if (fr5Var != null && ((ActionBarLayout) fr5Var).U0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new ny5(this, b));
        iva a = this.simpleActionBar.D().a(0, R.drawable.outline_header_search);
        a.N();
        a.E0 = new y20(this, (byte) 14);
        a.setSearchFieldHint(hi6.M0(2131745476, null));
        this.a = new a66(this, context, false, 0 == true ? 1 : 0);
        this.c = new a66(this, context, c == true ? 1 : 0, 0 == true ? 1 : 0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        b64 b64Var = new b64(context, null);
        this.d = b64Var;
        b64Var.setText(hi6.M0(2131747813, null));
        this.d.c();
        this.d.setShowAtCenter(true);
        dg9 dg9Var = new dg9(context, null);
        this.b = dg9Var;
        dg9Var.y1();
        this.b.setEmptyView(this.d);
        this.b.setLayoutManager(new nb6(1, false));
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        z56 z56Var = new z56(this);
        z56Var.n(400L);
        z56Var.C = false;
        z56Var.o(f73.h);
        this.b.setItemAnimator(z56Var);
        frameLayout.addView(this.b, h3f.c(-1.0f, -1));
        frameLayout.addView(this.d, h3f.c(-1.0f, -1));
        this.b.setOnItemClickListener(new zk4(this, (byte) 9));
        this.b.setOnItemLongClickListener(new z55((Object) this, (byte) 22));
        this.b.setOnScrollListener(new br2(this, (byte) 24));
        return this.fragmentView;
    }

    @Override // nv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != rv7.D4 || this.a == null) {
            return;
        }
        f0();
        bm.f3(new w56(this, (byte) 1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f0() {
        x56 x56Var = new x56(hi6.D0().B, 0 == true ? 1 : 0);
        this.f = new ArrayList();
        this.h = new ArrayList(hi6.D0().K);
        ArrayList arrayList = hi6.D0().J;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ei6 ei6Var = (ei6) arrayList.get(i);
            if (ei6Var.k != Integer.MAX_VALUE) {
                this.f.add(ei6Var);
            } else {
                this.h.add(ei6Var);
            }
        }
        Collections.sort(this.f, x56Var);
        Collections.sort(this.h, x56Var);
    }

    public final boolean g0() {
        return getMessagesController().l4.u();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final dg9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new gzb(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.W6));
        arrayList.add(new gzb(this.b, 0, new Class[]{p56.class}, new String[]{"checkImage"}, (Drawable[]) null, (fzb) null, cyb.vi));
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
        ei6 ei6Var;
        byte b = 1;
        try {
            avb avbVar = null;
            Object[] objArr = 0;
            if (view instanceof avb) {
                boolean z = h0() || g0();
                int i2 = this.manualTranslationPosition;
                int i3 = rv7.F1;
                if (i == i2) {
                    boolean z2 = !h0();
                    hfc hfcVar = getMessagesController().l4;
                    SharedPreferences.Editor edit = hfcVar.n.a4.edit();
                    hfcVar.s = Boolean.valueOf(z2);
                    edit.putBoolean("translate_button", z2).apply();
                    ((avb) view).setChecked(z2);
                    rv7.f(this.currentAccount).k(i3, new Object[0]);
                } else if (i == this.autoTranslationPosition) {
                    boolean g0 = g0();
                    boolean z3 = !g0;
                    if (!g0 && !getUserConfig().p()) {
                        showDialog(new rt8((org.telegram.ui.ActionBar.e) this, 13, false));
                        return;
                    }
                    hfc hfcVar2 = getMessagesController().l4;
                    SharedPreferences.Editor edit2 = hfcVar2.n.a4.edit();
                    hfcVar2.r = Boolean.valueOf(z3);
                    edit2.putBoolean("translate_chat_button", z3).apply();
                    rv7.f(this.currentAccount).k(i3, new Object[0]);
                    ((avb) view).setChecked(z3);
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
                        if (RecyclerView.T(childAt) == i4 && (childAt instanceof avb)) {
                            avbVar = (avb) childAt;
                        }
                    }
                    if (avbVar != null) {
                        avbVar.setDivider(z4);
                    }
                    a66 a66Var = this.a;
                    int i6 = i4 + 1;
                    if (z4) {
                        a66Var.i(i6);
                        return;
                    } else {
                        a66Var.s(i6);
                        return;
                    }
                }
                return;
            }
            if (view instanceof uwb) {
                presentFragment(new ym9());
                return;
            }
            if (getParentActivity() == null || this.parentLayout == null || !(view instanceof zvb)) {
                return;
            }
            Object[] objArr2 = this.b.getAdapter() == this.c;
            if (objArr2 == false) {
                i -= this.r;
            }
            if (objArr2 == true) {
                ei6Var = (ei6) this.e.get(i);
            } else if (this.h.isEmpty() || i < 0 || i >= this.h.size()) {
                if (!this.h.isEmpty()) {
                    i -= this.h.size() + 1;
                }
                ei6Var = (ei6) this.f.get(i);
            } else {
                ei6Var = (ei6) this.h.get(i);
            }
            ei6 ei6Var2 = ei6Var;
            if (ei6Var2 != null) {
                ei6 ei6Var3 = hi6.D0().B;
                boolean z5 = ei6Var3 == ei6Var2;
                de deVar = new de(3, null, getParentActivity());
                if (!z5) {
                    deVar.r(500L);
                }
                hfc hfcVar3 = getMessagesController().l4;
                hfcVar3.c.clear();
                hfcVar3.e.clear();
                int c = hi6.D0().c(ei6Var2, true, false, false, true, this.currentAccount, new pg7((Object) this, (Object) deVar, z5, (byte) 25));
                if (c != 0) {
                    deVar.setOnCancelListener(new s11(c, b));
                }
                String str = ei6Var2.f;
                String str2 = ei6Var3.f;
                HashSet d0 = ym9.d0();
                HashSet hashSet = new HashSet(d0);
                if (d0.contains(str2) && !d0.contains(str)) {
                    Collection.-EL.removeIf(hashSet, new y56(str2, objArr == true ? 1 : 0));
                }
                if (str != null && !"null".equals(str)) {
                    hashSet.add(str);
                }
                ym9.g0(hashSet, Boolean.FALSE);
                lj7.s1(this.currentAccount).l4.g();
                lj7.s1(this.currentAccount).l4.i();
                hfc.Q = null;
            }
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    public final void k0(ei6 ei6Var) {
        hi6 D0 = hi6.D0();
        int i = this.currentAccount;
        if (ei6Var.d != null) {
            if (!ei6Var.i() || ei6Var.k == Integer.MAX_VALUE) {
                if (D0.B == ei6Var) {
                    ei6 F0 = D0.z.getLanguage() != null ? D0.F0(D0.z.getLanguage()) : null;
                    if (F0 == null) {
                        F0 = D0.F0(hi6.H0(D0.z));
                    }
                    if (F0 == null) {
                        F0 = D0.F0("en");
                    }
                    D0.d(F0, true, false, i);
                }
                D0.K.remove(ei6Var);
                D0.L.remove(ei6Var);
                D0.M.remove(ei6Var.b());
                D0.O.remove(ei6Var);
                D0.J.remove(ei6Var);
                D0.N.remove(ei6Var.b());
                new File(ei6Var.d).delete();
                D0.a1();
                f0();
                ArrayList arrayList = this.e;
                if (arrayList != null) {
                    arrayList.remove(ei6Var);
                }
                a66 a66Var = this.a;
                if (a66Var != null) {
                    a66Var.f();
                }
                a66 a66Var2 = this.c;
                if (a66Var2 != null) {
                    a66Var2.f();
                }
            }
        }
    }

    public final boolean l0(int i, View view) {
        ei6 ei6Var;
        try {
            if (getParentActivity() != null && this.parentLayout != null && (view instanceof zvb)) {
                boolean z = this.b.getAdapter() == this.c;
                if (!z) {
                    i -= this.r;
                }
                if (z) {
                    ei6Var = (ei6) this.e.get(i);
                } else if (this.h.isEmpty() || i < 0 || i >= this.h.size()) {
                    if (!this.h.isEmpty()) {
                        i -= this.h.size() + 1;
                    }
                    ei6Var = (ei6) this.f.get(i);
                } else {
                    ei6Var = (ei6) this.h.get(i);
                }
                if (ei6Var != null && ei6Var.d != null && (!ei6Var.i() || ei6Var.k == Integer.MAX_VALUE)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    de deVar = alertDialog$Builder.a;
                    deVar.S = hi6.M0(2131751490, null);
                    deVar.U = bm.V2(hi6.a0("DeleteLocalizationText", null, 2131751491, ei6Var.a));
                    alertDialog$Builder.j(hi6.M0(2131751557, null), new u64(this, ei6Var, (byte) 11));
                    alertDialog$Builder.g(hi6.M0(2131752564, null), null);
                    showDialog(deVar);
                    TextView textView = (TextView) deVar.d(-1);
                    if (textView != null) {
                        ezb.X(textView, cyb.k7, null);
                    }
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            bg4.g(e, true);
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
            Utilities.g.b(new rj5(this, str, (byte) 21));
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
            String M0 = hi6.M0(2131748775, null);
            if (!TextUtils.equals(this.simpleActionBar.getTitle(), M0)) {
                bva bvaVar = this.simpleActionBar;
                f73 f73Var = f73.h;
                if (bvaVar.N()) {
                    bvaVar.c.f(M0, true, 350L, f73Var);
                } else {
                    bvaVar.setTitle(M0);
                }
            }
        }
        a66 a66Var = this.a;
        if (a66Var != null) {
            a66Var.m(0, a66Var.b());
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        hi6 D0 = hi6.D0();
        int i = this.currentAccount;
        byte b = 0;
        w56 w56Var = new w56(this, b);
        String j0 = hi6.j0();
        if (lj7.s1(i).n4.C1.f() > 0) {
            if (lj7.e1().getBoolean("langpack_patched" + j0, false) || D0.Q) {
                return;
            }
            D0.Q = true;
            D0.Z0(i, null, true, new xh6(D0, j0, w56Var, b));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        f0();
        hi6.D0().V0(this.currentAccount, false);
        rv7.e().b(this, rv7.D4);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        rv7.e().n(this, rv7.D4);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        a66 a66Var = this.a;
        if (a66Var != null) {
            a66Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
