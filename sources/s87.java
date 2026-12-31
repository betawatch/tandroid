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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class s87 extends FrameLayout {
    public static final /* synthetic */ int h0 = 0;
    public final c8 H;
    public final x87 I;
    public final FrameLayout J;
    public final x87 K;
    public final x87 L;
    public final int M;
    public final f17 N;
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
    public final ca1 b;
    public boolean b0;
    public final f87 c;
    public boolean c0;
    public final lte d;
    public int d0;
    public final n87 e;
    public int e0;
    public final pv f;
    public boolean f0;
    public final /* synthetic */ y87 g0;
    public final p87 h;
    public final xs n;
    public b87 r;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout s;
    public final m87 w;
    public final m87 x;
    public final c8 y;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x06d8  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0706  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x06dd  */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6, types: [android.graphics.drawable.Drawable, java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8, types: [android.graphics.drawable.Drawable, java.lang.String, xve] */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7, types: [org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout] */
    /* JADX WARN: Type inference failed for: r12v8, types: [org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout] */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r2v58, types: [android.view.View, c8] */
    /* JADX WARN: Type inference failed for: r2v59, types: [android.view.View, c8] */
    /* JADX WARN: Type inference failed for: r2v64, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r2v65, types: [android.view.View, c8] */
    /* JADX WARN: Type inference failed for: r2v66, types: [android.view.View, c8] */
    /* JADX WARN: Type inference failed for: r2v73, types: [android.view.View, c8, m87] */
    /* JADX WARN: Type inference failed for: r2v74, types: [android.view.View, c8, m87] */
    /* JADX WARN: Type inference failed for: r35v0, types: [android.view.KeyEvent$Callback, android.view.View, android.view.ViewGroup, android.widget.FrameLayout, java.lang.Object, s87] */
    /* JADX WARN: Type inference failed for: r3v122, types: [org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout] */
    /* JADX WARN: Type inference failed for: r3v3, types: [android.view.View, android.view.ViewGroup, ca1, cqa] */
    /* JADX WARN: Type inference failed for: r3v6, types: [en0] */
    /* JADX WARN: Type inference failed for: r8v11, types: [android.view.View, org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout] */
    /* JADX WARN: Type inference failed for: r9v10, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public s87(y87 y87Var, Context context, int i) {
        super(r5);
        d87 d87Var;
        ViewOutlineProvider viewOutlineProvider;
        Context context2;
        s87 s87Var;
        boolean z;
        x87 x87Var;
        x87 x87Var2;
        s87 s87Var2;
        int i2;
        lte m;
        float f;
        Object obj;
        ?? r11;
        ?? r12;
        d87 d87Var2;
        boolean z2;
        ?? r112;
        Context context3 = context;
        this.g0 = y87Var;
        byte b = 1;
        this.O = true;
        this.P = -1;
        this.Q = -1;
        final byte b2 = 0;
        this.R = false;
        this.U = new Rect();
        this.b0 = false;
        this.f0 = true;
        this.N = new f17((Object) context3, (byte) 28);
        this.a = i;
        setOnTouchListener(new d7(this, (byte) 10));
        byte b3 = 6;
        ?? ca1Var = new ca1(b3, context3, this);
        this.b = ca1Var;
        u87 u87Var = y87Var.J;
        boolean z3 = y87Var.b;
        d87 d87Var3 = y87Var.d;
        Drawable m2 = ((uu1) u87Var).m();
        if (((uu1) u87Var).f == null) {
            int i3 = ave.a;
        }
        ca1Var.O(m2);
        ca1Var.setOccupyStatusBar(false);
        ca1Var.setOutlineProvider(new wm0(this, (byte) 7));
        ca1Var.setClipToOutline(true);
        ca1Var.setElevation(pm.M(4.0f));
        f87 f87Var = new f87(context3, u87Var);
        this.c = f87Var;
        bwe.h(ave.m8, u87Var, f87Var);
        n87 n87Var = new n87(this);
        this.e = n87Var;
        n87Var.D = new ds1(this, b);
        pv pvVar = new pv(this, context3, u87Var, (byte) 29);
        this.f = pvVar;
        p87 p87Var = new p87(this, pvVar, u87Var);
        this.h = p87Var;
        pvVar.setItemAnimator(p87Var);
        pvVar.setOnScrollListener(new q87(this, b2));
        byte b4 = 2;
        pvVar.setOnItemClickListener(new qf1(this, b4));
        xs xsVar = new xs(this, b3);
        this.n = xsVar;
        pvVar.setAdapter(xsVar);
        pvVar.setPadding(0, pm.M(4.0f), 0, pm.M(4.0f));
        qv qvVar = new qv(this, b4);
        qvVar.O = new rv(this, (byte) 13);
        pvVar.setClipToPadding(false);
        pvVar.setLayoutManager(qvVar);
        pvVar.i(new di3((byte) 9));
        ca1Var.addView(pvVar);
        addView(ca1Var, g2i.d(-1, 400.0f, 0, 8.0f, 0.0f, 8.0f, 0.0f));
        ca1Var.addView(f87Var, g2i.c(-2.0f, -1));
        ?? actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert2, 1, u87Var, getContext());
        this.s = actionBarPopupWindow$ActionBarPopupWindowLayout;
        actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().setOnForegroundOpenFinished(new k87(this, (byte) 1));
        cn0 c = y87Var.K.c(actionBarPopupWindow$ActionBarPopupWindowLayout, null, false);
        c.q(u3h.k(u87Var));
        c.r(pm.M(8.0f));
        c.V.e = true;
        c.s(pm.M(12.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(c);
        addView(actionBarPopupWindow$ActionBarPopupWindowLayout, g2i.c(-2.0f, -2));
        if (i == 0) {
            b87 b87Var = d87Var3.a;
            boolean z4 = d87Var3.s;
            if (b87Var != null) {
                if (!b87Var.j || d87Var3.i) {
                    f = 48.0f;
                    obj = actionBarPopupWindow$ActionBarPopupWindowLayout;
                    r11 = 0;
                    d87Var = d87Var3;
                } else {
                    LinearLayout j = dd8.j(context3, 1);
                    if (z3) {
                        d87Var2 = d87Var3;
                        z2 = true;
                        r112 = 0;
                    } else {
                        d87Var2 = d87Var3;
                        r112 = 0;
                        c8 c8Var = new c8(0, y87Var.J, context3, true, false);
                        c8Var.k(rf6.M0(2131753710, null), R.drawable.msg_arrow_back, null);
                        c8Var.setOnClickListener(new View.OnClickListener(this) { // from class: g87
                            public final /* synthetic */ s87 b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                int i4;
                                fac facVar;
                                mfc mfcVar;
                                fac facVar2;
                                mfc mfcVar2;
                                fac facVar3;
                                fac facVar4;
                                byte b5 = b2;
                                s87 s87Var3 = this.b;
                                switch (b5) {
                                    case 0:
                                        s87Var3.g0.d.d = null;
                                        s87Var3.e.e(false);
                                        s87Var3.g(false, false);
                                        s87Var3.s.getSwipeBack().b(true);
                                        break;
                                    case 1:
                                        n87 n87Var2 = s87Var3.e;
                                        y87 y87Var2 = s87Var3.g0;
                                        if (s87Var3.a(null) != null) {
                                            if (n87Var2.v - n87Var2.u <= gg7.w1(y87Var2.x).r4.f2.f()) {
                                                hte hteVar = n87Var2.W;
                                                z77 a = s87Var3.a(hteVar != null ? ((hc2) hteVar).getMessageObject() : null);
                                                d87 d87Var4 = y87Var2.d;
                                                int i5 = n87Var2.u;
                                                d87Var4.e = i5;
                                                int i6 = n87Var2.v;
                                                d87Var4.f = i6;
                                                d87Var4.d = nu1.b(i5, i6, a);
                                                y87Var2.b();
                                                y87Var2.a(true);
                                                break;
                                            } else {
                                                s87Var3.f();
                                                break;
                                            }
                                        }
                                        break;
                                    case 2:
                                        n87 n87Var3 = s87Var3.e;
                                        y87 y87Var3 = s87Var3.g0;
                                        d87 d87Var5 = y87Var3.d;
                                        int i7 = y87Var3.x;
                                        boolean z5 = y87Var3.b;
                                        if (d87Var5.d != null && !z5) {
                                            d87Var5.d = null;
                                            n87Var3.e(false);
                                            s87Var3.g(false, true);
                                            s87Var3.l(true);
                                            break;
                                        } else if (n87Var3.v - n87Var3.u <= gg7.w1(i7).r4.f2.f()) {
                                            z77 a2 = s87Var3.a(null);
                                            if (a2 != null) {
                                                if (!n87Var3.w()) {
                                                    d87Var5.e = 0;
                                                    int min = Math.min(gg7.w1(i7).r4.f2.f(), nu1.d(a2));
                                                    d87Var5.f = min;
                                                    d87Var5.d = nu1.b(d87Var5.e, min, a2);
                                                    View b6 = s87Var3.b();
                                                    if (b6 instanceof hc2) {
                                                        n87Var3.a0((hc2) b6, d87Var5.e, d87Var5.f);
                                                    }
                                                    if (!z5) {
                                                        s87Var3.s.getSwipeBack().e(s87Var3.M);
                                                    }
                                                    s87Var3.g(true, true);
                                                    break;
                                                } else {
                                                    d87Var5.e = n87Var3.u;
                                                    d87Var5.f = n87Var3.v;
                                                    hte hteVar2 = n87Var3.W;
                                                    d87Var5.d = nu1.b(d87Var5.e, d87Var5.f, s87Var3.a(hteVar2 != null ? ((hc2) hteVar2).getMessageObject() : null));
                                                    y87Var3.b();
                                                    y87Var3.a(true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            s87Var3.f();
                                            break;
                                        }
                                        break;
                                    case 3:
                                        s87Var3.g0.c(false);
                                        break;
                                    case 4:
                                        s87Var3.g0.c(false);
                                        break;
                                    case 5:
                                        s87Var3.g0.a(true);
                                        break;
                                    case 6:
                                        y87 y87Var4 = s87Var3.g0;
                                        if (!y87Var4.b) {
                                            qs1 qs1Var = (qs1) y87Var4;
                                            qs1Var.a(true);
                                            wu1 wu1Var = qs1Var.L;
                                            wu1Var.K5 = null;
                                            wu1Var.I5 = null;
                                            wu1Var.C5.f(null, null, wu1Var.q6, null);
                                            wu1Var.L6();
                                            break;
                                        } else {
                                            qs1 qs1Var2 = (qs1) y87Var4;
                                            qs1Var2.a(true);
                                            wu1 wu1Var2 = qs1Var2.L;
                                            wu1Var2.I5 = null;
                                            wu1Var2.uc(wu1Var2.K5);
                                            break;
                                        }
                                    case 7:
                                        s87Var3.g0.c(true);
                                        break;
                                    case 8:
                                        s87Var3.g0.a(true);
                                        break;
                                    case 9:
                                        qs1 qs1Var3 = (qs1) s87Var3.g0;
                                        qs1Var3.a(true);
                                        wu1 wu1Var3 = qs1Var3.L;
                                        wu1Var3.C5.d(null, wu1Var3.q6);
                                        wu1Var3.L6();
                                        break;
                                    case 10:
                                        s87Var3.g0.a(true);
                                        break;
                                    case 11:
                                        qs1 qs1Var4 = (qs1) s87Var3.g0;
                                        qs1Var4.a(true);
                                        wu1 wu1Var4 = qs1Var4.L;
                                        wu1Var4.d6 = null;
                                        xr1 xr1Var = wu1Var4.e0;
                                        if (xr1Var != null) {
                                            xr1Var.P3 = null;
                                            xr1Var.Q3 = false;
                                        }
                                        d87 d87Var6 = wu1Var4.C5;
                                        if (d87Var6 != null) {
                                            i4 = ((e) wu1Var4).currentAccount;
                                            z77 z77Var = wu1Var4.K5;
                                            d87Var6.e(i4, null, null, z77Var == wu1Var4.q4 ? null : z77Var, wu1Var4.I5, wu1Var4.M5);
                                        }
                                        wu1Var4.L6();
                                        break;
                                    case 12:
                                        d87 d87Var7 = s87Var3.g0.d;
                                        if (d87Var7.o) {
                                            boolean z6 = !d87Var7.q;
                                            d87Var7.q = z6;
                                            s87Var3.K.a(z6, true);
                                            s87Var3.L.a(d87Var7.q, true);
                                            if (s87Var3.r.e.size() > 0 && (facVar2 = ((z77) s87Var3.r.e.get(0)).k) != null && (mfcVar2 = facVar2.media) != null) {
                                                boolean z7 = d87Var7.q;
                                                mfcVar2.force_small_media = z7;
                                                mfcVar2.force_large_media = !z7;
                                            }
                                            if (s87Var3.r.f.size() > 0 && (facVar = ((z77) s87Var3.r.f.get(0)).k) != null && (mfcVar = facVar.media) != null) {
                                                boolean z8 = d87Var7.q;
                                                mfcVar.force_small_media = z8;
                                                mfcVar.force_large_media = !z8;
                                            }
                                            s87Var3.i();
                                            s87Var3.b0 = true;
                                            break;
                                        }
                                        break;
                                    default:
                                        d87 d87Var8 = s87Var3.g0.d;
                                        boolean z9 = d87Var8.r;
                                        d87Var8.r = !z9;
                                        s87Var3.I.a(z9, true);
                                        if (s87Var3.r.e.size() > 0 && (facVar4 = ((z77) s87Var3.r.e.get(0)).k) != null) {
                                            facVar4.invert_media = d87Var8.r;
                                        }
                                        if (s87Var3.r.f.size() > 0 && (facVar3 = ((z77) s87Var3.r.f.get(0)).k) != null) {
                                            facVar3.invert_media = d87Var8.r;
                                        }
                                        s87Var3.i();
                                        s87Var3.b0 = true;
                                        break;
                                }
                            }
                        });
                        j.addView(c8Var, g2i.o(-1, 48));
                        l8 l8Var = new l8(context3, u87Var);
                        bwe.i(l8Var, bwe.K(0.06f, ave.y8), u87Var);
                        l8Var.setTag(R.id.fit_width_tag, 1);
                        j.addView(l8Var, g2i.o(-1, 8));
                        c8 c8Var2 = new c8(0, y87Var.J, context3, false, true);
                        c8Var2.k(rf6.M0(2131745961, null), R.drawable.menu_quote_specific, null);
                        z2 = true;
                        final boolean z5 = true ? 1 : 0;
                        c8Var2.setOnClickListener(new View.OnClickListener(this) { // from class: g87
                            public final /* synthetic */ s87 b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                int i4;
                                fac facVar;
                                mfc mfcVar;
                                fac facVar2;
                                mfc mfcVar2;
                                fac facVar3;
                                fac facVar4;
                                byte b5 = z5;
                                s87 s87Var3 = this.b;
                                switch (b5) {
                                    case 0:
                                        s87Var3.g0.d.d = null;
                                        s87Var3.e.e(false);
                                        s87Var3.g(false, false);
                                        s87Var3.s.getSwipeBack().b(true);
                                        break;
                                    case 1:
                                        n87 n87Var2 = s87Var3.e;
                                        y87 y87Var2 = s87Var3.g0;
                                        if (s87Var3.a(null) != null) {
                                            if (n87Var2.v - n87Var2.u <= gg7.w1(y87Var2.x).r4.f2.f()) {
                                                hte hteVar = n87Var2.W;
                                                z77 a = s87Var3.a(hteVar != null ? ((hc2) hteVar).getMessageObject() : null);
                                                d87 d87Var4 = y87Var2.d;
                                                int i5 = n87Var2.u;
                                                d87Var4.e = i5;
                                                int i6 = n87Var2.v;
                                                d87Var4.f = i6;
                                                d87Var4.d = nu1.b(i5, i6, a);
                                                y87Var2.b();
                                                y87Var2.a(true);
                                                break;
                                            } else {
                                                s87Var3.f();
                                                break;
                                            }
                                        }
                                        break;
                                    case 2:
                                        n87 n87Var3 = s87Var3.e;
                                        y87 y87Var3 = s87Var3.g0;
                                        d87 d87Var5 = y87Var3.d;
                                        int i7 = y87Var3.x;
                                        boolean z52 = y87Var3.b;
                                        if (d87Var5.d != null && !z52) {
                                            d87Var5.d = null;
                                            n87Var3.e(false);
                                            s87Var3.g(false, true);
                                            s87Var3.l(true);
                                            break;
                                        } else if (n87Var3.v - n87Var3.u <= gg7.w1(i7).r4.f2.f()) {
                                            z77 a2 = s87Var3.a(null);
                                            if (a2 != null) {
                                                if (!n87Var3.w()) {
                                                    d87Var5.e = 0;
                                                    int min = Math.min(gg7.w1(i7).r4.f2.f(), nu1.d(a2));
                                                    d87Var5.f = min;
                                                    d87Var5.d = nu1.b(d87Var5.e, min, a2);
                                                    View b6 = s87Var3.b();
                                                    if (b6 instanceof hc2) {
                                                        n87Var3.a0((hc2) b6, d87Var5.e, d87Var5.f);
                                                    }
                                                    if (!z52) {
                                                        s87Var3.s.getSwipeBack().e(s87Var3.M);
                                                    }
                                                    s87Var3.g(true, true);
                                                    break;
                                                } else {
                                                    d87Var5.e = n87Var3.u;
                                                    d87Var5.f = n87Var3.v;
                                                    hte hteVar2 = n87Var3.W;
                                                    d87Var5.d = nu1.b(d87Var5.e, d87Var5.f, s87Var3.a(hteVar2 != null ? ((hc2) hteVar2).getMessageObject() : null));
                                                    y87Var3.b();
                                                    y87Var3.a(true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            s87Var3.f();
                                            break;
                                        }
                                        break;
                                    case 3:
                                        s87Var3.g0.c(false);
                                        break;
                                    case 4:
                                        s87Var3.g0.c(false);
                                        break;
                                    case 5:
                                        s87Var3.g0.a(true);
                                        break;
                                    case 6:
                                        y87 y87Var4 = s87Var3.g0;
                                        if (!y87Var4.b) {
                                            qs1 qs1Var = (qs1) y87Var4;
                                            qs1Var.a(true);
                                            wu1 wu1Var = qs1Var.L;
                                            wu1Var.K5 = null;
                                            wu1Var.I5 = null;
                                            wu1Var.C5.f(null, null, wu1Var.q6, null);
                                            wu1Var.L6();
                                            break;
                                        } else {
                                            qs1 qs1Var2 = (qs1) y87Var4;
                                            qs1Var2.a(true);
                                            wu1 wu1Var2 = qs1Var2.L;
                                            wu1Var2.I5 = null;
                                            wu1Var2.uc(wu1Var2.K5);
                                            break;
                                        }
                                    case 7:
                                        s87Var3.g0.c(true);
                                        break;
                                    case 8:
                                        s87Var3.g0.a(true);
                                        break;
                                    case 9:
                                        qs1 qs1Var3 = (qs1) s87Var3.g0;
                                        qs1Var3.a(true);
                                        wu1 wu1Var3 = qs1Var3.L;
                                        wu1Var3.C5.d(null, wu1Var3.q6);
                                        wu1Var3.L6();
                                        break;
                                    case 10:
                                        s87Var3.g0.a(true);
                                        break;
                                    case 11:
                                        qs1 qs1Var4 = (qs1) s87Var3.g0;
                                        qs1Var4.a(true);
                                        wu1 wu1Var4 = qs1Var4.L;
                                        wu1Var4.d6 = null;
                                        xr1 xr1Var = wu1Var4.e0;
                                        if (xr1Var != null) {
                                            xr1Var.P3 = null;
                                            xr1Var.Q3 = false;
                                        }
                                        d87 d87Var6 = wu1Var4.C5;
                                        if (d87Var6 != null) {
                                            i4 = ((e) wu1Var4).currentAccount;
                                            z77 z77Var = wu1Var4.K5;
                                            d87Var6.e(i4, null, null, z77Var == wu1Var4.q4 ? null : z77Var, wu1Var4.I5, wu1Var4.M5);
                                        }
                                        wu1Var4.L6();
                                        break;
                                    case 12:
                                        d87 d87Var7 = s87Var3.g0.d;
                                        if (d87Var7.o) {
                                            boolean z6 = !d87Var7.q;
                                            d87Var7.q = z6;
                                            s87Var3.K.a(z6, true);
                                            s87Var3.L.a(d87Var7.q, true);
                                            if (s87Var3.r.e.size() > 0 && (facVar2 = ((z77) s87Var3.r.e.get(0)).k) != null && (mfcVar2 = facVar2.media) != null) {
                                                boolean z7 = d87Var7.q;
                                                mfcVar2.force_small_media = z7;
                                                mfcVar2.force_large_media = !z7;
                                            }
                                            if (s87Var3.r.f.size() > 0 && (facVar = ((z77) s87Var3.r.f.get(0)).k) != null && (mfcVar = facVar.media) != null) {
                                                boolean z8 = d87Var7.q;
                                                mfcVar.force_small_media = z8;
                                                mfcVar.force_large_media = !z8;
                                            }
                                            s87Var3.i();
                                            s87Var3.b0 = true;
                                            break;
                                        }
                                        break;
                                    default:
                                        d87 d87Var8 = s87Var3.g0.d;
                                        boolean z9 = d87Var8.r;
                                        d87Var8.r = !z9;
                                        s87Var3.I.a(z9, true);
                                        if (s87Var3.r.e.size() > 0 && (facVar4 = ((z77) s87Var3.r.e.get(0)).k) != null) {
                                            facVar4.invert_media = d87Var8.r;
                                        }
                                        if (s87Var3.r.f.size() > 0 && (facVar3 = ((z77) s87Var3.r.f.get(0)).k) != null) {
                                            facVar3.invert_media = d87Var8.r;
                                        }
                                        s87Var3.i();
                                        s87Var3.b0 = true;
                                        break;
                                }
                            }
                        });
                        j.addView(c8Var2, g2i.o(-1, 48));
                    }
                    this.M = actionBarPopupWindow$ActionBarPopupWindowLayout.b(j);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().setStickToRight(z2);
                    ?? frameLayout = new FrameLayout(context3);
                    ?? m87Var = new m87(context, 1, true, false, y87Var.J, (byte) 0);
                    this.w = m87Var;
                    m87Var.k(rf6.M0(z3 ? 2131745961 : 2131745176, r112), R.drawable.menu_select_quote, r112);
                    ?? m87Var2 = new m87(context, 1, true, false, y87Var.J, (byte) 1);
                    context3 = context;
                    this.x = m87Var2;
                    m87Var2.k(rf6.M0(2131751995, r112), R.drawable.menu_quote_delete, r112);
                    int i4 = ave.C5;
                    rq9 W = ave.W(ave.u0(i4, u87Var), 6, 0);
                    xve M = bwe.M(i4);
                    frameLayout.setBackground(W);
                    bwe.j(frameLayout, W, r112, M, u87Var);
                    final byte b5 = 2;
                    frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: g87
                        public final /* synthetic */ s87 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i42;
                            fac facVar;
                            mfc mfcVar;
                            fac facVar2;
                            mfc mfcVar2;
                            fac facVar3;
                            fac facVar4;
                            byte b52 = b5;
                            s87 s87Var3 = this.b;
                            switch (b52) {
                                case 0:
                                    s87Var3.g0.d.d = null;
                                    s87Var3.e.e(false);
                                    s87Var3.g(false, false);
                                    s87Var3.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    n87 n87Var2 = s87Var3.e;
                                    y87 y87Var2 = s87Var3.g0;
                                    if (s87Var3.a(null) != null) {
                                        if (n87Var2.v - n87Var2.u <= gg7.w1(y87Var2.x).r4.f2.f()) {
                                            hte hteVar = n87Var2.W;
                                            z77 a = s87Var3.a(hteVar != null ? ((hc2) hteVar).getMessageObject() : null);
                                            d87 d87Var4 = y87Var2.d;
                                            int i5 = n87Var2.u;
                                            d87Var4.e = i5;
                                            int i6 = n87Var2.v;
                                            d87Var4.f = i6;
                                            d87Var4.d = nu1.b(i5, i6, a);
                                            y87Var2.b();
                                            y87Var2.a(true);
                                            break;
                                        } else {
                                            s87Var3.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    n87 n87Var3 = s87Var3.e;
                                    y87 y87Var3 = s87Var3.g0;
                                    d87 d87Var5 = y87Var3.d;
                                    int i7 = y87Var3.x;
                                    boolean z52 = y87Var3.b;
                                    if (d87Var5.d != null && !z52) {
                                        d87Var5.d = null;
                                        n87Var3.e(false);
                                        s87Var3.g(false, true);
                                        s87Var3.l(true);
                                        break;
                                    } else if (n87Var3.v - n87Var3.u <= gg7.w1(i7).r4.f2.f()) {
                                        z77 a2 = s87Var3.a(null);
                                        if (a2 != null) {
                                            if (!n87Var3.w()) {
                                                d87Var5.e = 0;
                                                int min = Math.min(gg7.w1(i7).r4.f2.f(), nu1.d(a2));
                                                d87Var5.f = min;
                                                d87Var5.d = nu1.b(d87Var5.e, min, a2);
                                                View b6 = s87Var3.b();
                                                if (b6 instanceof hc2) {
                                                    n87Var3.a0((hc2) b6, d87Var5.e, d87Var5.f);
                                                }
                                                if (!z52) {
                                                    s87Var3.s.getSwipeBack().e(s87Var3.M);
                                                }
                                                s87Var3.g(true, true);
                                                break;
                                            } else {
                                                d87Var5.e = n87Var3.u;
                                                d87Var5.f = n87Var3.v;
                                                hte hteVar2 = n87Var3.W;
                                                d87Var5.d = nu1.b(d87Var5.e, d87Var5.f, s87Var3.a(hteVar2 != null ? ((hc2) hteVar2).getMessageObject() : null));
                                                y87Var3.b();
                                                y87Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        s87Var3.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    s87Var3.g0.c(false);
                                    break;
                                case 4:
                                    s87Var3.g0.c(false);
                                    break;
                                case 5:
                                    s87Var3.g0.a(true);
                                    break;
                                case 6:
                                    y87 y87Var4 = s87Var3.g0;
                                    if (!y87Var4.b) {
                                        qs1 qs1Var = (qs1) y87Var4;
                                        qs1Var.a(true);
                                        wu1 wu1Var = qs1Var.L;
                                        wu1Var.K5 = null;
                                        wu1Var.I5 = null;
                                        wu1Var.C5.f(null, null, wu1Var.q6, null);
                                        wu1Var.L6();
                                        break;
                                    } else {
                                        qs1 qs1Var2 = (qs1) y87Var4;
                                        qs1Var2.a(true);
                                        wu1 wu1Var2 = qs1Var2.L;
                                        wu1Var2.I5 = null;
                                        wu1Var2.uc(wu1Var2.K5);
                                        break;
                                    }
                                case 7:
                                    s87Var3.g0.c(true);
                                    break;
                                case 8:
                                    s87Var3.g0.a(true);
                                    break;
                                case 9:
                                    qs1 qs1Var3 = (qs1) s87Var3.g0;
                                    qs1Var3.a(true);
                                    wu1 wu1Var3 = qs1Var3.L;
                                    wu1Var3.C5.d(null, wu1Var3.q6);
                                    wu1Var3.L6();
                                    break;
                                case 10:
                                    s87Var3.g0.a(true);
                                    break;
                                case 11:
                                    qs1 qs1Var4 = (qs1) s87Var3.g0;
                                    qs1Var4.a(true);
                                    wu1 wu1Var4 = qs1Var4.L;
                                    wu1Var4.d6 = null;
                                    xr1 xr1Var = wu1Var4.e0;
                                    if (xr1Var != null) {
                                        xr1Var.P3 = null;
                                        xr1Var.Q3 = false;
                                    }
                                    d87 d87Var6 = wu1Var4.C5;
                                    if (d87Var6 != null) {
                                        i42 = ((e) wu1Var4).currentAccount;
                                        z77 z77Var = wu1Var4.K5;
                                        d87Var6.e(i42, null, null, z77Var == wu1Var4.q4 ? null : z77Var, wu1Var4.I5, wu1Var4.M5);
                                    }
                                    wu1Var4.L6();
                                    break;
                                case 12:
                                    d87 d87Var7 = s87Var3.g0.d;
                                    if (d87Var7.o) {
                                        boolean z6 = !d87Var7.q;
                                        d87Var7.q = z6;
                                        s87Var3.K.a(z6, true);
                                        s87Var3.L.a(d87Var7.q, true);
                                        if (s87Var3.r.e.size() > 0 && (facVar2 = ((z77) s87Var3.r.e.get(0)).k) != null && (mfcVar2 = facVar2.media) != null) {
                                            boolean z7 = d87Var7.q;
                                            mfcVar2.force_small_media = z7;
                                            mfcVar2.force_large_media = !z7;
                                        }
                                        if (s87Var3.r.f.size() > 0 && (facVar = ((z77) s87Var3.r.f.get(0)).k) != null && (mfcVar = facVar.media) != null) {
                                            boolean z8 = d87Var7.q;
                                            mfcVar.force_small_media = z8;
                                            mfcVar.force_large_media = !z8;
                                        }
                                        s87Var3.i();
                                        s87Var3.b0 = true;
                                        break;
                                    }
                                    break;
                                default:
                                    d87 d87Var8 = s87Var3.g0.d;
                                    boolean z9 = d87Var8.r;
                                    d87Var8.r = !z9;
                                    s87Var3.I.a(z9, true);
                                    if (s87Var3.r.e.size() > 0 && (facVar4 = ((z77) s87Var3.r.e.get(0)).k) != null) {
                                        facVar4.invert_media = d87Var8.r;
                                    }
                                    if (s87Var3.r.f.size() > 0 && (facVar3 = ((z77) s87Var3.r.f.get(0)).k) != null) {
                                        facVar3.invert_media = d87Var8.r;
                                    }
                                    s87Var3.i();
                                    s87Var3.b0 = true;
                                    break;
                            }
                        }
                    });
                    f = 48.0f;
                    frameLayout.addView(m87Var, g2i.c(48.0f, -1));
                    frameLayout.addView(m87Var2, g2i.c(48.0f, -1));
                    ?? r3 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                    r3.a(frameLayout, g2i.o(-1, 48));
                    d87Var = d87Var2;
                    obj = r3;
                    r11 = r112;
                }
                if (d87Var.t || z4 || d87Var.u) {
                    r12 = obj;
                } else {
                    ?? frameLayout2 = new FrameLayout(context3);
                    ?? r122 = obj;
                    ?? c8Var3 = new c8(1, y87Var.J, context3, false, false);
                    this.y = c8Var3;
                    c8Var3.k(rf6.M0(2131745782, r11), R.drawable.msg_forward_replace, r11);
                    final byte b6 = 3;
                    c8Var3.setOnClickListener(new View.OnClickListener(this) { // from class: g87
                        public final /* synthetic */ s87 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i42;
                            fac facVar;
                            mfc mfcVar;
                            fac facVar2;
                            mfc mfcVar2;
                            fac facVar3;
                            fac facVar4;
                            byte b52 = b6;
                            s87 s87Var3 = this.b;
                            switch (b52) {
                                case 0:
                                    s87Var3.g0.d.d = null;
                                    s87Var3.e.e(false);
                                    s87Var3.g(false, false);
                                    s87Var3.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    n87 n87Var2 = s87Var3.e;
                                    y87 y87Var2 = s87Var3.g0;
                                    if (s87Var3.a(null) != null) {
                                        if (n87Var2.v - n87Var2.u <= gg7.w1(y87Var2.x).r4.f2.f()) {
                                            hte hteVar = n87Var2.W;
                                            z77 a = s87Var3.a(hteVar != null ? ((hc2) hteVar).getMessageObject() : null);
                                            d87 d87Var4 = y87Var2.d;
                                            int i5 = n87Var2.u;
                                            d87Var4.e = i5;
                                            int i6 = n87Var2.v;
                                            d87Var4.f = i6;
                                            d87Var4.d = nu1.b(i5, i6, a);
                                            y87Var2.b();
                                            y87Var2.a(true);
                                            break;
                                        } else {
                                            s87Var3.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    n87 n87Var3 = s87Var3.e;
                                    y87 y87Var3 = s87Var3.g0;
                                    d87 d87Var5 = y87Var3.d;
                                    int i7 = y87Var3.x;
                                    boolean z52 = y87Var3.b;
                                    if (d87Var5.d != null && !z52) {
                                        d87Var5.d = null;
                                        n87Var3.e(false);
                                        s87Var3.g(false, true);
                                        s87Var3.l(true);
                                        break;
                                    } else if (n87Var3.v - n87Var3.u <= gg7.w1(i7).r4.f2.f()) {
                                        z77 a2 = s87Var3.a(null);
                                        if (a2 != null) {
                                            if (!n87Var3.w()) {
                                                d87Var5.e = 0;
                                                int min = Math.min(gg7.w1(i7).r4.f2.f(), nu1.d(a2));
                                                d87Var5.f = min;
                                                d87Var5.d = nu1.b(d87Var5.e, min, a2);
                                                View b62 = s87Var3.b();
                                                if (b62 instanceof hc2) {
                                                    n87Var3.a0((hc2) b62, d87Var5.e, d87Var5.f);
                                                }
                                                if (!z52) {
                                                    s87Var3.s.getSwipeBack().e(s87Var3.M);
                                                }
                                                s87Var3.g(true, true);
                                                break;
                                            } else {
                                                d87Var5.e = n87Var3.u;
                                                d87Var5.f = n87Var3.v;
                                                hte hteVar2 = n87Var3.W;
                                                d87Var5.d = nu1.b(d87Var5.e, d87Var5.f, s87Var3.a(hteVar2 != null ? ((hc2) hteVar2).getMessageObject() : null));
                                                y87Var3.b();
                                                y87Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        s87Var3.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    s87Var3.g0.c(false);
                                    break;
                                case 4:
                                    s87Var3.g0.c(false);
                                    break;
                                case 5:
                                    s87Var3.g0.a(true);
                                    break;
                                case 6:
                                    y87 y87Var4 = s87Var3.g0;
                                    if (!y87Var4.b) {
                                        qs1 qs1Var = (qs1) y87Var4;
                                        qs1Var.a(true);
                                        wu1 wu1Var = qs1Var.L;
                                        wu1Var.K5 = null;
                                        wu1Var.I5 = null;
                                        wu1Var.C5.f(null, null, wu1Var.q6, null);
                                        wu1Var.L6();
                                        break;
                                    } else {
                                        qs1 qs1Var2 = (qs1) y87Var4;
                                        qs1Var2.a(true);
                                        wu1 wu1Var2 = qs1Var2.L;
                                        wu1Var2.I5 = null;
                                        wu1Var2.uc(wu1Var2.K5);
                                        break;
                                    }
                                case 7:
                                    s87Var3.g0.c(true);
                                    break;
                                case 8:
                                    s87Var3.g0.a(true);
                                    break;
                                case 9:
                                    qs1 qs1Var3 = (qs1) s87Var3.g0;
                                    qs1Var3.a(true);
                                    wu1 wu1Var3 = qs1Var3.L;
                                    wu1Var3.C5.d(null, wu1Var3.q6);
                                    wu1Var3.L6();
                                    break;
                                case 10:
                                    s87Var3.g0.a(true);
                                    break;
                                case 11:
                                    qs1 qs1Var4 = (qs1) s87Var3.g0;
                                    qs1Var4.a(true);
                                    wu1 wu1Var4 = qs1Var4.L;
                                    wu1Var4.d6 = null;
                                    xr1 xr1Var = wu1Var4.e0;
                                    if (xr1Var != null) {
                                        xr1Var.P3 = null;
                                        xr1Var.Q3 = false;
                                    }
                                    d87 d87Var6 = wu1Var4.C5;
                                    if (d87Var6 != null) {
                                        i42 = ((e) wu1Var4).currentAccount;
                                        z77 z77Var = wu1Var4.K5;
                                        d87Var6.e(i42, null, null, z77Var == wu1Var4.q4 ? null : z77Var, wu1Var4.I5, wu1Var4.M5);
                                    }
                                    wu1Var4.L6();
                                    break;
                                case 12:
                                    d87 d87Var7 = s87Var3.g0.d;
                                    if (d87Var7.o) {
                                        boolean z6 = !d87Var7.q;
                                        d87Var7.q = z6;
                                        s87Var3.K.a(z6, true);
                                        s87Var3.L.a(d87Var7.q, true);
                                        if (s87Var3.r.e.size() > 0 && (facVar2 = ((z77) s87Var3.r.e.get(0)).k) != null && (mfcVar2 = facVar2.media) != null) {
                                            boolean z7 = d87Var7.q;
                                            mfcVar2.force_small_media = z7;
                                            mfcVar2.force_large_media = !z7;
                                        }
                                        if (s87Var3.r.f.size() > 0 && (facVar = ((z77) s87Var3.r.f.get(0)).k) != null && (mfcVar = facVar.media) != null) {
                                            boolean z8 = d87Var7.q;
                                            mfcVar.force_small_media = z8;
                                            mfcVar.force_large_media = !z8;
                                        }
                                        s87Var3.i();
                                        s87Var3.b0 = true;
                                        break;
                                    }
                                    break;
                                default:
                                    d87 d87Var8 = s87Var3.g0.d;
                                    boolean z9 = d87Var8.r;
                                    d87Var8.r = !z9;
                                    s87Var3.I.a(z9, true);
                                    if (s87Var3.r.e.size() > 0 && (facVar4 = ((z77) s87Var3.r.e.get(0)).k) != null) {
                                        facVar4.invert_media = d87Var8.r;
                                    }
                                    if (s87Var3.r.f.size() > 0 && (facVar3 = ((z77) s87Var3.r.f.get(0)).k) != null) {
                                        facVar3.invert_media = d87Var8.r;
                                    }
                                    s87Var3.i();
                                    s87Var3.b0 = true;
                                    break;
                            }
                        }
                    });
                    context3 = context;
                    ?? c8Var4 = new c8(1, y87Var.J, context3, false, false);
                    this.H = c8Var4;
                    c8Var4.k(rf6.M0(2131745959, r11), R.drawable.msg_forward_replace, r11);
                    final byte b7 = 4;
                    c8Var4.setOnClickListener(new View.OnClickListener(this) { // from class: g87
                        public final /* synthetic */ s87 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i42;
                            fac facVar;
                            mfc mfcVar;
                            fac facVar2;
                            mfc mfcVar2;
                            fac facVar3;
                            fac facVar4;
                            byte b52 = b7;
                            s87 s87Var3 = this.b;
                            switch (b52) {
                                case 0:
                                    s87Var3.g0.d.d = null;
                                    s87Var3.e.e(false);
                                    s87Var3.g(false, false);
                                    s87Var3.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    n87 n87Var2 = s87Var3.e;
                                    y87 y87Var2 = s87Var3.g0;
                                    if (s87Var3.a(null) != null) {
                                        if (n87Var2.v - n87Var2.u <= gg7.w1(y87Var2.x).r4.f2.f()) {
                                            hte hteVar = n87Var2.W;
                                            z77 a = s87Var3.a(hteVar != null ? ((hc2) hteVar).getMessageObject() : null);
                                            d87 d87Var4 = y87Var2.d;
                                            int i5 = n87Var2.u;
                                            d87Var4.e = i5;
                                            int i6 = n87Var2.v;
                                            d87Var4.f = i6;
                                            d87Var4.d = nu1.b(i5, i6, a);
                                            y87Var2.b();
                                            y87Var2.a(true);
                                            break;
                                        } else {
                                            s87Var3.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    n87 n87Var3 = s87Var3.e;
                                    y87 y87Var3 = s87Var3.g0;
                                    d87 d87Var5 = y87Var3.d;
                                    int i7 = y87Var3.x;
                                    boolean z52 = y87Var3.b;
                                    if (d87Var5.d != null && !z52) {
                                        d87Var5.d = null;
                                        n87Var3.e(false);
                                        s87Var3.g(false, true);
                                        s87Var3.l(true);
                                        break;
                                    } else if (n87Var3.v - n87Var3.u <= gg7.w1(i7).r4.f2.f()) {
                                        z77 a2 = s87Var3.a(null);
                                        if (a2 != null) {
                                            if (!n87Var3.w()) {
                                                d87Var5.e = 0;
                                                int min = Math.min(gg7.w1(i7).r4.f2.f(), nu1.d(a2));
                                                d87Var5.f = min;
                                                d87Var5.d = nu1.b(d87Var5.e, min, a2);
                                                View b62 = s87Var3.b();
                                                if (b62 instanceof hc2) {
                                                    n87Var3.a0((hc2) b62, d87Var5.e, d87Var5.f);
                                                }
                                                if (!z52) {
                                                    s87Var3.s.getSwipeBack().e(s87Var3.M);
                                                }
                                                s87Var3.g(true, true);
                                                break;
                                            } else {
                                                d87Var5.e = n87Var3.u;
                                                d87Var5.f = n87Var3.v;
                                                hte hteVar2 = n87Var3.W;
                                                d87Var5.d = nu1.b(d87Var5.e, d87Var5.f, s87Var3.a(hteVar2 != null ? ((hc2) hteVar2).getMessageObject() : null));
                                                y87Var3.b();
                                                y87Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        s87Var3.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    s87Var3.g0.c(false);
                                    break;
                                case 4:
                                    s87Var3.g0.c(false);
                                    break;
                                case 5:
                                    s87Var3.g0.a(true);
                                    break;
                                case 6:
                                    y87 y87Var4 = s87Var3.g0;
                                    if (!y87Var4.b) {
                                        qs1 qs1Var = (qs1) y87Var4;
                                        qs1Var.a(true);
                                        wu1 wu1Var = qs1Var.L;
                                        wu1Var.K5 = null;
                                        wu1Var.I5 = null;
                                        wu1Var.C5.f(null, null, wu1Var.q6, null);
                                        wu1Var.L6();
                                        break;
                                    } else {
                                        qs1 qs1Var2 = (qs1) y87Var4;
                                        qs1Var2.a(true);
                                        wu1 wu1Var2 = qs1Var2.L;
                                        wu1Var2.I5 = null;
                                        wu1Var2.uc(wu1Var2.K5);
                                        break;
                                    }
                                case 7:
                                    s87Var3.g0.c(true);
                                    break;
                                case 8:
                                    s87Var3.g0.a(true);
                                    break;
                                case 9:
                                    qs1 qs1Var3 = (qs1) s87Var3.g0;
                                    qs1Var3.a(true);
                                    wu1 wu1Var3 = qs1Var3.L;
                                    wu1Var3.C5.d(null, wu1Var3.q6);
                                    wu1Var3.L6();
                                    break;
                                case 10:
                                    s87Var3.g0.a(true);
                                    break;
                                case 11:
                                    qs1 qs1Var4 = (qs1) s87Var3.g0;
                                    qs1Var4.a(true);
                                    wu1 wu1Var4 = qs1Var4.L;
                                    wu1Var4.d6 = null;
                                    xr1 xr1Var = wu1Var4.e0;
                                    if (xr1Var != null) {
                                        xr1Var.P3 = null;
                                        xr1Var.Q3 = false;
                                    }
                                    d87 d87Var6 = wu1Var4.C5;
                                    if (d87Var6 != null) {
                                        i42 = ((e) wu1Var4).currentAccount;
                                        z77 z77Var = wu1Var4.K5;
                                        d87Var6.e(i42, null, null, z77Var == wu1Var4.q4 ? null : z77Var, wu1Var4.I5, wu1Var4.M5);
                                    }
                                    wu1Var4.L6();
                                    break;
                                case 12:
                                    d87 d87Var7 = s87Var3.g0.d;
                                    if (d87Var7.o) {
                                        boolean z6 = !d87Var7.q;
                                        d87Var7.q = z6;
                                        s87Var3.K.a(z6, true);
                                        s87Var3.L.a(d87Var7.q, true);
                                        if (s87Var3.r.e.size() > 0 && (facVar2 = ((z77) s87Var3.r.e.get(0)).k) != null && (mfcVar2 = facVar2.media) != null) {
                                            boolean z7 = d87Var7.q;
                                            mfcVar2.force_small_media = z7;
                                            mfcVar2.force_large_media = !z7;
                                        }
                                        if (s87Var3.r.f.size() > 0 && (facVar = ((z77) s87Var3.r.f.get(0)).k) != null && (mfcVar = facVar.media) != null) {
                                            boolean z8 = d87Var7.q;
                                            mfcVar.force_small_media = z8;
                                            mfcVar.force_large_media = !z8;
                                        }
                                        s87Var3.i();
                                        s87Var3.b0 = true;
                                        break;
                                    }
                                    break;
                                default:
                                    d87 d87Var8 = s87Var3.g0.d;
                                    boolean z9 = d87Var8.r;
                                    d87Var8.r = !z9;
                                    s87Var3.I.a(z9, true);
                                    if (s87Var3.r.e.size() > 0 && (facVar4 = ((z77) s87Var3.r.e.get(0)).k) != null) {
                                        facVar4.invert_media = d87Var8.r;
                                    }
                                    if (s87Var3.r.f.size() > 0 && (facVar3 = ((z77) s87Var3.r.f.get(0)).k) != null) {
                                        facVar3.invert_media = d87Var8.r;
                                    }
                                    s87Var3.i();
                                    s87Var3.b0 = true;
                                    break;
                            }
                        }
                    });
                    frameLayout2.addView(c8Var4, g2i.c(f, -1));
                    frameLayout2.addView(c8Var3, g2i.c(f, -1));
                    r122.a(frameLayout2, g2i.o(-1, 48));
                    r12 = r122;
                }
                if (!z4 && !d87Var.u) {
                    l8 l8Var2 = new l8(context3, u87Var);
                    bwe.i(l8Var2, bwe.K(0.06f, ave.y8), u87Var);
                    l8Var2.setTag(R.id.fit_width_tag, 1);
                    r12.a(l8Var2, g2i.o(-1, 8));
                }
                g(d87Var.d != null, false);
                ?? c8Var5 = new c8(1, y87Var.J, context3, false, false);
                c8Var5.k(rf6.M0(2131754171, r11), R.drawable.msg_select, r11);
                final byte b8 = 5;
                c8Var5.setOnClickListener(new View.OnClickListener(this) { // from class: g87
                    public final /* synthetic */ s87 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i42;
                        fac facVar;
                        mfc mfcVar;
                        fac facVar2;
                        mfc mfcVar2;
                        fac facVar3;
                        fac facVar4;
                        byte b52 = b8;
                        s87 s87Var3 = this.b;
                        switch (b52) {
                            case 0:
                                s87Var3.g0.d.d = null;
                                s87Var3.e.e(false);
                                s87Var3.g(false, false);
                                s87Var3.s.getSwipeBack().b(true);
                                break;
                            case 1:
                                n87 n87Var2 = s87Var3.e;
                                y87 y87Var2 = s87Var3.g0;
                                if (s87Var3.a(null) != null) {
                                    if (n87Var2.v - n87Var2.u <= gg7.w1(y87Var2.x).r4.f2.f()) {
                                        hte hteVar = n87Var2.W;
                                        z77 a = s87Var3.a(hteVar != null ? ((hc2) hteVar).getMessageObject() : null);
                                        d87 d87Var4 = y87Var2.d;
                                        int i5 = n87Var2.u;
                                        d87Var4.e = i5;
                                        int i6 = n87Var2.v;
                                        d87Var4.f = i6;
                                        d87Var4.d = nu1.b(i5, i6, a);
                                        y87Var2.b();
                                        y87Var2.a(true);
                                        break;
                                    } else {
                                        s87Var3.f();
                                        break;
                                    }
                                }
                                break;
                            case 2:
                                n87 n87Var3 = s87Var3.e;
                                y87 y87Var3 = s87Var3.g0;
                                d87 d87Var5 = y87Var3.d;
                                int i7 = y87Var3.x;
                                boolean z52 = y87Var3.b;
                                if (d87Var5.d != null && !z52) {
                                    d87Var5.d = null;
                                    n87Var3.e(false);
                                    s87Var3.g(false, true);
                                    s87Var3.l(true);
                                    break;
                                } else if (n87Var3.v - n87Var3.u <= gg7.w1(i7).r4.f2.f()) {
                                    z77 a2 = s87Var3.a(null);
                                    if (a2 != null) {
                                        if (!n87Var3.w()) {
                                            d87Var5.e = 0;
                                            int min = Math.min(gg7.w1(i7).r4.f2.f(), nu1.d(a2));
                                            d87Var5.f = min;
                                            d87Var5.d = nu1.b(d87Var5.e, min, a2);
                                            View b62 = s87Var3.b();
                                            if (b62 instanceof hc2) {
                                                n87Var3.a0((hc2) b62, d87Var5.e, d87Var5.f);
                                            }
                                            if (!z52) {
                                                s87Var3.s.getSwipeBack().e(s87Var3.M);
                                            }
                                            s87Var3.g(true, true);
                                            break;
                                        } else {
                                            d87Var5.e = n87Var3.u;
                                            d87Var5.f = n87Var3.v;
                                            hte hteVar2 = n87Var3.W;
                                            d87Var5.d = nu1.b(d87Var5.e, d87Var5.f, s87Var3.a(hteVar2 != null ? ((hc2) hteVar2).getMessageObject() : null));
                                            y87Var3.b();
                                            y87Var3.a(true);
                                            break;
                                        }
                                    }
                                } else {
                                    s87Var3.f();
                                    break;
                                }
                                break;
                            case 3:
                                s87Var3.g0.c(false);
                                break;
                            case 4:
                                s87Var3.g0.c(false);
                                break;
                            case 5:
                                s87Var3.g0.a(true);
                                break;
                            case 6:
                                y87 y87Var4 = s87Var3.g0;
                                if (!y87Var4.b) {
                                    qs1 qs1Var = (qs1) y87Var4;
                                    qs1Var.a(true);
                                    wu1 wu1Var = qs1Var.L;
                                    wu1Var.K5 = null;
                                    wu1Var.I5 = null;
                                    wu1Var.C5.f(null, null, wu1Var.q6, null);
                                    wu1Var.L6();
                                    break;
                                } else {
                                    qs1 qs1Var2 = (qs1) y87Var4;
                                    qs1Var2.a(true);
                                    wu1 wu1Var2 = qs1Var2.L;
                                    wu1Var2.I5 = null;
                                    wu1Var2.uc(wu1Var2.K5);
                                    break;
                                }
                            case 7:
                                s87Var3.g0.c(true);
                                break;
                            case 8:
                                s87Var3.g0.a(true);
                                break;
                            case 9:
                                qs1 qs1Var3 = (qs1) s87Var3.g0;
                                qs1Var3.a(true);
                                wu1 wu1Var3 = qs1Var3.L;
                                wu1Var3.C5.d(null, wu1Var3.q6);
                                wu1Var3.L6();
                                break;
                            case 10:
                                s87Var3.g0.a(true);
                                break;
                            case 11:
                                qs1 qs1Var4 = (qs1) s87Var3.g0;
                                qs1Var4.a(true);
                                wu1 wu1Var4 = qs1Var4.L;
                                wu1Var4.d6 = null;
                                xr1 xr1Var = wu1Var4.e0;
                                if (xr1Var != null) {
                                    xr1Var.P3 = null;
                                    xr1Var.Q3 = false;
                                }
                                d87 d87Var6 = wu1Var4.C5;
                                if (d87Var6 != null) {
                                    i42 = ((e) wu1Var4).currentAccount;
                                    z77 z77Var = wu1Var4.K5;
                                    d87Var6.e(i42, null, null, z77Var == wu1Var4.q4 ? null : z77Var, wu1Var4.I5, wu1Var4.M5);
                                }
                                wu1Var4.L6();
                                break;
                            case 12:
                                d87 d87Var7 = s87Var3.g0.d;
                                if (d87Var7.o) {
                                    boolean z6 = !d87Var7.q;
                                    d87Var7.q = z6;
                                    s87Var3.K.a(z6, true);
                                    s87Var3.L.a(d87Var7.q, true);
                                    if (s87Var3.r.e.size() > 0 && (facVar2 = ((z77) s87Var3.r.e.get(0)).k) != null && (mfcVar2 = facVar2.media) != null) {
                                        boolean z7 = d87Var7.q;
                                        mfcVar2.force_small_media = z7;
                                        mfcVar2.force_large_media = !z7;
                                    }
                                    if (s87Var3.r.f.size() > 0 && (facVar = ((z77) s87Var3.r.f.get(0)).k) != null && (mfcVar = facVar.media) != null) {
                                        boolean z8 = d87Var7.q;
                                        mfcVar.force_small_media = z8;
                                        mfcVar.force_large_media = !z8;
                                    }
                                    s87Var3.i();
                                    s87Var3.b0 = true;
                                    break;
                                }
                                break;
                            default:
                                d87 d87Var8 = s87Var3.g0.d;
                                boolean z9 = d87Var8.r;
                                d87Var8.r = !z9;
                                s87Var3.I.a(z9, true);
                                if (s87Var3.r.e.size() > 0 && (facVar4 = ((z77) s87Var3.r.e.get(0)).k) != null) {
                                    facVar4.invert_media = d87Var8.r;
                                }
                                if (s87Var3.r.f.size() > 0 && (facVar3 = ((z77) s87Var3.r.f.get(0)).k) != null) {
                                    facVar3.invert_media = d87Var8.r;
                                }
                                s87Var3.i();
                                s87Var3.b0 = true;
                                break;
                        }
                    }
                });
                r12.a(c8Var5, g2i.o(-1, 48));
                ?? c8Var6 = new c8(1, y87Var.J, context, false, true);
                c8Var6.k(rf6.M0(z3 ? 2131751283 : 2131751282, r11), R.drawable.msg_delete, r11);
                int i5 = ave.k7;
                int i6 = ave.j7;
                c8Var6.c(i5, i6);
                c8Var6.i(0.12f, i6);
                final byte b9 = 6;
                c8Var6.setOnClickListener(new View.OnClickListener(this) { // from class: g87
                    public final /* synthetic */ s87 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i42;
                        fac facVar;
                        mfc mfcVar;
                        fac facVar2;
                        mfc mfcVar2;
                        fac facVar3;
                        fac facVar4;
                        byte b52 = b9;
                        s87 s87Var3 = this.b;
                        switch (b52) {
                            case 0:
                                s87Var3.g0.d.d = null;
                                s87Var3.e.e(false);
                                s87Var3.g(false, false);
                                s87Var3.s.getSwipeBack().b(true);
                                break;
                            case 1:
                                n87 n87Var2 = s87Var3.e;
                                y87 y87Var2 = s87Var3.g0;
                                if (s87Var3.a(null) != null) {
                                    if (n87Var2.v - n87Var2.u <= gg7.w1(y87Var2.x).r4.f2.f()) {
                                        hte hteVar = n87Var2.W;
                                        z77 a = s87Var3.a(hteVar != null ? ((hc2) hteVar).getMessageObject() : null);
                                        d87 d87Var4 = y87Var2.d;
                                        int i52 = n87Var2.u;
                                        d87Var4.e = i52;
                                        int i62 = n87Var2.v;
                                        d87Var4.f = i62;
                                        d87Var4.d = nu1.b(i52, i62, a);
                                        y87Var2.b();
                                        y87Var2.a(true);
                                        break;
                                    } else {
                                        s87Var3.f();
                                        break;
                                    }
                                }
                                break;
                            case 2:
                                n87 n87Var3 = s87Var3.e;
                                y87 y87Var3 = s87Var3.g0;
                                d87 d87Var5 = y87Var3.d;
                                int i7 = y87Var3.x;
                                boolean z52 = y87Var3.b;
                                if (d87Var5.d != null && !z52) {
                                    d87Var5.d = null;
                                    n87Var3.e(false);
                                    s87Var3.g(false, true);
                                    s87Var3.l(true);
                                    break;
                                } else if (n87Var3.v - n87Var3.u <= gg7.w1(i7).r4.f2.f()) {
                                    z77 a2 = s87Var3.a(null);
                                    if (a2 != null) {
                                        if (!n87Var3.w()) {
                                            d87Var5.e = 0;
                                            int min = Math.min(gg7.w1(i7).r4.f2.f(), nu1.d(a2));
                                            d87Var5.f = min;
                                            d87Var5.d = nu1.b(d87Var5.e, min, a2);
                                            View b62 = s87Var3.b();
                                            if (b62 instanceof hc2) {
                                                n87Var3.a0((hc2) b62, d87Var5.e, d87Var5.f);
                                            }
                                            if (!z52) {
                                                s87Var3.s.getSwipeBack().e(s87Var3.M);
                                            }
                                            s87Var3.g(true, true);
                                            break;
                                        } else {
                                            d87Var5.e = n87Var3.u;
                                            d87Var5.f = n87Var3.v;
                                            hte hteVar2 = n87Var3.W;
                                            d87Var5.d = nu1.b(d87Var5.e, d87Var5.f, s87Var3.a(hteVar2 != null ? ((hc2) hteVar2).getMessageObject() : null));
                                            y87Var3.b();
                                            y87Var3.a(true);
                                            break;
                                        }
                                    }
                                } else {
                                    s87Var3.f();
                                    break;
                                }
                                break;
                            case 3:
                                s87Var3.g0.c(false);
                                break;
                            case 4:
                                s87Var3.g0.c(false);
                                break;
                            case 5:
                                s87Var3.g0.a(true);
                                break;
                            case 6:
                                y87 y87Var4 = s87Var3.g0;
                                if (!y87Var4.b) {
                                    qs1 qs1Var = (qs1) y87Var4;
                                    qs1Var.a(true);
                                    wu1 wu1Var = qs1Var.L;
                                    wu1Var.K5 = null;
                                    wu1Var.I5 = null;
                                    wu1Var.C5.f(null, null, wu1Var.q6, null);
                                    wu1Var.L6();
                                    break;
                                } else {
                                    qs1 qs1Var2 = (qs1) y87Var4;
                                    qs1Var2.a(true);
                                    wu1 wu1Var2 = qs1Var2.L;
                                    wu1Var2.I5 = null;
                                    wu1Var2.uc(wu1Var2.K5);
                                    break;
                                }
                            case 7:
                                s87Var3.g0.c(true);
                                break;
                            case 8:
                                s87Var3.g0.a(true);
                                break;
                            case 9:
                                qs1 qs1Var3 = (qs1) s87Var3.g0;
                                qs1Var3.a(true);
                                wu1 wu1Var3 = qs1Var3.L;
                                wu1Var3.C5.d(null, wu1Var3.q6);
                                wu1Var3.L6();
                                break;
                            case 10:
                                s87Var3.g0.a(true);
                                break;
                            case 11:
                                qs1 qs1Var4 = (qs1) s87Var3.g0;
                                qs1Var4.a(true);
                                wu1 wu1Var4 = qs1Var4.L;
                                wu1Var4.d6 = null;
                                xr1 xr1Var = wu1Var4.e0;
                                if (xr1Var != null) {
                                    xr1Var.P3 = null;
                                    xr1Var.Q3 = false;
                                }
                                d87 d87Var6 = wu1Var4.C5;
                                if (d87Var6 != null) {
                                    i42 = ((e) wu1Var4).currentAccount;
                                    z77 z77Var = wu1Var4.K5;
                                    d87Var6.e(i42, null, null, z77Var == wu1Var4.q4 ? null : z77Var, wu1Var4.I5, wu1Var4.M5);
                                }
                                wu1Var4.L6();
                                break;
                            case 12:
                                d87 d87Var7 = s87Var3.g0.d;
                                if (d87Var7.o) {
                                    boolean z6 = !d87Var7.q;
                                    d87Var7.q = z6;
                                    s87Var3.K.a(z6, true);
                                    s87Var3.L.a(d87Var7.q, true);
                                    if (s87Var3.r.e.size() > 0 && (facVar2 = ((z77) s87Var3.r.e.get(0)).k) != null && (mfcVar2 = facVar2.media) != null) {
                                        boolean z7 = d87Var7.q;
                                        mfcVar2.force_small_media = z7;
                                        mfcVar2.force_large_media = !z7;
                                    }
                                    if (s87Var3.r.f.size() > 0 && (facVar = ((z77) s87Var3.r.f.get(0)).k) != null && (mfcVar = facVar.media) != null) {
                                        boolean z8 = d87Var7.q;
                                        mfcVar.force_small_media = z8;
                                        mfcVar.force_large_media = !z8;
                                    }
                                    s87Var3.i();
                                    s87Var3.b0 = true;
                                    break;
                                }
                                break;
                            default:
                                d87 d87Var8 = s87Var3.g0.d;
                                boolean z9 = d87Var8.r;
                                d87Var8.r = !z9;
                                s87Var3.I.a(z9, true);
                                if (s87Var3.r.e.size() > 0 && (facVar4 = ((z77) s87Var3.r.e.get(0)).k) != null) {
                                    facVar4.invert_media = d87Var8.r;
                                }
                                if (s87Var3.r.f.size() > 0 && (facVar3 = ((z77) s87Var3.r.f.get(0)).k) != null) {
                                    facVar3.invert_media = d87Var8.r;
                                }
                                s87Var3.i();
                                s87Var3.b0 = true;
                                break;
                        }
                    }
                });
                r12.a(c8Var6, g2i.o(-1, 48));
                context2 = context;
                s87Var2 = this;
                viewOutlineProvider = r11;
                i2 = s87Var2.a;
                if (i2 == 1) {
                    s87Var2.r = d87Var.b;
                } else if (i2 == 0) {
                    s87Var2.r = d87Var.a;
                } else if (i2 == 2) {
                    s87Var2.r = d87Var.c;
                }
                m = s87Var2.e.m(context2);
                s87Var2.d = m;
                m.setElevation(pm.M(8.0f));
                m.setOutlineProvider(viewOutlineProvider);
                if (m.getParent() instanceof ViewGroup) {
                    ((ViewGroup) m.getParent()).removeView(m);
                }
                s87Var2.addView(m, g2i.d(-1, -1.0f, 51, 0.0f, a.getCurrentActionBarHeight() / pm.p, 0.0f, 0.0f));
                s87Var2.e.Q(s87Var2.f);
            }
        }
        d87Var = d87Var3;
        viewOutlineProvider = null;
        viewOutlineProvider = null;
        if (i != 1 || d87Var.b == null) {
            final s87 s87Var3 = this;
            s87Var = s87Var3;
            if (i == 2) {
                s87Var = s87Var3;
                if (d87Var.c != null) {
                    x87 x87Var3 = new x87(context, R.raw.position_below, rf6.M0(2131748563, null), R.raw.position_above, rf6.M0(2131748559, null), y87Var.J);
                    s87Var3.I = x87Var3;
                    x87Var3.a(!d87Var.r, false);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(x87Var3, g2i.o(-1, 48));
                    FrameLayout frameLayout3 = new FrameLayout(context);
                    s87Var3.J = frameLayout3;
                    int i7 = ave.C5;
                    rq9 W2 = ave.W(ave.u0(i7, u87Var), 0, 0);
                    xve M2 = bwe.M(i7);
                    frameLayout3.setBackground(W2);
                    bwe.j(frameLayout3, W2, null, M2, u87Var);
                    x87 x87Var4 = new x87(context, R.raw.media_shrink, rf6.M0(2131748535, null), R.raw.media_enlarge, rf6.M0(2131748534, null), y87Var.J);
                    s87Var3.K = x87Var4;
                    x87Var4.setBackground(null);
                    x87Var4.setVisibility(d87Var.p ? 4 : 0);
                    frameLayout3.addView(x87Var4, g2i.o(-1, 48));
                    x87 x87Var5 = new x87(context, R.raw.media_shrink, rf6.M0(2131748521, null), R.raw.media_enlarge, rf6.M0(2131748520, null), y87Var.J);
                    s87Var3.L = x87Var5;
                    x87Var5.setBackground(null);
                    x87Var5.setVisibility(!d87Var.p ? 4 : 0);
                    frameLayout3.setAlpha(d87Var.o ? 1.0f : 0.5f);
                    frameLayout3.addView(x87Var5, g2i.o(-1, 48));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout3, g2i.o(-1, 48));
                    frameLayout3.setVisibility((!d87Var.n || d87Var.o) ? 0 : 8);
                    x87Var4.a(d87Var.q, false);
                    x87Var5.a(d87Var.q, false);
                    l8 l8Var3 = new l8(context, u87Var);
                    bwe.i(l8Var3, bwe.K(0.06f, ave.y8), u87Var);
                    l8Var3.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var3, g2i.o(-1, 8));
                    c8 c8Var7 = new c8(1, y87Var.J, context, false, false);
                    c8Var7.k(rf6.M0(2131754171, null), R.drawable.msg_select, null);
                    final byte b10 = 10;
                    c8Var7.setOnClickListener(new View.OnClickListener(s87Var3) { // from class: g87
                        public final /* synthetic */ s87 b;

                        {
                            this.b = s87Var3;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i42;
                            fac facVar;
                            mfc mfcVar;
                            fac facVar2;
                            mfc mfcVar2;
                            fac facVar3;
                            fac facVar4;
                            byte b52 = b10;
                            s87 s87Var32 = this.b;
                            switch (b52) {
                                case 0:
                                    s87Var32.g0.d.d = null;
                                    s87Var32.e.e(false);
                                    s87Var32.g(false, false);
                                    s87Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    n87 n87Var2 = s87Var32.e;
                                    y87 y87Var2 = s87Var32.g0;
                                    if (s87Var32.a(null) != null) {
                                        if (n87Var2.v - n87Var2.u <= gg7.w1(y87Var2.x).r4.f2.f()) {
                                            hte hteVar = n87Var2.W;
                                            z77 a = s87Var32.a(hteVar != null ? ((hc2) hteVar).getMessageObject() : null);
                                            d87 d87Var4 = y87Var2.d;
                                            int i52 = n87Var2.u;
                                            d87Var4.e = i52;
                                            int i62 = n87Var2.v;
                                            d87Var4.f = i62;
                                            d87Var4.d = nu1.b(i52, i62, a);
                                            y87Var2.b();
                                            y87Var2.a(true);
                                            break;
                                        } else {
                                            s87Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    n87 n87Var3 = s87Var32.e;
                                    y87 y87Var3 = s87Var32.g0;
                                    d87 d87Var5 = y87Var3.d;
                                    int i72 = y87Var3.x;
                                    boolean z52 = y87Var3.b;
                                    if (d87Var5.d != null && !z52) {
                                        d87Var5.d = null;
                                        n87Var3.e(false);
                                        s87Var32.g(false, true);
                                        s87Var32.l(true);
                                        break;
                                    } else if (n87Var3.v - n87Var3.u <= gg7.w1(i72).r4.f2.f()) {
                                        z77 a2 = s87Var32.a(null);
                                        if (a2 != null) {
                                            if (!n87Var3.w()) {
                                                d87Var5.e = 0;
                                                int min = Math.min(gg7.w1(i72).r4.f2.f(), nu1.d(a2));
                                                d87Var5.f = min;
                                                d87Var5.d = nu1.b(d87Var5.e, min, a2);
                                                View b62 = s87Var32.b();
                                                if (b62 instanceof hc2) {
                                                    n87Var3.a0((hc2) b62, d87Var5.e, d87Var5.f);
                                                }
                                                if (!z52) {
                                                    s87Var32.s.getSwipeBack().e(s87Var32.M);
                                                }
                                                s87Var32.g(true, true);
                                                break;
                                            } else {
                                                d87Var5.e = n87Var3.u;
                                                d87Var5.f = n87Var3.v;
                                                hte hteVar2 = n87Var3.W;
                                                d87Var5.d = nu1.b(d87Var5.e, d87Var5.f, s87Var32.a(hteVar2 != null ? ((hc2) hteVar2).getMessageObject() : null));
                                                y87Var3.b();
                                                y87Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        s87Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    s87Var32.g0.c(false);
                                    break;
                                case 4:
                                    s87Var32.g0.c(false);
                                    break;
                                case 5:
                                    s87Var32.g0.a(true);
                                    break;
                                case 6:
                                    y87 y87Var4 = s87Var32.g0;
                                    if (!y87Var4.b) {
                                        qs1 qs1Var = (qs1) y87Var4;
                                        qs1Var.a(true);
                                        wu1 wu1Var = qs1Var.L;
                                        wu1Var.K5 = null;
                                        wu1Var.I5 = null;
                                        wu1Var.C5.f(null, null, wu1Var.q6, null);
                                        wu1Var.L6();
                                        break;
                                    } else {
                                        qs1 qs1Var2 = (qs1) y87Var4;
                                        qs1Var2.a(true);
                                        wu1 wu1Var2 = qs1Var2.L;
                                        wu1Var2.I5 = null;
                                        wu1Var2.uc(wu1Var2.K5);
                                        break;
                                    }
                                case 7:
                                    s87Var32.g0.c(true);
                                    break;
                                case 8:
                                    s87Var32.g0.a(true);
                                    break;
                                case 9:
                                    qs1 qs1Var3 = (qs1) s87Var32.g0;
                                    qs1Var3.a(true);
                                    wu1 wu1Var3 = qs1Var3.L;
                                    wu1Var3.C5.d(null, wu1Var3.q6);
                                    wu1Var3.L6();
                                    break;
                                case 10:
                                    s87Var32.g0.a(true);
                                    break;
                                case 11:
                                    qs1 qs1Var4 = (qs1) s87Var32.g0;
                                    qs1Var4.a(true);
                                    wu1 wu1Var4 = qs1Var4.L;
                                    wu1Var4.d6 = null;
                                    xr1 xr1Var = wu1Var4.e0;
                                    if (xr1Var != null) {
                                        xr1Var.P3 = null;
                                        xr1Var.Q3 = false;
                                    }
                                    d87 d87Var6 = wu1Var4.C5;
                                    if (d87Var6 != null) {
                                        i42 = ((e) wu1Var4).currentAccount;
                                        z77 z77Var = wu1Var4.K5;
                                        d87Var6.e(i42, null, null, z77Var == wu1Var4.q4 ? null : z77Var, wu1Var4.I5, wu1Var4.M5);
                                    }
                                    wu1Var4.L6();
                                    break;
                                case 12:
                                    d87 d87Var7 = s87Var32.g0.d;
                                    if (d87Var7.o) {
                                        boolean z6 = !d87Var7.q;
                                        d87Var7.q = z6;
                                        s87Var32.K.a(z6, true);
                                        s87Var32.L.a(d87Var7.q, true);
                                        if (s87Var32.r.e.size() > 0 && (facVar2 = ((z77) s87Var32.r.e.get(0)).k) != null && (mfcVar2 = facVar2.media) != null) {
                                            boolean z7 = d87Var7.q;
                                            mfcVar2.force_small_media = z7;
                                            mfcVar2.force_large_media = !z7;
                                        }
                                        if (s87Var32.r.f.size() > 0 && (facVar = ((z77) s87Var32.r.f.get(0)).k) != null && (mfcVar = facVar.media) != null) {
                                            boolean z8 = d87Var7.q;
                                            mfcVar.force_small_media = z8;
                                            mfcVar.force_large_media = !z8;
                                        }
                                        s87Var32.i();
                                        s87Var32.b0 = true;
                                        break;
                                    }
                                    break;
                                default:
                                    d87 d87Var8 = s87Var32.g0.d;
                                    boolean z9 = d87Var8.r;
                                    d87Var8.r = !z9;
                                    s87Var32.I.a(z9, true);
                                    if (s87Var32.r.e.size() > 0 && (facVar4 = ((z77) s87Var32.r.e.get(0)).k) != null) {
                                        facVar4.invert_media = d87Var8.r;
                                    }
                                    if (s87Var32.r.f.size() > 0 && (facVar3 = ((z77) s87Var32.r.f.get(0)).k) != null) {
                                        facVar3.invert_media = d87Var8.r;
                                    }
                                    s87Var32.i();
                                    s87Var32.b0 = true;
                                    break;
                            }
                        }
                    });
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var7, g2i.o(-1, 48));
                    c8 c8Var8 = new c8(1, y87Var.J, context, false, true);
                    context2 = context;
                    c8Var8.k(rf6.M0(2131751284, null), R.drawable.msg_delete, null);
                    int i8 = ave.k7;
                    int i9 = ave.j7;
                    c8Var8.c(i8, i9);
                    final byte b11 = 11;
                    c8Var8.setOnClickListener(new View.OnClickListener(s87Var3) { // from class: g87
                        public final /* synthetic */ s87 b;

                        {
                            this.b = s87Var3;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i42;
                            fac facVar;
                            mfc mfcVar;
                            fac facVar2;
                            mfc mfcVar2;
                            fac facVar3;
                            fac facVar4;
                            byte b52 = b11;
                            s87 s87Var32 = this.b;
                            switch (b52) {
                                case 0:
                                    s87Var32.g0.d.d = null;
                                    s87Var32.e.e(false);
                                    s87Var32.g(false, false);
                                    s87Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    n87 n87Var2 = s87Var32.e;
                                    y87 y87Var2 = s87Var32.g0;
                                    if (s87Var32.a(null) != null) {
                                        if (n87Var2.v - n87Var2.u <= gg7.w1(y87Var2.x).r4.f2.f()) {
                                            hte hteVar = n87Var2.W;
                                            z77 a = s87Var32.a(hteVar != null ? ((hc2) hteVar).getMessageObject() : null);
                                            d87 d87Var4 = y87Var2.d;
                                            int i52 = n87Var2.u;
                                            d87Var4.e = i52;
                                            int i62 = n87Var2.v;
                                            d87Var4.f = i62;
                                            d87Var4.d = nu1.b(i52, i62, a);
                                            y87Var2.b();
                                            y87Var2.a(true);
                                            break;
                                        } else {
                                            s87Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    n87 n87Var3 = s87Var32.e;
                                    y87 y87Var3 = s87Var32.g0;
                                    d87 d87Var5 = y87Var3.d;
                                    int i72 = y87Var3.x;
                                    boolean z52 = y87Var3.b;
                                    if (d87Var5.d != null && !z52) {
                                        d87Var5.d = null;
                                        n87Var3.e(false);
                                        s87Var32.g(false, true);
                                        s87Var32.l(true);
                                        break;
                                    } else if (n87Var3.v - n87Var3.u <= gg7.w1(i72).r4.f2.f()) {
                                        z77 a2 = s87Var32.a(null);
                                        if (a2 != null) {
                                            if (!n87Var3.w()) {
                                                d87Var5.e = 0;
                                                int min = Math.min(gg7.w1(i72).r4.f2.f(), nu1.d(a2));
                                                d87Var5.f = min;
                                                d87Var5.d = nu1.b(d87Var5.e, min, a2);
                                                View b62 = s87Var32.b();
                                                if (b62 instanceof hc2) {
                                                    n87Var3.a0((hc2) b62, d87Var5.e, d87Var5.f);
                                                }
                                                if (!z52) {
                                                    s87Var32.s.getSwipeBack().e(s87Var32.M);
                                                }
                                                s87Var32.g(true, true);
                                                break;
                                            } else {
                                                d87Var5.e = n87Var3.u;
                                                d87Var5.f = n87Var3.v;
                                                hte hteVar2 = n87Var3.W;
                                                d87Var5.d = nu1.b(d87Var5.e, d87Var5.f, s87Var32.a(hteVar2 != null ? ((hc2) hteVar2).getMessageObject() : null));
                                                y87Var3.b();
                                                y87Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        s87Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    s87Var32.g0.c(false);
                                    break;
                                case 4:
                                    s87Var32.g0.c(false);
                                    break;
                                case 5:
                                    s87Var32.g0.a(true);
                                    break;
                                case 6:
                                    y87 y87Var4 = s87Var32.g0;
                                    if (!y87Var4.b) {
                                        qs1 qs1Var = (qs1) y87Var4;
                                        qs1Var.a(true);
                                        wu1 wu1Var = qs1Var.L;
                                        wu1Var.K5 = null;
                                        wu1Var.I5 = null;
                                        wu1Var.C5.f(null, null, wu1Var.q6, null);
                                        wu1Var.L6();
                                        break;
                                    } else {
                                        qs1 qs1Var2 = (qs1) y87Var4;
                                        qs1Var2.a(true);
                                        wu1 wu1Var2 = qs1Var2.L;
                                        wu1Var2.I5 = null;
                                        wu1Var2.uc(wu1Var2.K5);
                                        break;
                                    }
                                case 7:
                                    s87Var32.g0.c(true);
                                    break;
                                case 8:
                                    s87Var32.g0.a(true);
                                    break;
                                case 9:
                                    qs1 qs1Var3 = (qs1) s87Var32.g0;
                                    qs1Var3.a(true);
                                    wu1 wu1Var3 = qs1Var3.L;
                                    wu1Var3.C5.d(null, wu1Var3.q6);
                                    wu1Var3.L6();
                                    break;
                                case 10:
                                    s87Var32.g0.a(true);
                                    break;
                                case 11:
                                    qs1 qs1Var4 = (qs1) s87Var32.g0;
                                    qs1Var4.a(true);
                                    wu1 wu1Var4 = qs1Var4.L;
                                    wu1Var4.d6 = null;
                                    xr1 xr1Var = wu1Var4.e0;
                                    if (xr1Var != null) {
                                        xr1Var.P3 = null;
                                        xr1Var.Q3 = false;
                                    }
                                    d87 d87Var6 = wu1Var4.C5;
                                    if (d87Var6 != null) {
                                        i42 = ((e) wu1Var4).currentAccount;
                                        z77 z77Var = wu1Var4.K5;
                                        d87Var6.e(i42, null, null, z77Var == wu1Var4.q4 ? null : z77Var, wu1Var4.I5, wu1Var4.M5);
                                    }
                                    wu1Var4.L6();
                                    break;
                                case 12:
                                    d87 d87Var7 = s87Var32.g0.d;
                                    if (d87Var7.o) {
                                        boolean z6 = !d87Var7.q;
                                        d87Var7.q = z6;
                                        s87Var32.K.a(z6, true);
                                        s87Var32.L.a(d87Var7.q, true);
                                        if (s87Var32.r.e.size() > 0 && (facVar2 = ((z77) s87Var32.r.e.get(0)).k) != null && (mfcVar2 = facVar2.media) != null) {
                                            boolean z7 = d87Var7.q;
                                            mfcVar2.force_small_media = z7;
                                            mfcVar2.force_large_media = !z7;
                                        }
                                        if (s87Var32.r.f.size() > 0 && (facVar = ((z77) s87Var32.r.f.get(0)).k) != null && (mfcVar = facVar.media) != null) {
                                            boolean z8 = d87Var7.q;
                                            mfcVar.force_small_media = z8;
                                            mfcVar.force_large_media = !z8;
                                        }
                                        s87Var32.i();
                                        s87Var32.b0 = true;
                                        break;
                                    }
                                    break;
                                default:
                                    d87 d87Var8 = s87Var32.g0.d;
                                    boolean z9 = d87Var8.r;
                                    d87Var8.r = !z9;
                                    s87Var32.I.a(z9, true);
                                    if (s87Var32.r.e.size() > 0 && (facVar4 = ((z77) s87Var32.r.e.get(0)).k) != null) {
                                        facVar4.invert_media = d87Var8.r;
                                    }
                                    if (s87Var32.r.f.size() > 0 && (facVar3 = ((z77) s87Var32.r.f.get(0)).k) != null) {
                                        facVar3.invert_media = d87Var8.r;
                                    }
                                    s87Var32.i();
                                    s87Var32.b0 = true;
                                    break;
                            }
                        }
                    });
                    c8Var8.i(0.12f, i9);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var8, g2i.o(-1, 48));
                    final byte b12 = 12;
                    frameLayout3.setOnClickListener(new View.OnClickListener(s87Var3) { // from class: g87
                        public final /* synthetic */ s87 b;

                        {
                            this.b = s87Var3;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i42;
                            fac facVar;
                            mfc mfcVar;
                            fac facVar2;
                            mfc mfcVar2;
                            fac facVar3;
                            fac facVar4;
                            byte b52 = b12;
                            s87 s87Var32 = this.b;
                            switch (b52) {
                                case 0:
                                    s87Var32.g0.d.d = null;
                                    s87Var32.e.e(false);
                                    s87Var32.g(false, false);
                                    s87Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    n87 n87Var2 = s87Var32.e;
                                    y87 y87Var2 = s87Var32.g0;
                                    if (s87Var32.a(null) != null) {
                                        if (n87Var2.v - n87Var2.u <= gg7.w1(y87Var2.x).r4.f2.f()) {
                                            hte hteVar = n87Var2.W;
                                            z77 a = s87Var32.a(hteVar != null ? ((hc2) hteVar).getMessageObject() : null);
                                            d87 d87Var4 = y87Var2.d;
                                            int i52 = n87Var2.u;
                                            d87Var4.e = i52;
                                            int i62 = n87Var2.v;
                                            d87Var4.f = i62;
                                            d87Var4.d = nu1.b(i52, i62, a);
                                            y87Var2.b();
                                            y87Var2.a(true);
                                            break;
                                        } else {
                                            s87Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    n87 n87Var3 = s87Var32.e;
                                    y87 y87Var3 = s87Var32.g0;
                                    d87 d87Var5 = y87Var3.d;
                                    int i72 = y87Var3.x;
                                    boolean z52 = y87Var3.b;
                                    if (d87Var5.d != null && !z52) {
                                        d87Var5.d = null;
                                        n87Var3.e(false);
                                        s87Var32.g(false, true);
                                        s87Var32.l(true);
                                        break;
                                    } else if (n87Var3.v - n87Var3.u <= gg7.w1(i72).r4.f2.f()) {
                                        z77 a2 = s87Var32.a(null);
                                        if (a2 != null) {
                                            if (!n87Var3.w()) {
                                                d87Var5.e = 0;
                                                int min = Math.min(gg7.w1(i72).r4.f2.f(), nu1.d(a2));
                                                d87Var5.f = min;
                                                d87Var5.d = nu1.b(d87Var5.e, min, a2);
                                                View b62 = s87Var32.b();
                                                if (b62 instanceof hc2) {
                                                    n87Var3.a0((hc2) b62, d87Var5.e, d87Var5.f);
                                                }
                                                if (!z52) {
                                                    s87Var32.s.getSwipeBack().e(s87Var32.M);
                                                }
                                                s87Var32.g(true, true);
                                                break;
                                            } else {
                                                d87Var5.e = n87Var3.u;
                                                d87Var5.f = n87Var3.v;
                                                hte hteVar2 = n87Var3.W;
                                                d87Var5.d = nu1.b(d87Var5.e, d87Var5.f, s87Var32.a(hteVar2 != null ? ((hc2) hteVar2).getMessageObject() : null));
                                                y87Var3.b();
                                                y87Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        s87Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    s87Var32.g0.c(false);
                                    break;
                                case 4:
                                    s87Var32.g0.c(false);
                                    break;
                                case 5:
                                    s87Var32.g0.a(true);
                                    break;
                                case 6:
                                    y87 y87Var4 = s87Var32.g0;
                                    if (!y87Var4.b) {
                                        qs1 qs1Var = (qs1) y87Var4;
                                        qs1Var.a(true);
                                        wu1 wu1Var = qs1Var.L;
                                        wu1Var.K5 = null;
                                        wu1Var.I5 = null;
                                        wu1Var.C5.f(null, null, wu1Var.q6, null);
                                        wu1Var.L6();
                                        break;
                                    } else {
                                        qs1 qs1Var2 = (qs1) y87Var4;
                                        qs1Var2.a(true);
                                        wu1 wu1Var2 = qs1Var2.L;
                                        wu1Var2.I5 = null;
                                        wu1Var2.uc(wu1Var2.K5);
                                        break;
                                    }
                                case 7:
                                    s87Var32.g0.c(true);
                                    break;
                                case 8:
                                    s87Var32.g0.a(true);
                                    break;
                                case 9:
                                    qs1 qs1Var3 = (qs1) s87Var32.g0;
                                    qs1Var3.a(true);
                                    wu1 wu1Var3 = qs1Var3.L;
                                    wu1Var3.C5.d(null, wu1Var3.q6);
                                    wu1Var3.L6();
                                    break;
                                case 10:
                                    s87Var32.g0.a(true);
                                    break;
                                case 11:
                                    qs1 qs1Var4 = (qs1) s87Var32.g0;
                                    qs1Var4.a(true);
                                    wu1 wu1Var4 = qs1Var4.L;
                                    wu1Var4.d6 = null;
                                    xr1 xr1Var = wu1Var4.e0;
                                    if (xr1Var != null) {
                                        xr1Var.P3 = null;
                                        xr1Var.Q3 = false;
                                    }
                                    d87 d87Var6 = wu1Var4.C5;
                                    if (d87Var6 != null) {
                                        i42 = ((e) wu1Var4).currentAccount;
                                        z77 z77Var = wu1Var4.K5;
                                        d87Var6.e(i42, null, null, z77Var == wu1Var4.q4 ? null : z77Var, wu1Var4.I5, wu1Var4.M5);
                                    }
                                    wu1Var4.L6();
                                    break;
                                case 12:
                                    d87 d87Var7 = s87Var32.g0.d;
                                    if (d87Var7.o) {
                                        boolean z6 = !d87Var7.q;
                                        d87Var7.q = z6;
                                        s87Var32.K.a(z6, true);
                                        s87Var32.L.a(d87Var7.q, true);
                                        if (s87Var32.r.e.size() > 0 && (facVar2 = ((z77) s87Var32.r.e.get(0)).k) != null && (mfcVar2 = facVar2.media) != null) {
                                            boolean z7 = d87Var7.q;
                                            mfcVar2.force_small_media = z7;
                                            mfcVar2.force_large_media = !z7;
                                        }
                                        if (s87Var32.r.f.size() > 0 && (facVar = ((z77) s87Var32.r.f.get(0)).k) != null && (mfcVar = facVar.media) != null) {
                                            boolean z8 = d87Var7.q;
                                            mfcVar.force_small_media = z8;
                                            mfcVar.force_large_media = !z8;
                                        }
                                        s87Var32.i();
                                        s87Var32.b0 = true;
                                        break;
                                    }
                                    break;
                                default:
                                    d87 d87Var8 = s87Var32.g0.d;
                                    boolean z9 = d87Var8.r;
                                    d87Var8.r = !z9;
                                    s87Var32.I.a(z9, true);
                                    if (s87Var32.r.e.size() > 0 && (facVar4 = ((z77) s87Var32.r.e.get(0)).k) != null) {
                                        facVar4.invert_media = d87Var8.r;
                                    }
                                    if (s87Var32.r.f.size() > 0 && (facVar3 = ((z77) s87Var32.r.f.get(0)).k) != null) {
                                        facVar3.invert_media = d87Var8.r;
                                    }
                                    s87Var32.i();
                                    s87Var32.b0 = true;
                                    break;
                            }
                        }
                    });
                    final byte b13 = 13;
                    x87Var3.setOnClickListener(new View.OnClickListener(s87Var3) { // from class: g87
                        public final /* synthetic */ s87 b;

                        {
                            this.b = s87Var3;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i42;
                            fac facVar;
                            mfc mfcVar;
                            fac facVar2;
                            mfc mfcVar2;
                            fac facVar3;
                            fac facVar4;
                            byte b52 = b13;
                            s87 s87Var32 = this.b;
                            switch (b52) {
                                case 0:
                                    s87Var32.g0.d.d = null;
                                    s87Var32.e.e(false);
                                    s87Var32.g(false, false);
                                    s87Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    n87 n87Var2 = s87Var32.e;
                                    y87 y87Var2 = s87Var32.g0;
                                    if (s87Var32.a(null) != null) {
                                        if (n87Var2.v - n87Var2.u <= gg7.w1(y87Var2.x).r4.f2.f()) {
                                            hte hteVar = n87Var2.W;
                                            z77 a = s87Var32.a(hteVar != null ? ((hc2) hteVar).getMessageObject() : null);
                                            d87 d87Var4 = y87Var2.d;
                                            int i52 = n87Var2.u;
                                            d87Var4.e = i52;
                                            int i62 = n87Var2.v;
                                            d87Var4.f = i62;
                                            d87Var4.d = nu1.b(i52, i62, a);
                                            y87Var2.b();
                                            y87Var2.a(true);
                                            break;
                                        } else {
                                            s87Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    n87 n87Var3 = s87Var32.e;
                                    y87 y87Var3 = s87Var32.g0;
                                    d87 d87Var5 = y87Var3.d;
                                    int i72 = y87Var3.x;
                                    boolean z52 = y87Var3.b;
                                    if (d87Var5.d != null && !z52) {
                                        d87Var5.d = null;
                                        n87Var3.e(false);
                                        s87Var32.g(false, true);
                                        s87Var32.l(true);
                                        break;
                                    } else if (n87Var3.v - n87Var3.u <= gg7.w1(i72).r4.f2.f()) {
                                        z77 a2 = s87Var32.a(null);
                                        if (a2 != null) {
                                            if (!n87Var3.w()) {
                                                d87Var5.e = 0;
                                                int min = Math.min(gg7.w1(i72).r4.f2.f(), nu1.d(a2));
                                                d87Var5.f = min;
                                                d87Var5.d = nu1.b(d87Var5.e, min, a2);
                                                View b62 = s87Var32.b();
                                                if (b62 instanceof hc2) {
                                                    n87Var3.a0((hc2) b62, d87Var5.e, d87Var5.f);
                                                }
                                                if (!z52) {
                                                    s87Var32.s.getSwipeBack().e(s87Var32.M);
                                                }
                                                s87Var32.g(true, true);
                                                break;
                                            } else {
                                                d87Var5.e = n87Var3.u;
                                                d87Var5.f = n87Var3.v;
                                                hte hteVar2 = n87Var3.W;
                                                d87Var5.d = nu1.b(d87Var5.e, d87Var5.f, s87Var32.a(hteVar2 != null ? ((hc2) hteVar2).getMessageObject() : null));
                                                y87Var3.b();
                                                y87Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        s87Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    s87Var32.g0.c(false);
                                    break;
                                case 4:
                                    s87Var32.g0.c(false);
                                    break;
                                case 5:
                                    s87Var32.g0.a(true);
                                    break;
                                case 6:
                                    y87 y87Var4 = s87Var32.g0;
                                    if (!y87Var4.b) {
                                        qs1 qs1Var = (qs1) y87Var4;
                                        qs1Var.a(true);
                                        wu1 wu1Var = qs1Var.L;
                                        wu1Var.K5 = null;
                                        wu1Var.I5 = null;
                                        wu1Var.C5.f(null, null, wu1Var.q6, null);
                                        wu1Var.L6();
                                        break;
                                    } else {
                                        qs1 qs1Var2 = (qs1) y87Var4;
                                        qs1Var2.a(true);
                                        wu1 wu1Var2 = qs1Var2.L;
                                        wu1Var2.I5 = null;
                                        wu1Var2.uc(wu1Var2.K5);
                                        break;
                                    }
                                case 7:
                                    s87Var32.g0.c(true);
                                    break;
                                case 8:
                                    s87Var32.g0.a(true);
                                    break;
                                case 9:
                                    qs1 qs1Var3 = (qs1) s87Var32.g0;
                                    qs1Var3.a(true);
                                    wu1 wu1Var3 = qs1Var3.L;
                                    wu1Var3.C5.d(null, wu1Var3.q6);
                                    wu1Var3.L6();
                                    break;
                                case 10:
                                    s87Var32.g0.a(true);
                                    break;
                                case 11:
                                    qs1 qs1Var4 = (qs1) s87Var32.g0;
                                    qs1Var4.a(true);
                                    wu1 wu1Var4 = qs1Var4.L;
                                    wu1Var4.d6 = null;
                                    xr1 xr1Var = wu1Var4.e0;
                                    if (xr1Var != null) {
                                        xr1Var.P3 = null;
                                        xr1Var.Q3 = false;
                                    }
                                    d87 d87Var6 = wu1Var4.C5;
                                    if (d87Var6 != null) {
                                        i42 = ((e) wu1Var4).currentAccount;
                                        z77 z77Var = wu1Var4.K5;
                                        d87Var6.e(i42, null, null, z77Var == wu1Var4.q4 ? null : z77Var, wu1Var4.I5, wu1Var4.M5);
                                    }
                                    wu1Var4.L6();
                                    break;
                                case 12:
                                    d87 d87Var7 = s87Var32.g0.d;
                                    if (d87Var7.o) {
                                        boolean z6 = !d87Var7.q;
                                        d87Var7.q = z6;
                                        s87Var32.K.a(z6, true);
                                        s87Var32.L.a(d87Var7.q, true);
                                        if (s87Var32.r.e.size() > 0 && (facVar2 = ((z77) s87Var32.r.e.get(0)).k) != null && (mfcVar2 = facVar2.media) != null) {
                                            boolean z7 = d87Var7.q;
                                            mfcVar2.force_small_media = z7;
                                            mfcVar2.force_large_media = !z7;
                                        }
                                        if (s87Var32.r.f.size() > 0 && (facVar = ((z77) s87Var32.r.f.get(0)).k) != null && (mfcVar = facVar.media) != null) {
                                            boolean z8 = d87Var7.q;
                                            mfcVar.force_small_media = z8;
                                            mfcVar.force_large_media = !z8;
                                        }
                                        s87Var32.i();
                                        s87Var32.b0 = true;
                                        break;
                                    }
                                    break;
                                default:
                                    d87 d87Var8 = s87Var32.g0.d;
                                    boolean z9 = d87Var8.r;
                                    d87Var8.r = !z9;
                                    s87Var32.I.a(z9, true);
                                    if (s87Var32.r.e.size() > 0 && (facVar4 = ((z77) s87Var32.r.e.get(0)).k) != null) {
                                        facVar4.invert_media = d87Var8.r;
                                    }
                                    if (s87Var32.r.f.size() > 0 && (facVar3 = ((z77) s87Var32.r.f.get(0)).k) != null) {
                                        facVar3.invert_media = d87Var8.r;
                                    }
                                    s87Var32.i();
                                    s87Var32.b0 = true;
                                    break;
                            }
                        }
                    });
                    s87Var2 = s87Var3;
                    i2 = s87Var2.a;
                    if (i2 == 1) {
                    }
                    m = s87Var2.e.m(context2);
                    s87Var2.d = m;
                    m.setElevation(pm.M(8.0f));
                    m.setOutlineProvider(viewOutlineProvider);
                    if (m.getParent() instanceof ViewGroup) {
                    }
                    s87Var2.addView(m, g2i.d(-1, -1.0f, 51, 0.0f, a.getCurrentActionBarHeight() / pm.p, 0.0f, 0.0f));
                    s87Var2.e.Q(s87Var2.f);
                }
            }
        } else {
            if (!zhf.h(y87Var.x).p()) {
                for (int i10 = 0; i10 < d87Var.b.e.size(); i10++) {
                    if (((z77) d87Var.b.e.get(i10)).D == 36) {
                        z = false;
                        break;
                    }
                }
            }
            z = true;
            final byte b14 = 7;
            x87 x87Var6 = new x87(context, R.raw.name_hide, rf6.M0(d87Var.j ? 2131744855 : 2131744854, null), R.raw.name_show, rf6.M0(d87Var.j ? 2131748951 : 2131748950, null), y87Var.J);
            this.s.a(x87Var6, g2i.o(-1, 48));
            if (d87Var.g) {
                x87Var = x87Var6;
                x87 x87Var7 = new x87(context, R.raw.caption_hide, rf6.M0(2131744867, null), R.raw.caption_show, rf6.M0(2131748963, null), y87Var.J);
                x87Var7.a(d87Var.l, false);
                this.s.a(x87Var7, g2i.o(-1, 48));
                x87Var2 = x87Var7;
            } else {
                x87Var = x87Var6;
                x87Var2 = null;
            }
            c8 c8Var9 = new c8(0, y87Var.J, context, true, false);
            c8Var9.setOnClickListener(new View.OnClickListener(this) { // from class: g87
                public final /* synthetic */ s87 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i42;
                    fac facVar;
                    mfc mfcVar;
                    fac facVar2;
                    mfc mfcVar2;
                    fac facVar3;
                    fac facVar4;
                    byte b52 = b14;
                    s87 s87Var32 = this.b;
                    switch (b52) {
                        case 0:
                            s87Var32.g0.d.d = null;
                            s87Var32.e.e(false);
                            s87Var32.g(false, false);
                            s87Var32.s.getSwipeBack().b(true);
                            break;
                        case 1:
                            n87 n87Var2 = s87Var32.e;
                            y87 y87Var2 = s87Var32.g0;
                            if (s87Var32.a(null) != null) {
                                if (n87Var2.v - n87Var2.u <= gg7.w1(y87Var2.x).r4.f2.f()) {
                                    hte hteVar = n87Var2.W;
                                    z77 a = s87Var32.a(hteVar != null ? ((hc2) hteVar).getMessageObject() : null);
                                    d87 d87Var4 = y87Var2.d;
                                    int i52 = n87Var2.u;
                                    d87Var4.e = i52;
                                    int i62 = n87Var2.v;
                                    d87Var4.f = i62;
                                    d87Var4.d = nu1.b(i52, i62, a);
                                    y87Var2.b();
                                    y87Var2.a(true);
                                    break;
                                } else {
                                    s87Var32.f();
                                    break;
                                }
                            }
                            break;
                        case 2:
                            n87 n87Var3 = s87Var32.e;
                            y87 y87Var3 = s87Var32.g0;
                            d87 d87Var5 = y87Var3.d;
                            int i72 = y87Var3.x;
                            boolean z52 = y87Var3.b;
                            if (d87Var5.d != null && !z52) {
                                d87Var5.d = null;
                                n87Var3.e(false);
                                s87Var32.g(false, true);
                                s87Var32.l(true);
                                break;
                            } else if (n87Var3.v - n87Var3.u <= gg7.w1(i72).r4.f2.f()) {
                                z77 a2 = s87Var32.a(null);
                                if (a2 != null) {
                                    if (!n87Var3.w()) {
                                        d87Var5.e = 0;
                                        int min = Math.min(gg7.w1(i72).r4.f2.f(), nu1.d(a2));
                                        d87Var5.f = min;
                                        d87Var5.d = nu1.b(d87Var5.e, min, a2);
                                        View b62 = s87Var32.b();
                                        if (b62 instanceof hc2) {
                                            n87Var3.a0((hc2) b62, d87Var5.e, d87Var5.f);
                                        }
                                        if (!z52) {
                                            s87Var32.s.getSwipeBack().e(s87Var32.M);
                                        }
                                        s87Var32.g(true, true);
                                        break;
                                    } else {
                                        d87Var5.e = n87Var3.u;
                                        d87Var5.f = n87Var3.v;
                                        hte hteVar2 = n87Var3.W;
                                        d87Var5.d = nu1.b(d87Var5.e, d87Var5.f, s87Var32.a(hteVar2 != null ? ((hc2) hteVar2).getMessageObject() : null));
                                        y87Var3.b();
                                        y87Var3.a(true);
                                        break;
                                    }
                                }
                            } else {
                                s87Var32.f();
                                break;
                            }
                            break;
                        case 3:
                            s87Var32.g0.c(false);
                            break;
                        case 4:
                            s87Var32.g0.c(false);
                            break;
                        case 5:
                            s87Var32.g0.a(true);
                            break;
                        case 6:
                            y87 y87Var4 = s87Var32.g0;
                            if (!y87Var4.b) {
                                qs1 qs1Var = (qs1) y87Var4;
                                qs1Var.a(true);
                                wu1 wu1Var = qs1Var.L;
                                wu1Var.K5 = null;
                                wu1Var.I5 = null;
                                wu1Var.C5.f(null, null, wu1Var.q6, null);
                                wu1Var.L6();
                                break;
                            } else {
                                qs1 qs1Var2 = (qs1) y87Var4;
                                qs1Var2.a(true);
                                wu1 wu1Var2 = qs1Var2.L;
                                wu1Var2.I5 = null;
                                wu1Var2.uc(wu1Var2.K5);
                                break;
                            }
                        case 7:
                            s87Var32.g0.c(true);
                            break;
                        case 8:
                            s87Var32.g0.a(true);
                            break;
                        case 9:
                            qs1 qs1Var3 = (qs1) s87Var32.g0;
                            qs1Var3.a(true);
                            wu1 wu1Var3 = qs1Var3.L;
                            wu1Var3.C5.d(null, wu1Var3.q6);
                            wu1Var3.L6();
                            break;
                        case 10:
                            s87Var32.g0.a(true);
                            break;
                        case 11:
                            qs1 qs1Var4 = (qs1) s87Var32.g0;
                            qs1Var4.a(true);
                            wu1 wu1Var4 = qs1Var4.L;
                            wu1Var4.d6 = null;
                            xr1 xr1Var = wu1Var4.e0;
                            if (xr1Var != null) {
                                xr1Var.P3 = null;
                                xr1Var.Q3 = false;
                            }
                            d87 d87Var6 = wu1Var4.C5;
                            if (d87Var6 != null) {
                                i42 = ((e) wu1Var4).currentAccount;
                                z77 z77Var = wu1Var4.K5;
                                d87Var6.e(i42, null, null, z77Var == wu1Var4.q4 ? null : z77Var, wu1Var4.I5, wu1Var4.M5);
                            }
                            wu1Var4.L6();
                            break;
                        case 12:
                            d87 d87Var7 = s87Var32.g0.d;
                            if (d87Var7.o) {
                                boolean z6 = !d87Var7.q;
                                d87Var7.q = z6;
                                s87Var32.K.a(z6, true);
                                s87Var32.L.a(d87Var7.q, true);
                                if (s87Var32.r.e.size() > 0 && (facVar2 = ((z77) s87Var32.r.e.get(0)).k) != null && (mfcVar2 = facVar2.media) != null) {
                                    boolean z7 = d87Var7.q;
                                    mfcVar2.force_small_media = z7;
                                    mfcVar2.force_large_media = !z7;
                                }
                                if (s87Var32.r.f.size() > 0 && (facVar = ((z77) s87Var32.r.f.get(0)).k) != null && (mfcVar = facVar.media) != null) {
                                    boolean z8 = d87Var7.q;
                                    mfcVar.force_small_media = z8;
                                    mfcVar.force_large_media = !z8;
                                }
                                s87Var32.i();
                                s87Var32.b0 = true;
                                break;
                            }
                            break;
                        default:
                            d87 d87Var8 = s87Var32.g0.d;
                            boolean z9 = d87Var8.r;
                            d87Var8.r = !z9;
                            s87Var32.I.a(z9, true);
                            if (s87Var32.r.e.size() > 0 && (facVar4 = ((z77) s87Var32.r.e.get(0)).k) != null) {
                                facVar4.invert_media = d87Var8.r;
                            }
                            if (s87Var32.r.f.size() > 0 && (facVar3 = ((z77) s87Var32.r.f.get(0)).k) != null) {
                                facVar3.invert_media = d87Var8.r;
                            }
                            s87Var32.i();
                            s87Var32.b0 = true;
                            break;
                    }
                }
            });
            c8Var9.k(rf6.M0(2131752475, null), R.drawable.msg_forward_replace, null);
            this.s.a(c8Var9, g2i.o(-1, 48));
            l8 l8Var4 = new l8(context, u87Var);
            bwe.i(l8Var4, bwe.K(0.06f, ave.y8), u87Var);
            l8Var4.setTag(R.id.fit_width_tag, 1);
            final byte b15 = 8;
            this.s.a(l8Var4, g2i.o(-1, 8));
            c8 c8Var10 = new c8(1, y87Var.J, context, false, false);
            c8Var10.k(rf6.M0(2131754171, null), R.drawable.msg_select, null);
            c8Var10.setOnClickListener(new View.OnClickListener(this) { // from class: g87
                public final /* synthetic */ s87 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i42;
                    fac facVar;
                    mfc mfcVar;
                    fac facVar2;
                    mfc mfcVar2;
                    fac facVar3;
                    fac facVar4;
                    byte b52 = b15;
                    s87 s87Var32 = this.b;
                    switch (b52) {
                        case 0:
                            s87Var32.g0.d.d = null;
                            s87Var32.e.e(false);
                            s87Var32.g(false, false);
                            s87Var32.s.getSwipeBack().b(true);
                            break;
                        case 1:
                            n87 n87Var2 = s87Var32.e;
                            y87 y87Var2 = s87Var32.g0;
                            if (s87Var32.a(null) != null) {
                                if (n87Var2.v - n87Var2.u <= gg7.w1(y87Var2.x).r4.f2.f()) {
                                    hte hteVar = n87Var2.W;
                                    z77 a = s87Var32.a(hteVar != null ? ((hc2) hteVar).getMessageObject() : null);
                                    d87 d87Var4 = y87Var2.d;
                                    int i52 = n87Var2.u;
                                    d87Var4.e = i52;
                                    int i62 = n87Var2.v;
                                    d87Var4.f = i62;
                                    d87Var4.d = nu1.b(i52, i62, a);
                                    y87Var2.b();
                                    y87Var2.a(true);
                                    break;
                                } else {
                                    s87Var32.f();
                                    break;
                                }
                            }
                            break;
                        case 2:
                            n87 n87Var3 = s87Var32.e;
                            y87 y87Var3 = s87Var32.g0;
                            d87 d87Var5 = y87Var3.d;
                            int i72 = y87Var3.x;
                            boolean z52 = y87Var3.b;
                            if (d87Var5.d != null && !z52) {
                                d87Var5.d = null;
                                n87Var3.e(false);
                                s87Var32.g(false, true);
                                s87Var32.l(true);
                                break;
                            } else if (n87Var3.v - n87Var3.u <= gg7.w1(i72).r4.f2.f()) {
                                z77 a2 = s87Var32.a(null);
                                if (a2 != null) {
                                    if (!n87Var3.w()) {
                                        d87Var5.e = 0;
                                        int min = Math.min(gg7.w1(i72).r4.f2.f(), nu1.d(a2));
                                        d87Var5.f = min;
                                        d87Var5.d = nu1.b(d87Var5.e, min, a2);
                                        View b62 = s87Var32.b();
                                        if (b62 instanceof hc2) {
                                            n87Var3.a0((hc2) b62, d87Var5.e, d87Var5.f);
                                        }
                                        if (!z52) {
                                            s87Var32.s.getSwipeBack().e(s87Var32.M);
                                        }
                                        s87Var32.g(true, true);
                                        break;
                                    } else {
                                        d87Var5.e = n87Var3.u;
                                        d87Var5.f = n87Var3.v;
                                        hte hteVar2 = n87Var3.W;
                                        d87Var5.d = nu1.b(d87Var5.e, d87Var5.f, s87Var32.a(hteVar2 != null ? ((hc2) hteVar2).getMessageObject() : null));
                                        y87Var3.b();
                                        y87Var3.a(true);
                                        break;
                                    }
                                }
                            } else {
                                s87Var32.f();
                                break;
                            }
                            break;
                        case 3:
                            s87Var32.g0.c(false);
                            break;
                        case 4:
                            s87Var32.g0.c(false);
                            break;
                        case 5:
                            s87Var32.g0.a(true);
                            break;
                        case 6:
                            y87 y87Var4 = s87Var32.g0;
                            if (!y87Var4.b) {
                                qs1 qs1Var = (qs1) y87Var4;
                                qs1Var.a(true);
                                wu1 wu1Var = qs1Var.L;
                                wu1Var.K5 = null;
                                wu1Var.I5 = null;
                                wu1Var.C5.f(null, null, wu1Var.q6, null);
                                wu1Var.L6();
                                break;
                            } else {
                                qs1 qs1Var2 = (qs1) y87Var4;
                                qs1Var2.a(true);
                                wu1 wu1Var2 = qs1Var2.L;
                                wu1Var2.I5 = null;
                                wu1Var2.uc(wu1Var2.K5);
                                break;
                            }
                        case 7:
                            s87Var32.g0.c(true);
                            break;
                        case 8:
                            s87Var32.g0.a(true);
                            break;
                        case 9:
                            qs1 qs1Var3 = (qs1) s87Var32.g0;
                            qs1Var3.a(true);
                            wu1 wu1Var3 = qs1Var3.L;
                            wu1Var3.C5.d(null, wu1Var3.q6);
                            wu1Var3.L6();
                            break;
                        case 10:
                            s87Var32.g0.a(true);
                            break;
                        case 11:
                            qs1 qs1Var4 = (qs1) s87Var32.g0;
                            qs1Var4.a(true);
                            wu1 wu1Var4 = qs1Var4.L;
                            wu1Var4.d6 = null;
                            xr1 xr1Var = wu1Var4.e0;
                            if (xr1Var != null) {
                                xr1Var.P3 = null;
                                xr1Var.Q3 = false;
                            }
                            d87 d87Var6 = wu1Var4.C5;
                            if (d87Var6 != null) {
                                i42 = ((e) wu1Var4).currentAccount;
                                z77 z77Var = wu1Var4.K5;
                                d87Var6.e(i42, null, null, z77Var == wu1Var4.q4 ? null : z77Var, wu1Var4.I5, wu1Var4.M5);
                            }
                            wu1Var4.L6();
                            break;
                        case 12:
                            d87 d87Var7 = s87Var32.g0.d;
                            if (d87Var7.o) {
                                boolean z6 = !d87Var7.q;
                                d87Var7.q = z6;
                                s87Var32.K.a(z6, true);
                                s87Var32.L.a(d87Var7.q, true);
                                if (s87Var32.r.e.size() > 0 && (facVar2 = ((z77) s87Var32.r.e.get(0)).k) != null && (mfcVar2 = facVar2.media) != null) {
                                    boolean z7 = d87Var7.q;
                                    mfcVar2.force_small_media = z7;
                                    mfcVar2.force_large_media = !z7;
                                }
                                if (s87Var32.r.f.size() > 0 && (facVar = ((z77) s87Var32.r.f.get(0)).k) != null && (mfcVar = facVar.media) != null) {
                                    boolean z8 = d87Var7.q;
                                    mfcVar.force_small_media = z8;
                                    mfcVar.force_large_media = !z8;
                                }
                                s87Var32.i();
                                s87Var32.b0 = true;
                                break;
                            }
                            break;
                        default:
                            d87 d87Var8 = s87Var32.g0.d;
                            boolean z9 = d87Var8.r;
                            d87Var8.r = !z9;
                            s87Var32.I.a(z9, true);
                            if (s87Var32.r.e.size() > 0 && (facVar4 = ((z77) s87Var32.r.e.get(0)).k) != null) {
                                facVar4.invert_media = d87Var8.r;
                            }
                            if (s87Var32.r.f.size() > 0 && (facVar3 = ((z77) s87Var32.r.f.get(0)).k) != null) {
                                facVar3.invert_media = d87Var8.r;
                            }
                            s87Var32.i();
                            s87Var32.b0 = true;
                            break;
                    }
                }
            });
            this.s.a(c8Var10, g2i.o(-1, 48));
            c8 c8Var11 = new c8(1, y87Var.J, context, false, true);
            c8Var11.k(rf6.M0(2131751285, null), R.drawable.msg_delete, null);
            int i11 = ave.k7;
            int i12 = ave.j7;
            c8Var11.c(i11, i12);
            final byte b16 = 9;
            c8Var11.setOnClickListener(new View.OnClickListener(this) { // from class: g87
                public final /* synthetic */ s87 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i42;
                    fac facVar;
                    mfc mfcVar;
                    fac facVar2;
                    mfc mfcVar2;
                    fac facVar3;
                    fac facVar4;
                    byte b52 = b16;
                    s87 s87Var32 = this.b;
                    switch (b52) {
                        case 0:
                            s87Var32.g0.d.d = null;
                            s87Var32.e.e(false);
                            s87Var32.g(false, false);
                            s87Var32.s.getSwipeBack().b(true);
                            break;
                        case 1:
                            n87 n87Var2 = s87Var32.e;
                            y87 y87Var2 = s87Var32.g0;
                            if (s87Var32.a(null) != null) {
                                if (n87Var2.v - n87Var2.u <= gg7.w1(y87Var2.x).r4.f2.f()) {
                                    hte hteVar = n87Var2.W;
                                    z77 a = s87Var32.a(hteVar != null ? ((hc2) hteVar).getMessageObject() : null);
                                    d87 d87Var4 = y87Var2.d;
                                    int i52 = n87Var2.u;
                                    d87Var4.e = i52;
                                    int i62 = n87Var2.v;
                                    d87Var4.f = i62;
                                    d87Var4.d = nu1.b(i52, i62, a);
                                    y87Var2.b();
                                    y87Var2.a(true);
                                    break;
                                } else {
                                    s87Var32.f();
                                    break;
                                }
                            }
                            break;
                        case 2:
                            n87 n87Var3 = s87Var32.e;
                            y87 y87Var3 = s87Var32.g0;
                            d87 d87Var5 = y87Var3.d;
                            int i72 = y87Var3.x;
                            boolean z52 = y87Var3.b;
                            if (d87Var5.d != null && !z52) {
                                d87Var5.d = null;
                                n87Var3.e(false);
                                s87Var32.g(false, true);
                                s87Var32.l(true);
                                break;
                            } else if (n87Var3.v - n87Var3.u <= gg7.w1(i72).r4.f2.f()) {
                                z77 a2 = s87Var32.a(null);
                                if (a2 != null) {
                                    if (!n87Var3.w()) {
                                        d87Var5.e = 0;
                                        int min = Math.min(gg7.w1(i72).r4.f2.f(), nu1.d(a2));
                                        d87Var5.f = min;
                                        d87Var5.d = nu1.b(d87Var5.e, min, a2);
                                        View b62 = s87Var32.b();
                                        if (b62 instanceof hc2) {
                                            n87Var3.a0((hc2) b62, d87Var5.e, d87Var5.f);
                                        }
                                        if (!z52) {
                                            s87Var32.s.getSwipeBack().e(s87Var32.M);
                                        }
                                        s87Var32.g(true, true);
                                        break;
                                    } else {
                                        d87Var5.e = n87Var3.u;
                                        d87Var5.f = n87Var3.v;
                                        hte hteVar2 = n87Var3.W;
                                        d87Var5.d = nu1.b(d87Var5.e, d87Var5.f, s87Var32.a(hteVar2 != null ? ((hc2) hteVar2).getMessageObject() : null));
                                        y87Var3.b();
                                        y87Var3.a(true);
                                        break;
                                    }
                                }
                            } else {
                                s87Var32.f();
                                break;
                            }
                            break;
                        case 3:
                            s87Var32.g0.c(false);
                            break;
                        case 4:
                            s87Var32.g0.c(false);
                            break;
                        case 5:
                            s87Var32.g0.a(true);
                            break;
                        case 6:
                            y87 y87Var4 = s87Var32.g0;
                            if (!y87Var4.b) {
                                qs1 qs1Var = (qs1) y87Var4;
                                qs1Var.a(true);
                                wu1 wu1Var = qs1Var.L;
                                wu1Var.K5 = null;
                                wu1Var.I5 = null;
                                wu1Var.C5.f(null, null, wu1Var.q6, null);
                                wu1Var.L6();
                                break;
                            } else {
                                qs1 qs1Var2 = (qs1) y87Var4;
                                qs1Var2.a(true);
                                wu1 wu1Var2 = qs1Var2.L;
                                wu1Var2.I5 = null;
                                wu1Var2.uc(wu1Var2.K5);
                                break;
                            }
                        case 7:
                            s87Var32.g0.c(true);
                            break;
                        case 8:
                            s87Var32.g0.a(true);
                            break;
                        case 9:
                            qs1 qs1Var3 = (qs1) s87Var32.g0;
                            qs1Var3.a(true);
                            wu1 wu1Var3 = qs1Var3.L;
                            wu1Var3.C5.d(null, wu1Var3.q6);
                            wu1Var3.L6();
                            break;
                        case 10:
                            s87Var32.g0.a(true);
                            break;
                        case 11:
                            qs1 qs1Var4 = (qs1) s87Var32.g0;
                            qs1Var4.a(true);
                            wu1 wu1Var4 = qs1Var4.L;
                            wu1Var4.d6 = null;
                            xr1 xr1Var = wu1Var4.e0;
                            if (xr1Var != null) {
                                xr1Var.P3 = null;
                                xr1Var.Q3 = false;
                            }
                            d87 d87Var6 = wu1Var4.C5;
                            if (d87Var6 != null) {
                                i42 = ((e) wu1Var4).currentAccount;
                                z77 z77Var = wu1Var4.K5;
                                d87Var6.e(i42, null, null, z77Var == wu1Var4.q4 ? null : z77Var, wu1Var4.I5, wu1Var4.M5);
                            }
                            wu1Var4.L6();
                            break;
                        case 12:
                            d87 d87Var7 = s87Var32.g0.d;
                            if (d87Var7.o) {
                                boolean z6 = !d87Var7.q;
                                d87Var7.q = z6;
                                s87Var32.K.a(z6, true);
                                s87Var32.L.a(d87Var7.q, true);
                                if (s87Var32.r.e.size() > 0 && (facVar2 = ((z77) s87Var32.r.e.get(0)).k) != null && (mfcVar2 = facVar2.media) != null) {
                                    boolean z7 = d87Var7.q;
                                    mfcVar2.force_small_media = z7;
                                    mfcVar2.force_large_media = !z7;
                                }
                                if (s87Var32.r.f.size() > 0 && (facVar = ((z77) s87Var32.r.f.get(0)).k) != null && (mfcVar = facVar.media) != null) {
                                    boolean z8 = d87Var7.q;
                                    mfcVar.force_small_media = z8;
                                    mfcVar.force_large_media = !z8;
                                }
                                s87Var32.i();
                                s87Var32.b0 = true;
                                break;
                            }
                            break;
                        default:
                            d87 d87Var8 = s87Var32.g0.d;
                            boolean z9 = d87Var8.r;
                            d87Var8.r = !z9;
                            s87Var32.I.a(z9, true);
                            if (s87Var32.r.e.size() > 0 && (facVar4 = ((z77) s87Var32.r.e.get(0)).k) != null) {
                                facVar4.invert_media = d87Var8.r;
                            }
                            if (s87Var32.r.f.size() > 0 && (facVar3 = ((z77) s87Var32.r.f.get(0)).k) != null) {
                                facVar3.invert_media = d87Var8.r;
                            }
                            s87Var32.i();
                            s87Var32.b0 = true;
                            break;
                    }
                }
            });
            c8Var11.i(0.12f, i12);
            this.s.a(c8Var11, g2i.o(-1, 48));
            x87 x87Var8 = x87Var;
            x87Var8.a(d87Var.k, false);
            x87 x87Var9 = x87Var2;
            s87 s87Var4 = this;
            x87Var8.setOnClickListener(new l87(this, z, context, x87Var9, x87Var8, (byte) 0));
            s87Var = s87Var4;
            if (x87Var9 != null) {
                x87Var9.setOnClickListener(new v05(s87Var4, x87Var9, x87Var8, (byte) 8));
                s87Var = s87Var4;
            }
        }
        context2 = context;
        s87Var2 = s87Var;
        i2 = s87Var2.a;
        if (i2 == 1) {
        }
        m = s87Var2.e.m(context2);
        s87Var2.d = m;
        m.setElevation(pm.M(8.0f));
        m.setOutlineProvider(viewOutlineProvider);
        if (m.getParent() instanceof ViewGroup) {
        }
        s87Var2.addView(m, g2i.d(-1, -1.0f, 51, 0.0f, a.getCurrentActionBarHeight() / pm.p, 0.0f, 0.0f));
        s87Var2.e.Q(s87Var2.f);
    }

    public final z77 a(z77 z77Var) {
        u77 u77Var;
        d87 d87Var = this.g0.d;
        b87 b87Var = d87Var.a;
        if (b87Var == null) {
            return null;
        }
        LongSparseArray longSparseArray = b87Var.d;
        if (longSparseArray == null || longSparseArray.size() <= 0 || (u77Var = (u77) d87Var.a.d.valueAt(0)) == null) {
            return (z77) d87Var.a.e.get(0);
        }
        if (u77Var.i) {
            if (z77Var != null) {
                return z77Var;
            }
            nu1 nu1Var = d87Var.d;
            if (nu1Var != null) {
                return nu1Var.a;
            }
        }
        return u77Var.h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final View b() {
        int i;
        View childAt;
        z77 a = a(null);
        if (a != null) {
            while (true) {
                pv pvVar = this.f;
                if (i >= pvVar.getChildCount()) {
                    break;
                }
                childAt = pvVar.getChildAt(i);
                yn5 yn5Var = (yn5) childAt;
                i = (yn5Var.getMessageObject() == null || !(yn5Var.getMessageObject() == a || yn5Var.getMessageObject().j1() == a.j1())) ? i + 1 : 0;
            }
            return childAt;
        }
        return null;
    }

    public final u77 c(z77 z77Var) {
        if (z77Var.h1() == 0) {
            return null;
        }
        u77 u77Var = (u77) this.r.d.get(z77Var.h1());
        if (u77Var == null || (u77Var.d.size() > 1 && u77Var.e(z77Var) != null)) {
            return u77Var;
        }
        return null;
    }

    public final boolean d(hc2 hc2Var) {
        z77 a;
        if (hc2Var == null || hc2Var.getMessageObject() == null || (a = a(null)) == null) {
            return false;
        }
        return hc2Var.getMessageObject() == a || hc2Var.getMessageObject().j1() == a.j1();
    }

    public final void e(float f, int i) {
        boolean z = this.g0.w;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        ca1 ca1Var = this.b;
        f87 f87Var = this.c;
        if (z) {
            f87Var.setTranslationY(0.0f);
            ca1Var.invalidateOutline();
            ca1Var.setTranslationY(0.0f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY(0.0f);
        } else {
            f87Var.setTranslationY(i);
            ca1Var.invalidateOutline();
            ca1Var.setTranslationY(f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((f + ca1Var.getMeasuredHeight()) - pm.M(2.0f));
        }
        float x = ca1Var.getX();
        lte lteVar = this.d;
        lteVar.setTranslationX(x);
        lteVar.setTranslationY(ca1Var.getY());
    }

    public final void f() {
        y87 y87Var = this.g0;
        new j41(y87Var, y87Var.J).I(R.raw.error, rf6.M0(2131745968, null), rf6.M0(2131745967, null)).j();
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
        m87 m87Var = this.x;
        m87 m87Var2 = this.w;
        if (!z2) {
            if (m87Var2 != null) {
                m87Var2.setAlpha(!z ? 1.0f : 0.0f);
                m87Var2.setVisibility(!z ? 0 : 4);
            }
            if (m87Var != null) {
                m87Var.setAlpha(z ? 1.0f : 0.0f);
                m87Var.setVisibility(z ? 0 : 4);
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
        if (m87Var2 != null) {
            m87Var2.setVisibility(0);
            arrayList.add(ObjectAnimator.ofFloat(m87Var2, (Property<m87, Float>) property, !z ? 1.0f : 0.0f));
        }
        if (m87Var != null) {
            m87Var.setVisibility(0);
            arrayList.add(ObjectAnimator.ofFloat(m87Var, (Property<m87, Float>) property, z ? 1.0f : 0.0f));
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
        this.T.setInterpolator(t43.h);
        this.T.addListener(new ij4(this, z, (byte) 13));
        this.T.start();
    }

    public final void h(hc2 hc2Var) {
        URLSpan uRLSpan;
        tcd tcdVar;
        if (this.a == 2) {
            d87 d87Var = this.g0.d;
            if (!d87Var.n && (uRLSpan = d87Var.w) != null && (tcdVar = d87Var.v) != null && !(tcdVar instanceof jdd)) {
                hc2Var.I3(uRLSpan);
                return;
            }
        }
        hc2Var.I3(null);
    }

    public final void i() {
        int i;
        y87 y87Var = this.g0;
        d87 d87Var = y87Var.d;
        p87 p87Var = this.h;
        if (p87Var.k()) {
            this.c0 = true;
            return;
        }
        for (int i2 = 0; i2 < this.r.f.size(); i2++) {
            z77 z77Var = (z77) this.r.f.get(i2);
            z77Var.M1 = true;
            z77Var.i2 = y87Var.a;
            boolean z = d87Var.k;
            fac facVar = z77Var.k;
            if (z) {
                i = facVar.flags & (-5);
                facVar.flags = i;
                z77Var.h2 = true;
            } else {
                i = facVar.flags | 4;
                facVar.flags = i;
                z77Var.h2 = false;
            }
            if (this.a == 2) {
                tcd tcdVar = d87Var.v;
                if (tcdVar != null) {
                    mfc mfcVar = facVar.media;
                    if (mfcVar == null || mfcVar.webpage != tcdVar) {
                        facVar.flags = i | 512;
                        facVar.media = new ogc();
                        mfc mfcVar2 = z77Var.k.media;
                        mfcVar2.webpage = d87Var.v;
                        boolean z2 = d87Var.q;
                        mfcVar2.force_large_media = !z2;
                        mfcVar2.force_small_media = z2;
                        mfcVar2.manual = true;
                        z77Var.y = null;
                        z77Var.p0();
                        z77Var.p0 = null;
                        z77Var.q0 = null;
                        z77Var.n0 = null;
                        z77Var.o0 = null;
                        z77Var.s0(true);
                        z77Var.L(true);
                    }
                } else {
                    facVar.flags = i & (-513);
                    facVar.media = null;
                }
            }
            if (d87Var.l) {
                z77Var.z = null;
            } else {
                z77Var.l0();
            }
            if (z77Var.g4()) {
                c87 c87Var = (c87) z77Var.k.media;
                c87Var.results.total_voters = d87Var.l ? 0 : c87Var.a;
            }
        }
        for (int i3 = 0; i3 < this.r.h.size(); i3++) {
            ((uoc) this.r.h.get(i3)).chosen = !d87Var.k;
        }
        for (int i4 = 0; i4 < this.r.d.size(); i4++) {
            p87Var.U((u77) this.r.d.valueAt(i4));
        }
        this.n.m(0, this.r.f.size());
    }

    public final void j() {
        final int i = this.V;
        final float f = this.W;
        y87 y87Var = this.g0;
        boolean z = y87Var.w;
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
            b87 b87Var = this.r;
            if (b87Var == null || i2 == 0 || i2 > b87Var.f.size()) {
                this.V = 0;
            } else {
                int d = c50.d(4.0f, measuredHeight, 0);
                this.V = d;
                this.V = Math.min(((pvVar.getMeasuredHeight() - this.V) + d) - ((int) ((((pm.q.y - (Build.VERSION.SDK_INT >= 35 ? pm.n : 0)) * 0.8f) - this.d0) - pm.M(8.0f))), this.V);
            }
            float x = vp1.x(getMeasuredHeight() - pm.M(16.0f), (this.b.getMeasuredHeight() - this.V) + (this.d0 - pm.M(8.0f)), 2.0f, pm.M(8.0f)) - this.V;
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
        ValueAnimator valueAnimator = y87Var.h;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        y87Var.h = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: h87
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                float f3 = 1.0f - floatValue;
                s87 s87Var = s87.this;
                int i5 = (int) ((s87Var.V * floatValue) + (i * f3));
                s87Var.a0 = i5;
                s87Var.e((s87Var.W * floatValue) + (f * f3), i5);
            }
        });
        y87Var.h.setDuration(250L);
        y87Var.h.setInterpolator(jb2.V);
        y87Var.h.addListener(new qg4((Object) this, (byte) 28));
        pm.i3(y87Var.H, 50L);
        this.a0 = i;
        e(f, i);
    }

    public final void k() {
        z77 z77Var;
        y87 y87Var = this.g0;
        d87 d87Var = y87Var.d;
        if (this.a == 0) {
            n87 n87Var = this.e;
            if (n87Var.v - n87Var.u <= gg7.w1(y87Var.x).r4.f2.f()) {
                hte hteVar = n87Var.W;
                z77 a = a(hteVar != null ? ((hc2) hteVar).getMessageObject() : null);
                if (d87Var.d != null && n87Var.w()) {
                    d87Var.e = n87Var.u;
                    d87Var.f = n87Var.v;
                    if (a != null) {
                        nu1 nu1Var = d87Var.d;
                        if (nu1Var.m || (z77Var = nu1Var.a) == null || z77Var.j1() != a.j1()) {
                            d87Var.d = nu1.b(d87Var.e, d87Var.f, a);
                            y87Var.b();
                        }
                    }
                }
                n87Var.e(false);
            }
        }
    }

    public final void l(boolean z) {
        y87 y87Var = this.g0;
        s8d s8dVar = y87Var.n;
        d87 d87Var = y87Var.d;
        iqb iqbVar = y87Var.r;
        f87 f87Var = this.c;
        int i = this.a;
        if (i == 1) {
            b87 b87Var = d87Var.b;
            f87Var.b(rf6.G(b87Var == null ? 0 : b87Var.g.size(), "PreviewForwardMessagesCount", new Object[0]), z);
            f87Var.a(!d87Var.h ? d87Var.m ? s8dVar != null ? rf6.a0("ForwardPreviewSendersNameVisible", null, 2131750497, uv2.m(0, s8dVar.first_name, s8dVar.last_name)) : (!gd2.T(iqbVar) || iqbVar.megagroup) ? rf6.M0(2131750495, null) : rf6.M0(2131750496, null) : s8dVar != null ? rf6.a0("ForwardPreviewSendersNameVisible", null, 2131750497, uv2.m(0, s8dVar.first_name, s8dVar.last_name)) : (!gd2.T(iqbVar) || iqbVar.megagroup) ? rf6.M0(2131750498, null) : rf6.M0(2131750499, null) : !d87Var.k ? s8dVar != null ? rf6.a0("ForwardPreviewSendersNameVisible", null, 2131750497, uv2.m(0, s8dVar.first_name, s8dVar.last_name)) : (!gd2.T(iqbVar) || iqbVar.megagroup) ? rf6.M0(2131750495, null) : rf6.M0(2131750496, null) : s8dVar != null ? rf6.a0("ForwardPreviewSendersNameHidden", null, 2131750500, uv2.m(0, s8dVar.first_name, s8dVar.last_name)) : (!gd2.T(iqbVar) || iqbVar.megagroup) ? rf6.M0(2131750498, null) : rf6.M0(2131750499, null), z);
        } else {
            if (i != 0) {
                if (i == 2) {
                    f87Var.b(rf6.M0(2131748154, null), z);
                    f87Var.a(rf6.M0(2131748155, null), z);
                    return;
                }
                return;
            }
            if (d87Var.d == null || !d87Var.a.j) {
                f87Var.b(rf6.M0(2131748151, null), z);
                f87Var.a(d87Var.a.j ? rf6.M0(2131748152, null) : "", z);
            } else {
                f87Var.b(rf6.M0(2131746413, null), z);
                f87Var.a(rf6.M0(2131746412, null), z);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.a == 0) {
            pm.e0(this.f, new i87(this, (byte) 0));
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
        y87 y87Var = this.g0;
        y87Var.w = z;
        this.d0 = 0;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0);
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(i, makeMeasureSpec);
        int i3 = this.d0;
        int measuredHeight = actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
        Rect rect = this.U;
        this.d0 = Math.max(i3, measuredHeight + rect.top + rect.bottom);
        ((ViewGroup.MarginLayoutParams) this.f.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        boolean z2 = y87Var.w;
        ca1 ca1Var = this.b;
        if (z2) {
            ca1Var.getLayoutParams().height = -1;
            ((ViewGroup.MarginLayoutParams) ca1Var.getLayoutParams()).topMargin = pm.M(8.0f);
            ((ViewGroup.MarginLayoutParams) ca1Var.getLayoutParams()).bottomMargin = pm.M(8.0f);
            ca1Var.getLayoutParams().width = (int) Math.min(View.MeasureSpec.getSize(i), Math.max(pm.M(340.0f), View.MeasureSpec.getSize(i) * 0.6f));
            actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams().height = -1;
        } else {
            ((ViewGroup.MarginLayoutParams) ca1Var.getLayoutParams()).topMargin = 0;
            ((ViewGroup.MarginLayoutParams) ca1Var.getLayoutParams()).bottomMargin = 0;
            ca1Var.getLayoutParams().height = (View.MeasureSpec.getSize(i2) - pm.M(6.0f)) - this.d0;
            if (ca1Var.getLayoutParams().height < View.MeasureSpec.getSize(i2) * 0.5f) {
                ca1Var.getLayoutParams().height = (int) (View.MeasureSpec.getSize(i2) * 0.5f);
            }
            ca1Var.getLayoutParams().width = -1;
            actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams().height = View.MeasureSpec.getSize(i2) - ca1Var.getLayoutParams().height;
        }
        int size = (View.MeasureSpec.getSize(i2) + View.MeasureSpec.getSize(i)) << 16;
        if (this.e0 != size) {
            for (int i4 = 0; i4 < this.r.f.size(); i4++) {
                z77 z77Var = (z77) this.r.f.get(i4);
                z77Var.e2 = y87Var.w ? ca1Var.getLayoutParams().width : View.MeasureSpec.getSize(i) - pm.M(16.0f);
                z77Var.S1 = false;
                z77Var.M1 = true;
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
