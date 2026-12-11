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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public class LanguageSelectActivity extends org.telegram.ui.ActionBar.e implements nu7 {
    public c56 a;
    private int autoTranslationPosition;
    public ye9 b;
    public c56 c;
    public l54 d;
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
        hashSet.add(Integer.valueOf(jwb.A6));
        hashSet.add(Integer.valueOf(jwb.G6));
        hashSet.add(Integer.valueOf(jwb.b7));
        hashSet.add(Integer.valueOf(jwb.d7));
        hashSet.add(Integer.valueOf(jwb.i6));
        hashSet.add(Integer.valueOf(jwb.t8));
        hashSet.add(Integer.valueOf(jwb.A8));
        hashSet.add(Integer.valueOf(jwb.v8));
        hashSet.add(Integer.valueOf(jwb.s8));
        hashSet.add(Integer.valueOf(jwb.d6));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        char c = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(jh6.M0(2131748784, null));
        iq5 iq5Var = this.parentLayout;
        if (iq5Var != null && ((ActionBarLayout) iq5Var).U0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new px5(this, b));
        xta a = this.simpleActionBar.D().a(0, R.drawable.outline_header_search);
        a.N();
        a.E0 = new y20(this, (byte) 14);
        a.setSearchFieldHint(jh6.M0(2131745492, null));
        this.a = new c56(this, context, false, 0 == true ? 1 : 0);
        this.c = new c56(this, context, c == true ? 1 : 0, 0 == true ? 1 : 0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        l54 l54Var = new l54(context, null);
        this.d = l54Var;
        l54Var.setText(jh6.M0(2131747829, null));
        this.d.c();
        this.d.setShowAtCenter(true);
        ye9 ye9Var = new ye9(context, null);
        this.b = ye9Var;
        ye9Var.y1();
        this.b.setEmptyView(this.d);
        this.b.setLayoutManager(new pa6(1, false));
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        b56 b56Var = new b56(this);
        b56Var.n(400L);
        b56Var.C = false;
        b56Var.o(r63.h);
        this.b.setItemAnimator(b56Var);
        frameLayout.addView(this.b, b1f.c(-1.0f, -1));
        frameLayout.addView(this.d, b1f.c(-1.0f, -1));
        this.b.setOnItemClickListener(new lk4(this, (byte) 9));
        this.b.setOnItemLongClickListener(new c35((Object) this, (byte) 23));
        this.b.setOnScrollListener(new pq2(this, (byte) 24));
        return this.fragmentView;
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != ru7.D4 || this.a == null) {
            return;
        }
        f0();
        am.f3(new y46(this, (byte) 1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f0() {
        z46 z46Var = new z46(jh6.D0().B, 0 == true ? 1 : 0);
        this.f = new ArrayList();
        this.h = new ArrayList(jh6.D0().K);
        ArrayList arrayList = jh6.D0().J;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            gh6 gh6Var = (gh6) arrayList.get(i);
            if (gh6Var.k != Integer.MAX_VALUE) {
                this.f.add(gh6Var);
            } else {
                this.h.add(gh6Var);
            }
        }
        Collections.sort(this.f, z46Var);
        Collections.sort(this.h, z46Var);
    }

    public final boolean g0() {
        return getMessagesController().l4.u();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ye9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new jxb(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.c7));
        arrayList.add(new jxb(this.b, 0, new Class[]{r46.class}, new String[]{"checkImage"}, (Drawable[]) null, (ixb) null, jwb.Bi));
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
        gh6 gh6Var;
        byte b = 1;
        try {
            ftb ftbVar = null;
            Object[] objArr = 0;
            if (view instanceof ftb) {
                boolean z = h0() || g0();
                int i2 = this.manualTranslationPosition;
                int i3 = ru7.F1;
                if (i == i2) {
                    boolean z2 = !h0();
                    hdc hdcVar = getMessagesController().l4;
                    SharedPreferences.Editor edit = hdcVar.n.a4.edit();
                    hdcVar.s = Boolean.valueOf(z2);
                    edit.putBoolean("translate_button", z2).apply();
                    ((ftb) view).setChecked(z2);
                    ru7.f(this.currentAccount).k(i3, new Object[0]);
                } else if (i == this.autoTranslationPosition) {
                    boolean g0 = g0();
                    boolean z3 = !g0;
                    if (!g0 && !getUserConfig().p()) {
                        showDialog(new os8((org.telegram.ui.ActionBar.e) this, 13, false));
                        return;
                    }
                    hdc hdcVar2 = getMessagesController().l4;
                    SharedPreferences.Editor edit2 = hdcVar2.n.a4.edit();
                    hdcVar2.r = Boolean.valueOf(z3);
                    edit2.putBoolean("translate_chat_button", z3).apply();
                    ru7.f(this.currentAccount).k(i3, new Object[0]);
                    ((ftb) view).setChecked(z3);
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
                        if (RecyclerView.S(childAt) == i4 && (childAt instanceof ftb)) {
                            ftbVar = (ftb) childAt;
                        }
                    }
                    if (ftbVar != null) {
                        ftbVar.setDivider(z4);
                    }
                    c56 c56Var = this.a;
                    int i6 = i4 + 1;
                    if (z4) {
                        c56Var.i(i6);
                        return;
                    } else {
                        c56Var.r(i6);
                        return;
                    }
                }
                return;
            }
            if (view instanceof avb) {
                presentFragment(new sl9());
                return;
            }
            if (getParentActivity() == null || this.parentLayout == null || !(view instanceof eub)) {
                return;
            }
            Object[] objArr2 = this.b.getAdapter() == this.c;
            if (objArr2 == false) {
                i -= this.r;
            }
            if (objArr2 == true) {
                gh6Var = (gh6) this.e.get(i);
            } else if (this.h.isEmpty() || i < 0 || i >= this.h.size()) {
                if (!this.h.isEmpty()) {
                    i -= this.h.size() + 1;
                }
                gh6Var = (gh6) this.f.get(i);
            } else {
                gh6Var = (gh6) this.h.get(i);
            }
            gh6 gh6Var2 = gh6Var;
            if (gh6Var2 != null) {
                gh6 gh6Var3 = jh6.D0().B;
                boolean z5 = gh6Var3 == gh6Var2;
                ce ceVar = new ce(3, null, getParentActivity());
                if (!z5) {
                    ceVar.r(500L);
                }
                hdc hdcVar3 = getMessagesController().l4;
                hdcVar3.c.clear();
                hdcVar3.e.clear();
                int c = jh6.D0().c(gh6Var2, true, false, false, true, this.currentAccount, new pf7((Object) this, (Object) ceVar, z5, (byte) 25));
                if (c != 0) {
                    ceVar.setOnCancelListener(new s11(c, b));
                }
                String str = gh6Var2.f;
                String str2 = gh6Var3.f;
                HashSet d0 = sl9.d0();
                HashSet hashSet = new HashSet(d0);
                if (d0.contains(str2) && !d0.contains(str)) {
                    Collection.-EL.removeIf(hashSet, new a56(str2, objArr == true ? 1 : 0));
                }
                if (str != null && !"null".equals(str)) {
                    hashSet.add(str);
                }
                sl9.g0(hashSet, Boolean.FALSE);
                li7.s1(this.currentAccount).l4.g();
                li7.s1(this.currentAccount).l4.i();
                hdc.Q = null;
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    public final void k0(gh6 gh6Var) {
        jh6 D0 = jh6.D0();
        int i = this.currentAccount;
        if (gh6Var.d != null) {
            if (!gh6Var.i() || gh6Var.k == Integer.MAX_VALUE) {
                if (D0.B == gh6Var) {
                    gh6 F0 = D0.z.getLanguage() != null ? D0.F0(D0.z.getLanguage()) : null;
                    if (F0 == null) {
                        F0 = D0.F0(jh6.H0(D0.z));
                    }
                    if (F0 == null) {
                        F0 = D0.F0("en");
                    }
                    D0.d(F0, true, false, i);
                }
                D0.K.remove(gh6Var);
                D0.L.remove(gh6Var);
                D0.M.remove(gh6Var.b());
                D0.O.remove(gh6Var);
                D0.J.remove(gh6Var);
                D0.N.remove(gh6Var.b());
                new File(gh6Var.d).delete();
                D0.a1();
                f0();
                ArrayList arrayList = this.e;
                if (arrayList != null) {
                    arrayList.remove(gh6Var);
                }
                c56 c56Var = this.a;
                if (c56Var != null) {
                    c56Var.f();
                }
                c56 c56Var2 = this.c;
                if (c56Var2 != null) {
                    c56Var2.f();
                }
            }
        }
    }

    public final boolean l0(int i, View view) {
        gh6 gh6Var;
        try {
            if (getParentActivity() != null && this.parentLayout != null && (view instanceof eub)) {
                boolean z = this.b.getAdapter() == this.c;
                if (!z) {
                    i -= this.r;
                }
                if (z) {
                    gh6Var = (gh6) this.e.get(i);
                } else if (this.h.isEmpty() || i < 0 || i >= this.h.size()) {
                    if (!this.h.isEmpty()) {
                        i -= this.h.size() + 1;
                    }
                    gh6Var = (gh6) this.f.get(i);
                } else {
                    gh6Var = (gh6) this.h.get(i);
                }
                if (gh6Var != null && gh6Var.d != null && (!gh6Var.i() || gh6Var.k == Integer.MAX_VALUE)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    ce ceVar = alertDialog$Builder.a;
                    ceVar.S = jh6.M0(2131751490, null);
                    ceVar.U = am.V2(jh6.a0("DeleteLocalizationText", null, 2131751491, gh6Var.a));
                    alertDialog$Builder.j(jh6.M0(2131751557, null), new e64(this, gh6Var, (byte) 10));
                    alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                    showDialog(ceVar);
                    TextView textView = (TextView) ceVar.d(-1);
                    if (textView != null) {
                        hxb.X(textView, jwb.q7, null);
                    }
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            lf4.g(e, true);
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
            Utilities.g.b(new ti5(this, str, (byte) 22));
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
            String M0 = jh6.M0(2131748784, null);
            if (!TextUtils.equals(this.simpleActionBar.getTitle(), M0)) {
                qta qtaVar = this.simpleActionBar;
                r63 r63Var = r63.h;
                if (qtaVar.N()) {
                    qtaVar.c.e(M0, true, 350L, r63Var);
                } else {
                    qtaVar.setTitle(M0);
                }
            }
        }
        c56 c56Var = this.a;
        if (c56Var != null) {
            c56Var.m(0, c56Var.b());
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        jh6 D0 = jh6.D0();
        int i = this.currentAccount;
        byte b = 0;
        y46 y46Var = new y46(this, b);
        String j0 = jh6.j0();
        if (li7.s1(i).n4.D1.f() > 0) {
            if (li7.e1().getBoolean("langpack_patched" + j0, false) || D0.Q) {
                return;
            }
            D0.Q = true;
            D0.Z0(i, null, true, new zg6(D0, j0, y46Var, b));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        f0();
        jh6.D0().V0(this.currentAccount, false);
        ru7.e().b(this, ru7.D4);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ru7.e().n(this, ru7.D4);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        c56 c56Var = this.a;
        if (c56Var != null) {
            c56Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
