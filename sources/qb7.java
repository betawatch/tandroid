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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class qb7 extends FrameLayout {
    public static final /* synthetic */ int h0 = 0;
    public final a8 H;
    public final vb7 I;
    public final FrameLayout J;
    public final vb7 K;
    public final vb7 L;
    public final int M;
    public final w37 N;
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
    public final pa1 b;
    public boolean b0;
    public final db7 c;
    public boolean c0;
    public final nhe d;
    public int d0;
    public final lb7 e;
    public int e0;
    public final ov f;
    public boolean f0;
    public final /* synthetic */ wb7 g0;
    public final nb7 h;
    public final vs n;
    public za7 r;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout s;
    public final kb7 w;
    public final kb7 x;
    public final a8 y;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x06d3  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0701  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x06d8  */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4, types: [android.graphics.drawable.Drawable, java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6, types: [android.graphics.drawable.Drawable, java.lang.String, yje] */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r2v59, types: [a8, android.view.View] */
    /* JADX WARN: Type inference failed for: r2v60, types: [a8, android.view.View] */
    /* JADX WARN: Type inference failed for: r2v64, types: [a8, android.view.View] */
    /* JADX WARN: Type inference failed for: r2v65, types: [a8, android.view.View] */
    /* JADX WARN: Type inference failed for: r2v72, types: [a8, android.view.View, kb7] */
    /* JADX WARN: Type inference failed for: r2v73, types: [a8, android.view.View, kb7] */
    /* JADX WARN: Type inference failed for: r2v75, types: [org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout] */
    /* JADX WARN: Type inference failed for: r33v0, types: [android.view.KeyEvent$Callback, android.view.View, android.view.ViewGroup, android.widget.FrameLayout, java.lang.Object, qb7] */
    /* JADX WARN: Type inference failed for: r3v3, types: [android.view.View, android.view.ViewGroup, pa1, zua] */
    /* JADX WARN: Type inference failed for: r3v6, types: [kn0] */
    /* JADX WARN: Type inference failed for: r4v48, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17, types: [org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout] */
    /* JADX WARN: Type inference failed for: r8v18, types: [org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout] */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v9, types: [android.view.View, org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout] */
    /* JADX WARN: Type inference failed for: r9v9, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public qb7(wb7 wb7Var, Context context, int i) {
        super(r5);
        bb7 bb7Var;
        ViewOutlineProvider viewOutlineProvider;
        Context context2;
        qb7 qb7Var;
        boolean z;
        vb7 vb7Var;
        vb7 vb7Var2;
        qb7 qb7Var2;
        int i2;
        nhe m;
        Object obj;
        ?? r11;
        ?? r8;
        bb7 bb7Var2;
        boolean z2;
        ?? r112;
        Context context3 = context;
        this.g0 = wb7Var;
        byte b = 1;
        this.O = true;
        this.P = -1;
        this.Q = -1;
        final byte b2 = 0;
        this.R = false;
        this.U = new Rect();
        this.b0 = false;
        this.f0 = true;
        this.N = new w37((Object) context3, (byte) 26);
        this.a = i;
        setOnTouchListener(new b7(this, (byte) 10));
        ?? pa1Var = new pa1((byte) 6, context3, this);
        this.b = pa1Var;
        sb7 sb7Var = wb7Var.J;
        boolean z3 = wb7Var.b;
        bb7 bb7Var3 = wb7Var.d;
        Drawable m2 = ((wv1) sb7Var).m();
        if (((wv1) sb7Var).f == null) {
            int i3 = aje.a;
        }
        pa1Var.O(m2);
        pa1Var.setOccupyStatusBar(false);
        pa1Var.setOutlineProvider(new cn0(this, (byte) 7));
        pa1Var.setClipToOutline(true);
        pa1Var.setElevation(nm.M(4.0f));
        db7 db7Var = new db7(context3, sb7Var);
        this.c = db7Var;
        cke.h(aje.m8, sb7Var, db7Var);
        lb7 lb7Var = new lb7(this);
        this.e = lb7Var;
        lb7Var.D = new ys1(this, b);
        byte b3 = 29;
        ov ovVar = new ov(this, context3, sb7Var, b3);
        this.f = ovVar;
        nb7 nb7Var = new nb7(this, ovVar, sb7Var);
        this.h = nb7Var;
        ovVar.setItemAnimator(nb7Var);
        ovVar.setOnScrollListener(new eq2(this, b3));
        ovVar.setOnItemClickListener(new ob7(this));
        vs vsVar = new vs(this, (byte) 5);
        this.n = vsVar;
        ovVar.setAdapter(vsVar);
        ovVar.setPadding(0, nm.M(4.0f), 0, nm.M(4.0f));
        ea7 ea7Var = new ea7(this, b);
        ea7Var.O = new ts0(this, (byte) 11);
        ovVar.setClipToPadding(false);
        ovVar.setLayoutManager(ea7Var);
        ovVar.i(new tj3((byte) 9));
        pa1Var.addView(ovVar);
        addView(pa1Var, nqh.d(-1, 400.0f, 0, 8.0f, 0.0f, 8.0f, 0.0f));
        pa1Var.addView(db7Var, nqh.c(-2.0f, -1));
        ?? actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert2, 1, sb7Var, getContext());
        this.s = actionBarPopupWindow$ActionBarPopupWindowLayout;
        actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().setOnForegroundOpenFinished(new ib7(this, (byte) 1));
        in0 c = wb7Var.K.c(actionBarPopupWindow$ActionBarPopupWindowLayout, null, false);
        c.q(ksg.k(sb7Var));
        c.r(nm.M(8.0f));
        c.V.e = true;
        c.s(nm.M(12.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(c);
        addView(actionBarPopupWindow$ActionBarPopupWindowLayout, nqh.c(-2.0f, -2));
        if (i == 0) {
            za7 za7Var = bb7Var3.a;
            boolean z4 = bb7Var3.s;
            if (za7Var != null) {
                if (!za7Var.j || bb7Var3.i) {
                    obj = actionBarPopupWindow$ActionBarPopupWindowLayout;
                    r11 = 0;
                    bb7Var = bb7Var3;
                } else {
                    LinearLayout j = g59.j(context3, 1);
                    if (z3) {
                        bb7Var2 = bb7Var3;
                        z2 = true;
                        r112 = 0;
                    } else {
                        bb7Var2 = bb7Var3;
                        r112 = 0;
                        a8 a8Var = new a8(0, wb7Var.J, context3, true, false);
                        a8Var.k(ki6.M0(2131753710, null), R.drawable.msg_arrow_back, null);
                        a8Var.setOnClickListener(new View.OnClickListener(this) { // from class: eb7
                            public final /* synthetic */ qb7 b;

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
                                qb7 qb7Var3 = this.b;
                                switch (b4) {
                                    case 0:
                                        qb7Var3.g0.d.d = null;
                                        qb7Var3.e.e(false);
                                        qb7Var3.g(false, false);
                                        qb7Var3.s.getSwipeBack().b(true);
                                        break;
                                    case 1:
                                        lb7 lb7Var2 = qb7Var3.e;
                                        wb7 wb7Var2 = qb7Var3.g0;
                                        if (qb7Var3.a(null) != null) {
                                            if (lb7Var2.v - lb7Var2.u <= gj7.w1(wb7Var2.x).r4.d2.f()) {
                                                jhe jheVar = lb7Var2.W;
                                                xa7 a = qb7Var3.a(jheVar != null ? ((od2) jheVar).getMessageObject() : null);
                                                bb7 bb7Var4 = wb7Var2.d;
                                                int i5 = lb7Var2.u;
                                                bb7Var4.e = i5;
                                                int i6 = lb7Var2.v;
                                                bb7Var4.f = i6;
                                                bb7Var4.d = pv1.b(i5, i6, a);
                                                wb7Var2.b();
                                                wb7Var2.a(true);
                                                break;
                                            } else {
                                                qb7Var3.f();
                                                break;
                                            }
                                        }
                                        break;
                                    case 2:
                                        lb7 lb7Var3 = qb7Var3.e;
                                        wb7 wb7Var3 = qb7Var3.g0;
                                        bb7 bb7Var5 = wb7Var3.d;
                                        int i7 = wb7Var3.x;
                                        boolean z5 = wb7Var3.b;
                                        if (bb7Var5.d != null && !z5) {
                                            bb7Var5.d = null;
                                            lb7Var3.e(false);
                                            qb7Var3.g(false, true);
                                            qb7Var3.l(true);
                                            break;
                                        } else if (lb7Var3.v - lb7Var3.u <= gj7.w1(i7).r4.d2.f()) {
                                            xa7 a2 = qb7Var3.a(null);
                                            if (a2 != null) {
                                                if (!lb7Var3.w()) {
                                                    bb7Var5.e = 0;
                                                    int min = Math.min(gj7.w1(i7).r4.d2.f(), pv1.d(a2));
                                                    bb7Var5.f = min;
                                                    bb7Var5.d = pv1.b(bb7Var5.e, min, a2);
                                                    View b5 = qb7Var3.b();
                                                    if (b5 instanceof od2) {
                                                        lb7Var3.Z((od2) b5, bb7Var5.e, bb7Var5.f);
                                                    }
                                                    if (!z5) {
                                                        qb7Var3.s.getSwipeBack().e(qb7Var3.M);
                                                    }
                                                    qb7Var3.g(true, true);
                                                    break;
                                                } else {
                                                    bb7Var5.e = lb7Var3.u;
                                                    bb7Var5.f = lb7Var3.v;
                                                    jhe jheVar2 = lb7Var3.W;
                                                    bb7Var5.d = pv1.b(bb7Var5.e, bb7Var5.f, qb7Var3.a(jheVar2 != null ? ((od2) jheVar2).getMessageObject() : null));
                                                    wb7Var3.b();
                                                    wb7Var3.a(true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            qb7Var3.f();
                                            break;
                                        }
                                        break;
                                    case 3:
                                        qb7Var3.g0.c(false);
                                        break;
                                    case 4:
                                        qb7Var3.g0.c(false);
                                        break;
                                    case 5:
                                        qb7Var3.g0.a(true);
                                        break;
                                    case 6:
                                        wb7 wb7Var4 = qb7Var3.g0;
                                        if (!wb7Var4.b) {
                                            mt1 mt1Var = (mt1) wb7Var4;
                                            mt1Var.a(true);
                                            yv1 yv1Var = mt1Var.L;
                                            yv1Var.K5 = null;
                                            yv1Var.I5 = null;
                                            yv1Var.C5.f(null, null, yv1Var.q6, null);
                                            yv1Var.L6();
                                            break;
                                        } else {
                                            mt1 mt1Var2 = (mt1) wb7Var4;
                                            mt1Var2.a(true);
                                            yv1 yv1Var2 = mt1Var2.L;
                                            yv1Var2.I5 = null;
                                            yv1Var2.sc(yv1Var2.K5);
                                            break;
                                        }
                                    case 7:
                                        qb7Var3.g0.c(true);
                                        break;
                                    case 8:
                                        qb7Var3.g0.a(true);
                                        break;
                                    case 9:
                                        mt1 mt1Var3 = (mt1) qb7Var3.g0;
                                        mt1Var3.a(true);
                                        yv1 yv1Var3 = mt1Var3.L;
                                        yv1Var3.C5.d(null, yv1Var3.q6);
                                        yv1Var3.L6();
                                        break;
                                    case 10:
                                        qb7Var3.g0.a(true);
                                        break;
                                    case 11:
                                        mt1 mt1Var4 = (mt1) qb7Var3.g0;
                                        mt1Var4.a(true);
                                        yv1 yv1Var4 = mt1Var4.L;
                                        yv1Var4.d6 = null;
                                        rs1 rs1Var = yv1Var4.e0;
                                        if (rs1Var != null) {
                                            rs1Var.P3 = null;
                                            rs1Var.Q3 = false;
                                        }
                                        bb7 bb7Var6 = yv1Var4.C5;
                                        if (bb7Var6 != null) {
                                            i4 = ((e) yv1Var4).currentAccount;
                                            xa7 xa7Var = yv1Var4.K5;
                                            bb7Var6.e(i4, null, null, xa7Var == yv1Var4.q4 ? null : xa7Var, yv1Var4.I5, yv1Var4.M5);
                                        }
                                        yv1Var4.L6();
                                        break;
                                    case 12:
                                        bb7 bb7Var7 = qb7Var3.g0.d;
                                        if (bb7Var7.o) {
                                            boolean z6 = !bb7Var7.q;
                                            bb7Var7.q = z6;
                                            qb7Var3.K.a(z6, true);
                                            qb7Var3.L.a(bb7Var7.q, true);
                                            if (qb7Var3.r.e.size() > 0 && (message2 = ((xa7) qb7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                                boolean z7 = bb7Var7.q;
                                                messageMedia2.force_small_media = z7;
                                                messageMedia2.force_large_media = !z7;
                                            }
                                            if (qb7Var3.r.f.size() > 0 && (message = ((xa7) qb7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                                boolean z8 = bb7Var7.q;
                                                messageMedia.force_small_media = z8;
                                                messageMedia.force_large_media = !z8;
                                            }
                                            qb7Var3.i();
                                            qb7Var3.b0 = true;
                                            break;
                                        }
                                        break;
                                    default:
                                        bb7 bb7Var8 = qb7Var3.g0.d;
                                        boolean z9 = bb7Var8.r;
                                        bb7Var8.r = !z9;
                                        qb7Var3.I.a(z9, true);
                                        if (qb7Var3.r.e.size() > 0 && (message4 = ((xa7) qb7Var3.r.e.get(0)).k) != null) {
                                            message4.invert_media = bb7Var8.r;
                                        }
                                        if (qb7Var3.r.f.size() > 0 && (message3 = ((xa7) qb7Var3.r.f.get(0)).k) != null) {
                                            message3.invert_media = bb7Var8.r;
                                        }
                                        qb7Var3.i();
                                        qb7Var3.b0 = true;
                                        break;
                                }
                            }
                        });
                        j.addView(a8Var, nqh.o(-1, 48));
                        j8 j8Var = new j8(context3, sb7Var);
                        cke.i(j8Var, cke.K(0.06f, aje.y8), sb7Var);
                        j8Var.setTag(R.id.fit_width_tag, 1);
                        j.addView(j8Var, nqh.o(-1, 8));
                        a8 a8Var2 = new a8(0, wb7Var.J, context3, false, true);
                        a8Var2.k(ki6.M0(2131745994, null), R.drawable.menu_quote_specific, null);
                        z2 = true;
                        final boolean z5 = true ? 1 : 0;
                        a8Var2.setOnClickListener(new View.OnClickListener(this) { // from class: eb7
                            public final /* synthetic */ qb7 b;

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
                                qb7 qb7Var3 = this.b;
                                switch (b4) {
                                    case 0:
                                        qb7Var3.g0.d.d = null;
                                        qb7Var3.e.e(false);
                                        qb7Var3.g(false, false);
                                        qb7Var3.s.getSwipeBack().b(true);
                                        break;
                                    case 1:
                                        lb7 lb7Var2 = qb7Var3.e;
                                        wb7 wb7Var2 = qb7Var3.g0;
                                        if (qb7Var3.a(null) != null) {
                                            if (lb7Var2.v - lb7Var2.u <= gj7.w1(wb7Var2.x).r4.d2.f()) {
                                                jhe jheVar = lb7Var2.W;
                                                xa7 a = qb7Var3.a(jheVar != null ? ((od2) jheVar).getMessageObject() : null);
                                                bb7 bb7Var4 = wb7Var2.d;
                                                int i5 = lb7Var2.u;
                                                bb7Var4.e = i5;
                                                int i6 = lb7Var2.v;
                                                bb7Var4.f = i6;
                                                bb7Var4.d = pv1.b(i5, i6, a);
                                                wb7Var2.b();
                                                wb7Var2.a(true);
                                                break;
                                            } else {
                                                qb7Var3.f();
                                                break;
                                            }
                                        }
                                        break;
                                    case 2:
                                        lb7 lb7Var3 = qb7Var3.e;
                                        wb7 wb7Var3 = qb7Var3.g0;
                                        bb7 bb7Var5 = wb7Var3.d;
                                        int i7 = wb7Var3.x;
                                        boolean z52 = wb7Var3.b;
                                        if (bb7Var5.d != null && !z52) {
                                            bb7Var5.d = null;
                                            lb7Var3.e(false);
                                            qb7Var3.g(false, true);
                                            qb7Var3.l(true);
                                            break;
                                        } else if (lb7Var3.v - lb7Var3.u <= gj7.w1(i7).r4.d2.f()) {
                                            xa7 a2 = qb7Var3.a(null);
                                            if (a2 != null) {
                                                if (!lb7Var3.w()) {
                                                    bb7Var5.e = 0;
                                                    int min = Math.min(gj7.w1(i7).r4.d2.f(), pv1.d(a2));
                                                    bb7Var5.f = min;
                                                    bb7Var5.d = pv1.b(bb7Var5.e, min, a2);
                                                    View b5 = qb7Var3.b();
                                                    if (b5 instanceof od2) {
                                                        lb7Var3.Z((od2) b5, bb7Var5.e, bb7Var5.f);
                                                    }
                                                    if (!z52) {
                                                        qb7Var3.s.getSwipeBack().e(qb7Var3.M);
                                                    }
                                                    qb7Var3.g(true, true);
                                                    break;
                                                } else {
                                                    bb7Var5.e = lb7Var3.u;
                                                    bb7Var5.f = lb7Var3.v;
                                                    jhe jheVar2 = lb7Var3.W;
                                                    bb7Var5.d = pv1.b(bb7Var5.e, bb7Var5.f, qb7Var3.a(jheVar2 != null ? ((od2) jheVar2).getMessageObject() : null));
                                                    wb7Var3.b();
                                                    wb7Var3.a(true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            qb7Var3.f();
                                            break;
                                        }
                                        break;
                                    case 3:
                                        qb7Var3.g0.c(false);
                                        break;
                                    case 4:
                                        qb7Var3.g0.c(false);
                                        break;
                                    case 5:
                                        qb7Var3.g0.a(true);
                                        break;
                                    case 6:
                                        wb7 wb7Var4 = qb7Var3.g0;
                                        if (!wb7Var4.b) {
                                            mt1 mt1Var = (mt1) wb7Var4;
                                            mt1Var.a(true);
                                            yv1 yv1Var = mt1Var.L;
                                            yv1Var.K5 = null;
                                            yv1Var.I5 = null;
                                            yv1Var.C5.f(null, null, yv1Var.q6, null);
                                            yv1Var.L6();
                                            break;
                                        } else {
                                            mt1 mt1Var2 = (mt1) wb7Var4;
                                            mt1Var2.a(true);
                                            yv1 yv1Var2 = mt1Var2.L;
                                            yv1Var2.I5 = null;
                                            yv1Var2.sc(yv1Var2.K5);
                                            break;
                                        }
                                    case 7:
                                        qb7Var3.g0.c(true);
                                        break;
                                    case 8:
                                        qb7Var3.g0.a(true);
                                        break;
                                    case 9:
                                        mt1 mt1Var3 = (mt1) qb7Var3.g0;
                                        mt1Var3.a(true);
                                        yv1 yv1Var3 = mt1Var3.L;
                                        yv1Var3.C5.d(null, yv1Var3.q6);
                                        yv1Var3.L6();
                                        break;
                                    case 10:
                                        qb7Var3.g0.a(true);
                                        break;
                                    case 11:
                                        mt1 mt1Var4 = (mt1) qb7Var3.g0;
                                        mt1Var4.a(true);
                                        yv1 yv1Var4 = mt1Var4.L;
                                        yv1Var4.d6 = null;
                                        rs1 rs1Var = yv1Var4.e0;
                                        if (rs1Var != null) {
                                            rs1Var.P3 = null;
                                            rs1Var.Q3 = false;
                                        }
                                        bb7 bb7Var6 = yv1Var4.C5;
                                        if (bb7Var6 != null) {
                                            i4 = ((e) yv1Var4).currentAccount;
                                            xa7 xa7Var = yv1Var4.K5;
                                            bb7Var6.e(i4, null, null, xa7Var == yv1Var4.q4 ? null : xa7Var, yv1Var4.I5, yv1Var4.M5);
                                        }
                                        yv1Var4.L6();
                                        break;
                                    case 12:
                                        bb7 bb7Var7 = qb7Var3.g0.d;
                                        if (bb7Var7.o) {
                                            boolean z6 = !bb7Var7.q;
                                            bb7Var7.q = z6;
                                            qb7Var3.K.a(z6, true);
                                            qb7Var3.L.a(bb7Var7.q, true);
                                            if (qb7Var3.r.e.size() > 0 && (message2 = ((xa7) qb7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                                boolean z7 = bb7Var7.q;
                                                messageMedia2.force_small_media = z7;
                                                messageMedia2.force_large_media = !z7;
                                            }
                                            if (qb7Var3.r.f.size() > 0 && (message = ((xa7) qb7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                                boolean z8 = bb7Var7.q;
                                                messageMedia.force_small_media = z8;
                                                messageMedia.force_large_media = !z8;
                                            }
                                            qb7Var3.i();
                                            qb7Var3.b0 = true;
                                            break;
                                        }
                                        break;
                                    default:
                                        bb7 bb7Var8 = qb7Var3.g0.d;
                                        boolean z9 = bb7Var8.r;
                                        bb7Var8.r = !z9;
                                        qb7Var3.I.a(z9, true);
                                        if (qb7Var3.r.e.size() > 0 && (message4 = ((xa7) qb7Var3.r.e.get(0)).k) != null) {
                                            message4.invert_media = bb7Var8.r;
                                        }
                                        if (qb7Var3.r.f.size() > 0 && (message3 = ((xa7) qb7Var3.r.f.get(0)).k) != null) {
                                            message3.invert_media = bb7Var8.r;
                                        }
                                        qb7Var3.i();
                                        qb7Var3.b0 = true;
                                        break;
                                }
                            }
                        });
                        j.addView(a8Var2, nqh.o(-1, 48));
                    }
                    this.M = actionBarPopupWindow$ActionBarPopupWindowLayout.b(j);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().setStickToRight(z2);
                    ?? frameLayout = new FrameLayout(context3);
                    ?? kb7Var = new kb7(context, 1, true, false, wb7Var.J, (byte) 0);
                    this.w = kb7Var;
                    kb7Var.k(ki6.M0(z3 ? 2131745994 : 2131745209, r112), R.drawable.menu_select_quote, r112);
                    ?? kb7Var2 = new kb7(context, 1, true, false, wb7Var.J, (byte) 1);
                    context3 = context;
                    this.x = kb7Var2;
                    kb7Var2.k(ki6.M0(2131751995, r112), R.drawable.menu_quote_delete, r112);
                    int i4 = aje.C5;
                    wu9 W = aje.W(aje.u0(i4, sb7Var), 6, 0);
                    yje M = cke.M(i4);
                    frameLayout.setBackground(W);
                    cke.j(frameLayout, W, r112, M, sb7Var);
                    final byte b4 = 2;
                    frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: eb7
                        public final /* synthetic */ qb7 b;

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
                            qb7 qb7Var3 = this.b;
                            switch (b42) {
                                case 0:
                                    qb7Var3.g0.d.d = null;
                                    qb7Var3.e.e(false);
                                    qb7Var3.g(false, false);
                                    qb7Var3.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    lb7 lb7Var2 = qb7Var3.e;
                                    wb7 wb7Var2 = qb7Var3.g0;
                                    if (qb7Var3.a(null) != null) {
                                        if (lb7Var2.v - lb7Var2.u <= gj7.w1(wb7Var2.x).r4.d2.f()) {
                                            jhe jheVar = lb7Var2.W;
                                            xa7 a = qb7Var3.a(jheVar != null ? ((od2) jheVar).getMessageObject() : null);
                                            bb7 bb7Var4 = wb7Var2.d;
                                            int i5 = lb7Var2.u;
                                            bb7Var4.e = i5;
                                            int i6 = lb7Var2.v;
                                            bb7Var4.f = i6;
                                            bb7Var4.d = pv1.b(i5, i6, a);
                                            wb7Var2.b();
                                            wb7Var2.a(true);
                                            break;
                                        } else {
                                            qb7Var3.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    lb7 lb7Var3 = qb7Var3.e;
                                    wb7 wb7Var3 = qb7Var3.g0;
                                    bb7 bb7Var5 = wb7Var3.d;
                                    int i7 = wb7Var3.x;
                                    boolean z52 = wb7Var3.b;
                                    if (bb7Var5.d != null && !z52) {
                                        bb7Var5.d = null;
                                        lb7Var3.e(false);
                                        qb7Var3.g(false, true);
                                        qb7Var3.l(true);
                                        break;
                                    } else if (lb7Var3.v - lb7Var3.u <= gj7.w1(i7).r4.d2.f()) {
                                        xa7 a2 = qb7Var3.a(null);
                                        if (a2 != null) {
                                            if (!lb7Var3.w()) {
                                                bb7Var5.e = 0;
                                                int min = Math.min(gj7.w1(i7).r4.d2.f(), pv1.d(a2));
                                                bb7Var5.f = min;
                                                bb7Var5.d = pv1.b(bb7Var5.e, min, a2);
                                                View b5 = qb7Var3.b();
                                                if (b5 instanceof od2) {
                                                    lb7Var3.Z((od2) b5, bb7Var5.e, bb7Var5.f);
                                                }
                                                if (!z52) {
                                                    qb7Var3.s.getSwipeBack().e(qb7Var3.M);
                                                }
                                                qb7Var3.g(true, true);
                                                break;
                                            } else {
                                                bb7Var5.e = lb7Var3.u;
                                                bb7Var5.f = lb7Var3.v;
                                                jhe jheVar2 = lb7Var3.W;
                                                bb7Var5.d = pv1.b(bb7Var5.e, bb7Var5.f, qb7Var3.a(jheVar2 != null ? ((od2) jheVar2).getMessageObject() : null));
                                                wb7Var3.b();
                                                wb7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        qb7Var3.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    qb7Var3.g0.c(false);
                                    break;
                                case 4:
                                    qb7Var3.g0.c(false);
                                    break;
                                case 5:
                                    qb7Var3.g0.a(true);
                                    break;
                                case 6:
                                    wb7 wb7Var4 = qb7Var3.g0;
                                    if (!wb7Var4.b) {
                                        mt1 mt1Var = (mt1) wb7Var4;
                                        mt1Var.a(true);
                                        yv1 yv1Var = mt1Var.L;
                                        yv1Var.K5 = null;
                                        yv1Var.I5 = null;
                                        yv1Var.C5.f(null, null, yv1Var.q6, null);
                                        yv1Var.L6();
                                        break;
                                    } else {
                                        mt1 mt1Var2 = (mt1) wb7Var4;
                                        mt1Var2.a(true);
                                        yv1 yv1Var2 = mt1Var2.L;
                                        yv1Var2.I5 = null;
                                        yv1Var2.sc(yv1Var2.K5);
                                        break;
                                    }
                                case 7:
                                    qb7Var3.g0.c(true);
                                    break;
                                case 8:
                                    qb7Var3.g0.a(true);
                                    break;
                                case 9:
                                    mt1 mt1Var3 = (mt1) qb7Var3.g0;
                                    mt1Var3.a(true);
                                    yv1 yv1Var3 = mt1Var3.L;
                                    yv1Var3.C5.d(null, yv1Var3.q6);
                                    yv1Var3.L6();
                                    break;
                                case 10:
                                    qb7Var3.g0.a(true);
                                    break;
                                case 11:
                                    mt1 mt1Var4 = (mt1) qb7Var3.g0;
                                    mt1Var4.a(true);
                                    yv1 yv1Var4 = mt1Var4.L;
                                    yv1Var4.d6 = null;
                                    rs1 rs1Var = yv1Var4.e0;
                                    if (rs1Var != null) {
                                        rs1Var.P3 = null;
                                        rs1Var.Q3 = false;
                                    }
                                    bb7 bb7Var6 = yv1Var4.C5;
                                    if (bb7Var6 != null) {
                                        i42 = ((e) yv1Var4).currentAccount;
                                        xa7 xa7Var = yv1Var4.K5;
                                        bb7Var6.e(i42, null, null, xa7Var == yv1Var4.q4 ? null : xa7Var, yv1Var4.I5, yv1Var4.M5);
                                    }
                                    yv1Var4.L6();
                                    break;
                                case 12:
                                    bb7 bb7Var7 = qb7Var3.g0.d;
                                    if (bb7Var7.o) {
                                        boolean z6 = !bb7Var7.q;
                                        bb7Var7.q = z6;
                                        qb7Var3.K.a(z6, true);
                                        qb7Var3.L.a(bb7Var7.q, true);
                                        if (qb7Var3.r.e.size() > 0 && (message2 = ((xa7) qb7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z7 = bb7Var7.q;
                                            messageMedia2.force_small_media = z7;
                                            messageMedia2.force_large_media = !z7;
                                        }
                                        if (qb7Var3.r.f.size() > 0 && (message = ((xa7) qb7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z8 = bb7Var7.q;
                                            messageMedia.force_small_media = z8;
                                            messageMedia.force_large_media = !z8;
                                        }
                                        qb7Var3.i();
                                        qb7Var3.b0 = true;
                                        break;
                                    }
                                    break;
                                default:
                                    bb7 bb7Var8 = qb7Var3.g0.d;
                                    boolean z9 = bb7Var8.r;
                                    bb7Var8.r = !z9;
                                    qb7Var3.I.a(z9, true);
                                    if (qb7Var3.r.e.size() > 0 && (message4 = ((xa7) qb7Var3.r.e.get(0)).k) != null) {
                                        message4.invert_media = bb7Var8.r;
                                    }
                                    if (qb7Var3.r.f.size() > 0 && (message3 = ((xa7) qb7Var3.r.f.get(0)).k) != null) {
                                        message3.invert_media = bb7Var8.r;
                                    }
                                    qb7Var3.i();
                                    qb7Var3.b0 = true;
                                    break;
                            }
                        }
                    });
                    frameLayout.addView(kb7Var, nqh.c(48.0f, -1));
                    frameLayout.addView(kb7Var2, nqh.c(48.0f, -1));
                    ?? r2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                    r2.a(frameLayout, nqh.o(-1, 48));
                    bb7Var = bb7Var2;
                    obj = r2;
                    r11 = r112;
                }
                if (bb7Var.t || z4 || bb7Var.u) {
                    r8 = obj;
                } else {
                    ?? frameLayout2 = new FrameLayout(context3);
                    ?? r82 = obj;
                    ?? a8Var3 = new a8(1, wb7Var.J, context3, false, false);
                    this.y = a8Var3;
                    a8Var3.k(ki6.M0(2131745815, r11), R.drawable.msg_forward_replace, r11);
                    final byte b5 = 3;
                    a8Var3.setOnClickListener(new View.OnClickListener(this) { // from class: eb7
                        public final /* synthetic */ qb7 b;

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
                            qb7 qb7Var3 = this.b;
                            switch (b42) {
                                case 0:
                                    qb7Var3.g0.d.d = null;
                                    qb7Var3.e.e(false);
                                    qb7Var3.g(false, false);
                                    qb7Var3.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    lb7 lb7Var2 = qb7Var3.e;
                                    wb7 wb7Var2 = qb7Var3.g0;
                                    if (qb7Var3.a(null) != null) {
                                        if (lb7Var2.v - lb7Var2.u <= gj7.w1(wb7Var2.x).r4.d2.f()) {
                                            jhe jheVar = lb7Var2.W;
                                            xa7 a = qb7Var3.a(jheVar != null ? ((od2) jheVar).getMessageObject() : null);
                                            bb7 bb7Var4 = wb7Var2.d;
                                            int i5 = lb7Var2.u;
                                            bb7Var4.e = i5;
                                            int i6 = lb7Var2.v;
                                            bb7Var4.f = i6;
                                            bb7Var4.d = pv1.b(i5, i6, a);
                                            wb7Var2.b();
                                            wb7Var2.a(true);
                                            break;
                                        } else {
                                            qb7Var3.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    lb7 lb7Var3 = qb7Var3.e;
                                    wb7 wb7Var3 = qb7Var3.g0;
                                    bb7 bb7Var5 = wb7Var3.d;
                                    int i7 = wb7Var3.x;
                                    boolean z52 = wb7Var3.b;
                                    if (bb7Var5.d != null && !z52) {
                                        bb7Var5.d = null;
                                        lb7Var3.e(false);
                                        qb7Var3.g(false, true);
                                        qb7Var3.l(true);
                                        break;
                                    } else if (lb7Var3.v - lb7Var3.u <= gj7.w1(i7).r4.d2.f()) {
                                        xa7 a2 = qb7Var3.a(null);
                                        if (a2 != null) {
                                            if (!lb7Var3.w()) {
                                                bb7Var5.e = 0;
                                                int min = Math.min(gj7.w1(i7).r4.d2.f(), pv1.d(a2));
                                                bb7Var5.f = min;
                                                bb7Var5.d = pv1.b(bb7Var5.e, min, a2);
                                                View b52 = qb7Var3.b();
                                                if (b52 instanceof od2) {
                                                    lb7Var3.Z((od2) b52, bb7Var5.e, bb7Var5.f);
                                                }
                                                if (!z52) {
                                                    qb7Var3.s.getSwipeBack().e(qb7Var3.M);
                                                }
                                                qb7Var3.g(true, true);
                                                break;
                                            } else {
                                                bb7Var5.e = lb7Var3.u;
                                                bb7Var5.f = lb7Var3.v;
                                                jhe jheVar2 = lb7Var3.W;
                                                bb7Var5.d = pv1.b(bb7Var5.e, bb7Var5.f, qb7Var3.a(jheVar2 != null ? ((od2) jheVar2).getMessageObject() : null));
                                                wb7Var3.b();
                                                wb7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        qb7Var3.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    qb7Var3.g0.c(false);
                                    break;
                                case 4:
                                    qb7Var3.g0.c(false);
                                    break;
                                case 5:
                                    qb7Var3.g0.a(true);
                                    break;
                                case 6:
                                    wb7 wb7Var4 = qb7Var3.g0;
                                    if (!wb7Var4.b) {
                                        mt1 mt1Var = (mt1) wb7Var4;
                                        mt1Var.a(true);
                                        yv1 yv1Var = mt1Var.L;
                                        yv1Var.K5 = null;
                                        yv1Var.I5 = null;
                                        yv1Var.C5.f(null, null, yv1Var.q6, null);
                                        yv1Var.L6();
                                        break;
                                    } else {
                                        mt1 mt1Var2 = (mt1) wb7Var4;
                                        mt1Var2.a(true);
                                        yv1 yv1Var2 = mt1Var2.L;
                                        yv1Var2.I5 = null;
                                        yv1Var2.sc(yv1Var2.K5);
                                        break;
                                    }
                                case 7:
                                    qb7Var3.g0.c(true);
                                    break;
                                case 8:
                                    qb7Var3.g0.a(true);
                                    break;
                                case 9:
                                    mt1 mt1Var3 = (mt1) qb7Var3.g0;
                                    mt1Var3.a(true);
                                    yv1 yv1Var3 = mt1Var3.L;
                                    yv1Var3.C5.d(null, yv1Var3.q6);
                                    yv1Var3.L6();
                                    break;
                                case 10:
                                    qb7Var3.g0.a(true);
                                    break;
                                case 11:
                                    mt1 mt1Var4 = (mt1) qb7Var3.g0;
                                    mt1Var4.a(true);
                                    yv1 yv1Var4 = mt1Var4.L;
                                    yv1Var4.d6 = null;
                                    rs1 rs1Var = yv1Var4.e0;
                                    if (rs1Var != null) {
                                        rs1Var.P3 = null;
                                        rs1Var.Q3 = false;
                                    }
                                    bb7 bb7Var6 = yv1Var4.C5;
                                    if (bb7Var6 != null) {
                                        i42 = ((e) yv1Var4).currentAccount;
                                        xa7 xa7Var = yv1Var4.K5;
                                        bb7Var6.e(i42, null, null, xa7Var == yv1Var4.q4 ? null : xa7Var, yv1Var4.I5, yv1Var4.M5);
                                    }
                                    yv1Var4.L6();
                                    break;
                                case 12:
                                    bb7 bb7Var7 = qb7Var3.g0.d;
                                    if (bb7Var7.o) {
                                        boolean z6 = !bb7Var7.q;
                                        bb7Var7.q = z6;
                                        qb7Var3.K.a(z6, true);
                                        qb7Var3.L.a(bb7Var7.q, true);
                                        if (qb7Var3.r.e.size() > 0 && (message2 = ((xa7) qb7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z7 = bb7Var7.q;
                                            messageMedia2.force_small_media = z7;
                                            messageMedia2.force_large_media = !z7;
                                        }
                                        if (qb7Var3.r.f.size() > 0 && (message = ((xa7) qb7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z8 = bb7Var7.q;
                                            messageMedia.force_small_media = z8;
                                            messageMedia.force_large_media = !z8;
                                        }
                                        qb7Var3.i();
                                        qb7Var3.b0 = true;
                                        break;
                                    }
                                    break;
                                default:
                                    bb7 bb7Var8 = qb7Var3.g0.d;
                                    boolean z9 = bb7Var8.r;
                                    bb7Var8.r = !z9;
                                    qb7Var3.I.a(z9, true);
                                    if (qb7Var3.r.e.size() > 0 && (message4 = ((xa7) qb7Var3.r.e.get(0)).k) != null) {
                                        message4.invert_media = bb7Var8.r;
                                    }
                                    if (qb7Var3.r.f.size() > 0 && (message3 = ((xa7) qb7Var3.r.f.get(0)).k) != null) {
                                        message3.invert_media = bb7Var8.r;
                                    }
                                    qb7Var3.i();
                                    qb7Var3.b0 = true;
                                    break;
                            }
                        }
                    });
                    context3 = context;
                    ?? a8Var4 = new a8(1, wb7Var.J, context3, false, false);
                    this.H = a8Var4;
                    a8Var4.k(ki6.M0(2131745992, r11), R.drawable.msg_forward_replace, r11);
                    final byte b6 = 4;
                    a8Var4.setOnClickListener(new View.OnClickListener(this) { // from class: eb7
                        public final /* synthetic */ qb7 b;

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
                            qb7 qb7Var3 = this.b;
                            switch (b42) {
                                case 0:
                                    qb7Var3.g0.d.d = null;
                                    qb7Var3.e.e(false);
                                    qb7Var3.g(false, false);
                                    qb7Var3.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    lb7 lb7Var2 = qb7Var3.e;
                                    wb7 wb7Var2 = qb7Var3.g0;
                                    if (qb7Var3.a(null) != null) {
                                        if (lb7Var2.v - lb7Var2.u <= gj7.w1(wb7Var2.x).r4.d2.f()) {
                                            jhe jheVar = lb7Var2.W;
                                            xa7 a = qb7Var3.a(jheVar != null ? ((od2) jheVar).getMessageObject() : null);
                                            bb7 bb7Var4 = wb7Var2.d;
                                            int i5 = lb7Var2.u;
                                            bb7Var4.e = i5;
                                            int i6 = lb7Var2.v;
                                            bb7Var4.f = i6;
                                            bb7Var4.d = pv1.b(i5, i6, a);
                                            wb7Var2.b();
                                            wb7Var2.a(true);
                                            break;
                                        } else {
                                            qb7Var3.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    lb7 lb7Var3 = qb7Var3.e;
                                    wb7 wb7Var3 = qb7Var3.g0;
                                    bb7 bb7Var5 = wb7Var3.d;
                                    int i7 = wb7Var3.x;
                                    boolean z52 = wb7Var3.b;
                                    if (bb7Var5.d != null && !z52) {
                                        bb7Var5.d = null;
                                        lb7Var3.e(false);
                                        qb7Var3.g(false, true);
                                        qb7Var3.l(true);
                                        break;
                                    } else if (lb7Var3.v - lb7Var3.u <= gj7.w1(i7).r4.d2.f()) {
                                        xa7 a2 = qb7Var3.a(null);
                                        if (a2 != null) {
                                            if (!lb7Var3.w()) {
                                                bb7Var5.e = 0;
                                                int min = Math.min(gj7.w1(i7).r4.d2.f(), pv1.d(a2));
                                                bb7Var5.f = min;
                                                bb7Var5.d = pv1.b(bb7Var5.e, min, a2);
                                                View b52 = qb7Var3.b();
                                                if (b52 instanceof od2) {
                                                    lb7Var3.Z((od2) b52, bb7Var5.e, bb7Var5.f);
                                                }
                                                if (!z52) {
                                                    qb7Var3.s.getSwipeBack().e(qb7Var3.M);
                                                }
                                                qb7Var3.g(true, true);
                                                break;
                                            } else {
                                                bb7Var5.e = lb7Var3.u;
                                                bb7Var5.f = lb7Var3.v;
                                                jhe jheVar2 = lb7Var3.W;
                                                bb7Var5.d = pv1.b(bb7Var5.e, bb7Var5.f, qb7Var3.a(jheVar2 != null ? ((od2) jheVar2).getMessageObject() : null));
                                                wb7Var3.b();
                                                wb7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        qb7Var3.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    qb7Var3.g0.c(false);
                                    break;
                                case 4:
                                    qb7Var3.g0.c(false);
                                    break;
                                case 5:
                                    qb7Var3.g0.a(true);
                                    break;
                                case 6:
                                    wb7 wb7Var4 = qb7Var3.g0;
                                    if (!wb7Var4.b) {
                                        mt1 mt1Var = (mt1) wb7Var4;
                                        mt1Var.a(true);
                                        yv1 yv1Var = mt1Var.L;
                                        yv1Var.K5 = null;
                                        yv1Var.I5 = null;
                                        yv1Var.C5.f(null, null, yv1Var.q6, null);
                                        yv1Var.L6();
                                        break;
                                    } else {
                                        mt1 mt1Var2 = (mt1) wb7Var4;
                                        mt1Var2.a(true);
                                        yv1 yv1Var2 = mt1Var2.L;
                                        yv1Var2.I5 = null;
                                        yv1Var2.sc(yv1Var2.K5);
                                        break;
                                    }
                                case 7:
                                    qb7Var3.g0.c(true);
                                    break;
                                case 8:
                                    qb7Var3.g0.a(true);
                                    break;
                                case 9:
                                    mt1 mt1Var3 = (mt1) qb7Var3.g0;
                                    mt1Var3.a(true);
                                    yv1 yv1Var3 = mt1Var3.L;
                                    yv1Var3.C5.d(null, yv1Var3.q6);
                                    yv1Var3.L6();
                                    break;
                                case 10:
                                    qb7Var3.g0.a(true);
                                    break;
                                case 11:
                                    mt1 mt1Var4 = (mt1) qb7Var3.g0;
                                    mt1Var4.a(true);
                                    yv1 yv1Var4 = mt1Var4.L;
                                    yv1Var4.d6 = null;
                                    rs1 rs1Var = yv1Var4.e0;
                                    if (rs1Var != null) {
                                        rs1Var.P3 = null;
                                        rs1Var.Q3 = false;
                                    }
                                    bb7 bb7Var6 = yv1Var4.C5;
                                    if (bb7Var6 != null) {
                                        i42 = ((e) yv1Var4).currentAccount;
                                        xa7 xa7Var = yv1Var4.K5;
                                        bb7Var6.e(i42, null, null, xa7Var == yv1Var4.q4 ? null : xa7Var, yv1Var4.I5, yv1Var4.M5);
                                    }
                                    yv1Var4.L6();
                                    break;
                                case 12:
                                    bb7 bb7Var7 = qb7Var3.g0.d;
                                    if (bb7Var7.o) {
                                        boolean z6 = !bb7Var7.q;
                                        bb7Var7.q = z6;
                                        qb7Var3.K.a(z6, true);
                                        qb7Var3.L.a(bb7Var7.q, true);
                                        if (qb7Var3.r.e.size() > 0 && (message2 = ((xa7) qb7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z7 = bb7Var7.q;
                                            messageMedia2.force_small_media = z7;
                                            messageMedia2.force_large_media = !z7;
                                        }
                                        if (qb7Var3.r.f.size() > 0 && (message = ((xa7) qb7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z8 = bb7Var7.q;
                                            messageMedia.force_small_media = z8;
                                            messageMedia.force_large_media = !z8;
                                        }
                                        qb7Var3.i();
                                        qb7Var3.b0 = true;
                                        break;
                                    }
                                    break;
                                default:
                                    bb7 bb7Var8 = qb7Var3.g0.d;
                                    boolean z9 = bb7Var8.r;
                                    bb7Var8.r = !z9;
                                    qb7Var3.I.a(z9, true);
                                    if (qb7Var3.r.e.size() > 0 && (message4 = ((xa7) qb7Var3.r.e.get(0)).k) != null) {
                                        message4.invert_media = bb7Var8.r;
                                    }
                                    if (qb7Var3.r.f.size() > 0 && (message3 = ((xa7) qb7Var3.r.f.get(0)).k) != null) {
                                        message3.invert_media = bb7Var8.r;
                                    }
                                    qb7Var3.i();
                                    qb7Var3.b0 = true;
                                    break;
                            }
                        }
                    });
                    frameLayout2.addView(a8Var4, nqh.c(48.0f, -1));
                    frameLayout2.addView(a8Var3, nqh.c(48.0f, -1));
                    r82.a(frameLayout2, nqh.o(-1, 48));
                    r8 = r82;
                }
                if (!z4 && !bb7Var.u) {
                    j8 j8Var2 = new j8(context3, sb7Var);
                    cke.i(j8Var2, cke.K(0.06f, aje.y8), sb7Var);
                    j8Var2.setTag(R.id.fit_width_tag, 1);
                    r8.a(j8Var2, nqh.o(-1, 8));
                }
                g(bb7Var.d != null, false);
                ?? a8Var5 = new a8(1, wb7Var.J, context3, false, false);
                a8Var5.k(ki6.M0(2131754171, r11), R.drawable.msg_select, r11);
                final byte b7 = 5;
                a8Var5.setOnClickListener(new View.OnClickListener(this) { // from class: eb7
                    public final /* synthetic */ qb7 b;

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
                        qb7 qb7Var3 = this.b;
                        switch (b42) {
                            case 0:
                                qb7Var3.g0.d.d = null;
                                qb7Var3.e.e(false);
                                qb7Var3.g(false, false);
                                qb7Var3.s.getSwipeBack().b(true);
                                break;
                            case 1:
                                lb7 lb7Var2 = qb7Var3.e;
                                wb7 wb7Var2 = qb7Var3.g0;
                                if (qb7Var3.a(null) != null) {
                                    if (lb7Var2.v - lb7Var2.u <= gj7.w1(wb7Var2.x).r4.d2.f()) {
                                        jhe jheVar = lb7Var2.W;
                                        xa7 a = qb7Var3.a(jheVar != null ? ((od2) jheVar).getMessageObject() : null);
                                        bb7 bb7Var4 = wb7Var2.d;
                                        int i5 = lb7Var2.u;
                                        bb7Var4.e = i5;
                                        int i6 = lb7Var2.v;
                                        bb7Var4.f = i6;
                                        bb7Var4.d = pv1.b(i5, i6, a);
                                        wb7Var2.b();
                                        wb7Var2.a(true);
                                        break;
                                    } else {
                                        qb7Var3.f();
                                        break;
                                    }
                                }
                                break;
                            case 2:
                                lb7 lb7Var3 = qb7Var3.e;
                                wb7 wb7Var3 = qb7Var3.g0;
                                bb7 bb7Var5 = wb7Var3.d;
                                int i7 = wb7Var3.x;
                                boolean z52 = wb7Var3.b;
                                if (bb7Var5.d != null && !z52) {
                                    bb7Var5.d = null;
                                    lb7Var3.e(false);
                                    qb7Var3.g(false, true);
                                    qb7Var3.l(true);
                                    break;
                                } else if (lb7Var3.v - lb7Var3.u <= gj7.w1(i7).r4.d2.f()) {
                                    xa7 a2 = qb7Var3.a(null);
                                    if (a2 != null) {
                                        if (!lb7Var3.w()) {
                                            bb7Var5.e = 0;
                                            int min = Math.min(gj7.w1(i7).r4.d2.f(), pv1.d(a2));
                                            bb7Var5.f = min;
                                            bb7Var5.d = pv1.b(bb7Var5.e, min, a2);
                                            View b52 = qb7Var3.b();
                                            if (b52 instanceof od2) {
                                                lb7Var3.Z((od2) b52, bb7Var5.e, bb7Var5.f);
                                            }
                                            if (!z52) {
                                                qb7Var3.s.getSwipeBack().e(qb7Var3.M);
                                            }
                                            qb7Var3.g(true, true);
                                            break;
                                        } else {
                                            bb7Var5.e = lb7Var3.u;
                                            bb7Var5.f = lb7Var3.v;
                                            jhe jheVar2 = lb7Var3.W;
                                            bb7Var5.d = pv1.b(bb7Var5.e, bb7Var5.f, qb7Var3.a(jheVar2 != null ? ((od2) jheVar2).getMessageObject() : null));
                                            wb7Var3.b();
                                            wb7Var3.a(true);
                                            break;
                                        }
                                    }
                                } else {
                                    qb7Var3.f();
                                    break;
                                }
                                break;
                            case 3:
                                qb7Var3.g0.c(false);
                                break;
                            case 4:
                                qb7Var3.g0.c(false);
                                break;
                            case 5:
                                qb7Var3.g0.a(true);
                                break;
                            case 6:
                                wb7 wb7Var4 = qb7Var3.g0;
                                if (!wb7Var4.b) {
                                    mt1 mt1Var = (mt1) wb7Var4;
                                    mt1Var.a(true);
                                    yv1 yv1Var = mt1Var.L;
                                    yv1Var.K5 = null;
                                    yv1Var.I5 = null;
                                    yv1Var.C5.f(null, null, yv1Var.q6, null);
                                    yv1Var.L6();
                                    break;
                                } else {
                                    mt1 mt1Var2 = (mt1) wb7Var4;
                                    mt1Var2.a(true);
                                    yv1 yv1Var2 = mt1Var2.L;
                                    yv1Var2.I5 = null;
                                    yv1Var2.sc(yv1Var2.K5);
                                    break;
                                }
                            case 7:
                                qb7Var3.g0.c(true);
                                break;
                            case 8:
                                qb7Var3.g0.a(true);
                                break;
                            case 9:
                                mt1 mt1Var3 = (mt1) qb7Var3.g0;
                                mt1Var3.a(true);
                                yv1 yv1Var3 = mt1Var3.L;
                                yv1Var3.C5.d(null, yv1Var3.q6);
                                yv1Var3.L6();
                                break;
                            case 10:
                                qb7Var3.g0.a(true);
                                break;
                            case 11:
                                mt1 mt1Var4 = (mt1) qb7Var3.g0;
                                mt1Var4.a(true);
                                yv1 yv1Var4 = mt1Var4.L;
                                yv1Var4.d6 = null;
                                rs1 rs1Var = yv1Var4.e0;
                                if (rs1Var != null) {
                                    rs1Var.P3 = null;
                                    rs1Var.Q3 = false;
                                }
                                bb7 bb7Var6 = yv1Var4.C5;
                                if (bb7Var6 != null) {
                                    i42 = ((e) yv1Var4).currentAccount;
                                    xa7 xa7Var = yv1Var4.K5;
                                    bb7Var6.e(i42, null, null, xa7Var == yv1Var4.q4 ? null : xa7Var, yv1Var4.I5, yv1Var4.M5);
                                }
                                yv1Var4.L6();
                                break;
                            case 12:
                                bb7 bb7Var7 = qb7Var3.g0.d;
                                if (bb7Var7.o) {
                                    boolean z6 = !bb7Var7.q;
                                    bb7Var7.q = z6;
                                    qb7Var3.K.a(z6, true);
                                    qb7Var3.L.a(bb7Var7.q, true);
                                    if (qb7Var3.r.e.size() > 0 && (message2 = ((xa7) qb7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                        boolean z7 = bb7Var7.q;
                                        messageMedia2.force_small_media = z7;
                                        messageMedia2.force_large_media = !z7;
                                    }
                                    if (qb7Var3.r.f.size() > 0 && (message = ((xa7) qb7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                        boolean z8 = bb7Var7.q;
                                        messageMedia.force_small_media = z8;
                                        messageMedia.force_large_media = !z8;
                                    }
                                    qb7Var3.i();
                                    qb7Var3.b0 = true;
                                    break;
                                }
                                break;
                            default:
                                bb7 bb7Var8 = qb7Var3.g0.d;
                                boolean z9 = bb7Var8.r;
                                bb7Var8.r = !z9;
                                qb7Var3.I.a(z9, true);
                                if (qb7Var3.r.e.size() > 0 && (message4 = ((xa7) qb7Var3.r.e.get(0)).k) != null) {
                                    message4.invert_media = bb7Var8.r;
                                }
                                if (qb7Var3.r.f.size() > 0 && (message3 = ((xa7) qb7Var3.r.f.get(0)).k) != null) {
                                    message3.invert_media = bb7Var8.r;
                                }
                                qb7Var3.i();
                                qb7Var3.b0 = true;
                                break;
                        }
                    }
                });
                r8.a(a8Var5, nqh.o(-1, 48));
                ?? a8Var6 = new a8(1, wb7Var.J, context, false, true);
                a8Var6.k(ki6.M0(z3 ? 2131751283 : 2131751282, r11), R.drawable.msg_delete, r11);
                int i5 = aje.k7;
                int i6 = aje.j7;
                a8Var6.c(i5, i6);
                a8Var6.i(0.12f, i6);
                final byte b8 = 6;
                a8Var6.setOnClickListener(new View.OnClickListener(this) { // from class: eb7
                    public final /* synthetic */ qb7 b;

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
                        qb7 qb7Var3 = this.b;
                        switch (b42) {
                            case 0:
                                qb7Var3.g0.d.d = null;
                                qb7Var3.e.e(false);
                                qb7Var3.g(false, false);
                                qb7Var3.s.getSwipeBack().b(true);
                                break;
                            case 1:
                                lb7 lb7Var2 = qb7Var3.e;
                                wb7 wb7Var2 = qb7Var3.g0;
                                if (qb7Var3.a(null) != null) {
                                    if (lb7Var2.v - lb7Var2.u <= gj7.w1(wb7Var2.x).r4.d2.f()) {
                                        jhe jheVar = lb7Var2.W;
                                        xa7 a = qb7Var3.a(jheVar != null ? ((od2) jheVar).getMessageObject() : null);
                                        bb7 bb7Var4 = wb7Var2.d;
                                        int i52 = lb7Var2.u;
                                        bb7Var4.e = i52;
                                        int i62 = lb7Var2.v;
                                        bb7Var4.f = i62;
                                        bb7Var4.d = pv1.b(i52, i62, a);
                                        wb7Var2.b();
                                        wb7Var2.a(true);
                                        break;
                                    } else {
                                        qb7Var3.f();
                                        break;
                                    }
                                }
                                break;
                            case 2:
                                lb7 lb7Var3 = qb7Var3.e;
                                wb7 wb7Var3 = qb7Var3.g0;
                                bb7 bb7Var5 = wb7Var3.d;
                                int i7 = wb7Var3.x;
                                boolean z52 = wb7Var3.b;
                                if (bb7Var5.d != null && !z52) {
                                    bb7Var5.d = null;
                                    lb7Var3.e(false);
                                    qb7Var3.g(false, true);
                                    qb7Var3.l(true);
                                    break;
                                } else if (lb7Var3.v - lb7Var3.u <= gj7.w1(i7).r4.d2.f()) {
                                    xa7 a2 = qb7Var3.a(null);
                                    if (a2 != null) {
                                        if (!lb7Var3.w()) {
                                            bb7Var5.e = 0;
                                            int min = Math.min(gj7.w1(i7).r4.d2.f(), pv1.d(a2));
                                            bb7Var5.f = min;
                                            bb7Var5.d = pv1.b(bb7Var5.e, min, a2);
                                            View b52 = qb7Var3.b();
                                            if (b52 instanceof od2) {
                                                lb7Var3.Z((od2) b52, bb7Var5.e, bb7Var5.f);
                                            }
                                            if (!z52) {
                                                qb7Var3.s.getSwipeBack().e(qb7Var3.M);
                                            }
                                            qb7Var3.g(true, true);
                                            break;
                                        } else {
                                            bb7Var5.e = lb7Var3.u;
                                            bb7Var5.f = lb7Var3.v;
                                            jhe jheVar2 = lb7Var3.W;
                                            bb7Var5.d = pv1.b(bb7Var5.e, bb7Var5.f, qb7Var3.a(jheVar2 != null ? ((od2) jheVar2).getMessageObject() : null));
                                            wb7Var3.b();
                                            wb7Var3.a(true);
                                            break;
                                        }
                                    }
                                } else {
                                    qb7Var3.f();
                                    break;
                                }
                                break;
                            case 3:
                                qb7Var3.g0.c(false);
                                break;
                            case 4:
                                qb7Var3.g0.c(false);
                                break;
                            case 5:
                                qb7Var3.g0.a(true);
                                break;
                            case 6:
                                wb7 wb7Var4 = qb7Var3.g0;
                                if (!wb7Var4.b) {
                                    mt1 mt1Var = (mt1) wb7Var4;
                                    mt1Var.a(true);
                                    yv1 yv1Var = mt1Var.L;
                                    yv1Var.K5 = null;
                                    yv1Var.I5 = null;
                                    yv1Var.C5.f(null, null, yv1Var.q6, null);
                                    yv1Var.L6();
                                    break;
                                } else {
                                    mt1 mt1Var2 = (mt1) wb7Var4;
                                    mt1Var2.a(true);
                                    yv1 yv1Var2 = mt1Var2.L;
                                    yv1Var2.I5 = null;
                                    yv1Var2.sc(yv1Var2.K5);
                                    break;
                                }
                            case 7:
                                qb7Var3.g0.c(true);
                                break;
                            case 8:
                                qb7Var3.g0.a(true);
                                break;
                            case 9:
                                mt1 mt1Var3 = (mt1) qb7Var3.g0;
                                mt1Var3.a(true);
                                yv1 yv1Var3 = mt1Var3.L;
                                yv1Var3.C5.d(null, yv1Var3.q6);
                                yv1Var3.L6();
                                break;
                            case 10:
                                qb7Var3.g0.a(true);
                                break;
                            case 11:
                                mt1 mt1Var4 = (mt1) qb7Var3.g0;
                                mt1Var4.a(true);
                                yv1 yv1Var4 = mt1Var4.L;
                                yv1Var4.d6 = null;
                                rs1 rs1Var = yv1Var4.e0;
                                if (rs1Var != null) {
                                    rs1Var.P3 = null;
                                    rs1Var.Q3 = false;
                                }
                                bb7 bb7Var6 = yv1Var4.C5;
                                if (bb7Var6 != null) {
                                    i42 = ((e) yv1Var4).currentAccount;
                                    xa7 xa7Var = yv1Var4.K5;
                                    bb7Var6.e(i42, null, null, xa7Var == yv1Var4.q4 ? null : xa7Var, yv1Var4.I5, yv1Var4.M5);
                                }
                                yv1Var4.L6();
                                break;
                            case 12:
                                bb7 bb7Var7 = qb7Var3.g0.d;
                                if (bb7Var7.o) {
                                    boolean z6 = !bb7Var7.q;
                                    bb7Var7.q = z6;
                                    qb7Var3.K.a(z6, true);
                                    qb7Var3.L.a(bb7Var7.q, true);
                                    if (qb7Var3.r.e.size() > 0 && (message2 = ((xa7) qb7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                        boolean z7 = bb7Var7.q;
                                        messageMedia2.force_small_media = z7;
                                        messageMedia2.force_large_media = !z7;
                                    }
                                    if (qb7Var3.r.f.size() > 0 && (message = ((xa7) qb7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                        boolean z8 = bb7Var7.q;
                                        messageMedia.force_small_media = z8;
                                        messageMedia.force_large_media = !z8;
                                    }
                                    qb7Var3.i();
                                    qb7Var3.b0 = true;
                                    break;
                                }
                                break;
                            default:
                                bb7 bb7Var8 = qb7Var3.g0.d;
                                boolean z9 = bb7Var8.r;
                                bb7Var8.r = !z9;
                                qb7Var3.I.a(z9, true);
                                if (qb7Var3.r.e.size() > 0 && (message4 = ((xa7) qb7Var3.r.e.get(0)).k) != null) {
                                    message4.invert_media = bb7Var8.r;
                                }
                                if (qb7Var3.r.f.size() > 0 && (message3 = ((xa7) qb7Var3.r.f.get(0)).k) != null) {
                                    message3.invert_media = bb7Var8.r;
                                }
                                qb7Var3.i();
                                qb7Var3.b0 = true;
                                break;
                        }
                    }
                });
                r8.a(a8Var6, nqh.o(-1, 48));
                context2 = context;
                qb7Var2 = this;
                viewOutlineProvider = r11;
                i2 = qb7Var2.a;
                if (i2 == 1) {
                    qb7Var2.r = bb7Var.b;
                } else if (i2 == 0) {
                    qb7Var2.r = bb7Var.a;
                } else if (i2 == 2) {
                    qb7Var2.r = bb7Var.c;
                }
                m = qb7Var2.e.m(context2);
                qb7Var2.d = m;
                m.setElevation(nm.M(8.0f));
                m.setOutlineProvider(viewOutlineProvider);
                if (m.getParent() instanceof ViewGroup) {
                    ((ViewGroup) m.getParent()).removeView(m);
                }
                qb7Var2.addView(m, nqh.d(-1, -1.0f, 51, 0.0f, a.getCurrentActionBarHeight() / nm.p, 0.0f, 0.0f));
                qb7Var2.e.Q(qb7Var2.f);
            }
        }
        bb7Var = bb7Var3;
        viewOutlineProvider = null;
        viewOutlineProvider = null;
        if (i != 1 || bb7Var.b == null) {
            final qb7 qb7Var3 = this;
            qb7Var = qb7Var3;
            if (i == 2) {
                qb7Var = qb7Var3;
                if (bb7Var.c != null) {
                    vb7 vb7Var3 = new vb7(context, R.raw.position_below, ki6.M0(2131748566, null), R.raw.position_above, ki6.M0(2131748562, null), wb7Var.J);
                    qb7Var3.I = vb7Var3;
                    vb7Var3.a(!bb7Var.r, false);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(vb7Var3, nqh.o(-1, 48));
                    FrameLayout frameLayout3 = new FrameLayout(context);
                    qb7Var3.J = frameLayout3;
                    int i7 = aje.C5;
                    wu9 W2 = aje.W(aje.u0(i7, sb7Var), 0, 0);
                    yje M2 = cke.M(i7);
                    frameLayout3.setBackground(W2);
                    cke.j(frameLayout3, W2, null, M2, sb7Var);
                    vb7 vb7Var4 = new vb7(context, R.raw.media_shrink, ki6.M0(2131748538, null), R.raw.media_enlarge, ki6.M0(2131748537, null), wb7Var.J);
                    qb7Var3.K = vb7Var4;
                    vb7Var4.setBackground(null);
                    vb7Var4.setVisibility(bb7Var.p ? 4 : 0);
                    frameLayout3.addView(vb7Var4, nqh.o(-1, 48));
                    vb7 vb7Var5 = new vb7(context, R.raw.media_shrink, ki6.M0(2131748524, null), R.raw.media_enlarge, ki6.M0(2131748523, null), wb7Var.J);
                    qb7Var3.L = vb7Var5;
                    vb7Var5.setBackground(null);
                    vb7Var5.setVisibility(!bb7Var.p ? 4 : 0);
                    frameLayout3.setAlpha(bb7Var.o ? 1.0f : 0.5f);
                    frameLayout3.addView(vb7Var5, nqh.o(-1, 48));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout3, nqh.o(-1, 48));
                    frameLayout3.setVisibility((!bb7Var.n || bb7Var.o) ? 0 : 8);
                    vb7Var4.a(bb7Var.q, false);
                    vb7Var5.a(bb7Var.q, false);
                    j8 j8Var3 = new j8(context, sb7Var);
                    cke.i(j8Var3, cke.K(0.06f, aje.y8), sb7Var);
                    j8Var3.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(j8Var3, nqh.o(-1, 8));
                    a8 a8Var7 = new a8(1, wb7Var.J, context, false, false);
                    a8Var7.k(ki6.M0(2131754171, null), R.drawable.msg_select, null);
                    final byte b9 = 10;
                    a8Var7.setOnClickListener(new View.OnClickListener(qb7Var3) { // from class: eb7
                        public final /* synthetic */ qb7 b;

                        {
                            this.b = qb7Var3;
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
                            qb7 qb7Var32 = this.b;
                            switch (b42) {
                                case 0:
                                    qb7Var32.g0.d.d = null;
                                    qb7Var32.e.e(false);
                                    qb7Var32.g(false, false);
                                    qb7Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    lb7 lb7Var2 = qb7Var32.e;
                                    wb7 wb7Var2 = qb7Var32.g0;
                                    if (qb7Var32.a(null) != null) {
                                        if (lb7Var2.v - lb7Var2.u <= gj7.w1(wb7Var2.x).r4.d2.f()) {
                                            jhe jheVar = lb7Var2.W;
                                            xa7 a = qb7Var32.a(jheVar != null ? ((od2) jheVar).getMessageObject() : null);
                                            bb7 bb7Var4 = wb7Var2.d;
                                            int i52 = lb7Var2.u;
                                            bb7Var4.e = i52;
                                            int i62 = lb7Var2.v;
                                            bb7Var4.f = i62;
                                            bb7Var4.d = pv1.b(i52, i62, a);
                                            wb7Var2.b();
                                            wb7Var2.a(true);
                                            break;
                                        } else {
                                            qb7Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    lb7 lb7Var3 = qb7Var32.e;
                                    wb7 wb7Var3 = qb7Var32.g0;
                                    bb7 bb7Var5 = wb7Var3.d;
                                    int i72 = wb7Var3.x;
                                    boolean z52 = wb7Var3.b;
                                    if (bb7Var5.d != null && !z52) {
                                        bb7Var5.d = null;
                                        lb7Var3.e(false);
                                        qb7Var32.g(false, true);
                                        qb7Var32.l(true);
                                        break;
                                    } else if (lb7Var3.v - lb7Var3.u <= gj7.w1(i72).r4.d2.f()) {
                                        xa7 a2 = qb7Var32.a(null);
                                        if (a2 != null) {
                                            if (!lb7Var3.w()) {
                                                bb7Var5.e = 0;
                                                int min = Math.min(gj7.w1(i72).r4.d2.f(), pv1.d(a2));
                                                bb7Var5.f = min;
                                                bb7Var5.d = pv1.b(bb7Var5.e, min, a2);
                                                View b52 = qb7Var32.b();
                                                if (b52 instanceof od2) {
                                                    lb7Var3.Z((od2) b52, bb7Var5.e, bb7Var5.f);
                                                }
                                                if (!z52) {
                                                    qb7Var32.s.getSwipeBack().e(qb7Var32.M);
                                                }
                                                qb7Var32.g(true, true);
                                                break;
                                            } else {
                                                bb7Var5.e = lb7Var3.u;
                                                bb7Var5.f = lb7Var3.v;
                                                jhe jheVar2 = lb7Var3.W;
                                                bb7Var5.d = pv1.b(bb7Var5.e, bb7Var5.f, qb7Var32.a(jheVar2 != null ? ((od2) jheVar2).getMessageObject() : null));
                                                wb7Var3.b();
                                                wb7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        qb7Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    qb7Var32.g0.c(false);
                                    break;
                                case 4:
                                    qb7Var32.g0.c(false);
                                    break;
                                case 5:
                                    qb7Var32.g0.a(true);
                                    break;
                                case 6:
                                    wb7 wb7Var4 = qb7Var32.g0;
                                    if (!wb7Var4.b) {
                                        mt1 mt1Var = (mt1) wb7Var4;
                                        mt1Var.a(true);
                                        yv1 yv1Var = mt1Var.L;
                                        yv1Var.K5 = null;
                                        yv1Var.I5 = null;
                                        yv1Var.C5.f(null, null, yv1Var.q6, null);
                                        yv1Var.L6();
                                        break;
                                    } else {
                                        mt1 mt1Var2 = (mt1) wb7Var4;
                                        mt1Var2.a(true);
                                        yv1 yv1Var2 = mt1Var2.L;
                                        yv1Var2.I5 = null;
                                        yv1Var2.sc(yv1Var2.K5);
                                        break;
                                    }
                                case 7:
                                    qb7Var32.g0.c(true);
                                    break;
                                case 8:
                                    qb7Var32.g0.a(true);
                                    break;
                                case 9:
                                    mt1 mt1Var3 = (mt1) qb7Var32.g0;
                                    mt1Var3.a(true);
                                    yv1 yv1Var3 = mt1Var3.L;
                                    yv1Var3.C5.d(null, yv1Var3.q6);
                                    yv1Var3.L6();
                                    break;
                                case 10:
                                    qb7Var32.g0.a(true);
                                    break;
                                case 11:
                                    mt1 mt1Var4 = (mt1) qb7Var32.g0;
                                    mt1Var4.a(true);
                                    yv1 yv1Var4 = mt1Var4.L;
                                    yv1Var4.d6 = null;
                                    rs1 rs1Var = yv1Var4.e0;
                                    if (rs1Var != null) {
                                        rs1Var.P3 = null;
                                        rs1Var.Q3 = false;
                                    }
                                    bb7 bb7Var6 = yv1Var4.C5;
                                    if (bb7Var6 != null) {
                                        i42 = ((e) yv1Var4).currentAccount;
                                        xa7 xa7Var = yv1Var4.K5;
                                        bb7Var6.e(i42, null, null, xa7Var == yv1Var4.q4 ? null : xa7Var, yv1Var4.I5, yv1Var4.M5);
                                    }
                                    yv1Var4.L6();
                                    break;
                                case 12:
                                    bb7 bb7Var7 = qb7Var32.g0.d;
                                    if (bb7Var7.o) {
                                        boolean z6 = !bb7Var7.q;
                                        bb7Var7.q = z6;
                                        qb7Var32.K.a(z6, true);
                                        qb7Var32.L.a(bb7Var7.q, true);
                                        if (qb7Var32.r.e.size() > 0 && (message2 = ((xa7) qb7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z7 = bb7Var7.q;
                                            messageMedia2.force_small_media = z7;
                                            messageMedia2.force_large_media = !z7;
                                        }
                                        if (qb7Var32.r.f.size() > 0 && (message = ((xa7) qb7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z8 = bb7Var7.q;
                                            messageMedia.force_small_media = z8;
                                            messageMedia.force_large_media = !z8;
                                        }
                                        qb7Var32.i();
                                        qb7Var32.b0 = true;
                                        break;
                                    }
                                    break;
                                default:
                                    bb7 bb7Var8 = qb7Var32.g0.d;
                                    boolean z9 = bb7Var8.r;
                                    bb7Var8.r = !z9;
                                    qb7Var32.I.a(z9, true);
                                    if (qb7Var32.r.e.size() > 0 && (message4 = ((xa7) qb7Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = bb7Var8.r;
                                    }
                                    if (qb7Var32.r.f.size() > 0 && (message3 = ((xa7) qb7Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = bb7Var8.r;
                                    }
                                    qb7Var32.i();
                                    qb7Var32.b0 = true;
                                    break;
                            }
                        }
                    });
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var7, nqh.o(-1, 48));
                    a8 a8Var8 = new a8(1, wb7Var.J, context, false, true);
                    context2 = context;
                    a8Var8.k(ki6.M0(2131751284, null), R.drawable.msg_delete, null);
                    int i8 = aje.k7;
                    int i9 = aje.j7;
                    a8Var8.c(i8, i9);
                    final byte b10 = 11;
                    a8Var8.setOnClickListener(new View.OnClickListener(qb7Var3) { // from class: eb7
                        public final /* synthetic */ qb7 b;

                        {
                            this.b = qb7Var3;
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
                            qb7 qb7Var32 = this.b;
                            switch (b42) {
                                case 0:
                                    qb7Var32.g0.d.d = null;
                                    qb7Var32.e.e(false);
                                    qb7Var32.g(false, false);
                                    qb7Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    lb7 lb7Var2 = qb7Var32.e;
                                    wb7 wb7Var2 = qb7Var32.g0;
                                    if (qb7Var32.a(null) != null) {
                                        if (lb7Var2.v - lb7Var2.u <= gj7.w1(wb7Var2.x).r4.d2.f()) {
                                            jhe jheVar = lb7Var2.W;
                                            xa7 a = qb7Var32.a(jheVar != null ? ((od2) jheVar).getMessageObject() : null);
                                            bb7 bb7Var4 = wb7Var2.d;
                                            int i52 = lb7Var2.u;
                                            bb7Var4.e = i52;
                                            int i62 = lb7Var2.v;
                                            bb7Var4.f = i62;
                                            bb7Var4.d = pv1.b(i52, i62, a);
                                            wb7Var2.b();
                                            wb7Var2.a(true);
                                            break;
                                        } else {
                                            qb7Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    lb7 lb7Var3 = qb7Var32.e;
                                    wb7 wb7Var3 = qb7Var32.g0;
                                    bb7 bb7Var5 = wb7Var3.d;
                                    int i72 = wb7Var3.x;
                                    boolean z52 = wb7Var3.b;
                                    if (bb7Var5.d != null && !z52) {
                                        bb7Var5.d = null;
                                        lb7Var3.e(false);
                                        qb7Var32.g(false, true);
                                        qb7Var32.l(true);
                                        break;
                                    } else if (lb7Var3.v - lb7Var3.u <= gj7.w1(i72).r4.d2.f()) {
                                        xa7 a2 = qb7Var32.a(null);
                                        if (a2 != null) {
                                            if (!lb7Var3.w()) {
                                                bb7Var5.e = 0;
                                                int min = Math.min(gj7.w1(i72).r4.d2.f(), pv1.d(a2));
                                                bb7Var5.f = min;
                                                bb7Var5.d = pv1.b(bb7Var5.e, min, a2);
                                                View b52 = qb7Var32.b();
                                                if (b52 instanceof od2) {
                                                    lb7Var3.Z((od2) b52, bb7Var5.e, bb7Var5.f);
                                                }
                                                if (!z52) {
                                                    qb7Var32.s.getSwipeBack().e(qb7Var32.M);
                                                }
                                                qb7Var32.g(true, true);
                                                break;
                                            } else {
                                                bb7Var5.e = lb7Var3.u;
                                                bb7Var5.f = lb7Var3.v;
                                                jhe jheVar2 = lb7Var3.W;
                                                bb7Var5.d = pv1.b(bb7Var5.e, bb7Var5.f, qb7Var32.a(jheVar2 != null ? ((od2) jheVar2).getMessageObject() : null));
                                                wb7Var3.b();
                                                wb7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        qb7Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    qb7Var32.g0.c(false);
                                    break;
                                case 4:
                                    qb7Var32.g0.c(false);
                                    break;
                                case 5:
                                    qb7Var32.g0.a(true);
                                    break;
                                case 6:
                                    wb7 wb7Var4 = qb7Var32.g0;
                                    if (!wb7Var4.b) {
                                        mt1 mt1Var = (mt1) wb7Var4;
                                        mt1Var.a(true);
                                        yv1 yv1Var = mt1Var.L;
                                        yv1Var.K5 = null;
                                        yv1Var.I5 = null;
                                        yv1Var.C5.f(null, null, yv1Var.q6, null);
                                        yv1Var.L6();
                                        break;
                                    } else {
                                        mt1 mt1Var2 = (mt1) wb7Var4;
                                        mt1Var2.a(true);
                                        yv1 yv1Var2 = mt1Var2.L;
                                        yv1Var2.I5 = null;
                                        yv1Var2.sc(yv1Var2.K5);
                                        break;
                                    }
                                case 7:
                                    qb7Var32.g0.c(true);
                                    break;
                                case 8:
                                    qb7Var32.g0.a(true);
                                    break;
                                case 9:
                                    mt1 mt1Var3 = (mt1) qb7Var32.g0;
                                    mt1Var3.a(true);
                                    yv1 yv1Var3 = mt1Var3.L;
                                    yv1Var3.C5.d(null, yv1Var3.q6);
                                    yv1Var3.L6();
                                    break;
                                case 10:
                                    qb7Var32.g0.a(true);
                                    break;
                                case 11:
                                    mt1 mt1Var4 = (mt1) qb7Var32.g0;
                                    mt1Var4.a(true);
                                    yv1 yv1Var4 = mt1Var4.L;
                                    yv1Var4.d6 = null;
                                    rs1 rs1Var = yv1Var4.e0;
                                    if (rs1Var != null) {
                                        rs1Var.P3 = null;
                                        rs1Var.Q3 = false;
                                    }
                                    bb7 bb7Var6 = yv1Var4.C5;
                                    if (bb7Var6 != null) {
                                        i42 = ((e) yv1Var4).currentAccount;
                                        xa7 xa7Var = yv1Var4.K5;
                                        bb7Var6.e(i42, null, null, xa7Var == yv1Var4.q4 ? null : xa7Var, yv1Var4.I5, yv1Var4.M5);
                                    }
                                    yv1Var4.L6();
                                    break;
                                case 12:
                                    bb7 bb7Var7 = qb7Var32.g0.d;
                                    if (bb7Var7.o) {
                                        boolean z6 = !bb7Var7.q;
                                        bb7Var7.q = z6;
                                        qb7Var32.K.a(z6, true);
                                        qb7Var32.L.a(bb7Var7.q, true);
                                        if (qb7Var32.r.e.size() > 0 && (message2 = ((xa7) qb7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z7 = bb7Var7.q;
                                            messageMedia2.force_small_media = z7;
                                            messageMedia2.force_large_media = !z7;
                                        }
                                        if (qb7Var32.r.f.size() > 0 && (message = ((xa7) qb7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z8 = bb7Var7.q;
                                            messageMedia.force_small_media = z8;
                                            messageMedia.force_large_media = !z8;
                                        }
                                        qb7Var32.i();
                                        qb7Var32.b0 = true;
                                        break;
                                    }
                                    break;
                                default:
                                    bb7 bb7Var8 = qb7Var32.g0.d;
                                    boolean z9 = bb7Var8.r;
                                    bb7Var8.r = !z9;
                                    qb7Var32.I.a(z9, true);
                                    if (qb7Var32.r.e.size() > 0 && (message4 = ((xa7) qb7Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = bb7Var8.r;
                                    }
                                    if (qb7Var32.r.f.size() > 0 && (message3 = ((xa7) qb7Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = bb7Var8.r;
                                    }
                                    qb7Var32.i();
                                    qb7Var32.b0 = true;
                                    break;
                            }
                        }
                    });
                    a8Var8.i(0.12f, i9);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var8, nqh.o(-1, 48));
                    final byte b11 = 12;
                    frameLayout3.setOnClickListener(new View.OnClickListener(qb7Var3) { // from class: eb7
                        public final /* synthetic */ qb7 b;

                        {
                            this.b = qb7Var3;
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
                            qb7 qb7Var32 = this.b;
                            switch (b42) {
                                case 0:
                                    qb7Var32.g0.d.d = null;
                                    qb7Var32.e.e(false);
                                    qb7Var32.g(false, false);
                                    qb7Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    lb7 lb7Var2 = qb7Var32.e;
                                    wb7 wb7Var2 = qb7Var32.g0;
                                    if (qb7Var32.a(null) != null) {
                                        if (lb7Var2.v - lb7Var2.u <= gj7.w1(wb7Var2.x).r4.d2.f()) {
                                            jhe jheVar = lb7Var2.W;
                                            xa7 a = qb7Var32.a(jheVar != null ? ((od2) jheVar).getMessageObject() : null);
                                            bb7 bb7Var4 = wb7Var2.d;
                                            int i52 = lb7Var2.u;
                                            bb7Var4.e = i52;
                                            int i62 = lb7Var2.v;
                                            bb7Var4.f = i62;
                                            bb7Var4.d = pv1.b(i52, i62, a);
                                            wb7Var2.b();
                                            wb7Var2.a(true);
                                            break;
                                        } else {
                                            qb7Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    lb7 lb7Var3 = qb7Var32.e;
                                    wb7 wb7Var3 = qb7Var32.g0;
                                    bb7 bb7Var5 = wb7Var3.d;
                                    int i72 = wb7Var3.x;
                                    boolean z52 = wb7Var3.b;
                                    if (bb7Var5.d != null && !z52) {
                                        bb7Var5.d = null;
                                        lb7Var3.e(false);
                                        qb7Var32.g(false, true);
                                        qb7Var32.l(true);
                                        break;
                                    } else if (lb7Var3.v - lb7Var3.u <= gj7.w1(i72).r4.d2.f()) {
                                        xa7 a2 = qb7Var32.a(null);
                                        if (a2 != null) {
                                            if (!lb7Var3.w()) {
                                                bb7Var5.e = 0;
                                                int min = Math.min(gj7.w1(i72).r4.d2.f(), pv1.d(a2));
                                                bb7Var5.f = min;
                                                bb7Var5.d = pv1.b(bb7Var5.e, min, a2);
                                                View b52 = qb7Var32.b();
                                                if (b52 instanceof od2) {
                                                    lb7Var3.Z((od2) b52, bb7Var5.e, bb7Var5.f);
                                                }
                                                if (!z52) {
                                                    qb7Var32.s.getSwipeBack().e(qb7Var32.M);
                                                }
                                                qb7Var32.g(true, true);
                                                break;
                                            } else {
                                                bb7Var5.e = lb7Var3.u;
                                                bb7Var5.f = lb7Var3.v;
                                                jhe jheVar2 = lb7Var3.W;
                                                bb7Var5.d = pv1.b(bb7Var5.e, bb7Var5.f, qb7Var32.a(jheVar2 != null ? ((od2) jheVar2).getMessageObject() : null));
                                                wb7Var3.b();
                                                wb7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        qb7Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    qb7Var32.g0.c(false);
                                    break;
                                case 4:
                                    qb7Var32.g0.c(false);
                                    break;
                                case 5:
                                    qb7Var32.g0.a(true);
                                    break;
                                case 6:
                                    wb7 wb7Var4 = qb7Var32.g0;
                                    if (!wb7Var4.b) {
                                        mt1 mt1Var = (mt1) wb7Var4;
                                        mt1Var.a(true);
                                        yv1 yv1Var = mt1Var.L;
                                        yv1Var.K5 = null;
                                        yv1Var.I5 = null;
                                        yv1Var.C5.f(null, null, yv1Var.q6, null);
                                        yv1Var.L6();
                                        break;
                                    } else {
                                        mt1 mt1Var2 = (mt1) wb7Var4;
                                        mt1Var2.a(true);
                                        yv1 yv1Var2 = mt1Var2.L;
                                        yv1Var2.I5 = null;
                                        yv1Var2.sc(yv1Var2.K5);
                                        break;
                                    }
                                case 7:
                                    qb7Var32.g0.c(true);
                                    break;
                                case 8:
                                    qb7Var32.g0.a(true);
                                    break;
                                case 9:
                                    mt1 mt1Var3 = (mt1) qb7Var32.g0;
                                    mt1Var3.a(true);
                                    yv1 yv1Var3 = mt1Var3.L;
                                    yv1Var3.C5.d(null, yv1Var3.q6);
                                    yv1Var3.L6();
                                    break;
                                case 10:
                                    qb7Var32.g0.a(true);
                                    break;
                                case 11:
                                    mt1 mt1Var4 = (mt1) qb7Var32.g0;
                                    mt1Var4.a(true);
                                    yv1 yv1Var4 = mt1Var4.L;
                                    yv1Var4.d6 = null;
                                    rs1 rs1Var = yv1Var4.e0;
                                    if (rs1Var != null) {
                                        rs1Var.P3 = null;
                                        rs1Var.Q3 = false;
                                    }
                                    bb7 bb7Var6 = yv1Var4.C5;
                                    if (bb7Var6 != null) {
                                        i42 = ((e) yv1Var4).currentAccount;
                                        xa7 xa7Var = yv1Var4.K5;
                                        bb7Var6.e(i42, null, null, xa7Var == yv1Var4.q4 ? null : xa7Var, yv1Var4.I5, yv1Var4.M5);
                                    }
                                    yv1Var4.L6();
                                    break;
                                case 12:
                                    bb7 bb7Var7 = qb7Var32.g0.d;
                                    if (bb7Var7.o) {
                                        boolean z6 = !bb7Var7.q;
                                        bb7Var7.q = z6;
                                        qb7Var32.K.a(z6, true);
                                        qb7Var32.L.a(bb7Var7.q, true);
                                        if (qb7Var32.r.e.size() > 0 && (message2 = ((xa7) qb7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z7 = bb7Var7.q;
                                            messageMedia2.force_small_media = z7;
                                            messageMedia2.force_large_media = !z7;
                                        }
                                        if (qb7Var32.r.f.size() > 0 && (message = ((xa7) qb7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z8 = bb7Var7.q;
                                            messageMedia.force_small_media = z8;
                                            messageMedia.force_large_media = !z8;
                                        }
                                        qb7Var32.i();
                                        qb7Var32.b0 = true;
                                        break;
                                    }
                                    break;
                                default:
                                    bb7 bb7Var8 = qb7Var32.g0.d;
                                    boolean z9 = bb7Var8.r;
                                    bb7Var8.r = !z9;
                                    qb7Var32.I.a(z9, true);
                                    if (qb7Var32.r.e.size() > 0 && (message4 = ((xa7) qb7Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = bb7Var8.r;
                                    }
                                    if (qb7Var32.r.f.size() > 0 && (message3 = ((xa7) qb7Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = bb7Var8.r;
                                    }
                                    qb7Var32.i();
                                    qb7Var32.b0 = true;
                                    break;
                            }
                        }
                    });
                    final byte b12 = 13;
                    vb7Var3.setOnClickListener(new View.OnClickListener(qb7Var3) { // from class: eb7
                        public final /* synthetic */ qb7 b;

                        {
                            this.b = qb7Var3;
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
                            qb7 qb7Var32 = this.b;
                            switch (b42) {
                                case 0:
                                    qb7Var32.g0.d.d = null;
                                    qb7Var32.e.e(false);
                                    qb7Var32.g(false, false);
                                    qb7Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    lb7 lb7Var2 = qb7Var32.e;
                                    wb7 wb7Var2 = qb7Var32.g0;
                                    if (qb7Var32.a(null) != null) {
                                        if (lb7Var2.v - lb7Var2.u <= gj7.w1(wb7Var2.x).r4.d2.f()) {
                                            jhe jheVar = lb7Var2.W;
                                            xa7 a = qb7Var32.a(jheVar != null ? ((od2) jheVar).getMessageObject() : null);
                                            bb7 bb7Var4 = wb7Var2.d;
                                            int i52 = lb7Var2.u;
                                            bb7Var4.e = i52;
                                            int i62 = lb7Var2.v;
                                            bb7Var4.f = i62;
                                            bb7Var4.d = pv1.b(i52, i62, a);
                                            wb7Var2.b();
                                            wb7Var2.a(true);
                                            break;
                                        } else {
                                            qb7Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    lb7 lb7Var3 = qb7Var32.e;
                                    wb7 wb7Var3 = qb7Var32.g0;
                                    bb7 bb7Var5 = wb7Var3.d;
                                    int i72 = wb7Var3.x;
                                    boolean z52 = wb7Var3.b;
                                    if (bb7Var5.d != null && !z52) {
                                        bb7Var5.d = null;
                                        lb7Var3.e(false);
                                        qb7Var32.g(false, true);
                                        qb7Var32.l(true);
                                        break;
                                    } else if (lb7Var3.v - lb7Var3.u <= gj7.w1(i72).r4.d2.f()) {
                                        xa7 a2 = qb7Var32.a(null);
                                        if (a2 != null) {
                                            if (!lb7Var3.w()) {
                                                bb7Var5.e = 0;
                                                int min = Math.min(gj7.w1(i72).r4.d2.f(), pv1.d(a2));
                                                bb7Var5.f = min;
                                                bb7Var5.d = pv1.b(bb7Var5.e, min, a2);
                                                View b52 = qb7Var32.b();
                                                if (b52 instanceof od2) {
                                                    lb7Var3.Z((od2) b52, bb7Var5.e, bb7Var5.f);
                                                }
                                                if (!z52) {
                                                    qb7Var32.s.getSwipeBack().e(qb7Var32.M);
                                                }
                                                qb7Var32.g(true, true);
                                                break;
                                            } else {
                                                bb7Var5.e = lb7Var3.u;
                                                bb7Var5.f = lb7Var3.v;
                                                jhe jheVar2 = lb7Var3.W;
                                                bb7Var5.d = pv1.b(bb7Var5.e, bb7Var5.f, qb7Var32.a(jheVar2 != null ? ((od2) jheVar2).getMessageObject() : null));
                                                wb7Var3.b();
                                                wb7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        qb7Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    qb7Var32.g0.c(false);
                                    break;
                                case 4:
                                    qb7Var32.g0.c(false);
                                    break;
                                case 5:
                                    qb7Var32.g0.a(true);
                                    break;
                                case 6:
                                    wb7 wb7Var4 = qb7Var32.g0;
                                    if (!wb7Var4.b) {
                                        mt1 mt1Var = (mt1) wb7Var4;
                                        mt1Var.a(true);
                                        yv1 yv1Var = mt1Var.L;
                                        yv1Var.K5 = null;
                                        yv1Var.I5 = null;
                                        yv1Var.C5.f(null, null, yv1Var.q6, null);
                                        yv1Var.L6();
                                        break;
                                    } else {
                                        mt1 mt1Var2 = (mt1) wb7Var4;
                                        mt1Var2.a(true);
                                        yv1 yv1Var2 = mt1Var2.L;
                                        yv1Var2.I5 = null;
                                        yv1Var2.sc(yv1Var2.K5);
                                        break;
                                    }
                                case 7:
                                    qb7Var32.g0.c(true);
                                    break;
                                case 8:
                                    qb7Var32.g0.a(true);
                                    break;
                                case 9:
                                    mt1 mt1Var3 = (mt1) qb7Var32.g0;
                                    mt1Var3.a(true);
                                    yv1 yv1Var3 = mt1Var3.L;
                                    yv1Var3.C5.d(null, yv1Var3.q6);
                                    yv1Var3.L6();
                                    break;
                                case 10:
                                    qb7Var32.g0.a(true);
                                    break;
                                case 11:
                                    mt1 mt1Var4 = (mt1) qb7Var32.g0;
                                    mt1Var4.a(true);
                                    yv1 yv1Var4 = mt1Var4.L;
                                    yv1Var4.d6 = null;
                                    rs1 rs1Var = yv1Var4.e0;
                                    if (rs1Var != null) {
                                        rs1Var.P3 = null;
                                        rs1Var.Q3 = false;
                                    }
                                    bb7 bb7Var6 = yv1Var4.C5;
                                    if (bb7Var6 != null) {
                                        i42 = ((e) yv1Var4).currentAccount;
                                        xa7 xa7Var = yv1Var4.K5;
                                        bb7Var6.e(i42, null, null, xa7Var == yv1Var4.q4 ? null : xa7Var, yv1Var4.I5, yv1Var4.M5);
                                    }
                                    yv1Var4.L6();
                                    break;
                                case 12:
                                    bb7 bb7Var7 = qb7Var32.g0.d;
                                    if (bb7Var7.o) {
                                        boolean z6 = !bb7Var7.q;
                                        bb7Var7.q = z6;
                                        qb7Var32.K.a(z6, true);
                                        qb7Var32.L.a(bb7Var7.q, true);
                                        if (qb7Var32.r.e.size() > 0 && (message2 = ((xa7) qb7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z7 = bb7Var7.q;
                                            messageMedia2.force_small_media = z7;
                                            messageMedia2.force_large_media = !z7;
                                        }
                                        if (qb7Var32.r.f.size() > 0 && (message = ((xa7) qb7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z8 = bb7Var7.q;
                                            messageMedia.force_small_media = z8;
                                            messageMedia.force_large_media = !z8;
                                        }
                                        qb7Var32.i();
                                        qb7Var32.b0 = true;
                                        break;
                                    }
                                    break;
                                default:
                                    bb7 bb7Var8 = qb7Var32.g0.d;
                                    boolean z9 = bb7Var8.r;
                                    bb7Var8.r = !z9;
                                    qb7Var32.I.a(z9, true);
                                    if (qb7Var32.r.e.size() > 0 && (message4 = ((xa7) qb7Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = bb7Var8.r;
                                    }
                                    if (qb7Var32.r.f.size() > 0 && (message3 = ((xa7) qb7Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = bb7Var8.r;
                                    }
                                    qb7Var32.i();
                                    qb7Var32.b0 = true;
                                    break;
                            }
                        }
                    });
                    qb7Var2 = qb7Var3;
                    i2 = qb7Var2.a;
                    if (i2 == 1) {
                    }
                    m = qb7Var2.e.m(context2);
                    qb7Var2.d = m;
                    m.setElevation(nm.M(8.0f));
                    m.setOutlineProvider(viewOutlineProvider);
                    if (m.getParent() instanceof ViewGroup) {
                    }
                    qb7Var2.addView(m, nqh.d(-1, -1.0f, 51, 0.0f, a.getCurrentActionBarHeight() / nm.p, 0.0f, 0.0f));
                    qb7Var2.e.Q(qb7Var2.f);
                }
            }
        } else {
            if (!b6f.h(wb7Var.x).p()) {
                for (int i10 = 0; i10 < bb7Var.b.e.size(); i10++) {
                    if (((xa7) bb7Var.b.e.get(i10)).D == 36) {
                        z = false;
                        break;
                    }
                }
            }
            z = true;
            final byte b13 = 7;
            vb7 vb7Var6 = new vb7(context, R.raw.name_hide, ki6.M0(bb7Var.j ? 2131744888 : 2131744887, null), R.raw.name_show, ki6.M0(bb7Var.j ? 2131748951 : 2131748950, null), wb7Var.J);
            this.s.a(vb7Var6, nqh.o(-1, 48));
            if (bb7Var.g) {
                vb7Var = vb7Var6;
                vb7 vb7Var7 = new vb7(context, R.raw.caption_hide, ki6.M0(2131744900, null), R.raw.caption_show, ki6.M0(2131748963, null), wb7Var.J);
                vb7Var7.a(bb7Var.l, false);
                this.s.a(vb7Var7, nqh.o(-1, 48));
                vb7Var2 = vb7Var7;
            } else {
                vb7Var = vb7Var6;
                vb7Var2 = null;
            }
            a8 a8Var9 = new a8(0, wb7Var.J, context, true, false);
            a8Var9.setOnClickListener(new View.OnClickListener(this) { // from class: eb7
                public final /* synthetic */ qb7 b;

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
                    qb7 qb7Var32 = this.b;
                    switch (b42) {
                        case 0:
                            qb7Var32.g0.d.d = null;
                            qb7Var32.e.e(false);
                            qb7Var32.g(false, false);
                            qb7Var32.s.getSwipeBack().b(true);
                            break;
                        case 1:
                            lb7 lb7Var2 = qb7Var32.e;
                            wb7 wb7Var2 = qb7Var32.g0;
                            if (qb7Var32.a(null) != null) {
                                if (lb7Var2.v - lb7Var2.u <= gj7.w1(wb7Var2.x).r4.d2.f()) {
                                    jhe jheVar = lb7Var2.W;
                                    xa7 a = qb7Var32.a(jheVar != null ? ((od2) jheVar).getMessageObject() : null);
                                    bb7 bb7Var4 = wb7Var2.d;
                                    int i52 = lb7Var2.u;
                                    bb7Var4.e = i52;
                                    int i62 = lb7Var2.v;
                                    bb7Var4.f = i62;
                                    bb7Var4.d = pv1.b(i52, i62, a);
                                    wb7Var2.b();
                                    wb7Var2.a(true);
                                    break;
                                } else {
                                    qb7Var32.f();
                                    break;
                                }
                            }
                            break;
                        case 2:
                            lb7 lb7Var3 = qb7Var32.e;
                            wb7 wb7Var3 = qb7Var32.g0;
                            bb7 bb7Var5 = wb7Var3.d;
                            int i72 = wb7Var3.x;
                            boolean z52 = wb7Var3.b;
                            if (bb7Var5.d != null && !z52) {
                                bb7Var5.d = null;
                                lb7Var3.e(false);
                                qb7Var32.g(false, true);
                                qb7Var32.l(true);
                                break;
                            } else if (lb7Var3.v - lb7Var3.u <= gj7.w1(i72).r4.d2.f()) {
                                xa7 a2 = qb7Var32.a(null);
                                if (a2 != null) {
                                    if (!lb7Var3.w()) {
                                        bb7Var5.e = 0;
                                        int min = Math.min(gj7.w1(i72).r4.d2.f(), pv1.d(a2));
                                        bb7Var5.f = min;
                                        bb7Var5.d = pv1.b(bb7Var5.e, min, a2);
                                        View b52 = qb7Var32.b();
                                        if (b52 instanceof od2) {
                                            lb7Var3.Z((od2) b52, bb7Var5.e, bb7Var5.f);
                                        }
                                        if (!z52) {
                                            qb7Var32.s.getSwipeBack().e(qb7Var32.M);
                                        }
                                        qb7Var32.g(true, true);
                                        break;
                                    } else {
                                        bb7Var5.e = lb7Var3.u;
                                        bb7Var5.f = lb7Var3.v;
                                        jhe jheVar2 = lb7Var3.W;
                                        bb7Var5.d = pv1.b(bb7Var5.e, bb7Var5.f, qb7Var32.a(jheVar2 != null ? ((od2) jheVar2).getMessageObject() : null));
                                        wb7Var3.b();
                                        wb7Var3.a(true);
                                        break;
                                    }
                                }
                            } else {
                                qb7Var32.f();
                                break;
                            }
                            break;
                        case 3:
                            qb7Var32.g0.c(false);
                            break;
                        case 4:
                            qb7Var32.g0.c(false);
                            break;
                        case 5:
                            qb7Var32.g0.a(true);
                            break;
                        case 6:
                            wb7 wb7Var4 = qb7Var32.g0;
                            if (!wb7Var4.b) {
                                mt1 mt1Var = (mt1) wb7Var4;
                                mt1Var.a(true);
                                yv1 yv1Var = mt1Var.L;
                                yv1Var.K5 = null;
                                yv1Var.I5 = null;
                                yv1Var.C5.f(null, null, yv1Var.q6, null);
                                yv1Var.L6();
                                break;
                            } else {
                                mt1 mt1Var2 = (mt1) wb7Var4;
                                mt1Var2.a(true);
                                yv1 yv1Var2 = mt1Var2.L;
                                yv1Var2.I5 = null;
                                yv1Var2.sc(yv1Var2.K5);
                                break;
                            }
                        case 7:
                            qb7Var32.g0.c(true);
                            break;
                        case 8:
                            qb7Var32.g0.a(true);
                            break;
                        case 9:
                            mt1 mt1Var3 = (mt1) qb7Var32.g0;
                            mt1Var3.a(true);
                            yv1 yv1Var3 = mt1Var3.L;
                            yv1Var3.C5.d(null, yv1Var3.q6);
                            yv1Var3.L6();
                            break;
                        case 10:
                            qb7Var32.g0.a(true);
                            break;
                        case 11:
                            mt1 mt1Var4 = (mt1) qb7Var32.g0;
                            mt1Var4.a(true);
                            yv1 yv1Var4 = mt1Var4.L;
                            yv1Var4.d6 = null;
                            rs1 rs1Var = yv1Var4.e0;
                            if (rs1Var != null) {
                                rs1Var.P3 = null;
                                rs1Var.Q3 = false;
                            }
                            bb7 bb7Var6 = yv1Var4.C5;
                            if (bb7Var6 != null) {
                                i42 = ((e) yv1Var4).currentAccount;
                                xa7 xa7Var = yv1Var4.K5;
                                bb7Var6.e(i42, null, null, xa7Var == yv1Var4.q4 ? null : xa7Var, yv1Var4.I5, yv1Var4.M5);
                            }
                            yv1Var4.L6();
                            break;
                        case 12:
                            bb7 bb7Var7 = qb7Var32.g0.d;
                            if (bb7Var7.o) {
                                boolean z6 = !bb7Var7.q;
                                bb7Var7.q = z6;
                                qb7Var32.K.a(z6, true);
                                qb7Var32.L.a(bb7Var7.q, true);
                                if (qb7Var32.r.e.size() > 0 && (message2 = ((xa7) qb7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                    boolean z7 = bb7Var7.q;
                                    messageMedia2.force_small_media = z7;
                                    messageMedia2.force_large_media = !z7;
                                }
                                if (qb7Var32.r.f.size() > 0 && (message = ((xa7) qb7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                    boolean z8 = bb7Var7.q;
                                    messageMedia.force_small_media = z8;
                                    messageMedia.force_large_media = !z8;
                                }
                                qb7Var32.i();
                                qb7Var32.b0 = true;
                                break;
                            }
                            break;
                        default:
                            bb7 bb7Var8 = qb7Var32.g0.d;
                            boolean z9 = bb7Var8.r;
                            bb7Var8.r = !z9;
                            qb7Var32.I.a(z9, true);
                            if (qb7Var32.r.e.size() > 0 && (message4 = ((xa7) qb7Var32.r.e.get(0)).k) != null) {
                                message4.invert_media = bb7Var8.r;
                            }
                            if (qb7Var32.r.f.size() > 0 && (message3 = ((xa7) qb7Var32.r.f.get(0)).k) != null) {
                                message3.invert_media = bb7Var8.r;
                            }
                            qb7Var32.i();
                            qb7Var32.b0 = true;
                            break;
                    }
                }
            });
            a8Var9.k(ki6.M0(2131752475, null), R.drawable.msg_forward_replace, null);
            this.s.a(a8Var9, nqh.o(-1, 48));
            j8 j8Var4 = new j8(context, sb7Var);
            cke.i(j8Var4, cke.K(0.06f, aje.y8), sb7Var);
            j8Var4.setTag(R.id.fit_width_tag, 1);
            final byte b14 = 8;
            this.s.a(j8Var4, nqh.o(-1, 8));
            a8 a8Var10 = new a8(1, wb7Var.J, context, false, false);
            a8Var10.k(ki6.M0(2131754171, null), R.drawable.msg_select, null);
            a8Var10.setOnClickListener(new View.OnClickListener(this) { // from class: eb7
                public final /* synthetic */ qb7 b;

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
                    qb7 qb7Var32 = this.b;
                    switch (b42) {
                        case 0:
                            qb7Var32.g0.d.d = null;
                            qb7Var32.e.e(false);
                            qb7Var32.g(false, false);
                            qb7Var32.s.getSwipeBack().b(true);
                            break;
                        case 1:
                            lb7 lb7Var2 = qb7Var32.e;
                            wb7 wb7Var2 = qb7Var32.g0;
                            if (qb7Var32.a(null) != null) {
                                if (lb7Var2.v - lb7Var2.u <= gj7.w1(wb7Var2.x).r4.d2.f()) {
                                    jhe jheVar = lb7Var2.W;
                                    xa7 a = qb7Var32.a(jheVar != null ? ((od2) jheVar).getMessageObject() : null);
                                    bb7 bb7Var4 = wb7Var2.d;
                                    int i52 = lb7Var2.u;
                                    bb7Var4.e = i52;
                                    int i62 = lb7Var2.v;
                                    bb7Var4.f = i62;
                                    bb7Var4.d = pv1.b(i52, i62, a);
                                    wb7Var2.b();
                                    wb7Var2.a(true);
                                    break;
                                } else {
                                    qb7Var32.f();
                                    break;
                                }
                            }
                            break;
                        case 2:
                            lb7 lb7Var3 = qb7Var32.e;
                            wb7 wb7Var3 = qb7Var32.g0;
                            bb7 bb7Var5 = wb7Var3.d;
                            int i72 = wb7Var3.x;
                            boolean z52 = wb7Var3.b;
                            if (bb7Var5.d != null && !z52) {
                                bb7Var5.d = null;
                                lb7Var3.e(false);
                                qb7Var32.g(false, true);
                                qb7Var32.l(true);
                                break;
                            } else if (lb7Var3.v - lb7Var3.u <= gj7.w1(i72).r4.d2.f()) {
                                xa7 a2 = qb7Var32.a(null);
                                if (a2 != null) {
                                    if (!lb7Var3.w()) {
                                        bb7Var5.e = 0;
                                        int min = Math.min(gj7.w1(i72).r4.d2.f(), pv1.d(a2));
                                        bb7Var5.f = min;
                                        bb7Var5.d = pv1.b(bb7Var5.e, min, a2);
                                        View b52 = qb7Var32.b();
                                        if (b52 instanceof od2) {
                                            lb7Var3.Z((od2) b52, bb7Var5.e, bb7Var5.f);
                                        }
                                        if (!z52) {
                                            qb7Var32.s.getSwipeBack().e(qb7Var32.M);
                                        }
                                        qb7Var32.g(true, true);
                                        break;
                                    } else {
                                        bb7Var5.e = lb7Var3.u;
                                        bb7Var5.f = lb7Var3.v;
                                        jhe jheVar2 = lb7Var3.W;
                                        bb7Var5.d = pv1.b(bb7Var5.e, bb7Var5.f, qb7Var32.a(jheVar2 != null ? ((od2) jheVar2).getMessageObject() : null));
                                        wb7Var3.b();
                                        wb7Var3.a(true);
                                        break;
                                    }
                                }
                            } else {
                                qb7Var32.f();
                                break;
                            }
                            break;
                        case 3:
                            qb7Var32.g0.c(false);
                            break;
                        case 4:
                            qb7Var32.g0.c(false);
                            break;
                        case 5:
                            qb7Var32.g0.a(true);
                            break;
                        case 6:
                            wb7 wb7Var4 = qb7Var32.g0;
                            if (!wb7Var4.b) {
                                mt1 mt1Var = (mt1) wb7Var4;
                                mt1Var.a(true);
                                yv1 yv1Var = mt1Var.L;
                                yv1Var.K5 = null;
                                yv1Var.I5 = null;
                                yv1Var.C5.f(null, null, yv1Var.q6, null);
                                yv1Var.L6();
                                break;
                            } else {
                                mt1 mt1Var2 = (mt1) wb7Var4;
                                mt1Var2.a(true);
                                yv1 yv1Var2 = mt1Var2.L;
                                yv1Var2.I5 = null;
                                yv1Var2.sc(yv1Var2.K5);
                                break;
                            }
                        case 7:
                            qb7Var32.g0.c(true);
                            break;
                        case 8:
                            qb7Var32.g0.a(true);
                            break;
                        case 9:
                            mt1 mt1Var3 = (mt1) qb7Var32.g0;
                            mt1Var3.a(true);
                            yv1 yv1Var3 = mt1Var3.L;
                            yv1Var3.C5.d(null, yv1Var3.q6);
                            yv1Var3.L6();
                            break;
                        case 10:
                            qb7Var32.g0.a(true);
                            break;
                        case 11:
                            mt1 mt1Var4 = (mt1) qb7Var32.g0;
                            mt1Var4.a(true);
                            yv1 yv1Var4 = mt1Var4.L;
                            yv1Var4.d6 = null;
                            rs1 rs1Var = yv1Var4.e0;
                            if (rs1Var != null) {
                                rs1Var.P3 = null;
                                rs1Var.Q3 = false;
                            }
                            bb7 bb7Var6 = yv1Var4.C5;
                            if (bb7Var6 != null) {
                                i42 = ((e) yv1Var4).currentAccount;
                                xa7 xa7Var = yv1Var4.K5;
                                bb7Var6.e(i42, null, null, xa7Var == yv1Var4.q4 ? null : xa7Var, yv1Var4.I5, yv1Var4.M5);
                            }
                            yv1Var4.L6();
                            break;
                        case 12:
                            bb7 bb7Var7 = qb7Var32.g0.d;
                            if (bb7Var7.o) {
                                boolean z6 = !bb7Var7.q;
                                bb7Var7.q = z6;
                                qb7Var32.K.a(z6, true);
                                qb7Var32.L.a(bb7Var7.q, true);
                                if (qb7Var32.r.e.size() > 0 && (message2 = ((xa7) qb7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                    boolean z7 = bb7Var7.q;
                                    messageMedia2.force_small_media = z7;
                                    messageMedia2.force_large_media = !z7;
                                }
                                if (qb7Var32.r.f.size() > 0 && (message = ((xa7) qb7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                    boolean z8 = bb7Var7.q;
                                    messageMedia.force_small_media = z8;
                                    messageMedia.force_large_media = !z8;
                                }
                                qb7Var32.i();
                                qb7Var32.b0 = true;
                                break;
                            }
                            break;
                        default:
                            bb7 bb7Var8 = qb7Var32.g0.d;
                            boolean z9 = bb7Var8.r;
                            bb7Var8.r = !z9;
                            qb7Var32.I.a(z9, true);
                            if (qb7Var32.r.e.size() > 0 && (message4 = ((xa7) qb7Var32.r.e.get(0)).k) != null) {
                                message4.invert_media = bb7Var8.r;
                            }
                            if (qb7Var32.r.f.size() > 0 && (message3 = ((xa7) qb7Var32.r.f.get(0)).k) != null) {
                                message3.invert_media = bb7Var8.r;
                            }
                            qb7Var32.i();
                            qb7Var32.b0 = true;
                            break;
                    }
                }
            });
            this.s.a(a8Var10, nqh.o(-1, 48));
            a8 a8Var11 = new a8(1, wb7Var.J, context, false, true);
            a8Var11.k(ki6.M0(2131751285, null), R.drawable.msg_delete, null);
            int i11 = aje.k7;
            int i12 = aje.j7;
            a8Var11.c(i11, i12);
            final byte b15 = 9;
            a8Var11.setOnClickListener(new View.OnClickListener(this) { // from class: eb7
                public final /* synthetic */ qb7 b;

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
                    qb7 qb7Var32 = this.b;
                    switch (b42) {
                        case 0:
                            qb7Var32.g0.d.d = null;
                            qb7Var32.e.e(false);
                            qb7Var32.g(false, false);
                            qb7Var32.s.getSwipeBack().b(true);
                            break;
                        case 1:
                            lb7 lb7Var2 = qb7Var32.e;
                            wb7 wb7Var2 = qb7Var32.g0;
                            if (qb7Var32.a(null) != null) {
                                if (lb7Var2.v - lb7Var2.u <= gj7.w1(wb7Var2.x).r4.d2.f()) {
                                    jhe jheVar = lb7Var2.W;
                                    xa7 a = qb7Var32.a(jheVar != null ? ((od2) jheVar).getMessageObject() : null);
                                    bb7 bb7Var4 = wb7Var2.d;
                                    int i52 = lb7Var2.u;
                                    bb7Var4.e = i52;
                                    int i62 = lb7Var2.v;
                                    bb7Var4.f = i62;
                                    bb7Var4.d = pv1.b(i52, i62, a);
                                    wb7Var2.b();
                                    wb7Var2.a(true);
                                    break;
                                } else {
                                    qb7Var32.f();
                                    break;
                                }
                            }
                            break;
                        case 2:
                            lb7 lb7Var3 = qb7Var32.e;
                            wb7 wb7Var3 = qb7Var32.g0;
                            bb7 bb7Var5 = wb7Var3.d;
                            int i72 = wb7Var3.x;
                            boolean z52 = wb7Var3.b;
                            if (bb7Var5.d != null && !z52) {
                                bb7Var5.d = null;
                                lb7Var3.e(false);
                                qb7Var32.g(false, true);
                                qb7Var32.l(true);
                                break;
                            } else if (lb7Var3.v - lb7Var3.u <= gj7.w1(i72).r4.d2.f()) {
                                xa7 a2 = qb7Var32.a(null);
                                if (a2 != null) {
                                    if (!lb7Var3.w()) {
                                        bb7Var5.e = 0;
                                        int min = Math.min(gj7.w1(i72).r4.d2.f(), pv1.d(a2));
                                        bb7Var5.f = min;
                                        bb7Var5.d = pv1.b(bb7Var5.e, min, a2);
                                        View b52 = qb7Var32.b();
                                        if (b52 instanceof od2) {
                                            lb7Var3.Z((od2) b52, bb7Var5.e, bb7Var5.f);
                                        }
                                        if (!z52) {
                                            qb7Var32.s.getSwipeBack().e(qb7Var32.M);
                                        }
                                        qb7Var32.g(true, true);
                                        break;
                                    } else {
                                        bb7Var5.e = lb7Var3.u;
                                        bb7Var5.f = lb7Var3.v;
                                        jhe jheVar2 = lb7Var3.W;
                                        bb7Var5.d = pv1.b(bb7Var5.e, bb7Var5.f, qb7Var32.a(jheVar2 != null ? ((od2) jheVar2).getMessageObject() : null));
                                        wb7Var3.b();
                                        wb7Var3.a(true);
                                        break;
                                    }
                                }
                            } else {
                                qb7Var32.f();
                                break;
                            }
                            break;
                        case 3:
                            qb7Var32.g0.c(false);
                            break;
                        case 4:
                            qb7Var32.g0.c(false);
                            break;
                        case 5:
                            qb7Var32.g0.a(true);
                            break;
                        case 6:
                            wb7 wb7Var4 = qb7Var32.g0;
                            if (!wb7Var4.b) {
                                mt1 mt1Var = (mt1) wb7Var4;
                                mt1Var.a(true);
                                yv1 yv1Var = mt1Var.L;
                                yv1Var.K5 = null;
                                yv1Var.I5 = null;
                                yv1Var.C5.f(null, null, yv1Var.q6, null);
                                yv1Var.L6();
                                break;
                            } else {
                                mt1 mt1Var2 = (mt1) wb7Var4;
                                mt1Var2.a(true);
                                yv1 yv1Var2 = mt1Var2.L;
                                yv1Var2.I5 = null;
                                yv1Var2.sc(yv1Var2.K5);
                                break;
                            }
                        case 7:
                            qb7Var32.g0.c(true);
                            break;
                        case 8:
                            qb7Var32.g0.a(true);
                            break;
                        case 9:
                            mt1 mt1Var3 = (mt1) qb7Var32.g0;
                            mt1Var3.a(true);
                            yv1 yv1Var3 = mt1Var3.L;
                            yv1Var3.C5.d(null, yv1Var3.q6);
                            yv1Var3.L6();
                            break;
                        case 10:
                            qb7Var32.g0.a(true);
                            break;
                        case 11:
                            mt1 mt1Var4 = (mt1) qb7Var32.g0;
                            mt1Var4.a(true);
                            yv1 yv1Var4 = mt1Var4.L;
                            yv1Var4.d6 = null;
                            rs1 rs1Var = yv1Var4.e0;
                            if (rs1Var != null) {
                                rs1Var.P3 = null;
                                rs1Var.Q3 = false;
                            }
                            bb7 bb7Var6 = yv1Var4.C5;
                            if (bb7Var6 != null) {
                                i42 = ((e) yv1Var4).currentAccount;
                                xa7 xa7Var = yv1Var4.K5;
                                bb7Var6.e(i42, null, null, xa7Var == yv1Var4.q4 ? null : xa7Var, yv1Var4.I5, yv1Var4.M5);
                            }
                            yv1Var4.L6();
                            break;
                        case 12:
                            bb7 bb7Var7 = qb7Var32.g0.d;
                            if (bb7Var7.o) {
                                boolean z6 = !bb7Var7.q;
                                bb7Var7.q = z6;
                                qb7Var32.K.a(z6, true);
                                qb7Var32.L.a(bb7Var7.q, true);
                                if (qb7Var32.r.e.size() > 0 && (message2 = ((xa7) qb7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                    boolean z7 = bb7Var7.q;
                                    messageMedia2.force_small_media = z7;
                                    messageMedia2.force_large_media = !z7;
                                }
                                if (qb7Var32.r.f.size() > 0 && (message = ((xa7) qb7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                    boolean z8 = bb7Var7.q;
                                    messageMedia.force_small_media = z8;
                                    messageMedia.force_large_media = !z8;
                                }
                                qb7Var32.i();
                                qb7Var32.b0 = true;
                                break;
                            }
                            break;
                        default:
                            bb7 bb7Var8 = qb7Var32.g0.d;
                            boolean z9 = bb7Var8.r;
                            bb7Var8.r = !z9;
                            qb7Var32.I.a(z9, true);
                            if (qb7Var32.r.e.size() > 0 && (message4 = ((xa7) qb7Var32.r.e.get(0)).k) != null) {
                                message4.invert_media = bb7Var8.r;
                            }
                            if (qb7Var32.r.f.size() > 0 && (message3 = ((xa7) qb7Var32.r.f.get(0)).k) != null) {
                                message3.invert_media = bb7Var8.r;
                            }
                            qb7Var32.i();
                            qb7Var32.b0 = true;
                            break;
                    }
                }
            });
            a8Var11.i(0.12f, i12);
            this.s.a(a8Var11, nqh.o(-1, 48));
            vb7 vb7Var8 = vb7Var;
            vb7Var8.a(bb7Var.k, false);
            vb7 vb7Var9 = vb7Var2;
            qb7 qb7Var4 = this;
            vb7Var8.setOnClickListener(new jb7(this, z, context, vb7Var9, vb7Var8, (byte) 0));
            qb7Var = qb7Var4;
            if (vb7Var9 != null) {
                vb7Var9.setOnClickListener(new k35(qb7Var4, vb7Var9, vb7Var8, (byte) 8));
                qb7Var = qb7Var4;
            }
        }
        context2 = context;
        qb7Var2 = qb7Var;
        i2 = qb7Var2.a;
        if (i2 == 1) {
        }
        m = qb7Var2.e.m(context2);
        qb7Var2.d = m;
        m.setElevation(nm.M(8.0f));
        m.setOutlineProvider(viewOutlineProvider);
        if (m.getParent() instanceof ViewGroup) {
        }
        qb7Var2.addView(m, nqh.d(-1, -1.0f, 51, 0.0f, a.getCurrentActionBarHeight() / nm.p, 0.0f, 0.0f));
        qb7Var2.e.Q(qb7Var2.f);
    }

    public final xa7 a(xa7 xa7Var) {
        ra7 ra7Var;
        bb7 bb7Var = this.g0.d;
        za7 za7Var = bb7Var.a;
        if (za7Var == null) {
            return null;
        }
        LongSparseArray longSparseArray = za7Var.d;
        if (longSparseArray == null || longSparseArray.size() <= 0 || (ra7Var = (ra7) bb7Var.a.d.valueAt(0)) == null) {
            return (xa7) bb7Var.a.e.get(0);
        }
        if (ra7Var.i) {
            if (xa7Var != null) {
                return xa7Var;
            }
            pv1 pv1Var = bb7Var.d;
            if (pv1Var != null) {
                return pv1Var.a;
            }
        }
        return ra7Var.h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final View b() {
        int i;
        View childAt;
        xa7 a = a(null);
        if (a != null) {
            while (true) {
                ov ovVar = this.f;
                if (i >= ovVar.getChildCount()) {
                    break;
                }
                childAt = ovVar.getChildAt(i);
                cr5 cr5Var = (cr5) childAt;
                i = (cr5Var.getMessageObject() == null || !(cr5Var.getMessageObject() == a || cr5Var.getMessageObject().j1() == a.j1())) ? i + 1 : 0;
            }
            return childAt;
        }
        return null;
    }

    public final ra7 c(xa7 xa7Var) {
        if (xa7Var.h1() == 0) {
            return null;
        }
        ra7 ra7Var = (ra7) this.r.d.get(xa7Var.h1());
        if (ra7Var == null || (ra7Var.d.size() > 1 && ra7Var.e(xa7Var) != null)) {
            return ra7Var;
        }
        return null;
    }

    public final boolean d(od2 od2Var) {
        xa7 a;
        if (od2Var == null || od2Var.getMessageObject() == null || (a = a(null)) == null) {
            return false;
        }
        return od2Var.getMessageObject() == a || od2Var.getMessageObject().j1() == a.j1();
    }

    public final void e(float f, int i) {
        boolean z = this.g0.w;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        pa1 pa1Var = this.b;
        db7 db7Var = this.c;
        if (z) {
            db7Var.setTranslationY(0.0f);
            pa1Var.invalidateOutline();
            pa1Var.setTranslationY(0.0f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY(0.0f);
        } else {
            db7Var.setTranslationY(i);
            pa1Var.invalidateOutline();
            pa1Var.setTranslationY(f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((f + pa1Var.getMeasuredHeight()) - nm.M(2.0f));
        }
        float x = pa1Var.getX();
        nhe nheVar = this.d;
        nheVar.setTranslationX(x);
        nheVar.setTranslationY(pa1Var.getY());
    }

    public final void f() {
        wb7 wb7Var = this.g0;
        new u41(wb7Var, wb7Var.J).I(R.raw.error, ki6.M0(2131746001, null), ki6.M0(2131746000, null)).j();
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
        a8 a8Var = this.H;
        a8 a8Var2 = this.y;
        kb7 kb7Var = this.x;
        kb7 kb7Var2 = this.w;
        if (!z2) {
            if (kb7Var2 != null) {
                kb7Var2.setAlpha(!z ? 1.0f : 0.0f);
                kb7Var2.setVisibility(!z ? 0 : 4);
            }
            if (kb7Var != null) {
                kb7Var.setAlpha(z ? 1.0f : 0.0f);
                kb7Var.setVisibility(z ? 0 : 4);
            }
            if (a8Var2 != null) {
                a8Var2.setAlpha(!z ? 1.0f : 0.0f);
                a8Var2.setVisibility(!z ? 0 : 4);
            }
            if (a8Var != null) {
                a8Var.setAlpha(z ? 1.0f : 0.0f);
                a8Var.setVisibility(z ? 0 : 4);
                return;
            }
            return;
        }
        this.T = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        if (kb7Var2 != null) {
            kb7Var2.setVisibility(0);
            arrayList.add(ObjectAnimator.ofFloat(kb7Var2, (Property<kb7, Float>) property, !z ? 1.0f : 0.0f));
        }
        if (kb7Var != null) {
            kb7Var.setVisibility(0);
            arrayList.add(ObjectAnimator.ofFloat(kb7Var, (Property<kb7, Float>) property, z ? 1.0f : 0.0f));
        }
        if (a8Var2 != null) {
            a8Var2.setVisibility(0);
            arrayList.add(ObjectAnimator.ofFloat(a8Var2, (Property<a8, Float>) property, !z ? 1.0f : 0.0f));
        }
        if (a8Var != null) {
            a8Var.setVisibility(0);
            arrayList.add(ObjectAnimator.ofFloat(a8Var, (Property<a8, Float>) property, z ? 1.0f : 0.0f));
        }
        this.T.playTogether(arrayList);
        this.T.setDuration(360L);
        this.T.setInterpolator(h63.h);
        this.T.addListener(new vl4(this, z, (byte) 13));
        this.T.start();
    }

    public final void h(od2 od2Var) {
        URLSpan uRLSpan;
        j2d j2dVar;
        if (this.a == 2) {
            bb7 bb7Var = this.g0.d;
            if (!bb7Var.n && (uRLSpan = bb7Var.w) != null && (j2dVar = bb7Var.v) != null && !(j2dVar instanceof p2d)) {
                od2Var.G3(uRLSpan);
                return;
            }
        }
        od2Var.G3(null);
    }

    public final void i() {
        int i;
        wb7 wb7Var = this.g0;
        bb7 bb7Var = wb7Var.d;
        nb7 nb7Var = this.h;
        if (nb7Var.k()) {
            this.c0 = true;
            return;
        }
        for (int i2 = 0; i2 < this.r.f.size(); i2++) {
            xa7 xa7Var = (xa7) this.r.f.get(i2);
            xa7Var.M1 = true;
            xa7Var.i2 = wb7Var.a;
            boolean z = bb7Var.k;
            TLRPC.Message message = xa7Var.k;
            if (z) {
                i = message.flags & (-5);
                message.flags = i;
                xa7Var.h2 = true;
            } else {
                i = message.flags | 4;
                message.flags = i;
                xa7Var.h2 = false;
            }
            if (this.a == 2) {
                j2d j2dVar = bb7Var.v;
                if (j2dVar != null) {
                    TLRPC.MessageMedia messageMedia = message.media;
                    if (messageMedia == null || messageMedia.webpage != j2dVar) {
                        message.flags = i | 512;
                        message.media = new TLRPC.TL_messageMediaWebPage();
                        TLRPC.MessageMedia messageMedia2 = xa7Var.k.media;
                        messageMedia2.webpage = bb7Var.v;
                        boolean z2 = bb7Var.q;
                        messageMedia2.force_large_media = !z2;
                        messageMedia2.force_small_media = z2;
                        messageMedia2.manual = true;
                        xa7Var.y = null;
                        xa7Var.p0();
                        xa7Var.p0 = null;
                        xa7Var.q0 = null;
                        xa7Var.n0 = null;
                        xa7Var.o0 = null;
                        xa7Var.s0(true);
                        xa7Var.L(true);
                    }
                } else {
                    message.flags = i & (-513);
                    message.media = null;
                }
            }
            if (bb7Var.l) {
                xa7Var.z = null;
            } else {
                xa7Var.l0();
            }
            if (xa7Var.f4()) {
                ab7 ab7Var = (ab7) xa7Var.k.media;
                ab7Var.results.total_voters = bb7Var.l ? 0 : ab7Var.a;
            }
        }
        for (int i3 = 0; i3 < this.r.h.size(); i3++) {
            ((pjc) this.r.h.get(i3)).chosen = !bb7Var.k;
        }
        for (int i4 = 0; i4 < this.r.d.size(); i4++) {
            nb7Var.U((ra7) this.r.d.valueAt(i4));
        }
        this.n.m(0, this.r.f.size());
    }

    public final void j() {
        final int i = this.V;
        final float f = this.W;
        wb7 wb7Var = this.g0;
        boolean z = wb7Var.w;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        ov ovVar = this.f;
        if (z) {
            this.W = 0.0f;
            this.V = 0;
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationX(nm.M(8.0f) + ovVar.getMeasuredWidth());
        } else {
            int measuredHeight = ovVar.getMeasuredHeight();
            int i2 = 0;
            for (int i3 = 0; i3 < ovVar.getChildCount(); i3++) {
                View childAt = ovVar.getChildAt(i3);
                if (RecyclerView.U(childAt) != -1) {
                    measuredHeight = Math.min(measuredHeight, childAt.getTop());
                    i2++;
                }
            }
            za7 za7Var = this.r;
            if (za7Var == null || i2 == 0 || i2 > za7Var.f.size()) {
                this.V = 0;
            } else {
                int d = h50.d(4.0f, measuredHeight, 0);
                this.V = d;
                this.V = Math.min(((ovVar.getMeasuredHeight() - this.V) + d) - ((int) ((((nm.q.y - (Build.VERSION.SDK_INT >= 35 ? nm.n : 0)) * 0.8f) - this.d0) - nm.M(8.0f))), this.V);
            }
            float x = mq1.x(getMeasuredHeight() - nm.M(16.0f), (this.b.getMeasuredHeight() - this.V) + (this.d0 - nm.M(8.0f)), 2.0f, nm.M(8.0f)) - this.V;
            this.W = x;
            if (x > nm.M(8.0f)) {
                this.W = nm.M(8.0f);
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
        ValueAnimator valueAnimator = wb7Var.h;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        wb7Var.h = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: fb7
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                float f3 = 1.0f - floatValue;
                qb7 qb7Var = qb7.this;
                int i5 = (int) ((qb7Var.V * floatValue) + (i * f3));
                qb7Var.a0 = i5;
                qb7Var.e((qb7Var.W * floatValue) + (f * f3), i5);
            }
        });
        wb7Var.h.setDuration(250L);
        wb7Var.h.setInterpolator(qc2.V);
        wb7Var.h.addListener(new ti4((Object) this, (byte) 28));
        nm.i3(wb7Var.H, 50L);
        this.a0 = i;
        e(f, i);
    }

    public final void k() {
        xa7 xa7Var;
        wb7 wb7Var = this.g0;
        bb7 bb7Var = wb7Var.d;
        if (this.a == 0) {
            lb7 lb7Var = this.e;
            if (lb7Var.v - lb7Var.u <= gj7.w1(wb7Var.x).r4.d2.f()) {
                jhe jheVar = lb7Var.W;
                xa7 a = a(jheVar != null ? ((od2) jheVar).getMessageObject() : null);
                if (bb7Var.d != null && lb7Var.w()) {
                    bb7Var.e = lb7Var.u;
                    bb7Var.f = lb7Var.v;
                    if (a != null) {
                        pv1 pv1Var = bb7Var.d;
                        if (pv1Var.m || (xa7Var = pv1Var.a) == null || xa7Var.j1() != a.j1()) {
                            bb7Var.d = pv1.b(bb7Var.e, bb7Var.f, a);
                            wb7Var.b();
                        }
                    }
                }
                lb7Var.e(false);
            }
        }
    }

    public final void l(boolean z) {
        wb7 wb7Var = this.g0;
        qzc qzcVar = wb7Var.n;
        bb7 bb7Var = wb7Var.d;
        tub tubVar = wb7Var.r;
        db7 db7Var = this.c;
        int i = this.a;
        if (i == 1) {
            za7 za7Var = bb7Var.b;
            db7Var.b(ki6.G(za7Var == null ? 0 : za7Var.g.size(), "PreviewForwardMessagesCount", new Object[0]), z);
            db7Var.a(!bb7Var.h ? bb7Var.m ? qzcVar != null ? ki6.a0("ForwardPreviewSendersNameVisible", null, 2131750497, hx2.m(0, qzcVar.first_name, qzcVar.last_name)) : (!pe2.T(tubVar) || tubVar.megagroup) ? ki6.M0(2131750495, null) : ki6.M0(2131750496, null) : qzcVar != null ? ki6.a0("ForwardPreviewSendersNameVisible", null, 2131750497, hx2.m(0, qzcVar.first_name, qzcVar.last_name)) : (!pe2.T(tubVar) || tubVar.megagroup) ? ki6.M0(2131750498, null) : ki6.M0(2131750499, null) : !bb7Var.k ? qzcVar != null ? ki6.a0("ForwardPreviewSendersNameVisible", null, 2131750497, hx2.m(0, qzcVar.first_name, qzcVar.last_name)) : (!pe2.T(tubVar) || tubVar.megagroup) ? ki6.M0(2131750495, null) : ki6.M0(2131750496, null) : qzcVar != null ? ki6.a0("ForwardPreviewSendersNameHidden", null, 2131750500, hx2.m(0, qzcVar.first_name, qzcVar.last_name)) : (!pe2.T(tubVar) || tubVar.megagroup) ? ki6.M0(2131750498, null) : ki6.M0(2131750499, null), z);
        } else {
            if (i != 0) {
                if (i == 2) {
                    db7Var.b(ki6.M0(2131748187, null), z);
                    db7Var.a(ki6.M0(2131748188, null), z);
                    return;
                }
                return;
            }
            if (bb7Var.d == null || !bb7Var.a.j) {
                db7Var.b(ki6.M0(2131748184, null), z);
                db7Var.a(bb7Var.a.j ? ki6.M0(2131748185, null) : "", z);
            } else {
                db7Var.b(ki6.M0(2131746446, null), z);
                db7Var.a(ki6.M0(2131746445, null), z);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.a == 0) {
            nm.e0(this.f, new gb7(this, (byte) 0));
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
        wb7 wb7Var = this.g0;
        wb7Var.w = z;
        this.d0 = 0;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0);
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(i, makeMeasureSpec);
        int i3 = this.d0;
        int measuredHeight = actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
        Rect rect = this.U;
        this.d0 = Math.max(i3, measuredHeight + rect.top + rect.bottom);
        ((ViewGroup.MarginLayoutParams) this.f.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        boolean z2 = wb7Var.w;
        pa1 pa1Var = this.b;
        if (z2) {
            pa1Var.getLayoutParams().height = -1;
            ((ViewGroup.MarginLayoutParams) pa1Var.getLayoutParams()).topMargin = nm.M(8.0f);
            ((ViewGroup.MarginLayoutParams) pa1Var.getLayoutParams()).bottomMargin = nm.M(8.0f);
            pa1Var.getLayoutParams().width = (int) Math.min(View.MeasureSpec.getSize(i), Math.max(nm.M(340.0f), View.MeasureSpec.getSize(i) * 0.6f));
            actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams().height = -1;
        } else {
            ((ViewGroup.MarginLayoutParams) pa1Var.getLayoutParams()).topMargin = 0;
            ((ViewGroup.MarginLayoutParams) pa1Var.getLayoutParams()).bottomMargin = 0;
            pa1Var.getLayoutParams().height = (View.MeasureSpec.getSize(i2) - nm.M(6.0f)) - this.d0;
            if (pa1Var.getLayoutParams().height < View.MeasureSpec.getSize(i2) * 0.5f) {
                pa1Var.getLayoutParams().height = (int) (View.MeasureSpec.getSize(i2) * 0.5f);
            }
            pa1Var.getLayoutParams().width = -1;
            actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams().height = View.MeasureSpec.getSize(i2) - pa1Var.getLayoutParams().height;
        }
        int size = (View.MeasureSpec.getSize(i2) + View.MeasureSpec.getSize(i)) << 16;
        if (this.e0 != size) {
            for (int i4 = 0; i4 < this.r.f.size(); i4++) {
                xa7 xa7Var = (xa7) this.r.f.get(i4);
                xa7Var.e2 = wb7Var.w ? pa1Var.getLayoutParams().width : View.MeasureSpec.getSize(i) - nm.M(16.0f);
                xa7Var.S1 = false;
                xa7Var.M1 = true;
                vs vsVar = this.n;
                if (vsVar != null) {
                    vsVar.f();
                }
            }
            this.O = true;
        }
        this.e0 = size;
        super.onMeasure(i, i2);
    }
}
