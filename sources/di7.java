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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class di7 extends FrameLayout {
    public static final /* synthetic */ int h0 = 0;
    public final c8 H;
    public final ii7 I;
    public final FrameLayout J;
    public final ii7 K;
    public final ii7 L;
    public final int M;
    public final fa7 N;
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
    public final tb1 b;
    public boolean b0;
    public final ph7 c;
    public boolean c0;
    public final sod d;
    public int d0;
    public final xh7 e;
    public int e0;
    public final cw f;
    public boolean f0;
    public final /* synthetic */ ji7 g0;
    public final zh7 h;
    public final jt n;
    public jh7 r;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout s;
    public final wh7 w;
    public final wh7 x;
    public final c8 y;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x06ce  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x06fc  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x06d3  */
    /* JADX WARN: Type inference failed for: r11v8, types: [android.view.View, org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5, types: [android.graphics.drawable.Drawable, java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r2v54, types: [android.view.View, c8] */
    /* JADX WARN: Type inference failed for: r2v55, types: [android.view.View, c8] */
    /* JADX WARN: Type inference failed for: r2v60, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r2v61, types: [android.view.View, c8] */
    /* JADX WARN: Type inference failed for: r2v62, types: [android.view.View, c8] */
    /* JADX WARN: Type inference failed for: r35v0, types: [android.view.KeyEvent$Callback, android.view.View, android.view.ViewGroup, android.widget.FrameLayout, di7, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v3, types: [android.view.View, android.view.ViewGroup, c5b, tb1] */
    /* JADX WARN: Type inference failed for: r3v6, types: [go0] */
    /* JADX WARN: Type inference failed for: r9v10, types: [android.view.ViewGroup] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public di7(ji7 ji7Var, Context context, int i) {
        super(r5);
        lh7 lh7Var;
        Context context2;
        di7 di7Var;
        boolean z;
        ii7 ii7Var;
        ii7 ii7Var2;
        ViewOutlineProvider viewOutlineProvider;
        di7 di7Var2;
        int i2;
        sod m;
        ?? r12;
        LinearLayout linearLayout;
        lh7 lh7Var2;
        boolean z2;
        Context context3 = context;
        this.g0 = ji7Var;
        byte b = 1;
        this.O = true;
        this.P = -1;
        this.Q = -1;
        final byte b2 = 0;
        this.R = false;
        this.U = new Rect();
        this.b0 = false;
        this.f0 = true;
        this.N = new fa7((Object) context3, (byte) 24);
        this.a = i;
        byte b3 = 10;
        setOnTouchListener(new c7(this, (byte) 10));
        ?? tb1Var = new tb1((byte) 6, context3, this);
        this.b = tb1Var;
        fi7 fi7Var = ji7Var.J;
        boolean z3 = ji7Var.b;
        lh7 lh7Var3 = ji7Var.d;
        Drawable m2 = ((ox1) fi7Var).m();
        if (((ox1) fi7Var).f == null) {
            int i3 = fqd.a;
        }
        tb1Var.O(m2);
        tb1Var.setOccupyStatusBar(false);
        tb1Var.setOutlineProvider(new yn0(this, (byte) 7));
        tb1Var.setClipToOutline(true);
        tb1Var.setElevation(an.M(4.0f));
        ph7 ph7Var = new ph7(context3, fi7Var);
        this.c = ph7Var;
        hrd.h(fqd.m8, fi7Var, ph7Var);
        xh7 xh7Var = new xh7(this);
        this.e = xh7Var;
        xh7Var.D = new ku1(this, b);
        cw cwVar = new cw(this, context3, fi7Var, (byte) 27);
        this.f = cwVar;
        zh7 zh7Var = new zh7(this, cwVar, fi7Var);
        this.h = zh7Var;
        cwVar.setItemAnimator(zh7Var);
        cwVar.setOnScrollListener(new ss2(this, (byte) 28));
        cwVar.setOnItemClickListener(new ai7(this));
        jt jtVar = new jt(this, (byte) 5);
        this.n = jtVar;
        cwVar.setAdapter(jtVar);
        cwVar.setPadding(0, an.M(4.0f), 0, an.M(4.0f));
        og7 og7Var = new og7(this, b);
        og7Var.O = new rt0(this, b3);
        cwVar.setClipToPadding(false);
        cwVar.setLayoutManager(og7Var);
        cwVar.i(new qm3((byte) 8));
        tb1Var.addView(cwVar);
        addView(tb1Var, hyg.d(-1, 400.0f, 0, 8.0f, 0.0f, 8.0f, 0.0f));
        tb1Var.addView(ph7Var, hyg.c(-2.0f, -1));
        ?? actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert2, 1, fi7Var, getContext());
        this.s = actionBarPopupWindow$ActionBarPopupWindowLayout;
        actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().setOnForegroundOpenFinished(new uh7(this, b));
        eo0 c = ji7Var.K.c(actionBarPopupWindow$ActionBarPopupWindowLayout, null, false);
        c.q(d0g.k(fi7Var));
        c.r(an.M(8.0f));
        c.V.e = true;
        c.s(an.M(12.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(c);
        addView(actionBarPopupWindow$ActionBarPopupWindowLayout, hyg.c(-2.0f, -2));
        if (i == 0) {
            jh7 jh7Var = lh7Var3.a;
            boolean z4 = lh7Var3.s;
            if (jh7Var != null) {
                if (!jh7Var.j || lh7Var3.i) {
                    r12 = 0;
                    lh7Var = lh7Var3;
                } else {
                    LinearLayout j = dd9.j(context3, 1);
                    if (z3) {
                        linearLayout = j;
                        lh7Var2 = lh7Var3;
                        z2 = true;
                    } else {
                        ?? r9 = j;
                        lh7Var2 = lh7Var3;
                        c8 c8Var = new c8(0, ji7Var.J, context3, true, false);
                        c8Var.k(oo6.M0(2131753710, null), R.drawable.msg_arrow_back, null);
                        c8Var.setOnClickListener(new View.OnClickListener(this) { // from class: qh7
                            public final /* synthetic */ di7 b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                int i4;
                                TLRPC.Message message;
                                TLRPC.MessageMedia messageMedia;
                                TLRPC.Message message2;
                                TLRPC.MessageMedia messageMedia2;
                                TLRPC.Message message3;
                                TLRPC.Message message4;
                                byte b4 = b2;
                                di7 di7Var3 = this.b;
                                switch (b4) {
                                    case 0:
                                        di7Var3.g0.d.d = null;
                                        di7Var3.e.e(false);
                                        di7Var3.g(false, false);
                                        di7Var3.s.getSwipeBack().b(true);
                                        break;
                                    case 1:
                                        xh7 xh7Var2 = di7Var3.e;
                                        ji7 ji7Var2 = di7Var3.g0;
                                        if (di7Var3.a(null) != null) {
                                            if (xh7Var2.v - xh7Var2.u <= wp7.w1(ji7Var2.x).r4.d2.f()) {
                                                ood oodVar = xh7Var2.W;
                                                hh7 a = di7Var3.a(oodVar != null ? ((vf2) oodVar).getMessageObject() : null);
                                                lh7 lh7Var4 = ji7Var2.d;
                                                int i5 = xh7Var2.u;
                                                lh7Var4.e = i5;
                                                int i6 = xh7Var2.v;
                                                lh7Var4.f = i6;
                                                lh7Var4.d = fx1.b(i5, i6, a);
                                                ji7Var2.b();
                                                ji7Var2.a(true);
                                                break;
                                            } else {
                                                di7Var3.f();
                                                break;
                                            }
                                        }
                                        break;
                                    case 2:
                                        xh7 xh7Var3 = di7Var3.e;
                                        ji7 ji7Var3 = di7Var3.g0;
                                        lh7 lh7Var5 = ji7Var3.d;
                                        int i7 = ji7Var3.x;
                                        boolean z5 = ji7Var3.b;
                                        if (lh7Var5.d != null && !z5) {
                                            lh7Var5.d = null;
                                            xh7Var3.e(false);
                                            di7Var3.g(false, true);
                                            di7Var3.l(true);
                                            break;
                                        } else if (xh7Var3.v - xh7Var3.u <= wp7.w1(i7).r4.d2.f()) {
                                            hh7 a2 = di7Var3.a(null);
                                            if (a2 != null) {
                                                if (!xh7Var3.w()) {
                                                    lh7Var5.e = 0;
                                                    int min = Math.min(wp7.w1(i7).r4.d2.f(), fx1.d(a2));
                                                    lh7Var5.f = min;
                                                    lh7Var5.d = fx1.b(lh7Var5.e, min, a2);
                                                    View b5 = di7Var3.b();
                                                    if (b5 instanceof vf2) {
                                                        xh7Var3.Z((vf2) b5, lh7Var5.e, lh7Var5.f);
                                                    }
                                                    if (!z5) {
                                                        di7Var3.s.getSwipeBack().e(di7Var3.M);
                                                    }
                                                    di7Var3.g(true, true);
                                                    break;
                                                } else {
                                                    lh7Var5.e = xh7Var3.u;
                                                    lh7Var5.f = xh7Var3.v;
                                                    ood oodVar2 = xh7Var3.W;
                                                    lh7Var5.d = fx1.b(lh7Var5.e, lh7Var5.f, di7Var3.a(oodVar2 != null ? ((vf2) oodVar2).getMessageObject() : null));
                                                    ji7Var3.b();
                                                    ji7Var3.a(true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            di7Var3.f();
                                            break;
                                        }
                                        break;
                                    case 3:
                                        di7Var3.g0.c(false);
                                        break;
                                    case 4:
                                        di7Var3.g0.c(false);
                                        break;
                                    case 5:
                                        di7Var3.g0.a(true);
                                        break;
                                    case 6:
                                        ji7 ji7Var4 = di7Var3.g0;
                                        if (!ji7Var4.b) {
                                            zu1 zu1Var = (zu1) ji7Var4;
                                            zu1Var.a(true);
                                            qx1 qx1Var = zu1Var.L;
                                            qx1Var.K5 = null;
                                            qx1Var.I5 = null;
                                            qx1Var.C5.f(null, null, qx1Var.q6, null);
                                            qx1Var.L6();
                                            break;
                                        } else {
                                            zu1 zu1Var2 = (zu1) ji7Var4;
                                            zu1Var2.a(true);
                                            qx1 qx1Var2 = zu1Var2.L;
                                            qx1Var2.I5 = null;
                                            qx1Var2.sc(qx1Var2.K5);
                                            break;
                                        }
                                    case 7:
                                        di7Var3.g0.c(true);
                                        break;
                                    case 8:
                                        di7Var3.g0.a(true);
                                        break;
                                    case 9:
                                        zu1 zu1Var3 = (zu1) di7Var3.g0;
                                        zu1Var3.a(true);
                                        qx1 qx1Var3 = zu1Var3.L;
                                        qx1Var3.C5.d(null, qx1Var3.q6);
                                        qx1Var3.L6();
                                        break;
                                    case 10:
                                        di7Var3.g0.a(true);
                                        break;
                                    case 11:
                                        zu1 zu1Var4 = (zu1) di7Var3.g0;
                                        zu1Var4.a(true);
                                        qx1 qx1Var4 = zu1Var4.L;
                                        qx1Var4.d6 = null;
                                        du1 du1Var = qx1Var4.e0;
                                        if (du1Var != null) {
                                            du1Var.P3 = null;
                                            du1Var.Q3 = false;
                                        }
                                        lh7 lh7Var6 = qx1Var4.C5;
                                        if (lh7Var6 != null) {
                                            i4 = ((e) qx1Var4).currentAccount;
                                            hh7 hh7Var = qx1Var4.K5;
                                            lh7Var6.e(i4, null, null, hh7Var == qx1Var4.q4 ? null : hh7Var, qx1Var4.I5, qx1Var4.M5);
                                        }
                                        qx1Var4.L6();
                                        break;
                                    case 12:
                                        lh7 lh7Var7 = di7Var3.g0.d;
                                        if (lh7Var7.o) {
                                            boolean z6 = !lh7Var7.q;
                                            lh7Var7.q = z6;
                                            di7Var3.K.a(z6, true);
                                            di7Var3.L.a(lh7Var7.q, true);
                                            if (di7Var3.r.e.size() > 0 && (message2 = ((hh7) di7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                                boolean z7 = lh7Var7.q;
                                                messageMedia2.force_small_media = z7;
                                                messageMedia2.force_large_media = !z7;
                                            }
                                            if (di7Var3.r.f.size() > 0 && (message = ((hh7) di7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                                boolean z8 = lh7Var7.q;
                                                messageMedia.force_small_media = z8;
                                                messageMedia.force_large_media = !z8;
                                            }
                                            di7Var3.i();
                                            di7Var3.b0 = true;
                                            break;
                                        }
                                        break;
                                    default:
                                        lh7 lh7Var8 = di7Var3.g0.d;
                                        boolean z9 = lh7Var8.r;
                                        lh7Var8.r = !z9;
                                        di7Var3.I.a(z9, true);
                                        if (di7Var3.r.e.size() > 0 && (message4 = ((hh7) di7Var3.r.e.get(0)).k) != null) {
                                            message4.invert_media = lh7Var8.r;
                                        }
                                        if (di7Var3.r.f.size() > 0 && (message3 = ((hh7) di7Var3.r.f.get(0)).k) != null) {
                                            message3.invert_media = lh7Var8.r;
                                        }
                                        di7Var3.i();
                                        di7Var3.b0 = true;
                                        break;
                                }
                            }
                        });
                        r9.addView(c8Var, hyg.o(-1, 48));
                        l8 l8Var = new l8(context3, fi7Var);
                        hrd.i(l8Var, hrd.K(0.06f, fqd.y8), fi7Var);
                        l8Var.setTag(R.id.fit_width_tag, 1);
                        r9.addView(l8Var, hyg.o(-1, 8));
                        c8 c8Var2 = new c8(0, ji7Var.J, context3, false, true);
                        c8Var2.k(oo6.M0(2131745994, null), R.drawable.menu_quote_specific, null);
                        z2 = true;
                        final boolean z5 = true ? 1 : 0;
                        c8Var2.setOnClickListener(new View.OnClickListener(this) { // from class: qh7
                            public final /* synthetic */ di7 b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                int i4;
                                TLRPC.Message message;
                                TLRPC.MessageMedia messageMedia;
                                TLRPC.Message message2;
                                TLRPC.MessageMedia messageMedia2;
                                TLRPC.Message message3;
                                TLRPC.Message message4;
                                byte b4 = z5;
                                di7 di7Var3 = this.b;
                                switch (b4) {
                                    case 0:
                                        di7Var3.g0.d.d = null;
                                        di7Var3.e.e(false);
                                        di7Var3.g(false, false);
                                        di7Var3.s.getSwipeBack().b(true);
                                        break;
                                    case 1:
                                        xh7 xh7Var2 = di7Var3.e;
                                        ji7 ji7Var2 = di7Var3.g0;
                                        if (di7Var3.a(null) != null) {
                                            if (xh7Var2.v - xh7Var2.u <= wp7.w1(ji7Var2.x).r4.d2.f()) {
                                                ood oodVar = xh7Var2.W;
                                                hh7 a = di7Var3.a(oodVar != null ? ((vf2) oodVar).getMessageObject() : null);
                                                lh7 lh7Var4 = ji7Var2.d;
                                                int i5 = xh7Var2.u;
                                                lh7Var4.e = i5;
                                                int i6 = xh7Var2.v;
                                                lh7Var4.f = i6;
                                                lh7Var4.d = fx1.b(i5, i6, a);
                                                ji7Var2.b();
                                                ji7Var2.a(true);
                                                break;
                                            } else {
                                                di7Var3.f();
                                                break;
                                            }
                                        }
                                        break;
                                    case 2:
                                        xh7 xh7Var3 = di7Var3.e;
                                        ji7 ji7Var3 = di7Var3.g0;
                                        lh7 lh7Var5 = ji7Var3.d;
                                        int i7 = ji7Var3.x;
                                        boolean z52 = ji7Var3.b;
                                        if (lh7Var5.d != null && !z52) {
                                            lh7Var5.d = null;
                                            xh7Var3.e(false);
                                            di7Var3.g(false, true);
                                            di7Var3.l(true);
                                            break;
                                        } else if (xh7Var3.v - xh7Var3.u <= wp7.w1(i7).r4.d2.f()) {
                                            hh7 a2 = di7Var3.a(null);
                                            if (a2 != null) {
                                                if (!xh7Var3.w()) {
                                                    lh7Var5.e = 0;
                                                    int min = Math.min(wp7.w1(i7).r4.d2.f(), fx1.d(a2));
                                                    lh7Var5.f = min;
                                                    lh7Var5.d = fx1.b(lh7Var5.e, min, a2);
                                                    View b5 = di7Var3.b();
                                                    if (b5 instanceof vf2) {
                                                        xh7Var3.Z((vf2) b5, lh7Var5.e, lh7Var5.f);
                                                    }
                                                    if (!z52) {
                                                        di7Var3.s.getSwipeBack().e(di7Var3.M);
                                                    }
                                                    di7Var3.g(true, true);
                                                    break;
                                                } else {
                                                    lh7Var5.e = xh7Var3.u;
                                                    lh7Var5.f = xh7Var3.v;
                                                    ood oodVar2 = xh7Var3.W;
                                                    lh7Var5.d = fx1.b(lh7Var5.e, lh7Var5.f, di7Var3.a(oodVar2 != null ? ((vf2) oodVar2).getMessageObject() : null));
                                                    ji7Var3.b();
                                                    ji7Var3.a(true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            di7Var3.f();
                                            break;
                                        }
                                        break;
                                    case 3:
                                        di7Var3.g0.c(false);
                                        break;
                                    case 4:
                                        di7Var3.g0.c(false);
                                        break;
                                    case 5:
                                        di7Var3.g0.a(true);
                                        break;
                                    case 6:
                                        ji7 ji7Var4 = di7Var3.g0;
                                        if (!ji7Var4.b) {
                                            zu1 zu1Var = (zu1) ji7Var4;
                                            zu1Var.a(true);
                                            qx1 qx1Var = zu1Var.L;
                                            qx1Var.K5 = null;
                                            qx1Var.I5 = null;
                                            qx1Var.C5.f(null, null, qx1Var.q6, null);
                                            qx1Var.L6();
                                            break;
                                        } else {
                                            zu1 zu1Var2 = (zu1) ji7Var4;
                                            zu1Var2.a(true);
                                            qx1 qx1Var2 = zu1Var2.L;
                                            qx1Var2.I5 = null;
                                            qx1Var2.sc(qx1Var2.K5);
                                            break;
                                        }
                                    case 7:
                                        di7Var3.g0.c(true);
                                        break;
                                    case 8:
                                        di7Var3.g0.a(true);
                                        break;
                                    case 9:
                                        zu1 zu1Var3 = (zu1) di7Var3.g0;
                                        zu1Var3.a(true);
                                        qx1 qx1Var3 = zu1Var3.L;
                                        qx1Var3.C5.d(null, qx1Var3.q6);
                                        qx1Var3.L6();
                                        break;
                                    case 10:
                                        di7Var3.g0.a(true);
                                        break;
                                    case 11:
                                        zu1 zu1Var4 = (zu1) di7Var3.g0;
                                        zu1Var4.a(true);
                                        qx1 qx1Var4 = zu1Var4.L;
                                        qx1Var4.d6 = null;
                                        du1 du1Var = qx1Var4.e0;
                                        if (du1Var != null) {
                                            du1Var.P3 = null;
                                            du1Var.Q3 = false;
                                        }
                                        lh7 lh7Var6 = qx1Var4.C5;
                                        if (lh7Var6 != null) {
                                            i4 = ((e) qx1Var4).currentAccount;
                                            hh7 hh7Var = qx1Var4.K5;
                                            lh7Var6.e(i4, null, null, hh7Var == qx1Var4.q4 ? null : hh7Var, qx1Var4.I5, qx1Var4.M5);
                                        }
                                        qx1Var4.L6();
                                        break;
                                    case 12:
                                        lh7 lh7Var7 = di7Var3.g0.d;
                                        if (lh7Var7.o) {
                                            boolean z6 = !lh7Var7.q;
                                            lh7Var7.q = z6;
                                            di7Var3.K.a(z6, true);
                                            di7Var3.L.a(lh7Var7.q, true);
                                            if (di7Var3.r.e.size() > 0 && (message2 = ((hh7) di7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                                boolean z7 = lh7Var7.q;
                                                messageMedia2.force_small_media = z7;
                                                messageMedia2.force_large_media = !z7;
                                            }
                                            if (di7Var3.r.f.size() > 0 && (message = ((hh7) di7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                                boolean z8 = lh7Var7.q;
                                                messageMedia.force_small_media = z8;
                                                messageMedia.force_large_media = !z8;
                                            }
                                            di7Var3.i();
                                            di7Var3.b0 = true;
                                            break;
                                        }
                                        break;
                                    default:
                                        lh7 lh7Var8 = di7Var3.g0.d;
                                        boolean z9 = lh7Var8.r;
                                        lh7Var8.r = !z9;
                                        di7Var3.I.a(z9, true);
                                        if (di7Var3.r.e.size() > 0 && (message4 = ((hh7) di7Var3.r.e.get(0)).k) != null) {
                                            message4.invert_media = lh7Var8.r;
                                        }
                                        if (di7Var3.r.f.size() > 0 && (message3 = ((hh7) di7Var3.r.f.get(0)).k) != null) {
                                            message3.invert_media = lh7Var8.r;
                                        }
                                        di7Var3.i();
                                        di7Var3.b0 = true;
                                        break;
                                }
                            }
                        });
                        r9.addView(c8Var2, hyg.o(-1, 48));
                        linearLayout = r9;
                    }
                    this.M = actionBarPopupWindow$ActionBarPopupWindowLayout.b(linearLayout);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().setStickToRight(z2);
                    FrameLayout frameLayout = new FrameLayout(context3);
                    r12 = 0;
                    wh7 wh7Var = new wh7(context, 1, true, false, ji7Var.J, (byte) 0);
                    this.w = wh7Var;
                    wh7Var.k(oo6.M0(z3 ? 2131745994 : 2131745209, null), R.drawable.menu_select_quote, null);
                    wh7 wh7Var2 = new wh7(context, 1, true, false, ji7Var.J, (byte) 1);
                    context3 = context;
                    this.x = wh7Var2;
                    wh7Var2.k(oo6.M0(2131751995, null), R.drawable.menu_quote_delete, null);
                    int i4 = fqd.C5;
                    f3a W = fqd.W(fqd.u0(i4, fi7Var), 6, 0);
                    drd M = hrd.M(i4);
                    frameLayout.setBackground(W);
                    hrd.j(frameLayout, W, null, M, fi7Var);
                    final byte b4 = 2;
                    frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: qh7
                        public final /* synthetic */ di7 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i42;
                            TLRPC.Message message;
                            TLRPC.MessageMedia messageMedia;
                            TLRPC.Message message2;
                            TLRPC.MessageMedia messageMedia2;
                            TLRPC.Message message3;
                            TLRPC.Message message4;
                            byte b42 = b4;
                            di7 di7Var3 = this.b;
                            switch (b42) {
                                case 0:
                                    di7Var3.g0.d.d = null;
                                    di7Var3.e.e(false);
                                    di7Var3.g(false, false);
                                    di7Var3.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    xh7 xh7Var2 = di7Var3.e;
                                    ji7 ji7Var2 = di7Var3.g0;
                                    if (di7Var3.a(null) != null) {
                                        if (xh7Var2.v - xh7Var2.u <= wp7.w1(ji7Var2.x).r4.d2.f()) {
                                            ood oodVar = xh7Var2.W;
                                            hh7 a = di7Var3.a(oodVar != null ? ((vf2) oodVar).getMessageObject() : null);
                                            lh7 lh7Var4 = ji7Var2.d;
                                            int i5 = xh7Var2.u;
                                            lh7Var4.e = i5;
                                            int i6 = xh7Var2.v;
                                            lh7Var4.f = i6;
                                            lh7Var4.d = fx1.b(i5, i6, a);
                                            ji7Var2.b();
                                            ji7Var2.a(true);
                                            break;
                                        } else {
                                            di7Var3.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    xh7 xh7Var3 = di7Var3.e;
                                    ji7 ji7Var3 = di7Var3.g0;
                                    lh7 lh7Var5 = ji7Var3.d;
                                    int i7 = ji7Var3.x;
                                    boolean z52 = ji7Var3.b;
                                    if (lh7Var5.d != null && !z52) {
                                        lh7Var5.d = null;
                                        xh7Var3.e(false);
                                        di7Var3.g(false, true);
                                        di7Var3.l(true);
                                        break;
                                    } else if (xh7Var3.v - xh7Var3.u <= wp7.w1(i7).r4.d2.f()) {
                                        hh7 a2 = di7Var3.a(null);
                                        if (a2 != null) {
                                            if (!xh7Var3.w()) {
                                                lh7Var5.e = 0;
                                                int min = Math.min(wp7.w1(i7).r4.d2.f(), fx1.d(a2));
                                                lh7Var5.f = min;
                                                lh7Var5.d = fx1.b(lh7Var5.e, min, a2);
                                                View b5 = di7Var3.b();
                                                if (b5 instanceof vf2) {
                                                    xh7Var3.Z((vf2) b5, lh7Var5.e, lh7Var5.f);
                                                }
                                                if (!z52) {
                                                    di7Var3.s.getSwipeBack().e(di7Var3.M);
                                                }
                                                di7Var3.g(true, true);
                                                break;
                                            } else {
                                                lh7Var5.e = xh7Var3.u;
                                                lh7Var5.f = xh7Var3.v;
                                                ood oodVar2 = xh7Var3.W;
                                                lh7Var5.d = fx1.b(lh7Var5.e, lh7Var5.f, di7Var3.a(oodVar2 != null ? ((vf2) oodVar2).getMessageObject() : null));
                                                ji7Var3.b();
                                                ji7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        di7Var3.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    di7Var3.g0.c(false);
                                    break;
                                case 4:
                                    di7Var3.g0.c(false);
                                    break;
                                case 5:
                                    di7Var3.g0.a(true);
                                    break;
                                case 6:
                                    ji7 ji7Var4 = di7Var3.g0;
                                    if (!ji7Var4.b) {
                                        zu1 zu1Var = (zu1) ji7Var4;
                                        zu1Var.a(true);
                                        qx1 qx1Var = zu1Var.L;
                                        qx1Var.K5 = null;
                                        qx1Var.I5 = null;
                                        qx1Var.C5.f(null, null, qx1Var.q6, null);
                                        qx1Var.L6();
                                        break;
                                    } else {
                                        zu1 zu1Var2 = (zu1) ji7Var4;
                                        zu1Var2.a(true);
                                        qx1 qx1Var2 = zu1Var2.L;
                                        qx1Var2.I5 = null;
                                        qx1Var2.sc(qx1Var2.K5);
                                        break;
                                    }
                                case 7:
                                    di7Var3.g0.c(true);
                                    break;
                                case 8:
                                    di7Var3.g0.a(true);
                                    break;
                                case 9:
                                    zu1 zu1Var3 = (zu1) di7Var3.g0;
                                    zu1Var3.a(true);
                                    qx1 qx1Var3 = zu1Var3.L;
                                    qx1Var3.C5.d(null, qx1Var3.q6);
                                    qx1Var3.L6();
                                    break;
                                case 10:
                                    di7Var3.g0.a(true);
                                    break;
                                case 11:
                                    zu1 zu1Var4 = (zu1) di7Var3.g0;
                                    zu1Var4.a(true);
                                    qx1 qx1Var4 = zu1Var4.L;
                                    qx1Var4.d6 = null;
                                    du1 du1Var = qx1Var4.e0;
                                    if (du1Var != null) {
                                        du1Var.P3 = null;
                                        du1Var.Q3 = false;
                                    }
                                    lh7 lh7Var6 = qx1Var4.C5;
                                    if (lh7Var6 != null) {
                                        i42 = ((e) qx1Var4).currentAccount;
                                        hh7 hh7Var = qx1Var4.K5;
                                        lh7Var6.e(i42, null, null, hh7Var == qx1Var4.q4 ? null : hh7Var, qx1Var4.I5, qx1Var4.M5);
                                    }
                                    qx1Var4.L6();
                                    break;
                                case 12:
                                    lh7 lh7Var7 = di7Var3.g0.d;
                                    if (lh7Var7.o) {
                                        boolean z6 = !lh7Var7.q;
                                        lh7Var7.q = z6;
                                        di7Var3.K.a(z6, true);
                                        di7Var3.L.a(lh7Var7.q, true);
                                        if (di7Var3.r.e.size() > 0 && (message2 = ((hh7) di7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z7 = lh7Var7.q;
                                            messageMedia2.force_small_media = z7;
                                            messageMedia2.force_large_media = !z7;
                                        }
                                        if (di7Var3.r.f.size() > 0 && (message = ((hh7) di7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z8 = lh7Var7.q;
                                            messageMedia.force_small_media = z8;
                                            messageMedia.force_large_media = !z8;
                                        }
                                        di7Var3.i();
                                        di7Var3.b0 = true;
                                        break;
                                    }
                                    break;
                                default:
                                    lh7 lh7Var8 = di7Var3.g0.d;
                                    boolean z9 = lh7Var8.r;
                                    lh7Var8.r = !z9;
                                    di7Var3.I.a(z9, true);
                                    if (di7Var3.r.e.size() > 0 && (message4 = ((hh7) di7Var3.r.e.get(0)).k) != null) {
                                        message4.invert_media = lh7Var8.r;
                                    }
                                    if (di7Var3.r.f.size() > 0 && (message3 = ((hh7) di7Var3.r.f.get(0)).k) != null) {
                                        message3.invert_media = lh7Var8.r;
                                    }
                                    di7Var3.i();
                                    di7Var3.b0 = true;
                                    break;
                            }
                        }
                    });
                    frameLayout.addView(wh7Var, hyg.c(48.0f, -1));
                    frameLayout.addView(wh7Var2, hyg.c(48.0f, -1));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout, hyg.o(-1, 48));
                    lh7Var = lh7Var2;
                }
                if (!lh7Var.t && !z4 && !lh7Var.u) {
                    ?? frameLayout2 = new FrameLayout(context3);
                    ?? c8Var3 = new c8(1, ji7Var.J, context3, false, false);
                    this.y = c8Var3;
                    c8Var3.k(oo6.M0(2131745815, r12), R.drawable.msg_forward_replace, r12);
                    final byte b5 = 3;
                    c8Var3.setOnClickListener(new View.OnClickListener(this) { // from class: qh7
                        public final /* synthetic */ di7 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i42;
                            TLRPC.Message message;
                            TLRPC.MessageMedia messageMedia;
                            TLRPC.Message message2;
                            TLRPC.MessageMedia messageMedia2;
                            TLRPC.Message message3;
                            TLRPC.Message message4;
                            byte b42 = b5;
                            di7 di7Var3 = this.b;
                            switch (b42) {
                                case 0:
                                    di7Var3.g0.d.d = null;
                                    di7Var3.e.e(false);
                                    di7Var3.g(false, false);
                                    di7Var3.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    xh7 xh7Var2 = di7Var3.e;
                                    ji7 ji7Var2 = di7Var3.g0;
                                    if (di7Var3.a(null) != null) {
                                        if (xh7Var2.v - xh7Var2.u <= wp7.w1(ji7Var2.x).r4.d2.f()) {
                                            ood oodVar = xh7Var2.W;
                                            hh7 a = di7Var3.a(oodVar != null ? ((vf2) oodVar).getMessageObject() : null);
                                            lh7 lh7Var4 = ji7Var2.d;
                                            int i5 = xh7Var2.u;
                                            lh7Var4.e = i5;
                                            int i6 = xh7Var2.v;
                                            lh7Var4.f = i6;
                                            lh7Var4.d = fx1.b(i5, i6, a);
                                            ji7Var2.b();
                                            ji7Var2.a(true);
                                            break;
                                        } else {
                                            di7Var3.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    xh7 xh7Var3 = di7Var3.e;
                                    ji7 ji7Var3 = di7Var3.g0;
                                    lh7 lh7Var5 = ji7Var3.d;
                                    int i7 = ji7Var3.x;
                                    boolean z52 = ji7Var3.b;
                                    if (lh7Var5.d != null && !z52) {
                                        lh7Var5.d = null;
                                        xh7Var3.e(false);
                                        di7Var3.g(false, true);
                                        di7Var3.l(true);
                                        break;
                                    } else if (xh7Var3.v - xh7Var3.u <= wp7.w1(i7).r4.d2.f()) {
                                        hh7 a2 = di7Var3.a(null);
                                        if (a2 != null) {
                                            if (!xh7Var3.w()) {
                                                lh7Var5.e = 0;
                                                int min = Math.min(wp7.w1(i7).r4.d2.f(), fx1.d(a2));
                                                lh7Var5.f = min;
                                                lh7Var5.d = fx1.b(lh7Var5.e, min, a2);
                                                View b52 = di7Var3.b();
                                                if (b52 instanceof vf2) {
                                                    xh7Var3.Z((vf2) b52, lh7Var5.e, lh7Var5.f);
                                                }
                                                if (!z52) {
                                                    di7Var3.s.getSwipeBack().e(di7Var3.M);
                                                }
                                                di7Var3.g(true, true);
                                                break;
                                            } else {
                                                lh7Var5.e = xh7Var3.u;
                                                lh7Var5.f = xh7Var3.v;
                                                ood oodVar2 = xh7Var3.W;
                                                lh7Var5.d = fx1.b(lh7Var5.e, lh7Var5.f, di7Var3.a(oodVar2 != null ? ((vf2) oodVar2).getMessageObject() : null));
                                                ji7Var3.b();
                                                ji7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        di7Var3.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    di7Var3.g0.c(false);
                                    break;
                                case 4:
                                    di7Var3.g0.c(false);
                                    break;
                                case 5:
                                    di7Var3.g0.a(true);
                                    break;
                                case 6:
                                    ji7 ji7Var4 = di7Var3.g0;
                                    if (!ji7Var4.b) {
                                        zu1 zu1Var = (zu1) ji7Var4;
                                        zu1Var.a(true);
                                        qx1 qx1Var = zu1Var.L;
                                        qx1Var.K5 = null;
                                        qx1Var.I5 = null;
                                        qx1Var.C5.f(null, null, qx1Var.q6, null);
                                        qx1Var.L6();
                                        break;
                                    } else {
                                        zu1 zu1Var2 = (zu1) ji7Var4;
                                        zu1Var2.a(true);
                                        qx1 qx1Var2 = zu1Var2.L;
                                        qx1Var2.I5 = null;
                                        qx1Var2.sc(qx1Var2.K5);
                                        break;
                                    }
                                case 7:
                                    di7Var3.g0.c(true);
                                    break;
                                case 8:
                                    di7Var3.g0.a(true);
                                    break;
                                case 9:
                                    zu1 zu1Var3 = (zu1) di7Var3.g0;
                                    zu1Var3.a(true);
                                    qx1 qx1Var3 = zu1Var3.L;
                                    qx1Var3.C5.d(null, qx1Var3.q6);
                                    qx1Var3.L6();
                                    break;
                                case 10:
                                    di7Var3.g0.a(true);
                                    break;
                                case 11:
                                    zu1 zu1Var4 = (zu1) di7Var3.g0;
                                    zu1Var4.a(true);
                                    qx1 qx1Var4 = zu1Var4.L;
                                    qx1Var4.d6 = null;
                                    du1 du1Var = qx1Var4.e0;
                                    if (du1Var != null) {
                                        du1Var.P3 = null;
                                        du1Var.Q3 = false;
                                    }
                                    lh7 lh7Var6 = qx1Var4.C5;
                                    if (lh7Var6 != null) {
                                        i42 = ((e) qx1Var4).currentAccount;
                                        hh7 hh7Var = qx1Var4.K5;
                                        lh7Var6.e(i42, null, null, hh7Var == qx1Var4.q4 ? null : hh7Var, qx1Var4.I5, qx1Var4.M5);
                                    }
                                    qx1Var4.L6();
                                    break;
                                case 12:
                                    lh7 lh7Var7 = di7Var3.g0.d;
                                    if (lh7Var7.o) {
                                        boolean z6 = !lh7Var7.q;
                                        lh7Var7.q = z6;
                                        di7Var3.K.a(z6, true);
                                        di7Var3.L.a(lh7Var7.q, true);
                                        if (di7Var3.r.e.size() > 0 && (message2 = ((hh7) di7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z7 = lh7Var7.q;
                                            messageMedia2.force_small_media = z7;
                                            messageMedia2.force_large_media = !z7;
                                        }
                                        if (di7Var3.r.f.size() > 0 && (message = ((hh7) di7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z8 = lh7Var7.q;
                                            messageMedia.force_small_media = z8;
                                            messageMedia.force_large_media = !z8;
                                        }
                                        di7Var3.i();
                                        di7Var3.b0 = true;
                                        break;
                                    }
                                    break;
                                default:
                                    lh7 lh7Var8 = di7Var3.g0.d;
                                    boolean z9 = lh7Var8.r;
                                    lh7Var8.r = !z9;
                                    di7Var3.I.a(z9, true);
                                    if (di7Var3.r.e.size() > 0 && (message4 = ((hh7) di7Var3.r.e.get(0)).k) != null) {
                                        message4.invert_media = lh7Var8.r;
                                    }
                                    if (di7Var3.r.f.size() > 0 && (message3 = ((hh7) di7Var3.r.f.get(0)).k) != null) {
                                        message3.invert_media = lh7Var8.r;
                                    }
                                    di7Var3.i();
                                    di7Var3.b0 = true;
                                    break;
                            }
                        }
                    });
                    context3 = context;
                    ?? c8Var4 = new c8(1, ji7Var.J, context3, false, false);
                    this.H = c8Var4;
                    c8Var4.k(oo6.M0(2131745992, r12), R.drawable.msg_forward_replace, r12);
                    final byte b6 = 4;
                    c8Var4.setOnClickListener(new View.OnClickListener(this) { // from class: qh7
                        public final /* synthetic */ di7 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i42;
                            TLRPC.Message message;
                            TLRPC.MessageMedia messageMedia;
                            TLRPC.Message message2;
                            TLRPC.MessageMedia messageMedia2;
                            TLRPC.Message message3;
                            TLRPC.Message message4;
                            byte b42 = b6;
                            di7 di7Var3 = this.b;
                            switch (b42) {
                                case 0:
                                    di7Var3.g0.d.d = null;
                                    di7Var3.e.e(false);
                                    di7Var3.g(false, false);
                                    di7Var3.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    xh7 xh7Var2 = di7Var3.e;
                                    ji7 ji7Var2 = di7Var3.g0;
                                    if (di7Var3.a(null) != null) {
                                        if (xh7Var2.v - xh7Var2.u <= wp7.w1(ji7Var2.x).r4.d2.f()) {
                                            ood oodVar = xh7Var2.W;
                                            hh7 a = di7Var3.a(oodVar != null ? ((vf2) oodVar).getMessageObject() : null);
                                            lh7 lh7Var4 = ji7Var2.d;
                                            int i5 = xh7Var2.u;
                                            lh7Var4.e = i5;
                                            int i6 = xh7Var2.v;
                                            lh7Var4.f = i6;
                                            lh7Var4.d = fx1.b(i5, i6, a);
                                            ji7Var2.b();
                                            ji7Var2.a(true);
                                            break;
                                        } else {
                                            di7Var3.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    xh7 xh7Var3 = di7Var3.e;
                                    ji7 ji7Var3 = di7Var3.g0;
                                    lh7 lh7Var5 = ji7Var3.d;
                                    int i7 = ji7Var3.x;
                                    boolean z52 = ji7Var3.b;
                                    if (lh7Var5.d != null && !z52) {
                                        lh7Var5.d = null;
                                        xh7Var3.e(false);
                                        di7Var3.g(false, true);
                                        di7Var3.l(true);
                                        break;
                                    } else if (xh7Var3.v - xh7Var3.u <= wp7.w1(i7).r4.d2.f()) {
                                        hh7 a2 = di7Var3.a(null);
                                        if (a2 != null) {
                                            if (!xh7Var3.w()) {
                                                lh7Var5.e = 0;
                                                int min = Math.min(wp7.w1(i7).r4.d2.f(), fx1.d(a2));
                                                lh7Var5.f = min;
                                                lh7Var5.d = fx1.b(lh7Var5.e, min, a2);
                                                View b52 = di7Var3.b();
                                                if (b52 instanceof vf2) {
                                                    xh7Var3.Z((vf2) b52, lh7Var5.e, lh7Var5.f);
                                                }
                                                if (!z52) {
                                                    di7Var3.s.getSwipeBack().e(di7Var3.M);
                                                }
                                                di7Var3.g(true, true);
                                                break;
                                            } else {
                                                lh7Var5.e = xh7Var3.u;
                                                lh7Var5.f = xh7Var3.v;
                                                ood oodVar2 = xh7Var3.W;
                                                lh7Var5.d = fx1.b(lh7Var5.e, lh7Var5.f, di7Var3.a(oodVar2 != null ? ((vf2) oodVar2).getMessageObject() : null));
                                                ji7Var3.b();
                                                ji7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        di7Var3.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    di7Var3.g0.c(false);
                                    break;
                                case 4:
                                    di7Var3.g0.c(false);
                                    break;
                                case 5:
                                    di7Var3.g0.a(true);
                                    break;
                                case 6:
                                    ji7 ji7Var4 = di7Var3.g0;
                                    if (!ji7Var4.b) {
                                        zu1 zu1Var = (zu1) ji7Var4;
                                        zu1Var.a(true);
                                        qx1 qx1Var = zu1Var.L;
                                        qx1Var.K5 = null;
                                        qx1Var.I5 = null;
                                        qx1Var.C5.f(null, null, qx1Var.q6, null);
                                        qx1Var.L6();
                                        break;
                                    } else {
                                        zu1 zu1Var2 = (zu1) ji7Var4;
                                        zu1Var2.a(true);
                                        qx1 qx1Var2 = zu1Var2.L;
                                        qx1Var2.I5 = null;
                                        qx1Var2.sc(qx1Var2.K5);
                                        break;
                                    }
                                case 7:
                                    di7Var3.g0.c(true);
                                    break;
                                case 8:
                                    di7Var3.g0.a(true);
                                    break;
                                case 9:
                                    zu1 zu1Var3 = (zu1) di7Var3.g0;
                                    zu1Var3.a(true);
                                    qx1 qx1Var3 = zu1Var3.L;
                                    qx1Var3.C5.d(null, qx1Var3.q6);
                                    qx1Var3.L6();
                                    break;
                                case 10:
                                    di7Var3.g0.a(true);
                                    break;
                                case 11:
                                    zu1 zu1Var4 = (zu1) di7Var3.g0;
                                    zu1Var4.a(true);
                                    qx1 qx1Var4 = zu1Var4.L;
                                    qx1Var4.d6 = null;
                                    du1 du1Var = qx1Var4.e0;
                                    if (du1Var != null) {
                                        du1Var.P3 = null;
                                        du1Var.Q3 = false;
                                    }
                                    lh7 lh7Var6 = qx1Var4.C5;
                                    if (lh7Var6 != null) {
                                        i42 = ((e) qx1Var4).currentAccount;
                                        hh7 hh7Var = qx1Var4.K5;
                                        lh7Var6.e(i42, null, null, hh7Var == qx1Var4.q4 ? null : hh7Var, qx1Var4.I5, qx1Var4.M5);
                                    }
                                    qx1Var4.L6();
                                    break;
                                case 12:
                                    lh7 lh7Var7 = di7Var3.g0.d;
                                    if (lh7Var7.o) {
                                        boolean z6 = !lh7Var7.q;
                                        lh7Var7.q = z6;
                                        di7Var3.K.a(z6, true);
                                        di7Var3.L.a(lh7Var7.q, true);
                                        if (di7Var3.r.e.size() > 0 && (message2 = ((hh7) di7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z7 = lh7Var7.q;
                                            messageMedia2.force_small_media = z7;
                                            messageMedia2.force_large_media = !z7;
                                        }
                                        if (di7Var3.r.f.size() > 0 && (message = ((hh7) di7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z8 = lh7Var7.q;
                                            messageMedia.force_small_media = z8;
                                            messageMedia.force_large_media = !z8;
                                        }
                                        di7Var3.i();
                                        di7Var3.b0 = true;
                                        break;
                                    }
                                    break;
                                default:
                                    lh7 lh7Var8 = di7Var3.g0.d;
                                    boolean z9 = lh7Var8.r;
                                    lh7Var8.r = !z9;
                                    di7Var3.I.a(z9, true);
                                    if (di7Var3.r.e.size() > 0 && (message4 = ((hh7) di7Var3.r.e.get(0)).k) != null) {
                                        message4.invert_media = lh7Var8.r;
                                    }
                                    if (di7Var3.r.f.size() > 0 && (message3 = ((hh7) di7Var3.r.f.get(0)).k) != null) {
                                        message3.invert_media = lh7Var8.r;
                                    }
                                    di7Var3.i();
                                    di7Var3.b0 = true;
                                    break;
                            }
                        }
                    });
                    frameLayout2.addView(c8Var4, hyg.c(48.0f, -1));
                    frameLayout2.addView(c8Var3, hyg.c(48.0f, -1));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout2, hyg.o(-1, 48));
                }
                if (!z4 && !lh7Var.u) {
                    l8 l8Var2 = new l8(context3, fi7Var);
                    hrd.i(l8Var2, hrd.K(0.06f, fqd.y8), fi7Var);
                    l8Var2.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var2, hyg.o(-1, 8));
                }
                g(lh7Var.d != null, false);
                ?? c8Var5 = new c8(1, ji7Var.J, context3, false, false);
                c8Var5.k(oo6.M0(2131754171, r12), R.drawable.msg_select, r12);
                final byte b7 = 5;
                c8Var5.setOnClickListener(new View.OnClickListener(this) { // from class: qh7
                    public final /* synthetic */ di7 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i42;
                        TLRPC.Message message;
                        TLRPC.MessageMedia messageMedia;
                        TLRPC.Message message2;
                        TLRPC.MessageMedia messageMedia2;
                        TLRPC.Message message3;
                        TLRPC.Message message4;
                        byte b42 = b7;
                        di7 di7Var3 = this.b;
                        switch (b42) {
                            case 0:
                                di7Var3.g0.d.d = null;
                                di7Var3.e.e(false);
                                di7Var3.g(false, false);
                                di7Var3.s.getSwipeBack().b(true);
                                break;
                            case 1:
                                xh7 xh7Var2 = di7Var3.e;
                                ji7 ji7Var2 = di7Var3.g0;
                                if (di7Var3.a(null) != null) {
                                    if (xh7Var2.v - xh7Var2.u <= wp7.w1(ji7Var2.x).r4.d2.f()) {
                                        ood oodVar = xh7Var2.W;
                                        hh7 a = di7Var3.a(oodVar != null ? ((vf2) oodVar).getMessageObject() : null);
                                        lh7 lh7Var4 = ji7Var2.d;
                                        int i5 = xh7Var2.u;
                                        lh7Var4.e = i5;
                                        int i6 = xh7Var2.v;
                                        lh7Var4.f = i6;
                                        lh7Var4.d = fx1.b(i5, i6, a);
                                        ji7Var2.b();
                                        ji7Var2.a(true);
                                        break;
                                    } else {
                                        di7Var3.f();
                                        break;
                                    }
                                }
                                break;
                            case 2:
                                xh7 xh7Var3 = di7Var3.e;
                                ji7 ji7Var3 = di7Var3.g0;
                                lh7 lh7Var5 = ji7Var3.d;
                                int i7 = ji7Var3.x;
                                boolean z52 = ji7Var3.b;
                                if (lh7Var5.d != null && !z52) {
                                    lh7Var5.d = null;
                                    xh7Var3.e(false);
                                    di7Var3.g(false, true);
                                    di7Var3.l(true);
                                    break;
                                } else if (xh7Var3.v - xh7Var3.u <= wp7.w1(i7).r4.d2.f()) {
                                    hh7 a2 = di7Var3.a(null);
                                    if (a2 != null) {
                                        if (!xh7Var3.w()) {
                                            lh7Var5.e = 0;
                                            int min = Math.min(wp7.w1(i7).r4.d2.f(), fx1.d(a2));
                                            lh7Var5.f = min;
                                            lh7Var5.d = fx1.b(lh7Var5.e, min, a2);
                                            View b52 = di7Var3.b();
                                            if (b52 instanceof vf2) {
                                                xh7Var3.Z((vf2) b52, lh7Var5.e, lh7Var5.f);
                                            }
                                            if (!z52) {
                                                di7Var3.s.getSwipeBack().e(di7Var3.M);
                                            }
                                            di7Var3.g(true, true);
                                            break;
                                        } else {
                                            lh7Var5.e = xh7Var3.u;
                                            lh7Var5.f = xh7Var3.v;
                                            ood oodVar2 = xh7Var3.W;
                                            lh7Var5.d = fx1.b(lh7Var5.e, lh7Var5.f, di7Var3.a(oodVar2 != null ? ((vf2) oodVar2).getMessageObject() : null));
                                            ji7Var3.b();
                                            ji7Var3.a(true);
                                            break;
                                        }
                                    }
                                } else {
                                    di7Var3.f();
                                    break;
                                }
                                break;
                            case 3:
                                di7Var3.g0.c(false);
                                break;
                            case 4:
                                di7Var3.g0.c(false);
                                break;
                            case 5:
                                di7Var3.g0.a(true);
                                break;
                            case 6:
                                ji7 ji7Var4 = di7Var3.g0;
                                if (!ji7Var4.b) {
                                    zu1 zu1Var = (zu1) ji7Var4;
                                    zu1Var.a(true);
                                    qx1 qx1Var = zu1Var.L;
                                    qx1Var.K5 = null;
                                    qx1Var.I5 = null;
                                    qx1Var.C5.f(null, null, qx1Var.q6, null);
                                    qx1Var.L6();
                                    break;
                                } else {
                                    zu1 zu1Var2 = (zu1) ji7Var4;
                                    zu1Var2.a(true);
                                    qx1 qx1Var2 = zu1Var2.L;
                                    qx1Var2.I5 = null;
                                    qx1Var2.sc(qx1Var2.K5);
                                    break;
                                }
                            case 7:
                                di7Var3.g0.c(true);
                                break;
                            case 8:
                                di7Var3.g0.a(true);
                                break;
                            case 9:
                                zu1 zu1Var3 = (zu1) di7Var3.g0;
                                zu1Var3.a(true);
                                qx1 qx1Var3 = zu1Var3.L;
                                qx1Var3.C5.d(null, qx1Var3.q6);
                                qx1Var3.L6();
                                break;
                            case 10:
                                di7Var3.g0.a(true);
                                break;
                            case 11:
                                zu1 zu1Var4 = (zu1) di7Var3.g0;
                                zu1Var4.a(true);
                                qx1 qx1Var4 = zu1Var4.L;
                                qx1Var4.d6 = null;
                                du1 du1Var = qx1Var4.e0;
                                if (du1Var != null) {
                                    du1Var.P3 = null;
                                    du1Var.Q3 = false;
                                }
                                lh7 lh7Var6 = qx1Var4.C5;
                                if (lh7Var6 != null) {
                                    i42 = ((e) qx1Var4).currentAccount;
                                    hh7 hh7Var = qx1Var4.K5;
                                    lh7Var6.e(i42, null, null, hh7Var == qx1Var4.q4 ? null : hh7Var, qx1Var4.I5, qx1Var4.M5);
                                }
                                qx1Var4.L6();
                                break;
                            case 12:
                                lh7 lh7Var7 = di7Var3.g0.d;
                                if (lh7Var7.o) {
                                    boolean z6 = !lh7Var7.q;
                                    lh7Var7.q = z6;
                                    di7Var3.K.a(z6, true);
                                    di7Var3.L.a(lh7Var7.q, true);
                                    if (di7Var3.r.e.size() > 0 && (message2 = ((hh7) di7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                        boolean z7 = lh7Var7.q;
                                        messageMedia2.force_small_media = z7;
                                        messageMedia2.force_large_media = !z7;
                                    }
                                    if (di7Var3.r.f.size() > 0 && (message = ((hh7) di7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                        boolean z8 = lh7Var7.q;
                                        messageMedia.force_small_media = z8;
                                        messageMedia.force_large_media = !z8;
                                    }
                                    di7Var3.i();
                                    di7Var3.b0 = true;
                                    break;
                                }
                                break;
                            default:
                                lh7 lh7Var8 = di7Var3.g0.d;
                                boolean z9 = lh7Var8.r;
                                lh7Var8.r = !z9;
                                di7Var3.I.a(z9, true);
                                if (di7Var3.r.e.size() > 0 && (message4 = ((hh7) di7Var3.r.e.get(0)).k) != null) {
                                    message4.invert_media = lh7Var8.r;
                                }
                                if (di7Var3.r.f.size() > 0 && (message3 = ((hh7) di7Var3.r.f.get(0)).k) != null) {
                                    message3.invert_media = lh7Var8.r;
                                }
                                di7Var3.i();
                                di7Var3.b0 = true;
                                break;
                        }
                    }
                });
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var5, hyg.o(-1, 48));
                ?? c8Var6 = new c8(1, ji7Var.J, context, false, true);
                c8Var6.k(oo6.M0(z3 ? 2131751283 : 2131751282, r12), R.drawable.msg_delete, r12);
                int i5 = fqd.k7;
                int i6 = fqd.j7;
                c8Var6.c(i5, i6);
                c8Var6.i(0.12f, i6);
                final byte b8 = 6;
                c8Var6.setOnClickListener(new View.OnClickListener(this) { // from class: qh7
                    public final /* synthetic */ di7 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i42;
                        TLRPC.Message message;
                        TLRPC.MessageMedia messageMedia;
                        TLRPC.Message message2;
                        TLRPC.MessageMedia messageMedia2;
                        TLRPC.Message message3;
                        TLRPC.Message message4;
                        byte b42 = b8;
                        di7 di7Var3 = this.b;
                        switch (b42) {
                            case 0:
                                di7Var3.g0.d.d = null;
                                di7Var3.e.e(false);
                                di7Var3.g(false, false);
                                di7Var3.s.getSwipeBack().b(true);
                                break;
                            case 1:
                                xh7 xh7Var2 = di7Var3.e;
                                ji7 ji7Var2 = di7Var3.g0;
                                if (di7Var3.a(null) != null) {
                                    if (xh7Var2.v - xh7Var2.u <= wp7.w1(ji7Var2.x).r4.d2.f()) {
                                        ood oodVar = xh7Var2.W;
                                        hh7 a = di7Var3.a(oodVar != null ? ((vf2) oodVar).getMessageObject() : null);
                                        lh7 lh7Var4 = ji7Var2.d;
                                        int i52 = xh7Var2.u;
                                        lh7Var4.e = i52;
                                        int i62 = xh7Var2.v;
                                        lh7Var4.f = i62;
                                        lh7Var4.d = fx1.b(i52, i62, a);
                                        ji7Var2.b();
                                        ji7Var2.a(true);
                                        break;
                                    } else {
                                        di7Var3.f();
                                        break;
                                    }
                                }
                                break;
                            case 2:
                                xh7 xh7Var3 = di7Var3.e;
                                ji7 ji7Var3 = di7Var3.g0;
                                lh7 lh7Var5 = ji7Var3.d;
                                int i7 = ji7Var3.x;
                                boolean z52 = ji7Var3.b;
                                if (lh7Var5.d != null && !z52) {
                                    lh7Var5.d = null;
                                    xh7Var3.e(false);
                                    di7Var3.g(false, true);
                                    di7Var3.l(true);
                                    break;
                                } else if (xh7Var3.v - xh7Var3.u <= wp7.w1(i7).r4.d2.f()) {
                                    hh7 a2 = di7Var3.a(null);
                                    if (a2 != null) {
                                        if (!xh7Var3.w()) {
                                            lh7Var5.e = 0;
                                            int min = Math.min(wp7.w1(i7).r4.d2.f(), fx1.d(a2));
                                            lh7Var5.f = min;
                                            lh7Var5.d = fx1.b(lh7Var5.e, min, a2);
                                            View b52 = di7Var3.b();
                                            if (b52 instanceof vf2) {
                                                xh7Var3.Z((vf2) b52, lh7Var5.e, lh7Var5.f);
                                            }
                                            if (!z52) {
                                                di7Var3.s.getSwipeBack().e(di7Var3.M);
                                            }
                                            di7Var3.g(true, true);
                                            break;
                                        } else {
                                            lh7Var5.e = xh7Var3.u;
                                            lh7Var5.f = xh7Var3.v;
                                            ood oodVar2 = xh7Var3.W;
                                            lh7Var5.d = fx1.b(lh7Var5.e, lh7Var5.f, di7Var3.a(oodVar2 != null ? ((vf2) oodVar2).getMessageObject() : null));
                                            ji7Var3.b();
                                            ji7Var3.a(true);
                                            break;
                                        }
                                    }
                                } else {
                                    di7Var3.f();
                                    break;
                                }
                                break;
                            case 3:
                                di7Var3.g0.c(false);
                                break;
                            case 4:
                                di7Var3.g0.c(false);
                                break;
                            case 5:
                                di7Var3.g0.a(true);
                                break;
                            case 6:
                                ji7 ji7Var4 = di7Var3.g0;
                                if (!ji7Var4.b) {
                                    zu1 zu1Var = (zu1) ji7Var4;
                                    zu1Var.a(true);
                                    qx1 qx1Var = zu1Var.L;
                                    qx1Var.K5 = null;
                                    qx1Var.I5 = null;
                                    qx1Var.C5.f(null, null, qx1Var.q6, null);
                                    qx1Var.L6();
                                    break;
                                } else {
                                    zu1 zu1Var2 = (zu1) ji7Var4;
                                    zu1Var2.a(true);
                                    qx1 qx1Var2 = zu1Var2.L;
                                    qx1Var2.I5 = null;
                                    qx1Var2.sc(qx1Var2.K5);
                                    break;
                                }
                            case 7:
                                di7Var3.g0.c(true);
                                break;
                            case 8:
                                di7Var3.g0.a(true);
                                break;
                            case 9:
                                zu1 zu1Var3 = (zu1) di7Var3.g0;
                                zu1Var3.a(true);
                                qx1 qx1Var3 = zu1Var3.L;
                                qx1Var3.C5.d(null, qx1Var3.q6);
                                qx1Var3.L6();
                                break;
                            case 10:
                                di7Var3.g0.a(true);
                                break;
                            case 11:
                                zu1 zu1Var4 = (zu1) di7Var3.g0;
                                zu1Var4.a(true);
                                qx1 qx1Var4 = zu1Var4.L;
                                qx1Var4.d6 = null;
                                du1 du1Var = qx1Var4.e0;
                                if (du1Var != null) {
                                    du1Var.P3 = null;
                                    du1Var.Q3 = false;
                                }
                                lh7 lh7Var6 = qx1Var4.C5;
                                if (lh7Var6 != null) {
                                    i42 = ((e) qx1Var4).currentAccount;
                                    hh7 hh7Var = qx1Var4.K5;
                                    lh7Var6.e(i42, null, null, hh7Var == qx1Var4.q4 ? null : hh7Var, qx1Var4.I5, qx1Var4.M5);
                                }
                                qx1Var4.L6();
                                break;
                            case 12:
                                lh7 lh7Var7 = di7Var3.g0.d;
                                if (lh7Var7.o) {
                                    boolean z6 = !lh7Var7.q;
                                    lh7Var7.q = z6;
                                    di7Var3.K.a(z6, true);
                                    di7Var3.L.a(lh7Var7.q, true);
                                    if (di7Var3.r.e.size() > 0 && (message2 = ((hh7) di7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                        boolean z7 = lh7Var7.q;
                                        messageMedia2.force_small_media = z7;
                                        messageMedia2.force_large_media = !z7;
                                    }
                                    if (di7Var3.r.f.size() > 0 && (message = ((hh7) di7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                        boolean z8 = lh7Var7.q;
                                        messageMedia.force_small_media = z8;
                                        messageMedia.force_large_media = !z8;
                                    }
                                    di7Var3.i();
                                    di7Var3.b0 = true;
                                    break;
                                }
                                break;
                            default:
                                lh7 lh7Var8 = di7Var3.g0.d;
                                boolean z9 = lh7Var8.r;
                                lh7Var8.r = !z9;
                                di7Var3.I.a(z9, true);
                                if (di7Var3.r.e.size() > 0 && (message4 = ((hh7) di7Var3.r.e.get(0)).k) != null) {
                                    message4.invert_media = lh7Var8.r;
                                }
                                if (di7Var3.r.f.size() > 0 && (message3 = ((hh7) di7Var3.r.f.get(0)).k) != null) {
                                    message3.invert_media = lh7Var8.r;
                                }
                                di7Var3.i();
                                di7Var3.b0 = true;
                                break;
                        }
                    }
                });
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var6, hyg.o(-1, 48));
                context2 = context;
                di7Var2 = this;
                viewOutlineProvider = r12;
                i2 = di7Var2.a;
                if (i2 == 1) {
                    di7Var2.r = lh7Var.b;
                } else if (i2 == 0) {
                    di7Var2.r = lh7Var.a;
                } else if (i2 == 2) {
                    di7Var2.r = lh7Var.c;
                }
                m = di7Var2.e.m(context2);
                di7Var2.d = m;
                m.setElevation(an.M(8.0f));
                m.setOutlineProvider(viewOutlineProvider);
                if (m.getParent() instanceof ViewGroup) {
                    ((ViewGroup) m.getParent()).removeView(m);
                }
                di7Var2.addView(m, hyg.d(-1, -1.0f, 51, 0.0f, a.getCurrentActionBarHeight() / an.p, 0.0f, 0.0f));
                di7Var2.e.Q(di7Var2.f);
            }
        }
        lh7Var = lh7Var3;
        if (i != 1 || lh7Var.b == null) {
            final di7 di7Var3 = this;
            di7Var = di7Var3;
            if (i == 2) {
                di7Var = di7Var3;
                if (lh7Var.c != null) {
                    ii7 ii7Var3 = new ii7(context, R.raw.position_below, oo6.M0(2131748566, null), R.raw.position_above, oo6.M0(2131748562, null), ji7Var.J);
                    di7Var3.I = ii7Var3;
                    ii7Var3.a(!lh7Var.r, false);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(ii7Var3, hyg.o(-1, 48));
                    FrameLayout frameLayout3 = new FrameLayout(context);
                    di7Var3.J = frameLayout3;
                    int i7 = fqd.C5;
                    f3a W2 = fqd.W(fqd.u0(i7, fi7Var), 0, 0);
                    drd M2 = hrd.M(i7);
                    frameLayout3.setBackground(W2);
                    hrd.j(frameLayout3, W2, null, M2, fi7Var);
                    ii7 ii7Var4 = new ii7(context, R.raw.media_shrink, oo6.M0(2131748538, null), R.raw.media_enlarge, oo6.M0(2131748537, null), ji7Var.J);
                    di7Var3.K = ii7Var4;
                    ii7Var4.setBackground(null);
                    ii7Var4.setVisibility(lh7Var.p ? 4 : 0);
                    frameLayout3.addView(ii7Var4, hyg.o(-1, 48));
                    ii7 ii7Var5 = new ii7(context, R.raw.media_shrink, oo6.M0(2131748524, null), R.raw.media_enlarge, oo6.M0(2131748523, null), ji7Var.J);
                    di7Var3.L = ii7Var5;
                    ii7Var5.setBackground(null);
                    ii7Var5.setVisibility(!lh7Var.p ? 4 : 0);
                    frameLayout3.setAlpha(lh7Var.o ? 1.0f : 0.5f);
                    frameLayout3.addView(ii7Var5, hyg.o(-1, 48));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout3, hyg.o(-1, 48));
                    frameLayout3.setVisibility((!lh7Var.n || lh7Var.o) ? 0 : 8);
                    ii7Var4.a(lh7Var.q, false);
                    ii7Var5.a(lh7Var.q, false);
                    l8 l8Var3 = new l8(context, fi7Var);
                    hrd.i(l8Var3, hrd.K(0.06f, fqd.y8), fi7Var);
                    l8Var3.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var3, hyg.o(-1, 8));
                    c8 c8Var7 = new c8(1, ji7Var.J, context, false, false);
                    c8Var7.k(oo6.M0(2131754171, null), R.drawable.msg_select, null);
                    final byte b9 = 10;
                    c8Var7.setOnClickListener(new View.OnClickListener(di7Var3) { // from class: qh7
                        public final /* synthetic */ di7 b;

                        {
                            this.b = di7Var3;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i42;
                            TLRPC.Message message;
                            TLRPC.MessageMedia messageMedia;
                            TLRPC.Message message2;
                            TLRPC.MessageMedia messageMedia2;
                            TLRPC.Message message3;
                            TLRPC.Message message4;
                            byte b42 = b9;
                            di7 di7Var32 = this.b;
                            switch (b42) {
                                case 0:
                                    di7Var32.g0.d.d = null;
                                    di7Var32.e.e(false);
                                    di7Var32.g(false, false);
                                    di7Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    xh7 xh7Var2 = di7Var32.e;
                                    ji7 ji7Var2 = di7Var32.g0;
                                    if (di7Var32.a(null) != null) {
                                        if (xh7Var2.v - xh7Var2.u <= wp7.w1(ji7Var2.x).r4.d2.f()) {
                                            ood oodVar = xh7Var2.W;
                                            hh7 a = di7Var32.a(oodVar != null ? ((vf2) oodVar).getMessageObject() : null);
                                            lh7 lh7Var4 = ji7Var2.d;
                                            int i52 = xh7Var2.u;
                                            lh7Var4.e = i52;
                                            int i62 = xh7Var2.v;
                                            lh7Var4.f = i62;
                                            lh7Var4.d = fx1.b(i52, i62, a);
                                            ji7Var2.b();
                                            ji7Var2.a(true);
                                            break;
                                        } else {
                                            di7Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    xh7 xh7Var3 = di7Var32.e;
                                    ji7 ji7Var3 = di7Var32.g0;
                                    lh7 lh7Var5 = ji7Var3.d;
                                    int i72 = ji7Var3.x;
                                    boolean z52 = ji7Var3.b;
                                    if (lh7Var5.d != null && !z52) {
                                        lh7Var5.d = null;
                                        xh7Var3.e(false);
                                        di7Var32.g(false, true);
                                        di7Var32.l(true);
                                        break;
                                    } else if (xh7Var3.v - xh7Var3.u <= wp7.w1(i72).r4.d2.f()) {
                                        hh7 a2 = di7Var32.a(null);
                                        if (a2 != null) {
                                            if (!xh7Var3.w()) {
                                                lh7Var5.e = 0;
                                                int min = Math.min(wp7.w1(i72).r4.d2.f(), fx1.d(a2));
                                                lh7Var5.f = min;
                                                lh7Var5.d = fx1.b(lh7Var5.e, min, a2);
                                                View b52 = di7Var32.b();
                                                if (b52 instanceof vf2) {
                                                    xh7Var3.Z((vf2) b52, lh7Var5.e, lh7Var5.f);
                                                }
                                                if (!z52) {
                                                    di7Var32.s.getSwipeBack().e(di7Var32.M);
                                                }
                                                di7Var32.g(true, true);
                                                break;
                                            } else {
                                                lh7Var5.e = xh7Var3.u;
                                                lh7Var5.f = xh7Var3.v;
                                                ood oodVar2 = xh7Var3.W;
                                                lh7Var5.d = fx1.b(lh7Var5.e, lh7Var5.f, di7Var32.a(oodVar2 != null ? ((vf2) oodVar2).getMessageObject() : null));
                                                ji7Var3.b();
                                                ji7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        di7Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    di7Var32.g0.c(false);
                                    break;
                                case 4:
                                    di7Var32.g0.c(false);
                                    break;
                                case 5:
                                    di7Var32.g0.a(true);
                                    break;
                                case 6:
                                    ji7 ji7Var4 = di7Var32.g0;
                                    if (!ji7Var4.b) {
                                        zu1 zu1Var = (zu1) ji7Var4;
                                        zu1Var.a(true);
                                        qx1 qx1Var = zu1Var.L;
                                        qx1Var.K5 = null;
                                        qx1Var.I5 = null;
                                        qx1Var.C5.f(null, null, qx1Var.q6, null);
                                        qx1Var.L6();
                                        break;
                                    } else {
                                        zu1 zu1Var2 = (zu1) ji7Var4;
                                        zu1Var2.a(true);
                                        qx1 qx1Var2 = zu1Var2.L;
                                        qx1Var2.I5 = null;
                                        qx1Var2.sc(qx1Var2.K5);
                                        break;
                                    }
                                case 7:
                                    di7Var32.g0.c(true);
                                    break;
                                case 8:
                                    di7Var32.g0.a(true);
                                    break;
                                case 9:
                                    zu1 zu1Var3 = (zu1) di7Var32.g0;
                                    zu1Var3.a(true);
                                    qx1 qx1Var3 = zu1Var3.L;
                                    qx1Var3.C5.d(null, qx1Var3.q6);
                                    qx1Var3.L6();
                                    break;
                                case 10:
                                    di7Var32.g0.a(true);
                                    break;
                                case 11:
                                    zu1 zu1Var4 = (zu1) di7Var32.g0;
                                    zu1Var4.a(true);
                                    qx1 qx1Var4 = zu1Var4.L;
                                    qx1Var4.d6 = null;
                                    du1 du1Var = qx1Var4.e0;
                                    if (du1Var != null) {
                                        du1Var.P3 = null;
                                        du1Var.Q3 = false;
                                    }
                                    lh7 lh7Var6 = qx1Var4.C5;
                                    if (lh7Var6 != null) {
                                        i42 = ((e) qx1Var4).currentAccount;
                                        hh7 hh7Var = qx1Var4.K5;
                                        lh7Var6.e(i42, null, null, hh7Var == qx1Var4.q4 ? null : hh7Var, qx1Var4.I5, qx1Var4.M5);
                                    }
                                    qx1Var4.L6();
                                    break;
                                case 12:
                                    lh7 lh7Var7 = di7Var32.g0.d;
                                    if (lh7Var7.o) {
                                        boolean z6 = !lh7Var7.q;
                                        lh7Var7.q = z6;
                                        di7Var32.K.a(z6, true);
                                        di7Var32.L.a(lh7Var7.q, true);
                                        if (di7Var32.r.e.size() > 0 && (message2 = ((hh7) di7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z7 = lh7Var7.q;
                                            messageMedia2.force_small_media = z7;
                                            messageMedia2.force_large_media = !z7;
                                        }
                                        if (di7Var32.r.f.size() > 0 && (message = ((hh7) di7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z8 = lh7Var7.q;
                                            messageMedia.force_small_media = z8;
                                            messageMedia.force_large_media = !z8;
                                        }
                                        di7Var32.i();
                                        di7Var32.b0 = true;
                                        break;
                                    }
                                    break;
                                default:
                                    lh7 lh7Var8 = di7Var32.g0.d;
                                    boolean z9 = lh7Var8.r;
                                    lh7Var8.r = !z9;
                                    di7Var32.I.a(z9, true);
                                    if (di7Var32.r.e.size() > 0 && (message4 = ((hh7) di7Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = lh7Var8.r;
                                    }
                                    if (di7Var32.r.f.size() > 0 && (message3 = ((hh7) di7Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = lh7Var8.r;
                                    }
                                    di7Var32.i();
                                    di7Var32.b0 = true;
                                    break;
                            }
                        }
                    });
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var7, hyg.o(-1, 48));
                    c8 c8Var8 = new c8(1, ji7Var.J, context, false, true);
                    context2 = context;
                    c8Var8.k(oo6.M0(2131751284, null), R.drawable.msg_delete, null);
                    int i8 = fqd.k7;
                    int i9 = fqd.j7;
                    c8Var8.c(i8, i9);
                    final byte b10 = 11;
                    c8Var8.setOnClickListener(new View.OnClickListener(di7Var3) { // from class: qh7
                        public final /* synthetic */ di7 b;

                        {
                            this.b = di7Var3;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i42;
                            TLRPC.Message message;
                            TLRPC.MessageMedia messageMedia;
                            TLRPC.Message message2;
                            TLRPC.MessageMedia messageMedia2;
                            TLRPC.Message message3;
                            TLRPC.Message message4;
                            byte b42 = b10;
                            di7 di7Var32 = this.b;
                            switch (b42) {
                                case 0:
                                    di7Var32.g0.d.d = null;
                                    di7Var32.e.e(false);
                                    di7Var32.g(false, false);
                                    di7Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    xh7 xh7Var2 = di7Var32.e;
                                    ji7 ji7Var2 = di7Var32.g0;
                                    if (di7Var32.a(null) != null) {
                                        if (xh7Var2.v - xh7Var2.u <= wp7.w1(ji7Var2.x).r4.d2.f()) {
                                            ood oodVar = xh7Var2.W;
                                            hh7 a = di7Var32.a(oodVar != null ? ((vf2) oodVar).getMessageObject() : null);
                                            lh7 lh7Var4 = ji7Var2.d;
                                            int i52 = xh7Var2.u;
                                            lh7Var4.e = i52;
                                            int i62 = xh7Var2.v;
                                            lh7Var4.f = i62;
                                            lh7Var4.d = fx1.b(i52, i62, a);
                                            ji7Var2.b();
                                            ji7Var2.a(true);
                                            break;
                                        } else {
                                            di7Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    xh7 xh7Var3 = di7Var32.e;
                                    ji7 ji7Var3 = di7Var32.g0;
                                    lh7 lh7Var5 = ji7Var3.d;
                                    int i72 = ji7Var3.x;
                                    boolean z52 = ji7Var3.b;
                                    if (lh7Var5.d != null && !z52) {
                                        lh7Var5.d = null;
                                        xh7Var3.e(false);
                                        di7Var32.g(false, true);
                                        di7Var32.l(true);
                                        break;
                                    } else if (xh7Var3.v - xh7Var3.u <= wp7.w1(i72).r4.d2.f()) {
                                        hh7 a2 = di7Var32.a(null);
                                        if (a2 != null) {
                                            if (!xh7Var3.w()) {
                                                lh7Var5.e = 0;
                                                int min = Math.min(wp7.w1(i72).r4.d2.f(), fx1.d(a2));
                                                lh7Var5.f = min;
                                                lh7Var5.d = fx1.b(lh7Var5.e, min, a2);
                                                View b52 = di7Var32.b();
                                                if (b52 instanceof vf2) {
                                                    xh7Var3.Z((vf2) b52, lh7Var5.e, lh7Var5.f);
                                                }
                                                if (!z52) {
                                                    di7Var32.s.getSwipeBack().e(di7Var32.M);
                                                }
                                                di7Var32.g(true, true);
                                                break;
                                            } else {
                                                lh7Var5.e = xh7Var3.u;
                                                lh7Var5.f = xh7Var3.v;
                                                ood oodVar2 = xh7Var3.W;
                                                lh7Var5.d = fx1.b(lh7Var5.e, lh7Var5.f, di7Var32.a(oodVar2 != null ? ((vf2) oodVar2).getMessageObject() : null));
                                                ji7Var3.b();
                                                ji7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        di7Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    di7Var32.g0.c(false);
                                    break;
                                case 4:
                                    di7Var32.g0.c(false);
                                    break;
                                case 5:
                                    di7Var32.g0.a(true);
                                    break;
                                case 6:
                                    ji7 ji7Var4 = di7Var32.g0;
                                    if (!ji7Var4.b) {
                                        zu1 zu1Var = (zu1) ji7Var4;
                                        zu1Var.a(true);
                                        qx1 qx1Var = zu1Var.L;
                                        qx1Var.K5 = null;
                                        qx1Var.I5 = null;
                                        qx1Var.C5.f(null, null, qx1Var.q6, null);
                                        qx1Var.L6();
                                        break;
                                    } else {
                                        zu1 zu1Var2 = (zu1) ji7Var4;
                                        zu1Var2.a(true);
                                        qx1 qx1Var2 = zu1Var2.L;
                                        qx1Var2.I5 = null;
                                        qx1Var2.sc(qx1Var2.K5);
                                        break;
                                    }
                                case 7:
                                    di7Var32.g0.c(true);
                                    break;
                                case 8:
                                    di7Var32.g0.a(true);
                                    break;
                                case 9:
                                    zu1 zu1Var3 = (zu1) di7Var32.g0;
                                    zu1Var3.a(true);
                                    qx1 qx1Var3 = zu1Var3.L;
                                    qx1Var3.C5.d(null, qx1Var3.q6);
                                    qx1Var3.L6();
                                    break;
                                case 10:
                                    di7Var32.g0.a(true);
                                    break;
                                case 11:
                                    zu1 zu1Var4 = (zu1) di7Var32.g0;
                                    zu1Var4.a(true);
                                    qx1 qx1Var4 = zu1Var4.L;
                                    qx1Var4.d6 = null;
                                    du1 du1Var = qx1Var4.e0;
                                    if (du1Var != null) {
                                        du1Var.P3 = null;
                                        du1Var.Q3 = false;
                                    }
                                    lh7 lh7Var6 = qx1Var4.C5;
                                    if (lh7Var6 != null) {
                                        i42 = ((e) qx1Var4).currentAccount;
                                        hh7 hh7Var = qx1Var4.K5;
                                        lh7Var6.e(i42, null, null, hh7Var == qx1Var4.q4 ? null : hh7Var, qx1Var4.I5, qx1Var4.M5);
                                    }
                                    qx1Var4.L6();
                                    break;
                                case 12:
                                    lh7 lh7Var7 = di7Var32.g0.d;
                                    if (lh7Var7.o) {
                                        boolean z6 = !lh7Var7.q;
                                        lh7Var7.q = z6;
                                        di7Var32.K.a(z6, true);
                                        di7Var32.L.a(lh7Var7.q, true);
                                        if (di7Var32.r.e.size() > 0 && (message2 = ((hh7) di7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z7 = lh7Var7.q;
                                            messageMedia2.force_small_media = z7;
                                            messageMedia2.force_large_media = !z7;
                                        }
                                        if (di7Var32.r.f.size() > 0 && (message = ((hh7) di7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z8 = lh7Var7.q;
                                            messageMedia.force_small_media = z8;
                                            messageMedia.force_large_media = !z8;
                                        }
                                        di7Var32.i();
                                        di7Var32.b0 = true;
                                        break;
                                    }
                                    break;
                                default:
                                    lh7 lh7Var8 = di7Var32.g0.d;
                                    boolean z9 = lh7Var8.r;
                                    lh7Var8.r = !z9;
                                    di7Var32.I.a(z9, true);
                                    if (di7Var32.r.e.size() > 0 && (message4 = ((hh7) di7Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = lh7Var8.r;
                                    }
                                    if (di7Var32.r.f.size() > 0 && (message3 = ((hh7) di7Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = lh7Var8.r;
                                    }
                                    di7Var32.i();
                                    di7Var32.b0 = true;
                                    break;
                            }
                        }
                    });
                    c8Var8.i(0.12f, i9);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var8, hyg.o(-1, 48));
                    final byte b11 = 12;
                    frameLayout3.setOnClickListener(new View.OnClickListener(di7Var3) { // from class: qh7
                        public final /* synthetic */ di7 b;

                        {
                            this.b = di7Var3;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i42;
                            TLRPC.Message message;
                            TLRPC.MessageMedia messageMedia;
                            TLRPC.Message message2;
                            TLRPC.MessageMedia messageMedia2;
                            TLRPC.Message message3;
                            TLRPC.Message message4;
                            byte b42 = b11;
                            di7 di7Var32 = this.b;
                            switch (b42) {
                                case 0:
                                    di7Var32.g0.d.d = null;
                                    di7Var32.e.e(false);
                                    di7Var32.g(false, false);
                                    di7Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    xh7 xh7Var2 = di7Var32.e;
                                    ji7 ji7Var2 = di7Var32.g0;
                                    if (di7Var32.a(null) != null) {
                                        if (xh7Var2.v - xh7Var2.u <= wp7.w1(ji7Var2.x).r4.d2.f()) {
                                            ood oodVar = xh7Var2.W;
                                            hh7 a = di7Var32.a(oodVar != null ? ((vf2) oodVar).getMessageObject() : null);
                                            lh7 lh7Var4 = ji7Var2.d;
                                            int i52 = xh7Var2.u;
                                            lh7Var4.e = i52;
                                            int i62 = xh7Var2.v;
                                            lh7Var4.f = i62;
                                            lh7Var4.d = fx1.b(i52, i62, a);
                                            ji7Var2.b();
                                            ji7Var2.a(true);
                                            break;
                                        } else {
                                            di7Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    xh7 xh7Var3 = di7Var32.e;
                                    ji7 ji7Var3 = di7Var32.g0;
                                    lh7 lh7Var5 = ji7Var3.d;
                                    int i72 = ji7Var3.x;
                                    boolean z52 = ji7Var3.b;
                                    if (lh7Var5.d != null && !z52) {
                                        lh7Var5.d = null;
                                        xh7Var3.e(false);
                                        di7Var32.g(false, true);
                                        di7Var32.l(true);
                                        break;
                                    } else if (xh7Var3.v - xh7Var3.u <= wp7.w1(i72).r4.d2.f()) {
                                        hh7 a2 = di7Var32.a(null);
                                        if (a2 != null) {
                                            if (!xh7Var3.w()) {
                                                lh7Var5.e = 0;
                                                int min = Math.min(wp7.w1(i72).r4.d2.f(), fx1.d(a2));
                                                lh7Var5.f = min;
                                                lh7Var5.d = fx1.b(lh7Var5.e, min, a2);
                                                View b52 = di7Var32.b();
                                                if (b52 instanceof vf2) {
                                                    xh7Var3.Z((vf2) b52, lh7Var5.e, lh7Var5.f);
                                                }
                                                if (!z52) {
                                                    di7Var32.s.getSwipeBack().e(di7Var32.M);
                                                }
                                                di7Var32.g(true, true);
                                                break;
                                            } else {
                                                lh7Var5.e = xh7Var3.u;
                                                lh7Var5.f = xh7Var3.v;
                                                ood oodVar2 = xh7Var3.W;
                                                lh7Var5.d = fx1.b(lh7Var5.e, lh7Var5.f, di7Var32.a(oodVar2 != null ? ((vf2) oodVar2).getMessageObject() : null));
                                                ji7Var3.b();
                                                ji7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        di7Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    di7Var32.g0.c(false);
                                    break;
                                case 4:
                                    di7Var32.g0.c(false);
                                    break;
                                case 5:
                                    di7Var32.g0.a(true);
                                    break;
                                case 6:
                                    ji7 ji7Var4 = di7Var32.g0;
                                    if (!ji7Var4.b) {
                                        zu1 zu1Var = (zu1) ji7Var4;
                                        zu1Var.a(true);
                                        qx1 qx1Var = zu1Var.L;
                                        qx1Var.K5 = null;
                                        qx1Var.I5 = null;
                                        qx1Var.C5.f(null, null, qx1Var.q6, null);
                                        qx1Var.L6();
                                        break;
                                    } else {
                                        zu1 zu1Var2 = (zu1) ji7Var4;
                                        zu1Var2.a(true);
                                        qx1 qx1Var2 = zu1Var2.L;
                                        qx1Var2.I5 = null;
                                        qx1Var2.sc(qx1Var2.K5);
                                        break;
                                    }
                                case 7:
                                    di7Var32.g0.c(true);
                                    break;
                                case 8:
                                    di7Var32.g0.a(true);
                                    break;
                                case 9:
                                    zu1 zu1Var3 = (zu1) di7Var32.g0;
                                    zu1Var3.a(true);
                                    qx1 qx1Var3 = zu1Var3.L;
                                    qx1Var3.C5.d(null, qx1Var3.q6);
                                    qx1Var3.L6();
                                    break;
                                case 10:
                                    di7Var32.g0.a(true);
                                    break;
                                case 11:
                                    zu1 zu1Var4 = (zu1) di7Var32.g0;
                                    zu1Var4.a(true);
                                    qx1 qx1Var4 = zu1Var4.L;
                                    qx1Var4.d6 = null;
                                    du1 du1Var = qx1Var4.e0;
                                    if (du1Var != null) {
                                        du1Var.P3 = null;
                                        du1Var.Q3 = false;
                                    }
                                    lh7 lh7Var6 = qx1Var4.C5;
                                    if (lh7Var6 != null) {
                                        i42 = ((e) qx1Var4).currentAccount;
                                        hh7 hh7Var = qx1Var4.K5;
                                        lh7Var6.e(i42, null, null, hh7Var == qx1Var4.q4 ? null : hh7Var, qx1Var4.I5, qx1Var4.M5);
                                    }
                                    qx1Var4.L6();
                                    break;
                                case 12:
                                    lh7 lh7Var7 = di7Var32.g0.d;
                                    if (lh7Var7.o) {
                                        boolean z6 = !lh7Var7.q;
                                        lh7Var7.q = z6;
                                        di7Var32.K.a(z6, true);
                                        di7Var32.L.a(lh7Var7.q, true);
                                        if (di7Var32.r.e.size() > 0 && (message2 = ((hh7) di7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z7 = lh7Var7.q;
                                            messageMedia2.force_small_media = z7;
                                            messageMedia2.force_large_media = !z7;
                                        }
                                        if (di7Var32.r.f.size() > 0 && (message = ((hh7) di7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z8 = lh7Var7.q;
                                            messageMedia.force_small_media = z8;
                                            messageMedia.force_large_media = !z8;
                                        }
                                        di7Var32.i();
                                        di7Var32.b0 = true;
                                        break;
                                    }
                                    break;
                                default:
                                    lh7 lh7Var8 = di7Var32.g0.d;
                                    boolean z9 = lh7Var8.r;
                                    lh7Var8.r = !z9;
                                    di7Var32.I.a(z9, true);
                                    if (di7Var32.r.e.size() > 0 && (message4 = ((hh7) di7Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = lh7Var8.r;
                                    }
                                    if (di7Var32.r.f.size() > 0 && (message3 = ((hh7) di7Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = lh7Var8.r;
                                    }
                                    di7Var32.i();
                                    di7Var32.b0 = true;
                                    break;
                            }
                        }
                    });
                    final byte b12 = 13;
                    ii7Var3.setOnClickListener(new View.OnClickListener(di7Var3) { // from class: qh7
                        public final /* synthetic */ di7 b;

                        {
                            this.b = di7Var3;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i42;
                            TLRPC.Message message;
                            TLRPC.MessageMedia messageMedia;
                            TLRPC.Message message2;
                            TLRPC.MessageMedia messageMedia2;
                            TLRPC.Message message3;
                            TLRPC.Message message4;
                            byte b42 = b12;
                            di7 di7Var32 = this.b;
                            switch (b42) {
                                case 0:
                                    di7Var32.g0.d.d = null;
                                    di7Var32.e.e(false);
                                    di7Var32.g(false, false);
                                    di7Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    xh7 xh7Var2 = di7Var32.e;
                                    ji7 ji7Var2 = di7Var32.g0;
                                    if (di7Var32.a(null) != null) {
                                        if (xh7Var2.v - xh7Var2.u <= wp7.w1(ji7Var2.x).r4.d2.f()) {
                                            ood oodVar = xh7Var2.W;
                                            hh7 a = di7Var32.a(oodVar != null ? ((vf2) oodVar).getMessageObject() : null);
                                            lh7 lh7Var4 = ji7Var2.d;
                                            int i52 = xh7Var2.u;
                                            lh7Var4.e = i52;
                                            int i62 = xh7Var2.v;
                                            lh7Var4.f = i62;
                                            lh7Var4.d = fx1.b(i52, i62, a);
                                            ji7Var2.b();
                                            ji7Var2.a(true);
                                            break;
                                        } else {
                                            di7Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    xh7 xh7Var3 = di7Var32.e;
                                    ji7 ji7Var3 = di7Var32.g0;
                                    lh7 lh7Var5 = ji7Var3.d;
                                    int i72 = ji7Var3.x;
                                    boolean z52 = ji7Var3.b;
                                    if (lh7Var5.d != null && !z52) {
                                        lh7Var5.d = null;
                                        xh7Var3.e(false);
                                        di7Var32.g(false, true);
                                        di7Var32.l(true);
                                        break;
                                    } else if (xh7Var3.v - xh7Var3.u <= wp7.w1(i72).r4.d2.f()) {
                                        hh7 a2 = di7Var32.a(null);
                                        if (a2 != null) {
                                            if (!xh7Var3.w()) {
                                                lh7Var5.e = 0;
                                                int min = Math.min(wp7.w1(i72).r4.d2.f(), fx1.d(a2));
                                                lh7Var5.f = min;
                                                lh7Var5.d = fx1.b(lh7Var5.e, min, a2);
                                                View b52 = di7Var32.b();
                                                if (b52 instanceof vf2) {
                                                    xh7Var3.Z((vf2) b52, lh7Var5.e, lh7Var5.f);
                                                }
                                                if (!z52) {
                                                    di7Var32.s.getSwipeBack().e(di7Var32.M);
                                                }
                                                di7Var32.g(true, true);
                                                break;
                                            } else {
                                                lh7Var5.e = xh7Var3.u;
                                                lh7Var5.f = xh7Var3.v;
                                                ood oodVar2 = xh7Var3.W;
                                                lh7Var5.d = fx1.b(lh7Var5.e, lh7Var5.f, di7Var32.a(oodVar2 != null ? ((vf2) oodVar2).getMessageObject() : null));
                                                ji7Var3.b();
                                                ji7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        di7Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    di7Var32.g0.c(false);
                                    break;
                                case 4:
                                    di7Var32.g0.c(false);
                                    break;
                                case 5:
                                    di7Var32.g0.a(true);
                                    break;
                                case 6:
                                    ji7 ji7Var4 = di7Var32.g0;
                                    if (!ji7Var4.b) {
                                        zu1 zu1Var = (zu1) ji7Var4;
                                        zu1Var.a(true);
                                        qx1 qx1Var = zu1Var.L;
                                        qx1Var.K5 = null;
                                        qx1Var.I5 = null;
                                        qx1Var.C5.f(null, null, qx1Var.q6, null);
                                        qx1Var.L6();
                                        break;
                                    } else {
                                        zu1 zu1Var2 = (zu1) ji7Var4;
                                        zu1Var2.a(true);
                                        qx1 qx1Var2 = zu1Var2.L;
                                        qx1Var2.I5 = null;
                                        qx1Var2.sc(qx1Var2.K5);
                                        break;
                                    }
                                case 7:
                                    di7Var32.g0.c(true);
                                    break;
                                case 8:
                                    di7Var32.g0.a(true);
                                    break;
                                case 9:
                                    zu1 zu1Var3 = (zu1) di7Var32.g0;
                                    zu1Var3.a(true);
                                    qx1 qx1Var3 = zu1Var3.L;
                                    qx1Var3.C5.d(null, qx1Var3.q6);
                                    qx1Var3.L6();
                                    break;
                                case 10:
                                    di7Var32.g0.a(true);
                                    break;
                                case 11:
                                    zu1 zu1Var4 = (zu1) di7Var32.g0;
                                    zu1Var4.a(true);
                                    qx1 qx1Var4 = zu1Var4.L;
                                    qx1Var4.d6 = null;
                                    du1 du1Var = qx1Var4.e0;
                                    if (du1Var != null) {
                                        du1Var.P3 = null;
                                        du1Var.Q3 = false;
                                    }
                                    lh7 lh7Var6 = qx1Var4.C5;
                                    if (lh7Var6 != null) {
                                        i42 = ((e) qx1Var4).currentAccount;
                                        hh7 hh7Var = qx1Var4.K5;
                                        lh7Var6.e(i42, null, null, hh7Var == qx1Var4.q4 ? null : hh7Var, qx1Var4.I5, qx1Var4.M5);
                                    }
                                    qx1Var4.L6();
                                    break;
                                case 12:
                                    lh7 lh7Var7 = di7Var32.g0.d;
                                    if (lh7Var7.o) {
                                        boolean z6 = !lh7Var7.q;
                                        lh7Var7.q = z6;
                                        di7Var32.K.a(z6, true);
                                        di7Var32.L.a(lh7Var7.q, true);
                                        if (di7Var32.r.e.size() > 0 && (message2 = ((hh7) di7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z7 = lh7Var7.q;
                                            messageMedia2.force_small_media = z7;
                                            messageMedia2.force_large_media = !z7;
                                        }
                                        if (di7Var32.r.f.size() > 0 && (message = ((hh7) di7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z8 = lh7Var7.q;
                                            messageMedia.force_small_media = z8;
                                            messageMedia.force_large_media = !z8;
                                        }
                                        di7Var32.i();
                                        di7Var32.b0 = true;
                                        break;
                                    }
                                    break;
                                default:
                                    lh7 lh7Var8 = di7Var32.g0.d;
                                    boolean z9 = lh7Var8.r;
                                    lh7Var8.r = !z9;
                                    di7Var32.I.a(z9, true);
                                    if (di7Var32.r.e.size() > 0 && (message4 = ((hh7) di7Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = lh7Var8.r;
                                    }
                                    if (di7Var32.r.f.size() > 0 && (message3 = ((hh7) di7Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = lh7Var8.r;
                                    }
                                    di7Var32.i();
                                    di7Var32.b0 = true;
                                    break;
                            }
                        }
                    });
                    di7Var2 = di7Var3;
                    viewOutlineProvider = null;
                    i2 = di7Var2.a;
                    if (i2 == 1) {
                    }
                    m = di7Var2.e.m(context2);
                    di7Var2.d = m;
                    m.setElevation(an.M(8.0f));
                    m.setOutlineProvider(viewOutlineProvider);
                    if (m.getParent() instanceof ViewGroup) {
                    }
                    di7Var2.addView(m, hyg.d(-1, -1.0f, 51, 0.0f, a.getCurrentActionBarHeight() / an.p, 0.0f, 0.0f));
                    di7Var2.e.Q(di7Var2.f);
                }
            }
        } else {
            if (!aee.h(ji7Var.x).p()) {
                for (int i10 = 0; i10 < lh7Var.b.e.size(); i10++) {
                    if (((hh7) lh7Var.b.e.get(i10)).D == 36) {
                        z = false;
                        break;
                    }
                }
            }
            z = true;
            final byte b13 = 7;
            ii7 ii7Var6 = new ii7(context, R.raw.name_hide, oo6.M0(lh7Var.j ? 2131744888 : 2131744887, null), R.raw.name_show, oo6.M0(lh7Var.j ? 2131748951 : 2131748950, null), ji7Var.J);
            this.s.a(ii7Var6, hyg.o(-1, 48));
            if (lh7Var.g) {
                ii7Var = ii7Var6;
                ii7 ii7Var7 = new ii7(context, R.raw.caption_hide, oo6.M0(2131744900, null), R.raw.caption_show, oo6.M0(2131748963, null), ji7Var.J);
                ii7Var7.a(lh7Var.l, false);
                this.s.a(ii7Var7, hyg.o(-1, 48));
                ii7Var2 = ii7Var7;
            } else {
                ii7Var = ii7Var6;
                ii7Var2 = null;
            }
            c8 c8Var9 = new c8(0, ji7Var.J, context, true, false);
            c8Var9.setOnClickListener(new View.OnClickListener(this) { // from class: qh7
                public final /* synthetic */ di7 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i42;
                    TLRPC.Message message;
                    TLRPC.MessageMedia messageMedia;
                    TLRPC.Message message2;
                    TLRPC.MessageMedia messageMedia2;
                    TLRPC.Message message3;
                    TLRPC.Message message4;
                    byte b42 = b13;
                    di7 di7Var32 = this.b;
                    switch (b42) {
                        case 0:
                            di7Var32.g0.d.d = null;
                            di7Var32.e.e(false);
                            di7Var32.g(false, false);
                            di7Var32.s.getSwipeBack().b(true);
                            break;
                        case 1:
                            xh7 xh7Var2 = di7Var32.e;
                            ji7 ji7Var2 = di7Var32.g0;
                            if (di7Var32.a(null) != null) {
                                if (xh7Var2.v - xh7Var2.u <= wp7.w1(ji7Var2.x).r4.d2.f()) {
                                    ood oodVar = xh7Var2.W;
                                    hh7 a = di7Var32.a(oodVar != null ? ((vf2) oodVar).getMessageObject() : null);
                                    lh7 lh7Var4 = ji7Var2.d;
                                    int i52 = xh7Var2.u;
                                    lh7Var4.e = i52;
                                    int i62 = xh7Var2.v;
                                    lh7Var4.f = i62;
                                    lh7Var4.d = fx1.b(i52, i62, a);
                                    ji7Var2.b();
                                    ji7Var2.a(true);
                                    break;
                                } else {
                                    di7Var32.f();
                                    break;
                                }
                            }
                            break;
                        case 2:
                            xh7 xh7Var3 = di7Var32.e;
                            ji7 ji7Var3 = di7Var32.g0;
                            lh7 lh7Var5 = ji7Var3.d;
                            int i72 = ji7Var3.x;
                            boolean z52 = ji7Var3.b;
                            if (lh7Var5.d != null && !z52) {
                                lh7Var5.d = null;
                                xh7Var3.e(false);
                                di7Var32.g(false, true);
                                di7Var32.l(true);
                                break;
                            } else if (xh7Var3.v - xh7Var3.u <= wp7.w1(i72).r4.d2.f()) {
                                hh7 a2 = di7Var32.a(null);
                                if (a2 != null) {
                                    if (!xh7Var3.w()) {
                                        lh7Var5.e = 0;
                                        int min = Math.min(wp7.w1(i72).r4.d2.f(), fx1.d(a2));
                                        lh7Var5.f = min;
                                        lh7Var5.d = fx1.b(lh7Var5.e, min, a2);
                                        View b52 = di7Var32.b();
                                        if (b52 instanceof vf2) {
                                            xh7Var3.Z((vf2) b52, lh7Var5.e, lh7Var5.f);
                                        }
                                        if (!z52) {
                                            di7Var32.s.getSwipeBack().e(di7Var32.M);
                                        }
                                        di7Var32.g(true, true);
                                        break;
                                    } else {
                                        lh7Var5.e = xh7Var3.u;
                                        lh7Var5.f = xh7Var3.v;
                                        ood oodVar2 = xh7Var3.W;
                                        lh7Var5.d = fx1.b(lh7Var5.e, lh7Var5.f, di7Var32.a(oodVar2 != null ? ((vf2) oodVar2).getMessageObject() : null));
                                        ji7Var3.b();
                                        ji7Var3.a(true);
                                        break;
                                    }
                                }
                            } else {
                                di7Var32.f();
                                break;
                            }
                            break;
                        case 3:
                            di7Var32.g0.c(false);
                            break;
                        case 4:
                            di7Var32.g0.c(false);
                            break;
                        case 5:
                            di7Var32.g0.a(true);
                            break;
                        case 6:
                            ji7 ji7Var4 = di7Var32.g0;
                            if (!ji7Var4.b) {
                                zu1 zu1Var = (zu1) ji7Var4;
                                zu1Var.a(true);
                                qx1 qx1Var = zu1Var.L;
                                qx1Var.K5 = null;
                                qx1Var.I5 = null;
                                qx1Var.C5.f(null, null, qx1Var.q6, null);
                                qx1Var.L6();
                                break;
                            } else {
                                zu1 zu1Var2 = (zu1) ji7Var4;
                                zu1Var2.a(true);
                                qx1 qx1Var2 = zu1Var2.L;
                                qx1Var2.I5 = null;
                                qx1Var2.sc(qx1Var2.K5);
                                break;
                            }
                        case 7:
                            di7Var32.g0.c(true);
                            break;
                        case 8:
                            di7Var32.g0.a(true);
                            break;
                        case 9:
                            zu1 zu1Var3 = (zu1) di7Var32.g0;
                            zu1Var3.a(true);
                            qx1 qx1Var3 = zu1Var3.L;
                            qx1Var3.C5.d(null, qx1Var3.q6);
                            qx1Var3.L6();
                            break;
                        case 10:
                            di7Var32.g0.a(true);
                            break;
                        case 11:
                            zu1 zu1Var4 = (zu1) di7Var32.g0;
                            zu1Var4.a(true);
                            qx1 qx1Var4 = zu1Var4.L;
                            qx1Var4.d6 = null;
                            du1 du1Var = qx1Var4.e0;
                            if (du1Var != null) {
                                du1Var.P3 = null;
                                du1Var.Q3 = false;
                            }
                            lh7 lh7Var6 = qx1Var4.C5;
                            if (lh7Var6 != null) {
                                i42 = ((e) qx1Var4).currentAccount;
                                hh7 hh7Var = qx1Var4.K5;
                                lh7Var6.e(i42, null, null, hh7Var == qx1Var4.q4 ? null : hh7Var, qx1Var4.I5, qx1Var4.M5);
                            }
                            qx1Var4.L6();
                            break;
                        case 12:
                            lh7 lh7Var7 = di7Var32.g0.d;
                            if (lh7Var7.o) {
                                boolean z6 = !lh7Var7.q;
                                lh7Var7.q = z6;
                                di7Var32.K.a(z6, true);
                                di7Var32.L.a(lh7Var7.q, true);
                                if (di7Var32.r.e.size() > 0 && (message2 = ((hh7) di7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                    boolean z7 = lh7Var7.q;
                                    messageMedia2.force_small_media = z7;
                                    messageMedia2.force_large_media = !z7;
                                }
                                if (di7Var32.r.f.size() > 0 && (message = ((hh7) di7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                    boolean z8 = lh7Var7.q;
                                    messageMedia.force_small_media = z8;
                                    messageMedia.force_large_media = !z8;
                                }
                                di7Var32.i();
                                di7Var32.b0 = true;
                                break;
                            }
                            break;
                        default:
                            lh7 lh7Var8 = di7Var32.g0.d;
                            boolean z9 = lh7Var8.r;
                            lh7Var8.r = !z9;
                            di7Var32.I.a(z9, true);
                            if (di7Var32.r.e.size() > 0 && (message4 = ((hh7) di7Var32.r.e.get(0)).k) != null) {
                                message4.invert_media = lh7Var8.r;
                            }
                            if (di7Var32.r.f.size() > 0 && (message3 = ((hh7) di7Var32.r.f.get(0)).k) != null) {
                                message3.invert_media = lh7Var8.r;
                            }
                            di7Var32.i();
                            di7Var32.b0 = true;
                            break;
                    }
                }
            });
            c8Var9.k(oo6.M0(2131752475, null), R.drawable.msg_forward_replace, null);
            this.s.a(c8Var9, hyg.o(-1, 48));
            l8 l8Var4 = new l8(context, fi7Var);
            hrd.i(l8Var4, hrd.K(0.06f, fqd.y8), fi7Var);
            l8Var4.setTag(R.id.fit_width_tag, 1);
            final byte b14 = 8;
            this.s.a(l8Var4, hyg.o(-1, 8));
            c8 c8Var10 = new c8(1, ji7Var.J, context, false, false);
            c8Var10.k(oo6.M0(2131754171, null), R.drawable.msg_select, null);
            c8Var10.setOnClickListener(new View.OnClickListener(this) { // from class: qh7
                public final /* synthetic */ di7 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i42;
                    TLRPC.Message message;
                    TLRPC.MessageMedia messageMedia;
                    TLRPC.Message message2;
                    TLRPC.MessageMedia messageMedia2;
                    TLRPC.Message message3;
                    TLRPC.Message message4;
                    byte b42 = b14;
                    di7 di7Var32 = this.b;
                    switch (b42) {
                        case 0:
                            di7Var32.g0.d.d = null;
                            di7Var32.e.e(false);
                            di7Var32.g(false, false);
                            di7Var32.s.getSwipeBack().b(true);
                            break;
                        case 1:
                            xh7 xh7Var2 = di7Var32.e;
                            ji7 ji7Var2 = di7Var32.g0;
                            if (di7Var32.a(null) != null) {
                                if (xh7Var2.v - xh7Var2.u <= wp7.w1(ji7Var2.x).r4.d2.f()) {
                                    ood oodVar = xh7Var2.W;
                                    hh7 a = di7Var32.a(oodVar != null ? ((vf2) oodVar).getMessageObject() : null);
                                    lh7 lh7Var4 = ji7Var2.d;
                                    int i52 = xh7Var2.u;
                                    lh7Var4.e = i52;
                                    int i62 = xh7Var2.v;
                                    lh7Var4.f = i62;
                                    lh7Var4.d = fx1.b(i52, i62, a);
                                    ji7Var2.b();
                                    ji7Var2.a(true);
                                    break;
                                } else {
                                    di7Var32.f();
                                    break;
                                }
                            }
                            break;
                        case 2:
                            xh7 xh7Var3 = di7Var32.e;
                            ji7 ji7Var3 = di7Var32.g0;
                            lh7 lh7Var5 = ji7Var3.d;
                            int i72 = ji7Var3.x;
                            boolean z52 = ji7Var3.b;
                            if (lh7Var5.d != null && !z52) {
                                lh7Var5.d = null;
                                xh7Var3.e(false);
                                di7Var32.g(false, true);
                                di7Var32.l(true);
                                break;
                            } else if (xh7Var3.v - xh7Var3.u <= wp7.w1(i72).r4.d2.f()) {
                                hh7 a2 = di7Var32.a(null);
                                if (a2 != null) {
                                    if (!xh7Var3.w()) {
                                        lh7Var5.e = 0;
                                        int min = Math.min(wp7.w1(i72).r4.d2.f(), fx1.d(a2));
                                        lh7Var5.f = min;
                                        lh7Var5.d = fx1.b(lh7Var5.e, min, a2);
                                        View b52 = di7Var32.b();
                                        if (b52 instanceof vf2) {
                                            xh7Var3.Z((vf2) b52, lh7Var5.e, lh7Var5.f);
                                        }
                                        if (!z52) {
                                            di7Var32.s.getSwipeBack().e(di7Var32.M);
                                        }
                                        di7Var32.g(true, true);
                                        break;
                                    } else {
                                        lh7Var5.e = xh7Var3.u;
                                        lh7Var5.f = xh7Var3.v;
                                        ood oodVar2 = xh7Var3.W;
                                        lh7Var5.d = fx1.b(lh7Var5.e, lh7Var5.f, di7Var32.a(oodVar2 != null ? ((vf2) oodVar2).getMessageObject() : null));
                                        ji7Var3.b();
                                        ji7Var3.a(true);
                                        break;
                                    }
                                }
                            } else {
                                di7Var32.f();
                                break;
                            }
                            break;
                        case 3:
                            di7Var32.g0.c(false);
                            break;
                        case 4:
                            di7Var32.g0.c(false);
                            break;
                        case 5:
                            di7Var32.g0.a(true);
                            break;
                        case 6:
                            ji7 ji7Var4 = di7Var32.g0;
                            if (!ji7Var4.b) {
                                zu1 zu1Var = (zu1) ji7Var4;
                                zu1Var.a(true);
                                qx1 qx1Var = zu1Var.L;
                                qx1Var.K5 = null;
                                qx1Var.I5 = null;
                                qx1Var.C5.f(null, null, qx1Var.q6, null);
                                qx1Var.L6();
                                break;
                            } else {
                                zu1 zu1Var2 = (zu1) ji7Var4;
                                zu1Var2.a(true);
                                qx1 qx1Var2 = zu1Var2.L;
                                qx1Var2.I5 = null;
                                qx1Var2.sc(qx1Var2.K5);
                                break;
                            }
                        case 7:
                            di7Var32.g0.c(true);
                            break;
                        case 8:
                            di7Var32.g0.a(true);
                            break;
                        case 9:
                            zu1 zu1Var3 = (zu1) di7Var32.g0;
                            zu1Var3.a(true);
                            qx1 qx1Var3 = zu1Var3.L;
                            qx1Var3.C5.d(null, qx1Var3.q6);
                            qx1Var3.L6();
                            break;
                        case 10:
                            di7Var32.g0.a(true);
                            break;
                        case 11:
                            zu1 zu1Var4 = (zu1) di7Var32.g0;
                            zu1Var4.a(true);
                            qx1 qx1Var4 = zu1Var4.L;
                            qx1Var4.d6 = null;
                            du1 du1Var = qx1Var4.e0;
                            if (du1Var != null) {
                                du1Var.P3 = null;
                                du1Var.Q3 = false;
                            }
                            lh7 lh7Var6 = qx1Var4.C5;
                            if (lh7Var6 != null) {
                                i42 = ((e) qx1Var4).currentAccount;
                                hh7 hh7Var = qx1Var4.K5;
                                lh7Var6.e(i42, null, null, hh7Var == qx1Var4.q4 ? null : hh7Var, qx1Var4.I5, qx1Var4.M5);
                            }
                            qx1Var4.L6();
                            break;
                        case 12:
                            lh7 lh7Var7 = di7Var32.g0.d;
                            if (lh7Var7.o) {
                                boolean z6 = !lh7Var7.q;
                                lh7Var7.q = z6;
                                di7Var32.K.a(z6, true);
                                di7Var32.L.a(lh7Var7.q, true);
                                if (di7Var32.r.e.size() > 0 && (message2 = ((hh7) di7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                    boolean z7 = lh7Var7.q;
                                    messageMedia2.force_small_media = z7;
                                    messageMedia2.force_large_media = !z7;
                                }
                                if (di7Var32.r.f.size() > 0 && (message = ((hh7) di7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                    boolean z8 = lh7Var7.q;
                                    messageMedia.force_small_media = z8;
                                    messageMedia.force_large_media = !z8;
                                }
                                di7Var32.i();
                                di7Var32.b0 = true;
                                break;
                            }
                            break;
                        default:
                            lh7 lh7Var8 = di7Var32.g0.d;
                            boolean z9 = lh7Var8.r;
                            lh7Var8.r = !z9;
                            di7Var32.I.a(z9, true);
                            if (di7Var32.r.e.size() > 0 && (message4 = ((hh7) di7Var32.r.e.get(0)).k) != null) {
                                message4.invert_media = lh7Var8.r;
                            }
                            if (di7Var32.r.f.size() > 0 && (message3 = ((hh7) di7Var32.r.f.get(0)).k) != null) {
                                message3.invert_media = lh7Var8.r;
                            }
                            di7Var32.i();
                            di7Var32.b0 = true;
                            break;
                    }
                }
            });
            this.s.a(c8Var10, hyg.o(-1, 48));
            c8 c8Var11 = new c8(1, ji7Var.J, context, false, true);
            c8Var11.k(oo6.M0(2131751285, null), R.drawable.msg_delete, null);
            int i11 = fqd.k7;
            int i12 = fqd.j7;
            c8Var11.c(i11, i12);
            final byte b15 = 9;
            c8Var11.setOnClickListener(new View.OnClickListener(this) { // from class: qh7
                public final /* synthetic */ di7 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i42;
                    TLRPC.Message message;
                    TLRPC.MessageMedia messageMedia;
                    TLRPC.Message message2;
                    TLRPC.MessageMedia messageMedia2;
                    TLRPC.Message message3;
                    TLRPC.Message message4;
                    byte b42 = b15;
                    di7 di7Var32 = this.b;
                    switch (b42) {
                        case 0:
                            di7Var32.g0.d.d = null;
                            di7Var32.e.e(false);
                            di7Var32.g(false, false);
                            di7Var32.s.getSwipeBack().b(true);
                            break;
                        case 1:
                            xh7 xh7Var2 = di7Var32.e;
                            ji7 ji7Var2 = di7Var32.g0;
                            if (di7Var32.a(null) != null) {
                                if (xh7Var2.v - xh7Var2.u <= wp7.w1(ji7Var2.x).r4.d2.f()) {
                                    ood oodVar = xh7Var2.W;
                                    hh7 a = di7Var32.a(oodVar != null ? ((vf2) oodVar).getMessageObject() : null);
                                    lh7 lh7Var4 = ji7Var2.d;
                                    int i52 = xh7Var2.u;
                                    lh7Var4.e = i52;
                                    int i62 = xh7Var2.v;
                                    lh7Var4.f = i62;
                                    lh7Var4.d = fx1.b(i52, i62, a);
                                    ji7Var2.b();
                                    ji7Var2.a(true);
                                    break;
                                } else {
                                    di7Var32.f();
                                    break;
                                }
                            }
                            break;
                        case 2:
                            xh7 xh7Var3 = di7Var32.e;
                            ji7 ji7Var3 = di7Var32.g0;
                            lh7 lh7Var5 = ji7Var3.d;
                            int i72 = ji7Var3.x;
                            boolean z52 = ji7Var3.b;
                            if (lh7Var5.d != null && !z52) {
                                lh7Var5.d = null;
                                xh7Var3.e(false);
                                di7Var32.g(false, true);
                                di7Var32.l(true);
                                break;
                            } else if (xh7Var3.v - xh7Var3.u <= wp7.w1(i72).r4.d2.f()) {
                                hh7 a2 = di7Var32.a(null);
                                if (a2 != null) {
                                    if (!xh7Var3.w()) {
                                        lh7Var5.e = 0;
                                        int min = Math.min(wp7.w1(i72).r4.d2.f(), fx1.d(a2));
                                        lh7Var5.f = min;
                                        lh7Var5.d = fx1.b(lh7Var5.e, min, a2);
                                        View b52 = di7Var32.b();
                                        if (b52 instanceof vf2) {
                                            xh7Var3.Z((vf2) b52, lh7Var5.e, lh7Var5.f);
                                        }
                                        if (!z52) {
                                            di7Var32.s.getSwipeBack().e(di7Var32.M);
                                        }
                                        di7Var32.g(true, true);
                                        break;
                                    } else {
                                        lh7Var5.e = xh7Var3.u;
                                        lh7Var5.f = xh7Var3.v;
                                        ood oodVar2 = xh7Var3.W;
                                        lh7Var5.d = fx1.b(lh7Var5.e, lh7Var5.f, di7Var32.a(oodVar2 != null ? ((vf2) oodVar2).getMessageObject() : null));
                                        ji7Var3.b();
                                        ji7Var3.a(true);
                                        break;
                                    }
                                }
                            } else {
                                di7Var32.f();
                                break;
                            }
                            break;
                        case 3:
                            di7Var32.g0.c(false);
                            break;
                        case 4:
                            di7Var32.g0.c(false);
                            break;
                        case 5:
                            di7Var32.g0.a(true);
                            break;
                        case 6:
                            ji7 ji7Var4 = di7Var32.g0;
                            if (!ji7Var4.b) {
                                zu1 zu1Var = (zu1) ji7Var4;
                                zu1Var.a(true);
                                qx1 qx1Var = zu1Var.L;
                                qx1Var.K5 = null;
                                qx1Var.I5 = null;
                                qx1Var.C5.f(null, null, qx1Var.q6, null);
                                qx1Var.L6();
                                break;
                            } else {
                                zu1 zu1Var2 = (zu1) ji7Var4;
                                zu1Var2.a(true);
                                qx1 qx1Var2 = zu1Var2.L;
                                qx1Var2.I5 = null;
                                qx1Var2.sc(qx1Var2.K5);
                                break;
                            }
                        case 7:
                            di7Var32.g0.c(true);
                            break;
                        case 8:
                            di7Var32.g0.a(true);
                            break;
                        case 9:
                            zu1 zu1Var3 = (zu1) di7Var32.g0;
                            zu1Var3.a(true);
                            qx1 qx1Var3 = zu1Var3.L;
                            qx1Var3.C5.d(null, qx1Var3.q6);
                            qx1Var3.L6();
                            break;
                        case 10:
                            di7Var32.g0.a(true);
                            break;
                        case 11:
                            zu1 zu1Var4 = (zu1) di7Var32.g0;
                            zu1Var4.a(true);
                            qx1 qx1Var4 = zu1Var4.L;
                            qx1Var4.d6 = null;
                            du1 du1Var = qx1Var4.e0;
                            if (du1Var != null) {
                                du1Var.P3 = null;
                                du1Var.Q3 = false;
                            }
                            lh7 lh7Var6 = qx1Var4.C5;
                            if (lh7Var6 != null) {
                                i42 = ((e) qx1Var4).currentAccount;
                                hh7 hh7Var = qx1Var4.K5;
                                lh7Var6.e(i42, null, null, hh7Var == qx1Var4.q4 ? null : hh7Var, qx1Var4.I5, qx1Var4.M5);
                            }
                            qx1Var4.L6();
                            break;
                        case 12:
                            lh7 lh7Var7 = di7Var32.g0.d;
                            if (lh7Var7.o) {
                                boolean z6 = !lh7Var7.q;
                                lh7Var7.q = z6;
                                di7Var32.K.a(z6, true);
                                di7Var32.L.a(lh7Var7.q, true);
                                if (di7Var32.r.e.size() > 0 && (message2 = ((hh7) di7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                    boolean z7 = lh7Var7.q;
                                    messageMedia2.force_small_media = z7;
                                    messageMedia2.force_large_media = !z7;
                                }
                                if (di7Var32.r.f.size() > 0 && (message = ((hh7) di7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                    boolean z8 = lh7Var7.q;
                                    messageMedia.force_small_media = z8;
                                    messageMedia.force_large_media = !z8;
                                }
                                di7Var32.i();
                                di7Var32.b0 = true;
                                break;
                            }
                            break;
                        default:
                            lh7 lh7Var8 = di7Var32.g0.d;
                            boolean z9 = lh7Var8.r;
                            lh7Var8.r = !z9;
                            di7Var32.I.a(z9, true);
                            if (di7Var32.r.e.size() > 0 && (message4 = ((hh7) di7Var32.r.e.get(0)).k) != null) {
                                message4.invert_media = lh7Var8.r;
                            }
                            if (di7Var32.r.f.size() > 0 && (message3 = ((hh7) di7Var32.r.f.get(0)).k) != null) {
                                message3.invert_media = lh7Var8.r;
                            }
                            di7Var32.i();
                            di7Var32.b0 = true;
                            break;
                    }
                }
            });
            c8Var11.i(0.12f, i12);
            this.s.a(c8Var11, hyg.o(-1, 48));
            ii7 ii7Var8 = ii7Var;
            ii7Var8.a(lh7Var.k, false);
            ii7 ii7Var9 = ii7Var2;
            di7 di7Var4 = this;
            ii7Var8.setOnClickListener(new vh7(this, z, context, ii7Var9, ii7Var8, (byte) 0));
            di7Var = di7Var4;
            if (ii7Var9 != null) {
                ii7Var9.setOnClickListener(new k75(di7Var4, ii7Var9, ii7Var8, (byte) 8));
                di7Var = di7Var4;
            }
        }
        context2 = context;
        di7Var2 = di7Var;
        viewOutlineProvider = null;
        i2 = di7Var2.a;
        if (i2 == 1) {
        }
        m = di7Var2.e.m(context2);
        di7Var2.d = m;
        m.setElevation(an.M(8.0f));
        m.setOutlineProvider(viewOutlineProvider);
        if (m.getParent() instanceof ViewGroup) {
        }
        di7Var2.addView(m, hyg.d(-1, -1.0f, 51, 0.0f, a.getCurrentActionBarHeight() / an.p, 0.0f, 0.0f));
        di7Var2.e.Q(di7Var2.f);
    }

    public final hh7 a(hh7 hh7Var) {
        ch7 ch7Var;
        lh7 lh7Var = this.g0.d;
        jh7 jh7Var = lh7Var.a;
        if (jh7Var == null) {
            return null;
        }
        LongSparseArray longSparseArray = jh7Var.d;
        if (longSparseArray == null || longSparseArray.size() <= 0 || (ch7Var = (ch7) lh7Var.a.d.valueAt(0)) == null) {
            return (hh7) lh7Var.a.e.get(0);
        }
        if (ch7Var.i) {
            if (hh7Var != null) {
                return hh7Var;
            }
            fx1 fx1Var = lh7Var.d;
            if (fx1Var != null) {
                return fx1Var.a;
            }
        }
        return ch7Var.h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final View b() {
        int i;
        View childAt;
        hh7 a = a(null);
        if (a != null) {
            while (true) {
                cw cwVar = this.f;
                if (i >= cwVar.getChildCount()) {
                    break;
                }
                childAt = cwVar.getChildAt(i);
                pw5 pw5Var = (pw5) childAt;
                i = (pw5Var.getMessageObject() == null || !(pw5Var.getMessageObject() == a || pw5Var.getMessageObject().i1() == a.i1())) ? i + 1 : 0;
            }
            return childAt;
        }
        return null;
    }

    public final ch7 c(hh7 hh7Var) {
        if (hh7Var.g1() == 0) {
            return null;
        }
        ch7 ch7Var = (ch7) this.r.d.get(hh7Var.g1());
        if (ch7Var == null || (ch7Var.d.size() > 1 && ch7Var.e(hh7Var) != null)) {
            return ch7Var;
        }
        return null;
    }

    public final boolean d(vf2 vf2Var) {
        hh7 a;
        if (vf2Var == null || vf2Var.getMessageObject() == null || (a = a(null)) == null) {
            return false;
        }
        return vf2Var.getMessageObject() == a || vf2Var.getMessageObject().i1() == a.i1();
    }

    public final void e(float f, int i) {
        boolean z = this.g0.w;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        tb1 tb1Var = this.b;
        ph7 ph7Var = this.c;
        if (z) {
            ph7Var.setTranslationY(0.0f);
            tb1Var.invalidateOutline();
            tb1Var.setTranslationY(0.0f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY(0.0f);
        } else {
            ph7Var.setTranslationY(i);
            tb1Var.invalidateOutline();
            tb1Var.setTranslationY(f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((f + tb1Var.getMeasuredHeight()) - an.M(2.0f));
        }
        float x = tb1Var.getX();
        sod sodVar = this.d;
        sodVar.setTranslationX(x);
        sodVar.setTranslationY(tb1Var.getY());
    }

    public final void f() {
        ji7 ji7Var = this.g0;
        new w51(ji7Var, ji7Var.J).I(R.raw.error, oo6.M0(2131746001, null), oo6.M0(2131746000, null)).j();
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
        wh7 wh7Var = this.x;
        wh7 wh7Var2 = this.w;
        if (!z2) {
            if (wh7Var2 != null) {
                wh7Var2.setAlpha(!z ? 1.0f : 0.0f);
                wh7Var2.setVisibility(!z ? 0 : 4);
            }
            if (wh7Var != null) {
                wh7Var.setAlpha(z ? 1.0f : 0.0f);
                wh7Var.setVisibility(z ? 0 : 4);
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
        if (wh7Var2 != null) {
            wh7Var2.setVisibility(0);
            arrayList.add(ObjectAnimator.ofFloat(wh7Var2, (Property<wh7, Float>) property, !z ? 1.0f : 0.0f));
        }
        if (wh7Var != null) {
            wh7Var.setVisibility(0);
            arrayList.add(ObjectAnimator.ofFloat(wh7Var, (Property<wh7, Float>) property, z ? 1.0f : 0.0f));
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
        this.T.setInterpolator(c93.h);
        this.T.addListener(new op4((byte) 13, this, z));
        this.T.start();
    }

    public final void h(vf2 vf2Var) {
        URLSpan uRLSpan;
        TLRPC.WebPage webPage;
        if (this.a == 2) {
            lh7 lh7Var = this.g0.d;
            if (!lh7Var.n && (uRLSpan = lh7Var.w) != null && (webPage = lh7Var.v) != null && !(webPage instanceof TLRPC.TL_webPagePending)) {
                vf2Var.G3(uRLSpan);
                return;
            }
        }
        vf2Var.G3(null);
    }

    public final void i() {
        int i;
        ji7 ji7Var = this.g0;
        lh7 lh7Var = ji7Var.d;
        zh7 zh7Var = this.h;
        if (zh7Var.k()) {
            this.c0 = true;
            return;
        }
        for (int i2 = 0; i2 < this.r.f.size(); i2++) {
            hh7 hh7Var = (hh7) this.r.f.get(i2);
            hh7Var.M1 = true;
            hh7Var.i2 = ji7Var.a;
            boolean z = lh7Var.k;
            TLRPC.Message message = hh7Var.k;
            if (z) {
                i = message.flags & (-5);
                message.flags = i;
                hh7Var.h2 = true;
            } else {
                i = message.flags | 4;
                message.flags = i;
                hh7Var.h2 = false;
            }
            if (this.a == 2) {
                TLRPC.WebPage webPage = lh7Var.v;
                if (webPage != null) {
                    TLRPC.MessageMedia messageMedia = message.media;
                    if (messageMedia == null || messageMedia.webpage != webPage) {
                        message.flags = i | 512;
                        message.media = new TLRPC.TL_messageMediaWebPage();
                        TLRPC.MessageMedia messageMedia2 = hh7Var.k.media;
                        messageMedia2.webpage = lh7Var.v;
                        boolean z2 = lh7Var.q;
                        messageMedia2.force_large_media = !z2;
                        messageMedia2.force_small_media = z2;
                        messageMedia2.manual = true;
                        hh7Var.y = null;
                        hh7Var.p0();
                        hh7Var.p0 = null;
                        hh7Var.q0 = null;
                        hh7Var.n0 = null;
                        hh7Var.o0 = null;
                        hh7Var.s0(true);
                        hh7Var.L(true);
                    }
                } else {
                    message.flags = i & (-513);
                    message.media = null;
                }
            }
            if (lh7Var.l) {
                hh7Var.z = null;
            } else {
                hh7Var.l0();
            }
            if (hh7Var.e4()) {
                kh7 kh7Var = (kh7) hh7Var.k.media;
                kh7Var.results.total_voters = lh7Var.l ? 0 : kh7Var.a;
            }
        }
        for (int i3 = 0; i3 < this.r.h.size(); i3++) {
            ((TLRPC.PollAnswerVoters) this.r.h.get(i3)).chosen = !lh7Var.k;
        }
        for (int i4 = 0; i4 < this.r.d.size(); i4++) {
            zh7Var.U((ch7) this.r.d.valueAt(i4));
        }
        this.n.m(0, this.r.f.size());
    }

    public final void j() {
        final int i = this.V;
        final float f = this.W;
        ji7 ji7Var = this.g0;
        boolean z = ji7Var.w;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        cw cwVar = this.f;
        if (z) {
            this.W = 0.0f;
            this.V = 0;
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationX(an.M(8.0f) + cwVar.getMeasuredWidth());
        } else {
            int measuredHeight = cwVar.getMeasuredHeight();
            int i2 = 0;
            for (int i3 = 0; i3 < cwVar.getChildCount(); i3++) {
                View childAt = cwVar.getChildAt(i3);
                if (RecyclerView.U(childAt) != -1) {
                    measuredHeight = Math.min(measuredHeight, childAt.getTop());
                    i2++;
                }
            }
            jh7 jh7Var = this.r;
            if (jh7Var == null || i2 == 0 || i2 > jh7Var.f.size()) {
                this.V = 0;
            } else {
                int d = w50.d(4.0f, measuredHeight, 0);
                this.V = d;
                this.V = Math.min(((cwVar.getMeasuredHeight() - this.V) + d) - ((int) ((((an.q.y - (Build.VERSION.SDK_INT >= 35 ? an.n : 0)) * 0.8f) - this.d0) - an.M(8.0f))), this.V);
            }
            float x = wr1.x(getMeasuredHeight() - an.M(16.0f), (this.b.getMeasuredHeight() - this.V) + (this.d0 - an.M(8.0f)), 2.0f, an.M(8.0f)) - this.V;
            this.W = x;
            if (x > an.M(8.0f)) {
                this.W = an.M(8.0f);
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
        ValueAnimator valueAnimator = ji7Var.h;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ji7Var.h = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: rh7
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                float f3 = 1.0f - floatValue;
                di7 di7Var = di7.this;
                int i5 = (int) ((di7Var.V * floatValue) + (i * f3));
                di7Var.a0 = i5;
                di7Var.e((di7Var.W * floatValue) + (f * f3), i5);
            }
        });
        ji7Var.h.setDuration(250L);
        ji7Var.h.setInterpolator(xe2.V);
        ji7Var.h.addListener(new io4((Object) this, (byte) 27));
        an.i3(ji7Var.H, 50L);
        this.a0 = i;
        e(f, i);
    }

    public final void k() {
        hh7 hh7Var;
        ji7 ji7Var = this.g0;
        lh7 lh7Var = ji7Var.d;
        if (this.a == 0) {
            xh7 xh7Var = this.e;
            if (xh7Var.v - xh7Var.u <= wp7.w1(ji7Var.x).r4.d2.f()) {
                ood oodVar = xh7Var.W;
                hh7 a = a(oodVar != null ? ((vf2) oodVar).getMessageObject() : null);
                if (lh7Var.d != null && xh7Var.w()) {
                    lh7Var.e = xh7Var.u;
                    lh7Var.f = xh7Var.v;
                    if (a != null) {
                        fx1 fx1Var = lh7Var.d;
                        if (fx1Var.m || (hh7Var = fx1Var.a) == null || hh7Var.i1() != a.i1()) {
                            lh7Var.d = fx1.b(lh7Var.e, lh7Var.f, a);
                            ji7Var.b();
                        }
                    }
                }
                xh7Var.e(false);
            }
        }
    }

    public final void l(boolean z) {
        ji7 ji7Var = this.g0;
        TLRPC.User user = ji7Var.n;
        lh7 lh7Var = ji7Var.d;
        TLRPC.Chat chat = ji7Var.r;
        ph7 ph7Var = this.c;
        int i = this.a;
        if (i == 1) {
            jh7 jh7Var = lh7Var.b;
            ph7Var.b(oo6.G(jh7Var == null ? 0 : jh7Var.g.size(), "PreviewForwardMessagesCount", new Object[0]), z);
            ph7Var.a(!lh7Var.h ? lh7Var.m ? user != null ? oo6.a0("ForwardPreviewSendersNameVisible", null, 2131750497, a03.m(0, user.first_name, user.last_name)) : (!xg2.T(chat) || chat.megagroup) ? oo6.M0(2131750495, null) : oo6.M0(2131750496, null) : user != null ? oo6.a0("ForwardPreviewSendersNameVisible", null, 2131750497, a03.m(0, user.first_name, user.last_name)) : (!xg2.T(chat) || chat.megagroup) ? oo6.M0(2131750498, null) : oo6.M0(2131750499, null) : !lh7Var.k ? user != null ? oo6.a0("ForwardPreviewSendersNameVisible", null, 2131750497, a03.m(0, user.first_name, user.last_name)) : (!xg2.T(chat) || chat.megagroup) ? oo6.M0(2131750495, null) : oo6.M0(2131750496, null) : user != null ? oo6.a0("ForwardPreviewSendersNameHidden", null, 2131750500, a03.m(0, user.first_name, user.last_name)) : (!xg2.T(chat) || chat.megagroup) ? oo6.M0(2131750498, null) : oo6.M0(2131750499, null), z);
        } else {
            if (i != 0) {
                if (i == 2) {
                    ph7Var.b(oo6.M0(2131748187, null), z);
                    ph7Var.a(oo6.M0(2131748188, null), z);
                    return;
                }
                return;
            }
            if (lh7Var.d == null || !lh7Var.a.j) {
                ph7Var.b(oo6.M0(2131748184, null), z);
                ph7Var.a(lh7Var.a.j ? oo6.M0(2131748185, null) : "", z);
            } else {
                ph7Var.b(oo6.M0(2131746446, null), z);
                ph7Var.a(oo6.M0(2131746445, null), z);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.a == 0) {
            an.e0(this.f, new sh7(this, (byte) 0));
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
        ji7 ji7Var = this.g0;
        ji7Var.w = z;
        this.d0 = 0;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0);
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(i, makeMeasureSpec);
        int i3 = this.d0;
        int measuredHeight = actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
        Rect rect = this.U;
        this.d0 = Math.max(i3, measuredHeight + rect.top + rect.bottom);
        ((ViewGroup.MarginLayoutParams) this.f.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        boolean z2 = ji7Var.w;
        tb1 tb1Var = this.b;
        if (z2) {
            tb1Var.getLayoutParams().height = -1;
            ((ViewGroup.MarginLayoutParams) tb1Var.getLayoutParams()).topMargin = an.M(8.0f);
            ((ViewGroup.MarginLayoutParams) tb1Var.getLayoutParams()).bottomMargin = an.M(8.0f);
            tb1Var.getLayoutParams().width = (int) Math.min(View.MeasureSpec.getSize(i), Math.max(an.M(340.0f), View.MeasureSpec.getSize(i) * 0.6f));
            actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams().height = -1;
        } else {
            ((ViewGroup.MarginLayoutParams) tb1Var.getLayoutParams()).topMargin = 0;
            ((ViewGroup.MarginLayoutParams) tb1Var.getLayoutParams()).bottomMargin = 0;
            tb1Var.getLayoutParams().height = (View.MeasureSpec.getSize(i2) - an.M(6.0f)) - this.d0;
            if (tb1Var.getLayoutParams().height < View.MeasureSpec.getSize(i2) * 0.5f) {
                tb1Var.getLayoutParams().height = (int) (View.MeasureSpec.getSize(i2) * 0.5f);
            }
            tb1Var.getLayoutParams().width = -1;
            actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams().height = View.MeasureSpec.getSize(i2) - tb1Var.getLayoutParams().height;
        }
        int size = (View.MeasureSpec.getSize(i2) + View.MeasureSpec.getSize(i)) << 16;
        if (this.e0 != size) {
            for (int i4 = 0; i4 < this.r.f.size(); i4++) {
                hh7 hh7Var = (hh7) this.r.f.get(i4);
                hh7Var.e2 = ji7Var.w ? tb1Var.getLayoutParams().width : View.MeasureSpec.getSize(i) - an.M(16.0f);
                hh7Var.S1 = false;
                hh7Var.M1 = true;
                jt jtVar = this.n;
                if (jtVar != null) {
                    jtVar.f();
                }
            }
            this.O = true;
        }
        this.e0 = size;
        super.onMeasure(i, i2);
    }
}
