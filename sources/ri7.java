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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ri7 extends FrameLayout {
    public static final /* synthetic */ int h0 = 0;
    public final c8 H;
    public final wi7 I;
    public final FrameLayout J;
    public final wi7 K;
    public final wi7 L;
    public final int M;
    public final ta7 N;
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
    public final ub1 b;
    public boolean b0;
    public final di7 c;
    public boolean c0;
    public final bqd d;
    public int d0;
    public final li7 e;
    public int e0;
    public final cw f;
    public boolean f0;
    public final /* synthetic */ xi7 g0;
    public final ni7 h;
    public final jt n;
    public xh7 r;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout s;
    public final ki7 w;
    public final ki7 x;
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
    /* JADX WARN: Type inference failed for: r35v0, types: [android.view.KeyEvent$Callback, android.view.View, android.view.ViewGroup, android.widget.FrameLayout, java.lang.Object, ri7] */
    /* JADX WARN: Type inference failed for: r3v3, types: [android.view.View, android.view.ViewGroup, b6b, ub1] */
    /* JADX WARN: Type inference failed for: r3v6, types: [go0] */
    /* JADX WARN: Type inference failed for: r9v10, types: [android.view.ViewGroup] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ri7(xi7 xi7Var, Context context, int i) {
        super(r5);
        zh7 zh7Var;
        Context context2;
        ri7 ri7Var;
        boolean z;
        wi7 wi7Var;
        wi7 wi7Var2;
        ViewOutlineProvider viewOutlineProvider;
        ri7 ri7Var2;
        int i2;
        bqd m;
        ?? r12;
        LinearLayout linearLayout;
        zh7 zh7Var2;
        boolean z2;
        Context context3 = context;
        this.g0 = xi7Var;
        byte b = 1;
        this.O = true;
        this.P = -1;
        this.Q = -1;
        final byte b2 = 0;
        this.R = false;
        this.U = new Rect();
        this.b0 = false;
        this.f0 = true;
        this.N = new ta7((Object) context3, (byte) 24);
        this.a = i;
        byte b3 = 10;
        setOnTouchListener(new c7(this, (byte) 10));
        ?? ub1Var = new ub1((byte) 6, context3, this);
        this.b = ub1Var;
        ti7 ti7Var = xi7Var.J;
        boolean z3 = xi7Var.b;
        zh7 zh7Var3 = xi7Var.d;
        Drawable m2 = ((px1) ti7Var).m();
        if (((px1) ti7Var).f == null) {
            int i3 = ord.a;
        }
        ub1Var.O(m2);
        ub1Var.setOccupyStatusBar(false);
        ub1Var.setOutlineProvider(new yn0(this, (byte) 7));
        ub1Var.setClipToOutline(true);
        ub1Var.setElevation(an.M(4.0f));
        di7 di7Var = new di7(context3, ti7Var);
        this.c = di7Var;
        qsd.h(ord.m8, ti7Var, di7Var);
        li7 li7Var = new li7(this);
        this.e = li7Var;
        li7Var.D = new lu1(this, b);
        cw cwVar = new cw(this, context3, ti7Var, (byte) 27);
        this.f = cwVar;
        ni7 ni7Var = new ni7(this, cwVar, ti7Var);
        this.h = ni7Var;
        cwVar.setItemAnimator(ni7Var);
        cwVar.setOnScrollListener(new ts2(this, (byte) 28));
        cwVar.setOnItemClickListener(new oi7(this));
        jt jtVar = new jt(this, (byte) 5);
        this.n = jtVar;
        cwVar.setAdapter(jtVar);
        cwVar.setPadding(0, an.M(4.0f), 0, an.M(4.0f));
        ch7 ch7Var = new ch7(this, b);
        ch7Var.O = new rt0(this, b3);
        cwVar.setClipToPadding(false);
        cwVar.setLayoutManager(ch7Var);
        cwVar.i(new rm3((byte) 8));
        ub1Var.addView(cwVar);
        addView(ub1Var, tzg.d(-1, 400.0f, 0, 8.0f, 0.0f, 8.0f, 0.0f));
        ub1Var.addView(di7Var, tzg.c(-2.0f, -1));
        ?? actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert2, 1, ti7Var, getContext());
        this.s = actionBarPopupWindow$ActionBarPopupWindowLayout;
        actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().setOnForegroundOpenFinished(new ii7(this, b));
        eo0 c = xi7Var.K.c(actionBarPopupWindow$ActionBarPopupWindowLayout, null, false);
        c.q(r1g.k(ti7Var));
        c.r(an.M(8.0f));
        c.V.e = true;
        c.s(an.M(12.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(c);
        addView(actionBarPopupWindow$ActionBarPopupWindowLayout, tzg.c(-2.0f, -2));
        if (i == 0) {
            xh7 xh7Var = zh7Var3.a;
            boolean z4 = zh7Var3.s;
            if (xh7Var != null) {
                if (!xh7Var.j || zh7Var3.i) {
                    r12 = 0;
                    zh7Var = zh7Var3;
                } else {
                    LinearLayout j = de9.j(context3, 1);
                    if (z3) {
                        linearLayout = j;
                        zh7Var2 = zh7Var3;
                        z2 = true;
                    } else {
                        ?? r9 = j;
                        zh7Var2 = zh7Var3;
                        c8 c8Var = new c8(0, xi7Var.J, context3, true, false);
                        c8Var.k(qo6.M0(2131753710, null), R.drawable.msg_arrow_back, null);
                        c8Var.setOnClickListener(new View.OnClickListener(this) { // from class: ei7
                            public final /* synthetic */ ri7 b;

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
                                ri7 ri7Var3 = this.b;
                                switch (b4) {
                                    case 0:
                                        ri7Var3.g0.d.d = null;
                                        ri7Var3.e.e(false);
                                        ri7Var3.g(false, false);
                                        ri7Var3.s.getSwipeBack().b(true);
                                        break;
                                    case 1:
                                        li7 li7Var2 = ri7Var3.e;
                                        xi7 xi7Var2 = ri7Var3.g0;
                                        if (ri7Var3.a(null) != null) {
                                            if (li7Var2.v - li7Var2.u <= kq7.w1(xi7Var2.x).r4.e2.f()) {
                                                xpd xpdVar = li7Var2.W;
                                                vh7 a = ri7Var3.a(xpdVar != null ? ((wf2) xpdVar).getMessageObject() : null);
                                                zh7 zh7Var4 = xi7Var2.d;
                                                int i5 = li7Var2.u;
                                                zh7Var4.e = i5;
                                                int i6 = li7Var2.v;
                                                zh7Var4.f = i6;
                                                zh7Var4.d = gx1.b(i5, i6, a);
                                                xi7Var2.b();
                                                xi7Var2.a(true);
                                                break;
                                            } else {
                                                ri7Var3.f();
                                                break;
                                            }
                                        }
                                        break;
                                    case 2:
                                        li7 li7Var3 = ri7Var3.e;
                                        xi7 xi7Var3 = ri7Var3.g0;
                                        zh7 zh7Var5 = xi7Var3.d;
                                        int i7 = xi7Var3.x;
                                        boolean z5 = xi7Var3.b;
                                        if (zh7Var5.d != null && !z5) {
                                            zh7Var5.d = null;
                                            li7Var3.e(false);
                                            ri7Var3.g(false, true);
                                            ri7Var3.l(true);
                                            break;
                                        } else if (li7Var3.v - li7Var3.u <= kq7.w1(i7).r4.e2.f()) {
                                            vh7 a2 = ri7Var3.a(null);
                                            if (a2 != null) {
                                                if (!li7Var3.w()) {
                                                    zh7Var5.e = 0;
                                                    int min = Math.min(kq7.w1(i7).r4.e2.f(), gx1.d(a2));
                                                    zh7Var5.f = min;
                                                    zh7Var5.d = gx1.b(zh7Var5.e, min, a2);
                                                    View b5 = ri7Var3.b();
                                                    if (b5 instanceof wf2) {
                                                        li7Var3.Z((wf2) b5, zh7Var5.e, zh7Var5.f);
                                                    }
                                                    if (!z5) {
                                                        ri7Var3.s.getSwipeBack().e(ri7Var3.M);
                                                    }
                                                    ri7Var3.g(true, true);
                                                    break;
                                                } else {
                                                    zh7Var5.e = li7Var3.u;
                                                    zh7Var5.f = li7Var3.v;
                                                    xpd xpdVar2 = li7Var3.W;
                                                    zh7Var5.d = gx1.b(zh7Var5.e, zh7Var5.f, ri7Var3.a(xpdVar2 != null ? ((wf2) xpdVar2).getMessageObject() : null));
                                                    xi7Var3.b();
                                                    xi7Var3.a(true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            ri7Var3.f();
                                            break;
                                        }
                                        break;
                                    case 3:
                                        ri7Var3.g0.c(false);
                                        break;
                                    case 4:
                                        ri7Var3.g0.c(false);
                                        break;
                                    case 5:
                                        ri7Var3.g0.a(true);
                                        break;
                                    case 6:
                                        xi7 xi7Var4 = ri7Var3.g0;
                                        if (!xi7Var4.b) {
                                            av1 av1Var = (av1) xi7Var4;
                                            av1Var.a(true);
                                            rx1 rx1Var = av1Var.L;
                                            rx1Var.K5 = null;
                                            rx1Var.I5 = null;
                                            rx1Var.C5.f(null, null, rx1Var.q6, null);
                                            rx1Var.L6();
                                            break;
                                        } else {
                                            av1 av1Var2 = (av1) xi7Var4;
                                            av1Var2.a(true);
                                            rx1 rx1Var2 = av1Var2.L;
                                            rx1Var2.I5 = null;
                                            rx1Var2.sc(rx1Var2.K5);
                                            break;
                                        }
                                    case 7:
                                        ri7Var3.g0.c(true);
                                        break;
                                    case 8:
                                        ri7Var3.g0.a(true);
                                        break;
                                    case 9:
                                        av1 av1Var3 = (av1) ri7Var3.g0;
                                        av1Var3.a(true);
                                        rx1 rx1Var3 = av1Var3.L;
                                        rx1Var3.C5.d(null, rx1Var3.q6);
                                        rx1Var3.L6();
                                        break;
                                    case 10:
                                        ri7Var3.g0.a(true);
                                        break;
                                    case 11:
                                        av1 av1Var4 = (av1) ri7Var3.g0;
                                        av1Var4.a(true);
                                        rx1 rx1Var4 = av1Var4.L;
                                        rx1Var4.d6 = null;
                                        eu1 eu1Var = rx1Var4.e0;
                                        if (eu1Var != null) {
                                            eu1Var.P3 = null;
                                            eu1Var.Q3 = false;
                                        }
                                        zh7 zh7Var6 = rx1Var4.C5;
                                        if (zh7Var6 != null) {
                                            i4 = ((e) rx1Var4).currentAccount;
                                            vh7 vh7Var = rx1Var4.K5;
                                            zh7Var6.e(i4, null, null, vh7Var == rx1Var4.q4 ? null : vh7Var, rx1Var4.I5, rx1Var4.M5);
                                        }
                                        rx1Var4.L6();
                                        break;
                                    case 12:
                                        zh7 zh7Var7 = ri7Var3.g0.d;
                                        if (zh7Var7.o) {
                                            boolean z6 = !zh7Var7.q;
                                            zh7Var7.q = z6;
                                            ri7Var3.K.a(z6, true);
                                            ri7Var3.L.a(zh7Var7.q, true);
                                            if (ri7Var3.r.e.size() > 0 && (message2 = ((vh7) ri7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                                boolean z7 = zh7Var7.q;
                                                messageMedia2.force_small_media = z7;
                                                messageMedia2.force_large_media = !z7;
                                            }
                                            if (ri7Var3.r.f.size() > 0 && (message = ((vh7) ri7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                                boolean z8 = zh7Var7.q;
                                                messageMedia.force_small_media = z8;
                                                messageMedia.force_large_media = !z8;
                                            }
                                            ri7Var3.i();
                                            ri7Var3.b0 = true;
                                            break;
                                        }
                                        break;
                                    default:
                                        zh7 zh7Var8 = ri7Var3.g0.d;
                                        boolean z9 = zh7Var8.r;
                                        zh7Var8.r = !z9;
                                        ri7Var3.I.a(z9, true);
                                        if (ri7Var3.r.e.size() > 0 && (message4 = ((vh7) ri7Var3.r.e.get(0)).k) != null) {
                                            message4.invert_media = zh7Var8.r;
                                        }
                                        if (ri7Var3.r.f.size() > 0 && (message3 = ((vh7) ri7Var3.r.f.get(0)).k) != null) {
                                            message3.invert_media = zh7Var8.r;
                                        }
                                        ri7Var3.i();
                                        ri7Var3.b0 = true;
                                        break;
                                }
                            }
                        });
                        r9.addView(c8Var, tzg.o(-1, 48));
                        l8 l8Var = new l8(context3, ti7Var);
                        qsd.i(l8Var, qsd.K(0.06f, ord.y8), ti7Var);
                        l8Var.setTag(R.id.fit_width_tag, 1);
                        r9.addView(l8Var, tzg.o(-1, 8));
                        c8 c8Var2 = new c8(0, xi7Var.J, context3, false, true);
                        c8Var2.k(qo6.M0(2131745994, null), R.drawable.menu_quote_specific, null);
                        z2 = true;
                        final boolean z5 = true ? 1 : 0;
                        c8Var2.setOnClickListener(new View.OnClickListener(this) { // from class: ei7
                            public final /* synthetic */ ri7 b;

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
                                ri7 ri7Var3 = this.b;
                                switch (b4) {
                                    case 0:
                                        ri7Var3.g0.d.d = null;
                                        ri7Var3.e.e(false);
                                        ri7Var3.g(false, false);
                                        ri7Var3.s.getSwipeBack().b(true);
                                        break;
                                    case 1:
                                        li7 li7Var2 = ri7Var3.e;
                                        xi7 xi7Var2 = ri7Var3.g0;
                                        if (ri7Var3.a(null) != null) {
                                            if (li7Var2.v - li7Var2.u <= kq7.w1(xi7Var2.x).r4.e2.f()) {
                                                xpd xpdVar = li7Var2.W;
                                                vh7 a = ri7Var3.a(xpdVar != null ? ((wf2) xpdVar).getMessageObject() : null);
                                                zh7 zh7Var4 = xi7Var2.d;
                                                int i5 = li7Var2.u;
                                                zh7Var4.e = i5;
                                                int i6 = li7Var2.v;
                                                zh7Var4.f = i6;
                                                zh7Var4.d = gx1.b(i5, i6, a);
                                                xi7Var2.b();
                                                xi7Var2.a(true);
                                                break;
                                            } else {
                                                ri7Var3.f();
                                                break;
                                            }
                                        }
                                        break;
                                    case 2:
                                        li7 li7Var3 = ri7Var3.e;
                                        xi7 xi7Var3 = ri7Var3.g0;
                                        zh7 zh7Var5 = xi7Var3.d;
                                        int i7 = xi7Var3.x;
                                        boolean z52 = xi7Var3.b;
                                        if (zh7Var5.d != null && !z52) {
                                            zh7Var5.d = null;
                                            li7Var3.e(false);
                                            ri7Var3.g(false, true);
                                            ri7Var3.l(true);
                                            break;
                                        } else if (li7Var3.v - li7Var3.u <= kq7.w1(i7).r4.e2.f()) {
                                            vh7 a2 = ri7Var3.a(null);
                                            if (a2 != null) {
                                                if (!li7Var3.w()) {
                                                    zh7Var5.e = 0;
                                                    int min = Math.min(kq7.w1(i7).r4.e2.f(), gx1.d(a2));
                                                    zh7Var5.f = min;
                                                    zh7Var5.d = gx1.b(zh7Var5.e, min, a2);
                                                    View b5 = ri7Var3.b();
                                                    if (b5 instanceof wf2) {
                                                        li7Var3.Z((wf2) b5, zh7Var5.e, zh7Var5.f);
                                                    }
                                                    if (!z52) {
                                                        ri7Var3.s.getSwipeBack().e(ri7Var3.M);
                                                    }
                                                    ri7Var3.g(true, true);
                                                    break;
                                                } else {
                                                    zh7Var5.e = li7Var3.u;
                                                    zh7Var5.f = li7Var3.v;
                                                    xpd xpdVar2 = li7Var3.W;
                                                    zh7Var5.d = gx1.b(zh7Var5.e, zh7Var5.f, ri7Var3.a(xpdVar2 != null ? ((wf2) xpdVar2).getMessageObject() : null));
                                                    xi7Var3.b();
                                                    xi7Var3.a(true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            ri7Var3.f();
                                            break;
                                        }
                                        break;
                                    case 3:
                                        ri7Var3.g0.c(false);
                                        break;
                                    case 4:
                                        ri7Var3.g0.c(false);
                                        break;
                                    case 5:
                                        ri7Var3.g0.a(true);
                                        break;
                                    case 6:
                                        xi7 xi7Var4 = ri7Var3.g0;
                                        if (!xi7Var4.b) {
                                            av1 av1Var = (av1) xi7Var4;
                                            av1Var.a(true);
                                            rx1 rx1Var = av1Var.L;
                                            rx1Var.K5 = null;
                                            rx1Var.I5 = null;
                                            rx1Var.C5.f(null, null, rx1Var.q6, null);
                                            rx1Var.L6();
                                            break;
                                        } else {
                                            av1 av1Var2 = (av1) xi7Var4;
                                            av1Var2.a(true);
                                            rx1 rx1Var2 = av1Var2.L;
                                            rx1Var2.I5 = null;
                                            rx1Var2.sc(rx1Var2.K5);
                                            break;
                                        }
                                    case 7:
                                        ri7Var3.g0.c(true);
                                        break;
                                    case 8:
                                        ri7Var3.g0.a(true);
                                        break;
                                    case 9:
                                        av1 av1Var3 = (av1) ri7Var3.g0;
                                        av1Var3.a(true);
                                        rx1 rx1Var3 = av1Var3.L;
                                        rx1Var3.C5.d(null, rx1Var3.q6);
                                        rx1Var3.L6();
                                        break;
                                    case 10:
                                        ri7Var3.g0.a(true);
                                        break;
                                    case 11:
                                        av1 av1Var4 = (av1) ri7Var3.g0;
                                        av1Var4.a(true);
                                        rx1 rx1Var4 = av1Var4.L;
                                        rx1Var4.d6 = null;
                                        eu1 eu1Var = rx1Var4.e0;
                                        if (eu1Var != null) {
                                            eu1Var.P3 = null;
                                            eu1Var.Q3 = false;
                                        }
                                        zh7 zh7Var6 = rx1Var4.C5;
                                        if (zh7Var6 != null) {
                                            i4 = ((e) rx1Var4).currentAccount;
                                            vh7 vh7Var = rx1Var4.K5;
                                            zh7Var6.e(i4, null, null, vh7Var == rx1Var4.q4 ? null : vh7Var, rx1Var4.I5, rx1Var4.M5);
                                        }
                                        rx1Var4.L6();
                                        break;
                                    case 12:
                                        zh7 zh7Var7 = ri7Var3.g0.d;
                                        if (zh7Var7.o) {
                                            boolean z6 = !zh7Var7.q;
                                            zh7Var7.q = z6;
                                            ri7Var3.K.a(z6, true);
                                            ri7Var3.L.a(zh7Var7.q, true);
                                            if (ri7Var3.r.e.size() > 0 && (message2 = ((vh7) ri7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                                boolean z7 = zh7Var7.q;
                                                messageMedia2.force_small_media = z7;
                                                messageMedia2.force_large_media = !z7;
                                            }
                                            if (ri7Var3.r.f.size() > 0 && (message = ((vh7) ri7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                                boolean z8 = zh7Var7.q;
                                                messageMedia.force_small_media = z8;
                                                messageMedia.force_large_media = !z8;
                                            }
                                            ri7Var3.i();
                                            ri7Var3.b0 = true;
                                            break;
                                        }
                                        break;
                                    default:
                                        zh7 zh7Var8 = ri7Var3.g0.d;
                                        boolean z9 = zh7Var8.r;
                                        zh7Var8.r = !z9;
                                        ri7Var3.I.a(z9, true);
                                        if (ri7Var3.r.e.size() > 0 && (message4 = ((vh7) ri7Var3.r.e.get(0)).k) != null) {
                                            message4.invert_media = zh7Var8.r;
                                        }
                                        if (ri7Var3.r.f.size() > 0 && (message3 = ((vh7) ri7Var3.r.f.get(0)).k) != null) {
                                            message3.invert_media = zh7Var8.r;
                                        }
                                        ri7Var3.i();
                                        ri7Var3.b0 = true;
                                        break;
                                }
                            }
                        });
                        r9.addView(c8Var2, tzg.o(-1, 48));
                        linearLayout = r9;
                    }
                    this.M = actionBarPopupWindow$ActionBarPopupWindowLayout.b(linearLayout);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().setStickToRight(z2);
                    FrameLayout frameLayout = new FrameLayout(context3);
                    r12 = 0;
                    ki7 ki7Var = new ki7(context, 1, true, false, xi7Var.J, (byte) 0);
                    this.w = ki7Var;
                    ki7Var.k(qo6.M0(z3 ? 2131745994 : 2131745209, null), R.drawable.menu_select_quote, null);
                    ki7 ki7Var2 = new ki7(context, 1, true, false, xi7Var.J, (byte) 1);
                    context3 = context;
                    this.x = ki7Var2;
                    ki7Var2.k(qo6.M0(2131751995, null), R.drawable.menu_quote_delete, null);
                    int i4 = ord.C5;
                    e4a W = ord.W(ord.u0(i4, ti7Var), 6, 0);
                    msd M = qsd.M(i4);
                    frameLayout.setBackground(W);
                    qsd.j(frameLayout, W, null, M, ti7Var);
                    final byte b4 = 2;
                    frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: ei7
                        public final /* synthetic */ ri7 b;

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
                            ri7 ri7Var3 = this.b;
                            switch (b42) {
                                case 0:
                                    ri7Var3.g0.d.d = null;
                                    ri7Var3.e.e(false);
                                    ri7Var3.g(false, false);
                                    ri7Var3.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    li7 li7Var2 = ri7Var3.e;
                                    xi7 xi7Var2 = ri7Var3.g0;
                                    if (ri7Var3.a(null) != null) {
                                        if (li7Var2.v - li7Var2.u <= kq7.w1(xi7Var2.x).r4.e2.f()) {
                                            xpd xpdVar = li7Var2.W;
                                            vh7 a = ri7Var3.a(xpdVar != null ? ((wf2) xpdVar).getMessageObject() : null);
                                            zh7 zh7Var4 = xi7Var2.d;
                                            int i5 = li7Var2.u;
                                            zh7Var4.e = i5;
                                            int i6 = li7Var2.v;
                                            zh7Var4.f = i6;
                                            zh7Var4.d = gx1.b(i5, i6, a);
                                            xi7Var2.b();
                                            xi7Var2.a(true);
                                            break;
                                        } else {
                                            ri7Var3.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    li7 li7Var3 = ri7Var3.e;
                                    xi7 xi7Var3 = ri7Var3.g0;
                                    zh7 zh7Var5 = xi7Var3.d;
                                    int i7 = xi7Var3.x;
                                    boolean z52 = xi7Var3.b;
                                    if (zh7Var5.d != null && !z52) {
                                        zh7Var5.d = null;
                                        li7Var3.e(false);
                                        ri7Var3.g(false, true);
                                        ri7Var3.l(true);
                                        break;
                                    } else if (li7Var3.v - li7Var3.u <= kq7.w1(i7).r4.e2.f()) {
                                        vh7 a2 = ri7Var3.a(null);
                                        if (a2 != null) {
                                            if (!li7Var3.w()) {
                                                zh7Var5.e = 0;
                                                int min = Math.min(kq7.w1(i7).r4.e2.f(), gx1.d(a2));
                                                zh7Var5.f = min;
                                                zh7Var5.d = gx1.b(zh7Var5.e, min, a2);
                                                View b5 = ri7Var3.b();
                                                if (b5 instanceof wf2) {
                                                    li7Var3.Z((wf2) b5, zh7Var5.e, zh7Var5.f);
                                                }
                                                if (!z52) {
                                                    ri7Var3.s.getSwipeBack().e(ri7Var3.M);
                                                }
                                                ri7Var3.g(true, true);
                                                break;
                                            } else {
                                                zh7Var5.e = li7Var3.u;
                                                zh7Var5.f = li7Var3.v;
                                                xpd xpdVar2 = li7Var3.W;
                                                zh7Var5.d = gx1.b(zh7Var5.e, zh7Var5.f, ri7Var3.a(xpdVar2 != null ? ((wf2) xpdVar2).getMessageObject() : null));
                                                xi7Var3.b();
                                                xi7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        ri7Var3.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    ri7Var3.g0.c(false);
                                    break;
                                case 4:
                                    ri7Var3.g0.c(false);
                                    break;
                                case 5:
                                    ri7Var3.g0.a(true);
                                    break;
                                case 6:
                                    xi7 xi7Var4 = ri7Var3.g0;
                                    if (!xi7Var4.b) {
                                        av1 av1Var = (av1) xi7Var4;
                                        av1Var.a(true);
                                        rx1 rx1Var = av1Var.L;
                                        rx1Var.K5 = null;
                                        rx1Var.I5 = null;
                                        rx1Var.C5.f(null, null, rx1Var.q6, null);
                                        rx1Var.L6();
                                        break;
                                    } else {
                                        av1 av1Var2 = (av1) xi7Var4;
                                        av1Var2.a(true);
                                        rx1 rx1Var2 = av1Var2.L;
                                        rx1Var2.I5 = null;
                                        rx1Var2.sc(rx1Var2.K5);
                                        break;
                                    }
                                case 7:
                                    ri7Var3.g0.c(true);
                                    break;
                                case 8:
                                    ri7Var3.g0.a(true);
                                    break;
                                case 9:
                                    av1 av1Var3 = (av1) ri7Var3.g0;
                                    av1Var3.a(true);
                                    rx1 rx1Var3 = av1Var3.L;
                                    rx1Var3.C5.d(null, rx1Var3.q6);
                                    rx1Var3.L6();
                                    break;
                                case 10:
                                    ri7Var3.g0.a(true);
                                    break;
                                case 11:
                                    av1 av1Var4 = (av1) ri7Var3.g0;
                                    av1Var4.a(true);
                                    rx1 rx1Var4 = av1Var4.L;
                                    rx1Var4.d6 = null;
                                    eu1 eu1Var = rx1Var4.e0;
                                    if (eu1Var != null) {
                                        eu1Var.P3 = null;
                                        eu1Var.Q3 = false;
                                    }
                                    zh7 zh7Var6 = rx1Var4.C5;
                                    if (zh7Var6 != null) {
                                        i42 = ((e) rx1Var4).currentAccount;
                                        vh7 vh7Var = rx1Var4.K5;
                                        zh7Var6.e(i42, null, null, vh7Var == rx1Var4.q4 ? null : vh7Var, rx1Var4.I5, rx1Var4.M5);
                                    }
                                    rx1Var4.L6();
                                    break;
                                case 12:
                                    zh7 zh7Var7 = ri7Var3.g0.d;
                                    if (zh7Var7.o) {
                                        boolean z6 = !zh7Var7.q;
                                        zh7Var7.q = z6;
                                        ri7Var3.K.a(z6, true);
                                        ri7Var3.L.a(zh7Var7.q, true);
                                        if (ri7Var3.r.e.size() > 0 && (message2 = ((vh7) ri7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z7 = zh7Var7.q;
                                            messageMedia2.force_small_media = z7;
                                            messageMedia2.force_large_media = !z7;
                                        }
                                        if (ri7Var3.r.f.size() > 0 && (message = ((vh7) ri7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z8 = zh7Var7.q;
                                            messageMedia.force_small_media = z8;
                                            messageMedia.force_large_media = !z8;
                                        }
                                        ri7Var3.i();
                                        ri7Var3.b0 = true;
                                        break;
                                    }
                                    break;
                                default:
                                    zh7 zh7Var8 = ri7Var3.g0.d;
                                    boolean z9 = zh7Var8.r;
                                    zh7Var8.r = !z9;
                                    ri7Var3.I.a(z9, true);
                                    if (ri7Var3.r.e.size() > 0 && (message4 = ((vh7) ri7Var3.r.e.get(0)).k) != null) {
                                        message4.invert_media = zh7Var8.r;
                                    }
                                    if (ri7Var3.r.f.size() > 0 && (message3 = ((vh7) ri7Var3.r.f.get(0)).k) != null) {
                                        message3.invert_media = zh7Var8.r;
                                    }
                                    ri7Var3.i();
                                    ri7Var3.b0 = true;
                                    break;
                            }
                        }
                    });
                    frameLayout.addView(ki7Var, tzg.c(48.0f, -1));
                    frameLayout.addView(ki7Var2, tzg.c(48.0f, -1));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout, tzg.o(-1, 48));
                    zh7Var = zh7Var2;
                }
                if (!zh7Var.t && !z4 && !zh7Var.u) {
                    ?? frameLayout2 = new FrameLayout(context3);
                    ?? c8Var3 = new c8(1, xi7Var.J, context3, false, false);
                    this.y = c8Var3;
                    c8Var3.k(qo6.M0(2131745815, r12), R.drawable.msg_forward_replace, r12);
                    final byte b5 = 3;
                    c8Var3.setOnClickListener(new View.OnClickListener(this) { // from class: ei7
                        public final /* synthetic */ ri7 b;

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
                            ri7 ri7Var3 = this.b;
                            switch (b42) {
                                case 0:
                                    ri7Var3.g0.d.d = null;
                                    ri7Var3.e.e(false);
                                    ri7Var3.g(false, false);
                                    ri7Var3.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    li7 li7Var2 = ri7Var3.e;
                                    xi7 xi7Var2 = ri7Var3.g0;
                                    if (ri7Var3.a(null) != null) {
                                        if (li7Var2.v - li7Var2.u <= kq7.w1(xi7Var2.x).r4.e2.f()) {
                                            xpd xpdVar = li7Var2.W;
                                            vh7 a = ri7Var3.a(xpdVar != null ? ((wf2) xpdVar).getMessageObject() : null);
                                            zh7 zh7Var4 = xi7Var2.d;
                                            int i5 = li7Var2.u;
                                            zh7Var4.e = i5;
                                            int i6 = li7Var2.v;
                                            zh7Var4.f = i6;
                                            zh7Var4.d = gx1.b(i5, i6, a);
                                            xi7Var2.b();
                                            xi7Var2.a(true);
                                            break;
                                        } else {
                                            ri7Var3.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    li7 li7Var3 = ri7Var3.e;
                                    xi7 xi7Var3 = ri7Var3.g0;
                                    zh7 zh7Var5 = xi7Var3.d;
                                    int i7 = xi7Var3.x;
                                    boolean z52 = xi7Var3.b;
                                    if (zh7Var5.d != null && !z52) {
                                        zh7Var5.d = null;
                                        li7Var3.e(false);
                                        ri7Var3.g(false, true);
                                        ri7Var3.l(true);
                                        break;
                                    } else if (li7Var3.v - li7Var3.u <= kq7.w1(i7).r4.e2.f()) {
                                        vh7 a2 = ri7Var3.a(null);
                                        if (a2 != null) {
                                            if (!li7Var3.w()) {
                                                zh7Var5.e = 0;
                                                int min = Math.min(kq7.w1(i7).r4.e2.f(), gx1.d(a2));
                                                zh7Var5.f = min;
                                                zh7Var5.d = gx1.b(zh7Var5.e, min, a2);
                                                View b52 = ri7Var3.b();
                                                if (b52 instanceof wf2) {
                                                    li7Var3.Z((wf2) b52, zh7Var5.e, zh7Var5.f);
                                                }
                                                if (!z52) {
                                                    ri7Var3.s.getSwipeBack().e(ri7Var3.M);
                                                }
                                                ri7Var3.g(true, true);
                                                break;
                                            } else {
                                                zh7Var5.e = li7Var3.u;
                                                zh7Var5.f = li7Var3.v;
                                                xpd xpdVar2 = li7Var3.W;
                                                zh7Var5.d = gx1.b(zh7Var5.e, zh7Var5.f, ri7Var3.a(xpdVar2 != null ? ((wf2) xpdVar2).getMessageObject() : null));
                                                xi7Var3.b();
                                                xi7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        ri7Var3.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    ri7Var3.g0.c(false);
                                    break;
                                case 4:
                                    ri7Var3.g0.c(false);
                                    break;
                                case 5:
                                    ri7Var3.g0.a(true);
                                    break;
                                case 6:
                                    xi7 xi7Var4 = ri7Var3.g0;
                                    if (!xi7Var4.b) {
                                        av1 av1Var = (av1) xi7Var4;
                                        av1Var.a(true);
                                        rx1 rx1Var = av1Var.L;
                                        rx1Var.K5 = null;
                                        rx1Var.I5 = null;
                                        rx1Var.C5.f(null, null, rx1Var.q6, null);
                                        rx1Var.L6();
                                        break;
                                    } else {
                                        av1 av1Var2 = (av1) xi7Var4;
                                        av1Var2.a(true);
                                        rx1 rx1Var2 = av1Var2.L;
                                        rx1Var2.I5 = null;
                                        rx1Var2.sc(rx1Var2.K5);
                                        break;
                                    }
                                case 7:
                                    ri7Var3.g0.c(true);
                                    break;
                                case 8:
                                    ri7Var3.g0.a(true);
                                    break;
                                case 9:
                                    av1 av1Var3 = (av1) ri7Var3.g0;
                                    av1Var3.a(true);
                                    rx1 rx1Var3 = av1Var3.L;
                                    rx1Var3.C5.d(null, rx1Var3.q6);
                                    rx1Var3.L6();
                                    break;
                                case 10:
                                    ri7Var3.g0.a(true);
                                    break;
                                case 11:
                                    av1 av1Var4 = (av1) ri7Var3.g0;
                                    av1Var4.a(true);
                                    rx1 rx1Var4 = av1Var4.L;
                                    rx1Var4.d6 = null;
                                    eu1 eu1Var = rx1Var4.e0;
                                    if (eu1Var != null) {
                                        eu1Var.P3 = null;
                                        eu1Var.Q3 = false;
                                    }
                                    zh7 zh7Var6 = rx1Var4.C5;
                                    if (zh7Var6 != null) {
                                        i42 = ((e) rx1Var4).currentAccount;
                                        vh7 vh7Var = rx1Var4.K5;
                                        zh7Var6.e(i42, null, null, vh7Var == rx1Var4.q4 ? null : vh7Var, rx1Var4.I5, rx1Var4.M5);
                                    }
                                    rx1Var4.L6();
                                    break;
                                case 12:
                                    zh7 zh7Var7 = ri7Var3.g0.d;
                                    if (zh7Var7.o) {
                                        boolean z6 = !zh7Var7.q;
                                        zh7Var7.q = z6;
                                        ri7Var3.K.a(z6, true);
                                        ri7Var3.L.a(zh7Var7.q, true);
                                        if (ri7Var3.r.e.size() > 0 && (message2 = ((vh7) ri7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z7 = zh7Var7.q;
                                            messageMedia2.force_small_media = z7;
                                            messageMedia2.force_large_media = !z7;
                                        }
                                        if (ri7Var3.r.f.size() > 0 && (message = ((vh7) ri7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z8 = zh7Var7.q;
                                            messageMedia.force_small_media = z8;
                                            messageMedia.force_large_media = !z8;
                                        }
                                        ri7Var3.i();
                                        ri7Var3.b0 = true;
                                        break;
                                    }
                                    break;
                                default:
                                    zh7 zh7Var8 = ri7Var3.g0.d;
                                    boolean z9 = zh7Var8.r;
                                    zh7Var8.r = !z9;
                                    ri7Var3.I.a(z9, true);
                                    if (ri7Var3.r.e.size() > 0 && (message4 = ((vh7) ri7Var3.r.e.get(0)).k) != null) {
                                        message4.invert_media = zh7Var8.r;
                                    }
                                    if (ri7Var3.r.f.size() > 0 && (message3 = ((vh7) ri7Var3.r.f.get(0)).k) != null) {
                                        message3.invert_media = zh7Var8.r;
                                    }
                                    ri7Var3.i();
                                    ri7Var3.b0 = true;
                                    break;
                            }
                        }
                    });
                    context3 = context;
                    ?? c8Var4 = new c8(1, xi7Var.J, context3, false, false);
                    this.H = c8Var4;
                    c8Var4.k(qo6.M0(2131745992, r12), R.drawable.msg_forward_replace, r12);
                    final byte b6 = 4;
                    c8Var4.setOnClickListener(new View.OnClickListener(this) { // from class: ei7
                        public final /* synthetic */ ri7 b;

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
                            ri7 ri7Var3 = this.b;
                            switch (b42) {
                                case 0:
                                    ri7Var3.g0.d.d = null;
                                    ri7Var3.e.e(false);
                                    ri7Var3.g(false, false);
                                    ri7Var3.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    li7 li7Var2 = ri7Var3.e;
                                    xi7 xi7Var2 = ri7Var3.g0;
                                    if (ri7Var3.a(null) != null) {
                                        if (li7Var2.v - li7Var2.u <= kq7.w1(xi7Var2.x).r4.e2.f()) {
                                            xpd xpdVar = li7Var2.W;
                                            vh7 a = ri7Var3.a(xpdVar != null ? ((wf2) xpdVar).getMessageObject() : null);
                                            zh7 zh7Var4 = xi7Var2.d;
                                            int i5 = li7Var2.u;
                                            zh7Var4.e = i5;
                                            int i6 = li7Var2.v;
                                            zh7Var4.f = i6;
                                            zh7Var4.d = gx1.b(i5, i6, a);
                                            xi7Var2.b();
                                            xi7Var2.a(true);
                                            break;
                                        } else {
                                            ri7Var3.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    li7 li7Var3 = ri7Var3.e;
                                    xi7 xi7Var3 = ri7Var3.g0;
                                    zh7 zh7Var5 = xi7Var3.d;
                                    int i7 = xi7Var3.x;
                                    boolean z52 = xi7Var3.b;
                                    if (zh7Var5.d != null && !z52) {
                                        zh7Var5.d = null;
                                        li7Var3.e(false);
                                        ri7Var3.g(false, true);
                                        ri7Var3.l(true);
                                        break;
                                    } else if (li7Var3.v - li7Var3.u <= kq7.w1(i7).r4.e2.f()) {
                                        vh7 a2 = ri7Var3.a(null);
                                        if (a2 != null) {
                                            if (!li7Var3.w()) {
                                                zh7Var5.e = 0;
                                                int min = Math.min(kq7.w1(i7).r4.e2.f(), gx1.d(a2));
                                                zh7Var5.f = min;
                                                zh7Var5.d = gx1.b(zh7Var5.e, min, a2);
                                                View b52 = ri7Var3.b();
                                                if (b52 instanceof wf2) {
                                                    li7Var3.Z((wf2) b52, zh7Var5.e, zh7Var5.f);
                                                }
                                                if (!z52) {
                                                    ri7Var3.s.getSwipeBack().e(ri7Var3.M);
                                                }
                                                ri7Var3.g(true, true);
                                                break;
                                            } else {
                                                zh7Var5.e = li7Var3.u;
                                                zh7Var5.f = li7Var3.v;
                                                xpd xpdVar2 = li7Var3.W;
                                                zh7Var5.d = gx1.b(zh7Var5.e, zh7Var5.f, ri7Var3.a(xpdVar2 != null ? ((wf2) xpdVar2).getMessageObject() : null));
                                                xi7Var3.b();
                                                xi7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        ri7Var3.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    ri7Var3.g0.c(false);
                                    break;
                                case 4:
                                    ri7Var3.g0.c(false);
                                    break;
                                case 5:
                                    ri7Var3.g0.a(true);
                                    break;
                                case 6:
                                    xi7 xi7Var4 = ri7Var3.g0;
                                    if (!xi7Var4.b) {
                                        av1 av1Var = (av1) xi7Var4;
                                        av1Var.a(true);
                                        rx1 rx1Var = av1Var.L;
                                        rx1Var.K5 = null;
                                        rx1Var.I5 = null;
                                        rx1Var.C5.f(null, null, rx1Var.q6, null);
                                        rx1Var.L6();
                                        break;
                                    } else {
                                        av1 av1Var2 = (av1) xi7Var4;
                                        av1Var2.a(true);
                                        rx1 rx1Var2 = av1Var2.L;
                                        rx1Var2.I5 = null;
                                        rx1Var2.sc(rx1Var2.K5);
                                        break;
                                    }
                                case 7:
                                    ri7Var3.g0.c(true);
                                    break;
                                case 8:
                                    ri7Var3.g0.a(true);
                                    break;
                                case 9:
                                    av1 av1Var3 = (av1) ri7Var3.g0;
                                    av1Var3.a(true);
                                    rx1 rx1Var3 = av1Var3.L;
                                    rx1Var3.C5.d(null, rx1Var3.q6);
                                    rx1Var3.L6();
                                    break;
                                case 10:
                                    ri7Var3.g0.a(true);
                                    break;
                                case 11:
                                    av1 av1Var4 = (av1) ri7Var3.g0;
                                    av1Var4.a(true);
                                    rx1 rx1Var4 = av1Var4.L;
                                    rx1Var4.d6 = null;
                                    eu1 eu1Var = rx1Var4.e0;
                                    if (eu1Var != null) {
                                        eu1Var.P3 = null;
                                        eu1Var.Q3 = false;
                                    }
                                    zh7 zh7Var6 = rx1Var4.C5;
                                    if (zh7Var6 != null) {
                                        i42 = ((e) rx1Var4).currentAccount;
                                        vh7 vh7Var = rx1Var4.K5;
                                        zh7Var6.e(i42, null, null, vh7Var == rx1Var4.q4 ? null : vh7Var, rx1Var4.I5, rx1Var4.M5);
                                    }
                                    rx1Var4.L6();
                                    break;
                                case 12:
                                    zh7 zh7Var7 = ri7Var3.g0.d;
                                    if (zh7Var7.o) {
                                        boolean z6 = !zh7Var7.q;
                                        zh7Var7.q = z6;
                                        ri7Var3.K.a(z6, true);
                                        ri7Var3.L.a(zh7Var7.q, true);
                                        if (ri7Var3.r.e.size() > 0 && (message2 = ((vh7) ri7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z7 = zh7Var7.q;
                                            messageMedia2.force_small_media = z7;
                                            messageMedia2.force_large_media = !z7;
                                        }
                                        if (ri7Var3.r.f.size() > 0 && (message = ((vh7) ri7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z8 = zh7Var7.q;
                                            messageMedia.force_small_media = z8;
                                            messageMedia.force_large_media = !z8;
                                        }
                                        ri7Var3.i();
                                        ri7Var3.b0 = true;
                                        break;
                                    }
                                    break;
                                default:
                                    zh7 zh7Var8 = ri7Var3.g0.d;
                                    boolean z9 = zh7Var8.r;
                                    zh7Var8.r = !z9;
                                    ri7Var3.I.a(z9, true);
                                    if (ri7Var3.r.e.size() > 0 && (message4 = ((vh7) ri7Var3.r.e.get(0)).k) != null) {
                                        message4.invert_media = zh7Var8.r;
                                    }
                                    if (ri7Var3.r.f.size() > 0 && (message3 = ((vh7) ri7Var3.r.f.get(0)).k) != null) {
                                        message3.invert_media = zh7Var8.r;
                                    }
                                    ri7Var3.i();
                                    ri7Var3.b0 = true;
                                    break;
                            }
                        }
                    });
                    frameLayout2.addView(c8Var4, tzg.c(48.0f, -1));
                    frameLayout2.addView(c8Var3, tzg.c(48.0f, -1));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout2, tzg.o(-1, 48));
                }
                if (!z4 && !zh7Var.u) {
                    l8 l8Var2 = new l8(context3, ti7Var);
                    qsd.i(l8Var2, qsd.K(0.06f, ord.y8), ti7Var);
                    l8Var2.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var2, tzg.o(-1, 8));
                }
                g(zh7Var.d != null, false);
                ?? c8Var5 = new c8(1, xi7Var.J, context3, false, false);
                c8Var5.k(qo6.M0(2131754171, r12), R.drawable.msg_select, r12);
                final byte b7 = 5;
                c8Var5.setOnClickListener(new View.OnClickListener(this) { // from class: ei7
                    public final /* synthetic */ ri7 b;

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
                        ri7 ri7Var3 = this.b;
                        switch (b42) {
                            case 0:
                                ri7Var3.g0.d.d = null;
                                ri7Var3.e.e(false);
                                ri7Var3.g(false, false);
                                ri7Var3.s.getSwipeBack().b(true);
                                break;
                            case 1:
                                li7 li7Var2 = ri7Var3.e;
                                xi7 xi7Var2 = ri7Var3.g0;
                                if (ri7Var3.a(null) != null) {
                                    if (li7Var2.v - li7Var2.u <= kq7.w1(xi7Var2.x).r4.e2.f()) {
                                        xpd xpdVar = li7Var2.W;
                                        vh7 a = ri7Var3.a(xpdVar != null ? ((wf2) xpdVar).getMessageObject() : null);
                                        zh7 zh7Var4 = xi7Var2.d;
                                        int i5 = li7Var2.u;
                                        zh7Var4.e = i5;
                                        int i6 = li7Var2.v;
                                        zh7Var4.f = i6;
                                        zh7Var4.d = gx1.b(i5, i6, a);
                                        xi7Var2.b();
                                        xi7Var2.a(true);
                                        break;
                                    } else {
                                        ri7Var3.f();
                                        break;
                                    }
                                }
                                break;
                            case 2:
                                li7 li7Var3 = ri7Var3.e;
                                xi7 xi7Var3 = ri7Var3.g0;
                                zh7 zh7Var5 = xi7Var3.d;
                                int i7 = xi7Var3.x;
                                boolean z52 = xi7Var3.b;
                                if (zh7Var5.d != null && !z52) {
                                    zh7Var5.d = null;
                                    li7Var3.e(false);
                                    ri7Var3.g(false, true);
                                    ri7Var3.l(true);
                                    break;
                                } else if (li7Var3.v - li7Var3.u <= kq7.w1(i7).r4.e2.f()) {
                                    vh7 a2 = ri7Var3.a(null);
                                    if (a2 != null) {
                                        if (!li7Var3.w()) {
                                            zh7Var5.e = 0;
                                            int min = Math.min(kq7.w1(i7).r4.e2.f(), gx1.d(a2));
                                            zh7Var5.f = min;
                                            zh7Var5.d = gx1.b(zh7Var5.e, min, a2);
                                            View b52 = ri7Var3.b();
                                            if (b52 instanceof wf2) {
                                                li7Var3.Z((wf2) b52, zh7Var5.e, zh7Var5.f);
                                            }
                                            if (!z52) {
                                                ri7Var3.s.getSwipeBack().e(ri7Var3.M);
                                            }
                                            ri7Var3.g(true, true);
                                            break;
                                        } else {
                                            zh7Var5.e = li7Var3.u;
                                            zh7Var5.f = li7Var3.v;
                                            xpd xpdVar2 = li7Var3.W;
                                            zh7Var5.d = gx1.b(zh7Var5.e, zh7Var5.f, ri7Var3.a(xpdVar2 != null ? ((wf2) xpdVar2).getMessageObject() : null));
                                            xi7Var3.b();
                                            xi7Var3.a(true);
                                            break;
                                        }
                                    }
                                } else {
                                    ri7Var3.f();
                                    break;
                                }
                                break;
                            case 3:
                                ri7Var3.g0.c(false);
                                break;
                            case 4:
                                ri7Var3.g0.c(false);
                                break;
                            case 5:
                                ri7Var3.g0.a(true);
                                break;
                            case 6:
                                xi7 xi7Var4 = ri7Var3.g0;
                                if (!xi7Var4.b) {
                                    av1 av1Var = (av1) xi7Var4;
                                    av1Var.a(true);
                                    rx1 rx1Var = av1Var.L;
                                    rx1Var.K5 = null;
                                    rx1Var.I5 = null;
                                    rx1Var.C5.f(null, null, rx1Var.q6, null);
                                    rx1Var.L6();
                                    break;
                                } else {
                                    av1 av1Var2 = (av1) xi7Var4;
                                    av1Var2.a(true);
                                    rx1 rx1Var2 = av1Var2.L;
                                    rx1Var2.I5 = null;
                                    rx1Var2.sc(rx1Var2.K5);
                                    break;
                                }
                            case 7:
                                ri7Var3.g0.c(true);
                                break;
                            case 8:
                                ri7Var3.g0.a(true);
                                break;
                            case 9:
                                av1 av1Var3 = (av1) ri7Var3.g0;
                                av1Var3.a(true);
                                rx1 rx1Var3 = av1Var3.L;
                                rx1Var3.C5.d(null, rx1Var3.q6);
                                rx1Var3.L6();
                                break;
                            case 10:
                                ri7Var3.g0.a(true);
                                break;
                            case 11:
                                av1 av1Var4 = (av1) ri7Var3.g0;
                                av1Var4.a(true);
                                rx1 rx1Var4 = av1Var4.L;
                                rx1Var4.d6 = null;
                                eu1 eu1Var = rx1Var4.e0;
                                if (eu1Var != null) {
                                    eu1Var.P3 = null;
                                    eu1Var.Q3 = false;
                                }
                                zh7 zh7Var6 = rx1Var4.C5;
                                if (zh7Var6 != null) {
                                    i42 = ((e) rx1Var4).currentAccount;
                                    vh7 vh7Var = rx1Var4.K5;
                                    zh7Var6.e(i42, null, null, vh7Var == rx1Var4.q4 ? null : vh7Var, rx1Var4.I5, rx1Var4.M5);
                                }
                                rx1Var4.L6();
                                break;
                            case 12:
                                zh7 zh7Var7 = ri7Var3.g0.d;
                                if (zh7Var7.o) {
                                    boolean z6 = !zh7Var7.q;
                                    zh7Var7.q = z6;
                                    ri7Var3.K.a(z6, true);
                                    ri7Var3.L.a(zh7Var7.q, true);
                                    if (ri7Var3.r.e.size() > 0 && (message2 = ((vh7) ri7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                        boolean z7 = zh7Var7.q;
                                        messageMedia2.force_small_media = z7;
                                        messageMedia2.force_large_media = !z7;
                                    }
                                    if (ri7Var3.r.f.size() > 0 && (message = ((vh7) ri7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                        boolean z8 = zh7Var7.q;
                                        messageMedia.force_small_media = z8;
                                        messageMedia.force_large_media = !z8;
                                    }
                                    ri7Var3.i();
                                    ri7Var3.b0 = true;
                                    break;
                                }
                                break;
                            default:
                                zh7 zh7Var8 = ri7Var3.g0.d;
                                boolean z9 = zh7Var8.r;
                                zh7Var8.r = !z9;
                                ri7Var3.I.a(z9, true);
                                if (ri7Var3.r.e.size() > 0 && (message4 = ((vh7) ri7Var3.r.e.get(0)).k) != null) {
                                    message4.invert_media = zh7Var8.r;
                                }
                                if (ri7Var3.r.f.size() > 0 && (message3 = ((vh7) ri7Var3.r.f.get(0)).k) != null) {
                                    message3.invert_media = zh7Var8.r;
                                }
                                ri7Var3.i();
                                ri7Var3.b0 = true;
                                break;
                        }
                    }
                });
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var5, tzg.o(-1, 48));
                ?? c8Var6 = new c8(1, xi7Var.J, context, false, true);
                c8Var6.k(qo6.M0(z3 ? 2131751283 : 2131751282, r12), R.drawable.msg_delete, r12);
                int i5 = ord.k7;
                int i6 = ord.j7;
                c8Var6.c(i5, i6);
                c8Var6.i(0.12f, i6);
                final byte b8 = 6;
                c8Var6.setOnClickListener(new View.OnClickListener(this) { // from class: ei7
                    public final /* synthetic */ ri7 b;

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
                        ri7 ri7Var3 = this.b;
                        switch (b42) {
                            case 0:
                                ri7Var3.g0.d.d = null;
                                ri7Var3.e.e(false);
                                ri7Var3.g(false, false);
                                ri7Var3.s.getSwipeBack().b(true);
                                break;
                            case 1:
                                li7 li7Var2 = ri7Var3.e;
                                xi7 xi7Var2 = ri7Var3.g0;
                                if (ri7Var3.a(null) != null) {
                                    if (li7Var2.v - li7Var2.u <= kq7.w1(xi7Var2.x).r4.e2.f()) {
                                        xpd xpdVar = li7Var2.W;
                                        vh7 a = ri7Var3.a(xpdVar != null ? ((wf2) xpdVar).getMessageObject() : null);
                                        zh7 zh7Var4 = xi7Var2.d;
                                        int i52 = li7Var2.u;
                                        zh7Var4.e = i52;
                                        int i62 = li7Var2.v;
                                        zh7Var4.f = i62;
                                        zh7Var4.d = gx1.b(i52, i62, a);
                                        xi7Var2.b();
                                        xi7Var2.a(true);
                                        break;
                                    } else {
                                        ri7Var3.f();
                                        break;
                                    }
                                }
                                break;
                            case 2:
                                li7 li7Var3 = ri7Var3.e;
                                xi7 xi7Var3 = ri7Var3.g0;
                                zh7 zh7Var5 = xi7Var3.d;
                                int i7 = xi7Var3.x;
                                boolean z52 = xi7Var3.b;
                                if (zh7Var5.d != null && !z52) {
                                    zh7Var5.d = null;
                                    li7Var3.e(false);
                                    ri7Var3.g(false, true);
                                    ri7Var3.l(true);
                                    break;
                                } else if (li7Var3.v - li7Var3.u <= kq7.w1(i7).r4.e2.f()) {
                                    vh7 a2 = ri7Var3.a(null);
                                    if (a2 != null) {
                                        if (!li7Var3.w()) {
                                            zh7Var5.e = 0;
                                            int min = Math.min(kq7.w1(i7).r4.e2.f(), gx1.d(a2));
                                            zh7Var5.f = min;
                                            zh7Var5.d = gx1.b(zh7Var5.e, min, a2);
                                            View b52 = ri7Var3.b();
                                            if (b52 instanceof wf2) {
                                                li7Var3.Z((wf2) b52, zh7Var5.e, zh7Var5.f);
                                            }
                                            if (!z52) {
                                                ri7Var3.s.getSwipeBack().e(ri7Var3.M);
                                            }
                                            ri7Var3.g(true, true);
                                            break;
                                        } else {
                                            zh7Var5.e = li7Var3.u;
                                            zh7Var5.f = li7Var3.v;
                                            xpd xpdVar2 = li7Var3.W;
                                            zh7Var5.d = gx1.b(zh7Var5.e, zh7Var5.f, ri7Var3.a(xpdVar2 != null ? ((wf2) xpdVar2).getMessageObject() : null));
                                            xi7Var3.b();
                                            xi7Var3.a(true);
                                            break;
                                        }
                                    }
                                } else {
                                    ri7Var3.f();
                                    break;
                                }
                                break;
                            case 3:
                                ri7Var3.g0.c(false);
                                break;
                            case 4:
                                ri7Var3.g0.c(false);
                                break;
                            case 5:
                                ri7Var3.g0.a(true);
                                break;
                            case 6:
                                xi7 xi7Var4 = ri7Var3.g0;
                                if (!xi7Var4.b) {
                                    av1 av1Var = (av1) xi7Var4;
                                    av1Var.a(true);
                                    rx1 rx1Var = av1Var.L;
                                    rx1Var.K5 = null;
                                    rx1Var.I5 = null;
                                    rx1Var.C5.f(null, null, rx1Var.q6, null);
                                    rx1Var.L6();
                                    break;
                                } else {
                                    av1 av1Var2 = (av1) xi7Var4;
                                    av1Var2.a(true);
                                    rx1 rx1Var2 = av1Var2.L;
                                    rx1Var2.I5 = null;
                                    rx1Var2.sc(rx1Var2.K5);
                                    break;
                                }
                            case 7:
                                ri7Var3.g0.c(true);
                                break;
                            case 8:
                                ri7Var3.g0.a(true);
                                break;
                            case 9:
                                av1 av1Var3 = (av1) ri7Var3.g0;
                                av1Var3.a(true);
                                rx1 rx1Var3 = av1Var3.L;
                                rx1Var3.C5.d(null, rx1Var3.q6);
                                rx1Var3.L6();
                                break;
                            case 10:
                                ri7Var3.g0.a(true);
                                break;
                            case 11:
                                av1 av1Var4 = (av1) ri7Var3.g0;
                                av1Var4.a(true);
                                rx1 rx1Var4 = av1Var4.L;
                                rx1Var4.d6 = null;
                                eu1 eu1Var = rx1Var4.e0;
                                if (eu1Var != null) {
                                    eu1Var.P3 = null;
                                    eu1Var.Q3 = false;
                                }
                                zh7 zh7Var6 = rx1Var4.C5;
                                if (zh7Var6 != null) {
                                    i42 = ((e) rx1Var4).currentAccount;
                                    vh7 vh7Var = rx1Var4.K5;
                                    zh7Var6.e(i42, null, null, vh7Var == rx1Var4.q4 ? null : vh7Var, rx1Var4.I5, rx1Var4.M5);
                                }
                                rx1Var4.L6();
                                break;
                            case 12:
                                zh7 zh7Var7 = ri7Var3.g0.d;
                                if (zh7Var7.o) {
                                    boolean z6 = !zh7Var7.q;
                                    zh7Var7.q = z6;
                                    ri7Var3.K.a(z6, true);
                                    ri7Var3.L.a(zh7Var7.q, true);
                                    if (ri7Var3.r.e.size() > 0 && (message2 = ((vh7) ri7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                        boolean z7 = zh7Var7.q;
                                        messageMedia2.force_small_media = z7;
                                        messageMedia2.force_large_media = !z7;
                                    }
                                    if (ri7Var3.r.f.size() > 0 && (message = ((vh7) ri7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                        boolean z8 = zh7Var7.q;
                                        messageMedia.force_small_media = z8;
                                        messageMedia.force_large_media = !z8;
                                    }
                                    ri7Var3.i();
                                    ri7Var3.b0 = true;
                                    break;
                                }
                                break;
                            default:
                                zh7 zh7Var8 = ri7Var3.g0.d;
                                boolean z9 = zh7Var8.r;
                                zh7Var8.r = !z9;
                                ri7Var3.I.a(z9, true);
                                if (ri7Var3.r.e.size() > 0 && (message4 = ((vh7) ri7Var3.r.e.get(0)).k) != null) {
                                    message4.invert_media = zh7Var8.r;
                                }
                                if (ri7Var3.r.f.size() > 0 && (message3 = ((vh7) ri7Var3.r.f.get(0)).k) != null) {
                                    message3.invert_media = zh7Var8.r;
                                }
                                ri7Var3.i();
                                ri7Var3.b0 = true;
                                break;
                        }
                    }
                });
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var6, tzg.o(-1, 48));
                context2 = context;
                ri7Var2 = this;
                viewOutlineProvider = r12;
                i2 = ri7Var2.a;
                if (i2 == 1) {
                    ri7Var2.r = zh7Var.b;
                } else if (i2 == 0) {
                    ri7Var2.r = zh7Var.a;
                } else if (i2 == 2) {
                    ri7Var2.r = zh7Var.c;
                }
                m = ri7Var2.e.m(context2);
                ri7Var2.d = m;
                m.setElevation(an.M(8.0f));
                m.setOutlineProvider(viewOutlineProvider);
                if (m.getParent() instanceof ViewGroup) {
                    ((ViewGroup) m.getParent()).removeView(m);
                }
                ri7Var2.addView(m, tzg.d(-1, -1.0f, 51, 0.0f, a.getCurrentActionBarHeight() / an.p, 0.0f, 0.0f));
                ri7Var2.e.Q(ri7Var2.f);
            }
        }
        zh7Var = zh7Var3;
        if (i != 1 || zh7Var.b == null) {
            final ri7 ri7Var3 = this;
            ri7Var = ri7Var3;
            if (i == 2) {
                ri7Var = ri7Var3;
                if (zh7Var.c != null) {
                    wi7 wi7Var3 = new wi7(context, R.raw.position_below, qo6.M0(2131748566, null), R.raw.position_above, qo6.M0(2131748562, null), xi7Var.J);
                    ri7Var3.I = wi7Var3;
                    wi7Var3.a(!zh7Var.r, false);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(wi7Var3, tzg.o(-1, 48));
                    FrameLayout frameLayout3 = new FrameLayout(context);
                    ri7Var3.J = frameLayout3;
                    int i7 = ord.C5;
                    e4a W2 = ord.W(ord.u0(i7, ti7Var), 0, 0);
                    msd M2 = qsd.M(i7);
                    frameLayout3.setBackground(W2);
                    qsd.j(frameLayout3, W2, null, M2, ti7Var);
                    wi7 wi7Var4 = new wi7(context, R.raw.media_shrink, qo6.M0(2131748538, null), R.raw.media_enlarge, qo6.M0(2131748537, null), xi7Var.J);
                    ri7Var3.K = wi7Var4;
                    wi7Var4.setBackground(null);
                    wi7Var4.setVisibility(zh7Var.p ? 4 : 0);
                    frameLayout3.addView(wi7Var4, tzg.o(-1, 48));
                    wi7 wi7Var5 = new wi7(context, R.raw.media_shrink, qo6.M0(2131748524, null), R.raw.media_enlarge, qo6.M0(2131748523, null), xi7Var.J);
                    ri7Var3.L = wi7Var5;
                    wi7Var5.setBackground(null);
                    wi7Var5.setVisibility(!zh7Var.p ? 4 : 0);
                    frameLayout3.setAlpha(zh7Var.o ? 1.0f : 0.5f);
                    frameLayout3.addView(wi7Var5, tzg.o(-1, 48));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout3, tzg.o(-1, 48));
                    frameLayout3.setVisibility((!zh7Var.n || zh7Var.o) ? 0 : 8);
                    wi7Var4.a(zh7Var.q, false);
                    wi7Var5.a(zh7Var.q, false);
                    l8 l8Var3 = new l8(context, ti7Var);
                    qsd.i(l8Var3, qsd.K(0.06f, ord.y8), ti7Var);
                    l8Var3.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var3, tzg.o(-1, 8));
                    c8 c8Var7 = new c8(1, xi7Var.J, context, false, false);
                    c8Var7.k(qo6.M0(2131754171, null), R.drawable.msg_select, null);
                    final byte b9 = 10;
                    c8Var7.setOnClickListener(new View.OnClickListener(ri7Var3) { // from class: ei7
                        public final /* synthetic */ ri7 b;

                        {
                            this.b = ri7Var3;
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
                            ri7 ri7Var32 = this.b;
                            switch (b42) {
                                case 0:
                                    ri7Var32.g0.d.d = null;
                                    ri7Var32.e.e(false);
                                    ri7Var32.g(false, false);
                                    ri7Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    li7 li7Var2 = ri7Var32.e;
                                    xi7 xi7Var2 = ri7Var32.g0;
                                    if (ri7Var32.a(null) != null) {
                                        if (li7Var2.v - li7Var2.u <= kq7.w1(xi7Var2.x).r4.e2.f()) {
                                            xpd xpdVar = li7Var2.W;
                                            vh7 a = ri7Var32.a(xpdVar != null ? ((wf2) xpdVar).getMessageObject() : null);
                                            zh7 zh7Var4 = xi7Var2.d;
                                            int i52 = li7Var2.u;
                                            zh7Var4.e = i52;
                                            int i62 = li7Var2.v;
                                            zh7Var4.f = i62;
                                            zh7Var4.d = gx1.b(i52, i62, a);
                                            xi7Var2.b();
                                            xi7Var2.a(true);
                                            break;
                                        } else {
                                            ri7Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    li7 li7Var3 = ri7Var32.e;
                                    xi7 xi7Var3 = ri7Var32.g0;
                                    zh7 zh7Var5 = xi7Var3.d;
                                    int i72 = xi7Var3.x;
                                    boolean z52 = xi7Var3.b;
                                    if (zh7Var5.d != null && !z52) {
                                        zh7Var5.d = null;
                                        li7Var3.e(false);
                                        ri7Var32.g(false, true);
                                        ri7Var32.l(true);
                                        break;
                                    } else if (li7Var3.v - li7Var3.u <= kq7.w1(i72).r4.e2.f()) {
                                        vh7 a2 = ri7Var32.a(null);
                                        if (a2 != null) {
                                            if (!li7Var3.w()) {
                                                zh7Var5.e = 0;
                                                int min = Math.min(kq7.w1(i72).r4.e2.f(), gx1.d(a2));
                                                zh7Var5.f = min;
                                                zh7Var5.d = gx1.b(zh7Var5.e, min, a2);
                                                View b52 = ri7Var32.b();
                                                if (b52 instanceof wf2) {
                                                    li7Var3.Z((wf2) b52, zh7Var5.e, zh7Var5.f);
                                                }
                                                if (!z52) {
                                                    ri7Var32.s.getSwipeBack().e(ri7Var32.M);
                                                }
                                                ri7Var32.g(true, true);
                                                break;
                                            } else {
                                                zh7Var5.e = li7Var3.u;
                                                zh7Var5.f = li7Var3.v;
                                                xpd xpdVar2 = li7Var3.W;
                                                zh7Var5.d = gx1.b(zh7Var5.e, zh7Var5.f, ri7Var32.a(xpdVar2 != null ? ((wf2) xpdVar2).getMessageObject() : null));
                                                xi7Var3.b();
                                                xi7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        ri7Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    ri7Var32.g0.c(false);
                                    break;
                                case 4:
                                    ri7Var32.g0.c(false);
                                    break;
                                case 5:
                                    ri7Var32.g0.a(true);
                                    break;
                                case 6:
                                    xi7 xi7Var4 = ri7Var32.g0;
                                    if (!xi7Var4.b) {
                                        av1 av1Var = (av1) xi7Var4;
                                        av1Var.a(true);
                                        rx1 rx1Var = av1Var.L;
                                        rx1Var.K5 = null;
                                        rx1Var.I5 = null;
                                        rx1Var.C5.f(null, null, rx1Var.q6, null);
                                        rx1Var.L6();
                                        break;
                                    } else {
                                        av1 av1Var2 = (av1) xi7Var4;
                                        av1Var2.a(true);
                                        rx1 rx1Var2 = av1Var2.L;
                                        rx1Var2.I5 = null;
                                        rx1Var2.sc(rx1Var2.K5);
                                        break;
                                    }
                                case 7:
                                    ri7Var32.g0.c(true);
                                    break;
                                case 8:
                                    ri7Var32.g0.a(true);
                                    break;
                                case 9:
                                    av1 av1Var3 = (av1) ri7Var32.g0;
                                    av1Var3.a(true);
                                    rx1 rx1Var3 = av1Var3.L;
                                    rx1Var3.C5.d(null, rx1Var3.q6);
                                    rx1Var3.L6();
                                    break;
                                case 10:
                                    ri7Var32.g0.a(true);
                                    break;
                                case 11:
                                    av1 av1Var4 = (av1) ri7Var32.g0;
                                    av1Var4.a(true);
                                    rx1 rx1Var4 = av1Var4.L;
                                    rx1Var4.d6 = null;
                                    eu1 eu1Var = rx1Var4.e0;
                                    if (eu1Var != null) {
                                        eu1Var.P3 = null;
                                        eu1Var.Q3 = false;
                                    }
                                    zh7 zh7Var6 = rx1Var4.C5;
                                    if (zh7Var6 != null) {
                                        i42 = ((e) rx1Var4).currentAccount;
                                        vh7 vh7Var = rx1Var4.K5;
                                        zh7Var6.e(i42, null, null, vh7Var == rx1Var4.q4 ? null : vh7Var, rx1Var4.I5, rx1Var4.M5);
                                    }
                                    rx1Var4.L6();
                                    break;
                                case 12:
                                    zh7 zh7Var7 = ri7Var32.g0.d;
                                    if (zh7Var7.o) {
                                        boolean z6 = !zh7Var7.q;
                                        zh7Var7.q = z6;
                                        ri7Var32.K.a(z6, true);
                                        ri7Var32.L.a(zh7Var7.q, true);
                                        if (ri7Var32.r.e.size() > 0 && (message2 = ((vh7) ri7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z7 = zh7Var7.q;
                                            messageMedia2.force_small_media = z7;
                                            messageMedia2.force_large_media = !z7;
                                        }
                                        if (ri7Var32.r.f.size() > 0 && (message = ((vh7) ri7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z8 = zh7Var7.q;
                                            messageMedia.force_small_media = z8;
                                            messageMedia.force_large_media = !z8;
                                        }
                                        ri7Var32.i();
                                        ri7Var32.b0 = true;
                                        break;
                                    }
                                    break;
                                default:
                                    zh7 zh7Var8 = ri7Var32.g0.d;
                                    boolean z9 = zh7Var8.r;
                                    zh7Var8.r = !z9;
                                    ri7Var32.I.a(z9, true);
                                    if (ri7Var32.r.e.size() > 0 && (message4 = ((vh7) ri7Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = zh7Var8.r;
                                    }
                                    if (ri7Var32.r.f.size() > 0 && (message3 = ((vh7) ri7Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = zh7Var8.r;
                                    }
                                    ri7Var32.i();
                                    ri7Var32.b0 = true;
                                    break;
                            }
                        }
                    });
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var7, tzg.o(-1, 48));
                    c8 c8Var8 = new c8(1, xi7Var.J, context, false, true);
                    context2 = context;
                    c8Var8.k(qo6.M0(2131751284, null), R.drawable.msg_delete, null);
                    int i8 = ord.k7;
                    int i9 = ord.j7;
                    c8Var8.c(i8, i9);
                    final byte b10 = 11;
                    c8Var8.setOnClickListener(new View.OnClickListener(ri7Var3) { // from class: ei7
                        public final /* synthetic */ ri7 b;

                        {
                            this.b = ri7Var3;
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
                            ri7 ri7Var32 = this.b;
                            switch (b42) {
                                case 0:
                                    ri7Var32.g0.d.d = null;
                                    ri7Var32.e.e(false);
                                    ri7Var32.g(false, false);
                                    ri7Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    li7 li7Var2 = ri7Var32.e;
                                    xi7 xi7Var2 = ri7Var32.g0;
                                    if (ri7Var32.a(null) != null) {
                                        if (li7Var2.v - li7Var2.u <= kq7.w1(xi7Var2.x).r4.e2.f()) {
                                            xpd xpdVar = li7Var2.W;
                                            vh7 a = ri7Var32.a(xpdVar != null ? ((wf2) xpdVar).getMessageObject() : null);
                                            zh7 zh7Var4 = xi7Var2.d;
                                            int i52 = li7Var2.u;
                                            zh7Var4.e = i52;
                                            int i62 = li7Var2.v;
                                            zh7Var4.f = i62;
                                            zh7Var4.d = gx1.b(i52, i62, a);
                                            xi7Var2.b();
                                            xi7Var2.a(true);
                                            break;
                                        } else {
                                            ri7Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    li7 li7Var3 = ri7Var32.e;
                                    xi7 xi7Var3 = ri7Var32.g0;
                                    zh7 zh7Var5 = xi7Var3.d;
                                    int i72 = xi7Var3.x;
                                    boolean z52 = xi7Var3.b;
                                    if (zh7Var5.d != null && !z52) {
                                        zh7Var5.d = null;
                                        li7Var3.e(false);
                                        ri7Var32.g(false, true);
                                        ri7Var32.l(true);
                                        break;
                                    } else if (li7Var3.v - li7Var3.u <= kq7.w1(i72).r4.e2.f()) {
                                        vh7 a2 = ri7Var32.a(null);
                                        if (a2 != null) {
                                            if (!li7Var3.w()) {
                                                zh7Var5.e = 0;
                                                int min = Math.min(kq7.w1(i72).r4.e2.f(), gx1.d(a2));
                                                zh7Var5.f = min;
                                                zh7Var5.d = gx1.b(zh7Var5.e, min, a2);
                                                View b52 = ri7Var32.b();
                                                if (b52 instanceof wf2) {
                                                    li7Var3.Z((wf2) b52, zh7Var5.e, zh7Var5.f);
                                                }
                                                if (!z52) {
                                                    ri7Var32.s.getSwipeBack().e(ri7Var32.M);
                                                }
                                                ri7Var32.g(true, true);
                                                break;
                                            } else {
                                                zh7Var5.e = li7Var3.u;
                                                zh7Var5.f = li7Var3.v;
                                                xpd xpdVar2 = li7Var3.W;
                                                zh7Var5.d = gx1.b(zh7Var5.e, zh7Var5.f, ri7Var32.a(xpdVar2 != null ? ((wf2) xpdVar2).getMessageObject() : null));
                                                xi7Var3.b();
                                                xi7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        ri7Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    ri7Var32.g0.c(false);
                                    break;
                                case 4:
                                    ri7Var32.g0.c(false);
                                    break;
                                case 5:
                                    ri7Var32.g0.a(true);
                                    break;
                                case 6:
                                    xi7 xi7Var4 = ri7Var32.g0;
                                    if (!xi7Var4.b) {
                                        av1 av1Var = (av1) xi7Var4;
                                        av1Var.a(true);
                                        rx1 rx1Var = av1Var.L;
                                        rx1Var.K5 = null;
                                        rx1Var.I5 = null;
                                        rx1Var.C5.f(null, null, rx1Var.q6, null);
                                        rx1Var.L6();
                                        break;
                                    } else {
                                        av1 av1Var2 = (av1) xi7Var4;
                                        av1Var2.a(true);
                                        rx1 rx1Var2 = av1Var2.L;
                                        rx1Var2.I5 = null;
                                        rx1Var2.sc(rx1Var2.K5);
                                        break;
                                    }
                                case 7:
                                    ri7Var32.g0.c(true);
                                    break;
                                case 8:
                                    ri7Var32.g0.a(true);
                                    break;
                                case 9:
                                    av1 av1Var3 = (av1) ri7Var32.g0;
                                    av1Var3.a(true);
                                    rx1 rx1Var3 = av1Var3.L;
                                    rx1Var3.C5.d(null, rx1Var3.q6);
                                    rx1Var3.L6();
                                    break;
                                case 10:
                                    ri7Var32.g0.a(true);
                                    break;
                                case 11:
                                    av1 av1Var4 = (av1) ri7Var32.g0;
                                    av1Var4.a(true);
                                    rx1 rx1Var4 = av1Var4.L;
                                    rx1Var4.d6 = null;
                                    eu1 eu1Var = rx1Var4.e0;
                                    if (eu1Var != null) {
                                        eu1Var.P3 = null;
                                        eu1Var.Q3 = false;
                                    }
                                    zh7 zh7Var6 = rx1Var4.C5;
                                    if (zh7Var6 != null) {
                                        i42 = ((e) rx1Var4).currentAccount;
                                        vh7 vh7Var = rx1Var4.K5;
                                        zh7Var6.e(i42, null, null, vh7Var == rx1Var4.q4 ? null : vh7Var, rx1Var4.I5, rx1Var4.M5);
                                    }
                                    rx1Var4.L6();
                                    break;
                                case 12:
                                    zh7 zh7Var7 = ri7Var32.g0.d;
                                    if (zh7Var7.o) {
                                        boolean z6 = !zh7Var7.q;
                                        zh7Var7.q = z6;
                                        ri7Var32.K.a(z6, true);
                                        ri7Var32.L.a(zh7Var7.q, true);
                                        if (ri7Var32.r.e.size() > 0 && (message2 = ((vh7) ri7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z7 = zh7Var7.q;
                                            messageMedia2.force_small_media = z7;
                                            messageMedia2.force_large_media = !z7;
                                        }
                                        if (ri7Var32.r.f.size() > 0 && (message = ((vh7) ri7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z8 = zh7Var7.q;
                                            messageMedia.force_small_media = z8;
                                            messageMedia.force_large_media = !z8;
                                        }
                                        ri7Var32.i();
                                        ri7Var32.b0 = true;
                                        break;
                                    }
                                    break;
                                default:
                                    zh7 zh7Var8 = ri7Var32.g0.d;
                                    boolean z9 = zh7Var8.r;
                                    zh7Var8.r = !z9;
                                    ri7Var32.I.a(z9, true);
                                    if (ri7Var32.r.e.size() > 0 && (message4 = ((vh7) ri7Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = zh7Var8.r;
                                    }
                                    if (ri7Var32.r.f.size() > 0 && (message3 = ((vh7) ri7Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = zh7Var8.r;
                                    }
                                    ri7Var32.i();
                                    ri7Var32.b0 = true;
                                    break;
                            }
                        }
                    });
                    c8Var8.i(0.12f, i9);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var8, tzg.o(-1, 48));
                    final byte b11 = 12;
                    frameLayout3.setOnClickListener(new View.OnClickListener(ri7Var3) { // from class: ei7
                        public final /* synthetic */ ri7 b;

                        {
                            this.b = ri7Var3;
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
                            ri7 ri7Var32 = this.b;
                            switch (b42) {
                                case 0:
                                    ri7Var32.g0.d.d = null;
                                    ri7Var32.e.e(false);
                                    ri7Var32.g(false, false);
                                    ri7Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    li7 li7Var2 = ri7Var32.e;
                                    xi7 xi7Var2 = ri7Var32.g0;
                                    if (ri7Var32.a(null) != null) {
                                        if (li7Var2.v - li7Var2.u <= kq7.w1(xi7Var2.x).r4.e2.f()) {
                                            xpd xpdVar = li7Var2.W;
                                            vh7 a = ri7Var32.a(xpdVar != null ? ((wf2) xpdVar).getMessageObject() : null);
                                            zh7 zh7Var4 = xi7Var2.d;
                                            int i52 = li7Var2.u;
                                            zh7Var4.e = i52;
                                            int i62 = li7Var2.v;
                                            zh7Var4.f = i62;
                                            zh7Var4.d = gx1.b(i52, i62, a);
                                            xi7Var2.b();
                                            xi7Var2.a(true);
                                            break;
                                        } else {
                                            ri7Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    li7 li7Var3 = ri7Var32.e;
                                    xi7 xi7Var3 = ri7Var32.g0;
                                    zh7 zh7Var5 = xi7Var3.d;
                                    int i72 = xi7Var3.x;
                                    boolean z52 = xi7Var3.b;
                                    if (zh7Var5.d != null && !z52) {
                                        zh7Var5.d = null;
                                        li7Var3.e(false);
                                        ri7Var32.g(false, true);
                                        ri7Var32.l(true);
                                        break;
                                    } else if (li7Var3.v - li7Var3.u <= kq7.w1(i72).r4.e2.f()) {
                                        vh7 a2 = ri7Var32.a(null);
                                        if (a2 != null) {
                                            if (!li7Var3.w()) {
                                                zh7Var5.e = 0;
                                                int min = Math.min(kq7.w1(i72).r4.e2.f(), gx1.d(a2));
                                                zh7Var5.f = min;
                                                zh7Var5.d = gx1.b(zh7Var5.e, min, a2);
                                                View b52 = ri7Var32.b();
                                                if (b52 instanceof wf2) {
                                                    li7Var3.Z((wf2) b52, zh7Var5.e, zh7Var5.f);
                                                }
                                                if (!z52) {
                                                    ri7Var32.s.getSwipeBack().e(ri7Var32.M);
                                                }
                                                ri7Var32.g(true, true);
                                                break;
                                            } else {
                                                zh7Var5.e = li7Var3.u;
                                                zh7Var5.f = li7Var3.v;
                                                xpd xpdVar2 = li7Var3.W;
                                                zh7Var5.d = gx1.b(zh7Var5.e, zh7Var5.f, ri7Var32.a(xpdVar2 != null ? ((wf2) xpdVar2).getMessageObject() : null));
                                                xi7Var3.b();
                                                xi7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        ri7Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    ri7Var32.g0.c(false);
                                    break;
                                case 4:
                                    ri7Var32.g0.c(false);
                                    break;
                                case 5:
                                    ri7Var32.g0.a(true);
                                    break;
                                case 6:
                                    xi7 xi7Var4 = ri7Var32.g0;
                                    if (!xi7Var4.b) {
                                        av1 av1Var = (av1) xi7Var4;
                                        av1Var.a(true);
                                        rx1 rx1Var = av1Var.L;
                                        rx1Var.K5 = null;
                                        rx1Var.I5 = null;
                                        rx1Var.C5.f(null, null, rx1Var.q6, null);
                                        rx1Var.L6();
                                        break;
                                    } else {
                                        av1 av1Var2 = (av1) xi7Var4;
                                        av1Var2.a(true);
                                        rx1 rx1Var2 = av1Var2.L;
                                        rx1Var2.I5 = null;
                                        rx1Var2.sc(rx1Var2.K5);
                                        break;
                                    }
                                case 7:
                                    ri7Var32.g0.c(true);
                                    break;
                                case 8:
                                    ri7Var32.g0.a(true);
                                    break;
                                case 9:
                                    av1 av1Var3 = (av1) ri7Var32.g0;
                                    av1Var3.a(true);
                                    rx1 rx1Var3 = av1Var3.L;
                                    rx1Var3.C5.d(null, rx1Var3.q6);
                                    rx1Var3.L6();
                                    break;
                                case 10:
                                    ri7Var32.g0.a(true);
                                    break;
                                case 11:
                                    av1 av1Var4 = (av1) ri7Var32.g0;
                                    av1Var4.a(true);
                                    rx1 rx1Var4 = av1Var4.L;
                                    rx1Var4.d6 = null;
                                    eu1 eu1Var = rx1Var4.e0;
                                    if (eu1Var != null) {
                                        eu1Var.P3 = null;
                                        eu1Var.Q3 = false;
                                    }
                                    zh7 zh7Var6 = rx1Var4.C5;
                                    if (zh7Var6 != null) {
                                        i42 = ((e) rx1Var4).currentAccount;
                                        vh7 vh7Var = rx1Var4.K5;
                                        zh7Var6.e(i42, null, null, vh7Var == rx1Var4.q4 ? null : vh7Var, rx1Var4.I5, rx1Var4.M5);
                                    }
                                    rx1Var4.L6();
                                    break;
                                case 12:
                                    zh7 zh7Var7 = ri7Var32.g0.d;
                                    if (zh7Var7.o) {
                                        boolean z6 = !zh7Var7.q;
                                        zh7Var7.q = z6;
                                        ri7Var32.K.a(z6, true);
                                        ri7Var32.L.a(zh7Var7.q, true);
                                        if (ri7Var32.r.e.size() > 0 && (message2 = ((vh7) ri7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z7 = zh7Var7.q;
                                            messageMedia2.force_small_media = z7;
                                            messageMedia2.force_large_media = !z7;
                                        }
                                        if (ri7Var32.r.f.size() > 0 && (message = ((vh7) ri7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z8 = zh7Var7.q;
                                            messageMedia.force_small_media = z8;
                                            messageMedia.force_large_media = !z8;
                                        }
                                        ri7Var32.i();
                                        ri7Var32.b0 = true;
                                        break;
                                    }
                                    break;
                                default:
                                    zh7 zh7Var8 = ri7Var32.g0.d;
                                    boolean z9 = zh7Var8.r;
                                    zh7Var8.r = !z9;
                                    ri7Var32.I.a(z9, true);
                                    if (ri7Var32.r.e.size() > 0 && (message4 = ((vh7) ri7Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = zh7Var8.r;
                                    }
                                    if (ri7Var32.r.f.size() > 0 && (message3 = ((vh7) ri7Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = zh7Var8.r;
                                    }
                                    ri7Var32.i();
                                    ri7Var32.b0 = true;
                                    break;
                            }
                        }
                    });
                    final byte b12 = 13;
                    wi7Var3.setOnClickListener(new View.OnClickListener(ri7Var3) { // from class: ei7
                        public final /* synthetic */ ri7 b;

                        {
                            this.b = ri7Var3;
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
                            ri7 ri7Var32 = this.b;
                            switch (b42) {
                                case 0:
                                    ri7Var32.g0.d.d = null;
                                    ri7Var32.e.e(false);
                                    ri7Var32.g(false, false);
                                    ri7Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    li7 li7Var2 = ri7Var32.e;
                                    xi7 xi7Var2 = ri7Var32.g0;
                                    if (ri7Var32.a(null) != null) {
                                        if (li7Var2.v - li7Var2.u <= kq7.w1(xi7Var2.x).r4.e2.f()) {
                                            xpd xpdVar = li7Var2.W;
                                            vh7 a = ri7Var32.a(xpdVar != null ? ((wf2) xpdVar).getMessageObject() : null);
                                            zh7 zh7Var4 = xi7Var2.d;
                                            int i52 = li7Var2.u;
                                            zh7Var4.e = i52;
                                            int i62 = li7Var2.v;
                                            zh7Var4.f = i62;
                                            zh7Var4.d = gx1.b(i52, i62, a);
                                            xi7Var2.b();
                                            xi7Var2.a(true);
                                            break;
                                        } else {
                                            ri7Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    li7 li7Var3 = ri7Var32.e;
                                    xi7 xi7Var3 = ri7Var32.g0;
                                    zh7 zh7Var5 = xi7Var3.d;
                                    int i72 = xi7Var3.x;
                                    boolean z52 = xi7Var3.b;
                                    if (zh7Var5.d != null && !z52) {
                                        zh7Var5.d = null;
                                        li7Var3.e(false);
                                        ri7Var32.g(false, true);
                                        ri7Var32.l(true);
                                        break;
                                    } else if (li7Var3.v - li7Var3.u <= kq7.w1(i72).r4.e2.f()) {
                                        vh7 a2 = ri7Var32.a(null);
                                        if (a2 != null) {
                                            if (!li7Var3.w()) {
                                                zh7Var5.e = 0;
                                                int min = Math.min(kq7.w1(i72).r4.e2.f(), gx1.d(a2));
                                                zh7Var5.f = min;
                                                zh7Var5.d = gx1.b(zh7Var5.e, min, a2);
                                                View b52 = ri7Var32.b();
                                                if (b52 instanceof wf2) {
                                                    li7Var3.Z((wf2) b52, zh7Var5.e, zh7Var5.f);
                                                }
                                                if (!z52) {
                                                    ri7Var32.s.getSwipeBack().e(ri7Var32.M);
                                                }
                                                ri7Var32.g(true, true);
                                                break;
                                            } else {
                                                zh7Var5.e = li7Var3.u;
                                                zh7Var5.f = li7Var3.v;
                                                xpd xpdVar2 = li7Var3.W;
                                                zh7Var5.d = gx1.b(zh7Var5.e, zh7Var5.f, ri7Var32.a(xpdVar2 != null ? ((wf2) xpdVar2).getMessageObject() : null));
                                                xi7Var3.b();
                                                xi7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        ri7Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    ri7Var32.g0.c(false);
                                    break;
                                case 4:
                                    ri7Var32.g0.c(false);
                                    break;
                                case 5:
                                    ri7Var32.g0.a(true);
                                    break;
                                case 6:
                                    xi7 xi7Var4 = ri7Var32.g0;
                                    if (!xi7Var4.b) {
                                        av1 av1Var = (av1) xi7Var4;
                                        av1Var.a(true);
                                        rx1 rx1Var = av1Var.L;
                                        rx1Var.K5 = null;
                                        rx1Var.I5 = null;
                                        rx1Var.C5.f(null, null, rx1Var.q6, null);
                                        rx1Var.L6();
                                        break;
                                    } else {
                                        av1 av1Var2 = (av1) xi7Var4;
                                        av1Var2.a(true);
                                        rx1 rx1Var2 = av1Var2.L;
                                        rx1Var2.I5 = null;
                                        rx1Var2.sc(rx1Var2.K5);
                                        break;
                                    }
                                case 7:
                                    ri7Var32.g0.c(true);
                                    break;
                                case 8:
                                    ri7Var32.g0.a(true);
                                    break;
                                case 9:
                                    av1 av1Var3 = (av1) ri7Var32.g0;
                                    av1Var3.a(true);
                                    rx1 rx1Var3 = av1Var3.L;
                                    rx1Var3.C5.d(null, rx1Var3.q6);
                                    rx1Var3.L6();
                                    break;
                                case 10:
                                    ri7Var32.g0.a(true);
                                    break;
                                case 11:
                                    av1 av1Var4 = (av1) ri7Var32.g0;
                                    av1Var4.a(true);
                                    rx1 rx1Var4 = av1Var4.L;
                                    rx1Var4.d6 = null;
                                    eu1 eu1Var = rx1Var4.e0;
                                    if (eu1Var != null) {
                                        eu1Var.P3 = null;
                                        eu1Var.Q3 = false;
                                    }
                                    zh7 zh7Var6 = rx1Var4.C5;
                                    if (zh7Var6 != null) {
                                        i42 = ((e) rx1Var4).currentAccount;
                                        vh7 vh7Var = rx1Var4.K5;
                                        zh7Var6.e(i42, null, null, vh7Var == rx1Var4.q4 ? null : vh7Var, rx1Var4.I5, rx1Var4.M5);
                                    }
                                    rx1Var4.L6();
                                    break;
                                case 12:
                                    zh7 zh7Var7 = ri7Var32.g0.d;
                                    if (zh7Var7.o) {
                                        boolean z6 = !zh7Var7.q;
                                        zh7Var7.q = z6;
                                        ri7Var32.K.a(z6, true);
                                        ri7Var32.L.a(zh7Var7.q, true);
                                        if (ri7Var32.r.e.size() > 0 && (message2 = ((vh7) ri7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z7 = zh7Var7.q;
                                            messageMedia2.force_small_media = z7;
                                            messageMedia2.force_large_media = !z7;
                                        }
                                        if (ri7Var32.r.f.size() > 0 && (message = ((vh7) ri7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z8 = zh7Var7.q;
                                            messageMedia.force_small_media = z8;
                                            messageMedia.force_large_media = !z8;
                                        }
                                        ri7Var32.i();
                                        ri7Var32.b0 = true;
                                        break;
                                    }
                                    break;
                                default:
                                    zh7 zh7Var8 = ri7Var32.g0.d;
                                    boolean z9 = zh7Var8.r;
                                    zh7Var8.r = !z9;
                                    ri7Var32.I.a(z9, true);
                                    if (ri7Var32.r.e.size() > 0 && (message4 = ((vh7) ri7Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = zh7Var8.r;
                                    }
                                    if (ri7Var32.r.f.size() > 0 && (message3 = ((vh7) ri7Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = zh7Var8.r;
                                    }
                                    ri7Var32.i();
                                    ri7Var32.b0 = true;
                                    break;
                            }
                        }
                    });
                    ri7Var2 = ri7Var3;
                    viewOutlineProvider = null;
                    i2 = ri7Var2.a;
                    if (i2 == 1) {
                    }
                    m = ri7Var2.e.m(context2);
                    ri7Var2.d = m;
                    m.setElevation(an.M(8.0f));
                    m.setOutlineProvider(viewOutlineProvider);
                    if (m.getParent() instanceof ViewGroup) {
                    }
                    ri7Var2.addView(m, tzg.d(-1, -1.0f, 51, 0.0f, a.getCurrentActionBarHeight() / an.p, 0.0f, 0.0f));
                    ri7Var2.e.Q(ri7Var2.f);
                }
            }
        } else {
            if (!mfe.h(xi7Var.x).p()) {
                for (int i10 = 0; i10 < zh7Var.b.e.size(); i10++) {
                    if (((vh7) zh7Var.b.e.get(i10)).D == 36) {
                        z = false;
                        break;
                    }
                }
            }
            z = true;
            final byte b13 = 7;
            wi7 wi7Var6 = new wi7(context, R.raw.name_hide, qo6.M0(zh7Var.j ? 2131744888 : 2131744887, null), R.raw.name_show, qo6.M0(zh7Var.j ? 2131748951 : 2131748950, null), xi7Var.J);
            this.s.a(wi7Var6, tzg.o(-1, 48));
            if (zh7Var.g) {
                wi7Var = wi7Var6;
                wi7 wi7Var7 = new wi7(context, R.raw.caption_hide, qo6.M0(2131744900, null), R.raw.caption_show, qo6.M0(2131748963, null), xi7Var.J);
                wi7Var7.a(zh7Var.l, false);
                this.s.a(wi7Var7, tzg.o(-1, 48));
                wi7Var2 = wi7Var7;
            } else {
                wi7Var = wi7Var6;
                wi7Var2 = null;
            }
            c8 c8Var9 = new c8(0, xi7Var.J, context, true, false);
            c8Var9.setOnClickListener(new View.OnClickListener(this) { // from class: ei7
                public final /* synthetic */ ri7 b;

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
                    ri7 ri7Var32 = this.b;
                    switch (b42) {
                        case 0:
                            ri7Var32.g0.d.d = null;
                            ri7Var32.e.e(false);
                            ri7Var32.g(false, false);
                            ri7Var32.s.getSwipeBack().b(true);
                            break;
                        case 1:
                            li7 li7Var2 = ri7Var32.e;
                            xi7 xi7Var2 = ri7Var32.g0;
                            if (ri7Var32.a(null) != null) {
                                if (li7Var2.v - li7Var2.u <= kq7.w1(xi7Var2.x).r4.e2.f()) {
                                    xpd xpdVar = li7Var2.W;
                                    vh7 a = ri7Var32.a(xpdVar != null ? ((wf2) xpdVar).getMessageObject() : null);
                                    zh7 zh7Var4 = xi7Var2.d;
                                    int i52 = li7Var2.u;
                                    zh7Var4.e = i52;
                                    int i62 = li7Var2.v;
                                    zh7Var4.f = i62;
                                    zh7Var4.d = gx1.b(i52, i62, a);
                                    xi7Var2.b();
                                    xi7Var2.a(true);
                                    break;
                                } else {
                                    ri7Var32.f();
                                    break;
                                }
                            }
                            break;
                        case 2:
                            li7 li7Var3 = ri7Var32.e;
                            xi7 xi7Var3 = ri7Var32.g0;
                            zh7 zh7Var5 = xi7Var3.d;
                            int i72 = xi7Var3.x;
                            boolean z52 = xi7Var3.b;
                            if (zh7Var5.d != null && !z52) {
                                zh7Var5.d = null;
                                li7Var3.e(false);
                                ri7Var32.g(false, true);
                                ri7Var32.l(true);
                                break;
                            } else if (li7Var3.v - li7Var3.u <= kq7.w1(i72).r4.e2.f()) {
                                vh7 a2 = ri7Var32.a(null);
                                if (a2 != null) {
                                    if (!li7Var3.w()) {
                                        zh7Var5.e = 0;
                                        int min = Math.min(kq7.w1(i72).r4.e2.f(), gx1.d(a2));
                                        zh7Var5.f = min;
                                        zh7Var5.d = gx1.b(zh7Var5.e, min, a2);
                                        View b52 = ri7Var32.b();
                                        if (b52 instanceof wf2) {
                                            li7Var3.Z((wf2) b52, zh7Var5.e, zh7Var5.f);
                                        }
                                        if (!z52) {
                                            ri7Var32.s.getSwipeBack().e(ri7Var32.M);
                                        }
                                        ri7Var32.g(true, true);
                                        break;
                                    } else {
                                        zh7Var5.e = li7Var3.u;
                                        zh7Var5.f = li7Var3.v;
                                        xpd xpdVar2 = li7Var3.W;
                                        zh7Var5.d = gx1.b(zh7Var5.e, zh7Var5.f, ri7Var32.a(xpdVar2 != null ? ((wf2) xpdVar2).getMessageObject() : null));
                                        xi7Var3.b();
                                        xi7Var3.a(true);
                                        break;
                                    }
                                }
                            } else {
                                ri7Var32.f();
                                break;
                            }
                            break;
                        case 3:
                            ri7Var32.g0.c(false);
                            break;
                        case 4:
                            ri7Var32.g0.c(false);
                            break;
                        case 5:
                            ri7Var32.g0.a(true);
                            break;
                        case 6:
                            xi7 xi7Var4 = ri7Var32.g0;
                            if (!xi7Var4.b) {
                                av1 av1Var = (av1) xi7Var4;
                                av1Var.a(true);
                                rx1 rx1Var = av1Var.L;
                                rx1Var.K5 = null;
                                rx1Var.I5 = null;
                                rx1Var.C5.f(null, null, rx1Var.q6, null);
                                rx1Var.L6();
                                break;
                            } else {
                                av1 av1Var2 = (av1) xi7Var4;
                                av1Var2.a(true);
                                rx1 rx1Var2 = av1Var2.L;
                                rx1Var2.I5 = null;
                                rx1Var2.sc(rx1Var2.K5);
                                break;
                            }
                        case 7:
                            ri7Var32.g0.c(true);
                            break;
                        case 8:
                            ri7Var32.g0.a(true);
                            break;
                        case 9:
                            av1 av1Var3 = (av1) ri7Var32.g0;
                            av1Var3.a(true);
                            rx1 rx1Var3 = av1Var3.L;
                            rx1Var3.C5.d(null, rx1Var3.q6);
                            rx1Var3.L6();
                            break;
                        case 10:
                            ri7Var32.g0.a(true);
                            break;
                        case 11:
                            av1 av1Var4 = (av1) ri7Var32.g0;
                            av1Var4.a(true);
                            rx1 rx1Var4 = av1Var4.L;
                            rx1Var4.d6 = null;
                            eu1 eu1Var = rx1Var4.e0;
                            if (eu1Var != null) {
                                eu1Var.P3 = null;
                                eu1Var.Q3 = false;
                            }
                            zh7 zh7Var6 = rx1Var4.C5;
                            if (zh7Var6 != null) {
                                i42 = ((e) rx1Var4).currentAccount;
                                vh7 vh7Var = rx1Var4.K5;
                                zh7Var6.e(i42, null, null, vh7Var == rx1Var4.q4 ? null : vh7Var, rx1Var4.I5, rx1Var4.M5);
                            }
                            rx1Var4.L6();
                            break;
                        case 12:
                            zh7 zh7Var7 = ri7Var32.g0.d;
                            if (zh7Var7.o) {
                                boolean z6 = !zh7Var7.q;
                                zh7Var7.q = z6;
                                ri7Var32.K.a(z6, true);
                                ri7Var32.L.a(zh7Var7.q, true);
                                if (ri7Var32.r.e.size() > 0 && (message2 = ((vh7) ri7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                    boolean z7 = zh7Var7.q;
                                    messageMedia2.force_small_media = z7;
                                    messageMedia2.force_large_media = !z7;
                                }
                                if (ri7Var32.r.f.size() > 0 && (message = ((vh7) ri7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                    boolean z8 = zh7Var7.q;
                                    messageMedia.force_small_media = z8;
                                    messageMedia.force_large_media = !z8;
                                }
                                ri7Var32.i();
                                ri7Var32.b0 = true;
                                break;
                            }
                            break;
                        default:
                            zh7 zh7Var8 = ri7Var32.g0.d;
                            boolean z9 = zh7Var8.r;
                            zh7Var8.r = !z9;
                            ri7Var32.I.a(z9, true);
                            if (ri7Var32.r.e.size() > 0 && (message4 = ((vh7) ri7Var32.r.e.get(0)).k) != null) {
                                message4.invert_media = zh7Var8.r;
                            }
                            if (ri7Var32.r.f.size() > 0 && (message3 = ((vh7) ri7Var32.r.f.get(0)).k) != null) {
                                message3.invert_media = zh7Var8.r;
                            }
                            ri7Var32.i();
                            ri7Var32.b0 = true;
                            break;
                    }
                }
            });
            c8Var9.k(qo6.M0(2131752475, null), R.drawable.msg_forward_replace, null);
            this.s.a(c8Var9, tzg.o(-1, 48));
            l8 l8Var4 = new l8(context, ti7Var);
            qsd.i(l8Var4, qsd.K(0.06f, ord.y8), ti7Var);
            l8Var4.setTag(R.id.fit_width_tag, 1);
            final byte b14 = 8;
            this.s.a(l8Var4, tzg.o(-1, 8));
            c8 c8Var10 = new c8(1, xi7Var.J, context, false, false);
            c8Var10.k(qo6.M0(2131754171, null), R.drawable.msg_select, null);
            c8Var10.setOnClickListener(new View.OnClickListener(this) { // from class: ei7
                public final /* synthetic */ ri7 b;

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
                    ri7 ri7Var32 = this.b;
                    switch (b42) {
                        case 0:
                            ri7Var32.g0.d.d = null;
                            ri7Var32.e.e(false);
                            ri7Var32.g(false, false);
                            ri7Var32.s.getSwipeBack().b(true);
                            break;
                        case 1:
                            li7 li7Var2 = ri7Var32.e;
                            xi7 xi7Var2 = ri7Var32.g0;
                            if (ri7Var32.a(null) != null) {
                                if (li7Var2.v - li7Var2.u <= kq7.w1(xi7Var2.x).r4.e2.f()) {
                                    xpd xpdVar = li7Var2.W;
                                    vh7 a = ri7Var32.a(xpdVar != null ? ((wf2) xpdVar).getMessageObject() : null);
                                    zh7 zh7Var4 = xi7Var2.d;
                                    int i52 = li7Var2.u;
                                    zh7Var4.e = i52;
                                    int i62 = li7Var2.v;
                                    zh7Var4.f = i62;
                                    zh7Var4.d = gx1.b(i52, i62, a);
                                    xi7Var2.b();
                                    xi7Var2.a(true);
                                    break;
                                } else {
                                    ri7Var32.f();
                                    break;
                                }
                            }
                            break;
                        case 2:
                            li7 li7Var3 = ri7Var32.e;
                            xi7 xi7Var3 = ri7Var32.g0;
                            zh7 zh7Var5 = xi7Var3.d;
                            int i72 = xi7Var3.x;
                            boolean z52 = xi7Var3.b;
                            if (zh7Var5.d != null && !z52) {
                                zh7Var5.d = null;
                                li7Var3.e(false);
                                ri7Var32.g(false, true);
                                ri7Var32.l(true);
                                break;
                            } else if (li7Var3.v - li7Var3.u <= kq7.w1(i72).r4.e2.f()) {
                                vh7 a2 = ri7Var32.a(null);
                                if (a2 != null) {
                                    if (!li7Var3.w()) {
                                        zh7Var5.e = 0;
                                        int min = Math.min(kq7.w1(i72).r4.e2.f(), gx1.d(a2));
                                        zh7Var5.f = min;
                                        zh7Var5.d = gx1.b(zh7Var5.e, min, a2);
                                        View b52 = ri7Var32.b();
                                        if (b52 instanceof wf2) {
                                            li7Var3.Z((wf2) b52, zh7Var5.e, zh7Var5.f);
                                        }
                                        if (!z52) {
                                            ri7Var32.s.getSwipeBack().e(ri7Var32.M);
                                        }
                                        ri7Var32.g(true, true);
                                        break;
                                    } else {
                                        zh7Var5.e = li7Var3.u;
                                        zh7Var5.f = li7Var3.v;
                                        xpd xpdVar2 = li7Var3.W;
                                        zh7Var5.d = gx1.b(zh7Var5.e, zh7Var5.f, ri7Var32.a(xpdVar2 != null ? ((wf2) xpdVar2).getMessageObject() : null));
                                        xi7Var3.b();
                                        xi7Var3.a(true);
                                        break;
                                    }
                                }
                            } else {
                                ri7Var32.f();
                                break;
                            }
                            break;
                        case 3:
                            ri7Var32.g0.c(false);
                            break;
                        case 4:
                            ri7Var32.g0.c(false);
                            break;
                        case 5:
                            ri7Var32.g0.a(true);
                            break;
                        case 6:
                            xi7 xi7Var4 = ri7Var32.g0;
                            if (!xi7Var4.b) {
                                av1 av1Var = (av1) xi7Var4;
                                av1Var.a(true);
                                rx1 rx1Var = av1Var.L;
                                rx1Var.K5 = null;
                                rx1Var.I5 = null;
                                rx1Var.C5.f(null, null, rx1Var.q6, null);
                                rx1Var.L6();
                                break;
                            } else {
                                av1 av1Var2 = (av1) xi7Var4;
                                av1Var2.a(true);
                                rx1 rx1Var2 = av1Var2.L;
                                rx1Var2.I5 = null;
                                rx1Var2.sc(rx1Var2.K5);
                                break;
                            }
                        case 7:
                            ri7Var32.g0.c(true);
                            break;
                        case 8:
                            ri7Var32.g0.a(true);
                            break;
                        case 9:
                            av1 av1Var3 = (av1) ri7Var32.g0;
                            av1Var3.a(true);
                            rx1 rx1Var3 = av1Var3.L;
                            rx1Var3.C5.d(null, rx1Var3.q6);
                            rx1Var3.L6();
                            break;
                        case 10:
                            ri7Var32.g0.a(true);
                            break;
                        case 11:
                            av1 av1Var4 = (av1) ri7Var32.g0;
                            av1Var4.a(true);
                            rx1 rx1Var4 = av1Var4.L;
                            rx1Var4.d6 = null;
                            eu1 eu1Var = rx1Var4.e0;
                            if (eu1Var != null) {
                                eu1Var.P3 = null;
                                eu1Var.Q3 = false;
                            }
                            zh7 zh7Var6 = rx1Var4.C5;
                            if (zh7Var6 != null) {
                                i42 = ((e) rx1Var4).currentAccount;
                                vh7 vh7Var = rx1Var4.K5;
                                zh7Var6.e(i42, null, null, vh7Var == rx1Var4.q4 ? null : vh7Var, rx1Var4.I5, rx1Var4.M5);
                            }
                            rx1Var4.L6();
                            break;
                        case 12:
                            zh7 zh7Var7 = ri7Var32.g0.d;
                            if (zh7Var7.o) {
                                boolean z6 = !zh7Var7.q;
                                zh7Var7.q = z6;
                                ri7Var32.K.a(z6, true);
                                ri7Var32.L.a(zh7Var7.q, true);
                                if (ri7Var32.r.e.size() > 0 && (message2 = ((vh7) ri7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                    boolean z7 = zh7Var7.q;
                                    messageMedia2.force_small_media = z7;
                                    messageMedia2.force_large_media = !z7;
                                }
                                if (ri7Var32.r.f.size() > 0 && (message = ((vh7) ri7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                    boolean z8 = zh7Var7.q;
                                    messageMedia.force_small_media = z8;
                                    messageMedia.force_large_media = !z8;
                                }
                                ri7Var32.i();
                                ri7Var32.b0 = true;
                                break;
                            }
                            break;
                        default:
                            zh7 zh7Var8 = ri7Var32.g0.d;
                            boolean z9 = zh7Var8.r;
                            zh7Var8.r = !z9;
                            ri7Var32.I.a(z9, true);
                            if (ri7Var32.r.e.size() > 0 && (message4 = ((vh7) ri7Var32.r.e.get(0)).k) != null) {
                                message4.invert_media = zh7Var8.r;
                            }
                            if (ri7Var32.r.f.size() > 0 && (message3 = ((vh7) ri7Var32.r.f.get(0)).k) != null) {
                                message3.invert_media = zh7Var8.r;
                            }
                            ri7Var32.i();
                            ri7Var32.b0 = true;
                            break;
                    }
                }
            });
            this.s.a(c8Var10, tzg.o(-1, 48));
            c8 c8Var11 = new c8(1, xi7Var.J, context, false, true);
            c8Var11.k(qo6.M0(2131751285, null), R.drawable.msg_delete, null);
            int i11 = ord.k7;
            int i12 = ord.j7;
            c8Var11.c(i11, i12);
            final byte b15 = 9;
            c8Var11.setOnClickListener(new View.OnClickListener(this) { // from class: ei7
                public final /* synthetic */ ri7 b;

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
                    ri7 ri7Var32 = this.b;
                    switch (b42) {
                        case 0:
                            ri7Var32.g0.d.d = null;
                            ri7Var32.e.e(false);
                            ri7Var32.g(false, false);
                            ri7Var32.s.getSwipeBack().b(true);
                            break;
                        case 1:
                            li7 li7Var2 = ri7Var32.e;
                            xi7 xi7Var2 = ri7Var32.g0;
                            if (ri7Var32.a(null) != null) {
                                if (li7Var2.v - li7Var2.u <= kq7.w1(xi7Var2.x).r4.e2.f()) {
                                    xpd xpdVar = li7Var2.W;
                                    vh7 a = ri7Var32.a(xpdVar != null ? ((wf2) xpdVar).getMessageObject() : null);
                                    zh7 zh7Var4 = xi7Var2.d;
                                    int i52 = li7Var2.u;
                                    zh7Var4.e = i52;
                                    int i62 = li7Var2.v;
                                    zh7Var4.f = i62;
                                    zh7Var4.d = gx1.b(i52, i62, a);
                                    xi7Var2.b();
                                    xi7Var2.a(true);
                                    break;
                                } else {
                                    ri7Var32.f();
                                    break;
                                }
                            }
                            break;
                        case 2:
                            li7 li7Var3 = ri7Var32.e;
                            xi7 xi7Var3 = ri7Var32.g0;
                            zh7 zh7Var5 = xi7Var3.d;
                            int i72 = xi7Var3.x;
                            boolean z52 = xi7Var3.b;
                            if (zh7Var5.d != null && !z52) {
                                zh7Var5.d = null;
                                li7Var3.e(false);
                                ri7Var32.g(false, true);
                                ri7Var32.l(true);
                                break;
                            } else if (li7Var3.v - li7Var3.u <= kq7.w1(i72).r4.e2.f()) {
                                vh7 a2 = ri7Var32.a(null);
                                if (a2 != null) {
                                    if (!li7Var3.w()) {
                                        zh7Var5.e = 0;
                                        int min = Math.min(kq7.w1(i72).r4.e2.f(), gx1.d(a2));
                                        zh7Var5.f = min;
                                        zh7Var5.d = gx1.b(zh7Var5.e, min, a2);
                                        View b52 = ri7Var32.b();
                                        if (b52 instanceof wf2) {
                                            li7Var3.Z((wf2) b52, zh7Var5.e, zh7Var5.f);
                                        }
                                        if (!z52) {
                                            ri7Var32.s.getSwipeBack().e(ri7Var32.M);
                                        }
                                        ri7Var32.g(true, true);
                                        break;
                                    } else {
                                        zh7Var5.e = li7Var3.u;
                                        zh7Var5.f = li7Var3.v;
                                        xpd xpdVar2 = li7Var3.W;
                                        zh7Var5.d = gx1.b(zh7Var5.e, zh7Var5.f, ri7Var32.a(xpdVar2 != null ? ((wf2) xpdVar2).getMessageObject() : null));
                                        xi7Var3.b();
                                        xi7Var3.a(true);
                                        break;
                                    }
                                }
                            } else {
                                ri7Var32.f();
                                break;
                            }
                            break;
                        case 3:
                            ri7Var32.g0.c(false);
                            break;
                        case 4:
                            ri7Var32.g0.c(false);
                            break;
                        case 5:
                            ri7Var32.g0.a(true);
                            break;
                        case 6:
                            xi7 xi7Var4 = ri7Var32.g0;
                            if (!xi7Var4.b) {
                                av1 av1Var = (av1) xi7Var4;
                                av1Var.a(true);
                                rx1 rx1Var = av1Var.L;
                                rx1Var.K5 = null;
                                rx1Var.I5 = null;
                                rx1Var.C5.f(null, null, rx1Var.q6, null);
                                rx1Var.L6();
                                break;
                            } else {
                                av1 av1Var2 = (av1) xi7Var4;
                                av1Var2.a(true);
                                rx1 rx1Var2 = av1Var2.L;
                                rx1Var2.I5 = null;
                                rx1Var2.sc(rx1Var2.K5);
                                break;
                            }
                        case 7:
                            ri7Var32.g0.c(true);
                            break;
                        case 8:
                            ri7Var32.g0.a(true);
                            break;
                        case 9:
                            av1 av1Var3 = (av1) ri7Var32.g0;
                            av1Var3.a(true);
                            rx1 rx1Var3 = av1Var3.L;
                            rx1Var3.C5.d(null, rx1Var3.q6);
                            rx1Var3.L6();
                            break;
                        case 10:
                            ri7Var32.g0.a(true);
                            break;
                        case 11:
                            av1 av1Var4 = (av1) ri7Var32.g0;
                            av1Var4.a(true);
                            rx1 rx1Var4 = av1Var4.L;
                            rx1Var4.d6 = null;
                            eu1 eu1Var = rx1Var4.e0;
                            if (eu1Var != null) {
                                eu1Var.P3 = null;
                                eu1Var.Q3 = false;
                            }
                            zh7 zh7Var6 = rx1Var4.C5;
                            if (zh7Var6 != null) {
                                i42 = ((e) rx1Var4).currentAccount;
                                vh7 vh7Var = rx1Var4.K5;
                                zh7Var6.e(i42, null, null, vh7Var == rx1Var4.q4 ? null : vh7Var, rx1Var4.I5, rx1Var4.M5);
                            }
                            rx1Var4.L6();
                            break;
                        case 12:
                            zh7 zh7Var7 = ri7Var32.g0.d;
                            if (zh7Var7.o) {
                                boolean z6 = !zh7Var7.q;
                                zh7Var7.q = z6;
                                ri7Var32.K.a(z6, true);
                                ri7Var32.L.a(zh7Var7.q, true);
                                if (ri7Var32.r.e.size() > 0 && (message2 = ((vh7) ri7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                    boolean z7 = zh7Var7.q;
                                    messageMedia2.force_small_media = z7;
                                    messageMedia2.force_large_media = !z7;
                                }
                                if (ri7Var32.r.f.size() > 0 && (message = ((vh7) ri7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                    boolean z8 = zh7Var7.q;
                                    messageMedia.force_small_media = z8;
                                    messageMedia.force_large_media = !z8;
                                }
                                ri7Var32.i();
                                ri7Var32.b0 = true;
                                break;
                            }
                            break;
                        default:
                            zh7 zh7Var8 = ri7Var32.g0.d;
                            boolean z9 = zh7Var8.r;
                            zh7Var8.r = !z9;
                            ri7Var32.I.a(z9, true);
                            if (ri7Var32.r.e.size() > 0 && (message4 = ((vh7) ri7Var32.r.e.get(0)).k) != null) {
                                message4.invert_media = zh7Var8.r;
                            }
                            if (ri7Var32.r.f.size() > 0 && (message3 = ((vh7) ri7Var32.r.f.get(0)).k) != null) {
                                message3.invert_media = zh7Var8.r;
                            }
                            ri7Var32.i();
                            ri7Var32.b0 = true;
                            break;
                    }
                }
            });
            c8Var11.i(0.12f, i12);
            this.s.a(c8Var11, tzg.o(-1, 48));
            wi7 wi7Var8 = wi7Var;
            wi7Var8.a(zh7Var.k, false);
            wi7 wi7Var9 = wi7Var2;
            ri7 ri7Var4 = this;
            wi7Var8.setOnClickListener(new ji7(this, z, context, wi7Var9, wi7Var8, (byte) 0));
            ri7Var = ri7Var4;
            if (wi7Var9 != null) {
                wi7Var9.setOnClickListener(new l75(ri7Var4, wi7Var9, wi7Var8, (byte) 8));
                ri7Var = ri7Var4;
            }
        }
        context2 = context;
        ri7Var2 = ri7Var;
        viewOutlineProvider = null;
        i2 = ri7Var2.a;
        if (i2 == 1) {
        }
        m = ri7Var2.e.m(context2);
        ri7Var2.d = m;
        m.setElevation(an.M(8.0f));
        m.setOutlineProvider(viewOutlineProvider);
        if (m.getParent() instanceof ViewGroup) {
        }
        ri7Var2.addView(m, tzg.d(-1, -1.0f, 51, 0.0f, a.getCurrentActionBarHeight() / an.p, 0.0f, 0.0f));
        ri7Var2.e.Q(ri7Var2.f);
    }

    public final vh7 a(vh7 vh7Var) {
        qh7 qh7Var;
        zh7 zh7Var = this.g0.d;
        xh7 xh7Var = zh7Var.a;
        if (xh7Var == null) {
            return null;
        }
        LongSparseArray longSparseArray = xh7Var.d;
        if (longSparseArray == null || longSparseArray.size() <= 0 || (qh7Var = (qh7) zh7Var.a.d.valueAt(0)) == null) {
            return (vh7) zh7Var.a.e.get(0);
        }
        if (qh7Var.i) {
            if (vh7Var != null) {
                return vh7Var;
            }
            gx1 gx1Var = zh7Var.d;
            if (gx1Var != null) {
                return gx1Var.a;
            }
        }
        return qh7Var.h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final View b() {
        int i;
        View childAt;
        vh7 a = a(null);
        if (a != null) {
            while (true) {
                cw cwVar = this.f;
                if (i >= cwVar.getChildCount()) {
                    break;
                }
                childAt = cwVar.getChildAt(i);
                rw5 rw5Var = (rw5) childAt;
                i = (rw5Var.getMessageObject() == null || !(rw5Var.getMessageObject() == a || rw5Var.getMessageObject().i1() == a.i1())) ? i + 1 : 0;
            }
            return childAt;
        }
        return null;
    }

    public final qh7 c(vh7 vh7Var) {
        if (vh7Var.g1() == 0) {
            return null;
        }
        qh7 qh7Var = (qh7) this.r.d.get(vh7Var.g1());
        if (qh7Var == null || (qh7Var.d.size() > 1 && qh7Var.e(vh7Var) != null)) {
            return qh7Var;
        }
        return null;
    }

    public final boolean d(wf2 wf2Var) {
        vh7 a;
        if (wf2Var == null || wf2Var.getMessageObject() == null || (a = a(null)) == null) {
            return false;
        }
        return wf2Var.getMessageObject() == a || wf2Var.getMessageObject().i1() == a.i1();
    }

    public final void e(float f, int i) {
        boolean z = this.g0.w;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        ub1 ub1Var = this.b;
        di7 di7Var = this.c;
        if (z) {
            di7Var.setTranslationY(0.0f);
            ub1Var.invalidateOutline();
            ub1Var.setTranslationY(0.0f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY(0.0f);
        } else {
            di7Var.setTranslationY(i);
            ub1Var.invalidateOutline();
            ub1Var.setTranslationY(f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((f + ub1Var.getMeasuredHeight()) - an.M(2.0f));
        }
        float x = ub1Var.getX();
        bqd bqdVar = this.d;
        bqdVar.setTranslationX(x);
        bqdVar.setTranslationY(ub1Var.getY());
    }

    public final void f() {
        xi7 xi7Var = this.g0;
        new x51(xi7Var, xi7Var.J).I(R.raw.error, qo6.M0(2131746001, null), qo6.M0(2131746000, null)).j();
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
        ki7 ki7Var = this.x;
        ki7 ki7Var2 = this.w;
        if (!z2) {
            if (ki7Var2 != null) {
                ki7Var2.setAlpha(!z ? 1.0f : 0.0f);
                ki7Var2.setVisibility(!z ? 0 : 4);
            }
            if (ki7Var != null) {
                ki7Var.setAlpha(z ? 1.0f : 0.0f);
                ki7Var.setVisibility(z ? 0 : 4);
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
        if (ki7Var2 != null) {
            ki7Var2.setVisibility(0);
            arrayList.add(ObjectAnimator.ofFloat(ki7Var2, (Property<ki7, Float>) property, !z ? 1.0f : 0.0f));
        }
        if (ki7Var != null) {
            ki7Var.setVisibility(0);
            arrayList.add(ObjectAnimator.ofFloat(ki7Var, (Property<ki7, Float>) property, z ? 1.0f : 0.0f));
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
        this.T.setInterpolator(d93.h);
        this.T.addListener(new pp4((byte) 13, this, z));
        this.T.start();
    }

    public final void h(wf2 wf2Var) {
        URLSpan uRLSpan;
        TLRPC.WebPage webPage;
        if (this.a == 2) {
            zh7 zh7Var = this.g0.d;
            if (!zh7Var.n && (uRLSpan = zh7Var.w) != null && (webPage = zh7Var.v) != null && !(webPage instanceof TLRPC.TL_webPagePending)) {
                wf2Var.G3(uRLSpan);
                return;
            }
        }
        wf2Var.G3(null);
    }

    public final void i() {
        int i;
        xi7 xi7Var = this.g0;
        zh7 zh7Var = xi7Var.d;
        ni7 ni7Var = this.h;
        if (ni7Var.k()) {
            this.c0 = true;
            return;
        }
        for (int i2 = 0; i2 < this.r.f.size(); i2++) {
            vh7 vh7Var = (vh7) this.r.f.get(i2);
            vh7Var.M1 = true;
            vh7Var.i2 = xi7Var.a;
            boolean z = zh7Var.k;
            TLRPC.Message message = vh7Var.k;
            if (z) {
                i = message.flags & (-5);
                message.flags = i;
                vh7Var.h2 = true;
            } else {
                i = message.flags | 4;
                message.flags = i;
                vh7Var.h2 = false;
            }
            if (this.a == 2) {
                TLRPC.WebPage webPage = zh7Var.v;
                if (webPage != null) {
                    TLRPC.MessageMedia messageMedia = message.media;
                    if (messageMedia == null || messageMedia.webpage != webPage) {
                        message.flags = i | 512;
                        message.media = new TLRPC.TL_messageMediaWebPage();
                        TLRPC.MessageMedia messageMedia2 = vh7Var.k.media;
                        messageMedia2.webpage = zh7Var.v;
                        boolean z2 = zh7Var.q;
                        messageMedia2.force_large_media = !z2;
                        messageMedia2.force_small_media = z2;
                        messageMedia2.manual = true;
                        vh7Var.y = null;
                        vh7Var.p0();
                        vh7Var.p0 = null;
                        vh7Var.q0 = null;
                        vh7Var.n0 = null;
                        vh7Var.o0 = null;
                        vh7Var.s0(true);
                        vh7Var.L(true);
                    }
                } else {
                    message.flags = i & (-513);
                    message.media = null;
                }
            }
            if (zh7Var.l) {
                vh7Var.z = null;
            } else {
                vh7Var.l0();
            }
            if (vh7Var.e4()) {
                yh7 yh7Var = (yh7) vh7Var.k.media;
                yh7Var.results.total_voters = zh7Var.l ? 0 : yh7Var.a;
            }
        }
        for (int i3 = 0; i3 < this.r.h.size(); i3++) {
            ((TLRPC.PollAnswerVoters) this.r.h.get(i3)).chosen = !zh7Var.k;
        }
        for (int i4 = 0; i4 < this.r.d.size(); i4++) {
            ni7Var.U((qh7) this.r.d.valueAt(i4));
        }
        this.n.m(0, this.r.f.size());
    }

    public final void j() {
        final int i = this.V;
        final float f = this.W;
        xi7 xi7Var = this.g0;
        boolean z = xi7Var.w;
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
            xh7 xh7Var = this.r;
            if (xh7Var == null || i2 == 0 || i2 > xh7Var.f.size()) {
                this.V = 0;
            } else {
                int d = w50.d(4.0f, measuredHeight, 0);
                this.V = d;
                this.V = Math.min(((cwVar.getMeasuredHeight() - this.V) + d) - ((int) ((((an.q.y - (Build.VERSION.SDK_INT >= 35 ? an.n : 0)) * 0.8f) - this.d0) - an.M(8.0f))), this.V);
            }
            float x = xr1.x(getMeasuredHeight() - an.M(16.0f), (this.b.getMeasuredHeight() - this.V) + (this.d0 - an.M(8.0f)), 2.0f, an.M(8.0f)) - this.V;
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
        ValueAnimator valueAnimator = xi7Var.h;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        xi7Var.h = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: fi7
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                float f3 = 1.0f - floatValue;
                ri7 ri7Var = ri7.this;
                int i5 = (int) ((ri7Var.V * floatValue) + (i * f3));
                ri7Var.a0 = i5;
                ri7Var.e((ri7Var.W * floatValue) + (f * f3), i5);
            }
        });
        xi7Var.h.setDuration(250L);
        xi7Var.h.setInterpolator(ye2.V);
        xi7Var.h.addListener(new jo4((Object) this, (byte) 27));
        an.i3(xi7Var.H, 50L);
        this.a0 = i;
        e(f, i);
    }

    public final void k() {
        vh7 vh7Var;
        xi7 xi7Var = this.g0;
        zh7 zh7Var = xi7Var.d;
        if (this.a == 0) {
            li7 li7Var = this.e;
            if (li7Var.v - li7Var.u <= kq7.w1(xi7Var.x).r4.e2.f()) {
                xpd xpdVar = li7Var.W;
                vh7 a = a(xpdVar != null ? ((wf2) xpdVar).getMessageObject() : null);
                if (zh7Var.d != null && li7Var.w()) {
                    zh7Var.e = li7Var.u;
                    zh7Var.f = li7Var.v;
                    if (a != null) {
                        gx1 gx1Var = zh7Var.d;
                        if (gx1Var.m || (vh7Var = gx1Var.a) == null || vh7Var.i1() != a.i1()) {
                            zh7Var.d = gx1.b(zh7Var.e, zh7Var.f, a);
                            xi7Var.b();
                        }
                    }
                }
                li7Var.e(false);
            }
        }
    }

    public final void l(boolean z) {
        xi7 xi7Var = this.g0;
        TLRPC.User user = xi7Var.n;
        zh7 zh7Var = xi7Var.d;
        TLRPC.Chat chat = xi7Var.r;
        di7 di7Var = this.c;
        int i = this.a;
        if (i == 1) {
            xh7 xh7Var = zh7Var.b;
            di7Var.b(qo6.G(xh7Var == null ? 0 : xh7Var.g.size(), "PreviewForwardMessagesCount", new Object[0]), z);
            di7Var.a(!zh7Var.h ? zh7Var.m ? user != null ? qo6.a0("ForwardPreviewSendersNameVisible", null, 2131750497, b03.m(0, user.first_name, user.last_name)) : (!yg2.T(chat) || chat.megagroup) ? qo6.M0(2131750495, null) : qo6.M0(2131750496, null) : user != null ? qo6.a0("ForwardPreviewSendersNameVisible", null, 2131750497, b03.m(0, user.first_name, user.last_name)) : (!yg2.T(chat) || chat.megagroup) ? qo6.M0(2131750498, null) : qo6.M0(2131750499, null) : !zh7Var.k ? user != null ? qo6.a0("ForwardPreviewSendersNameVisible", null, 2131750497, b03.m(0, user.first_name, user.last_name)) : (!yg2.T(chat) || chat.megagroup) ? qo6.M0(2131750495, null) : qo6.M0(2131750496, null) : user != null ? qo6.a0("ForwardPreviewSendersNameHidden", null, 2131750500, b03.m(0, user.first_name, user.last_name)) : (!yg2.T(chat) || chat.megagroup) ? qo6.M0(2131750498, null) : qo6.M0(2131750499, null), z);
        } else {
            if (i != 0) {
                if (i == 2) {
                    di7Var.b(qo6.M0(2131748187, null), z);
                    di7Var.a(qo6.M0(2131748188, null), z);
                    return;
                }
                return;
            }
            if (zh7Var.d == null || !zh7Var.a.j) {
                di7Var.b(qo6.M0(2131748184, null), z);
                di7Var.a(zh7Var.a.j ? qo6.M0(2131748185, null) : "", z);
            } else {
                di7Var.b(qo6.M0(2131746446, null), z);
                di7Var.a(qo6.M0(2131746445, null), z);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.a == 0) {
            an.e0(this.f, new gi7(this, (byte) 0));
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
        xi7 xi7Var = this.g0;
        xi7Var.w = z;
        this.d0 = 0;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0);
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(i, makeMeasureSpec);
        int i3 = this.d0;
        int measuredHeight = actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
        Rect rect = this.U;
        this.d0 = Math.max(i3, measuredHeight + rect.top + rect.bottom);
        ((ViewGroup.MarginLayoutParams) this.f.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        boolean z2 = xi7Var.w;
        ub1 ub1Var = this.b;
        if (z2) {
            ub1Var.getLayoutParams().height = -1;
            ((ViewGroup.MarginLayoutParams) ub1Var.getLayoutParams()).topMargin = an.M(8.0f);
            ((ViewGroup.MarginLayoutParams) ub1Var.getLayoutParams()).bottomMargin = an.M(8.0f);
            ub1Var.getLayoutParams().width = (int) Math.min(View.MeasureSpec.getSize(i), Math.max(an.M(340.0f), View.MeasureSpec.getSize(i) * 0.6f));
            actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams().height = -1;
        } else {
            ((ViewGroup.MarginLayoutParams) ub1Var.getLayoutParams()).topMargin = 0;
            ((ViewGroup.MarginLayoutParams) ub1Var.getLayoutParams()).bottomMargin = 0;
            ub1Var.getLayoutParams().height = (View.MeasureSpec.getSize(i2) - an.M(6.0f)) - this.d0;
            if (ub1Var.getLayoutParams().height < View.MeasureSpec.getSize(i2) * 0.5f) {
                ub1Var.getLayoutParams().height = (int) (View.MeasureSpec.getSize(i2) * 0.5f);
            }
            ub1Var.getLayoutParams().width = -1;
            actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams().height = View.MeasureSpec.getSize(i2) - ub1Var.getLayoutParams().height;
        }
        int size = (View.MeasureSpec.getSize(i2) + View.MeasureSpec.getSize(i)) << 16;
        if (this.e0 != size) {
            for (int i4 = 0; i4 < this.r.f.size(); i4++) {
                vh7 vh7Var = (vh7) this.r.f.get(i4);
                vh7Var.e2 = xi7Var.w ? ub1Var.getLayoutParams().width : View.MeasureSpec.getSize(i) - an.M(16.0f);
                vh7Var.S1 = false;
                vh7Var.M1 = true;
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
