// default package

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class o2b {
    public float A;
    public float B;
    public hsb C;
    public final RectF D;
    private final Path E;
    public final Paint F;
    public final n7b G;
    public final z51 H;
    public final z51 I;
    public final z51 J;
    public final RectF K;
    public boolean L;
    public int M;
    public boolean N;
    public int O;
    public int P;
    public TLRPC.TL_messageActionStarGiftUnique Q;
    public k97 R;
    public boolean S;
    public final xa4 T;
    public yz4 U;
    public yz4 V;
    public final int a;
    public final View b;
    public final nvb c;
    public final ImageReceiver d;
    public final hm e;
    public int g;
    public RadialGradient h;
    public final t15 j;
    public TL_stars.starGiftAttributeBackdrop k;
    public TL_stars.starGiftAttributePattern l;
    public TL_stars.starGiftAttributeModel m;
    public boolean p;
    public float q;
    public hsb r;
    public float s;
    public hsb t;
    public float u;
    public float v;
    public float x;
    public final g05 y;
    public boolean z;
    public final Paint f = new Paint(1);
    public final Matrix i = new Matrix();
    public final RectF n = new RectF();
    private final Path o = new Path();
    public final ArrayList w = new ArrayList();

    public o2b(int i, nvb nvbVar, View view) {
        g05 g05Var = new g05();
        this.y = g05Var;
        this.D = new RectF();
        this.E = new Path();
        this.F = new Paint();
        this.G = new n7b(1, 25);
        this.K = new RectF();
        this.T = new xa4(0, new rqa(this, (byte) 5), n63.h, 320L);
        this.a = i;
        this.b = view;
        this.c = nvbVar;
        this.j = new t15(view, 1.0f);
        this.H = new z51(view);
        this.I = new z51(view);
        this.J = new z51(view);
        this.d = new ImageReceiver(view);
        this.e = new hm(ul.M(28.0f), view);
        g05Var.r = view;
        g05Var.d.p0(view);
    }

    public final void a() {
        this.S = true;
        if (this.Q != null) {
            this.d.I();
            this.e.a();
            this.y.d.I();
        }
    }

    public final void b(Canvas canvas) {
        boolean z = this.L;
        t15 t15Var = this.j;
        if (z && t15Var != null) {
            int i = this.M;
            int i2 = qwb.b;
            if (i != i2) {
                this.M = i2;
                try {
                    t15Var.f(svb.w0(svb.q7, this.c));
                } catch (Exception e) {
                    if4.g(e, true);
                }
            }
        }
        xa4 xa4Var = this.T;
        float f = xa4Var.f;
        float f2 = f / 2.0f;
        float f3 = this.P;
        RectF rectF = this.n;
        rectF.set(0.0f, 0.0f, f, f3);
        int height = ((int) (rectF.height() + rectF.width())) / 2;
        if (this.k != null && (this.h == null || this.g != height)) {
            this.g = height;
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = this.k;
            this.h = new RadialGradient(0.0f, 0.0f, height, new int[]{stargiftattributebackdrop.center_color | (-16777216), stargiftattributebackdrop.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        }
        RadialGradient radialGradient = this.h;
        Paint paint = this.f;
        if (radialGradient != null) {
            Matrix matrix = this.i;
            matrix.reset();
            matrix.postTranslate(f2, f2);
            this.h.setLocalMatrix(matrix);
            paint.setShader(this.h);
        }
        this.o.rewind();
        this.o.addRoundRect(rectF, ul.M(14.0f), ul.M(14.0f), Path.Direction.CW);
        canvas.save();
        float a = this.I.a(0.0125f);
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        canvas.save();
        canvas.clipPath(this.o);
        canvas.drawPaint(paint);
        canvas.save();
        canvas.translate(f2, ul.M(65.0f));
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = this.k;
        hm hmVar = this.e;
        if (stargiftattributebackdrop2 != null) {
            hmVar.k(Integer.valueOf(stargiftattributebackdrop2.pattern_color | (-16777216)));
        }
        lya.a(canvas, 1, hmVar, rectF.width(), rectF.height(), 1.0f, 1.1f);
        canvas.restore();
        float M = ul.M(10.0f);
        float M2 = ul.M(110.0f);
        float M3 = ul.M(110.0f);
        ImageReceiver imageReceiver = this.d;
        imageReceiver.i0(f2 - (ul.M(110.0f) / 2.0f), M, M2, M3);
        imageReceiver.h(canvas, null);
        int r1 = svb.r1(0.6f, -1);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop3 = this.k;
        if (stargiftattributebackdrop3 != null) {
            r1 = stargiftattributebackdrop3.text_color | (-16777216);
        }
        int i3 = r1;
        this.r.p = xa4Var.f - ul.M(12.0f);
        hsb hsbVar = this.r;
        hsbVar.c(f2 - (hsbVar.c / 2.0f), this.q, 1.0f, -1, canvas);
        this.t.p = xa4Var.f - ul.M(12.0f);
        hsb hsbVar2 = this.t;
        Canvas canvas2 = canvas;
        int i4 = i3;
        hsbVar2.c(f2 - (hsbVar2.c / 2.0f), this.s, 1.0f, i4, canvas2);
        if (this.z) {
            g05 g05Var = this.y;
            int i5 = g05Var.t;
            int i6 = g05Var.u;
            int i7 = (int) (f2 - (i5 / 2.0f));
            int i8 = (int) this.x;
            int i9 = i5 + i7;
            g05Var.setBounds(i7, i8, i9, i8 + i6);
            float f4 = this.x;
            RectF rectF2 = this.K;
            rectF2.set(i7, f4, i9, i6 + f4);
            float a2 = this.J.a(0.04f);
            canvas2.save();
            canvas2.scale(a2, a2, rectF2.centerX(), rectF2.centerY());
            g05Var.draw(canvas2);
            canvas2.restore();
        } else {
            float f5 = 9.0f;
            float M4 = this.u + ul.M(9.0f) + this.v;
            ArrayList arrayList = this.w;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                int i11 = i10 + 1;
                n2b n2bVar = (n2b) arrayList.get(i10);
                hsb hsbVar3 = n2bVar.b;
                float f6 = f2 - (M4 / 2.0f);
                hsbVar3.c((f6 + this.u) - hsbVar3.c, n2bVar.a, 1.0f, i4, canvas2);
                canvas2 = canvas;
                n2bVar.c.c(f6 + this.u + ul.M(r19), n2bVar.a, 1.0f, -1, canvas2);
                i4 = i4;
                i10 = i11;
                f5 = f5;
            }
        }
        int i12 = i4;
        if (!this.p) {
            float A = gu2.A(this.C.c, ul.M(30.0f), 2.0f, f2);
            float f7 = this.A;
            float e2 = xg4.e(this.C.c, ul.M(30.0f), 2.0f, f2);
            float f8 = this.A + this.B;
            RectF rectF3 = this.D;
            rectF3.set(A, f7, e2, f8);
            this.E.rewind();
            Path path = this.E;
            float f9 = this.B / 2.0f;
            path.addRoundRect(rectF3, f9, f9, Path.Direction.CW);
            int r12 = svb.r1(0.13f, -16777216);
            Paint paint2 = this.F;
            paint2.setColor(r12);
            float a3 = this.H.a(0.075f);
            canvas2.scale(a3, a3, rectF3.centerX(), rectF3.centerY());
            canvas2.drawPath(this.E, paint2);
            canvas2.restore();
            t15Var.setBounds(((int) rectF.right) - ul.M(46.67f), ((int) rectF.top) - ul.M(1.33f), ul.M(1.33f) + ((int) rectF.right), ul.M(46.67f) + ((int) rectF.top));
            t15Var.y = i12;
            t15Var.draw(canvas2);
        }
        canvas2.restore();
    }

    public final void c(Canvas canvas) {
        if (this.p) {
            return;
        }
        canvas.save();
        float a = this.I.a(0.0125f);
        RectF rectF = this.n;
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        float a2 = this.H.a(0.075f);
        RectF rectF2 = this.D;
        canvas.scale(a2, a2, rectF2.centerX(), rectF2.centerY());
        canvas.clipPath(this.E);
        n7b n7bVar = this.G;
        n7bVar.g(rectF2);
        n7bVar.d();
        n7bVar.a(canvas, svb.r1(0.7f, -1));
        this.C.c(rectF2.left + ul.M(15.0f), rectF2.centerY(), 1.0f, -1, canvas);
        canvas.restore();
        View view = this.b;
        if (view instanceof km1) {
            ((km1) view).V();
        } else {
            view.invalidate();
        }
    }

    public final float d() {
        return this.T.f;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean e(float f, float f2, MotionEvent motionEvent) {
        boolean z;
        int action;
        boolean z2;
        boolean contains = this.D.contains(motionEvent.getX() - f, motionEvent.getY() - f2);
        if (this.U != null && this.z && !contains) {
            if (this.K.contains(motionEvent.getX() - f, motionEvent.getY() - f2)) {
                z = true;
                boolean contains2 = this.n.contains(motionEvent.getX() - f, motionEvent.getY() - f2);
                action = motionEvent.getAction();
                z51 z51Var = this.J;
                z51 z51Var2 = this.H;
                z51 z51Var3 = this.I;
                if (action != 0) {
                    z51Var3.c((!contains2 || contains || z) ? false : true);
                    z51Var2.c(contains);
                    z51Var.c(z);
                } else if (motionEvent.getAction() == 2) {
                    if (z51Var2.i && !contains) {
                        z51Var2.c(false);
                    } else if (z51Var.i && !z) {
                        z51Var.c(false);
                    } else if (z51Var3.i && !contains2) {
                        z51Var3.c(false);
                    }
                } else {
                    if (motionEvent.getAction() == 1 && z51Var.i) {
                        z51Var.c(false);
                        this.U.run();
                        return true;
                    }
                    if (motionEvent.getAction() == 1 && ((z2 = z51Var2.i) || z51Var3.i)) {
                        yz4 yz4Var = this.V;
                        if (yz4Var != null) {
                            if (z2) {
                                yz4Var.run();
                            }
                        } else if (this.L) {
                            e S = LaunchActivity.S();
                            if (S != null) {
                                gu2.u(null, 2131743477, h41.b0(S), R.raw.fire_on, 36);
                            }
                        } else {
                            m2b m2bVar = new m2b(this.b.getContext(), this.a, k97.B0(this.R.k), this.c, null);
                            m2bVar.g2(this.R, null);
                            m2bVar.show();
                        }
                        z51Var2.c(false);
                        z51Var3.c(false);
                        return true;
                    }
                    if (motionEvent.getAction() == 3 && (z51Var2.i || z51Var3.i || z51Var.i)) {
                        z51Var2.c(false);
                        z51Var3.c(false);
                        z51Var.c(false);
                        return true;
                    }
                }
                return !z51Var2.i || z51Var3.i || z51Var.i;
            }
        }
        z = false;
        boolean contains22 = this.n.contains(motionEvent.getX() - f, motionEvent.getY() - f2);
        action = motionEvent.getAction();
        z51 z51Var4 = this.J;
        z51 z51Var22 = this.H;
        z51 z51Var32 = this.I;
        if (action != 0) {
        }
        if (z51Var22.i) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(k97 k97Var, boolean z) {
        TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique;
        boolean z2;
        hm hmVar;
        ImageReceiver imageReceiver;
        TLRPC.Message message;
        this.N = false;
        this.R = k97Var;
        if (k97Var != null && (message = k97Var.k) != null) {
            TLRPC.MessageAction messageAction = message.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                if (tL_messageActionStarGiftUnique != null || tL_messageActionStarGiftUnique.refunded || !(tL_messageActionStarGiftUnique.gift instanceof TL_stars.TL_starGiftUnique)) {
                    tL_messageActionStarGiftUnique = null;
                }
                z2 = this.S;
                hmVar = this.e;
                imageReceiver = this.d;
                if (z2 && tL_messageActionStarGiftUnique != null && this.Q == null) {
                    imageReceiver.I();
                    hmVar.a();
                    this.y.d.I();
                }
                this.Q = tL_messageActionStarGiftUnique;
                this.p = k97Var == null && k97Var.j2;
                if (tL_messageActionStarGiftUnique == null) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) tL_messageActionStarGiftUnique.gift;
                    this.k = (TL_stars.starGiftAttributeBackdrop) x4b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
                    this.l = (TL_stars.starGiftAttributePattern) x4b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class);
                    TL_stars.starGiftAttributeModel stargiftattributemodel = this.m;
                    this.m = (TL_stars.starGiftAttributeModel) x4b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class);
                    this.h = null;
                    this.f.setShader(null);
                    TL_stars.starGiftAttributePattern stargiftattributepattern = this.l;
                    if (stargiftattributepattern != null) {
                        hmVar.i(stargiftattributepattern.document, z);
                    } else {
                        hmVar.g(null, z);
                    }
                    TL_stars.starGiftAttributeModel stargiftattributemodel2 = this.m;
                    if (stargiftattributemodel2 != null && (stargiftattributemodel == null || stargiftattributemodel.document.id != stargiftattributemodel2.document.id)) {
                        if (this.p) {
                            imageReceiver.v0 = true;
                            imageReceiver.u0 = true;
                            imageReceiver.M(1);
                        } else {
                            imageReceiver.N(0);
                            imageReceiver.e();
                            imageReceiver.M(0);
                        }
                        c7b.e1(imageReceiver, this.m.document, yt7.u1);
                    }
                    boolean z3 = tL_starGiftUnique.burned;
                    this.L = z3;
                    t15 t15Var = this.j;
                    if (z3) {
                        t15Var.f(svb.w0(svb.q7, this.c));
                        this.M = qwb.b;
                        t15Var.h(11, fg6.M0(2131749832, null), true);
                    } else {
                        t15Var.e(this.k, true, false);
                        t15Var.h(11, fg6.M0(2131749833, null), true);
                    }
                    if (this.p) {
                        this.O = ul.M(200.0f);
                    } else {
                        this.O = f10.y(64.0f, (ul.q.y - a.getCurrentActionBarHeight()) - ul.m, (int) (ul.Q1() ? ul.Q0() * 0.6f : (ul.q.x * 0.62f) - ul.M(34.0f)));
                        if (!ul.Q1()) {
                            this.O = (int) (this.O * 1.2f);
                        }
                        this.O -= ul.M(8.0f);
                    }
                    g(k97Var, tL_messageActionStarGiftUnique, tL_starGiftUnique);
                    xa4 xa4Var = this.T;
                    if (!z) {
                        xa4Var.c(this.O);
                        return;
                    }
                    int round = Math.round(xa4Var.h ? xa4Var.g : xa4Var.f);
                    int i = this.O;
                    if (round != i) {
                        xa4Var.a(i);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        tL_messageActionStarGiftUnique = null;
        if (tL_messageActionStarGiftUnique != null) {
        }
        tL_messageActionStarGiftUnique = null;
        z2 = this.S;
        hmVar = this.e;
        imageReceiver = this.d;
        if (z2) {
            imageReceiver.I();
            hmVar.a();
            this.y.d.I();
        }
        this.Q = tL_messageActionStarGiftUnique;
        this.p = k97Var == null && k97Var.j2;
        if (tL_messageActionStarGiftUnique == null) {
        }
    }

    public final void g(k97 k97Var, TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        hsb hsbVar;
        float f;
        hsb hsbVar2;
        int i;
        int M;
        float f2 = this.O;
        boolean P3 = k97Var.P3();
        boolean z = !tL_messageActionStarGiftUnique.upgrade;
        int i2 = this.a;
        long e = z == P3 ? uic.h(i2).e() : k97.B0(k97Var.k);
        TLRPC.Peer peer = tL_messageActionStarGiftUnique.from_id;
        if (peer != null) {
            e = ai3.n(peer);
        }
        String s = ai3.s(e);
        float M2 = ul.M(10.0f) + 0.0f + ul.M(110.0f) + ul.M(9.33f);
        if (this.p) {
            hsbVar = new hsb(tL_starGiftUnique.title, 14.0f, ul.o());
            this.r = hsbVar;
        } else if (tL_messageActionStarGiftUnique.peer != null || ijc.C(k97.B0(k97Var.k))) {
            hsbVar = new hsb(fg6.M0(2131749830, null), 14.0f, ul.o());
            this.r = hsbVar;
        } else if (k97.B0(k97Var.k) != uic.h(i2).e()) {
            hsb hsbVar3 = new hsb(fg6.a0(null, null, 2131749831, s), 14.0f, ul.o());
            this.r = hsbVar3;
            hsbVar = hsbVar3;
        } else if (tL_starGiftUnique.crafted) {
            hsbVar = new hsb(fg6.M0(2131750415, null), 14.0f, ul.o());
            this.r = hsbVar;
        } else if (tL_messageActionStarGiftUnique.resale_amount != null) {
            hsbVar = new hsb(fg6.M0(2131750402, null), 14.0f, ul.o());
            this.r = hsbVar;
        } else {
            hsbVar = new hsb(fg6.M0(2131750380, null), 14.0f, ul.o());
            this.r = hsbVar;
        }
        this.q = (hsbVar.h() / 2.0f) + M2;
        float h = this.r.h() + M2 + ul.M(3.0f);
        if (this.p) {
            f = 2.0f;
            hsbVar2 = new hsb(fg6.H(',', "Gift2CollectionNumber", tL_starGiftUnique.num), 12.0f, ul.o());
            this.t = hsbVar2;
            i = i2;
        } else {
            f = 2.0f;
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            i = i2;
            hsbVar2 = new hsb(ez6.m(tL_starGiftUnique.num, ',', sb), 12.0f, null);
            this.t = hsbVar2;
        }
        this.s = (hsbVar2.h() / f) + h;
        float h2 = this.t.h() + h + ul.M(this.p ? 14.0f : 11.0f);
        ArrayList arrayList = this.w;
        arrayList.clear();
        this.u = 0.0f;
        this.v = 0.0f;
        TLRPC.TL_textWithEntities tL_textWithEntities = tL_messageActionStarGiftUnique.message;
        g05 g05Var = this.y;
        if (tL_textWithEntities != null) {
            TextPaint textPaint = g05Var.c;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities.text);
            k97.b(spannableStringBuilder, tL_textWithEntities.entities, false, false, false, false, 0);
            Spannable C5 = k97.C5(yx3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
            TLObject b2 = tL_messageActionStarGiftUnique.name_hidden ? null : tL_messageActionStarGiftUnique.from_id != null ? qh7.s1(i).b2(ai3.n(tL_messageActionStarGiftUnique.from_id)) : qh7.s1(i).b2(k97Var.a1());
            this.z = true;
            g05Var.c(b2);
            g05Var.m = C5;
            g05Var.s = -1;
            g05Var.b(((int) f2) - ul.M(24.0f));
            if (!this.N) {
                StaticLayout staticLayout = g05Var.n;
                if ((staticLayout != null ? staticLayout.getLineCount() : 0) > 3) {
                    this.N = true;
                    this.O = (int) ((Math.min(0.4f, ((g05Var.n != null ? r4.getLineCount() : 0) - 3) * 0.1f) + 1.0f) * this.O);
                    g(k97Var, tL_messageActionStarGiftUnique, tL_starGiftUnique);
                    return;
                }
            }
            float M3 = h2 + ul.M(4.0f);
            this.x = M3;
            h2 = M3 + g05Var.u + ul.M(3.0f);
        } else {
            this.z = false;
            g05Var.c(null);
            g05Var.m = null;
            g05Var.s = -1;
            if (this.m != null) {
                if (!arrayList.isEmpty()) {
                    h2 += ul.M(6.0f);
                }
                n2b n2bVar = new n2b(h2, fg6.M0(2131750341, null), this.m.name);
                arrayList.add(n2bVar);
                float f3 = f2 * 0.5f;
                hsb hsbVar4 = n2bVar.b;
                hsbVar4.p = f3;
                this.u = Math.max(this.u, hsbVar4.c);
                hsb hsbVar5 = n2bVar.c;
                hsbVar5.p = f3;
                this.v = Math.max(this.v, hsbVar5.c);
                h2 += n2bVar.a();
            }
            if (this.k != null) {
                if (!arrayList.isEmpty()) {
                    h2 += ul.M(6.0f);
                }
                n2b n2bVar2 = new n2b(h2, fg6.M0(2131750342, null), this.k.name);
                arrayList.add(n2bVar2);
                float f4 = f2 * 0.5f;
                hsb hsbVar6 = n2bVar2.b;
                hsbVar6.p = f4;
                this.u = Math.max(this.u, hsbVar6.c);
                hsb hsbVar7 = n2bVar2.c;
                hsbVar7.p = f4;
                this.v = Math.max(this.v, hsbVar7.c);
                h2 = n2bVar2.a() + h2;
            }
            if (this.l != null) {
                if (!arrayList.isEmpty()) {
                    h2 += ul.M(6.0f);
                }
                n2b n2bVar3 = new n2b(h2, fg6.M0(2131750334, null), this.l.name);
                arrayList.add(n2bVar3);
                float f5 = f2 * 0.5f;
                hsb hsbVar8 = n2bVar3.b;
                hsbVar8.p = f5;
                this.u = Math.max(this.u, hsbVar8.c);
                hsb hsbVar9 = n2bVar3.c;
                hsbVar9.p = f5;
                this.v = Math.max(this.v, hsbVar9.c);
                h2 += n2bVar3.a();
            }
        }
        float M4 = h2 + ul.M(11.66f);
        if (this.p) {
            M = ul.M(10.0f);
        } else {
            this.A = M4;
            this.C = new hsb(fg6.M0(2131749827, null), 14.0f, ul.o());
            float M5 = ul.M(30.0f);
            this.B = M5;
            M4 += M5;
            M = ul.M(11.0f);
        }
        this.P = (int) (M4 + M);
    }

    public final void h(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, String str) {
        Spanned spanned;
        float f = this.O;
        float M = ul.M(10.0f) + 0.0f + ul.M(110.0f) + ul.M(9.33f);
        hsb hsbVar = new hsb(fg6.a0(null, null, 2131749831, ai3.s(j)), 14.0f, ul.o());
        this.r = hsbVar;
        this.q = (hsbVar.h() / 2.0f) + M;
        float h = this.r.h() + M + ul.M(3.0f);
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        hsb hsbVar2 = new hsb(ez6.m(tL_starGiftUnique.num, ',', sb), 12.0f, null);
        this.t = hsbVar2;
        this.s = (hsbVar2.h() / 2.0f) + h;
        float h2 = this.t.h() + h + ul.M(11.0f);
        this.w.clear();
        this.u = 0.0f;
        this.v = 0.0f;
        g05 g05Var = this.y;
        TextPaint textPaint = g05Var.c;
        if (tL_textWithEntities == null || TextUtils.isEmpty(tL_textWithEntities.text)) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fg6.M0(2131749686, null));
            spannableStringBuilder.setSpan(new ForegroundColorSpan(-1593835521), 0, spannableStringBuilder.length(), 33);
            spanned = spannableStringBuilder;
        } else {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(tL_textWithEntities.text);
            k97.b(spannableStringBuilder2, tL_textWithEntities.entities, false, false, false, false, 0);
            spanned = k97.C5(yx3.m(spannableStringBuilder2, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
        }
        TLObject b2 = j != 0 ? qh7.s1(this.a).b2(j) : null;
        this.z = true;
        g05Var.c(b2);
        g05Var.m = spanned;
        g05Var.s = -1;
        g05Var.b(((int) f) - ul.M(24.0f));
        if (!this.N) {
            StaticLayout staticLayout = g05Var.n;
            if ((staticLayout != null ? staticLayout.getLineCount() : 0) > 3) {
                this.N = true;
                this.O = (int) ((Math.min(0.4f, ((g05Var.n != null ? r5.getLineCount() : 0) - 3) * 0.1f) + 1.0f) * this.O);
                h(tL_starGiftUnique, j, tL_textWithEntities, str);
                return;
            }
        }
        float M2 = h2 + ul.M(4.0f);
        this.x = M2;
        float M3 = M2 + g05Var.u + ul.M(3.0f) + ul.M(11.66f);
        this.A = M3;
        this.C = new hsb(str, 14.0f, ul.o());
        float M4 = ul.M(30.0f);
        this.B = M4;
        this.P = (int) (M3 + M4 + ul.M(11.0f));
    }
}
