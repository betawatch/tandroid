// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.style.URLSpan;
import android.util.LongSparseArray;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class f67 extends FrameLayout {
    public static final /* synthetic */ int h0 = 0;
    public final c8 H;
    public final j67 I;
    public final FrameLayout J;
    public final j67 K;
    public final j67 L;
    public final int M;
    public final yy6 N;
    public boolean O;
    public int P;
    public int Q;
    public boolean R;
    public boolean S;
    public AnimatorSet T;
    public final Rect U;
    public int V;
    public float W;
    public final int a;
    public int a0;
    public final w91 b;
    public boolean b0;
    public final t57 c;
    public boolean c0;
    public final pte d;
    public int d0;
    public final jt1 e;
    public int e0;
    public final pv f;
    public boolean f0;
    public final /* synthetic */ k67 g0;
    public final c67 h;
    public final xs n;
    public p57 r;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout s;
    public final a67 w;
    public final a67 x;
    public final c8 y;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x06d3  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0701  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x06d8  */
    /* JADX WARN: Type inference failed for: r11v7, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7, types: [org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout] */
    /* JADX WARN: Type inference failed for: r12v8, types: [org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout] */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r13v10, types: [android.graphics.drawable.Drawable, bwe, java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8, types: [android.graphics.drawable.Drawable, java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r2v58, types: [android.view.View, c8] */
    /* JADX WARN: Type inference failed for: r2v59, types: [android.view.View, c8] */
    /* JADX WARN: Type inference failed for: r2v64, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r2v65, types: [android.view.View, c8] */
    /* JADX WARN: Type inference failed for: r2v66, types: [android.view.View, c8] */
    /* JADX WARN: Type inference failed for: r2v73, types: [a67, android.view.View, c8] */
    /* JADX WARN: Type inference failed for: r2v74, types: [a67, android.view.View, c8] */
    /* JADX WARN: Type inference failed for: r35v0, types: [android.view.KeyEvent$Callback, android.view.View, android.view.ViewGroup, android.widget.FrameLayout, f67, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v122, types: [org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout] */
    /* JADX WARN: Type inference failed for: r3v3, types: [android.view.View, android.view.ViewGroup, gla, w91] */
    /* JADX WARN: Type inference failed for: r3v6, types: [bn0] */
    /* JADX WARN: Type inference failed for: r8v11, types: [android.view.View, org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public f67(k67 k67Var, Context context, int i) {
        super(r5);
        r57 r57Var;
        ViewOutlineProvider viewOutlineProvider;
        Context context2;
        f67 f67Var;
        boolean z;
        j67 j67Var;
        j67 j67Var2;
        f67 f67Var2;
        int i2;
        pte m;
        float f;
        Object obj;
        ?? r13;
        ?? r12;
        r57 r57Var2;
        boolean z2;
        ?? r132;
        Context context3 = context;
        this.g0 = k67Var;
        byte b = 1;
        this.O = true;
        this.P = -1;
        this.Q = -1;
        final byte b2 = 0;
        this.R = false;
        this.U = new Rect();
        this.b0 = false;
        this.f0 = true;
        this.N = new yy6((Object) context3, (byte) 28);
        this.a = i;
        setOnTouchListener(new d7(this, (byte) 10));
        byte b3 = 6;
        ?? w91Var = new w91(b3, context3, this);
        this.b = w91Var;
        iu1 iu1Var = k67Var.J;
        boolean z3 = k67Var.b;
        r57 r57Var3 = k67Var.d;
        Drawable m2 = iu1Var.m();
        if (iu1Var.f == null) {
            int i3 = eve.a;
        }
        w91Var.O(m2);
        w91Var.setOccupyStatusBar(false);
        w91Var.setOutlineProvider(new tm0(this, (byte) 7));
        w91Var.setClipToOutline(true);
        w91Var.setElevation(pm.M(4.0f));
        t57 t57Var = new t57(context3, iu1Var);
        this.c = t57Var;
        fwe.h(eve.m8, iu1Var, t57Var);
        jt1 jt1Var = new jt1((f67) this);
        this.e = jt1Var;
        jt1Var.D = new vr1(this, b);
        pv pvVar = new pv(this, context3, iu1Var, (byte) 29);
        this.f = pvVar;
        c67 c67Var = new c67(this, pvVar, iu1Var);
        this.h = c67Var;
        pvVar.setItemAnimator(c67Var);
        pvVar.setOnScrollListener(new d67(this, b2));
        pvVar.setOnItemClickListener(new kf1(this, (byte) 3));
        xs xsVar = new xs(this, b3);
        this.n = xsVar;
        pvVar.setAdapter(xsVar);
        pvVar.setPadding(0, pm.M(4.0f), 0, pm.M(4.0f));
        qv qvVar = new qv(this, (byte) 2);
        qvVar.O = new rv(this, (byte) 13);
        pvVar.setClipToPadding(false);
        pvVar.setLayoutManager(qvVar);
        pvVar.i(new ah3((byte) 9));
        w91Var.addView(pvVar);
        addView(w91Var, f2i.d(-1, 400.0f, 0, 8.0f, 0.0f, 8.0f, 0.0f));
        w91Var.addView(t57Var, f2i.c(-2.0f, -1));
        ?? actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert2, 1, iu1Var, getContext());
        this.s = actionBarPopupWindow$ActionBarPopupWindowLayout;
        actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().setOnForegroundOpenFinished(new y57(this, (byte) 1));
        zm0 c = k67Var.K.c(actionBarPopupWindow$ActionBarPopupWindowLayout, null, false);
        c.q(n3h.k(iu1Var));
        c.r(pm.M(8.0f));
        c.V.e = true;
        c.s(pm.M(12.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(c);
        addView(actionBarPopupWindow$ActionBarPopupWindowLayout, f2i.c(-2.0f, -2));
        if (i == 0) {
            p57 p57Var = r57Var3.a;
            boolean z4 = r57Var3.s;
            if (p57Var != null) {
                if (!p57Var.j || r57Var3.i) {
                    f = 48.0f;
                    obj = actionBarPopupWindow$ActionBarPopupWindowLayout;
                    r13 = 0;
                    r57Var = r57Var3;
                } else {
                    LinearLayout j = s98.j(context3, 1);
                    if (z3) {
                        r57Var2 = r57Var3;
                        z2 = true;
                        r132 = 0;
                    } else {
                        r57Var2 = r57Var3;
                        r132 = 0;
                        c8 c8Var = new c8(0, k67Var.J, context3, true, false);
                        c8Var.k(md6.M0(2131753710, null), R.drawable.msg_arrow_back, null);
                        c8Var.setOnClickListener(new View.OnClickListener(this) { // from class: u57
                            public final /* synthetic */ f67 b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                int i4;
                                a9c a9cVar;
                                fec fecVar;
                                a9c a9cVar2;
                                fec fecVar2;
                                a9c a9cVar3;
                                a9c a9cVar4;
                                byte b4 = b2;
                                f67 f67Var3 = this.b;
                                switch (b4) {
                                    case 0:
                                        f67Var3.g0.d.d = null;
                                        f67Var3.e.e(false);
                                        f67Var3.g(false, false);
                                        f67Var3.s.getSwipeBack().b(true);
                                        break;
                                    case 1:
                                        jt1 jt1Var2 = f67Var3.e;
                                        k67 k67Var2 = f67Var3.g0;
                                        if (f67Var3.a(null) != null) {
                                            if (jt1Var2.v - jt1Var2.u <= rd7.w1(k67Var2.x).r4.f2.f()) {
                                                lte lteVar = jt1Var2.W;
                                                n57 a = f67Var3.a(lteVar != null ? ((nb2) lteVar).getMessageObject() : null);
                                                r57 r57Var4 = k67Var2.d;
                                                int i5 = jt1Var2.u;
                                                r57Var4.e = i5;
                                                int i6 = jt1Var2.v;
                                                r57Var4.f = i6;
                                                r57Var4.d = bu1.b(i5, i6, a);
                                                k67Var2.b();
                                                k67Var2.a(true);
                                                break;
                                            } else {
                                                f67Var3.f();
                                                break;
                                            }
                                        }
                                        break;
                                    case 2:
                                        jt1 jt1Var3 = f67Var3.e;
                                        k67 k67Var3 = f67Var3.g0;
                                        r57 r57Var5 = k67Var3.d;
                                        int i7 = k67Var3.x;
                                        boolean z5 = k67Var3.b;
                                        if (r57Var5.d != null && !z5) {
                                            r57Var5.d = null;
                                            jt1Var3.e(false);
                                            f67Var3.g(false, true);
                                            f67Var3.l(true);
                                            break;
                                        } else if (jt1Var3.v - jt1Var3.u <= rd7.w1(i7).r4.f2.f()) {
                                            n57 a2 = f67Var3.a(null);
                                            if (a2 != null) {
                                                if (!jt1Var3.w()) {
                                                    r57Var5.e = 0;
                                                    int min = Math.min(rd7.w1(i7).r4.f2.f(), bu1.d(a2));
                                                    r57Var5.f = min;
                                                    r57Var5.d = bu1.b(r57Var5.e, min, a2);
                                                    View b5 = f67Var3.b();
                                                    if (b5 instanceof nb2) {
                                                        jt1Var3.b0((nb2) b5, r57Var5.e, r57Var5.f);
                                                    }
                                                    if (!z5) {
                                                        f67Var3.s.getSwipeBack().e(f67Var3.M);
                                                    }
                                                    f67Var3.g(true, true);
                                                    break;
                                                } else {
                                                    r57Var5.e = jt1Var3.u;
                                                    r57Var5.f = jt1Var3.v;
                                                    lte lteVar2 = jt1Var3.W;
                                                    r57Var5.d = bu1.b(r57Var5.e, r57Var5.f, f67Var3.a(lteVar2 != null ? ((nb2) lteVar2).getMessageObject() : null));
                                                    k67Var3.b();
                                                    k67Var3.a(true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            f67Var3.f();
                                            break;
                                        }
                                        break;
                                    case 3:
                                        f67Var3.g0.c(false);
                                        break;
                                    case 4:
                                        f67Var3.g0.c(false);
                                        break;
                                    case 5:
                                        f67Var3.g0.a(true);
                                        break;
                                    case 6:
                                        k67 k67Var4 = f67Var3.g0;
                                        if (!k67Var4.b) {
                                            hs1 hs1Var = (hs1) k67Var4;
                                            hs1Var.a(true);
                                            ku1 ku1Var = hs1Var.L;
                                            ku1Var.K5 = null;
                                            ku1Var.I5 = null;
                                            ku1Var.C5.f(null, null, ku1Var.q6, null);
                                            ku1Var.L6();
                                            break;
                                        } else {
                                            hs1 hs1Var2 = (hs1) k67Var4;
                                            hs1Var2.a(true);
                                            ku1 ku1Var2 = hs1Var2.L;
                                            ku1Var2.I5 = null;
                                            ku1Var2.uc(ku1Var2.K5);
                                            break;
                                        }
                                    case 7:
                                        f67Var3.g0.c(true);
                                        break;
                                    case 8:
                                        f67Var3.g0.a(true);
                                        break;
                                    case 9:
                                        hs1 hs1Var3 = (hs1) f67Var3.g0;
                                        hs1Var3.a(true);
                                        ku1 ku1Var3 = hs1Var3.L;
                                        ku1Var3.C5.d(null, ku1Var3.q6);
                                        ku1Var3.L6();
                                        break;
                                    case 10:
                                        f67Var3.g0.a(true);
                                        break;
                                    case 11:
                                        hs1 hs1Var4 = (hs1) f67Var3.g0;
                                        hs1Var4.a(true);
                                        ku1 ku1Var4 = hs1Var4.L;
                                        ku1Var4.d6 = null;
                                        pr1 pr1Var = ku1Var4.e0;
                                        if (pr1Var != null) {
                                            pr1Var.P3 = null;
                                            pr1Var.Q3 = false;
                                        }
                                        r57 r57Var6 = ku1Var4.C5;
                                        if (r57Var6 != null) {
                                            i4 = ((e) ku1Var4).currentAccount;
                                            n57 n57Var = ku1Var4.K5;
                                            r57Var6.e(i4, null, null, n57Var == ku1Var4.q4 ? null : n57Var, ku1Var4.I5, ku1Var4.M5);
                                        }
                                        ku1Var4.L6();
                                        break;
                                    case 12:
                                        r57 r57Var7 = f67Var3.g0.d;
                                        if (r57Var7.o) {
                                            boolean z6 = !r57Var7.q;
                                            r57Var7.q = z6;
                                            f67Var3.K.a(z6, true);
                                            f67Var3.L.a(r57Var7.q, true);
                                            if (f67Var3.r.e.size() > 0 && (a9cVar2 = ((n57) f67Var3.r.e.get(0)).k) != null && (fecVar2 = a9cVar2.media) != null) {
                                                boolean z7 = r57Var7.q;
                                                fecVar2.force_small_media = z7;
                                                fecVar2.force_large_media = !z7;
                                            }
                                            if (f67Var3.r.f.size() > 0 && (a9cVar = ((n57) f67Var3.r.f.get(0)).k) != null && (fecVar = a9cVar.media) != null) {
                                                boolean z8 = r57Var7.q;
                                                fecVar.force_small_media = z8;
                                                fecVar.force_large_media = !z8;
                                            }
                                            f67Var3.i();
                                            f67Var3.b0 = true;
                                            break;
                                        }
                                        break;
                                    default:
                                        r57 r57Var8 = f67Var3.g0.d;
                                        boolean z9 = r57Var8.r;
                                        r57Var8.r = !z9;
                                        f67Var3.I.a(z9, true);
                                        if (f67Var3.r.e.size() > 0 && (a9cVar4 = ((n57) f67Var3.r.e.get(0)).k) != null) {
                                            a9cVar4.invert_media = r57Var8.r;
                                        }
                                        if (f67Var3.r.f.size() > 0 && (a9cVar3 = ((n57) f67Var3.r.f.get(0)).k) != null) {
                                            a9cVar3.invert_media = r57Var8.r;
                                        }
                                        f67Var3.i();
                                        f67Var3.b0 = true;
                                        break;
                                }
                            }
                        });
                        j.addView(c8Var, f2i.o(-1, 48));
                        l8 l8Var = new l8(context3, iu1Var);
                        fwe.i(l8Var, fwe.K(0.06f, eve.y8), iu1Var);
                        l8Var.setTag(R.id.fit_width_tag, 1);
                        j.addView(l8Var, f2i.o(-1, 8));
                        c8 c8Var2 = new c8(0, k67Var.J, context3, false, true);
                        c8Var2.k(md6.M0(2131745961, null), R.drawable.menu_quote_specific, null);
                        z2 = true;
                        final boolean z5 = true ? 1 : 0;
                        c8Var2.setOnClickListener(new View.OnClickListener(this) { // from class: u57
                            public final /* synthetic */ f67 b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                int i4;
                                a9c a9cVar;
                                fec fecVar;
                                a9c a9cVar2;
                                fec fecVar2;
                                a9c a9cVar3;
                                a9c a9cVar4;
                                byte b4 = z5;
                                f67 f67Var3 = this.b;
                                switch (b4) {
                                    case 0:
                                        f67Var3.g0.d.d = null;
                                        f67Var3.e.e(false);
                                        f67Var3.g(false, false);
                                        f67Var3.s.getSwipeBack().b(true);
                                        break;
                                    case 1:
                                        jt1 jt1Var2 = f67Var3.e;
                                        k67 k67Var2 = f67Var3.g0;
                                        if (f67Var3.a(null) != null) {
                                            if (jt1Var2.v - jt1Var2.u <= rd7.w1(k67Var2.x).r4.f2.f()) {
                                                lte lteVar = jt1Var2.W;
                                                n57 a = f67Var3.a(lteVar != null ? ((nb2) lteVar).getMessageObject() : null);
                                                r57 r57Var4 = k67Var2.d;
                                                int i5 = jt1Var2.u;
                                                r57Var4.e = i5;
                                                int i6 = jt1Var2.v;
                                                r57Var4.f = i6;
                                                r57Var4.d = bu1.b(i5, i6, a);
                                                k67Var2.b();
                                                k67Var2.a(true);
                                                break;
                                            } else {
                                                f67Var3.f();
                                                break;
                                            }
                                        }
                                        break;
                                    case 2:
                                        jt1 jt1Var3 = f67Var3.e;
                                        k67 k67Var3 = f67Var3.g0;
                                        r57 r57Var5 = k67Var3.d;
                                        int i7 = k67Var3.x;
                                        boolean z52 = k67Var3.b;
                                        if (r57Var5.d != null && !z52) {
                                            r57Var5.d = null;
                                            jt1Var3.e(false);
                                            f67Var3.g(false, true);
                                            f67Var3.l(true);
                                            break;
                                        } else if (jt1Var3.v - jt1Var3.u <= rd7.w1(i7).r4.f2.f()) {
                                            n57 a2 = f67Var3.a(null);
                                            if (a2 != null) {
                                                if (!jt1Var3.w()) {
                                                    r57Var5.e = 0;
                                                    int min = Math.min(rd7.w1(i7).r4.f2.f(), bu1.d(a2));
                                                    r57Var5.f = min;
                                                    r57Var5.d = bu1.b(r57Var5.e, min, a2);
                                                    View b5 = f67Var3.b();
                                                    if (b5 instanceof nb2) {
                                                        jt1Var3.b0((nb2) b5, r57Var5.e, r57Var5.f);
                                                    }
                                                    if (!z52) {
                                                        f67Var3.s.getSwipeBack().e(f67Var3.M);
                                                    }
                                                    f67Var3.g(true, true);
                                                    break;
                                                } else {
                                                    r57Var5.e = jt1Var3.u;
                                                    r57Var5.f = jt1Var3.v;
                                                    lte lteVar2 = jt1Var3.W;
                                                    r57Var5.d = bu1.b(r57Var5.e, r57Var5.f, f67Var3.a(lteVar2 != null ? ((nb2) lteVar2).getMessageObject() : null));
                                                    k67Var3.b();
                                                    k67Var3.a(true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            f67Var3.f();
                                            break;
                                        }
                                        break;
                                    case 3:
                                        f67Var3.g0.c(false);
                                        break;
                                    case 4:
                                        f67Var3.g0.c(false);
                                        break;
                                    case 5:
                                        f67Var3.g0.a(true);
                                        break;
                                    case 6:
                                        k67 k67Var4 = f67Var3.g0;
                                        if (!k67Var4.b) {
                                            hs1 hs1Var = (hs1) k67Var4;
                                            hs1Var.a(true);
                                            ku1 ku1Var = hs1Var.L;
                                            ku1Var.K5 = null;
                                            ku1Var.I5 = null;
                                            ku1Var.C5.f(null, null, ku1Var.q6, null);
                                            ku1Var.L6();
                                            break;
                                        } else {
                                            hs1 hs1Var2 = (hs1) k67Var4;
                                            hs1Var2.a(true);
                                            ku1 ku1Var2 = hs1Var2.L;
                                            ku1Var2.I5 = null;
                                            ku1Var2.uc(ku1Var2.K5);
                                            break;
                                        }
                                    case 7:
                                        f67Var3.g0.c(true);
                                        break;
                                    case 8:
                                        f67Var3.g0.a(true);
                                        break;
                                    case 9:
                                        hs1 hs1Var3 = (hs1) f67Var3.g0;
                                        hs1Var3.a(true);
                                        ku1 ku1Var3 = hs1Var3.L;
                                        ku1Var3.C5.d(null, ku1Var3.q6);
                                        ku1Var3.L6();
                                        break;
                                    case 10:
                                        f67Var3.g0.a(true);
                                        break;
                                    case 11:
                                        hs1 hs1Var4 = (hs1) f67Var3.g0;
                                        hs1Var4.a(true);
                                        ku1 ku1Var4 = hs1Var4.L;
                                        ku1Var4.d6 = null;
                                        pr1 pr1Var = ku1Var4.e0;
                                        if (pr1Var != null) {
                                            pr1Var.P3 = null;
                                            pr1Var.Q3 = false;
                                        }
                                        r57 r57Var6 = ku1Var4.C5;
                                        if (r57Var6 != null) {
                                            i4 = ((e) ku1Var4).currentAccount;
                                            n57 n57Var = ku1Var4.K5;
                                            r57Var6.e(i4, null, null, n57Var == ku1Var4.q4 ? null : n57Var, ku1Var4.I5, ku1Var4.M5);
                                        }
                                        ku1Var4.L6();
                                        break;
                                    case 12:
                                        r57 r57Var7 = f67Var3.g0.d;
                                        if (r57Var7.o) {
                                            boolean z6 = !r57Var7.q;
                                            r57Var7.q = z6;
                                            f67Var3.K.a(z6, true);
                                            f67Var3.L.a(r57Var7.q, true);
                                            if (f67Var3.r.e.size() > 0 && (a9cVar2 = ((n57) f67Var3.r.e.get(0)).k) != null && (fecVar2 = a9cVar2.media) != null) {
                                                boolean z7 = r57Var7.q;
                                                fecVar2.force_small_media = z7;
                                                fecVar2.force_large_media = !z7;
                                            }
                                            if (f67Var3.r.f.size() > 0 && (a9cVar = ((n57) f67Var3.r.f.get(0)).k) != null && (fecVar = a9cVar.media) != null) {
                                                boolean z8 = r57Var7.q;
                                                fecVar.force_small_media = z8;
                                                fecVar.force_large_media = !z8;
                                            }
                                            f67Var3.i();
                                            f67Var3.b0 = true;
                                            break;
                                        }
                                        break;
                                    default:
                                        r57 r57Var8 = f67Var3.g0.d;
                                        boolean z9 = r57Var8.r;
                                        r57Var8.r = !z9;
                                        f67Var3.I.a(z9, true);
                                        if (f67Var3.r.e.size() > 0 && (a9cVar4 = ((n57) f67Var3.r.e.get(0)).k) != null) {
                                            a9cVar4.invert_media = r57Var8.r;
                                        }
                                        if (f67Var3.r.f.size() > 0 && (a9cVar3 = ((n57) f67Var3.r.f.get(0)).k) != null) {
                                            a9cVar3.invert_media = r57Var8.r;
                                        }
                                        f67Var3.i();
                                        f67Var3.b0 = true;
                                        break;
                                }
                            }
                        });
                        j.addView(c8Var2, f2i.o(-1, 48));
                    }
                    this.M = actionBarPopupWindow$ActionBarPopupWindowLayout.b(j);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().setStickToRight(z2);
                    ?? frameLayout = new FrameLayout(context3);
                    ?? a67Var = new a67(context, 1, true, false, k67Var.J, (byte) 0);
                    this.w = a67Var;
                    a67Var.k(md6.M0(z3 ? 2131745961 : 2131745176, r132), R.drawable.menu_select_quote, r132);
                    ?? a67Var2 = new a67(context, 1, true, false, k67Var.J, (byte) 1);
                    context3 = context;
                    this.x = a67Var2;
                    a67Var2.k(md6.M0(2131751995, r132), R.drawable.menu_quote_delete, r132);
                    int i4 = eve.C5;
                    km9 W = eve.W(eve.u0(i4, iu1Var), 6, 0);
                    bwe M = fwe.M(i4);
                    frameLayout.setBackground(W);
                    fwe.j(frameLayout, W, r132, M, iu1Var);
                    final byte b4 = 2;
                    frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: u57
                        public final /* synthetic */ f67 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i42;
                            a9c a9cVar;
                            fec fecVar;
                            a9c a9cVar2;
                            fec fecVar2;
                            a9c a9cVar3;
                            a9c a9cVar4;
                            byte b42 = b4;
                            f67 f67Var3 = this.b;
                            switch (b42) {
                                case 0:
                                    f67Var3.g0.d.d = null;
                                    f67Var3.e.e(false);
                                    f67Var3.g(false, false);
                                    f67Var3.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    jt1 jt1Var2 = f67Var3.e;
                                    k67 k67Var2 = f67Var3.g0;
                                    if (f67Var3.a(null) != null) {
                                        if (jt1Var2.v - jt1Var2.u <= rd7.w1(k67Var2.x).r4.f2.f()) {
                                            lte lteVar = jt1Var2.W;
                                            n57 a = f67Var3.a(lteVar != null ? ((nb2) lteVar).getMessageObject() : null);
                                            r57 r57Var4 = k67Var2.d;
                                            int i5 = jt1Var2.u;
                                            r57Var4.e = i5;
                                            int i6 = jt1Var2.v;
                                            r57Var4.f = i6;
                                            r57Var4.d = bu1.b(i5, i6, a);
                                            k67Var2.b();
                                            k67Var2.a(true);
                                            break;
                                        } else {
                                            f67Var3.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    jt1 jt1Var3 = f67Var3.e;
                                    k67 k67Var3 = f67Var3.g0;
                                    r57 r57Var5 = k67Var3.d;
                                    int i7 = k67Var3.x;
                                    boolean z52 = k67Var3.b;
                                    if (r57Var5.d != null && !z52) {
                                        r57Var5.d = null;
                                        jt1Var3.e(false);
                                        f67Var3.g(false, true);
                                        f67Var3.l(true);
                                        break;
                                    } else if (jt1Var3.v - jt1Var3.u <= rd7.w1(i7).r4.f2.f()) {
                                        n57 a2 = f67Var3.a(null);
                                        if (a2 != null) {
                                            if (!jt1Var3.w()) {
                                                r57Var5.e = 0;
                                                int min = Math.min(rd7.w1(i7).r4.f2.f(), bu1.d(a2));
                                                r57Var5.f = min;
                                                r57Var5.d = bu1.b(r57Var5.e, min, a2);
                                                View b5 = f67Var3.b();
                                                if (b5 instanceof nb2) {
                                                    jt1Var3.b0((nb2) b5, r57Var5.e, r57Var5.f);
                                                }
                                                if (!z52) {
                                                    f67Var3.s.getSwipeBack().e(f67Var3.M);
                                                }
                                                f67Var3.g(true, true);
                                                break;
                                            } else {
                                                r57Var5.e = jt1Var3.u;
                                                r57Var5.f = jt1Var3.v;
                                                lte lteVar2 = jt1Var3.W;
                                                r57Var5.d = bu1.b(r57Var5.e, r57Var5.f, f67Var3.a(lteVar2 != null ? ((nb2) lteVar2).getMessageObject() : null));
                                                k67Var3.b();
                                                k67Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        f67Var3.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    f67Var3.g0.c(false);
                                    break;
                                case 4:
                                    f67Var3.g0.c(false);
                                    break;
                                case 5:
                                    f67Var3.g0.a(true);
                                    break;
                                case 6:
                                    k67 k67Var4 = f67Var3.g0;
                                    if (!k67Var4.b) {
                                        hs1 hs1Var = (hs1) k67Var4;
                                        hs1Var.a(true);
                                        ku1 ku1Var = hs1Var.L;
                                        ku1Var.K5 = null;
                                        ku1Var.I5 = null;
                                        ku1Var.C5.f(null, null, ku1Var.q6, null);
                                        ku1Var.L6();
                                        break;
                                    } else {
                                        hs1 hs1Var2 = (hs1) k67Var4;
                                        hs1Var2.a(true);
                                        ku1 ku1Var2 = hs1Var2.L;
                                        ku1Var2.I5 = null;
                                        ku1Var2.uc(ku1Var2.K5);
                                        break;
                                    }
                                case 7:
                                    f67Var3.g0.c(true);
                                    break;
                                case 8:
                                    f67Var3.g0.a(true);
                                    break;
                                case 9:
                                    hs1 hs1Var3 = (hs1) f67Var3.g0;
                                    hs1Var3.a(true);
                                    ku1 ku1Var3 = hs1Var3.L;
                                    ku1Var3.C5.d(null, ku1Var3.q6);
                                    ku1Var3.L6();
                                    break;
                                case 10:
                                    f67Var3.g0.a(true);
                                    break;
                                case 11:
                                    hs1 hs1Var4 = (hs1) f67Var3.g0;
                                    hs1Var4.a(true);
                                    ku1 ku1Var4 = hs1Var4.L;
                                    ku1Var4.d6 = null;
                                    pr1 pr1Var = ku1Var4.e0;
                                    if (pr1Var != null) {
                                        pr1Var.P3 = null;
                                        pr1Var.Q3 = false;
                                    }
                                    r57 r57Var6 = ku1Var4.C5;
                                    if (r57Var6 != null) {
                                        i42 = ((e) ku1Var4).currentAccount;
                                        n57 n57Var = ku1Var4.K5;
                                        r57Var6.e(i42, null, null, n57Var == ku1Var4.q4 ? null : n57Var, ku1Var4.I5, ku1Var4.M5);
                                    }
                                    ku1Var4.L6();
                                    break;
                                case 12:
                                    r57 r57Var7 = f67Var3.g0.d;
                                    if (r57Var7.o) {
                                        boolean z6 = !r57Var7.q;
                                        r57Var7.q = z6;
                                        f67Var3.K.a(z6, true);
                                        f67Var3.L.a(r57Var7.q, true);
                                        if (f67Var3.r.e.size() > 0 && (a9cVar2 = ((n57) f67Var3.r.e.get(0)).k) != null && (fecVar2 = a9cVar2.media) != null) {
                                            boolean z7 = r57Var7.q;
                                            fecVar2.force_small_media = z7;
                                            fecVar2.force_large_media = !z7;
                                        }
                                        if (f67Var3.r.f.size() > 0 && (a9cVar = ((n57) f67Var3.r.f.get(0)).k) != null && (fecVar = a9cVar.media) != null) {
                                            boolean z8 = r57Var7.q;
                                            fecVar.force_small_media = z8;
                                            fecVar.force_large_media = !z8;
                                        }
                                        f67Var3.i();
                                        f67Var3.b0 = true;
                                        break;
                                    }
                                    break;
                                default:
                                    r57 r57Var8 = f67Var3.g0.d;
                                    boolean z9 = r57Var8.r;
                                    r57Var8.r = !z9;
                                    f67Var3.I.a(z9, true);
                                    if (f67Var3.r.e.size() > 0 && (a9cVar4 = ((n57) f67Var3.r.e.get(0)).k) != null) {
                                        a9cVar4.invert_media = r57Var8.r;
                                    }
                                    if (f67Var3.r.f.size() > 0 && (a9cVar3 = ((n57) f67Var3.r.f.get(0)).k) != null) {
                                        a9cVar3.invert_media = r57Var8.r;
                                    }
                                    f67Var3.i();
                                    f67Var3.b0 = true;
                                    break;
                            }
                        }
                    });
                    f = 48.0f;
                    frameLayout.addView(a67Var, f2i.c(48.0f, -1));
                    frameLayout.addView(a67Var2, f2i.c(48.0f, -1));
                    ?? r3 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                    r3.a(frameLayout, f2i.o(-1, 48));
                    r57Var = r57Var2;
                    obj = r3;
                    r13 = r132;
                }
                if (r57Var.t || z4 || r57Var.u) {
                    r12 = obj;
                } else {
                    ?? frameLayout2 = new FrameLayout(context3);
                    ?? r122 = obj;
                    ?? c8Var3 = new c8(1, k67Var.J, context3, false, false);
                    this.y = c8Var3;
                    c8Var3.k(md6.M0(2131745782, r13), R.drawable.msg_forward_replace, r13);
                    final byte b5 = 3;
                    c8Var3.setOnClickListener(new View.OnClickListener(this) { // from class: u57
                        public final /* synthetic */ f67 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i42;
                            a9c a9cVar;
                            fec fecVar;
                            a9c a9cVar2;
                            fec fecVar2;
                            a9c a9cVar3;
                            a9c a9cVar4;
                            byte b42 = b5;
                            f67 f67Var3 = this.b;
                            switch (b42) {
                                case 0:
                                    f67Var3.g0.d.d = null;
                                    f67Var3.e.e(false);
                                    f67Var3.g(false, false);
                                    f67Var3.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    jt1 jt1Var2 = f67Var3.e;
                                    k67 k67Var2 = f67Var3.g0;
                                    if (f67Var3.a(null) != null) {
                                        if (jt1Var2.v - jt1Var2.u <= rd7.w1(k67Var2.x).r4.f2.f()) {
                                            lte lteVar = jt1Var2.W;
                                            n57 a = f67Var3.a(lteVar != null ? ((nb2) lteVar).getMessageObject() : null);
                                            r57 r57Var4 = k67Var2.d;
                                            int i5 = jt1Var2.u;
                                            r57Var4.e = i5;
                                            int i6 = jt1Var2.v;
                                            r57Var4.f = i6;
                                            r57Var4.d = bu1.b(i5, i6, a);
                                            k67Var2.b();
                                            k67Var2.a(true);
                                            break;
                                        } else {
                                            f67Var3.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    jt1 jt1Var3 = f67Var3.e;
                                    k67 k67Var3 = f67Var3.g0;
                                    r57 r57Var5 = k67Var3.d;
                                    int i7 = k67Var3.x;
                                    boolean z52 = k67Var3.b;
                                    if (r57Var5.d != null && !z52) {
                                        r57Var5.d = null;
                                        jt1Var3.e(false);
                                        f67Var3.g(false, true);
                                        f67Var3.l(true);
                                        break;
                                    } else if (jt1Var3.v - jt1Var3.u <= rd7.w1(i7).r4.f2.f()) {
                                        n57 a2 = f67Var3.a(null);
                                        if (a2 != null) {
                                            if (!jt1Var3.w()) {
                                                r57Var5.e = 0;
                                                int min = Math.min(rd7.w1(i7).r4.f2.f(), bu1.d(a2));
                                                r57Var5.f = min;
                                                r57Var5.d = bu1.b(r57Var5.e, min, a2);
                                                View b52 = f67Var3.b();
                                                if (b52 instanceof nb2) {
                                                    jt1Var3.b0((nb2) b52, r57Var5.e, r57Var5.f);
                                                }
                                                if (!z52) {
                                                    f67Var3.s.getSwipeBack().e(f67Var3.M);
                                                }
                                                f67Var3.g(true, true);
                                                break;
                                            } else {
                                                r57Var5.e = jt1Var3.u;
                                                r57Var5.f = jt1Var3.v;
                                                lte lteVar2 = jt1Var3.W;
                                                r57Var5.d = bu1.b(r57Var5.e, r57Var5.f, f67Var3.a(lteVar2 != null ? ((nb2) lteVar2).getMessageObject() : null));
                                                k67Var3.b();
                                                k67Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        f67Var3.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    f67Var3.g0.c(false);
                                    break;
                                case 4:
                                    f67Var3.g0.c(false);
                                    break;
                                case 5:
                                    f67Var3.g0.a(true);
                                    break;
                                case 6:
                                    k67 k67Var4 = f67Var3.g0;
                                    if (!k67Var4.b) {
                                        hs1 hs1Var = (hs1) k67Var4;
                                        hs1Var.a(true);
                                        ku1 ku1Var = hs1Var.L;
                                        ku1Var.K5 = null;
                                        ku1Var.I5 = null;
                                        ku1Var.C5.f(null, null, ku1Var.q6, null);
                                        ku1Var.L6();
                                        break;
                                    } else {
                                        hs1 hs1Var2 = (hs1) k67Var4;
                                        hs1Var2.a(true);
                                        ku1 ku1Var2 = hs1Var2.L;
                                        ku1Var2.I5 = null;
                                        ku1Var2.uc(ku1Var2.K5);
                                        break;
                                    }
                                case 7:
                                    f67Var3.g0.c(true);
                                    break;
                                case 8:
                                    f67Var3.g0.a(true);
                                    break;
                                case 9:
                                    hs1 hs1Var3 = (hs1) f67Var3.g0;
                                    hs1Var3.a(true);
                                    ku1 ku1Var3 = hs1Var3.L;
                                    ku1Var3.C5.d(null, ku1Var3.q6);
                                    ku1Var3.L6();
                                    break;
                                case 10:
                                    f67Var3.g0.a(true);
                                    break;
                                case 11:
                                    hs1 hs1Var4 = (hs1) f67Var3.g0;
                                    hs1Var4.a(true);
                                    ku1 ku1Var4 = hs1Var4.L;
                                    ku1Var4.d6 = null;
                                    pr1 pr1Var = ku1Var4.e0;
                                    if (pr1Var != null) {
                                        pr1Var.P3 = null;
                                        pr1Var.Q3 = false;
                                    }
                                    r57 r57Var6 = ku1Var4.C5;
                                    if (r57Var6 != null) {
                                        i42 = ((e) ku1Var4).currentAccount;
                                        n57 n57Var = ku1Var4.K5;
                                        r57Var6.e(i42, null, null, n57Var == ku1Var4.q4 ? null : n57Var, ku1Var4.I5, ku1Var4.M5);
                                    }
                                    ku1Var4.L6();
                                    break;
                                case 12:
                                    r57 r57Var7 = f67Var3.g0.d;
                                    if (r57Var7.o) {
                                        boolean z6 = !r57Var7.q;
                                        r57Var7.q = z6;
                                        f67Var3.K.a(z6, true);
                                        f67Var3.L.a(r57Var7.q, true);
                                        if (f67Var3.r.e.size() > 0 && (a9cVar2 = ((n57) f67Var3.r.e.get(0)).k) != null && (fecVar2 = a9cVar2.media) != null) {
                                            boolean z7 = r57Var7.q;
                                            fecVar2.force_small_media = z7;
                                            fecVar2.force_large_media = !z7;
                                        }
                                        if (f67Var3.r.f.size() > 0 && (a9cVar = ((n57) f67Var3.r.f.get(0)).k) != null && (fecVar = a9cVar.media) != null) {
                                            boolean z8 = r57Var7.q;
                                            fecVar.force_small_media = z8;
                                            fecVar.force_large_media = !z8;
                                        }
                                        f67Var3.i();
                                        f67Var3.b0 = true;
                                        break;
                                    }
                                    break;
                                default:
                                    r57 r57Var8 = f67Var3.g0.d;
                                    boolean z9 = r57Var8.r;
                                    r57Var8.r = !z9;
                                    f67Var3.I.a(z9, true);
                                    if (f67Var3.r.e.size() > 0 && (a9cVar4 = ((n57) f67Var3.r.e.get(0)).k) != null) {
                                        a9cVar4.invert_media = r57Var8.r;
                                    }
                                    if (f67Var3.r.f.size() > 0 && (a9cVar3 = ((n57) f67Var3.r.f.get(0)).k) != null) {
                                        a9cVar3.invert_media = r57Var8.r;
                                    }
                                    f67Var3.i();
                                    f67Var3.b0 = true;
                                    break;
                            }
                        }
                    });
                    context3 = context;
                    ?? c8Var4 = new c8(1, k67Var.J, context3, false, false);
                    this.H = c8Var4;
                    c8Var4.k(md6.M0(2131745959, r13), R.drawable.msg_forward_replace, r13);
                    final byte b6 = 4;
                    c8Var4.setOnClickListener(new View.OnClickListener(this) { // from class: u57
                        public final /* synthetic */ f67 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i42;
                            a9c a9cVar;
                            fec fecVar;
                            a9c a9cVar2;
                            fec fecVar2;
                            a9c a9cVar3;
                            a9c a9cVar4;
                            byte b42 = b6;
                            f67 f67Var3 = this.b;
                            switch (b42) {
                                case 0:
                                    f67Var3.g0.d.d = null;
                                    f67Var3.e.e(false);
                                    f67Var3.g(false, false);
                                    f67Var3.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    jt1 jt1Var2 = f67Var3.e;
                                    k67 k67Var2 = f67Var3.g0;
                                    if (f67Var3.a(null) != null) {
                                        if (jt1Var2.v - jt1Var2.u <= rd7.w1(k67Var2.x).r4.f2.f()) {
                                            lte lteVar = jt1Var2.W;
                                            n57 a = f67Var3.a(lteVar != null ? ((nb2) lteVar).getMessageObject() : null);
                                            r57 r57Var4 = k67Var2.d;
                                            int i5 = jt1Var2.u;
                                            r57Var4.e = i5;
                                            int i6 = jt1Var2.v;
                                            r57Var4.f = i6;
                                            r57Var4.d = bu1.b(i5, i6, a);
                                            k67Var2.b();
                                            k67Var2.a(true);
                                            break;
                                        } else {
                                            f67Var3.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    jt1 jt1Var3 = f67Var3.e;
                                    k67 k67Var3 = f67Var3.g0;
                                    r57 r57Var5 = k67Var3.d;
                                    int i7 = k67Var3.x;
                                    boolean z52 = k67Var3.b;
                                    if (r57Var5.d != null && !z52) {
                                        r57Var5.d = null;
                                        jt1Var3.e(false);
                                        f67Var3.g(false, true);
                                        f67Var3.l(true);
                                        break;
                                    } else if (jt1Var3.v - jt1Var3.u <= rd7.w1(i7).r4.f2.f()) {
                                        n57 a2 = f67Var3.a(null);
                                        if (a2 != null) {
                                            if (!jt1Var3.w()) {
                                                r57Var5.e = 0;
                                                int min = Math.min(rd7.w1(i7).r4.f2.f(), bu1.d(a2));
                                                r57Var5.f = min;
                                                r57Var5.d = bu1.b(r57Var5.e, min, a2);
                                                View b52 = f67Var3.b();
                                                if (b52 instanceof nb2) {
                                                    jt1Var3.b0((nb2) b52, r57Var5.e, r57Var5.f);
                                                }
                                                if (!z52) {
                                                    f67Var3.s.getSwipeBack().e(f67Var3.M);
                                                }
                                                f67Var3.g(true, true);
                                                break;
                                            } else {
                                                r57Var5.e = jt1Var3.u;
                                                r57Var5.f = jt1Var3.v;
                                                lte lteVar2 = jt1Var3.W;
                                                r57Var5.d = bu1.b(r57Var5.e, r57Var5.f, f67Var3.a(lteVar2 != null ? ((nb2) lteVar2).getMessageObject() : null));
                                                k67Var3.b();
                                                k67Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        f67Var3.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    f67Var3.g0.c(false);
                                    break;
                                case 4:
                                    f67Var3.g0.c(false);
                                    break;
                                case 5:
                                    f67Var3.g0.a(true);
                                    break;
                                case 6:
                                    k67 k67Var4 = f67Var3.g0;
                                    if (!k67Var4.b) {
                                        hs1 hs1Var = (hs1) k67Var4;
                                        hs1Var.a(true);
                                        ku1 ku1Var = hs1Var.L;
                                        ku1Var.K5 = null;
                                        ku1Var.I5 = null;
                                        ku1Var.C5.f(null, null, ku1Var.q6, null);
                                        ku1Var.L6();
                                        break;
                                    } else {
                                        hs1 hs1Var2 = (hs1) k67Var4;
                                        hs1Var2.a(true);
                                        ku1 ku1Var2 = hs1Var2.L;
                                        ku1Var2.I5 = null;
                                        ku1Var2.uc(ku1Var2.K5);
                                        break;
                                    }
                                case 7:
                                    f67Var3.g0.c(true);
                                    break;
                                case 8:
                                    f67Var3.g0.a(true);
                                    break;
                                case 9:
                                    hs1 hs1Var3 = (hs1) f67Var3.g0;
                                    hs1Var3.a(true);
                                    ku1 ku1Var3 = hs1Var3.L;
                                    ku1Var3.C5.d(null, ku1Var3.q6);
                                    ku1Var3.L6();
                                    break;
                                case 10:
                                    f67Var3.g0.a(true);
                                    break;
                                case 11:
                                    hs1 hs1Var4 = (hs1) f67Var3.g0;
                                    hs1Var4.a(true);
                                    ku1 ku1Var4 = hs1Var4.L;
                                    ku1Var4.d6 = null;
                                    pr1 pr1Var = ku1Var4.e0;
                                    if (pr1Var != null) {
                                        pr1Var.P3 = null;
                                        pr1Var.Q3 = false;
                                    }
                                    r57 r57Var6 = ku1Var4.C5;
                                    if (r57Var6 != null) {
                                        i42 = ((e) ku1Var4).currentAccount;
                                        n57 n57Var = ku1Var4.K5;
                                        r57Var6.e(i42, null, null, n57Var == ku1Var4.q4 ? null : n57Var, ku1Var4.I5, ku1Var4.M5);
                                    }
                                    ku1Var4.L6();
                                    break;
                                case 12:
                                    r57 r57Var7 = f67Var3.g0.d;
                                    if (r57Var7.o) {
                                        boolean z6 = !r57Var7.q;
                                        r57Var7.q = z6;
                                        f67Var3.K.a(z6, true);
                                        f67Var3.L.a(r57Var7.q, true);
                                        if (f67Var3.r.e.size() > 0 && (a9cVar2 = ((n57) f67Var3.r.e.get(0)).k) != null && (fecVar2 = a9cVar2.media) != null) {
                                            boolean z7 = r57Var7.q;
                                            fecVar2.force_small_media = z7;
                                            fecVar2.force_large_media = !z7;
                                        }
                                        if (f67Var3.r.f.size() > 0 && (a9cVar = ((n57) f67Var3.r.f.get(0)).k) != null && (fecVar = a9cVar.media) != null) {
                                            boolean z8 = r57Var7.q;
                                            fecVar.force_small_media = z8;
                                            fecVar.force_large_media = !z8;
                                        }
                                        f67Var3.i();
                                        f67Var3.b0 = true;
                                        break;
                                    }
                                    break;
                                default:
                                    r57 r57Var8 = f67Var3.g0.d;
                                    boolean z9 = r57Var8.r;
                                    r57Var8.r = !z9;
                                    f67Var3.I.a(z9, true);
                                    if (f67Var3.r.e.size() > 0 && (a9cVar4 = ((n57) f67Var3.r.e.get(0)).k) != null) {
                                        a9cVar4.invert_media = r57Var8.r;
                                    }
                                    if (f67Var3.r.f.size() > 0 && (a9cVar3 = ((n57) f67Var3.r.f.get(0)).k) != null) {
                                        a9cVar3.invert_media = r57Var8.r;
                                    }
                                    f67Var3.i();
                                    f67Var3.b0 = true;
                                    break;
                            }
                        }
                    });
                    frameLayout2.addView(c8Var4, f2i.c(f, -1));
                    frameLayout2.addView(c8Var3, f2i.c(f, -1));
                    r122.a(frameLayout2, f2i.o(-1, 48));
                    r12 = r122;
                }
                if (!z4 && !r57Var.u) {
                    l8 l8Var2 = new l8(context3, iu1Var);
                    fwe.i(l8Var2, fwe.K(0.06f, eve.y8), iu1Var);
                    l8Var2.setTag(R.id.fit_width_tag, 1);
                    r12.a(l8Var2, f2i.o(-1, 8));
                }
                g(r57Var.d != null, false);
                ?? c8Var5 = new c8(1, k67Var.J, context3, false, false);
                c8Var5.k(md6.M0(2131754171, r13), R.drawable.msg_select, r13);
                final byte b7 = 5;
                c8Var5.setOnClickListener(new View.OnClickListener(this) { // from class: u57
                    public final /* synthetic */ f67 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i42;
                        a9c a9cVar;
                        fec fecVar;
                        a9c a9cVar2;
                        fec fecVar2;
                        a9c a9cVar3;
                        a9c a9cVar4;
                        byte b42 = b7;
                        f67 f67Var3 = this.b;
                        switch (b42) {
                            case 0:
                                f67Var3.g0.d.d = null;
                                f67Var3.e.e(false);
                                f67Var3.g(false, false);
                                f67Var3.s.getSwipeBack().b(true);
                                break;
                            case 1:
                                jt1 jt1Var2 = f67Var3.e;
                                k67 k67Var2 = f67Var3.g0;
                                if (f67Var3.a(null) != null) {
                                    if (jt1Var2.v - jt1Var2.u <= rd7.w1(k67Var2.x).r4.f2.f()) {
                                        lte lteVar = jt1Var2.W;
                                        n57 a = f67Var3.a(lteVar != null ? ((nb2) lteVar).getMessageObject() : null);
                                        r57 r57Var4 = k67Var2.d;
                                        int i5 = jt1Var2.u;
                                        r57Var4.e = i5;
                                        int i6 = jt1Var2.v;
                                        r57Var4.f = i6;
                                        r57Var4.d = bu1.b(i5, i6, a);
                                        k67Var2.b();
                                        k67Var2.a(true);
                                        break;
                                    } else {
                                        f67Var3.f();
                                        break;
                                    }
                                }
                                break;
                            case 2:
                                jt1 jt1Var3 = f67Var3.e;
                                k67 k67Var3 = f67Var3.g0;
                                r57 r57Var5 = k67Var3.d;
                                int i7 = k67Var3.x;
                                boolean z52 = k67Var3.b;
                                if (r57Var5.d != null && !z52) {
                                    r57Var5.d = null;
                                    jt1Var3.e(false);
                                    f67Var3.g(false, true);
                                    f67Var3.l(true);
                                    break;
                                } else if (jt1Var3.v - jt1Var3.u <= rd7.w1(i7).r4.f2.f()) {
                                    n57 a2 = f67Var3.a(null);
                                    if (a2 != null) {
                                        if (!jt1Var3.w()) {
                                            r57Var5.e = 0;
                                            int min = Math.min(rd7.w1(i7).r4.f2.f(), bu1.d(a2));
                                            r57Var5.f = min;
                                            r57Var5.d = bu1.b(r57Var5.e, min, a2);
                                            View b52 = f67Var3.b();
                                            if (b52 instanceof nb2) {
                                                jt1Var3.b0((nb2) b52, r57Var5.e, r57Var5.f);
                                            }
                                            if (!z52) {
                                                f67Var3.s.getSwipeBack().e(f67Var3.M);
                                            }
                                            f67Var3.g(true, true);
                                            break;
                                        } else {
                                            r57Var5.e = jt1Var3.u;
                                            r57Var5.f = jt1Var3.v;
                                            lte lteVar2 = jt1Var3.W;
                                            r57Var5.d = bu1.b(r57Var5.e, r57Var5.f, f67Var3.a(lteVar2 != null ? ((nb2) lteVar2).getMessageObject() : null));
                                            k67Var3.b();
                                            k67Var3.a(true);
                                            break;
                                        }
                                    }
                                } else {
                                    f67Var3.f();
                                    break;
                                }
                                break;
                            case 3:
                                f67Var3.g0.c(false);
                                break;
                            case 4:
                                f67Var3.g0.c(false);
                                break;
                            case 5:
                                f67Var3.g0.a(true);
                                break;
                            case 6:
                                k67 k67Var4 = f67Var3.g0;
                                if (!k67Var4.b) {
                                    hs1 hs1Var = (hs1) k67Var4;
                                    hs1Var.a(true);
                                    ku1 ku1Var = hs1Var.L;
                                    ku1Var.K5 = null;
                                    ku1Var.I5 = null;
                                    ku1Var.C5.f(null, null, ku1Var.q6, null);
                                    ku1Var.L6();
                                    break;
                                } else {
                                    hs1 hs1Var2 = (hs1) k67Var4;
                                    hs1Var2.a(true);
                                    ku1 ku1Var2 = hs1Var2.L;
                                    ku1Var2.I5 = null;
                                    ku1Var2.uc(ku1Var2.K5);
                                    break;
                                }
                            case 7:
                                f67Var3.g0.c(true);
                                break;
                            case 8:
                                f67Var3.g0.a(true);
                                break;
                            case 9:
                                hs1 hs1Var3 = (hs1) f67Var3.g0;
                                hs1Var3.a(true);
                                ku1 ku1Var3 = hs1Var3.L;
                                ku1Var3.C5.d(null, ku1Var3.q6);
                                ku1Var3.L6();
                                break;
                            case 10:
                                f67Var3.g0.a(true);
                                break;
                            case 11:
                                hs1 hs1Var4 = (hs1) f67Var3.g0;
                                hs1Var4.a(true);
                                ku1 ku1Var4 = hs1Var4.L;
                                ku1Var4.d6 = null;
                                pr1 pr1Var = ku1Var4.e0;
                                if (pr1Var != null) {
                                    pr1Var.P3 = null;
                                    pr1Var.Q3 = false;
                                }
                                r57 r57Var6 = ku1Var4.C5;
                                if (r57Var6 != null) {
                                    i42 = ((e) ku1Var4).currentAccount;
                                    n57 n57Var = ku1Var4.K5;
                                    r57Var6.e(i42, null, null, n57Var == ku1Var4.q4 ? null : n57Var, ku1Var4.I5, ku1Var4.M5);
                                }
                                ku1Var4.L6();
                                break;
                            case 12:
                                r57 r57Var7 = f67Var3.g0.d;
                                if (r57Var7.o) {
                                    boolean z6 = !r57Var7.q;
                                    r57Var7.q = z6;
                                    f67Var3.K.a(z6, true);
                                    f67Var3.L.a(r57Var7.q, true);
                                    if (f67Var3.r.e.size() > 0 && (a9cVar2 = ((n57) f67Var3.r.e.get(0)).k) != null && (fecVar2 = a9cVar2.media) != null) {
                                        boolean z7 = r57Var7.q;
                                        fecVar2.force_small_media = z7;
                                        fecVar2.force_large_media = !z7;
                                    }
                                    if (f67Var3.r.f.size() > 0 && (a9cVar = ((n57) f67Var3.r.f.get(0)).k) != null && (fecVar = a9cVar.media) != null) {
                                        boolean z8 = r57Var7.q;
                                        fecVar.force_small_media = z8;
                                        fecVar.force_large_media = !z8;
                                    }
                                    f67Var3.i();
                                    f67Var3.b0 = true;
                                    break;
                                }
                                break;
                            default:
                                r57 r57Var8 = f67Var3.g0.d;
                                boolean z9 = r57Var8.r;
                                r57Var8.r = !z9;
                                f67Var3.I.a(z9, true);
                                if (f67Var3.r.e.size() > 0 && (a9cVar4 = ((n57) f67Var3.r.e.get(0)).k) != null) {
                                    a9cVar4.invert_media = r57Var8.r;
                                }
                                if (f67Var3.r.f.size() > 0 && (a9cVar3 = ((n57) f67Var3.r.f.get(0)).k) != null) {
                                    a9cVar3.invert_media = r57Var8.r;
                                }
                                f67Var3.i();
                                f67Var3.b0 = true;
                                break;
                        }
                    }
                });
                r12.a(c8Var5, f2i.o(-1, 48));
                ?? c8Var6 = new c8(1, k67Var.J, context, false, true);
                c8Var6.k(md6.M0(z3 ? 2131751283 : 2131751282, r13), R.drawable.msg_delete, r13);
                int i5 = eve.k7;
                int i6 = eve.j7;
                c8Var6.c(i5, i6);
                c8Var6.i(0.12f, i6);
                final byte b8 = 6;
                c8Var6.setOnClickListener(new View.OnClickListener(this) { // from class: u57
                    public final /* synthetic */ f67 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i42;
                        a9c a9cVar;
                        fec fecVar;
                        a9c a9cVar2;
                        fec fecVar2;
                        a9c a9cVar3;
                        a9c a9cVar4;
                        byte b42 = b8;
                        f67 f67Var3 = this.b;
                        switch (b42) {
                            case 0:
                                f67Var3.g0.d.d = null;
                                f67Var3.e.e(false);
                                f67Var3.g(false, false);
                                f67Var3.s.getSwipeBack().b(true);
                                break;
                            case 1:
                                jt1 jt1Var2 = f67Var3.e;
                                k67 k67Var2 = f67Var3.g0;
                                if (f67Var3.a(null) != null) {
                                    if (jt1Var2.v - jt1Var2.u <= rd7.w1(k67Var2.x).r4.f2.f()) {
                                        lte lteVar = jt1Var2.W;
                                        n57 a = f67Var3.a(lteVar != null ? ((nb2) lteVar).getMessageObject() : null);
                                        r57 r57Var4 = k67Var2.d;
                                        int i52 = jt1Var2.u;
                                        r57Var4.e = i52;
                                        int i62 = jt1Var2.v;
                                        r57Var4.f = i62;
                                        r57Var4.d = bu1.b(i52, i62, a);
                                        k67Var2.b();
                                        k67Var2.a(true);
                                        break;
                                    } else {
                                        f67Var3.f();
                                        break;
                                    }
                                }
                                break;
                            case 2:
                                jt1 jt1Var3 = f67Var3.e;
                                k67 k67Var3 = f67Var3.g0;
                                r57 r57Var5 = k67Var3.d;
                                int i7 = k67Var3.x;
                                boolean z52 = k67Var3.b;
                                if (r57Var5.d != null && !z52) {
                                    r57Var5.d = null;
                                    jt1Var3.e(false);
                                    f67Var3.g(false, true);
                                    f67Var3.l(true);
                                    break;
                                } else if (jt1Var3.v - jt1Var3.u <= rd7.w1(i7).r4.f2.f()) {
                                    n57 a2 = f67Var3.a(null);
                                    if (a2 != null) {
                                        if (!jt1Var3.w()) {
                                            r57Var5.e = 0;
                                            int min = Math.min(rd7.w1(i7).r4.f2.f(), bu1.d(a2));
                                            r57Var5.f = min;
                                            r57Var5.d = bu1.b(r57Var5.e, min, a2);
                                            View b52 = f67Var3.b();
                                            if (b52 instanceof nb2) {
                                                jt1Var3.b0((nb2) b52, r57Var5.e, r57Var5.f);
                                            }
                                            if (!z52) {
                                                f67Var3.s.getSwipeBack().e(f67Var3.M);
                                            }
                                            f67Var3.g(true, true);
                                            break;
                                        } else {
                                            r57Var5.e = jt1Var3.u;
                                            r57Var5.f = jt1Var3.v;
                                            lte lteVar2 = jt1Var3.W;
                                            r57Var5.d = bu1.b(r57Var5.e, r57Var5.f, f67Var3.a(lteVar2 != null ? ((nb2) lteVar2).getMessageObject() : null));
                                            k67Var3.b();
                                            k67Var3.a(true);
                                            break;
                                        }
                                    }
                                } else {
                                    f67Var3.f();
                                    break;
                                }
                                break;
                            case 3:
                                f67Var3.g0.c(false);
                                break;
                            case 4:
                                f67Var3.g0.c(false);
                                break;
                            case 5:
                                f67Var3.g0.a(true);
                                break;
                            case 6:
                                k67 k67Var4 = f67Var3.g0;
                                if (!k67Var4.b) {
                                    hs1 hs1Var = (hs1) k67Var4;
                                    hs1Var.a(true);
                                    ku1 ku1Var = hs1Var.L;
                                    ku1Var.K5 = null;
                                    ku1Var.I5 = null;
                                    ku1Var.C5.f(null, null, ku1Var.q6, null);
                                    ku1Var.L6();
                                    break;
                                } else {
                                    hs1 hs1Var2 = (hs1) k67Var4;
                                    hs1Var2.a(true);
                                    ku1 ku1Var2 = hs1Var2.L;
                                    ku1Var2.I5 = null;
                                    ku1Var2.uc(ku1Var2.K5);
                                    break;
                                }
                            case 7:
                                f67Var3.g0.c(true);
                                break;
                            case 8:
                                f67Var3.g0.a(true);
                                break;
                            case 9:
                                hs1 hs1Var3 = (hs1) f67Var3.g0;
                                hs1Var3.a(true);
                                ku1 ku1Var3 = hs1Var3.L;
                                ku1Var3.C5.d(null, ku1Var3.q6);
                                ku1Var3.L6();
                                break;
                            case 10:
                                f67Var3.g0.a(true);
                                break;
                            case 11:
                                hs1 hs1Var4 = (hs1) f67Var3.g0;
                                hs1Var4.a(true);
                                ku1 ku1Var4 = hs1Var4.L;
                                ku1Var4.d6 = null;
                                pr1 pr1Var = ku1Var4.e0;
                                if (pr1Var != null) {
                                    pr1Var.P3 = null;
                                    pr1Var.Q3 = false;
                                }
                                r57 r57Var6 = ku1Var4.C5;
                                if (r57Var6 != null) {
                                    i42 = ((e) ku1Var4).currentAccount;
                                    n57 n57Var = ku1Var4.K5;
                                    r57Var6.e(i42, null, null, n57Var == ku1Var4.q4 ? null : n57Var, ku1Var4.I5, ku1Var4.M5);
                                }
                                ku1Var4.L6();
                                break;
                            case 12:
                                r57 r57Var7 = f67Var3.g0.d;
                                if (r57Var7.o) {
                                    boolean z6 = !r57Var7.q;
                                    r57Var7.q = z6;
                                    f67Var3.K.a(z6, true);
                                    f67Var3.L.a(r57Var7.q, true);
                                    if (f67Var3.r.e.size() > 0 && (a9cVar2 = ((n57) f67Var3.r.e.get(0)).k) != null && (fecVar2 = a9cVar2.media) != null) {
                                        boolean z7 = r57Var7.q;
                                        fecVar2.force_small_media = z7;
                                        fecVar2.force_large_media = !z7;
                                    }
                                    if (f67Var3.r.f.size() > 0 && (a9cVar = ((n57) f67Var3.r.f.get(0)).k) != null && (fecVar = a9cVar.media) != null) {
                                        boolean z8 = r57Var7.q;
                                        fecVar.force_small_media = z8;
                                        fecVar.force_large_media = !z8;
                                    }
                                    f67Var3.i();
                                    f67Var3.b0 = true;
                                    break;
                                }
                                break;
                            default:
                                r57 r57Var8 = f67Var3.g0.d;
                                boolean z9 = r57Var8.r;
                                r57Var8.r = !z9;
                                f67Var3.I.a(z9, true);
                                if (f67Var3.r.e.size() > 0 && (a9cVar4 = ((n57) f67Var3.r.e.get(0)).k) != null) {
                                    a9cVar4.invert_media = r57Var8.r;
                                }
                                if (f67Var3.r.f.size() > 0 && (a9cVar3 = ((n57) f67Var3.r.f.get(0)).k) != null) {
                                    a9cVar3.invert_media = r57Var8.r;
                                }
                                f67Var3.i();
                                f67Var3.b0 = true;
                                break;
                        }
                    }
                });
                r12.a(c8Var6, f2i.o(-1, 48));
                context2 = context;
                f67Var2 = this;
                viewOutlineProvider = r13;
                i2 = f67Var2.a;
                if (i2 == 1) {
                    f67Var2.r = r57Var.b;
                } else if (i2 == 0) {
                    f67Var2.r = r57Var.a;
                } else if (i2 == 2) {
                    f67Var2.r = r57Var.c;
                }
                m = f67Var2.e.m(context2);
                f67Var2.d = m;
                m.setElevation(pm.M(8.0f));
                m.setOutlineProvider(viewOutlineProvider);
                if (m.getParent() instanceof ViewGroup) {
                    ((ViewGroup) m.getParent()).removeView(m);
                }
                f67Var2.addView(m, f2i.d(-1, -1.0f, 51, 0.0f, a.getCurrentActionBarHeight() / pm.p, 0.0f, 0.0f));
                f67Var2.e.Q(f67Var2.f);
            }
        }
        r57Var = r57Var3;
        viewOutlineProvider = null;
        viewOutlineProvider = null;
        if (i != 1 || r57Var.b == null) {
            final f67 f67Var3 = this;
            f67Var = f67Var3;
            if (i == 2) {
                f67Var = f67Var3;
                if (r57Var.c != null) {
                    j67 j67Var3 = new j67(context, R.raw.position_below, md6.M0(2131748563, null), R.raw.position_above, md6.M0(2131748559, null), k67Var.J);
                    f67Var3.I = j67Var3;
                    j67Var3.a(!r57Var.r, false);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(j67Var3, f2i.o(-1, 48));
                    FrameLayout frameLayout3 = new FrameLayout(context);
                    f67Var3.J = frameLayout3;
                    int i7 = eve.C5;
                    km9 W2 = eve.W(eve.u0(i7, iu1Var), 0, 0);
                    bwe M2 = fwe.M(i7);
                    frameLayout3.setBackground(W2);
                    fwe.j(frameLayout3, W2, null, M2, iu1Var);
                    j67 j67Var4 = new j67(context, R.raw.media_shrink, md6.M0(2131748535, null), R.raw.media_enlarge, md6.M0(2131748534, null), k67Var.J);
                    f67Var3.K = j67Var4;
                    j67Var4.setBackground(null);
                    j67Var4.setVisibility(r57Var.p ? 4 : 0);
                    frameLayout3.addView(j67Var4, f2i.o(-1, 48));
                    j67 j67Var5 = new j67(context, R.raw.media_shrink, md6.M0(2131748521, null), R.raw.media_enlarge, md6.M0(2131748520, null), k67Var.J);
                    f67Var3.L = j67Var5;
                    j67Var5.setBackground(null);
                    j67Var5.setVisibility(!r57Var.p ? 4 : 0);
                    frameLayout3.setAlpha(r57Var.o ? 1.0f : 0.5f);
                    frameLayout3.addView(j67Var5, f2i.o(-1, 48));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout3, f2i.o(-1, 48));
                    frameLayout3.setVisibility((!r57Var.n || r57Var.o) ? 0 : 8);
                    j67Var4.a(r57Var.q, false);
                    j67Var5.a(r57Var.q, false);
                    l8 l8Var3 = new l8(context, iu1Var);
                    fwe.i(l8Var3, fwe.K(0.06f, eve.y8), iu1Var);
                    l8Var3.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var3, f2i.o(-1, 8));
                    c8 c8Var7 = new c8(1, k67Var.J, context, false, false);
                    c8Var7.k(md6.M0(2131754171, null), R.drawable.msg_select, null);
                    final byte b9 = 10;
                    c8Var7.setOnClickListener(new View.OnClickListener(f67Var3) { // from class: u57
                        public final /* synthetic */ f67 b;

                        {
                            this.b = f67Var3;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i42;
                            a9c a9cVar;
                            fec fecVar;
                            a9c a9cVar2;
                            fec fecVar2;
                            a9c a9cVar3;
                            a9c a9cVar4;
                            byte b42 = b9;
                            f67 f67Var32 = this.b;
                            switch (b42) {
                                case 0:
                                    f67Var32.g0.d.d = null;
                                    f67Var32.e.e(false);
                                    f67Var32.g(false, false);
                                    f67Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    jt1 jt1Var2 = f67Var32.e;
                                    k67 k67Var2 = f67Var32.g0;
                                    if (f67Var32.a(null) != null) {
                                        if (jt1Var2.v - jt1Var2.u <= rd7.w1(k67Var2.x).r4.f2.f()) {
                                            lte lteVar = jt1Var2.W;
                                            n57 a = f67Var32.a(lteVar != null ? ((nb2) lteVar).getMessageObject() : null);
                                            r57 r57Var4 = k67Var2.d;
                                            int i52 = jt1Var2.u;
                                            r57Var4.e = i52;
                                            int i62 = jt1Var2.v;
                                            r57Var4.f = i62;
                                            r57Var4.d = bu1.b(i52, i62, a);
                                            k67Var2.b();
                                            k67Var2.a(true);
                                            break;
                                        } else {
                                            f67Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    jt1 jt1Var3 = f67Var32.e;
                                    k67 k67Var3 = f67Var32.g0;
                                    r57 r57Var5 = k67Var3.d;
                                    int i72 = k67Var3.x;
                                    boolean z52 = k67Var3.b;
                                    if (r57Var5.d != null && !z52) {
                                        r57Var5.d = null;
                                        jt1Var3.e(false);
                                        f67Var32.g(false, true);
                                        f67Var32.l(true);
                                        break;
                                    } else if (jt1Var3.v - jt1Var3.u <= rd7.w1(i72).r4.f2.f()) {
                                        n57 a2 = f67Var32.a(null);
                                        if (a2 != null) {
                                            if (!jt1Var3.w()) {
                                                r57Var5.e = 0;
                                                int min = Math.min(rd7.w1(i72).r4.f2.f(), bu1.d(a2));
                                                r57Var5.f = min;
                                                r57Var5.d = bu1.b(r57Var5.e, min, a2);
                                                View b52 = f67Var32.b();
                                                if (b52 instanceof nb2) {
                                                    jt1Var3.b0((nb2) b52, r57Var5.e, r57Var5.f);
                                                }
                                                if (!z52) {
                                                    f67Var32.s.getSwipeBack().e(f67Var32.M);
                                                }
                                                f67Var32.g(true, true);
                                                break;
                                            } else {
                                                r57Var5.e = jt1Var3.u;
                                                r57Var5.f = jt1Var3.v;
                                                lte lteVar2 = jt1Var3.W;
                                                r57Var5.d = bu1.b(r57Var5.e, r57Var5.f, f67Var32.a(lteVar2 != null ? ((nb2) lteVar2).getMessageObject() : null));
                                                k67Var3.b();
                                                k67Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        f67Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    f67Var32.g0.c(false);
                                    break;
                                case 4:
                                    f67Var32.g0.c(false);
                                    break;
                                case 5:
                                    f67Var32.g0.a(true);
                                    break;
                                case 6:
                                    k67 k67Var4 = f67Var32.g0;
                                    if (!k67Var4.b) {
                                        hs1 hs1Var = (hs1) k67Var4;
                                        hs1Var.a(true);
                                        ku1 ku1Var = hs1Var.L;
                                        ku1Var.K5 = null;
                                        ku1Var.I5 = null;
                                        ku1Var.C5.f(null, null, ku1Var.q6, null);
                                        ku1Var.L6();
                                        break;
                                    } else {
                                        hs1 hs1Var2 = (hs1) k67Var4;
                                        hs1Var2.a(true);
                                        ku1 ku1Var2 = hs1Var2.L;
                                        ku1Var2.I5 = null;
                                        ku1Var2.uc(ku1Var2.K5);
                                        break;
                                    }
                                case 7:
                                    f67Var32.g0.c(true);
                                    break;
                                case 8:
                                    f67Var32.g0.a(true);
                                    break;
                                case 9:
                                    hs1 hs1Var3 = (hs1) f67Var32.g0;
                                    hs1Var3.a(true);
                                    ku1 ku1Var3 = hs1Var3.L;
                                    ku1Var3.C5.d(null, ku1Var3.q6);
                                    ku1Var3.L6();
                                    break;
                                case 10:
                                    f67Var32.g0.a(true);
                                    break;
                                case 11:
                                    hs1 hs1Var4 = (hs1) f67Var32.g0;
                                    hs1Var4.a(true);
                                    ku1 ku1Var4 = hs1Var4.L;
                                    ku1Var4.d6 = null;
                                    pr1 pr1Var = ku1Var4.e0;
                                    if (pr1Var != null) {
                                        pr1Var.P3 = null;
                                        pr1Var.Q3 = false;
                                    }
                                    r57 r57Var6 = ku1Var4.C5;
                                    if (r57Var6 != null) {
                                        i42 = ((e) ku1Var4).currentAccount;
                                        n57 n57Var = ku1Var4.K5;
                                        r57Var6.e(i42, null, null, n57Var == ku1Var4.q4 ? null : n57Var, ku1Var4.I5, ku1Var4.M5);
                                    }
                                    ku1Var4.L6();
                                    break;
                                case 12:
                                    r57 r57Var7 = f67Var32.g0.d;
                                    if (r57Var7.o) {
                                        boolean z6 = !r57Var7.q;
                                        r57Var7.q = z6;
                                        f67Var32.K.a(z6, true);
                                        f67Var32.L.a(r57Var7.q, true);
                                        if (f67Var32.r.e.size() > 0 && (a9cVar2 = ((n57) f67Var32.r.e.get(0)).k) != null && (fecVar2 = a9cVar2.media) != null) {
                                            boolean z7 = r57Var7.q;
                                            fecVar2.force_small_media = z7;
                                            fecVar2.force_large_media = !z7;
                                        }
                                        if (f67Var32.r.f.size() > 0 && (a9cVar = ((n57) f67Var32.r.f.get(0)).k) != null && (fecVar = a9cVar.media) != null) {
                                            boolean z8 = r57Var7.q;
                                            fecVar.force_small_media = z8;
                                            fecVar.force_large_media = !z8;
                                        }
                                        f67Var32.i();
                                        f67Var32.b0 = true;
                                        break;
                                    }
                                    break;
                                default:
                                    r57 r57Var8 = f67Var32.g0.d;
                                    boolean z9 = r57Var8.r;
                                    r57Var8.r = !z9;
                                    f67Var32.I.a(z9, true);
                                    if (f67Var32.r.e.size() > 0 && (a9cVar4 = ((n57) f67Var32.r.e.get(0)).k) != null) {
                                        a9cVar4.invert_media = r57Var8.r;
                                    }
                                    if (f67Var32.r.f.size() > 0 && (a9cVar3 = ((n57) f67Var32.r.f.get(0)).k) != null) {
                                        a9cVar3.invert_media = r57Var8.r;
                                    }
                                    f67Var32.i();
                                    f67Var32.b0 = true;
                                    break;
                            }
                        }
                    });
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var7, f2i.o(-1, 48));
                    c8 c8Var8 = new c8(1, k67Var.J, context, false, true);
                    context2 = context;
                    c8Var8.k(md6.M0(2131751284, null), R.drawable.msg_delete, null);
                    int i8 = eve.k7;
                    int i9 = eve.j7;
                    c8Var8.c(i8, i9);
                    final byte b10 = 11;
                    c8Var8.setOnClickListener(new View.OnClickListener(f67Var3) { // from class: u57
                        public final /* synthetic */ f67 b;

                        {
                            this.b = f67Var3;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i42;
                            a9c a9cVar;
                            fec fecVar;
                            a9c a9cVar2;
                            fec fecVar2;
                            a9c a9cVar3;
                            a9c a9cVar4;
                            byte b42 = b10;
                            f67 f67Var32 = this.b;
                            switch (b42) {
                                case 0:
                                    f67Var32.g0.d.d = null;
                                    f67Var32.e.e(false);
                                    f67Var32.g(false, false);
                                    f67Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    jt1 jt1Var2 = f67Var32.e;
                                    k67 k67Var2 = f67Var32.g0;
                                    if (f67Var32.a(null) != null) {
                                        if (jt1Var2.v - jt1Var2.u <= rd7.w1(k67Var2.x).r4.f2.f()) {
                                            lte lteVar = jt1Var2.W;
                                            n57 a = f67Var32.a(lteVar != null ? ((nb2) lteVar).getMessageObject() : null);
                                            r57 r57Var4 = k67Var2.d;
                                            int i52 = jt1Var2.u;
                                            r57Var4.e = i52;
                                            int i62 = jt1Var2.v;
                                            r57Var4.f = i62;
                                            r57Var4.d = bu1.b(i52, i62, a);
                                            k67Var2.b();
                                            k67Var2.a(true);
                                            break;
                                        } else {
                                            f67Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    jt1 jt1Var3 = f67Var32.e;
                                    k67 k67Var3 = f67Var32.g0;
                                    r57 r57Var5 = k67Var3.d;
                                    int i72 = k67Var3.x;
                                    boolean z52 = k67Var3.b;
                                    if (r57Var5.d != null && !z52) {
                                        r57Var5.d = null;
                                        jt1Var3.e(false);
                                        f67Var32.g(false, true);
                                        f67Var32.l(true);
                                        break;
                                    } else if (jt1Var3.v - jt1Var3.u <= rd7.w1(i72).r4.f2.f()) {
                                        n57 a2 = f67Var32.a(null);
                                        if (a2 != null) {
                                            if (!jt1Var3.w()) {
                                                r57Var5.e = 0;
                                                int min = Math.min(rd7.w1(i72).r4.f2.f(), bu1.d(a2));
                                                r57Var5.f = min;
                                                r57Var5.d = bu1.b(r57Var5.e, min, a2);
                                                View b52 = f67Var32.b();
                                                if (b52 instanceof nb2) {
                                                    jt1Var3.b0((nb2) b52, r57Var5.e, r57Var5.f);
                                                }
                                                if (!z52) {
                                                    f67Var32.s.getSwipeBack().e(f67Var32.M);
                                                }
                                                f67Var32.g(true, true);
                                                break;
                                            } else {
                                                r57Var5.e = jt1Var3.u;
                                                r57Var5.f = jt1Var3.v;
                                                lte lteVar2 = jt1Var3.W;
                                                r57Var5.d = bu1.b(r57Var5.e, r57Var5.f, f67Var32.a(lteVar2 != null ? ((nb2) lteVar2).getMessageObject() : null));
                                                k67Var3.b();
                                                k67Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        f67Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    f67Var32.g0.c(false);
                                    break;
                                case 4:
                                    f67Var32.g0.c(false);
                                    break;
                                case 5:
                                    f67Var32.g0.a(true);
                                    break;
                                case 6:
                                    k67 k67Var4 = f67Var32.g0;
                                    if (!k67Var4.b) {
                                        hs1 hs1Var = (hs1) k67Var4;
                                        hs1Var.a(true);
                                        ku1 ku1Var = hs1Var.L;
                                        ku1Var.K5 = null;
                                        ku1Var.I5 = null;
                                        ku1Var.C5.f(null, null, ku1Var.q6, null);
                                        ku1Var.L6();
                                        break;
                                    } else {
                                        hs1 hs1Var2 = (hs1) k67Var4;
                                        hs1Var2.a(true);
                                        ku1 ku1Var2 = hs1Var2.L;
                                        ku1Var2.I5 = null;
                                        ku1Var2.uc(ku1Var2.K5);
                                        break;
                                    }
                                case 7:
                                    f67Var32.g0.c(true);
                                    break;
                                case 8:
                                    f67Var32.g0.a(true);
                                    break;
                                case 9:
                                    hs1 hs1Var3 = (hs1) f67Var32.g0;
                                    hs1Var3.a(true);
                                    ku1 ku1Var3 = hs1Var3.L;
                                    ku1Var3.C5.d(null, ku1Var3.q6);
                                    ku1Var3.L6();
                                    break;
                                case 10:
                                    f67Var32.g0.a(true);
                                    break;
                                case 11:
                                    hs1 hs1Var4 = (hs1) f67Var32.g0;
                                    hs1Var4.a(true);
                                    ku1 ku1Var4 = hs1Var4.L;
                                    ku1Var4.d6 = null;
                                    pr1 pr1Var = ku1Var4.e0;
                                    if (pr1Var != null) {
                                        pr1Var.P3 = null;
                                        pr1Var.Q3 = false;
                                    }
                                    r57 r57Var6 = ku1Var4.C5;
                                    if (r57Var6 != null) {
                                        i42 = ((e) ku1Var4).currentAccount;
                                        n57 n57Var = ku1Var4.K5;
                                        r57Var6.e(i42, null, null, n57Var == ku1Var4.q4 ? null : n57Var, ku1Var4.I5, ku1Var4.M5);
                                    }
                                    ku1Var4.L6();
                                    break;
                                case 12:
                                    r57 r57Var7 = f67Var32.g0.d;
                                    if (r57Var7.o) {
                                        boolean z6 = !r57Var7.q;
                                        r57Var7.q = z6;
                                        f67Var32.K.a(z6, true);
                                        f67Var32.L.a(r57Var7.q, true);
                                        if (f67Var32.r.e.size() > 0 && (a9cVar2 = ((n57) f67Var32.r.e.get(0)).k) != null && (fecVar2 = a9cVar2.media) != null) {
                                            boolean z7 = r57Var7.q;
                                            fecVar2.force_small_media = z7;
                                            fecVar2.force_large_media = !z7;
                                        }
                                        if (f67Var32.r.f.size() > 0 && (a9cVar = ((n57) f67Var32.r.f.get(0)).k) != null && (fecVar = a9cVar.media) != null) {
                                            boolean z8 = r57Var7.q;
                                            fecVar.force_small_media = z8;
                                            fecVar.force_large_media = !z8;
                                        }
                                        f67Var32.i();
                                        f67Var32.b0 = true;
                                        break;
                                    }
                                    break;
                                default:
                                    r57 r57Var8 = f67Var32.g0.d;
                                    boolean z9 = r57Var8.r;
                                    r57Var8.r = !z9;
                                    f67Var32.I.a(z9, true);
                                    if (f67Var32.r.e.size() > 0 && (a9cVar4 = ((n57) f67Var32.r.e.get(0)).k) != null) {
                                        a9cVar4.invert_media = r57Var8.r;
                                    }
                                    if (f67Var32.r.f.size() > 0 && (a9cVar3 = ((n57) f67Var32.r.f.get(0)).k) != null) {
                                        a9cVar3.invert_media = r57Var8.r;
                                    }
                                    f67Var32.i();
                                    f67Var32.b0 = true;
                                    break;
                            }
                        }
                    });
                    c8Var8.i(0.12f, i9);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var8, f2i.o(-1, 48));
                    final byte b11 = 12;
                    frameLayout3.setOnClickListener(new View.OnClickListener(f67Var3) { // from class: u57
                        public final /* synthetic */ f67 b;

                        {
                            this.b = f67Var3;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i42;
                            a9c a9cVar;
                            fec fecVar;
                            a9c a9cVar2;
                            fec fecVar2;
                            a9c a9cVar3;
                            a9c a9cVar4;
                            byte b42 = b11;
                            f67 f67Var32 = this.b;
                            switch (b42) {
                                case 0:
                                    f67Var32.g0.d.d = null;
                                    f67Var32.e.e(false);
                                    f67Var32.g(false, false);
                                    f67Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    jt1 jt1Var2 = f67Var32.e;
                                    k67 k67Var2 = f67Var32.g0;
                                    if (f67Var32.a(null) != null) {
                                        if (jt1Var2.v - jt1Var2.u <= rd7.w1(k67Var2.x).r4.f2.f()) {
                                            lte lteVar = jt1Var2.W;
                                            n57 a = f67Var32.a(lteVar != null ? ((nb2) lteVar).getMessageObject() : null);
                                            r57 r57Var4 = k67Var2.d;
                                            int i52 = jt1Var2.u;
                                            r57Var4.e = i52;
                                            int i62 = jt1Var2.v;
                                            r57Var4.f = i62;
                                            r57Var4.d = bu1.b(i52, i62, a);
                                            k67Var2.b();
                                            k67Var2.a(true);
                                            break;
                                        } else {
                                            f67Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    jt1 jt1Var3 = f67Var32.e;
                                    k67 k67Var3 = f67Var32.g0;
                                    r57 r57Var5 = k67Var3.d;
                                    int i72 = k67Var3.x;
                                    boolean z52 = k67Var3.b;
                                    if (r57Var5.d != null && !z52) {
                                        r57Var5.d = null;
                                        jt1Var3.e(false);
                                        f67Var32.g(false, true);
                                        f67Var32.l(true);
                                        break;
                                    } else if (jt1Var3.v - jt1Var3.u <= rd7.w1(i72).r4.f2.f()) {
                                        n57 a2 = f67Var32.a(null);
                                        if (a2 != null) {
                                            if (!jt1Var3.w()) {
                                                r57Var5.e = 0;
                                                int min = Math.min(rd7.w1(i72).r4.f2.f(), bu1.d(a2));
                                                r57Var5.f = min;
                                                r57Var5.d = bu1.b(r57Var5.e, min, a2);
                                                View b52 = f67Var32.b();
                                                if (b52 instanceof nb2) {
                                                    jt1Var3.b0((nb2) b52, r57Var5.e, r57Var5.f);
                                                }
                                                if (!z52) {
                                                    f67Var32.s.getSwipeBack().e(f67Var32.M);
                                                }
                                                f67Var32.g(true, true);
                                                break;
                                            } else {
                                                r57Var5.e = jt1Var3.u;
                                                r57Var5.f = jt1Var3.v;
                                                lte lteVar2 = jt1Var3.W;
                                                r57Var5.d = bu1.b(r57Var5.e, r57Var5.f, f67Var32.a(lteVar2 != null ? ((nb2) lteVar2).getMessageObject() : null));
                                                k67Var3.b();
                                                k67Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        f67Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    f67Var32.g0.c(false);
                                    break;
                                case 4:
                                    f67Var32.g0.c(false);
                                    break;
                                case 5:
                                    f67Var32.g0.a(true);
                                    break;
                                case 6:
                                    k67 k67Var4 = f67Var32.g0;
                                    if (!k67Var4.b) {
                                        hs1 hs1Var = (hs1) k67Var4;
                                        hs1Var.a(true);
                                        ku1 ku1Var = hs1Var.L;
                                        ku1Var.K5 = null;
                                        ku1Var.I5 = null;
                                        ku1Var.C5.f(null, null, ku1Var.q6, null);
                                        ku1Var.L6();
                                        break;
                                    } else {
                                        hs1 hs1Var2 = (hs1) k67Var4;
                                        hs1Var2.a(true);
                                        ku1 ku1Var2 = hs1Var2.L;
                                        ku1Var2.I5 = null;
                                        ku1Var2.uc(ku1Var2.K5);
                                        break;
                                    }
                                case 7:
                                    f67Var32.g0.c(true);
                                    break;
                                case 8:
                                    f67Var32.g0.a(true);
                                    break;
                                case 9:
                                    hs1 hs1Var3 = (hs1) f67Var32.g0;
                                    hs1Var3.a(true);
                                    ku1 ku1Var3 = hs1Var3.L;
                                    ku1Var3.C5.d(null, ku1Var3.q6);
                                    ku1Var3.L6();
                                    break;
                                case 10:
                                    f67Var32.g0.a(true);
                                    break;
                                case 11:
                                    hs1 hs1Var4 = (hs1) f67Var32.g0;
                                    hs1Var4.a(true);
                                    ku1 ku1Var4 = hs1Var4.L;
                                    ku1Var4.d6 = null;
                                    pr1 pr1Var = ku1Var4.e0;
                                    if (pr1Var != null) {
                                        pr1Var.P3 = null;
                                        pr1Var.Q3 = false;
                                    }
                                    r57 r57Var6 = ku1Var4.C5;
                                    if (r57Var6 != null) {
                                        i42 = ((e) ku1Var4).currentAccount;
                                        n57 n57Var = ku1Var4.K5;
                                        r57Var6.e(i42, null, null, n57Var == ku1Var4.q4 ? null : n57Var, ku1Var4.I5, ku1Var4.M5);
                                    }
                                    ku1Var4.L6();
                                    break;
                                case 12:
                                    r57 r57Var7 = f67Var32.g0.d;
                                    if (r57Var7.o) {
                                        boolean z6 = !r57Var7.q;
                                        r57Var7.q = z6;
                                        f67Var32.K.a(z6, true);
                                        f67Var32.L.a(r57Var7.q, true);
                                        if (f67Var32.r.e.size() > 0 && (a9cVar2 = ((n57) f67Var32.r.e.get(0)).k) != null && (fecVar2 = a9cVar2.media) != null) {
                                            boolean z7 = r57Var7.q;
                                            fecVar2.force_small_media = z7;
                                            fecVar2.force_large_media = !z7;
                                        }
                                        if (f67Var32.r.f.size() > 0 && (a9cVar = ((n57) f67Var32.r.f.get(0)).k) != null && (fecVar = a9cVar.media) != null) {
                                            boolean z8 = r57Var7.q;
                                            fecVar.force_small_media = z8;
                                            fecVar.force_large_media = !z8;
                                        }
                                        f67Var32.i();
                                        f67Var32.b0 = true;
                                        break;
                                    }
                                    break;
                                default:
                                    r57 r57Var8 = f67Var32.g0.d;
                                    boolean z9 = r57Var8.r;
                                    r57Var8.r = !z9;
                                    f67Var32.I.a(z9, true);
                                    if (f67Var32.r.e.size() > 0 && (a9cVar4 = ((n57) f67Var32.r.e.get(0)).k) != null) {
                                        a9cVar4.invert_media = r57Var8.r;
                                    }
                                    if (f67Var32.r.f.size() > 0 && (a9cVar3 = ((n57) f67Var32.r.f.get(0)).k) != null) {
                                        a9cVar3.invert_media = r57Var8.r;
                                    }
                                    f67Var32.i();
                                    f67Var32.b0 = true;
                                    break;
                            }
                        }
                    });
                    final byte b12 = 13;
                    j67Var3.setOnClickListener(new View.OnClickListener(f67Var3) { // from class: u57
                        public final /* synthetic */ f67 b;

                        {
                            this.b = f67Var3;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i42;
                            a9c a9cVar;
                            fec fecVar;
                            a9c a9cVar2;
                            fec fecVar2;
                            a9c a9cVar3;
                            a9c a9cVar4;
                            byte b42 = b12;
                            f67 f67Var32 = this.b;
                            switch (b42) {
                                case 0:
                                    f67Var32.g0.d.d = null;
                                    f67Var32.e.e(false);
                                    f67Var32.g(false, false);
                                    f67Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    jt1 jt1Var2 = f67Var32.e;
                                    k67 k67Var2 = f67Var32.g0;
                                    if (f67Var32.a(null) != null) {
                                        if (jt1Var2.v - jt1Var2.u <= rd7.w1(k67Var2.x).r4.f2.f()) {
                                            lte lteVar = jt1Var2.W;
                                            n57 a = f67Var32.a(lteVar != null ? ((nb2) lteVar).getMessageObject() : null);
                                            r57 r57Var4 = k67Var2.d;
                                            int i52 = jt1Var2.u;
                                            r57Var4.e = i52;
                                            int i62 = jt1Var2.v;
                                            r57Var4.f = i62;
                                            r57Var4.d = bu1.b(i52, i62, a);
                                            k67Var2.b();
                                            k67Var2.a(true);
                                            break;
                                        } else {
                                            f67Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    jt1 jt1Var3 = f67Var32.e;
                                    k67 k67Var3 = f67Var32.g0;
                                    r57 r57Var5 = k67Var3.d;
                                    int i72 = k67Var3.x;
                                    boolean z52 = k67Var3.b;
                                    if (r57Var5.d != null && !z52) {
                                        r57Var5.d = null;
                                        jt1Var3.e(false);
                                        f67Var32.g(false, true);
                                        f67Var32.l(true);
                                        break;
                                    } else if (jt1Var3.v - jt1Var3.u <= rd7.w1(i72).r4.f2.f()) {
                                        n57 a2 = f67Var32.a(null);
                                        if (a2 != null) {
                                            if (!jt1Var3.w()) {
                                                r57Var5.e = 0;
                                                int min = Math.min(rd7.w1(i72).r4.f2.f(), bu1.d(a2));
                                                r57Var5.f = min;
                                                r57Var5.d = bu1.b(r57Var5.e, min, a2);
                                                View b52 = f67Var32.b();
                                                if (b52 instanceof nb2) {
                                                    jt1Var3.b0((nb2) b52, r57Var5.e, r57Var5.f);
                                                }
                                                if (!z52) {
                                                    f67Var32.s.getSwipeBack().e(f67Var32.M);
                                                }
                                                f67Var32.g(true, true);
                                                break;
                                            } else {
                                                r57Var5.e = jt1Var3.u;
                                                r57Var5.f = jt1Var3.v;
                                                lte lteVar2 = jt1Var3.W;
                                                r57Var5.d = bu1.b(r57Var5.e, r57Var5.f, f67Var32.a(lteVar2 != null ? ((nb2) lteVar2).getMessageObject() : null));
                                                k67Var3.b();
                                                k67Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        f67Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    f67Var32.g0.c(false);
                                    break;
                                case 4:
                                    f67Var32.g0.c(false);
                                    break;
                                case 5:
                                    f67Var32.g0.a(true);
                                    break;
                                case 6:
                                    k67 k67Var4 = f67Var32.g0;
                                    if (!k67Var4.b) {
                                        hs1 hs1Var = (hs1) k67Var4;
                                        hs1Var.a(true);
                                        ku1 ku1Var = hs1Var.L;
                                        ku1Var.K5 = null;
                                        ku1Var.I5 = null;
                                        ku1Var.C5.f(null, null, ku1Var.q6, null);
                                        ku1Var.L6();
                                        break;
                                    } else {
                                        hs1 hs1Var2 = (hs1) k67Var4;
                                        hs1Var2.a(true);
                                        ku1 ku1Var2 = hs1Var2.L;
                                        ku1Var2.I5 = null;
                                        ku1Var2.uc(ku1Var2.K5);
                                        break;
                                    }
                                case 7:
                                    f67Var32.g0.c(true);
                                    break;
                                case 8:
                                    f67Var32.g0.a(true);
                                    break;
                                case 9:
                                    hs1 hs1Var3 = (hs1) f67Var32.g0;
                                    hs1Var3.a(true);
                                    ku1 ku1Var3 = hs1Var3.L;
                                    ku1Var3.C5.d(null, ku1Var3.q6);
                                    ku1Var3.L6();
                                    break;
                                case 10:
                                    f67Var32.g0.a(true);
                                    break;
                                case 11:
                                    hs1 hs1Var4 = (hs1) f67Var32.g0;
                                    hs1Var4.a(true);
                                    ku1 ku1Var4 = hs1Var4.L;
                                    ku1Var4.d6 = null;
                                    pr1 pr1Var = ku1Var4.e0;
                                    if (pr1Var != null) {
                                        pr1Var.P3 = null;
                                        pr1Var.Q3 = false;
                                    }
                                    r57 r57Var6 = ku1Var4.C5;
                                    if (r57Var6 != null) {
                                        i42 = ((e) ku1Var4).currentAccount;
                                        n57 n57Var = ku1Var4.K5;
                                        r57Var6.e(i42, null, null, n57Var == ku1Var4.q4 ? null : n57Var, ku1Var4.I5, ku1Var4.M5);
                                    }
                                    ku1Var4.L6();
                                    break;
                                case 12:
                                    r57 r57Var7 = f67Var32.g0.d;
                                    if (r57Var7.o) {
                                        boolean z6 = !r57Var7.q;
                                        r57Var7.q = z6;
                                        f67Var32.K.a(z6, true);
                                        f67Var32.L.a(r57Var7.q, true);
                                        if (f67Var32.r.e.size() > 0 && (a9cVar2 = ((n57) f67Var32.r.e.get(0)).k) != null && (fecVar2 = a9cVar2.media) != null) {
                                            boolean z7 = r57Var7.q;
                                            fecVar2.force_small_media = z7;
                                            fecVar2.force_large_media = !z7;
                                        }
                                        if (f67Var32.r.f.size() > 0 && (a9cVar = ((n57) f67Var32.r.f.get(0)).k) != null && (fecVar = a9cVar.media) != null) {
                                            boolean z8 = r57Var7.q;
                                            fecVar.force_small_media = z8;
                                            fecVar.force_large_media = !z8;
                                        }
                                        f67Var32.i();
                                        f67Var32.b0 = true;
                                        break;
                                    }
                                    break;
                                default:
                                    r57 r57Var8 = f67Var32.g0.d;
                                    boolean z9 = r57Var8.r;
                                    r57Var8.r = !z9;
                                    f67Var32.I.a(z9, true);
                                    if (f67Var32.r.e.size() > 0 && (a9cVar4 = ((n57) f67Var32.r.e.get(0)).k) != null) {
                                        a9cVar4.invert_media = r57Var8.r;
                                    }
                                    if (f67Var32.r.f.size() > 0 && (a9cVar3 = ((n57) f67Var32.r.f.get(0)).k) != null) {
                                        a9cVar3.invert_media = r57Var8.r;
                                    }
                                    f67Var32.i();
                                    f67Var32.b0 = true;
                                    break;
                            }
                        }
                    });
                    f67Var2 = f67Var3;
                    i2 = f67Var2.a;
                    if (i2 == 1) {
                    }
                    m = f67Var2.e.m(context2);
                    f67Var2.d = m;
                    m.setElevation(pm.M(8.0f));
                    m.setOutlineProvider(viewOutlineProvider);
                    if (m.getParent() instanceof ViewGroup) {
                    }
                    f67Var2.addView(m, f2i.d(-1, -1.0f, 51, 0.0f, a.getCurrentActionBarHeight() / pm.p, 0.0f, 0.0f));
                    f67Var2.e.Q(f67Var2.f);
                }
            }
        } else {
            if (!yhf.h(k67Var.x).p()) {
                for (int i10 = 0; i10 < r57Var.b.e.size(); i10++) {
                    if (((n57) r57Var.b.e.get(i10)).D == 36) {
                        z = false;
                        break;
                    }
                }
            }
            z = true;
            final byte b13 = 7;
            j67 j67Var6 = new j67(context, R.raw.name_hide, md6.M0(r57Var.j ? 2131744855 : 2131744854, null), R.raw.name_show, md6.M0(r57Var.j ? 2131748951 : 2131748950, null), k67Var.J);
            this.s.a(j67Var6, f2i.o(-1, 48));
            if (r57Var.g) {
                j67Var = j67Var6;
                j67 j67Var7 = new j67(context, R.raw.caption_hide, md6.M0(2131744867, null), R.raw.caption_show, md6.M0(2131748963, null), k67Var.J);
                j67Var7.a(r57Var.l, false);
                this.s.a(j67Var7, f2i.o(-1, 48));
                j67Var2 = j67Var7;
            } else {
                j67Var = j67Var6;
                j67Var2 = null;
            }
            c8 c8Var9 = new c8(0, k67Var.J, context, true, false);
            c8Var9.setOnClickListener(new View.OnClickListener(this) { // from class: u57
                public final /* synthetic */ f67 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i42;
                    a9c a9cVar;
                    fec fecVar;
                    a9c a9cVar2;
                    fec fecVar2;
                    a9c a9cVar3;
                    a9c a9cVar4;
                    byte b42 = b13;
                    f67 f67Var32 = this.b;
                    switch (b42) {
                        case 0:
                            f67Var32.g0.d.d = null;
                            f67Var32.e.e(false);
                            f67Var32.g(false, false);
                            f67Var32.s.getSwipeBack().b(true);
                            break;
                        case 1:
                            jt1 jt1Var2 = f67Var32.e;
                            k67 k67Var2 = f67Var32.g0;
                            if (f67Var32.a(null) != null) {
                                if (jt1Var2.v - jt1Var2.u <= rd7.w1(k67Var2.x).r4.f2.f()) {
                                    lte lteVar = jt1Var2.W;
                                    n57 a = f67Var32.a(lteVar != null ? ((nb2) lteVar).getMessageObject() : null);
                                    r57 r57Var4 = k67Var2.d;
                                    int i52 = jt1Var2.u;
                                    r57Var4.e = i52;
                                    int i62 = jt1Var2.v;
                                    r57Var4.f = i62;
                                    r57Var4.d = bu1.b(i52, i62, a);
                                    k67Var2.b();
                                    k67Var2.a(true);
                                    break;
                                } else {
                                    f67Var32.f();
                                    break;
                                }
                            }
                            break;
                        case 2:
                            jt1 jt1Var3 = f67Var32.e;
                            k67 k67Var3 = f67Var32.g0;
                            r57 r57Var5 = k67Var3.d;
                            int i72 = k67Var3.x;
                            boolean z52 = k67Var3.b;
                            if (r57Var5.d != null && !z52) {
                                r57Var5.d = null;
                                jt1Var3.e(false);
                                f67Var32.g(false, true);
                                f67Var32.l(true);
                                break;
                            } else if (jt1Var3.v - jt1Var3.u <= rd7.w1(i72).r4.f2.f()) {
                                n57 a2 = f67Var32.a(null);
                                if (a2 != null) {
                                    if (!jt1Var3.w()) {
                                        r57Var5.e = 0;
                                        int min = Math.min(rd7.w1(i72).r4.f2.f(), bu1.d(a2));
                                        r57Var5.f = min;
                                        r57Var5.d = bu1.b(r57Var5.e, min, a2);
                                        View b52 = f67Var32.b();
                                        if (b52 instanceof nb2) {
                                            jt1Var3.b0((nb2) b52, r57Var5.e, r57Var5.f);
                                        }
                                        if (!z52) {
                                            f67Var32.s.getSwipeBack().e(f67Var32.M);
                                        }
                                        f67Var32.g(true, true);
                                        break;
                                    } else {
                                        r57Var5.e = jt1Var3.u;
                                        r57Var5.f = jt1Var3.v;
                                        lte lteVar2 = jt1Var3.W;
                                        r57Var5.d = bu1.b(r57Var5.e, r57Var5.f, f67Var32.a(lteVar2 != null ? ((nb2) lteVar2).getMessageObject() : null));
                                        k67Var3.b();
                                        k67Var3.a(true);
                                        break;
                                    }
                                }
                            } else {
                                f67Var32.f();
                                break;
                            }
                            break;
                        case 3:
                            f67Var32.g0.c(false);
                            break;
                        case 4:
                            f67Var32.g0.c(false);
                            break;
                        case 5:
                            f67Var32.g0.a(true);
                            break;
                        case 6:
                            k67 k67Var4 = f67Var32.g0;
                            if (!k67Var4.b) {
                                hs1 hs1Var = (hs1) k67Var4;
                                hs1Var.a(true);
                                ku1 ku1Var = hs1Var.L;
                                ku1Var.K5 = null;
                                ku1Var.I5 = null;
                                ku1Var.C5.f(null, null, ku1Var.q6, null);
                                ku1Var.L6();
                                break;
                            } else {
                                hs1 hs1Var2 = (hs1) k67Var4;
                                hs1Var2.a(true);
                                ku1 ku1Var2 = hs1Var2.L;
                                ku1Var2.I5 = null;
                                ku1Var2.uc(ku1Var2.K5);
                                break;
                            }
                        case 7:
                            f67Var32.g0.c(true);
                            break;
                        case 8:
                            f67Var32.g0.a(true);
                            break;
                        case 9:
                            hs1 hs1Var3 = (hs1) f67Var32.g0;
                            hs1Var3.a(true);
                            ku1 ku1Var3 = hs1Var3.L;
                            ku1Var3.C5.d(null, ku1Var3.q6);
                            ku1Var3.L6();
                            break;
                        case 10:
                            f67Var32.g0.a(true);
                            break;
                        case 11:
                            hs1 hs1Var4 = (hs1) f67Var32.g0;
                            hs1Var4.a(true);
                            ku1 ku1Var4 = hs1Var4.L;
                            ku1Var4.d6 = null;
                            pr1 pr1Var = ku1Var4.e0;
                            if (pr1Var != null) {
                                pr1Var.P3 = null;
                                pr1Var.Q3 = false;
                            }
                            r57 r57Var6 = ku1Var4.C5;
                            if (r57Var6 != null) {
                                i42 = ((e) ku1Var4).currentAccount;
                                n57 n57Var = ku1Var4.K5;
                                r57Var6.e(i42, null, null, n57Var == ku1Var4.q4 ? null : n57Var, ku1Var4.I5, ku1Var4.M5);
                            }
                            ku1Var4.L6();
                            break;
                        case 12:
                            r57 r57Var7 = f67Var32.g0.d;
                            if (r57Var7.o) {
                                boolean z6 = !r57Var7.q;
                                r57Var7.q = z6;
                                f67Var32.K.a(z6, true);
                                f67Var32.L.a(r57Var7.q, true);
                                if (f67Var32.r.e.size() > 0 && (a9cVar2 = ((n57) f67Var32.r.e.get(0)).k) != null && (fecVar2 = a9cVar2.media) != null) {
                                    boolean z7 = r57Var7.q;
                                    fecVar2.force_small_media = z7;
                                    fecVar2.force_large_media = !z7;
                                }
                                if (f67Var32.r.f.size() > 0 && (a9cVar = ((n57) f67Var32.r.f.get(0)).k) != null && (fecVar = a9cVar.media) != null) {
                                    boolean z8 = r57Var7.q;
                                    fecVar.force_small_media = z8;
                                    fecVar.force_large_media = !z8;
                                }
                                f67Var32.i();
                                f67Var32.b0 = true;
                                break;
                            }
                            break;
                        default:
                            r57 r57Var8 = f67Var32.g0.d;
                            boolean z9 = r57Var8.r;
                            r57Var8.r = !z9;
                            f67Var32.I.a(z9, true);
                            if (f67Var32.r.e.size() > 0 && (a9cVar4 = ((n57) f67Var32.r.e.get(0)).k) != null) {
                                a9cVar4.invert_media = r57Var8.r;
                            }
                            if (f67Var32.r.f.size() > 0 && (a9cVar3 = ((n57) f67Var32.r.f.get(0)).k) != null) {
                                a9cVar3.invert_media = r57Var8.r;
                            }
                            f67Var32.i();
                            f67Var32.b0 = true;
                            break;
                    }
                }
            });
            c8Var9.k(md6.M0(2131752475, null), R.drawable.msg_forward_replace, null);
            this.s.a(c8Var9, f2i.o(-1, 48));
            l8 l8Var4 = new l8(context, iu1Var);
            fwe.i(l8Var4, fwe.K(0.06f, eve.y8), iu1Var);
            l8Var4.setTag(R.id.fit_width_tag, 1);
            final byte b14 = 8;
            this.s.a(l8Var4, f2i.o(-1, 8));
            c8 c8Var10 = new c8(1, k67Var.J, context, false, false);
            c8Var10.k(md6.M0(2131754171, null), R.drawable.msg_select, null);
            c8Var10.setOnClickListener(new View.OnClickListener(this) { // from class: u57
                public final /* synthetic */ f67 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i42;
                    a9c a9cVar;
                    fec fecVar;
                    a9c a9cVar2;
                    fec fecVar2;
                    a9c a9cVar3;
                    a9c a9cVar4;
                    byte b42 = b14;
                    f67 f67Var32 = this.b;
                    switch (b42) {
                        case 0:
                            f67Var32.g0.d.d = null;
                            f67Var32.e.e(false);
                            f67Var32.g(false, false);
                            f67Var32.s.getSwipeBack().b(true);
                            break;
                        case 1:
                            jt1 jt1Var2 = f67Var32.e;
                            k67 k67Var2 = f67Var32.g0;
                            if (f67Var32.a(null) != null) {
                                if (jt1Var2.v - jt1Var2.u <= rd7.w1(k67Var2.x).r4.f2.f()) {
                                    lte lteVar = jt1Var2.W;
                                    n57 a = f67Var32.a(lteVar != null ? ((nb2) lteVar).getMessageObject() : null);
                                    r57 r57Var4 = k67Var2.d;
                                    int i52 = jt1Var2.u;
                                    r57Var4.e = i52;
                                    int i62 = jt1Var2.v;
                                    r57Var4.f = i62;
                                    r57Var4.d = bu1.b(i52, i62, a);
                                    k67Var2.b();
                                    k67Var2.a(true);
                                    break;
                                } else {
                                    f67Var32.f();
                                    break;
                                }
                            }
                            break;
                        case 2:
                            jt1 jt1Var3 = f67Var32.e;
                            k67 k67Var3 = f67Var32.g0;
                            r57 r57Var5 = k67Var3.d;
                            int i72 = k67Var3.x;
                            boolean z52 = k67Var3.b;
                            if (r57Var5.d != null && !z52) {
                                r57Var5.d = null;
                                jt1Var3.e(false);
                                f67Var32.g(false, true);
                                f67Var32.l(true);
                                break;
                            } else if (jt1Var3.v - jt1Var3.u <= rd7.w1(i72).r4.f2.f()) {
                                n57 a2 = f67Var32.a(null);
                                if (a2 != null) {
                                    if (!jt1Var3.w()) {
                                        r57Var5.e = 0;
                                        int min = Math.min(rd7.w1(i72).r4.f2.f(), bu1.d(a2));
                                        r57Var5.f = min;
                                        r57Var5.d = bu1.b(r57Var5.e, min, a2);
                                        View b52 = f67Var32.b();
                                        if (b52 instanceof nb2) {
                                            jt1Var3.b0((nb2) b52, r57Var5.e, r57Var5.f);
                                        }
                                        if (!z52) {
                                            f67Var32.s.getSwipeBack().e(f67Var32.M);
                                        }
                                        f67Var32.g(true, true);
                                        break;
                                    } else {
                                        r57Var5.e = jt1Var3.u;
                                        r57Var5.f = jt1Var3.v;
                                        lte lteVar2 = jt1Var3.W;
                                        r57Var5.d = bu1.b(r57Var5.e, r57Var5.f, f67Var32.a(lteVar2 != null ? ((nb2) lteVar2).getMessageObject() : null));
                                        k67Var3.b();
                                        k67Var3.a(true);
                                        break;
                                    }
                                }
                            } else {
                                f67Var32.f();
                                break;
                            }
                            break;
                        case 3:
                            f67Var32.g0.c(false);
                            break;
                        case 4:
                            f67Var32.g0.c(false);
                            break;
                        case 5:
                            f67Var32.g0.a(true);
                            break;
                        case 6:
                            k67 k67Var4 = f67Var32.g0;
                            if (!k67Var4.b) {
                                hs1 hs1Var = (hs1) k67Var4;
                                hs1Var.a(true);
                                ku1 ku1Var = hs1Var.L;
                                ku1Var.K5 = null;
                                ku1Var.I5 = null;
                                ku1Var.C5.f(null, null, ku1Var.q6, null);
                                ku1Var.L6();
                                break;
                            } else {
                                hs1 hs1Var2 = (hs1) k67Var4;
                                hs1Var2.a(true);
                                ku1 ku1Var2 = hs1Var2.L;
                                ku1Var2.I5 = null;
                                ku1Var2.uc(ku1Var2.K5);
                                break;
                            }
                        case 7:
                            f67Var32.g0.c(true);
                            break;
                        case 8:
                            f67Var32.g0.a(true);
                            break;
                        case 9:
                            hs1 hs1Var3 = (hs1) f67Var32.g0;
                            hs1Var3.a(true);
                            ku1 ku1Var3 = hs1Var3.L;
                            ku1Var3.C5.d(null, ku1Var3.q6);
                            ku1Var3.L6();
                            break;
                        case 10:
                            f67Var32.g0.a(true);
                            break;
                        case 11:
                            hs1 hs1Var4 = (hs1) f67Var32.g0;
                            hs1Var4.a(true);
                            ku1 ku1Var4 = hs1Var4.L;
                            ku1Var4.d6 = null;
                            pr1 pr1Var = ku1Var4.e0;
                            if (pr1Var != null) {
                                pr1Var.P3 = null;
                                pr1Var.Q3 = false;
                            }
                            r57 r57Var6 = ku1Var4.C5;
                            if (r57Var6 != null) {
                                i42 = ((e) ku1Var4).currentAccount;
                                n57 n57Var = ku1Var4.K5;
                                r57Var6.e(i42, null, null, n57Var == ku1Var4.q4 ? null : n57Var, ku1Var4.I5, ku1Var4.M5);
                            }
                            ku1Var4.L6();
                            break;
                        case 12:
                            r57 r57Var7 = f67Var32.g0.d;
                            if (r57Var7.o) {
                                boolean z6 = !r57Var7.q;
                                r57Var7.q = z6;
                                f67Var32.K.a(z6, true);
                                f67Var32.L.a(r57Var7.q, true);
                                if (f67Var32.r.e.size() > 0 && (a9cVar2 = ((n57) f67Var32.r.e.get(0)).k) != null && (fecVar2 = a9cVar2.media) != null) {
                                    boolean z7 = r57Var7.q;
                                    fecVar2.force_small_media = z7;
                                    fecVar2.force_large_media = !z7;
                                }
                                if (f67Var32.r.f.size() > 0 && (a9cVar = ((n57) f67Var32.r.f.get(0)).k) != null && (fecVar = a9cVar.media) != null) {
                                    boolean z8 = r57Var7.q;
                                    fecVar.force_small_media = z8;
                                    fecVar.force_large_media = !z8;
                                }
                                f67Var32.i();
                                f67Var32.b0 = true;
                                break;
                            }
                            break;
                        default:
                            r57 r57Var8 = f67Var32.g0.d;
                            boolean z9 = r57Var8.r;
                            r57Var8.r = !z9;
                            f67Var32.I.a(z9, true);
                            if (f67Var32.r.e.size() > 0 && (a9cVar4 = ((n57) f67Var32.r.e.get(0)).k) != null) {
                                a9cVar4.invert_media = r57Var8.r;
                            }
                            if (f67Var32.r.f.size() > 0 && (a9cVar3 = ((n57) f67Var32.r.f.get(0)).k) != null) {
                                a9cVar3.invert_media = r57Var8.r;
                            }
                            f67Var32.i();
                            f67Var32.b0 = true;
                            break;
                    }
                }
            });
            this.s.a(c8Var10, f2i.o(-1, 48));
            c8 c8Var11 = new c8(1, k67Var.J, context, false, true);
            c8Var11.k(md6.M0(2131751285, null), R.drawable.msg_delete, null);
            int i11 = eve.k7;
            int i12 = eve.j7;
            c8Var11.c(i11, i12);
            final byte b15 = 9;
            c8Var11.setOnClickListener(new View.OnClickListener(this) { // from class: u57
                public final /* synthetic */ f67 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i42;
                    a9c a9cVar;
                    fec fecVar;
                    a9c a9cVar2;
                    fec fecVar2;
                    a9c a9cVar3;
                    a9c a9cVar4;
                    byte b42 = b15;
                    f67 f67Var32 = this.b;
                    switch (b42) {
                        case 0:
                            f67Var32.g0.d.d = null;
                            f67Var32.e.e(false);
                            f67Var32.g(false, false);
                            f67Var32.s.getSwipeBack().b(true);
                            break;
                        case 1:
                            jt1 jt1Var2 = f67Var32.e;
                            k67 k67Var2 = f67Var32.g0;
                            if (f67Var32.a(null) != null) {
                                if (jt1Var2.v - jt1Var2.u <= rd7.w1(k67Var2.x).r4.f2.f()) {
                                    lte lteVar = jt1Var2.W;
                                    n57 a = f67Var32.a(lteVar != null ? ((nb2) lteVar).getMessageObject() : null);
                                    r57 r57Var4 = k67Var2.d;
                                    int i52 = jt1Var2.u;
                                    r57Var4.e = i52;
                                    int i62 = jt1Var2.v;
                                    r57Var4.f = i62;
                                    r57Var4.d = bu1.b(i52, i62, a);
                                    k67Var2.b();
                                    k67Var2.a(true);
                                    break;
                                } else {
                                    f67Var32.f();
                                    break;
                                }
                            }
                            break;
                        case 2:
                            jt1 jt1Var3 = f67Var32.e;
                            k67 k67Var3 = f67Var32.g0;
                            r57 r57Var5 = k67Var3.d;
                            int i72 = k67Var3.x;
                            boolean z52 = k67Var3.b;
                            if (r57Var5.d != null && !z52) {
                                r57Var5.d = null;
                                jt1Var3.e(false);
                                f67Var32.g(false, true);
                                f67Var32.l(true);
                                break;
                            } else if (jt1Var3.v - jt1Var3.u <= rd7.w1(i72).r4.f2.f()) {
                                n57 a2 = f67Var32.a(null);
                                if (a2 != null) {
                                    if (!jt1Var3.w()) {
                                        r57Var5.e = 0;
                                        int min = Math.min(rd7.w1(i72).r4.f2.f(), bu1.d(a2));
                                        r57Var5.f = min;
                                        r57Var5.d = bu1.b(r57Var5.e, min, a2);
                                        View b52 = f67Var32.b();
                                        if (b52 instanceof nb2) {
                                            jt1Var3.b0((nb2) b52, r57Var5.e, r57Var5.f);
                                        }
                                        if (!z52) {
                                            f67Var32.s.getSwipeBack().e(f67Var32.M);
                                        }
                                        f67Var32.g(true, true);
                                        break;
                                    } else {
                                        r57Var5.e = jt1Var3.u;
                                        r57Var5.f = jt1Var3.v;
                                        lte lteVar2 = jt1Var3.W;
                                        r57Var5.d = bu1.b(r57Var5.e, r57Var5.f, f67Var32.a(lteVar2 != null ? ((nb2) lteVar2).getMessageObject() : null));
                                        k67Var3.b();
                                        k67Var3.a(true);
                                        break;
                                    }
                                }
                            } else {
                                f67Var32.f();
                                break;
                            }
                            break;
                        case 3:
                            f67Var32.g0.c(false);
                            break;
                        case 4:
                            f67Var32.g0.c(false);
                            break;
                        case 5:
                            f67Var32.g0.a(true);
                            break;
                        case 6:
                            k67 k67Var4 = f67Var32.g0;
                            if (!k67Var4.b) {
                                hs1 hs1Var = (hs1) k67Var4;
                                hs1Var.a(true);
                                ku1 ku1Var = hs1Var.L;
                                ku1Var.K5 = null;
                                ku1Var.I5 = null;
                                ku1Var.C5.f(null, null, ku1Var.q6, null);
                                ku1Var.L6();
                                break;
                            } else {
                                hs1 hs1Var2 = (hs1) k67Var4;
                                hs1Var2.a(true);
                                ku1 ku1Var2 = hs1Var2.L;
                                ku1Var2.I5 = null;
                                ku1Var2.uc(ku1Var2.K5);
                                break;
                            }
                        case 7:
                            f67Var32.g0.c(true);
                            break;
                        case 8:
                            f67Var32.g0.a(true);
                            break;
                        case 9:
                            hs1 hs1Var3 = (hs1) f67Var32.g0;
                            hs1Var3.a(true);
                            ku1 ku1Var3 = hs1Var3.L;
                            ku1Var3.C5.d(null, ku1Var3.q6);
                            ku1Var3.L6();
                            break;
                        case 10:
                            f67Var32.g0.a(true);
                            break;
                        case 11:
                            hs1 hs1Var4 = (hs1) f67Var32.g0;
                            hs1Var4.a(true);
                            ku1 ku1Var4 = hs1Var4.L;
                            ku1Var4.d6 = null;
                            pr1 pr1Var = ku1Var4.e0;
                            if (pr1Var != null) {
                                pr1Var.P3 = null;
                                pr1Var.Q3 = false;
                            }
                            r57 r57Var6 = ku1Var4.C5;
                            if (r57Var6 != null) {
                                i42 = ((e) ku1Var4).currentAccount;
                                n57 n57Var = ku1Var4.K5;
                                r57Var6.e(i42, null, null, n57Var == ku1Var4.q4 ? null : n57Var, ku1Var4.I5, ku1Var4.M5);
                            }
                            ku1Var4.L6();
                            break;
                        case 12:
                            r57 r57Var7 = f67Var32.g0.d;
                            if (r57Var7.o) {
                                boolean z6 = !r57Var7.q;
                                r57Var7.q = z6;
                                f67Var32.K.a(z6, true);
                                f67Var32.L.a(r57Var7.q, true);
                                if (f67Var32.r.e.size() > 0 && (a9cVar2 = ((n57) f67Var32.r.e.get(0)).k) != null && (fecVar2 = a9cVar2.media) != null) {
                                    boolean z7 = r57Var7.q;
                                    fecVar2.force_small_media = z7;
                                    fecVar2.force_large_media = !z7;
                                }
                                if (f67Var32.r.f.size() > 0 && (a9cVar = ((n57) f67Var32.r.f.get(0)).k) != null && (fecVar = a9cVar.media) != null) {
                                    boolean z8 = r57Var7.q;
                                    fecVar.force_small_media = z8;
                                    fecVar.force_large_media = !z8;
                                }
                                f67Var32.i();
                                f67Var32.b0 = true;
                                break;
                            }
                            break;
                        default:
                            r57 r57Var8 = f67Var32.g0.d;
                            boolean z9 = r57Var8.r;
                            r57Var8.r = !z9;
                            f67Var32.I.a(z9, true);
                            if (f67Var32.r.e.size() > 0 && (a9cVar4 = ((n57) f67Var32.r.e.get(0)).k) != null) {
                                a9cVar4.invert_media = r57Var8.r;
                            }
                            if (f67Var32.r.f.size() > 0 && (a9cVar3 = ((n57) f67Var32.r.f.get(0)).k) != null) {
                                a9cVar3.invert_media = r57Var8.r;
                            }
                            f67Var32.i();
                            f67Var32.b0 = true;
                            break;
                    }
                }
            });
            c8Var11.i(0.12f, i12);
            this.s.a(c8Var11, f2i.o(-1, 48));
            j67 j67Var8 = j67Var;
            j67Var8.a(r57Var.k, false);
            j67 j67Var9 = j67Var2;
            f67 f67Var4 = this;
            j67Var8.setOnClickListener(new z57(this, z, context, j67Var9, j67Var8, (byte) 0));
            f67Var = f67Var4;
            if (j67Var9 != null) {
                j67Var9.setOnClickListener(new zy4(f67Var4, j67Var9, j67Var8, (byte) 8));
                f67Var = f67Var4;
            }
        }
        context2 = context;
        f67Var2 = f67Var;
        i2 = f67Var2.a;
        if (i2 == 1) {
        }
        m = f67Var2.e.m(context2);
        f67Var2.d = m;
        m.setElevation(pm.M(8.0f));
        m.setOutlineProvider(viewOutlineProvider);
        if (m.getParent() instanceof ViewGroup) {
        }
        f67Var2.addView(m, f2i.d(-1, -1.0f, 51, 0.0f, a.getCurrentActionBarHeight() / pm.p, 0.0f, 0.0f));
        f67Var2.e.Q(f67Var2.f);
    }

    public final n57 a(n57 n57Var) {
        i57 i57Var;
        r57 r57Var = this.g0.d;
        p57 p57Var = r57Var.a;
        if (p57Var == null) {
            return null;
        }
        LongSparseArray longSparseArray = p57Var.d;
        if (longSparseArray == null || longSparseArray.size() <= 0 || (i57Var = (i57) r57Var.a.d.valueAt(0)) == null) {
            return (n57) r57Var.a.e.get(0);
        }
        if (i57Var.i) {
            if (n57Var != null) {
                return n57Var;
            }
            bu1 bu1Var = r57Var.d;
            if (bu1Var != null) {
                return bu1Var.a;
            }
        }
        return i57Var.h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final View b() {
        int i;
        View childAt;
        n57 a = a(null);
        if (a != null) {
            while (true) {
                pv pvVar = this.f;
                if (i >= pvVar.getChildCount()) {
                    break;
                }
                childAt = pvVar.getChildAt(i);
                am5 am5Var = (am5) childAt;
                i = (am5Var.getMessageObject() == null || !(am5Var.getMessageObject() == a || am5Var.getMessageObject().j1() == a.j1())) ? i + 1 : 0;
            }
            return childAt;
        }
        return null;
    }

    public final i57 c(n57 n57Var) {
        if (n57Var.h1() == 0) {
            return null;
        }
        i57 i57Var = (i57) this.r.d.get(n57Var.h1());
        if (i57Var == null || (i57Var.d.size() > 1 && i57Var.e(n57Var) != null)) {
            return i57Var;
        }
        return null;
    }

    public final boolean d(nb2 nb2Var) {
        n57 a;
        if (nb2Var == null || nb2Var.getMessageObject() == null || (a = a(null)) == null) {
            return false;
        }
        return nb2Var.getMessageObject() == a || nb2Var.getMessageObject().j1() == a.j1();
    }

    public final void e(float f, int i) {
        boolean z = this.g0.w;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        w91 w91Var = this.b;
        t57 t57Var = this.c;
        if (z) {
            t57Var.setTranslationY(0.0f);
            w91Var.invalidateOutline();
            w91Var.setTranslationY(0.0f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY(0.0f);
        } else {
            t57Var.setTranslationY(i);
            w91Var.invalidateOutline();
            w91Var.setTranslationY(f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((f + w91Var.getMeasuredHeight()) - pm.M(2.0f));
        }
        float x = w91Var.getX();
        pte pteVar = this.d;
        pteVar.setTranslationX(x);
        pteVar.setTranslationY(w91Var.getY());
    }

    public final void f() {
        k67 k67Var = this.g0;
        new d41(k67Var, k67Var.J).I(R.raw.error, md6.M0(2131745968, null), md6.M0(2131745967, null)).j();
    }

    public final void g(boolean z, boolean z2) {
        if (this.g0.b) {
            z = false;
        }
        if (z2 && this.S == z) {
            return;
        }
        this.S = z;
        AnimatorSet animatorSet = this.T;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.T = null;
        }
        c8 c8Var = this.H;
        c8 c8Var2 = this.y;
        a67 a67Var = this.x;
        a67 a67Var2 = this.w;
        if (!z2) {
            if (a67Var2 != null) {
                a67Var2.setAlpha(!z ? 1.0f : 0.0f);
                a67Var2.setVisibility(!z ? 0 : 4);
            }
            if (a67Var != null) {
                a67Var.setAlpha(z ? 1.0f : 0.0f);
                a67Var.setVisibility(z ? 0 : 4);
            }
            if (c8Var2 != null) {
                c8Var2.setAlpha(!z ? 1.0f : 0.0f);
                c8Var2.setVisibility(!z ? 0 : 4);
            }
            if (c8Var != null) {
                c8Var.setAlpha(z ? 1.0f : 0.0f);
                c8Var.setVisibility(z ? 0 : 4);
                return;
            }
            return;
        }
        this.T = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        if (a67Var2 != null) {
            a67Var2.setVisibility(0);
            arrayList.add(ObjectAnimator.ofFloat(a67Var2, (Property<a67, Float>) property, !z ? 1.0f : 0.0f));
        }
        if (a67Var != null) {
            a67Var.setVisibility(0);
            arrayList.add(ObjectAnimator.ofFloat(a67Var, (Property<a67, Float>) property, z ? 1.0f : 0.0f));
        }
        if (c8Var2 != null) {
            c8Var2.setVisibility(0);
            arrayList.add(ObjectAnimator.ofFloat(c8Var2, (Property<c8, Float>) property, !z ? 1.0f : 0.0f));
        }
        if (c8Var != null) {
            c8Var.setVisibility(0);
            arrayList.add(ObjectAnimator.ofFloat(c8Var, (Property<c8, Float>) property, z ? 1.0f : 0.0f));
        }
        this.T.playTogether(arrayList);
        this.T.setDuration(360L);
        this.T.setInterpolator(q33.h);
        this.T.addListener(new ph4(this, z, (byte) 13));
        this.T.start();
    }

    public final void h(nb2 nb2Var) {
        URLSpan uRLSpan;
        xcd xcdVar;
        if (this.a == 2) {
            r57 r57Var = this.g0.d;
            if (!r57Var.n && (uRLSpan = r57Var.w) != null && (xcdVar = r57Var.v) != null && !(xcdVar instanceof mdd)) {
                nb2Var.I3(uRLSpan);
                return;
            }
        }
        nb2Var.I3(null);
    }

    public final void i() {
        int i;
        k67 k67Var = this.g0;
        r57 r57Var = k67Var.d;
        c67 c67Var = this.h;
        if (c67Var.k()) {
            this.c0 = true;
            return;
        }
        for (int i2 = 0; i2 < this.r.f.size(); i2++) {
            n57 n57Var = (n57) this.r.f.get(i2);
            n57Var.M1 = true;
            n57Var.i2 = k67Var.a;
            boolean z = r57Var.k;
            a9c a9cVar = n57Var.k;
            if (z) {
                i = a9cVar.flags & (-5);
                a9cVar.flags = i;
                n57Var.h2 = true;
            } else {
                i = a9cVar.flags | 4;
                a9cVar.flags = i;
                n57Var.h2 = false;
            }
            if (this.a == 2) {
                xcd xcdVar = r57Var.v;
                if (xcdVar != null) {
                    fec fecVar = a9cVar.media;
                    if (fecVar == null || fecVar.webpage != xcdVar) {
                        a9cVar.flags = i | 512;
                        a9cVar.media = new ifc();
                        fec fecVar2 = n57Var.k.media;
                        fecVar2.webpage = r57Var.v;
                        boolean z2 = r57Var.q;
                        fecVar2.force_large_media = !z2;
                        fecVar2.force_small_media = z2;
                        fecVar2.manual = true;
                        n57Var.y = null;
                        n57Var.p0();
                        n57Var.p0 = null;
                        n57Var.q0 = null;
                        n57Var.n0 = null;
                        n57Var.o0 = null;
                        n57Var.s0(true);
                        n57Var.L(true);
                    }
                } else {
                    a9cVar.flags = i & (-513);
                    a9cVar.media = null;
                }
            }
            if (r57Var.l) {
                n57Var.z = null;
            } else {
                n57Var.l0();
            }
            if (n57Var.g4()) {
                q57 q57Var = (q57) n57Var.k.media;
                q57Var.results.total_voters = r57Var.l ? 0 : q57Var.a;
            }
        }
        for (int i3 = 0; i3 < this.r.h.size(); i3++) {
            ((coc) this.r.h.get(i3)).chosen = !r57Var.k;
        }
        for (int i4 = 0; i4 < this.r.d.size(); i4++) {
            c67Var.U((i57) this.r.d.valueAt(i4));
        }
        this.n.m(0, this.r.f.size());
    }

    public final void j() {
        final int i = this.V;
        final float f = this.W;
        k67 k67Var = this.g0;
        boolean z = k67Var.w;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        pv pvVar = this.f;
        if (z) {
            this.W = 0.0f;
            this.V = 0;
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationX(pm.M(8.0f) + pvVar.getMeasuredWidth());
        } else {
            int measuredHeight = pvVar.getMeasuredHeight();
            int i2 = 0;
            for (int i3 = 0; i3 < pvVar.getChildCount(); i3++) {
                View childAt = pvVar.getChildAt(i3);
                if (RecyclerView.U(childAt) != -1) {
                    measuredHeight = Math.min(measuredHeight, childAt.getTop());
                    i2++;
                }
            }
            p57 p57Var = this.r;
            if (p57Var == null || i2 == 0 || i2 > p57Var.f.size()) {
                this.V = 0;
            } else {
                int d = b50.d(4.0f, measuredHeight, 0);
                this.V = d;
                this.V = Math.min(((pvVar.getMeasuredHeight() - this.V) + d) - ((int) ((((pm.q.y - (Build.VERSION.SDK_INT >= 35 ? pm.n : 0)) * 0.8f) - this.d0) - pm.M(8.0f))), this.V);
            }
            float x = op1.x(getMeasuredHeight() - pm.M(16.0f), (this.b.getMeasuredHeight() - this.V) + (this.d0 - pm.M(8.0f)), 2.0f, pm.M(8.0f)) - this.V;
            this.W = x;
            if (x > pm.M(8.0f)) {
                this.W = pm.M(8.0f);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationX(getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth());
        }
        if (this.O) {
            float f2 = this.W;
            int i4 = this.V;
            this.a0 = i4;
            e(f2, i4);
            return;
        }
        if (this.V == i && this.W == f) {
            return;
        }
        ValueAnimator valueAnimator = k67Var.h;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        k67Var.h = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: v57
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                float f3 = 1.0f - floatValue;
                f67 f67Var = f67.this;
                int i5 = (int) ((f67Var.V * floatValue) + (i * f3));
                f67Var.a0 = i5;
                f67Var.e((f67Var.W * floatValue) + (f * f3), i5);
            }
        });
        k67Var.h.setDuration(250L);
        k67Var.h.setInterpolator(oa2.V);
        k67Var.h.addListener(new xe4((Object) this, (byte) 28));
        pm.i3(k67Var.H, 50L);
        this.a0 = i;
        e(f, i);
    }

    public final void k() {
        n57 n57Var;
        k67 k67Var = this.g0;
        r57 r57Var = k67Var.d;
        if (this.a == 0) {
            jt1 jt1Var = this.e;
            if (jt1Var.v - jt1Var.u <= rd7.w1(k67Var.x).r4.f2.f()) {
                lte lteVar = jt1Var.W;
                n57 a = a(lteVar != null ? ((nb2) lteVar).getMessageObject() : null);
                if (r57Var.d != null && jt1Var.w()) {
                    r57Var.e = jt1Var.u;
                    r57Var.f = jt1Var.v;
                    if (a != null) {
                        bu1 bu1Var = r57Var.d;
                        if (bu1Var.m || (n57Var = bu1Var.a) == null || n57Var.j1() != a.j1()) {
                            r57Var.d = bu1.b(r57Var.e, r57Var.f, a);
                            k67Var.b();
                        }
                    }
                }
                jt1Var.e(false);
            }
        }
    }

    public final void l(boolean z) {
        k67 k67Var = this.g0;
        w8d w8dVar = k67Var.n;
        r57 r57Var = k67Var.d;
        jlb jlbVar = k67Var.r;
        t57 t57Var = this.c;
        int i = this.a;
        if (i == 1) {
            p57 p57Var = r57Var.b;
            t57Var.b(md6.G(p57Var == null ? 0 : p57Var.g.size(), "PreviewForwardMessagesCount", new Object[0]), z);
            t57Var.a(!r57Var.h ? r57Var.m ? w8dVar != null ? md6.a0("ForwardPreviewSendersNameVisible", null, 2131750497, wu2.m(0, w8dVar.first_name, w8dVar.last_name)) : (!lc2.T(jlbVar) || jlbVar.megagroup) ? md6.M0(2131750495, null) : md6.M0(2131750496, null) : w8dVar != null ? md6.a0("ForwardPreviewSendersNameVisible", null, 2131750497, wu2.m(0, w8dVar.first_name, w8dVar.last_name)) : (!lc2.T(jlbVar) || jlbVar.megagroup) ? md6.M0(2131750498, null) : md6.M0(2131750499, null) : !r57Var.k ? w8dVar != null ? md6.a0("ForwardPreviewSendersNameVisible", null, 2131750497, wu2.m(0, w8dVar.first_name, w8dVar.last_name)) : (!lc2.T(jlbVar) || jlbVar.megagroup) ? md6.M0(2131750495, null) : md6.M0(2131750496, null) : w8dVar != null ? md6.a0("ForwardPreviewSendersNameHidden", null, 2131750500, wu2.m(0, w8dVar.first_name, w8dVar.last_name)) : (!lc2.T(jlbVar) || jlbVar.megagroup) ? md6.M0(2131750498, null) : md6.M0(2131750499, null), z);
        } else {
            if (i != 0) {
                if (i == 2) {
                    t57Var.b(md6.M0(2131748154, null), z);
                    t57Var.a(md6.M0(2131748155, null), z);
                    return;
                }
                return;
            }
            if (r57Var.d == null || !r57Var.a.j) {
                t57Var.b(md6.M0(2131748151, null), z);
                t57Var.a(r57Var.a.j ? md6.M0(2131748152, null) : "", z);
            } else {
                t57Var.b(md6.M0(2131746413, null), z);
                t57Var.a(md6.M0(2131746412, null), z);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.a == 0) {
            pm.e0(this.f, new w57(this, (byte) 0));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        k();
        this.f0 = true;
        this.O = true;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        j();
        this.O = false;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z = View.MeasureSpec.getSize(i) > View.MeasureSpec.getSize(i2);
        k67 k67Var = this.g0;
        k67Var.w = z;
        this.d0 = 0;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0);
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(i, makeMeasureSpec);
        int i3 = this.d0;
        int measuredHeight = actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
        Rect rect = this.U;
        this.d0 = Math.max(i3, measuredHeight + rect.top + rect.bottom);
        ((ViewGroup.MarginLayoutParams) this.f.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        boolean z2 = k67Var.w;
        w91 w91Var = this.b;
        if (z2) {
            w91Var.getLayoutParams().height = -1;
            ((ViewGroup.MarginLayoutParams) w91Var.getLayoutParams()).topMargin = pm.M(8.0f);
            ((ViewGroup.MarginLayoutParams) w91Var.getLayoutParams()).bottomMargin = pm.M(8.0f);
            w91Var.getLayoutParams().width = (int) Math.min(View.MeasureSpec.getSize(i), Math.max(pm.M(340.0f), View.MeasureSpec.getSize(i) * 0.6f));
            actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams().height = -1;
        } else {
            ((ViewGroup.MarginLayoutParams) w91Var.getLayoutParams()).topMargin = 0;
            ((ViewGroup.MarginLayoutParams) w91Var.getLayoutParams()).bottomMargin = 0;
            w91Var.getLayoutParams().height = (View.MeasureSpec.getSize(i2) - pm.M(6.0f)) - this.d0;
            if (w91Var.getLayoutParams().height < View.MeasureSpec.getSize(i2) * 0.5f) {
                w91Var.getLayoutParams().height = (int) (View.MeasureSpec.getSize(i2) * 0.5f);
            }
            w91Var.getLayoutParams().width = -1;
            actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams().height = View.MeasureSpec.getSize(i2) - w91Var.getLayoutParams().height;
        }
        int size = (View.MeasureSpec.getSize(i2) + View.MeasureSpec.getSize(i)) << 16;
        if (this.e0 != size) {
            for (int i4 = 0; i4 < this.r.f.size(); i4++) {
                n57 n57Var = (n57) this.r.f.get(i4);
                n57Var.e2 = k67Var.w ? w91Var.getLayoutParams().width : View.MeasureSpec.getSize(i) - pm.M(16.0f);
                n57Var.S1 = false;
                n57Var.M1 = true;
                xs xsVar = this.n;
                if (xsVar != null) {
                    xsVar.f();
                }
            }
            this.O = true;
        }
        this.e0 = size;
        super.onMeasure(i, i2);
    }
}
