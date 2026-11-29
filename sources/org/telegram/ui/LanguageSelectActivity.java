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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class LanguageSelectActivity extends org.telegram.ui.ActionBar.e implements kp7 {
    public k16 a;
    private int autoTranslationPosition;
    public u99 b;
    public k16 c;
    public g44 d;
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
        hashSet.add(Integer.valueOf(brb.A6));
        hashSet.add(Integer.valueOf(brb.G6));
        hashSet.add(Integer.valueOf(brb.b7));
        hashSet.add(Integer.valueOf(brb.d7));
        hashSet.add(Integer.valueOf(brb.i6));
        hashSet.add(Integer.valueOf(brb.t8));
        hashSet.add(Integer.valueOf(brb.A8));
        hashSet.add(Integer.valueOf(brb.v8));
        hashSet.add(Integer.valueOf(brb.s8));
        hashSet.add(Integer.valueOf(brb.d6));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        boolean z = true;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(nd6.M0(2131748776, null));
        qm5 qm5Var = this.parentLayout;
        if (qm5Var != null && ((ActionBarLayout) qm5Var).U0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new tn5(this, (byte) 2));
        moa a = this.simpleActionBar.v().a(0, R.drawable.outline_header_search);
        a.N();
        a.C0 = new q20(this, (byte) 14);
        a.setSearchFieldHint(nd6.M0(2131745532, null));
        this.a = new k16(this, context, false, 0 == true ? 1 : 0);
        this.c = new k16(this, context, z, 0 == true ? 1 : 0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        g44 g44Var = new g44(context, null);
        this.d = g44Var;
        g44Var.setText(nd6.M0(2131747866, null));
        this.d.c();
        this.d.setShowAtCenter(true);
        u99 u99Var = new u99(context, null);
        this.b = u99Var;
        u99Var.t1();
        this.b.setEmptyView(this.d);
        this.b.setLayoutManager(new v66(1, false));
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        j16 j16Var = new j16(this);
        j16Var.n(400L);
        j16Var.C = false;
        j16Var.o(r53.h);
        this.b.setItemAnimator(j16Var);
        frameLayout.addView(this.b, dve.c(-1.0f, -1));
        frameLayout.addView(this.d, dve.c(-1.0f, -1));
        this.b.setOnItemClickListener(new mh4(this, (byte) 9));
        this.b.setOnItemLongClickListener(new ux4((Object) this, (byte) 25));
        this.b.setOnScrollListener(new wp2(this, (byte) 23));
        return this.fragmentView;
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != op7.B4 || this.a == null) {
            return;
        }
        e0();
        hm.c3(new g16(this, (byte) 1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e0() {
        h16 h16Var = new h16(nd6.D0().B, 0 == true ? 1 : 0);
        this.f = new ArrayList();
        this.h = new ArrayList(nd6.D0().K);
        ArrayList arrayList = nd6.D0().J;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ld6 ld6Var = (ld6) arrayList.get(i);
            if (ld6Var.k != Integer.MAX_VALUE) {
                this.f.add(ld6Var);
            } else {
                this.h.add(ld6Var);
            }
        }
        Collections.sort(this.f, h16Var);
        Collections.sort(this.h, h16Var);
    }

    public final boolean f0() {
        return getMessagesController().j4.t();
    }

    public final boolean g0() {
        return getMessagesController().j4.r();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final u99 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new csb(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.c7));
        arrayList.add(new csb(this.b, 0, new Class[]{z06.class}, new String[]{"checkImage"}, (Drawable[]) null, (bsb) null, brb.Di));
        return arrayList;
    }

    public final void h0() {
        this.simpleActionBar.p(true);
        n0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void i0(int i, View view) {
        ld6 ld6Var;
        byte b = 1;
        try {
            xnb xnbVar = null;
            Object[] objArr = 0;
            if (view instanceof xnb) {
                boolean z = g0() || f0();
                int i2 = this.manualTranslationPosition;
                int i3 = op7.D1;
                if (i == i2) {
                    boolean z2 = !g0();
                    b8c b8cVar = getMessagesController().j4;
                    SharedPreferences.Editor edit = b8cVar.n.Y3.edit();
                    b8cVar.s = Boolean.valueOf(z2);
                    edit.putBoolean("translate_button", z2).apply();
                    ((xnb) view).setChecked(z2);
                    op7.f(this.currentAccount).k(i3, new Object[0]);
                } else if (i == this.autoTranslationPosition) {
                    boolean f0 = f0();
                    boolean z3 = !f0;
                    if (!f0 && !getUserConfig().p()) {
                        showDialog(new jn8((org.telegram.ui.ActionBar.e) this, 13, false));
                        return;
                    }
                    b8c b8cVar2 = getMessagesController().j4;
                    SharedPreferences.Editor edit2 = b8cVar2.n.Y3.edit();
                    b8cVar2.r = Boolean.valueOf(z3);
                    edit2.putBoolean("translate_chat_button", z3).apply();
                    op7.f(this.currentAccount).k(i3, new Object[0]);
                    ((xnb) view).setChecked(z3);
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
                        if (RecyclerView.S(childAt) == i4 && (childAt instanceof xnb)) {
                            xnbVar = (xnb) childAt;
                        }
                    }
                    if (xnbVar != null) {
                        xnbVar.setDivider(z4);
                    }
                    k16 k16Var = this.a;
                    int i6 = i4 + 1;
                    if (z4) {
                        k16Var.i(i6);
                        return;
                    } else {
                        k16Var.s(i6);
                        return;
                    }
                }
                return;
            }
            if (view instanceof rpb) {
                presentFragment(new yg9());
                return;
            }
            if (getParentActivity() == null || this.parentLayout == null || !(view instanceof wob)) {
                return;
            }
            Object[] objArr2 = this.b.getAdapter() == this.c;
            if (objArr2 == false) {
                i -= this.r;
            }
            if (objArr2 == true) {
                ld6Var = (ld6) this.e.get(i);
            } else if (this.h.isEmpty() || i < 0 || i >= this.h.size()) {
                if (!this.h.isEmpty()) {
                    i -= this.h.size() + 1;
                }
                ld6Var = (ld6) this.f.get(i);
            } else {
                ld6Var = (ld6) this.h.get(i);
            }
            ld6 ld6Var2 = ld6Var;
            if (ld6Var2 != null) {
                ld6 ld6Var3 = nd6.D0().B;
                boolean z5 = ld6Var3 == ld6Var2;
                ie ieVar = new ie(3, null, getParentActivity());
                if (!z5) {
                    ieVar.q(500L);
                }
                b8c b8cVar3 = getMessagesController().j4;
                b8cVar3.c.clear();
                b8cVar3.e.clear();
                int c = nd6.D0().c(ld6Var2, true, false, false, true, this.currentAccount, new ec7((Object) this, (Object) ieVar, z5, (byte) 25));
                if (c != 0) {
                    ieVar.setOnCancelListener(new j11(c, b));
                }
                String str = ld6Var2.f;
                String str2 = ld6Var3.f;
                HashSet c0 = yg9.c0();
                HashSet hashSet = new HashSet(c0);
                if (c0.contains(str2) && !c0.contains(str)) {
                    Collection.-EL.removeIf(hashSet, new i16(str2, objArr == true ? 1 : 0));
                }
                if (str != null && !"null".equals(str)) {
                    hashSet.add(str);
                }
                yg9.f0(hashSet, Boolean.FALSE);
                ye7.t1(this.currentAccount).j4.f();
                ye7.t1(this.currentAccount).j4.h();
                b8c.P = null;
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(ld6 ld6Var) {
        nd6 D0 = nd6.D0();
        int i = this.currentAccount;
        if (ld6Var.d != null) {
            if (!ld6Var.i() || ld6Var.k == Integer.MAX_VALUE) {
                if (D0.B == ld6Var) {
                    ld6 F0 = D0.z.getLanguage() != null ? D0.F0(D0.z.getLanguage()) : null;
                    if (F0 == null) {
                        F0 = D0.F0(nd6.H0(D0.z));
                    }
                    if (F0 == null) {
                        F0 = D0.F0("en");
                    }
                    D0.d(F0, true, false, i);
                }
                D0.K.remove(ld6Var);
                D0.L.remove(ld6Var);
                D0.M.remove(ld6Var.b());
                D0.O.remove(ld6Var);
                D0.J.remove(ld6Var);
                D0.N.remove(ld6Var.b());
                new File(ld6Var.d).delete();
                D0.a1();
                e0();
                ArrayList arrayList = this.e;
                if (arrayList != null) {
                    arrayList.remove(ld6Var);
                }
                k16 k16Var = this.a;
                if (k16Var != null) {
                    k16Var.f();
                }
                k16 k16Var2 = this.c;
                if (k16Var2 != null) {
                    k16Var2.f();
                }
            }
        }
    }

    public final boolean k0(int i, View view) {
        ld6 ld6Var;
        try {
            if (getParentActivity() != null && this.parentLayout != null && (view instanceof wob)) {
                boolean z = this.b.getAdapter() == this.c;
                if (!z) {
                    i -= this.r;
                }
                if (z) {
                    ld6Var = (ld6) this.e.get(i);
                } else if (this.h.isEmpty() || i < 0 || i >= this.h.size()) {
                    if (!this.h.isEmpty()) {
                        i -= this.h.size() + 1;
                    }
                    ld6Var = (ld6) this.f.get(i);
                } else {
                    ld6Var = (ld6) this.h.get(i);
                }
                if (ld6Var != null && ld6Var.d != null && (!ld6Var.i() || ld6Var.k == Integer.MAX_VALUE)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    ie ieVar = alertDialog$Builder.a;
                    ieVar.S = nd6.M0(2131751464, null);
                    ieVar.U = hm.S2(nd6.a0("DeleteLocalizationText", null, 2131751465, ld6Var.a));
                    alertDialog$Builder.j(nd6.M0(2131751531, null), new z44(this, ld6Var, (byte) 10));
                    alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                    showDialog(ieVar);
                    TextView textView = (TextView) ieVar.c(-1);
                    if (textView != null) {
                        asb.X(textView, brb.q7, null);
                    }
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            fd4.g(e, true);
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
            Utilities.g.c(new hi5(this, str, (byte) 18));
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
            String M0 = nd6.M0(2131748776, null);
            if (!TextUtils.equals(this.simpleActionBar.getTitle(), M0)) {
                this.simpleActionBar.L(M0, true, 350L, r53.h);
            }
        }
        k16 k16Var = this.a;
        if (k16Var != null) {
            k16Var.l(0, k16Var.b());
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        nd6 D0 = nd6.D0();
        int i = this.currentAccount;
        byte b = 0;
        g16 g16Var = new g16(this, b);
        String j0 = nd6.j0();
        if (ye7.t1(i).m4.B1.f() > 0) {
            if (ye7.f1().getBoolean("langpack_patched" + j0, false) || D0.Q) {
                return;
            }
            D0.Q = true;
            D0.Z0(i, null, true, new ed6(D0, j0, g16Var, b));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        e0();
        nd6.D0().V0(this.currentAccount, false);
        op7.e().b(this, op7.B4);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        op7.e().n(this, op7.B4);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        k16 k16Var = this.a;
        if (k16Var != null) {
            k16Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
