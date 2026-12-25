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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class mi7 extends FrameLayout {
    public static final /* synthetic */ int h0 = 0;
    public final c8 H;
    public final ri7 I;
    public final FrameLayout J;
    public final ri7 K;
    public final ri7 L;
    public final int M;
    public final ma7 N;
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
    public final yb1 b;
    public boolean b0;
    public final yh7 c;
    public boolean c0;
    public final q5c d;
    public int d0;
    public final gi7 e;
    public int e0;
    public final ew f;
    public boolean f0;
    public final /* synthetic */ si7 g0;
    public final ii7 h;
    public final lt n;
    public sh7 r;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout s;
    public final fi7 w;
    public final fi7 x;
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
    /* JADX WARN: Type inference failed for: r35v0, types: [android.view.KeyEvent$Callback, android.view.View, android.view.ViewGroup, android.widget.FrameLayout, java.lang.Object, mi7] */
    /* JADX WARN: Type inference failed for: r3v3, types: [android.view.View, android.view.ViewGroup, j5b, yb1] */
    /* JADX WARN: Type inference failed for: r3v6, types: [jo0] */
    /* JADX WARN: Type inference failed for: r9v10, types: [android.view.ViewGroup] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public mi7(si7 si7Var, Context context, int i) {
        super(r5);
        uh7 uh7Var;
        Context context2;
        mi7 mi7Var;
        boolean z;
        ri7 ri7Var;
        ri7 ri7Var2;
        ViewOutlineProvider viewOutlineProvider;
        mi7 mi7Var2;
        int i2;
        q5c m;
        ?? r12;
        LinearLayout linearLayout;
        uh7 uh7Var2;
        boolean z2;
        Context context3 = context;
        this.g0 = si7Var;
        byte b = 1;
        this.O = true;
        this.P = -1;
        this.Q = -1;
        final byte b2 = 0;
        this.R = false;
        this.U = new Rect();
        this.b0 = false;
        this.f0 = true;
        this.N = new ma7((Object) context3, (byte) 24);
        this.a = i;
        byte b3 = 10;
        setOnTouchListener(new c7(this, (byte) 10));
        ?? yb1Var = new yb1((byte) 6, context3, this);
        this.b = yb1Var;
        oi7 oi7Var = si7Var.J;
        boolean z3 = si7Var.b;
        uh7 uh7Var3 = si7Var.d;
        Drawable m2 = ((ux1) oi7Var).m();
        if (((ux1) oi7Var).f == null) {
            int i3 = d7c.a;
        }
        yb1Var.O(m2);
        yb1Var.setOccupyStatusBar(false);
        yb1Var.setOutlineProvider(new bo0(this, (byte) 7));
        yb1Var.setClipToOutline(true);
        yb1Var.setElevation(cn.M(4.0f));
        yh7 yh7Var = new yh7(context3, oi7Var);
        this.c = yh7Var;
        f8c.h(d7c.m8, oi7Var, yh7Var);
        gi7 gi7Var = new gi7(this);
        this.e = gi7Var;
        gi7Var.D = new qu1(this, b);
        ew ewVar = new ew(this, context3, oi7Var, (byte) 27);
        this.f = ewVar;
        ii7 ii7Var = new ii7(this, ewVar, oi7Var);
        this.h = ii7Var;
        ewVar.setItemAnimator(ii7Var);
        ewVar.setOnScrollListener(new zs2(this, (byte) 28));
        ewVar.setOnItemClickListener(new ji7(this));
        lt ltVar = new lt(this, (byte) 5);
        this.n = ltVar;
        ewVar.setAdapter(ltVar);
        ewVar.setPadding(0, cn.M(4.0f), 0, cn.M(4.0f));
        xg7 xg7Var = new xg7(this, b);
        xg7Var.O = new vt0(this, b3);
        ewVar.setClipToPadding(false);
        ewVar.setLayoutManager(xg7Var);
        ewVar.i(new wm3((byte) 8));
        yb1Var.addView(ewVar);
        addView(yb1Var, eff.d(-1, 400.0f, 0, 8.0f, 0.0f, 8.0f, 0.0f));
        yb1Var.addView(yh7Var, eff.c(-2.0f, -1));
        ?? actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert2, 1, oi7Var, getContext());
        this.s = actionBarPopupWindow$ActionBarPopupWindowLayout;
        actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().setOnForegroundOpenFinished(new di7(this, b));
        ho0 c = si7Var.K.c(actionBarPopupWindow$ActionBarPopupWindowLayout, null, false);
        c.q(che.k(oi7Var));
        c.r(cn.M(8.0f));
        c.V.e = true;
        c.s(cn.M(12.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(c);
        addView(actionBarPopupWindow$ActionBarPopupWindowLayout, eff.c(-2.0f, -2));
        if (i == 0) {
            sh7 sh7Var = uh7Var3.a;
            boolean z4 = uh7Var3.s;
            if (sh7Var != null) {
                if (!sh7Var.j || uh7Var3.i) {
                    r12 = 0;
                    uh7Var = uh7Var3;
                } else {
                    LinearLayout j = hd9.j(context3, 1);
                    if (z3) {
                        linearLayout = j;
                        uh7Var2 = uh7Var3;
                        z2 = true;
                    } else {
                        ?? r9 = j;
                        uh7Var2 = uh7Var3;
                        c8 c8Var = new c8(0, si7Var.J, context3, true, false);
                        c8Var.k(uo6.M0(2131753710, null), R.drawable.msg_arrow_back, null);
                        c8Var.setOnClickListener(new View.OnClickListener(this) { // from class: zh7
                            public final /* synthetic */ mi7 b;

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
                                mi7 mi7Var3 = this.b;
                                switch (b4) {
                                    case 0:
                                        mi7Var3.g0.d.d = null;
                                        mi7Var3.e.e(false);
                                        mi7Var3.g(false, false);
                                        mi7Var3.s.getSwipeBack().b(true);
                                        break;
                                    case 1:
                                        gi7 gi7Var2 = mi7Var3.e;
                                        si7 si7Var2 = mi7Var3.g0;
                                        if (mi7Var3.a(null) != null) {
                                            if (gi7Var2.v - gi7Var2.u <= cq7.w1(si7Var2.x).r4.c2.f()) {
                                                m5c m5cVar = gi7Var2.W;
                                                qh7 a = mi7Var3.a(m5cVar != null ? ((dg2) m5cVar).getMessageObject() : null);
                                                uh7 uh7Var4 = si7Var2.d;
                                                int i5 = gi7Var2.u;
                                                uh7Var4.e = i5;
                                                int i6 = gi7Var2.v;
                                                uh7Var4.f = i6;
                                                uh7Var4.d = lx1.b(i5, i6, a);
                                                si7Var2.b();
                                                si7Var2.a(true);
                                                break;
                                            } else {
                                                mi7Var3.f();
                                                break;
                                            }
                                        }
                                        break;
                                    case 2:
                                        gi7 gi7Var3 = mi7Var3.e;
                                        si7 si7Var3 = mi7Var3.g0;
                                        uh7 uh7Var5 = si7Var3.d;
                                        int i7 = si7Var3.x;
                                        boolean z5 = si7Var3.b;
                                        if (uh7Var5.d != null && !z5) {
                                            uh7Var5.d = null;
                                            gi7Var3.e(false);
                                            mi7Var3.g(false, true);
                                            mi7Var3.l(true);
                                            break;
                                        } else if (gi7Var3.v - gi7Var3.u <= cq7.w1(i7).r4.c2.f()) {
                                            qh7 a2 = mi7Var3.a(null);
                                            if (a2 != null) {
                                                if (!gi7Var3.w()) {
                                                    uh7Var5.e = 0;
                                                    int min = Math.min(cq7.w1(i7).r4.c2.f(), lx1.d(a2));
                                                    uh7Var5.f = min;
                                                    uh7Var5.d = lx1.b(uh7Var5.e, min, a2);
                                                    View b5 = mi7Var3.b();
                                                    if (b5 instanceof dg2) {
                                                        gi7Var3.Z((dg2) b5, uh7Var5.e, uh7Var5.f);
                                                    }
                                                    if (!z5) {
                                                        mi7Var3.s.getSwipeBack().e(mi7Var3.M);
                                                    }
                                                    mi7Var3.g(true, true);
                                                    break;
                                                } else {
                                                    uh7Var5.e = gi7Var3.u;
                                                    uh7Var5.f = gi7Var3.v;
                                                    m5c m5cVar2 = gi7Var3.W;
                                                    uh7Var5.d = lx1.b(uh7Var5.e, uh7Var5.f, mi7Var3.a(m5cVar2 != null ? ((dg2) m5cVar2).getMessageObject() : null));
                                                    si7Var3.b();
                                                    si7Var3.a(true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            mi7Var3.f();
                                            break;
                                        }
                                        break;
                                    case 3:
                                        mi7Var3.g0.c(false);
                                        break;
                                    case 4:
                                        mi7Var3.g0.c(false);
                                        break;
                                    case 5:
                                        mi7Var3.g0.a(true);
                                        break;
                                    case 6:
                                        si7 si7Var4 = mi7Var3.g0;
                                        if (!si7Var4.b) {
                                            fv1 fv1Var = (fv1) si7Var4;
                                            fv1Var.a(true);
                                            wx1 wx1Var = fv1Var.L;
                                            wx1Var.J5 = null;
                                            wx1Var.H5 = null;
                                            wx1Var.B5.f(null, null, wx1Var.p6, null);
                                            wx1Var.K6();
                                            break;
                                        } else {
                                            fv1 fv1Var2 = (fv1) si7Var4;
                                            fv1Var2.a(true);
                                            wx1 wx1Var2 = fv1Var2.L;
                                            wx1Var2.H5 = null;
                                            wx1Var2.pc(wx1Var2.J5);
                                            break;
                                        }
                                    case 7:
                                        mi7Var3.g0.c(true);
                                        break;
                                    case 8:
                                        mi7Var3.g0.a(true);
                                        break;
                                    case 9:
                                        fv1 fv1Var3 = (fv1) mi7Var3.g0;
                                        fv1Var3.a(true);
                                        wx1 wx1Var3 = fv1Var3.L;
                                        wx1Var3.B5.d(null, wx1Var3.p6);
                                        wx1Var3.K6();
                                        break;
                                    case 10:
                                        mi7Var3.g0.a(true);
                                        break;
                                    case 11:
                                        fv1 fv1Var4 = (fv1) mi7Var3.g0;
                                        fv1Var4.a(true);
                                        wx1 wx1Var4 = fv1Var4.L;
                                        wx1Var4.c6 = null;
                                        ju1 ju1Var = wx1Var4.e0;
                                        if (ju1Var != null) {
                                            ju1Var.P3 = null;
                                            ju1Var.Q3 = false;
                                        }
                                        uh7 uh7Var6 = wx1Var4.B5;
                                        if (uh7Var6 != null) {
                                            i4 = ((e) wx1Var4).currentAccount;
                                            qh7 qh7Var = wx1Var4.J5;
                                            uh7Var6.e(i4, null, null, qh7Var == wx1Var4.q4 ? null : qh7Var, wx1Var4.H5, wx1Var4.L5);
                                        }
                                        wx1Var4.K6();
                                        break;
                                    case 12:
                                        uh7 uh7Var7 = mi7Var3.g0.d;
                                        if (uh7Var7.o) {
                                            boolean z6 = !uh7Var7.q;
                                            uh7Var7.q = z6;
                                            mi7Var3.K.a(z6, true);
                                            mi7Var3.L.a(uh7Var7.q, true);
                                            if (mi7Var3.r.e.size() > 0 && (message2 = ((qh7) mi7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                                boolean z7 = uh7Var7.q;
                                                messageMedia2.force_small_media = z7;
                                                messageMedia2.force_large_media = !z7;
                                            }
                                            if (mi7Var3.r.f.size() > 0 && (message = ((qh7) mi7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                                boolean z8 = uh7Var7.q;
                                                messageMedia.force_small_media = z8;
                                                messageMedia.force_large_media = !z8;
                                            }
                                            mi7Var3.i();
                                            mi7Var3.b0 = true;
                                            break;
                                        }
                                        break;
                                    default:
                                        uh7 uh7Var8 = mi7Var3.g0.d;
                                        boolean z9 = uh7Var8.r;
                                        uh7Var8.r = !z9;
                                        mi7Var3.I.a(z9, true);
                                        if (mi7Var3.r.e.size() > 0 && (message4 = ((qh7) mi7Var3.r.e.get(0)).k) != null) {
                                            message4.invert_media = uh7Var8.r;
                                        }
                                        if (mi7Var3.r.f.size() > 0 && (message3 = ((qh7) mi7Var3.r.f.get(0)).k) != null) {
                                            message3.invert_media = uh7Var8.r;
                                        }
                                        mi7Var3.i();
                                        mi7Var3.b0 = true;
                                        break;
                                }
                            }
                        });
                        r9.addView(c8Var, eff.o(-1, 48));
                        l8 l8Var = new l8(context3, oi7Var);
                        f8c.i(l8Var, f8c.K(0.06f, d7c.y8), oi7Var);
                        l8Var.setTag(R.id.fit_width_tag, 1);
                        r9.addView(l8Var, eff.o(-1, 8));
                        c8 c8Var2 = new c8(0, si7Var.J, context3, false, true);
                        c8Var2.k(uo6.M0(2131745994, null), R.drawable.menu_quote_specific, null);
                        z2 = true;
                        final boolean z5 = true ? 1 : 0;
                        c8Var2.setOnClickListener(new View.OnClickListener(this) { // from class: zh7
                            public final /* synthetic */ mi7 b;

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
                                mi7 mi7Var3 = this.b;
                                switch (b4) {
                                    case 0:
                                        mi7Var3.g0.d.d = null;
                                        mi7Var3.e.e(false);
                                        mi7Var3.g(false, false);
                                        mi7Var3.s.getSwipeBack().b(true);
                                        break;
                                    case 1:
                                        gi7 gi7Var2 = mi7Var3.e;
                                        si7 si7Var2 = mi7Var3.g0;
                                        if (mi7Var3.a(null) != null) {
                                            if (gi7Var2.v - gi7Var2.u <= cq7.w1(si7Var2.x).r4.c2.f()) {
                                                m5c m5cVar = gi7Var2.W;
                                                qh7 a = mi7Var3.a(m5cVar != null ? ((dg2) m5cVar).getMessageObject() : null);
                                                uh7 uh7Var4 = si7Var2.d;
                                                int i5 = gi7Var2.u;
                                                uh7Var4.e = i5;
                                                int i6 = gi7Var2.v;
                                                uh7Var4.f = i6;
                                                uh7Var4.d = lx1.b(i5, i6, a);
                                                si7Var2.b();
                                                si7Var2.a(true);
                                                break;
                                            } else {
                                                mi7Var3.f();
                                                break;
                                            }
                                        }
                                        break;
                                    case 2:
                                        gi7 gi7Var3 = mi7Var3.e;
                                        si7 si7Var3 = mi7Var3.g0;
                                        uh7 uh7Var5 = si7Var3.d;
                                        int i7 = si7Var3.x;
                                        boolean z52 = si7Var3.b;
                                        if (uh7Var5.d != null && !z52) {
                                            uh7Var5.d = null;
                                            gi7Var3.e(false);
                                            mi7Var3.g(false, true);
                                            mi7Var3.l(true);
                                            break;
                                        } else if (gi7Var3.v - gi7Var3.u <= cq7.w1(i7).r4.c2.f()) {
                                            qh7 a2 = mi7Var3.a(null);
                                            if (a2 != null) {
                                                if (!gi7Var3.w()) {
                                                    uh7Var5.e = 0;
                                                    int min = Math.min(cq7.w1(i7).r4.c2.f(), lx1.d(a2));
                                                    uh7Var5.f = min;
                                                    uh7Var5.d = lx1.b(uh7Var5.e, min, a2);
                                                    View b5 = mi7Var3.b();
                                                    if (b5 instanceof dg2) {
                                                        gi7Var3.Z((dg2) b5, uh7Var5.e, uh7Var5.f);
                                                    }
                                                    if (!z52) {
                                                        mi7Var3.s.getSwipeBack().e(mi7Var3.M);
                                                    }
                                                    mi7Var3.g(true, true);
                                                    break;
                                                } else {
                                                    uh7Var5.e = gi7Var3.u;
                                                    uh7Var5.f = gi7Var3.v;
                                                    m5c m5cVar2 = gi7Var3.W;
                                                    uh7Var5.d = lx1.b(uh7Var5.e, uh7Var5.f, mi7Var3.a(m5cVar2 != null ? ((dg2) m5cVar2).getMessageObject() : null));
                                                    si7Var3.b();
                                                    si7Var3.a(true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            mi7Var3.f();
                                            break;
                                        }
                                        break;
                                    case 3:
                                        mi7Var3.g0.c(false);
                                        break;
                                    case 4:
                                        mi7Var3.g0.c(false);
                                        break;
                                    case 5:
                                        mi7Var3.g0.a(true);
                                        break;
                                    case 6:
                                        si7 si7Var4 = mi7Var3.g0;
                                        if (!si7Var4.b) {
                                            fv1 fv1Var = (fv1) si7Var4;
                                            fv1Var.a(true);
                                            wx1 wx1Var = fv1Var.L;
                                            wx1Var.J5 = null;
                                            wx1Var.H5 = null;
                                            wx1Var.B5.f(null, null, wx1Var.p6, null);
                                            wx1Var.K6();
                                            break;
                                        } else {
                                            fv1 fv1Var2 = (fv1) si7Var4;
                                            fv1Var2.a(true);
                                            wx1 wx1Var2 = fv1Var2.L;
                                            wx1Var2.H5 = null;
                                            wx1Var2.pc(wx1Var2.J5);
                                            break;
                                        }
                                    case 7:
                                        mi7Var3.g0.c(true);
                                        break;
                                    case 8:
                                        mi7Var3.g0.a(true);
                                        break;
                                    case 9:
                                        fv1 fv1Var3 = (fv1) mi7Var3.g0;
                                        fv1Var3.a(true);
                                        wx1 wx1Var3 = fv1Var3.L;
                                        wx1Var3.B5.d(null, wx1Var3.p6);
                                        wx1Var3.K6();
                                        break;
                                    case 10:
                                        mi7Var3.g0.a(true);
                                        break;
                                    case 11:
                                        fv1 fv1Var4 = (fv1) mi7Var3.g0;
                                        fv1Var4.a(true);
                                        wx1 wx1Var4 = fv1Var4.L;
                                        wx1Var4.c6 = null;
                                        ju1 ju1Var = wx1Var4.e0;
                                        if (ju1Var != null) {
                                            ju1Var.P3 = null;
                                            ju1Var.Q3 = false;
                                        }
                                        uh7 uh7Var6 = wx1Var4.B5;
                                        if (uh7Var6 != null) {
                                            i4 = ((e) wx1Var4).currentAccount;
                                            qh7 qh7Var = wx1Var4.J5;
                                            uh7Var6.e(i4, null, null, qh7Var == wx1Var4.q4 ? null : qh7Var, wx1Var4.H5, wx1Var4.L5);
                                        }
                                        wx1Var4.K6();
                                        break;
                                    case 12:
                                        uh7 uh7Var7 = mi7Var3.g0.d;
                                        if (uh7Var7.o) {
                                            boolean z6 = !uh7Var7.q;
                                            uh7Var7.q = z6;
                                            mi7Var3.K.a(z6, true);
                                            mi7Var3.L.a(uh7Var7.q, true);
                                            if (mi7Var3.r.e.size() > 0 && (message2 = ((qh7) mi7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                                boolean z7 = uh7Var7.q;
                                                messageMedia2.force_small_media = z7;
                                                messageMedia2.force_large_media = !z7;
                                            }
                                            if (mi7Var3.r.f.size() > 0 && (message = ((qh7) mi7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                                boolean z8 = uh7Var7.q;
                                                messageMedia.force_small_media = z8;
                                                messageMedia.force_large_media = !z8;
                                            }
                                            mi7Var3.i();
                                            mi7Var3.b0 = true;
                                            break;
                                        }
                                        break;
                                    default:
                                        uh7 uh7Var8 = mi7Var3.g0.d;
                                        boolean z9 = uh7Var8.r;
                                        uh7Var8.r = !z9;
                                        mi7Var3.I.a(z9, true);
                                        if (mi7Var3.r.e.size() > 0 && (message4 = ((qh7) mi7Var3.r.e.get(0)).k) != null) {
                                            message4.invert_media = uh7Var8.r;
                                        }
                                        if (mi7Var3.r.f.size() > 0 && (message3 = ((qh7) mi7Var3.r.f.get(0)).k) != null) {
                                            message3.invert_media = uh7Var8.r;
                                        }
                                        mi7Var3.i();
                                        mi7Var3.b0 = true;
                                        break;
                                }
                            }
                        });
                        r9.addView(c8Var2, eff.o(-1, 48));
                        linearLayout = r9;
                    }
                    this.M = actionBarPopupWindow$ActionBarPopupWindowLayout.b(linearLayout);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().setStickToRight(z2);
                    FrameLayout frameLayout = new FrameLayout(context3);
                    r12 = 0;
                    fi7 fi7Var = new fi7(context, 1, true, false, si7Var.J, (byte) 0);
                    this.w = fi7Var;
                    fi7Var.k(uo6.M0(z3 ? 2131745994 : 2131745209, null), R.drawable.menu_select_quote, null);
                    fi7 fi7Var2 = new fi7(context, 1, true, false, si7Var.J, (byte) 1);
                    context3 = context;
                    this.x = fi7Var2;
                    fi7Var2.k(uo6.M0(2131751995, null), R.drawable.menu_quote_delete, null);
                    int i4 = d7c.C5;
                    k3a W = d7c.W(d7c.u0(i4, oi7Var), 6, 0);
                    b8c M = f8c.M(i4);
                    frameLayout.setBackground(W);
                    f8c.j(frameLayout, W, null, M, oi7Var);
                    final byte b4 = 2;
                    frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: zh7
                        public final /* synthetic */ mi7 b;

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
                            mi7 mi7Var3 = this.b;
                            switch (b42) {
                                case 0:
                                    mi7Var3.g0.d.d = null;
                                    mi7Var3.e.e(false);
                                    mi7Var3.g(false, false);
                                    mi7Var3.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    gi7 gi7Var2 = mi7Var3.e;
                                    si7 si7Var2 = mi7Var3.g0;
                                    if (mi7Var3.a(null) != null) {
                                        if (gi7Var2.v - gi7Var2.u <= cq7.w1(si7Var2.x).r4.c2.f()) {
                                            m5c m5cVar = gi7Var2.W;
                                            qh7 a = mi7Var3.a(m5cVar != null ? ((dg2) m5cVar).getMessageObject() : null);
                                            uh7 uh7Var4 = si7Var2.d;
                                            int i5 = gi7Var2.u;
                                            uh7Var4.e = i5;
                                            int i6 = gi7Var2.v;
                                            uh7Var4.f = i6;
                                            uh7Var4.d = lx1.b(i5, i6, a);
                                            si7Var2.b();
                                            si7Var2.a(true);
                                            break;
                                        } else {
                                            mi7Var3.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    gi7 gi7Var3 = mi7Var3.e;
                                    si7 si7Var3 = mi7Var3.g0;
                                    uh7 uh7Var5 = si7Var3.d;
                                    int i7 = si7Var3.x;
                                    boolean z52 = si7Var3.b;
                                    if (uh7Var5.d != null && !z52) {
                                        uh7Var5.d = null;
                                        gi7Var3.e(false);
                                        mi7Var3.g(false, true);
                                        mi7Var3.l(true);
                                        break;
                                    } else if (gi7Var3.v - gi7Var3.u <= cq7.w1(i7).r4.c2.f()) {
                                        qh7 a2 = mi7Var3.a(null);
                                        if (a2 != null) {
                                            if (!gi7Var3.w()) {
                                                uh7Var5.e = 0;
                                                int min = Math.min(cq7.w1(i7).r4.c2.f(), lx1.d(a2));
                                                uh7Var5.f = min;
                                                uh7Var5.d = lx1.b(uh7Var5.e, min, a2);
                                                View b5 = mi7Var3.b();
                                                if (b5 instanceof dg2) {
                                                    gi7Var3.Z((dg2) b5, uh7Var5.e, uh7Var5.f);
                                                }
                                                if (!z52) {
                                                    mi7Var3.s.getSwipeBack().e(mi7Var3.M);
                                                }
                                                mi7Var3.g(true, true);
                                                break;
                                            } else {
                                                uh7Var5.e = gi7Var3.u;
                                                uh7Var5.f = gi7Var3.v;
                                                m5c m5cVar2 = gi7Var3.W;
                                                uh7Var5.d = lx1.b(uh7Var5.e, uh7Var5.f, mi7Var3.a(m5cVar2 != null ? ((dg2) m5cVar2).getMessageObject() : null));
                                                si7Var3.b();
                                                si7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        mi7Var3.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    mi7Var3.g0.c(false);
                                    break;
                                case 4:
                                    mi7Var3.g0.c(false);
                                    break;
                                case 5:
                                    mi7Var3.g0.a(true);
                                    break;
                                case 6:
                                    si7 si7Var4 = mi7Var3.g0;
                                    if (!si7Var4.b) {
                                        fv1 fv1Var = (fv1) si7Var4;
                                        fv1Var.a(true);
                                        wx1 wx1Var = fv1Var.L;
                                        wx1Var.J5 = null;
                                        wx1Var.H5 = null;
                                        wx1Var.B5.f(null, null, wx1Var.p6, null);
                                        wx1Var.K6();
                                        break;
                                    } else {
                                        fv1 fv1Var2 = (fv1) si7Var4;
                                        fv1Var2.a(true);
                                        wx1 wx1Var2 = fv1Var2.L;
                                        wx1Var2.H5 = null;
                                        wx1Var2.pc(wx1Var2.J5);
                                        break;
                                    }
                                case 7:
                                    mi7Var3.g0.c(true);
                                    break;
                                case 8:
                                    mi7Var3.g0.a(true);
                                    break;
                                case 9:
                                    fv1 fv1Var3 = (fv1) mi7Var3.g0;
                                    fv1Var3.a(true);
                                    wx1 wx1Var3 = fv1Var3.L;
                                    wx1Var3.B5.d(null, wx1Var3.p6);
                                    wx1Var3.K6();
                                    break;
                                case 10:
                                    mi7Var3.g0.a(true);
                                    break;
                                case 11:
                                    fv1 fv1Var4 = (fv1) mi7Var3.g0;
                                    fv1Var4.a(true);
                                    wx1 wx1Var4 = fv1Var4.L;
                                    wx1Var4.c6 = null;
                                    ju1 ju1Var = wx1Var4.e0;
                                    if (ju1Var != null) {
                                        ju1Var.P3 = null;
                                        ju1Var.Q3 = false;
                                    }
                                    uh7 uh7Var6 = wx1Var4.B5;
                                    if (uh7Var6 != null) {
                                        i42 = ((e) wx1Var4).currentAccount;
                                        qh7 qh7Var = wx1Var4.J5;
                                        uh7Var6.e(i42, null, null, qh7Var == wx1Var4.q4 ? null : qh7Var, wx1Var4.H5, wx1Var4.L5);
                                    }
                                    wx1Var4.K6();
                                    break;
                                case 12:
                                    uh7 uh7Var7 = mi7Var3.g0.d;
                                    if (uh7Var7.o) {
                                        boolean z6 = !uh7Var7.q;
                                        uh7Var7.q = z6;
                                        mi7Var3.K.a(z6, true);
                                        mi7Var3.L.a(uh7Var7.q, true);
                                        if (mi7Var3.r.e.size() > 0 && (message2 = ((qh7) mi7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z7 = uh7Var7.q;
                                            messageMedia2.force_small_media = z7;
                                            messageMedia2.force_large_media = !z7;
                                        }
                                        if (mi7Var3.r.f.size() > 0 && (message = ((qh7) mi7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z8 = uh7Var7.q;
                                            messageMedia.force_small_media = z8;
                                            messageMedia.force_large_media = !z8;
                                        }
                                        mi7Var3.i();
                                        mi7Var3.b0 = true;
                                        break;
                                    }
                                    break;
                                default:
                                    uh7 uh7Var8 = mi7Var3.g0.d;
                                    boolean z9 = uh7Var8.r;
                                    uh7Var8.r = !z9;
                                    mi7Var3.I.a(z9, true);
                                    if (mi7Var3.r.e.size() > 0 && (message4 = ((qh7) mi7Var3.r.e.get(0)).k) != null) {
                                        message4.invert_media = uh7Var8.r;
                                    }
                                    if (mi7Var3.r.f.size() > 0 && (message3 = ((qh7) mi7Var3.r.f.get(0)).k) != null) {
                                        message3.invert_media = uh7Var8.r;
                                    }
                                    mi7Var3.i();
                                    mi7Var3.b0 = true;
                                    break;
                            }
                        }
                    });
                    frameLayout.addView(fi7Var, eff.c(48.0f, -1));
                    frameLayout.addView(fi7Var2, eff.c(48.0f, -1));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout, eff.o(-1, 48));
                    uh7Var = uh7Var2;
                }
                if (!uh7Var.t && !z4 && !uh7Var.u) {
                    ?? frameLayout2 = new FrameLayout(context3);
                    ?? c8Var3 = new c8(1, si7Var.J, context3, false, false);
                    this.y = c8Var3;
                    c8Var3.k(uo6.M0(2131745815, r12), R.drawable.msg_forward_replace, r12);
                    final byte b5 = 3;
                    c8Var3.setOnClickListener(new View.OnClickListener(this) { // from class: zh7
                        public final /* synthetic */ mi7 b;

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
                            mi7 mi7Var3 = this.b;
                            switch (b42) {
                                case 0:
                                    mi7Var3.g0.d.d = null;
                                    mi7Var3.e.e(false);
                                    mi7Var3.g(false, false);
                                    mi7Var3.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    gi7 gi7Var2 = mi7Var3.e;
                                    si7 si7Var2 = mi7Var3.g0;
                                    if (mi7Var3.a(null) != null) {
                                        if (gi7Var2.v - gi7Var2.u <= cq7.w1(si7Var2.x).r4.c2.f()) {
                                            m5c m5cVar = gi7Var2.W;
                                            qh7 a = mi7Var3.a(m5cVar != null ? ((dg2) m5cVar).getMessageObject() : null);
                                            uh7 uh7Var4 = si7Var2.d;
                                            int i5 = gi7Var2.u;
                                            uh7Var4.e = i5;
                                            int i6 = gi7Var2.v;
                                            uh7Var4.f = i6;
                                            uh7Var4.d = lx1.b(i5, i6, a);
                                            si7Var2.b();
                                            si7Var2.a(true);
                                            break;
                                        } else {
                                            mi7Var3.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    gi7 gi7Var3 = mi7Var3.e;
                                    si7 si7Var3 = mi7Var3.g0;
                                    uh7 uh7Var5 = si7Var3.d;
                                    int i7 = si7Var3.x;
                                    boolean z52 = si7Var3.b;
                                    if (uh7Var5.d != null && !z52) {
                                        uh7Var5.d = null;
                                        gi7Var3.e(false);
                                        mi7Var3.g(false, true);
                                        mi7Var3.l(true);
                                        break;
                                    } else if (gi7Var3.v - gi7Var3.u <= cq7.w1(i7).r4.c2.f()) {
                                        qh7 a2 = mi7Var3.a(null);
                                        if (a2 != null) {
                                            if (!gi7Var3.w()) {
                                                uh7Var5.e = 0;
                                                int min = Math.min(cq7.w1(i7).r4.c2.f(), lx1.d(a2));
                                                uh7Var5.f = min;
                                                uh7Var5.d = lx1.b(uh7Var5.e, min, a2);
                                                View b52 = mi7Var3.b();
                                                if (b52 instanceof dg2) {
                                                    gi7Var3.Z((dg2) b52, uh7Var5.e, uh7Var5.f);
                                                }
                                                if (!z52) {
                                                    mi7Var3.s.getSwipeBack().e(mi7Var3.M);
                                                }
                                                mi7Var3.g(true, true);
                                                break;
                                            } else {
                                                uh7Var5.e = gi7Var3.u;
                                                uh7Var5.f = gi7Var3.v;
                                                m5c m5cVar2 = gi7Var3.W;
                                                uh7Var5.d = lx1.b(uh7Var5.e, uh7Var5.f, mi7Var3.a(m5cVar2 != null ? ((dg2) m5cVar2).getMessageObject() : null));
                                                si7Var3.b();
                                                si7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        mi7Var3.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    mi7Var3.g0.c(false);
                                    break;
                                case 4:
                                    mi7Var3.g0.c(false);
                                    break;
                                case 5:
                                    mi7Var3.g0.a(true);
                                    break;
                                case 6:
                                    si7 si7Var4 = mi7Var3.g0;
                                    if (!si7Var4.b) {
                                        fv1 fv1Var = (fv1) si7Var4;
                                        fv1Var.a(true);
                                        wx1 wx1Var = fv1Var.L;
                                        wx1Var.J5 = null;
                                        wx1Var.H5 = null;
                                        wx1Var.B5.f(null, null, wx1Var.p6, null);
                                        wx1Var.K6();
                                        break;
                                    } else {
                                        fv1 fv1Var2 = (fv1) si7Var4;
                                        fv1Var2.a(true);
                                        wx1 wx1Var2 = fv1Var2.L;
                                        wx1Var2.H5 = null;
                                        wx1Var2.pc(wx1Var2.J5);
                                        break;
                                    }
                                case 7:
                                    mi7Var3.g0.c(true);
                                    break;
                                case 8:
                                    mi7Var3.g0.a(true);
                                    break;
                                case 9:
                                    fv1 fv1Var3 = (fv1) mi7Var3.g0;
                                    fv1Var3.a(true);
                                    wx1 wx1Var3 = fv1Var3.L;
                                    wx1Var3.B5.d(null, wx1Var3.p6);
                                    wx1Var3.K6();
                                    break;
                                case 10:
                                    mi7Var3.g0.a(true);
                                    break;
                                case 11:
                                    fv1 fv1Var4 = (fv1) mi7Var3.g0;
                                    fv1Var4.a(true);
                                    wx1 wx1Var4 = fv1Var4.L;
                                    wx1Var4.c6 = null;
                                    ju1 ju1Var = wx1Var4.e0;
                                    if (ju1Var != null) {
                                        ju1Var.P3 = null;
                                        ju1Var.Q3 = false;
                                    }
                                    uh7 uh7Var6 = wx1Var4.B5;
                                    if (uh7Var6 != null) {
                                        i42 = ((e) wx1Var4).currentAccount;
                                        qh7 qh7Var = wx1Var4.J5;
                                        uh7Var6.e(i42, null, null, qh7Var == wx1Var4.q4 ? null : qh7Var, wx1Var4.H5, wx1Var4.L5);
                                    }
                                    wx1Var4.K6();
                                    break;
                                case 12:
                                    uh7 uh7Var7 = mi7Var3.g0.d;
                                    if (uh7Var7.o) {
                                        boolean z6 = !uh7Var7.q;
                                        uh7Var7.q = z6;
                                        mi7Var3.K.a(z6, true);
                                        mi7Var3.L.a(uh7Var7.q, true);
                                        if (mi7Var3.r.e.size() > 0 && (message2 = ((qh7) mi7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z7 = uh7Var7.q;
                                            messageMedia2.force_small_media = z7;
                                            messageMedia2.force_large_media = !z7;
                                        }
                                        if (mi7Var3.r.f.size() > 0 && (message = ((qh7) mi7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z8 = uh7Var7.q;
                                            messageMedia.force_small_media = z8;
                                            messageMedia.force_large_media = !z8;
                                        }
                                        mi7Var3.i();
                                        mi7Var3.b0 = true;
                                        break;
                                    }
                                    break;
                                default:
                                    uh7 uh7Var8 = mi7Var3.g0.d;
                                    boolean z9 = uh7Var8.r;
                                    uh7Var8.r = !z9;
                                    mi7Var3.I.a(z9, true);
                                    if (mi7Var3.r.e.size() > 0 && (message4 = ((qh7) mi7Var3.r.e.get(0)).k) != null) {
                                        message4.invert_media = uh7Var8.r;
                                    }
                                    if (mi7Var3.r.f.size() > 0 && (message3 = ((qh7) mi7Var3.r.f.get(0)).k) != null) {
                                        message3.invert_media = uh7Var8.r;
                                    }
                                    mi7Var3.i();
                                    mi7Var3.b0 = true;
                                    break;
                            }
                        }
                    });
                    context3 = context;
                    ?? c8Var4 = new c8(1, si7Var.J, context3, false, false);
                    this.H = c8Var4;
                    c8Var4.k(uo6.M0(2131745992, r12), R.drawable.msg_forward_replace, r12);
                    final byte b6 = 4;
                    c8Var4.setOnClickListener(new View.OnClickListener(this) { // from class: zh7
                        public final /* synthetic */ mi7 b;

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
                            mi7 mi7Var3 = this.b;
                            switch (b42) {
                                case 0:
                                    mi7Var3.g0.d.d = null;
                                    mi7Var3.e.e(false);
                                    mi7Var3.g(false, false);
                                    mi7Var3.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    gi7 gi7Var2 = mi7Var3.e;
                                    si7 si7Var2 = mi7Var3.g0;
                                    if (mi7Var3.a(null) != null) {
                                        if (gi7Var2.v - gi7Var2.u <= cq7.w1(si7Var2.x).r4.c2.f()) {
                                            m5c m5cVar = gi7Var2.W;
                                            qh7 a = mi7Var3.a(m5cVar != null ? ((dg2) m5cVar).getMessageObject() : null);
                                            uh7 uh7Var4 = si7Var2.d;
                                            int i5 = gi7Var2.u;
                                            uh7Var4.e = i5;
                                            int i6 = gi7Var2.v;
                                            uh7Var4.f = i6;
                                            uh7Var4.d = lx1.b(i5, i6, a);
                                            si7Var2.b();
                                            si7Var2.a(true);
                                            break;
                                        } else {
                                            mi7Var3.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    gi7 gi7Var3 = mi7Var3.e;
                                    si7 si7Var3 = mi7Var3.g0;
                                    uh7 uh7Var5 = si7Var3.d;
                                    int i7 = si7Var3.x;
                                    boolean z52 = si7Var3.b;
                                    if (uh7Var5.d != null && !z52) {
                                        uh7Var5.d = null;
                                        gi7Var3.e(false);
                                        mi7Var3.g(false, true);
                                        mi7Var3.l(true);
                                        break;
                                    } else if (gi7Var3.v - gi7Var3.u <= cq7.w1(i7).r4.c2.f()) {
                                        qh7 a2 = mi7Var3.a(null);
                                        if (a2 != null) {
                                            if (!gi7Var3.w()) {
                                                uh7Var5.e = 0;
                                                int min = Math.min(cq7.w1(i7).r4.c2.f(), lx1.d(a2));
                                                uh7Var5.f = min;
                                                uh7Var5.d = lx1.b(uh7Var5.e, min, a2);
                                                View b52 = mi7Var3.b();
                                                if (b52 instanceof dg2) {
                                                    gi7Var3.Z((dg2) b52, uh7Var5.e, uh7Var5.f);
                                                }
                                                if (!z52) {
                                                    mi7Var3.s.getSwipeBack().e(mi7Var3.M);
                                                }
                                                mi7Var3.g(true, true);
                                                break;
                                            } else {
                                                uh7Var5.e = gi7Var3.u;
                                                uh7Var5.f = gi7Var3.v;
                                                m5c m5cVar2 = gi7Var3.W;
                                                uh7Var5.d = lx1.b(uh7Var5.e, uh7Var5.f, mi7Var3.a(m5cVar2 != null ? ((dg2) m5cVar2).getMessageObject() : null));
                                                si7Var3.b();
                                                si7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        mi7Var3.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    mi7Var3.g0.c(false);
                                    break;
                                case 4:
                                    mi7Var3.g0.c(false);
                                    break;
                                case 5:
                                    mi7Var3.g0.a(true);
                                    break;
                                case 6:
                                    si7 si7Var4 = mi7Var3.g0;
                                    if (!si7Var4.b) {
                                        fv1 fv1Var = (fv1) si7Var4;
                                        fv1Var.a(true);
                                        wx1 wx1Var = fv1Var.L;
                                        wx1Var.J5 = null;
                                        wx1Var.H5 = null;
                                        wx1Var.B5.f(null, null, wx1Var.p6, null);
                                        wx1Var.K6();
                                        break;
                                    } else {
                                        fv1 fv1Var2 = (fv1) si7Var4;
                                        fv1Var2.a(true);
                                        wx1 wx1Var2 = fv1Var2.L;
                                        wx1Var2.H5 = null;
                                        wx1Var2.pc(wx1Var2.J5);
                                        break;
                                    }
                                case 7:
                                    mi7Var3.g0.c(true);
                                    break;
                                case 8:
                                    mi7Var3.g0.a(true);
                                    break;
                                case 9:
                                    fv1 fv1Var3 = (fv1) mi7Var3.g0;
                                    fv1Var3.a(true);
                                    wx1 wx1Var3 = fv1Var3.L;
                                    wx1Var3.B5.d(null, wx1Var3.p6);
                                    wx1Var3.K6();
                                    break;
                                case 10:
                                    mi7Var3.g0.a(true);
                                    break;
                                case 11:
                                    fv1 fv1Var4 = (fv1) mi7Var3.g0;
                                    fv1Var4.a(true);
                                    wx1 wx1Var4 = fv1Var4.L;
                                    wx1Var4.c6 = null;
                                    ju1 ju1Var = wx1Var4.e0;
                                    if (ju1Var != null) {
                                        ju1Var.P3 = null;
                                        ju1Var.Q3 = false;
                                    }
                                    uh7 uh7Var6 = wx1Var4.B5;
                                    if (uh7Var6 != null) {
                                        i42 = ((e) wx1Var4).currentAccount;
                                        qh7 qh7Var = wx1Var4.J5;
                                        uh7Var6.e(i42, null, null, qh7Var == wx1Var4.q4 ? null : qh7Var, wx1Var4.H5, wx1Var4.L5);
                                    }
                                    wx1Var4.K6();
                                    break;
                                case 12:
                                    uh7 uh7Var7 = mi7Var3.g0.d;
                                    if (uh7Var7.o) {
                                        boolean z6 = !uh7Var7.q;
                                        uh7Var7.q = z6;
                                        mi7Var3.K.a(z6, true);
                                        mi7Var3.L.a(uh7Var7.q, true);
                                        if (mi7Var3.r.e.size() > 0 && (message2 = ((qh7) mi7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z7 = uh7Var7.q;
                                            messageMedia2.force_small_media = z7;
                                            messageMedia2.force_large_media = !z7;
                                        }
                                        if (mi7Var3.r.f.size() > 0 && (message = ((qh7) mi7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z8 = uh7Var7.q;
                                            messageMedia.force_small_media = z8;
                                            messageMedia.force_large_media = !z8;
                                        }
                                        mi7Var3.i();
                                        mi7Var3.b0 = true;
                                        break;
                                    }
                                    break;
                                default:
                                    uh7 uh7Var8 = mi7Var3.g0.d;
                                    boolean z9 = uh7Var8.r;
                                    uh7Var8.r = !z9;
                                    mi7Var3.I.a(z9, true);
                                    if (mi7Var3.r.e.size() > 0 && (message4 = ((qh7) mi7Var3.r.e.get(0)).k) != null) {
                                        message4.invert_media = uh7Var8.r;
                                    }
                                    if (mi7Var3.r.f.size() > 0 && (message3 = ((qh7) mi7Var3.r.f.get(0)).k) != null) {
                                        message3.invert_media = uh7Var8.r;
                                    }
                                    mi7Var3.i();
                                    mi7Var3.b0 = true;
                                    break;
                            }
                        }
                    });
                    frameLayout2.addView(c8Var4, eff.c(48.0f, -1));
                    frameLayout2.addView(c8Var3, eff.c(48.0f, -1));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout2, eff.o(-1, 48));
                }
                if (!z4 && !uh7Var.u) {
                    l8 l8Var2 = new l8(context3, oi7Var);
                    f8c.i(l8Var2, f8c.K(0.06f, d7c.y8), oi7Var);
                    l8Var2.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var2, eff.o(-1, 8));
                }
                g(uh7Var.d != null, false);
                ?? c8Var5 = new c8(1, si7Var.J, context3, false, false);
                c8Var5.k(uo6.M0(2131754171, r12), R.drawable.msg_select, r12);
                final byte b7 = 5;
                c8Var5.setOnClickListener(new View.OnClickListener(this) { // from class: zh7
                    public final /* synthetic */ mi7 b;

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
                        mi7 mi7Var3 = this.b;
                        switch (b42) {
                            case 0:
                                mi7Var3.g0.d.d = null;
                                mi7Var3.e.e(false);
                                mi7Var3.g(false, false);
                                mi7Var3.s.getSwipeBack().b(true);
                                break;
                            case 1:
                                gi7 gi7Var2 = mi7Var3.e;
                                si7 si7Var2 = mi7Var3.g0;
                                if (mi7Var3.a(null) != null) {
                                    if (gi7Var2.v - gi7Var2.u <= cq7.w1(si7Var2.x).r4.c2.f()) {
                                        m5c m5cVar = gi7Var2.W;
                                        qh7 a = mi7Var3.a(m5cVar != null ? ((dg2) m5cVar).getMessageObject() : null);
                                        uh7 uh7Var4 = si7Var2.d;
                                        int i5 = gi7Var2.u;
                                        uh7Var4.e = i5;
                                        int i6 = gi7Var2.v;
                                        uh7Var4.f = i6;
                                        uh7Var4.d = lx1.b(i5, i6, a);
                                        si7Var2.b();
                                        si7Var2.a(true);
                                        break;
                                    } else {
                                        mi7Var3.f();
                                        break;
                                    }
                                }
                                break;
                            case 2:
                                gi7 gi7Var3 = mi7Var3.e;
                                si7 si7Var3 = mi7Var3.g0;
                                uh7 uh7Var5 = si7Var3.d;
                                int i7 = si7Var3.x;
                                boolean z52 = si7Var3.b;
                                if (uh7Var5.d != null && !z52) {
                                    uh7Var5.d = null;
                                    gi7Var3.e(false);
                                    mi7Var3.g(false, true);
                                    mi7Var3.l(true);
                                    break;
                                } else if (gi7Var3.v - gi7Var3.u <= cq7.w1(i7).r4.c2.f()) {
                                    qh7 a2 = mi7Var3.a(null);
                                    if (a2 != null) {
                                        if (!gi7Var3.w()) {
                                            uh7Var5.e = 0;
                                            int min = Math.min(cq7.w1(i7).r4.c2.f(), lx1.d(a2));
                                            uh7Var5.f = min;
                                            uh7Var5.d = lx1.b(uh7Var5.e, min, a2);
                                            View b52 = mi7Var3.b();
                                            if (b52 instanceof dg2) {
                                                gi7Var3.Z((dg2) b52, uh7Var5.e, uh7Var5.f);
                                            }
                                            if (!z52) {
                                                mi7Var3.s.getSwipeBack().e(mi7Var3.M);
                                            }
                                            mi7Var3.g(true, true);
                                            break;
                                        } else {
                                            uh7Var5.e = gi7Var3.u;
                                            uh7Var5.f = gi7Var3.v;
                                            m5c m5cVar2 = gi7Var3.W;
                                            uh7Var5.d = lx1.b(uh7Var5.e, uh7Var5.f, mi7Var3.a(m5cVar2 != null ? ((dg2) m5cVar2).getMessageObject() : null));
                                            si7Var3.b();
                                            si7Var3.a(true);
                                            break;
                                        }
                                    }
                                } else {
                                    mi7Var3.f();
                                    break;
                                }
                                break;
                            case 3:
                                mi7Var3.g0.c(false);
                                break;
                            case 4:
                                mi7Var3.g0.c(false);
                                break;
                            case 5:
                                mi7Var3.g0.a(true);
                                break;
                            case 6:
                                si7 si7Var4 = mi7Var3.g0;
                                if (!si7Var4.b) {
                                    fv1 fv1Var = (fv1) si7Var4;
                                    fv1Var.a(true);
                                    wx1 wx1Var = fv1Var.L;
                                    wx1Var.J5 = null;
                                    wx1Var.H5 = null;
                                    wx1Var.B5.f(null, null, wx1Var.p6, null);
                                    wx1Var.K6();
                                    break;
                                } else {
                                    fv1 fv1Var2 = (fv1) si7Var4;
                                    fv1Var2.a(true);
                                    wx1 wx1Var2 = fv1Var2.L;
                                    wx1Var2.H5 = null;
                                    wx1Var2.pc(wx1Var2.J5);
                                    break;
                                }
                            case 7:
                                mi7Var3.g0.c(true);
                                break;
                            case 8:
                                mi7Var3.g0.a(true);
                                break;
                            case 9:
                                fv1 fv1Var3 = (fv1) mi7Var3.g0;
                                fv1Var3.a(true);
                                wx1 wx1Var3 = fv1Var3.L;
                                wx1Var3.B5.d(null, wx1Var3.p6);
                                wx1Var3.K6();
                                break;
                            case 10:
                                mi7Var3.g0.a(true);
                                break;
                            case 11:
                                fv1 fv1Var4 = (fv1) mi7Var3.g0;
                                fv1Var4.a(true);
                                wx1 wx1Var4 = fv1Var4.L;
                                wx1Var4.c6 = null;
                                ju1 ju1Var = wx1Var4.e0;
                                if (ju1Var != null) {
                                    ju1Var.P3 = null;
                                    ju1Var.Q3 = false;
                                }
                                uh7 uh7Var6 = wx1Var4.B5;
                                if (uh7Var6 != null) {
                                    i42 = ((e) wx1Var4).currentAccount;
                                    qh7 qh7Var = wx1Var4.J5;
                                    uh7Var6.e(i42, null, null, qh7Var == wx1Var4.q4 ? null : qh7Var, wx1Var4.H5, wx1Var4.L5);
                                }
                                wx1Var4.K6();
                                break;
                            case 12:
                                uh7 uh7Var7 = mi7Var3.g0.d;
                                if (uh7Var7.o) {
                                    boolean z6 = !uh7Var7.q;
                                    uh7Var7.q = z6;
                                    mi7Var3.K.a(z6, true);
                                    mi7Var3.L.a(uh7Var7.q, true);
                                    if (mi7Var3.r.e.size() > 0 && (message2 = ((qh7) mi7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                        boolean z7 = uh7Var7.q;
                                        messageMedia2.force_small_media = z7;
                                        messageMedia2.force_large_media = !z7;
                                    }
                                    if (mi7Var3.r.f.size() > 0 && (message = ((qh7) mi7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                        boolean z8 = uh7Var7.q;
                                        messageMedia.force_small_media = z8;
                                        messageMedia.force_large_media = !z8;
                                    }
                                    mi7Var3.i();
                                    mi7Var3.b0 = true;
                                    break;
                                }
                                break;
                            default:
                                uh7 uh7Var8 = mi7Var3.g0.d;
                                boolean z9 = uh7Var8.r;
                                uh7Var8.r = !z9;
                                mi7Var3.I.a(z9, true);
                                if (mi7Var3.r.e.size() > 0 && (message4 = ((qh7) mi7Var3.r.e.get(0)).k) != null) {
                                    message4.invert_media = uh7Var8.r;
                                }
                                if (mi7Var3.r.f.size() > 0 && (message3 = ((qh7) mi7Var3.r.f.get(0)).k) != null) {
                                    message3.invert_media = uh7Var8.r;
                                }
                                mi7Var3.i();
                                mi7Var3.b0 = true;
                                break;
                        }
                    }
                });
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var5, eff.o(-1, 48));
                ?? c8Var6 = new c8(1, si7Var.J, context, false, true);
                c8Var6.k(uo6.M0(z3 ? 2131751283 : 2131751282, r12), R.drawable.msg_delete, r12);
                int i5 = d7c.k7;
                int i6 = d7c.j7;
                c8Var6.c(i5, i6);
                c8Var6.i(0.12f, i6);
                final byte b8 = 6;
                c8Var6.setOnClickListener(new View.OnClickListener(this) { // from class: zh7
                    public final /* synthetic */ mi7 b;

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
                        mi7 mi7Var3 = this.b;
                        switch (b42) {
                            case 0:
                                mi7Var3.g0.d.d = null;
                                mi7Var3.e.e(false);
                                mi7Var3.g(false, false);
                                mi7Var3.s.getSwipeBack().b(true);
                                break;
                            case 1:
                                gi7 gi7Var2 = mi7Var3.e;
                                si7 si7Var2 = mi7Var3.g0;
                                if (mi7Var3.a(null) != null) {
                                    if (gi7Var2.v - gi7Var2.u <= cq7.w1(si7Var2.x).r4.c2.f()) {
                                        m5c m5cVar = gi7Var2.W;
                                        qh7 a = mi7Var3.a(m5cVar != null ? ((dg2) m5cVar).getMessageObject() : null);
                                        uh7 uh7Var4 = si7Var2.d;
                                        int i52 = gi7Var2.u;
                                        uh7Var4.e = i52;
                                        int i62 = gi7Var2.v;
                                        uh7Var4.f = i62;
                                        uh7Var4.d = lx1.b(i52, i62, a);
                                        si7Var2.b();
                                        si7Var2.a(true);
                                        break;
                                    } else {
                                        mi7Var3.f();
                                        break;
                                    }
                                }
                                break;
                            case 2:
                                gi7 gi7Var3 = mi7Var3.e;
                                si7 si7Var3 = mi7Var3.g0;
                                uh7 uh7Var5 = si7Var3.d;
                                int i7 = si7Var3.x;
                                boolean z52 = si7Var3.b;
                                if (uh7Var5.d != null && !z52) {
                                    uh7Var5.d = null;
                                    gi7Var3.e(false);
                                    mi7Var3.g(false, true);
                                    mi7Var3.l(true);
                                    break;
                                } else if (gi7Var3.v - gi7Var3.u <= cq7.w1(i7).r4.c2.f()) {
                                    qh7 a2 = mi7Var3.a(null);
                                    if (a2 != null) {
                                        if (!gi7Var3.w()) {
                                            uh7Var5.e = 0;
                                            int min = Math.min(cq7.w1(i7).r4.c2.f(), lx1.d(a2));
                                            uh7Var5.f = min;
                                            uh7Var5.d = lx1.b(uh7Var5.e, min, a2);
                                            View b52 = mi7Var3.b();
                                            if (b52 instanceof dg2) {
                                                gi7Var3.Z((dg2) b52, uh7Var5.e, uh7Var5.f);
                                            }
                                            if (!z52) {
                                                mi7Var3.s.getSwipeBack().e(mi7Var3.M);
                                            }
                                            mi7Var3.g(true, true);
                                            break;
                                        } else {
                                            uh7Var5.e = gi7Var3.u;
                                            uh7Var5.f = gi7Var3.v;
                                            m5c m5cVar2 = gi7Var3.W;
                                            uh7Var5.d = lx1.b(uh7Var5.e, uh7Var5.f, mi7Var3.a(m5cVar2 != null ? ((dg2) m5cVar2).getMessageObject() : null));
                                            si7Var3.b();
                                            si7Var3.a(true);
                                            break;
                                        }
                                    }
                                } else {
                                    mi7Var3.f();
                                    break;
                                }
                                break;
                            case 3:
                                mi7Var3.g0.c(false);
                                break;
                            case 4:
                                mi7Var3.g0.c(false);
                                break;
                            case 5:
                                mi7Var3.g0.a(true);
                                break;
                            case 6:
                                si7 si7Var4 = mi7Var3.g0;
                                if (!si7Var4.b) {
                                    fv1 fv1Var = (fv1) si7Var4;
                                    fv1Var.a(true);
                                    wx1 wx1Var = fv1Var.L;
                                    wx1Var.J5 = null;
                                    wx1Var.H5 = null;
                                    wx1Var.B5.f(null, null, wx1Var.p6, null);
                                    wx1Var.K6();
                                    break;
                                } else {
                                    fv1 fv1Var2 = (fv1) si7Var4;
                                    fv1Var2.a(true);
                                    wx1 wx1Var2 = fv1Var2.L;
                                    wx1Var2.H5 = null;
                                    wx1Var2.pc(wx1Var2.J5);
                                    break;
                                }
                            case 7:
                                mi7Var3.g0.c(true);
                                break;
                            case 8:
                                mi7Var3.g0.a(true);
                                break;
                            case 9:
                                fv1 fv1Var3 = (fv1) mi7Var3.g0;
                                fv1Var3.a(true);
                                wx1 wx1Var3 = fv1Var3.L;
                                wx1Var3.B5.d(null, wx1Var3.p6);
                                wx1Var3.K6();
                                break;
                            case 10:
                                mi7Var3.g0.a(true);
                                break;
                            case 11:
                                fv1 fv1Var4 = (fv1) mi7Var3.g0;
                                fv1Var4.a(true);
                                wx1 wx1Var4 = fv1Var4.L;
                                wx1Var4.c6 = null;
                                ju1 ju1Var = wx1Var4.e0;
                                if (ju1Var != null) {
                                    ju1Var.P3 = null;
                                    ju1Var.Q3 = false;
                                }
                                uh7 uh7Var6 = wx1Var4.B5;
                                if (uh7Var6 != null) {
                                    i42 = ((e) wx1Var4).currentAccount;
                                    qh7 qh7Var = wx1Var4.J5;
                                    uh7Var6.e(i42, null, null, qh7Var == wx1Var4.q4 ? null : qh7Var, wx1Var4.H5, wx1Var4.L5);
                                }
                                wx1Var4.K6();
                                break;
                            case 12:
                                uh7 uh7Var7 = mi7Var3.g0.d;
                                if (uh7Var7.o) {
                                    boolean z6 = !uh7Var7.q;
                                    uh7Var7.q = z6;
                                    mi7Var3.K.a(z6, true);
                                    mi7Var3.L.a(uh7Var7.q, true);
                                    if (mi7Var3.r.e.size() > 0 && (message2 = ((qh7) mi7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                        boolean z7 = uh7Var7.q;
                                        messageMedia2.force_small_media = z7;
                                        messageMedia2.force_large_media = !z7;
                                    }
                                    if (mi7Var3.r.f.size() > 0 && (message = ((qh7) mi7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                        boolean z8 = uh7Var7.q;
                                        messageMedia.force_small_media = z8;
                                        messageMedia.force_large_media = !z8;
                                    }
                                    mi7Var3.i();
                                    mi7Var3.b0 = true;
                                    break;
                                }
                                break;
                            default:
                                uh7 uh7Var8 = mi7Var3.g0.d;
                                boolean z9 = uh7Var8.r;
                                uh7Var8.r = !z9;
                                mi7Var3.I.a(z9, true);
                                if (mi7Var3.r.e.size() > 0 && (message4 = ((qh7) mi7Var3.r.e.get(0)).k) != null) {
                                    message4.invert_media = uh7Var8.r;
                                }
                                if (mi7Var3.r.f.size() > 0 && (message3 = ((qh7) mi7Var3.r.f.get(0)).k) != null) {
                                    message3.invert_media = uh7Var8.r;
                                }
                                mi7Var3.i();
                                mi7Var3.b0 = true;
                                break;
                        }
                    }
                });
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var6, eff.o(-1, 48));
                context2 = context;
                mi7Var2 = this;
                viewOutlineProvider = r12;
                i2 = mi7Var2.a;
                if (i2 == 1) {
                    mi7Var2.r = uh7Var.b;
                } else if (i2 == 0) {
                    mi7Var2.r = uh7Var.a;
                } else if (i2 == 2) {
                    mi7Var2.r = uh7Var.c;
                }
                m = mi7Var2.e.m(context2);
                mi7Var2.d = m;
                m.setElevation(cn.M(8.0f));
                m.setOutlineProvider(viewOutlineProvider);
                if (m.getParent() instanceof ViewGroup) {
                    ((ViewGroup) m.getParent()).removeView(m);
                }
                mi7Var2.addView(m, eff.d(-1, -1.0f, 51, 0.0f, a.getCurrentActionBarHeight() / cn.p, 0.0f, 0.0f));
                mi7Var2.e.Q(mi7Var2.f);
            }
        }
        uh7Var = uh7Var3;
        if (i != 1 || uh7Var.b == null) {
            final mi7 mi7Var3 = this;
            mi7Var = mi7Var3;
            if (i == 2) {
                mi7Var = mi7Var3;
                if (uh7Var.c != null) {
                    ri7 ri7Var3 = new ri7(context, R.raw.position_below, uo6.M0(2131748566, null), R.raw.position_above, uo6.M0(2131748562, null), si7Var.J);
                    mi7Var3.I = ri7Var3;
                    ri7Var3.a(!uh7Var.r, false);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(ri7Var3, eff.o(-1, 48));
                    FrameLayout frameLayout3 = new FrameLayout(context);
                    mi7Var3.J = frameLayout3;
                    int i7 = d7c.C5;
                    k3a W2 = d7c.W(d7c.u0(i7, oi7Var), 0, 0);
                    b8c M2 = f8c.M(i7);
                    frameLayout3.setBackground(W2);
                    f8c.j(frameLayout3, W2, null, M2, oi7Var);
                    ri7 ri7Var4 = new ri7(context, R.raw.media_shrink, uo6.M0(2131748538, null), R.raw.media_enlarge, uo6.M0(2131748537, null), si7Var.J);
                    mi7Var3.K = ri7Var4;
                    ri7Var4.setBackground(null);
                    ri7Var4.setVisibility(uh7Var.p ? 4 : 0);
                    frameLayout3.addView(ri7Var4, eff.o(-1, 48));
                    ri7 ri7Var5 = new ri7(context, R.raw.media_shrink, uo6.M0(2131748524, null), R.raw.media_enlarge, uo6.M0(2131748523, null), si7Var.J);
                    mi7Var3.L = ri7Var5;
                    ri7Var5.setBackground(null);
                    ri7Var5.setVisibility(!uh7Var.p ? 4 : 0);
                    frameLayout3.setAlpha(uh7Var.o ? 1.0f : 0.5f);
                    frameLayout3.addView(ri7Var5, eff.o(-1, 48));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout3, eff.o(-1, 48));
                    frameLayout3.setVisibility((!uh7Var.n || uh7Var.o) ? 0 : 8);
                    ri7Var4.a(uh7Var.q, false);
                    ri7Var5.a(uh7Var.q, false);
                    l8 l8Var3 = new l8(context, oi7Var);
                    f8c.i(l8Var3, f8c.K(0.06f, d7c.y8), oi7Var);
                    l8Var3.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var3, eff.o(-1, 8));
                    c8 c8Var7 = new c8(1, si7Var.J, context, false, false);
                    c8Var7.k(uo6.M0(2131754171, null), R.drawable.msg_select, null);
                    final byte b9 = 10;
                    c8Var7.setOnClickListener(new View.OnClickListener(mi7Var3) { // from class: zh7
                        public final /* synthetic */ mi7 b;

                        {
                            this.b = mi7Var3;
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
                            mi7 mi7Var32 = this.b;
                            switch (b42) {
                                case 0:
                                    mi7Var32.g0.d.d = null;
                                    mi7Var32.e.e(false);
                                    mi7Var32.g(false, false);
                                    mi7Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    gi7 gi7Var2 = mi7Var32.e;
                                    si7 si7Var2 = mi7Var32.g0;
                                    if (mi7Var32.a(null) != null) {
                                        if (gi7Var2.v - gi7Var2.u <= cq7.w1(si7Var2.x).r4.c2.f()) {
                                            m5c m5cVar = gi7Var2.W;
                                            qh7 a = mi7Var32.a(m5cVar != null ? ((dg2) m5cVar).getMessageObject() : null);
                                            uh7 uh7Var4 = si7Var2.d;
                                            int i52 = gi7Var2.u;
                                            uh7Var4.e = i52;
                                            int i62 = gi7Var2.v;
                                            uh7Var4.f = i62;
                                            uh7Var4.d = lx1.b(i52, i62, a);
                                            si7Var2.b();
                                            si7Var2.a(true);
                                            break;
                                        } else {
                                            mi7Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    gi7 gi7Var3 = mi7Var32.e;
                                    si7 si7Var3 = mi7Var32.g0;
                                    uh7 uh7Var5 = si7Var3.d;
                                    int i72 = si7Var3.x;
                                    boolean z52 = si7Var3.b;
                                    if (uh7Var5.d != null && !z52) {
                                        uh7Var5.d = null;
                                        gi7Var3.e(false);
                                        mi7Var32.g(false, true);
                                        mi7Var32.l(true);
                                        break;
                                    } else if (gi7Var3.v - gi7Var3.u <= cq7.w1(i72).r4.c2.f()) {
                                        qh7 a2 = mi7Var32.a(null);
                                        if (a2 != null) {
                                            if (!gi7Var3.w()) {
                                                uh7Var5.e = 0;
                                                int min = Math.min(cq7.w1(i72).r4.c2.f(), lx1.d(a2));
                                                uh7Var5.f = min;
                                                uh7Var5.d = lx1.b(uh7Var5.e, min, a2);
                                                View b52 = mi7Var32.b();
                                                if (b52 instanceof dg2) {
                                                    gi7Var3.Z((dg2) b52, uh7Var5.e, uh7Var5.f);
                                                }
                                                if (!z52) {
                                                    mi7Var32.s.getSwipeBack().e(mi7Var32.M);
                                                }
                                                mi7Var32.g(true, true);
                                                break;
                                            } else {
                                                uh7Var5.e = gi7Var3.u;
                                                uh7Var5.f = gi7Var3.v;
                                                m5c m5cVar2 = gi7Var3.W;
                                                uh7Var5.d = lx1.b(uh7Var5.e, uh7Var5.f, mi7Var32.a(m5cVar2 != null ? ((dg2) m5cVar2).getMessageObject() : null));
                                                si7Var3.b();
                                                si7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        mi7Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    mi7Var32.g0.c(false);
                                    break;
                                case 4:
                                    mi7Var32.g0.c(false);
                                    break;
                                case 5:
                                    mi7Var32.g0.a(true);
                                    break;
                                case 6:
                                    si7 si7Var4 = mi7Var32.g0;
                                    if (!si7Var4.b) {
                                        fv1 fv1Var = (fv1) si7Var4;
                                        fv1Var.a(true);
                                        wx1 wx1Var = fv1Var.L;
                                        wx1Var.J5 = null;
                                        wx1Var.H5 = null;
                                        wx1Var.B5.f(null, null, wx1Var.p6, null);
                                        wx1Var.K6();
                                        break;
                                    } else {
                                        fv1 fv1Var2 = (fv1) si7Var4;
                                        fv1Var2.a(true);
                                        wx1 wx1Var2 = fv1Var2.L;
                                        wx1Var2.H5 = null;
                                        wx1Var2.pc(wx1Var2.J5);
                                        break;
                                    }
                                case 7:
                                    mi7Var32.g0.c(true);
                                    break;
                                case 8:
                                    mi7Var32.g0.a(true);
                                    break;
                                case 9:
                                    fv1 fv1Var3 = (fv1) mi7Var32.g0;
                                    fv1Var3.a(true);
                                    wx1 wx1Var3 = fv1Var3.L;
                                    wx1Var3.B5.d(null, wx1Var3.p6);
                                    wx1Var3.K6();
                                    break;
                                case 10:
                                    mi7Var32.g0.a(true);
                                    break;
                                case 11:
                                    fv1 fv1Var4 = (fv1) mi7Var32.g0;
                                    fv1Var4.a(true);
                                    wx1 wx1Var4 = fv1Var4.L;
                                    wx1Var4.c6 = null;
                                    ju1 ju1Var = wx1Var4.e0;
                                    if (ju1Var != null) {
                                        ju1Var.P3 = null;
                                        ju1Var.Q3 = false;
                                    }
                                    uh7 uh7Var6 = wx1Var4.B5;
                                    if (uh7Var6 != null) {
                                        i42 = ((e) wx1Var4).currentAccount;
                                        qh7 qh7Var = wx1Var4.J5;
                                        uh7Var6.e(i42, null, null, qh7Var == wx1Var4.q4 ? null : qh7Var, wx1Var4.H5, wx1Var4.L5);
                                    }
                                    wx1Var4.K6();
                                    break;
                                case 12:
                                    uh7 uh7Var7 = mi7Var32.g0.d;
                                    if (uh7Var7.o) {
                                        boolean z6 = !uh7Var7.q;
                                        uh7Var7.q = z6;
                                        mi7Var32.K.a(z6, true);
                                        mi7Var32.L.a(uh7Var7.q, true);
                                        if (mi7Var32.r.e.size() > 0 && (message2 = ((qh7) mi7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z7 = uh7Var7.q;
                                            messageMedia2.force_small_media = z7;
                                            messageMedia2.force_large_media = !z7;
                                        }
                                        if (mi7Var32.r.f.size() > 0 && (message = ((qh7) mi7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z8 = uh7Var7.q;
                                            messageMedia.force_small_media = z8;
                                            messageMedia.force_large_media = !z8;
                                        }
                                        mi7Var32.i();
                                        mi7Var32.b0 = true;
                                        break;
                                    }
                                    break;
                                default:
                                    uh7 uh7Var8 = mi7Var32.g0.d;
                                    boolean z9 = uh7Var8.r;
                                    uh7Var8.r = !z9;
                                    mi7Var32.I.a(z9, true);
                                    if (mi7Var32.r.e.size() > 0 && (message4 = ((qh7) mi7Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = uh7Var8.r;
                                    }
                                    if (mi7Var32.r.f.size() > 0 && (message3 = ((qh7) mi7Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = uh7Var8.r;
                                    }
                                    mi7Var32.i();
                                    mi7Var32.b0 = true;
                                    break;
                            }
                        }
                    });
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var7, eff.o(-1, 48));
                    c8 c8Var8 = new c8(1, si7Var.J, context, false, true);
                    context2 = context;
                    c8Var8.k(uo6.M0(2131751284, null), R.drawable.msg_delete, null);
                    int i8 = d7c.k7;
                    int i9 = d7c.j7;
                    c8Var8.c(i8, i9);
                    final byte b10 = 11;
                    c8Var8.setOnClickListener(new View.OnClickListener(mi7Var3) { // from class: zh7
                        public final /* synthetic */ mi7 b;

                        {
                            this.b = mi7Var3;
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
                            mi7 mi7Var32 = this.b;
                            switch (b42) {
                                case 0:
                                    mi7Var32.g0.d.d = null;
                                    mi7Var32.e.e(false);
                                    mi7Var32.g(false, false);
                                    mi7Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    gi7 gi7Var2 = mi7Var32.e;
                                    si7 si7Var2 = mi7Var32.g0;
                                    if (mi7Var32.a(null) != null) {
                                        if (gi7Var2.v - gi7Var2.u <= cq7.w1(si7Var2.x).r4.c2.f()) {
                                            m5c m5cVar = gi7Var2.W;
                                            qh7 a = mi7Var32.a(m5cVar != null ? ((dg2) m5cVar).getMessageObject() : null);
                                            uh7 uh7Var4 = si7Var2.d;
                                            int i52 = gi7Var2.u;
                                            uh7Var4.e = i52;
                                            int i62 = gi7Var2.v;
                                            uh7Var4.f = i62;
                                            uh7Var4.d = lx1.b(i52, i62, a);
                                            si7Var2.b();
                                            si7Var2.a(true);
                                            break;
                                        } else {
                                            mi7Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    gi7 gi7Var3 = mi7Var32.e;
                                    si7 si7Var3 = mi7Var32.g0;
                                    uh7 uh7Var5 = si7Var3.d;
                                    int i72 = si7Var3.x;
                                    boolean z52 = si7Var3.b;
                                    if (uh7Var5.d != null && !z52) {
                                        uh7Var5.d = null;
                                        gi7Var3.e(false);
                                        mi7Var32.g(false, true);
                                        mi7Var32.l(true);
                                        break;
                                    } else if (gi7Var3.v - gi7Var3.u <= cq7.w1(i72).r4.c2.f()) {
                                        qh7 a2 = mi7Var32.a(null);
                                        if (a2 != null) {
                                            if (!gi7Var3.w()) {
                                                uh7Var5.e = 0;
                                                int min = Math.min(cq7.w1(i72).r4.c2.f(), lx1.d(a2));
                                                uh7Var5.f = min;
                                                uh7Var5.d = lx1.b(uh7Var5.e, min, a2);
                                                View b52 = mi7Var32.b();
                                                if (b52 instanceof dg2) {
                                                    gi7Var3.Z((dg2) b52, uh7Var5.e, uh7Var5.f);
                                                }
                                                if (!z52) {
                                                    mi7Var32.s.getSwipeBack().e(mi7Var32.M);
                                                }
                                                mi7Var32.g(true, true);
                                                break;
                                            } else {
                                                uh7Var5.e = gi7Var3.u;
                                                uh7Var5.f = gi7Var3.v;
                                                m5c m5cVar2 = gi7Var3.W;
                                                uh7Var5.d = lx1.b(uh7Var5.e, uh7Var5.f, mi7Var32.a(m5cVar2 != null ? ((dg2) m5cVar2).getMessageObject() : null));
                                                si7Var3.b();
                                                si7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        mi7Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    mi7Var32.g0.c(false);
                                    break;
                                case 4:
                                    mi7Var32.g0.c(false);
                                    break;
                                case 5:
                                    mi7Var32.g0.a(true);
                                    break;
                                case 6:
                                    si7 si7Var4 = mi7Var32.g0;
                                    if (!si7Var4.b) {
                                        fv1 fv1Var = (fv1) si7Var4;
                                        fv1Var.a(true);
                                        wx1 wx1Var = fv1Var.L;
                                        wx1Var.J5 = null;
                                        wx1Var.H5 = null;
                                        wx1Var.B5.f(null, null, wx1Var.p6, null);
                                        wx1Var.K6();
                                        break;
                                    } else {
                                        fv1 fv1Var2 = (fv1) si7Var4;
                                        fv1Var2.a(true);
                                        wx1 wx1Var2 = fv1Var2.L;
                                        wx1Var2.H5 = null;
                                        wx1Var2.pc(wx1Var2.J5);
                                        break;
                                    }
                                case 7:
                                    mi7Var32.g0.c(true);
                                    break;
                                case 8:
                                    mi7Var32.g0.a(true);
                                    break;
                                case 9:
                                    fv1 fv1Var3 = (fv1) mi7Var32.g0;
                                    fv1Var3.a(true);
                                    wx1 wx1Var3 = fv1Var3.L;
                                    wx1Var3.B5.d(null, wx1Var3.p6);
                                    wx1Var3.K6();
                                    break;
                                case 10:
                                    mi7Var32.g0.a(true);
                                    break;
                                case 11:
                                    fv1 fv1Var4 = (fv1) mi7Var32.g0;
                                    fv1Var4.a(true);
                                    wx1 wx1Var4 = fv1Var4.L;
                                    wx1Var4.c6 = null;
                                    ju1 ju1Var = wx1Var4.e0;
                                    if (ju1Var != null) {
                                        ju1Var.P3 = null;
                                        ju1Var.Q3 = false;
                                    }
                                    uh7 uh7Var6 = wx1Var4.B5;
                                    if (uh7Var6 != null) {
                                        i42 = ((e) wx1Var4).currentAccount;
                                        qh7 qh7Var = wx1Var4.J5;
                                        uh7Var6.e(i42, null, null, qh7Var == wx1Var4.q4 ? null : qh7Var, wx1Var4.H5, wx1Var4.L5);
                                    }
                                    wx1Var4.K6();
                                    break;
                                case 12:
                                    uh7 uh7Var7 = mi7Var32.g0.d;
                                    if (uh7Var7.o) {
                                        boolean z6 = !uh7Var7.q;
                                        uh7Var7.q = z6;
                                        mi7Var32.K.a(z6, true);
                                        mi7Var32.L.a(uh7Var7.q, true);
                                        if (mi7Var32.r.e.size() > 0 && (message2 = ((qh7) mi7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z7 = uh7Var7.q;
                                            messageMedia2.force_small_media = z7;
                                            messageMedia2.force_large_media = !z7;
                                        }
                                        if (mi7Var32.r.f.size() > 0 && (message = ((qh7) mi7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z8 = uh7Var7.q;
                                            messageMedia.force_small_media = z8;
                                            messageMedia.force_large_media = !z8;
                                        }
                                        mi7Var32.i();
                                        mi7Var32.b0 = true;
                                        break;
                                    }
                                    break;
                                default:
                                    uh7 uh7Var8 = mi7Var32.g0.d;
                                    boolean z9 = uh7Var8.r;
                                    uh7Var8.r = !z9;
                                    mi7Var32.I.a(z9, true);
                                    if (mi7Var32.r.e.size() > 0 && (message4 = ((qh7) mi7Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = uh7Var8.r;
                                    }
                                    if (mi7Var32.r.f.size() > 0 && (message3 = ((qh7) mi7Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = uh7Var8.r;
                                    }
                                    mi7Var32.i();
                                    mi7Var32.b0 = true;
                                    break;
                            }
                        }
                    });
                    c8Var8.i(0.12f, i9);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var8, eff.o(-1, 48));
                    final byte b11 = 12;
                    frameLayout3.setOnClickListener(new View.OnClickListener(mi7Var3) { // from class: zh7
                        public final /* synthetic */ mi7 b;

                        {
                            this.b = mi7Var3;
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
                            mi7 mi7Var32 = this.b;
                            switch (b42) {
                                case 0:
                                    mi7Var32.g0.d.d = null;
                                    mi7Var32.e.e(false);
                                    mi7Var32.g(false, false);
                                    mi7Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    gi7 gi7Var2 = mi7Var32.e;
                                    si7 si7Var2 = mi7Var32.g0;
                                    if (mi7Var32.a(null) != null) {
                                        if (gi7Var2.v - gi7Var2.u <= cq7.w1(si7Var2.x).r4.c2.f()) {
                                            m5c m5cVar = gi7Var2.W;
                                            qh7 a = mi7Var32.a(m5cVar != null ? ((dg2) m5cVar).getMessageObject() : null);
                                            uh7 uh7Var4 = si7Var2.d;
                                            int i52 = gi7Var2.u;
                                            uh7Var4.e = i52;
                                            int i62 = gi7Var2.v;
                                            uh7Var4.f = i62;
                                            uh7Var4.d = lx1.b(i52, i62, a);
                                            si7Var2.b();
                                            si7Var2.a(true);
                                            break;
                                        } else {
                                            mi7Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    gi7 gi7Var3 = mi7Var32.e;
                                    si7 si7Var3 = mi7Var32.g0;
                                    uh7 uh7Var5 = si7Var3.d;
                                    int i72 = si7Var3.x;
                                    boolean z52 = si7Var3.b;
                                    if (uh7Var5.d != null && !z52) {
                                        uh7Var5.d = null;
                                        gi7Var3.e(false);
                                        mi7Var32.g(false, true);
                                        mi7Var32.l(true);
                                        break;
                                    } else if (gi7Var3.v - gi7Var3.u <= cq7.w1(i72).r4.c2.f()) {
                                        qh7 a2 = mi7Var32.a(null);
                                        if (a2 != null) {
                                            if (!gi7Var3.w()) {
                                                uh7Var5.e = 0;
                                                int min = Math.min(cq7.w1(i72).r4.c2.f(), lx1.d(a2));
                                                uh7Var5.f = min;
                                                uh7Var5.d = lx1.b(uh7Var5.e, min, a2);
                                                View b52 = mi7Var32.b();
                                                if (b52 instanceof dg2) {
                                                    gi7Var3.Z((dg2) b52, uh7Var5.e, uh7Var5.f);
                                                }
                                                if (!z52) {
                                                    mi7Var32.s.getSwipeBack().e(mi7Var32.M);
                                                }
                                                mi7Var32.g(true, true);
                                                break;
                                            } else {
                                                uh7Var5.e = gi7Var3.u;
                                                uh7Var5.f = gi7Var3.v;
                                                m5c m5cVar2 = gi7Var3.W;
                                                uh7Var5.d = lx1.b(uh7Var5.e, uh7Var5.f, mi7Var32.a(m5cVar2 != null ? ((dg2) m5cVar2).getMessageObject() : null));
                                                si7Var3.b();
                                                si7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        mi7Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    mi7Var32.g0.c(false);
                                    break;
                                case 4:
                                    mi7Var32.g0.c(false);
                                    break;
                                case 5:
                                    mi7Var32.g0.a(true);
                                    break;
                                case 6:
                                    si7 si7Var4 = mi7Var32.g0;
                                    if (!si7Var4.b) {
                                        fv1 fv1Var = (fv1) si7Var4;
                                        fv1Var.a(true);
                                        wx1 wx1Var = fv1Var.L;
                                        wx1Var.J5 = null;
                                        wx1Var.H5 = null;
                                        wx1Var.B5.f(null, null, wx1Var.p6, null);
                                        wx1Var.K6();
                                        break;
                                    } else {
                                        fv1 fv1Var2 = (fv1) si7Var4;
                                        fv1Var2.a(true);
                                        wx1 wx1Var2 = fv1Var2.L;
                                        wx1Var2.H5 = null;
                                        wx1Var2.pc(wx1Var2.J5);
                                        break;
                                    }
                                case 7:
                                    mi7Var32.g0.c(true);
                                    break;
                                case 8:
                                    mi7Var32.g0.a(true);
                                    break;
                                case 9:
                                    fv1 fv1Var3 = (fv1) mi7Var32.g0;
                                    fv1Var3.a(true);
                                    wx1 wx1Var3 = fv1Var3.L;
                                    wx1Var3.B5.d(null, wx1Var3.p6);
                                    wx1Var3.K6();
                                    break;
                                case 10:
                                    mi7Var32.g0.a(true);
                                    break;
                                case 11:
                                    fv1 fv1Var4 = (fv1) mi7Var32.g0;
                                    fv1Var4.a(true);
                                    wx1 wx1Var4 = fv1Var4.L;
                                    wx1Var4.c6 = null;
                                    ju1 ju1Var = wx1Var4.e0;
                                    if (ju1Var != null) {
                                        ju1Var.P3 = null;
                                        ju1Var.Q3 = false;
                                    }
                                    uh7 uh7Var6 = wx1Var4.B5;
                                    if (uh7Var6 != null) {
                                        i42 = ((e) wx1Var4).currentAccount;
                                        qh7 qh7Var = wx1Var4.J5;
                                        uh7Var6.e(i42, null, null, qh7Var == wx1Var4.q4 ? null : qh7Var, wx1Var4.H5, wx1Var4.L5);
                                    }
                                    wx1Var4.K6();
                                    break;
                                case 12:
                                    uh7 uh7Var7 = mi7Var32.g0.d;
                                    if (uh7Var7.o) {
                                        boolean z6 = !uh7Var7.q;
                                        uh7Var7.q = z6;
                                        mi7Var32.K.a(z6, true);
                                        mi7Var32.L.a(uh7Var7.q, true);
                                        if (mi7Var32.r.e.size() > 0 && (message2 = ((qh7) mi7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z7 = uh7Var7.q;
                                            messageMedia2.force_small_media = z7;
                                            messageMedia2.force_large_media = !z7;
                                        }
                                        if (mi7Var32.r.f.size() > 0 && (message = ((qh7) mi7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z8 = uh7Var7.q;
                                            messageMedia.force_small_media = z8;
                                            messageMedia.force_large_media = !z8;
                                        }
                                        mi7Var32.i();
                                        mi7Var32.b0 = true;
                                        break;
                                    }
                                    break;
                                default:
                                    uh7 uh7Var8 = mi7Var32.g0.d;
                                    boolean z9 = uh7Var8.r;
                                    uh7Var8.r = !z9;
                                    mi7Var32.I.a(z9, true);
                                    if (mi7Var32.r.e.size() > 0 && (message4 = ((qh7) mi7Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = uh7Var8.r;
                                    }
                                    if (mi7Var32.r.f.size() > 0 && (message3 = ((qh7) mi7Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = uh7Var8.r;
                                    }
                                    mi7Var32.i();
                                    mi7Var32.b0 = true;
                                    break;
                            }
                        }
                    });
                    final byte b12 = 13;
                    ri7Var3.setOnClickListener(new View.OnClickListener(mi7Var3) { // from class: zh7
                        public final /* synthetic */ mi7 b;

                        {
                            this.b = mi7Var3;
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
                            mi7 mi7Var32 = this.b;
                            switch (b42) {
                                case 0:
                                    mi7Var32.g0.d.d = null;
                                    mi7Var32.e.e(false);
                                    mi7Var32.g(false, false);
                                    mi7Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    gi7 gi7Var2 = mi7Var32.e;
                                    si7 si7Var2 = mi7Var32.g0;
                                    if (mi7Var32.a(null) != null) {
                                        if (gi7Var2.v - gi7Var2.u <= cq7.w1(si7Var2.x).r4.c2.f()) {
                                            m5c m5cVar = gi7Var2.W;
                                            qh7 a = mi7Var32.a(m5cVar != null ? ((dg2) m5cVar).getMessageObject() : null);
                                            uh7 uh7Var4 = si7Var2.d;
                                            int i52 = gi7Var2.u;
                                            uh7Var4.e = i52;
                                            int i62 = gi7Var2.v;
                                            uh7Var4.f = i62;
                                            uh7Var4.d = lx1.b(i52, i62, a);
                                            si7Var2.b();
                                            si7Var2.a(true);
                                            break;
                                        } else {
                                            mi7Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    gi7 gi7Var3 = mi7Var32.e;
                                    si7 si7Var3 = mi7Var32.g0;
                                    uh7 uh7Var5 = si7Var3.d;
                                    int i72 = si7Var3.x;
                                    boolean z52 = si7Var3.b;
                                    if (uh7Var5.d != null && !z52) {
                                        uh7Var5.d = null;
                                        gi7Var3.e(false);
                                        mi7Var32.g(false, true);
                                        mi7Var32.l(true);
                                        break;
                                    } else if (gi7Var3.v - gi7Var3.u <= cq7.w1(i72).r4.c2.f()) {
                                        qh7 a2 = mi7Var32.a(null);
                                        if (a2 != null) {
                                            if (!gi7Var3.w()) {
                                                uh7Var5.e = 0;
                                                int min = Math.min(cq7.w1(i72).r4.c2.f(), lx1.d(a2));
                                                uh7Var5.f = min;
                                                uh7Var5.d = lx1.b(uh7Var5.e, min, a2);
                                                View b52 = mi7Var32.b();
                                                if (b52 instanceof dg2) {
                                                    gi7Var3.Z((dg2) b52, uh7Var5.e, uh7Var5.f);
                                                }
                                                if (!z52) {
                                                    mi7Var32.s.getSwipeBack().e(mi7Var32.M);
                                                }
                                                mi7Var32.g(true, true);
                                                break;
                                            } else {
                                                uh7Var5.e = gi7Var3.u;
                                                uh7Var5.f = gi7Var3.v;
                                                m5c m5cVar2 = gi7Var3.W;
                                                uh7Var5.d = lx1.b(uh7Var5.e, uh7Var5.f, mi7Var32.a(m5cVar2 != null ? ((dg2) m5cVar2).getMessageObject() : null));
                                                si7Var3.b();
                                                si7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        mi7Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    mi7Var32.g0.c(false);
                                    break;
                                case 4:
                                    mi7Var32.g0.c(false);
                                    break;
                                case 5:
                                    mi7Var32.g0.a(true);
                                    break;
                                case 6:
                                    si7 si7Var4 = mi7Var32.g0;
                                    if (!si7Var4.b) {
                                        fv1 fv1Var = (fv1) si7Var4;
                                        fv1Var.a(true);
                                        wx1 wx1Var = fv1Var.L;
                                        wx1Var.J5 = null;
                                        wx1Var.H5 = null;
                                        wx1Var.B5.f(null, null, wx1Var.p6, null);
                                        wx1Var.K6();
                                        break;
                                    } else {
                                        fv1 fv1Var2 = (fv1) si7Var4;
                                        fv1Var2.a(true);
                                        wx1 wx1Var2 = fv1Var2.L;
                                        wx1Var2.H5 = null;
                                        wx1Var2.pc(wx1Var2.J5);
                                        break;
                                    }
                                case 7:
                                    mi7Var32.g0.c(true);
                                    break;
                                case 8:
                                    mi7Var32.g0.a(true);
                                    break;
                                case 9:
                                    fv1 fv1Var3 = (fv1) mi7Var32.g0;
                                    fv1Var3.a(true);
                                    wx1 wx1Var3 = fv1Var3.L;
                                    wx1Var3.B5.d(null, wx1Var3.p6);
                                    wx1Var3.K6();
                                    break;
                                case 10:
                                    mi7Var32.g0.a(true);
                                    break;
                                case 11:
                                    fv1 fv1Var4 = (fv1) mi7Var32.g0;
                                    fv1Var4.a(true);
                                    wx1 wx1Var4 = fv1Var4.L;
                                    wx1Var4.c6 = null;
                                    ju1 ju1Var = wx1Var4.e0;
                                    if (ju1Var != null) {
                                        ju1Var.P3 = null;
                                        ju1Var.Q3 = false;
                                    }
                                    uh7 uh7Var6 = wx1Var4.B5;
                                    if (uh7Var6 != null) {
                                        i42 = ((e) wx1Var4).currentAccount;
                                        qh7 qh7Var = wx1Var4.J5;
                                        uh7Var6.e(i42, null, null, qh7Var == wx1Var4.q4 ? null : qh7Var, wx1Var4.H5, wx1Var4.L5);
                                    }
                                    wx1Var4.K6();
                                    break;
                                case 12:
                                    uh7 uh7Var7 = mi7Var32.g0.d;
                                    if (uh7Var7.o) {
                                        boolean z6 = !uh7Var7.q;
                                        uh7Var7.q = z6;
                                        mi7Var32.K.a(z6, true);
                                        mi7Var32.L.a(uh7Var7.q, true);
                                        if (mi7Var32.r.e.size() > 0 && (message2 = ((qh7) mi7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z7 = uh7Var7.q;
                                            messageMedia2.force_small_media = z7;
                                            messageMedia2.force_large_media = !z7;
                                        }
                                        if (mi7Var32.r.f.size() > 0 && (message = ((qh7) mi7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z8 = uh7Var7.q;
                                            messageMedia.force_small_media = z8;
                                            messageMedia.force_large_media = !z8;
                                        }
                                        mi7Var32.i();
                                        mi7Var32.b0 = true;
                                        break;
                                    }
                                    break;
                                default:
                                    uh7 uh7Var8 = mi7Var32.g0.d;
                                    boolean z9 = uh7Var8.r;
                                    uh7Var8.r = !z9;
                                    mi7Var32.I.a(z9, true);
                                    if (mi7Var32.r.e.size() > 0 && (message4 = ((qh7) mi7Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = uh7Var8.r;
                                    }
                                    if (mi7Var32.r.f.size() > 0 && (message3 = ((qh7) mi7Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = uh7Var8.r;
                                    }
                                    mi7Var32.i();
                                    mi7Var32.b0 = true;
                                    break;
                            }
                        }
                    });
                    mi7Var2 = mi7Var3;
                    viewOutlineProvider = null;
                    i2 = mi7Var2.a;
                    if (i2 == 1) {
                    }
                    m = mi7Var2.e.m(context2);
                    mi7Var2.d = m;
                    m.setElevation(cn.M(8.0f));
                    m.setOutlineProvider(viewOutlineProvider);
                    if (m.getParent() instanceof ViewGroup) {
                    }
                    mi7Var2.addView(m, eff.d(-1, -1.0f, 51, 0.0f, a.getCurrentActionBarHeight() / cn.p, 0.0f, 0.0f));
                    mi7Var2.e.Q(mi7Var2.f);
                }
            }
        } else {
            if (!yuc.h(si7Var.x).p()) {
                for (int i10 = 0; i10 < uh7Var.b.e.size(); i10++) {
                    if (((qh7) uh7Var.b.e.get(i10)).D == 36) {
                        z = false;
                        break;
                    }
                }
            }
            z = true;
            final byte b13 = 7;
            ri7 ri7Var6 = new ri7(context, R.raw.name_hide, uo6.M0(uh7Var.j ? 2131744888 : 2131744887, null), R.raw.name_show, uo6.M0(uh7Var.j ? 2131748951 : 2131748950, null), si7Var.J);
            this.s.a(ri7Var6, eff.o(-1, 48));
            if (uh7Var.g) {
                ri7Var = ri7Var6;
                ri7 ri7Var7 = new ri7(context, R.raw.caption_hide, uo6.M0(2131744900, null), R.raw.caption_show, uo6.M0(2131748963, null), si7Var.J);
                ri7Var7.a(uh7Var.l, false);
                this.s.a(ri7Var7, eff.o(-1, 48));
                ri7Var2 = ri7Var7;
            } else {
                ri7Var = ri7Var6;
                ri7Var2 = null;
            }
            c8 c8Var9 = new c8(0, si7Var.J, context, true, false);
            c8Var9.setOnClickListener(new View.OnClickListener(this) { // from class: zh7
                public final /* synthetic */ mi7 b;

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
                    mi7 mi7Var32 = this.b;
                    switch (b42) {
                        case 0:
                            mi7Var32.g0.d.d = null;
                            mi7Var32.e.e(false);
                            mi7Var32.g(false, false);
                            mi7Var32.s.getSwipeBack().b(true);
                            break;
                        case 1:
                            gi7 gi7Var2 = mi7Var32.e;
                            si7 si7Var2 = mi7Var32.g0;
                            if (mi7Var32.a(null) != null) {
                                if (gi7Var2.v - gi7Var2.u <= cq7.w1(si7Var2.x).r4.c2.f()) {
                                    m5c m5cVar = gi7Var2.W;
                                    qh7 a = mi7Var32.a(m5cVar != null ? ((dg2) m5cVar).getMessageObject() : null);
                                    uh7 uh7Var4 = si7Var2.d;
                                    int i52 = gi7Var2.u;
                                    uh7Var4.e = i52;
                                    int i62 = gi7Var2.v;
                                    uh7Var4.f = i62;
                                    uh7Var4.d = lx1.b(i52, i62, a);
                                    si7Var2.b();
                                    si7Var2.a(true);
                                    break;
                                } else {
                                    mi7Var32.f();
                                    break;
                                }
                            }
                            break;
                        case 2:
                            gi7 gi7Var3 = mi7Var32.e;
                            si7 si7Var3 = mi7Var32.g0;
                            uh7 uh7Var5 = si7Var3.d;
                            int i72 = si7Var3.x;
                            boolean z52 = si7Var3.b;
                            if (uh7Var5.d != null && !z52) {
                                uh7Var5.d = null;
                                gi7Var3.e(false);
                                mi7Var32.g(false, true);
                                mi7Var32.l(true);
                                break;
                            } else if (gi7Var3.v - gi7Var3.u <= cq7.w1(i72).r4.c2.f()) {
                                qh7 a2 = mi7Var32.a(null);
                                if (a2 != null) {
                                    if (!gi7Var3.w()) {
                                        uh7Var5.e = 0;
                                        int min = Math.min(cq7.w1(i72).r4.c2.f(), lx1.d(a2));
                                        uh7Var5.f = min;
                                        uh7Var5.d = lx1.b(uh7Var5.e, min, a2);
                                        View b52 = mi7Var32.b();
                                        if (b52 instanceof dg2) {
                                            gi7Var3.Z((dg2) b52, uh7Var5.e, uh7Var5.f);
                                        }
                                        if (!z52) {
                                            mi7Var32.s.getSwipeBack().e(mi7Var32.M);
                                        }
                                        mi7Var32.g(true, true);
                                        break;
                                    } else {
                                        uh7Var5.e = gi7Var3.u;
                                        uh7Var5.f = gi7Var3.v;
                                        m5c m5cVar2 = gi7Var3.W;
                                        uh7Var5.d = lx1.b(uh7Var5.e, uh7Var5.f, mi7Var32.a(m5cVar2 != null ? ((dg2) m5cVar2).getMessageObject() : null));
                                        si7Var3.b();
                                        si7Var3.a(true);
                                        break;
                                    }
                                }
                            } else {
                                mi7Var32.f();
                                break;
                            }
                            break;
                        case 3:
                            mi7Var32.g0.c(false);
                            break;
                        case 4:
                            mi7Var32.g0.c(false);
                            break;
                        case 5:
                            mi7Var32.g0.a(true);
                            break;
                        case 6:
                            si7 si7Var4 = mi7Var32.g0;
                            if (!si7Var4.b) {
                                fv1 fv1Var = (fv1) si7Var4;
                                fv1Var.a(true);
                                wx1 wx1Var = fv1Var.L;
                                wx1Var.J5 = null;
                                wx1Var.H5 = null;
                                wx1Var.B5.f(null, null, wx1Var.p6, null);
                                wx1Var.K6();
                                break;
                            } else {
                                fv1 fv1Var2 = (fv1) si7Var4;
                                fv1Var2.a(true);
                                wx1 wx1Var2 = fv1Var2.L;
                                wx1Var2.H5 = null;
                                wx1Var2.pc(wx1Var2.J5);
                                break;
                            }
                        case 7:
                            mi7Var32.g0.c(true);
                            break;
                        case 8:
                            mi7Var32.g0.a(true);
                            break;
                        case 9:
                            fv1 fv1Var3 = (fv1) mi7Var32.g0;
                            fv1Var3.a(true);
                            wx1 wx1Var3 = fv1Var3.L;
                            wx1Var3.B5.d(null, wx1Var3.p6);
                            wx1Var3.K6();
                            break;
                        case 10:
                            mi7Var32.g0.a(true);
                            break;
                        case 11:
                            fv1 fv1Var4 = (fv1) mi7Var32.g0;
                            fv1Var4.a(true);
                            wx1 wx1Var4 = fv1Var4.L;
                            wx1Var4.c6 = null;
                            ju1 ju1Var = wx1Var4.e0;
                            if (ju1Var != null) {
                                ju1Var.P3 = null;
                                ju1Var.Q3 = false;
                            }
                            uh7 uh7Var6 = wx1Var4.B5;
                            if (uh7Var6 != null) {
                                i42 = ((e) wx1Var4).currentAccount;
                                qh7 qh7Var = wx1Var4.J5;
                                uh7Var6.e(i42, null, null, qh7Var == wx1Var4.q4 ? null : qh7Var, wx1Var4.H5, wx1Var4.L5);
                            }
                            wx1Var4.K6();
                            break;
                        case 12:
                            uh7 uh7Var7 = mi7Var32.g0.d;
                            if (uh7Var7.o) {
                                boolean z6 = !uh7Var7.q;
                                uh7Var7.q = z6;
                                mi7Var32.K.a(z6, true);
                                mi7Var32.L.a(uh7Var7.q, true);
                                if (mi7Var32.r.e.size() > 0 && (message2 = ((qh7) mi7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                    boolean z7 = uh7Var7.q;
                                    messageMedia2.force_small_media = z7;
                                    messageMedia2.force_large_media = !z7;
                                }
                                if (mi7Var32.r.f.size() > 0 && (message = ((qh7) mi7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                    boolean z8 = uh7Var7.q;
                                    messageMedia.force_small_media = z8;
                                    messageMedia.force_large_media = !z8;
                                }
                                mi7Var32.i();
                                mi7Var32.b0 = true;
                                break;
                            }
                            break;
                        default:
                            uh7 uh7Var8 = mi7Var32.g0.d;
                            boolean z9 = uh7Var8.r;
                            uh7Var8.r = !z9;
                            mi7Var32.I.a(z9, true);
                            if (mi7Var32.r.e.size() > 0 && (message4 = ((qh7) mi7Var32.r.e.get(0)).k) != null) {
                                message4.invert_media = uh7Var8.r;
                            }
                            if (mi7Var32.r.f.size() > 0 && (message3 = ((qh7) mi7Var32.r.f.get(0)).k) != null) {
                                message3.invert_media = uh7Var8.r;
                            }
                            mi7Var32.i();
                            mi7Var32.b0 = true;
                            break;
                    }
                }
            });
            c8Var9.k(uo6.M0(2131752475, null), R.drawable.msg_forward_replace, null);
            this.s.a(c8Var9, eff.o(-1, 48));
            l8 l8Var4 = new l8(context, oi7Var);
            f8c.i(l8Var4, f8c.K(0.06f, d7c.y8), oi7Var);
            l8Var4.setTag(R.id.fit_width_tag, 1);
            final byte b14 = 8;
            this.s.a(l8Var4, eff.o(-1, 8));
            c8 c8Var10 = new c8(1, si7Var.J, context, false, false);
            c8Var10.k(uo6.M0(2131754171, null), R.drawable.msg_select, null);
            c8Var10.setOnClickListener(new View.OnClickListener(this) { // from class: zh7
                public final /* synthetic */ mi7 b;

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
                    mi7 mi7Var32 = this.b;
                    switch (b42) {
                        case 0:
                            mi7Var32.g0.d.d = null;
                            mi7Var32.e.e(false);
                            mi7Var32.g(false, false);
                            mi7Var32.s.getSwipeBack().b(true);
                            break;
                        case 1:
                            gi7 gi7Var2 = mi7Var32.e;
                            si7 si7Var2 = mi7Var32.g0;
                            if (mi7Var32.a(null) != null) {
                                if (gi7Var2.v - gi7Var2.u <= cq7.w1(si7Var2.x).r4.c2.f()) {
                                    m5c m5cVar = gi7Var2.W;
                                    qh7 a = mi7Var32.a(m5cVar != null ? ((dg2) m5cVar).getMessageObject() : null);
                                    uh7 uh7Var4 = si7Var2.d;
                                    int i52 = gi7Var2.u;
                                    uh7Var4.e = i52;
                                    int i62 = gi7Var2.v;
                                    uh7Var4.f = i62;
                                    uh7Var4.d = lx1.b(i52, i62, a);
                                    si7Var2.b();
                                    si7Var2.a(true);
                                    break;
                                } else {
                                    mi7Var32.f();
                                    break;
                                }
                            }
                            break;
                        case 2:
                            gi7 gi7Var3 = mi7Var32.e;
                            si7 si7Var3 = mi7Var32.g0;
                            uh7 uh7Var5 = si7Var3.d;
                            int i72 = si7Var3.x;
                            boolean z52 = si7Var3.b;
                            if (uh7Var5.d != null && !z52) {
                                uh7Var5.d = null;
                                gi7Var3.e(false);
                                mi7Var32.g(false, true);
                                mi7Var32.l(true);
                                break;
                            } else if (gi7Var3.v - gi7Var3.u <= cq7.w1(i72).r4.c2.f()) {
                                qh7 a2 = mi7Var32.a(null);
                                if (a2 != null) {
                                    if (!gi7Var3.w()) {
                                        uh7Var5.e = 0;
                                        int min = Math.min(cq7.w1(i72).r4.c2.f(), lx1.d(a2));
                                        uh7Var5.f = min;
                                        uh7Var5.d = lx1.b(uh7Var5.e, min, a2);
                                        View b52 = mi7Var32.b();
                                        if (b52 instanceof dg2) {
                                            gi7Var3.Z((dg2) b52, uh7Var5.e, uh7Var5.f);
                                        }
                                        if (!z52) {
                                            mi7Var32.s.getSwipeBack().e(mi7Var32.M);
                                        }
                                        mi7Var32.g(true, true);
                                        break;
                                    } else {
                                        uh7Var5.e = gi7Var3.u;
                                        uh7Var5.f = gi7Var3.v;
                                        m5c m5cVar2 = gi7Var3.W;
                                        uh7Var5.d = lx1.b(uh7Var5.e, uh7Var5.f, mi7Var32.a(m5cVar2 != null ? ((dg2) m5cVar2).getMessageObject() : null));
                                        si7Var3.b();
                                        si7Var3.a(true);
                                        break;
                                    }
                                }
                            } else {
                                mi7Var32.f();
                                break;
                            }
                            break;
                        case 3:
                            mi7Var32.g0.c(false);
                            break;
                        case 4:
                            mi7Var32.g0.c(false);
                            break;
                        case 5:
                            mi7Var32.g0.a(true);
                            break;
                        case 6:
                            si7 si7Var4 = mi7Var32.g0;
                            if (!si7Var4.b) {
                                fv1 fv1Var = (fv1) si7Var4;
                                fv1Var.a(true);
                                wx1 wx1Var = fv1Var.L;
                                wx1Var.J5 = null;
                                wx1Var.H5 = null;
                                wx1Var.B5.f(null, null, wx1Var.p6, null);
                                wx1Var.K6();
                                break;
                            } else {
                                fv1 fv1Var2 = (fv1) si7Var4;
                                fv1Var2.a(true);
                                wx1 wx1Var2 = fv1Var2.L;
                                wx1Var2.H5 = null;
                                wx1Var2.pc(wx1Var2.J5);
                                break;
                            }
                        case 7:
                            mi7Var32.g0.c(true);
                            break;
                        case 8:
                            mi7Var32.g0.a(true);
                            break;
                        case 9:
                            fv1 fv1Var3 = (fv1) mi7Var32.g0;
                            fv1Var3.a(true);
                            wx1 wx1Var3 = fv1Var3.L;
                            wx1Var3.B5.d(null, wx1Var3.p6);
                            wx1Var3.K6();
                            break;
                        case 10:
                            mi7Var32.g0.a(true);
                            break;
                        case 11:
                            fv1 fv1Var4 = (fv1) mi7Var32.g0;
                            fv1Var4.a(true);
                            wx1 wx1Var4 = fv1Var4.L;
                            wx1Var4.c6 = null;
                            ju1 ju1Var = wx1Var4.e0;
                            if (ju1Var != null) {
                                ju1Var.P3 = null;
                                ju1Var.Q3 = false;
                            }
                            uh7 uh7Var6 = wx1Var4.B5;
                            if (uh7Var6 != null) {
                                i42 = ((e) wx1Var4).currentAccount;
                                qh7 qh7Var = wx1Var4.J5;
                                uh7Var6.e(i42, null, null, qh7Var == wx1Var4.q4 ? null : qh7Var, wx1Var4.H5, wx1Var4.L5);
                            }
                            wx1Var4.K6();
                            break;
                        case 12:
                            uh7 uh7Var7 = mi7Var32.g0.d;
                            if (uh7Var7.o) {
                                boolean z6 = !uh7Var7.q;
                                uh7Var7.q = z6;
                                mi7Var32.K.a(z6, true);
                                mi7Var32.L.a(uh7Var7.q, true);
                                if (mi7Var32.r.e.size() > 0 && (message2 = ((qh7) mi7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                    boolean z7 = uh7Var7.q;
                                    messageMedia2.force_small_media = z7;
                                    messageMedia2.force_large_media = !z7;
                                }
                                if (mi7Var32.r.f.size() > 0 && (message = ((qh7) mi7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                    boolean z8 = uh7Var7.q;
                                    messageMedia.force_small_media = z8;
                                    messageMedia.force_large_media = !z8;
                                }
                                mi7Var32.i();
                                mi7Var32.b0 = true;
                                break;
                            }
                            break;
                        default:
                            uh7 uh7Var8 = mi7Var32.g0.d;
                            boolean z9 = uh7Var8.r;
                            uh7Var8.r = !z9;
                            mi7Var32.I.a(z9, true);
                            if (mi7Var32.r.e.size() > 0 && (message4 = ((qh7) mi7Var32.r.e.get(0)).k) != null) {
                                message4.invert_media = uh7Var8.r;
                            }
                            if (mi7Var32.r.f.size() > 0 && (message3 = ((qh7) mi7Var32.r.f.get(0)).k) != null) {
                                message3.invert_media = uh7Var8.r;
                            }
                            mi7Var32.i();
                            mi7Var32.b0 = true;
                            break;
                    }
                }
            });
            this.s.a(c8Var10, eff.o(-1, 48));
            c8 c8Var11 = new c8(1, si7Var.J, context, false, true);
            c8Var11.k(uo6.M0(2131751285, null), R.drawable.msg_delete, null);
            int i11 = d7c.k7;
            int i12 = d7c.j7;
            c8Var11.c(i11, i12);
            final byte b15 = 9;
            c8Var11.setOnClickListener(new View.OnClickListener(this) { // from class: zh7
                public final /* synthetic */ mi7 b;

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
                    mi7 mi7Var32 = this.b;
                    switch (b42) {
                        case 0:
                            mi7Var32.g0.d.d = null;
                            mi7Var32.e.e(false);
                            mi7Var32.g(false, false);
                            mi7Var32.s.getSwipeBack().b(true);
                            break;
                        case 1:
                            gi7 gi7Var2 = mi7Var32.e;
                            si7 si7Var2 = mi7Var32.g0;
                            if (mi7Var32.a(null) != null) {
                                if (gi7Var2.v - gi7Var2.u <= cq7.w1(si7Var2.x).r4.c2.f()) {
                                    m5c m5cVar = gi7Var2.W;
                                    qh7 a = mi7Var32.a(m5cVar != null ? ((dg2) m5cVar).getMessageObject() : null);
                                    uh7 uh7Var4 = si7Var2.d;
                                    int i52 = gi7Var2.u;
                                    uh7Var4.e = i52;
                                    int i62 = gi7Var2.v;
                                    uh7Var4.f = i62;
                                    uh7Var4.d = lx1.b(i52, i62, a);
                                    si7Var2.b();
                                    si7Var2.a(true);
                                    break;
                                } else {
                                    mi7Var32.f();
                                    break;
                                }
                            }
                            break;
                        case 2:
                            gi7 gi7Var3 = mi7Var32.e;
                            si7 si7Var3 = mi7Var32.g0;
                            uh7 uh7Var5 = si7Var3.d;
                            int i72 = si7Var3.x;
                            boolean z52 = si7Var3.b;
                            if (uh7Var5.d != null && !z52) {
                                uh7Var5.d = null;
                                gi7Var3.e(false);
                                mi7Var32.g(false, true);
                                mi7Var32.l(true);
                                break;
                            } else if (gi7Var3.v - gi7Var3.u <= cq7.w1(i72).r4.c2.f()) {
                                qh7 a2 = mi7Var32.a(null);
                                if (a2 != null) {
                                    if (!gi7Var3.w()) {
                                        uh7Var5.e = 0;
                                        int min = Math.min(cq7.w1(i72).r4.c2.f(), lx1.d(a2));
                                        uh7Var5.f = min;
                                        uh7Var5.d = lx1.b(uh7Var5.e, min, a2);
                                        View b52 = mi7Var32.b();
                                        if (b52 instanceof dg2) {
                                            gi7Var3.Z((dg2) b52, uh7Var5.e, uh7Var5.f);
                                        }
                                        if (!z52) {
                                            mi7Var32.s.getSwipeBack().e(mi7Var32.M);
                                        }
                                        mi7Var32.g(true, true);
                                        break;
                                    } else {
                                        uh7Var5.e = gi7Var3.u;
                                        uh7Var5.f = gi7Var3.v;
                                        m5c m5cVar2 = gi7Var3.W;
                                        uh7Var5.d = lx1.b(uh7Var5.e, uh7Var5.f, mi7Var32.a(m5cVar2 != null ? ((dg2) m5cVar2).getMessageObject() : null));
                                        si7Var3.b();
                                        si7Var3.a(true);
                                        break;
                                    }
                                }
                            } else {
                                mi7Var32.f();
                                break;
                            }
                            break;
                        case 3:
                            mi7Var32.g0.c(false);
                            break;
                        case 4:
                            mi7Var32.g0.c(false);
                            break;
                        case 5:
                            mi7Var32.g0.a(true);
                            break;
                        case 6:
                            si7 si7Var4 = mi7Var32.g0;
                            if (!si7Var4.b) {
                                fv1 fv1Var = (fv1) si7Var4;
                                fv1Var.a(true);
                                wx1 wx1Var = fv1Var.L;
                                wx1Var.J5 = null;
                                wx1Var.H5 = null;
                                wx1Var.B5.f(null, null, wx1Var.p6, null);
                                wx1Var.K6();
                                break;
                            } else {
                                fv1 fv1Var2 = (fv1) si7Var4;
                                fv1Var2.a(true);
                                wx1 wx1Var2 = fv1Var2.L;
                                wx1Var2.H5 = null;
                                wx1Var2.pc(wx1Var2.J5);
                                break;
                            }
                        case 7:
                            mi7Var32.g0.c(true);
                            break;
                        case 8:
                            mi7Var32.g0.a(true);
                            break;
                        case 9:
                            fv1 fv1Var3 = (fv1) mi7Var32.g0;
                            fv1Var3.a(true);
                            wx1 wx1Var3 = fv1Var3.L;
                            wx1Var3.B5.d(null, wx1Var3.p6);
                            wx1Var3.K6();
                            break;
                        case 10:
                            mi7Var32.g0.a(true);
                            break;
                        case 11:
                            fv1 fv1Var4 = (fv1) mi7Var32.g0;
                            fv1Var4.a(true);
                            wx1 wx1Var4 = fv1Var4.L;
                            wx1Var4.c6 = null;
                            ju1 ju1Var = wx1Var4.e0;
                            if (ju1Var != null) {
                                ju1Var.P3 = null;
                                ju1Var.Q3 = false;
                            }
                            uh7 uh7Var6 = wx1Var4.B5;
                            if (uh7Var6 != null) {
                                i42 = ((e) wx1Var4).currentAccount;
                                qh7 qh7Var = wx1Var4.J5;
                                uh7Var6.e(i42, null, null, qh7Var == wx1Var4.q4 ? null : qh7Var, wx1Var4.H5, wx1Var4.L5);
                            }
                            wx1Var4.K6();
                            break;
                        case 12:
                            uh7 uh7Var7 = mi7Var32.g0.d;
                            if (uh7Var7.o) {
                                boolean z6 = !uh7Var7.q;
                                uh7Var7.q = z6;
                                mi7Var32.K.a(z6, true);
                                mi7Var32.L.a(uh7Var7.q, true);
                                if (mi7Var32.r.e.size() > 0 && (message2 = ((qh7) mi7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                    boolean z7 = uh7Var7.q;
                                    messageMedia2.force_small_media = z7;
                                    messageMedia2.force_large_media = !z7;
                                }
                                if (mi7Var32.r.f.size() > 0 && (message = ((qh7) mi7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                    boolean z8 = uh7Var7.q;
                                    messageMedia.force_small_media = z8;
                                    messageMedia.force_large_media = !z8;
                                }
                                mi7Var32.i();
                                mi7Var32.b0 = true;
                                break;
                            }
                            break;
                        default:
                            uh7 uh7Var8 = mi7Var32.g0.d;
                            boolean z9 = uh7Var8.r;
                            uh7Var8.r = !z9;
                            mi7Var32.I.a(z9, true);
                            if (mi7Var32.r.e.size() > 0 && (message4 = ((qh7) mi7Var32.r.e.get(0)).k) != null) {
                                message4.invert_media = uh7Var8.r;
                            }
                            if (mi7Var32.r.f.size() > 0 && (message3 = ((qh7) mi7Var32.r.f.get(0)).k) != null) {
                                message3.invert_media = uh7Var8.r;
                            }
                            mi7Var32.i();
                            mi7Var32.b0 = true;
                            break;
                    }
                }
            });
            c8Var11.i(0.12f, i12);
            this.s.a(c8Var11, eff.o(-1, 48));
            ri7 ri7Var8 = ri7Var;
            ri7Var8.a(uh7Var.k, false);
            ri7 ri7Var9 = ri7Var2;
            mi7 mi7Var4 = this;
            ri7Var8.setOnClickListener(new ei7(this, z, context, ri7Var9, ri7Var8, (byte) 0));
            mi7Var = mi7Var4;
            if (ri7Var9 != null) {
                ri7Var9.setOnClickListener(new o75(mi7Var4, ri7Var9, ri7Var8, (byte) 8));
                mi7Var = mi7Var4;
            }
        }
        context2 = context;
        mi7Var2 = mi7Var;
        viewOutlineProvider = null;
        i2 = mi7Var2.a;
        if (i2 == 1) {
        }
        m = mi7Var2.e.m(context2);
        mi7Var2.d = m;
        m.setElevation(cn.M(8.0f));
        m.setOutlineProvider(viewOutlineProvider);
        if (m.getParent() instanceof ViewGroup) {
        }
        mi7Var2.addView(m, eff.d(-1, -1.0f, 51, 0.0f, a.getCurrentActionBarHeight() / cn.p, 0.0f, 0.0f));
        mi7Var2.e.Q(mi7Var2.f);
    }

    public final qh7 a(qh7 qh7Var) {
        lh7 lh7Var;
        uh7 uh7Var = this.g0.d;
        sh7 sh7Var = uh7Var.a;
        if (sh7Var == null) {
            return null;
        }
        LongSparseArray longSparseArray = sh7Var.d;
        if (longSparseArray == null || longSparseArray.size() <= 0 || (lh7Var = (lh7) uh7Var.a.d.valueAt(0)) == null) {
            return (qh7) uh7Var.a.e.get(0);
        }
        if (lh7Var.i) {
            if (qh7Var != null) {
                return qh7Var;
            }
            lx1 lx1Var = uh7Var.d;
            if (lx1Var != null) {
                return lx1Var.a;
            }
        }
        return lh7Var.h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final View b() {
        int i;
        View childAt;
        qh7 a = a(null);
        if (a != null) {
            while (true) {
                ew ewVar = this.f;
                if (i >= ewVar.getChildCount()) {
                    break;
                }
                childAt = ewVar.getChildAt(i);
                ww5 ww5Var = (ww5) childAt;
                i = (ww5Var.getMessageObject() == null || !(ww5Var.getMessageObject() == a || ww5Var.getMessageObject().i1() == a.i1())) ? i + 1 : 0;
            }
            return childAt;
        }
        return null;
    }

    public final lh7 c(qh7 qh7Var) {
        if (qh7Var.g1() == 0) {
            return null;
        }
        lh7 lh7Var = (lh7) this.r.d.get(qh7Var.g1());
        if (lh7Var == null || (lh7Var.d.size() > 1 && lh7Var.e(qh7Var) != null)) {
            return lh7Var;
        }
        return null;
    }

    public final boolean d(dg2 dg2Var) {
        qh7 a;
        if (dg2Var == null || dg2Var.getMessageObject() == null || (a = a(null)) == null) {
            return false;
        }
        return dg2Var.getMessageObject() == a || dg2Var.getMessageObject().i1() == a.i1();
    }

    public final void e(float f, int i) {
        boolean z = this.g0.w;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        yb1 yb1Var = this.b;
        yh7 yh7Var = this.c;
        if (z) {
            yh7Var.setTranslationY(0.0f);
            yb1Var.invalidateOutline();
            yb1Var.setTranslationY(0.0f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY(0.0f);
        } else {
            yh7Var.setTranslationY(i);
            yb1Var.invalidateOutline();
            yb1Var.setTranslationY(f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((f + yb1Var.getMeasuredHeight()) - cn.M(2.0f));
        }
        float x = yb1Var.getX();
        q5c q5cVar = this.d;
        q5cVar.setTranslationX(x);
        q5cVar.setTranslationY(yb1Var.getY());
    }

    public final void f() {
        si7 si7Var = this.g0;
        new b61(si7Var, si7Var.J).I(R.raw.error, uo6.M0(2131746001, null), uo6.M0(2131746000, null)).j();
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
        fi7 fi7Var = this.x;
        fi7 fi7Var2 = this.w;
        if (!z2) {
            if (fi7Var2 != null) {
                fi7Var2.setAlpha(!z ? 1.0f : 0.0f);
                fi7Var2.setVisibility(!z ? 0 : 4);
            }
            if (fi7Var != null) {
                fi7Var.setAlpha(z ? 1.0f : 0.0f);
                fi7Var.setVisibility(z ? 0 : 4);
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
        if (fi7Var2 != null) {
            fi7Var2.setVisibility(0);
            arrayList.add(ObjectAnimator.ofFloat(fi7Var2, (Property<fi7, Float>) property, !z ? 1.0f : 0.0f));
        }
        if (fi7Var != null) {
            fi7Var.setVisibility(0);
            arrayList.add(ObjectAnimator.ofFloat(fi7Var, (Property<fi7, Float>) property, z ? 1.0f : 0.0f));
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
        this.T.setInterpolator(k93.h);
        this.T.addListener(new wp4((byte) 13, this, z));
        this.T.start();
    }

    public final void h(dg2 dg2Var) {
        URLSpan uRLSpan;
        TLRPC.WebPage webPage;
        if (this.a == 2) {
            uh7 uh7Var = this.g0.d;
            if (!uh7Var.n && (uRLSpan = uh7Var.w) != null && (webPage = uh7Var.v) != null && !(webPage instanceof TLRPC.TL_webPagePending)) {
                dg2Var.F3(uRLSpan);
                return;
            }
        }
        dg2Var.F3(null);
    }

    public final void i() {
        int i;
        si7 si7Var = this.g0;
        uh7 uh7Var = si7Var.d;
        ii7 ii7Var = this.h;
        if (ii7Var.k()) {
            this.c0 = true;
            return;
        }
        for (int i2 = 0; i2 < this.r.f.size(); i2++) {
            qh7 qh7Var = (qh7) this.r.f.get(i2);
            qh7Var.M1 = true;
            qh7Var.i2 = si7Var.a;
            boolean z = uh7Var.k;
            TLRPC.Message message = qh7Var.k;
            if (z) {
                i = message.flags & (-5);
                message.flags = i;
                qh7Var.h2 = true;
            } else {
                i = message.flags | 4;
                message.flags = i;
                qh7Var.h2 = false;
            }
            if (this.a == 2) {
                TLRPC.WebPage webPage = uh7Var.v;
                if (webPage != null) {
                    TLRPC.MessageMedia messageMedia = message.media;
                    if (messageMedia == null || messageMedia.webpage != webPage) {
                        message.flags = i | 512;
                        message.media = new TLRPC.TL_messageMediaWebPage();
                        TLRPC.MessageMedia messageMedia2 = qh7Var.k.media;
                        messageMedia2.webpage = uh7Var.v;
                        boolean z2 = uh7Var.q;
                        messageMedia2.force_large_media = !z2;
                        messageMedia2.force_small_media = z2;
                        messageMedia2.manual = true;
                        qh7Var.y = null;
                        qh7Var.p0();
                        qh7Var.p0 = null;
                        qh7Var.q0 = null;
                        qh7Var.n0 = null;
                        qh7Var.o0 = null;
                        qh7Var.s0(true);
                        qh7Var.L(true);
                    }
                } else {
                    message.flags = i & (-513);
                    message.media = null;
                }
            }
            if (uh7Var.l) {
                qh7Var.z = null;
            } else {
                qh7Var.l0();
            }
            if (qh7Var.e4()) {
                th7 th7Var = (th7) qh7Var.k.media;
                th7Var.results.total_voters = uh7Var.l ? 0 : th7Var.a;
            }
        }
        for (int i3 = 0; i3 < this.r.h.size(); i3++) {
            ((TLRPC.PollAnswerVoters) this.r.h.get(i3)).chosen = !uh7Var.k;
        }
        for (int i4 = 0; i4 < this.r.d.size(); i4++) {
            ii7Var.U((lh7) this.r.d.valueAt(i4));
        }
        this.n.m(0, this.r.f.size());
    }

    public final void j() {
        final int i = this.V;
        final float f = this.W;
        si7 si7Var = this.g0;
        boolean z = si7Var.w;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        ew ewVar = this.f;
        if (z) {
            this.W = 0.0f;
            this.V = 0;
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationX(cn.M(8.0f) + ewVar.getMeasuredWidth());
        } else {
            int measuredHeight = ewVar.getMeasuredHeight();
            int i2 = 0;
            for (int i3 = 0; i3 < ewVar.getChildCount(); i3++) {
                View childAt = ewVar.getChildAt(i3);
                if (RecyclerView.U(childAt) != -1) {
                    measuredHeight = Math.min(measuredHeight, childAt.getTop());
                    i2++;
                }
            }
            sh7 sh7Var = this.r;
            if (sh7Var == null || i2 == 0 || i2 > sh7Var.f.size()) {
                this.V = 0;
            } else {
                int d = y50.d(4.0f, measuredHeight, 0);
                this.V = d;
                this.V = Math.min(((ewVar.getMeasuredHeight() - this.V) + d) - ((int) ((((cn.q.y - (Build.VERSION.SDK_INT >= 35 ? cn.n : 0)) * 0.8f) - this.d0) - cn.M(8.0f))), this.V);
            }
            float x = bs1.x(getMeasuredHeight() - cn.M(16.0f), (this.b.getMeasuredHeight() - this.V) + (this.d0 - cn.M(8.0f)), 2.0f, cn.M(8.0f)) - this.V;
            this.W = x;
            if (x > cn.M(8.0f)) {
                this.W = cn.M(8.0f);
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
        ValueAnimator valueAnimator = si7Var.h;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        si7Var.h = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ai7
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                float f3 = 1.0f - floatValue;
                mi7 mi7Var = mi7.this;
                int i5 = (int) ((mi7Var.V * floatValue) + (i * f3));
                mi7Var.a0 = i5;
                mi7Var.e((mi7Var.W * floatValue) + (f * f3), i5);
            }
        });
        si7Var.h.setDuration(250L);
        si7Var.h.setInterpolator(ff2.V);
        si7Var.h.addListener(new qo4((Object) this, (byte) 27));
        cn.h3(si7Var.H, 50L);
        this.a0 = i;
        e(f, i);
    }

    public final void k() {
        qh7 qh7Var;
        si7 si7Var = this.g0;
        uh7 uh7Var = si7Var.d;
        if (this.a == 0) {
            gi7 gi7Var = this.e;
            if (gi7Var.v - gi7Var.u <= cq7.w1(si7Var.x).r4.c2.f()) {
                m5c m5cVar = gi7Var.W;
                qh7 a = a(m5cVar != null ? ((dg2) m5cVar).getMessageObject() : null);
                if (uh7Var.d != null && gi7Var.w()) {
                    uh7Var.e = gi7Var.u;
                    uh7Var.f = gi7Var.v;
                    if (a != null) {
                        lx1 lx1Var = uh7Var.d;
                        if (lx1Var.m || (qh7Var = lx1Var.a) == null || qh7Var.i1() != a.i1()) {
                            uh7Var.d = lx1.b(uh7Var.e, uh7Var.f, a);
                            si7Var.b();
                        }
                    }
                }
                gi7Var.e(false);
            }
        }
    }

    public final void l(boolean z) {
        si7 si7Var = this.g0;
        TLRPC.User user = si7Var.n;
        uh7 uh7Var = si7Var.d;
        TLRPC.Chat chat = si7Var.r;
        yh7 yh7Var = this.c;
        int i = this.a;
        if (i == 1) {
            sh7 sh7Var = uh7Var.b;
            yh7Var.b(uo6.G(sh7Var == null ? 0 : sh7Var.g.size(), "PreviewForwardMessagesCount", new Object[0]), z);
            yh7Var.a(!uh7Var.h ? uh7Var.m ? user != null ? uo6.a0("ForwardPreviewSendersNameVisible", null, 2131750497, h03.m(0, user.first_name, user.last_name)) : (!fh2.T(chat) || chat.megagroup) ? uo6.M0(2131750495, null) : uo6.M0(2131750496, null) : user != null ? uo6.a0("ForwardPreviewSendersNameVisible", null, 2131750497, h03.m(0, user.first_name, user.last_name)) : (!fh2.T(chat) || chat.megagroup) ? uo6.M0(2131750498, null) : uo6.M0(2131750499, null) : !uh7Var.k ? user != null ? uo6.a0("ForwardPreviewSendersNameVisible", null, 2131750497, h03.m(0, user.first_name, user.last_name)) : (!fh2.T(chat) || chat.megagroup) ? uo6.M0(2131750495, null) : uo6.M0(2131750496, null) : user != null ? uo6.a0("ForwardPreviewSendersNameHidden", null, 2131750500, h03.m(0, user.first_name, user.last_name)) : (!fh2.T(chat) || chat.megagroup) ? uo6.M0(2131750498, null) : uo6.M0(2131750499, null), z);
        } else {
            if (i != 0) {
                if (i == 2) {
                    yh7Var.b(uo6.M0(2131748187, null), z);
                    yh7Var.a(uo6.M0(2131748188, null), z);
                    return;
                }
                return;
            }
            if (uh7Var.d == null || !uh7Var.a.j) {
                yh7Var.b(uo6.M0(2131748184, null), z);
                yh7Var.a(uh7Var.a.j ? uo6.M0(2131748185, null) : "", z);
            } else {
                yh7Var.b(uo6.M0(2131746446, null), z);
                yh7Var.a(uo6.M0(2131746445, null), z);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.a == 0) {
            cn.e0(this.f, new bi7(this, (byte) 0));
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
        si7 si7Var = this.g0;
        si7Var.w = z;
        this.d0 = 0;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0);
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(i, makeMeasureSpec);
        int i3 = this.d0;
        int measuredHeight = actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
        Rect rect = this.U;
        this.d0 = Math.max(i3, measuredHeight + rect.top + rect.bottom);
        ((ViewGroup.MarginLayoutParams) this.f.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        boolean z2 = si7Var.w;
        yb1 yb1Var = this.b;
        if (z2) {
            yb1Var.getLayoutParams().height = -1;
            ((ViewGroup.MarginLayoutParams) yb1Var.getLayoutParams()).topMargin = cn.M(8.0f);
            ((ViewGroup.MarginLayoutParams) yb1Var.getLayoutParams()).bottomMargin = cn.M(8.0f);
            yb1Var.getLayoutParams().width = (int) Math.min(View.MeasureSpec.getSize(i), Math.max(cn.M(340.0f), View.MeasureSpec.getSize(i) * 0.6f));
            actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams().height = -1;
        } else {
            ((ViewGroup.MarginLayoutParams) yb1Var.getLayoutParams()).topMargin = 0;
            ((ViewGroup.MarginLayoutParams) yb1Var.getLayoutParams()).bottomMargin = 0;
            yb1Var.getLayoutParams().height = (View.MeasureSpec.getSize(i2) - cn.M(6.0f)) - this.d0;
            if (yb1Var.getLayoutParams().height < View.MeasureSpec.getSize(i2) * 0.5f) {
                yb1Var.getLayoutParams().height = (int) (View.MeasureSpec.getSize(i2) * 0.5f);
            }
            yb1Var.getLayoutParams().width = -1;
            actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams().height = View.MeasureSpec.getSize(i2) - yb1Var.getLayoutParams().height;
        }
        int size = (View.MeasureSpec.getSize(i2) + View.MeasureSpec.getSize(i)) << 16;
        if (this.e0 != size) {
            for (int i4 = 0; i4 < this.r.f.size(); i4++) {
                qh7 qh7Var = (qh7) this.r.f.get(i4);
                qh7Var.e2 = si7Var.w ? yb1Var.getLayoutParams().width : View.MeasureSpec.getSize(i) - cn.M(16.0f);
                qh7Var.S1 = false;
                qh7Var.M1 = true;
                lt ltVar = this.n;
                if (ltVar != null) {
                    ltVar.f();
                }
            }
            this.O = true;
        }
        this.e0 = size;
        super.onMeasure(i, i2);
    }
}
