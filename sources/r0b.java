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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class r0b {
    public float A;
    public float B;
    public mqb C;
    public final RectF D;
    private final Path E;
    public final Paint F;
    public final p5b G;
    public final t51 H;
    public final t51 I;
    public final t51 J;
    public final RectF K;
    public boolean L;
    public int M;
    public boolean N;
    public int O;
    public int P;
    public TLRPC.TL_messageActionStarGiftUnique Q;
    public s87 R;
    public boolean S;
    public final ta4 T;
    public iz4 U;
    public iz4 V;
    public final int a;
    public final View b;
    public final rtb c;
    public final ImageReceiver d;
    public final bm e;
    public int g;
    public RadialGradient h;
    public final d15 j;
    public TL_stars.starGiftAttributeBackdrop k;
    public TL_stars.starGiftAttributePattern l;
    public TL_stars.starGiftAttributeModel m;
    public boolean p;
    public float q;
    public mqb r;
    public float s;
    public mqb t;
    public float u;
    public float v;
    public float x;
    public final qz4 y;
    public boolean z;
    public final Paint f = new Paint(1);
    public final Matrix i = new Matrix();
    public final RectF n = new RectF();
    private final Path o = new Path();
    public final ArrayList w = new ArrayList();

    public r0b(int i, rtb rtbVar, View view) {
        qz4 qz4Var = new qz4();
        this.y = qz4Var;
        this.D = new RectF();
        this.E = new Path();
        this.F = new Paint();
        this.G = new p5b(1, 25);
        this.K = new RectF();
        this.T = new ta4(0, new woa(this, (byte) 5), j63.h, 320L);
        this.a = i;
        this.b = view;
        this.c = rtbVar;
        this.j = new d15(view, 1.0f);
        this.H = new t51(view);
        this.I = new t51(view);
        this.J = new t51(view);
        this.d = new ImageReceiver(view);
        this.e = new bm(ol.M(28.0f), view);
        qz4Var.r = view;
        qz4Var.d.p0(view);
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
        d15 d15Var = this.j;
        if (z && d15Var != null) {
            int i = this.M;
            int i2 = uub.b;
            if (i != i2) {
                this.M = i2;
                try {
                    d15Var.f(wtb.v0(wtb.q7, this.c));
                } catch (Exception e) {
                    ue4.g(e, true);
                }
            }
        }
        ta4 ta4Var = this.T;
        float f = ta4Var.f;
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
        this.o.addRoundRect(rectF, ol.M(14.0f), ol.M(14.0f), Path.Direction.CW);
        canvas.save();
        float a = this.I.a(0.0125f);
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        canvas.save();
        canvas.clipPath(this.o);
        canvas.drawPaint(paint);
        canvas.save();
        canvas.translate(f2, ol.M(65.0f));
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = this.k;
        bm bmVar = this.e;
        if (stargiftattributebackdrop2 != null) {
            bmVar.k(Integer.valueOf(stargiftattributebackdrop2.pattern_color | (-16777216)));
        }
        owa.a(canvas, 1, bmVar, rectF.width(), rectF.height(), 1.0f, 1.1f);
        canvas.restore();
        float M = ol.M(10.0f);
        float M2 = ol.M(110.0f);
        float M3 = ol.M(110.0f);
        ImageReceiver imageReceiver = this.d;
        imageReceiver.i0(f2 - (ol.M(110.0f) / 2.0f), M, M2, M3);
        imageReceiver.h(canvas, null);
        int p1 = wtb.p1(0.6f, -1);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop3 = this.k;
        if (stargiftattributebackdrop3 != null) {
            p1 = stargiftattributebackdrop3.text_color | (-16777216);
        }
        int i3 = p1;
        this.r.p = ta4Var.f - ol.M(12.0f);
        mqb mqbVar = this.r;
        mqbVar.c(f2 - (mqbVar.c / 2.0f), this.q, 1.0f, -1, canvas);
        this.t.p = ta4Var.f - ol.M(12.0f);
        mqb mqbVar2 = this.t;
        Canvas canvas2 = canvas;
        int i4 = i3;
        mqbVar2.c(f2 - (mqbVar2.c / 2.0f), this.s, 1.0f, i4, canvas2);
        if (this.z) {
            qz4 qz4Var = this.y;
            int i5 = qz4Var.t;
            int i6 = qz4Var.u;
            int i7 = (int) (f2 - (i5 / 2.0f));
            int i8 = (int) this.x;
            int i9 = i5 + i7;
            qz4Var.setBounds(i7, i8, i9, i8 + i6);
            float f4 = this.x;
            RectF rectF2 = this.K;
            rectF2.set(i7, f4, i9, i6 + f4);
            float a2 = this.J.a(0.04f);
            canvas2.save();
            canvas2.scale(a2, a2, rectF2.centerX(), rectF2.centerY());
            qz4Var.draw(canvas2);
            canvas2.restore();
        } else {
            float f5 = 9.0f;
            float M4 = this.u + ol.M(9.0f) + this.v;
            ArrayList arrayList = this.w;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                int i11 = i10 + 1;
                q0b q0bVar = (q0b) arrayList.get(i10);
                mqb mqbVar3 = q0bVar.b;
                float f6 = f2 - (M4 / 2.0f);
                mqbVar3.c((f6 + this.u) - mqbVar3.c, q0bVar.a, 1.0f, i4, canvas2);
                canvas2 = canvas;
                q0bVar.c.c(f6 + this.u + ol.M(r19), q0bVar.a, 1.0f, -1, canvas2);
                i4 = i4;
                i10 = i11;
                f5 = f5;
            }
        }
        int i12 = i4;
        if (!this.p) {
            float B = wt2.B(this.C.c, ol.M(30.0f), 2.0f, f2);
            float f7 = this.A;
            float e2 = ig4.e(this.C.c, ol.M(30.0f), 2.0f, f2);
            float f8 = this.A + this.B;
            RectF rectF3 = this.D;
            rectF3.set(B, f7, e2, f8);
            this.E.rewind();
            Path path = this.E;
            float f9 = this.B / 2.0f;
            path.addRoundRect(rectF3, f9, f9, Path.Direction.CW);
            int p12 = wtb.p1(0.13f, -16777216);
            Paint paint2 = this.F;
            paint2.setColor(p12);
            float a3 = this.H.a(0.075f);
            canvas2.scale(a3, a3, rectF3.centerX(), rectF3.centerY());
            canvas2.drawPath(this.E, paint2);
            canvas2.restore();
            d15Var.setBounds(((int) rectF.right) - ol.M(46.67f), ((int) rectF.top) - ol.M(1.33f), ol.M(1.33f) + ((int) rectF.right), ol.M(46.67f) + ((int) rectF.top));
            d15Var.y = i12;
            d15Var.draw(canvas2);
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
        p5b p5bVar = this.G;
        p5bVar.g(rectF2);
        p5bVar.d();
        p5bVar.a(canvas, wtb.p1(0.7f, -1));
        this.C.c(rectF2.left + ol.M(15.0f), rectF2.centerY(), 1.0f, -1, canvas);
        canvas.restore();
        View view = this.b;
        if (view instanceof em1) {
            ((em1) view).W();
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
                t51 t51Var = this.J;
                t51 t51Var2 = this.H;
                t51 t51Var3 = this.I;
                if (action != 0) {
                    t51Var3.c((!contains2 || contains || z) ? false : true);
                    t51Var2.c(contains);
                    t51Var.c(z);
                } else if (motionEvent.getAction() == 2) {
                    if (t51Var2.i && !contains) {
                        t51Var2.c(false);
                    } else if (t51Var.i && !z) {
                        t51Var.c(false);
                    } else if (t51Var3.i && !contains2) {
                        t51Var3.c(false);
                    }
                } else {
                    if (motionEvent.getAction() == 1 && t51Var.i) {
                        t51Var.c(false);
                        this.U.run();
                        return true;
                    }
                    if (motionEvent.getAction() == 1 && ((z2 = t51Var2.i) || t51Var3.i)) {
                        iz4 iz4Var = this.V;
                        if (iz4Var != null) {
                            if (z2) {
                                iz4Var.run();
                            }
                        } else if (this.L) {
                            e S = LaunchActivity.S();
                            if (S != null) {
                                wt2.v(null, 2131743521, b41.b0(S), R.raw.fire_on, 36);
                            }
                        } else {
                            p0b p0bVar = new p0b(this.b.getContext(), this.a, s87.B0(this.R.k), this.c, null);
                            p0bVar.g2(this.R, null);
                            p0bVar.show();
                        }
                        t51Var2.c(false);
                        t51Var3.c(false);
                        return true;
                    }
                    if (motionEvent.getAction() == 3 && (t51Var2.i || t51Var3.i || t51Var.i)) {
                        t51Var2.c(false);
                        t51Var3.c(false);
                        t51Var.c(false);
                        return true;
                    }
                }
                return !t51Var2.i || t51Var3.i || t51Var.i;
            }
        }
        z = false;
        boolean contains22 = this.n.contains(motionEvent.getX() - f, motionEvent.getY() - f2);
        action = motionEvent.getAction();
        t51 t51Var4 = this.J;
        t51 t51Var22 = this.H;
        t51 t51Var32 = this.I;
        if (action != 0) {
        }
        if (t51Var22.i) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(s87 s87Var, boolean z) {
        TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique;
        boolean z2;
        bm bmVar;
        ImageReceiver imageReceiver;
        TLRPC.Message message;
        this.N = false;
        this.R = s87Var;
        if (s87Var != null && (message = s87Var.k) != null) {
            TLRPC.MessageAction messageAction = message.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                if (tL_messageActionStarGiftUnique != null || tL_messageActionStarGiftUnique.refunded || !(tL_messageActionStarGiftUnique.gift instanceof TL_stars.TL_starGiftUnique)) {
                    tL_messageActionStarGiftUnique = null;
                }
                z2 = this.S;
                bmVar = this.e;
                imageReceiver = this.d;
                if (z2 && tL_messageActionStarGiftUnique != null && this.Q == null) {
                    imageReceiver.I();
                    bmVar.a();
                    this.y.d.I();
                }
                this.Q = tL_messageActionStarGiftUnique;
                this.p = s87Var == null && s87Var.j2;
                if (tL_messageActionStarGiftUnique == null) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) tL_messageActionStarGiftUnique.gift;
                    this.k = (TL_stars.starGiftAttributeBackdrop) b3b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
                    this.l = (TL_stars.starGiftAttributePattern) b3b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class);
                    TL_stars.starGiftAttributeModel stargiftattributemodel = this.m;
                    this.m = (TL_stars.starGiftAttributeModel) b3b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class);
                    this.h = null;
                    this.f.setShader(null);
                    TL_stars.starGiftAttributePattern stargiftattributepattern = this.l;
                    if (stargiftattributepattern != null) {
                        bmVar.i(stargiftattributepattern.document, z);
                    } else {
                        bmVar.g(null, z);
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
                        e5b.e1(imageReceiver, this.m.document, ds7.u1);
                    }
                    boolean z3 = tL_starGiftUnique.burned;
                    this.L = z3;
                    d15 d15Var = this.j;
                    if (z3) {
                        d15Var.f(wtb.v0(wtb.q7, this.c));
                        this.M = uub.b;
                        d15Var.h(11, of6.M0(2131749831, null), true);
                    } else {
                        d15Var.e(this.k, true, false);
                        d15Var.h(11, of6.M0(2131749832, null), true);
                    }
                    if (this.p) {
                        this.O = ol.M(200.0f);
                    } else {
                        this.O = z00.y(64.0f, (ol.q.y - a.getCurrentActionBarHeight()) - ol.m, (int) (ol.P1() ? ol.Q0() * 0.6f : (ol.q.x * 0.62f) - ol.M(34.0f)));
                        if (!ol.P1()) {
                            this.O = (int) (this.O * 1.2f);
                        }
                        this.O -= ol.M(8.0f);
                    }
                    g(s87Var, tL_messageActionStarGiftUnique, tL_starGiftUnique);
                    ta4 ta4Var = this.T;
                    if (!z) {
                        ta4Var.c(this.O);
                        return;
                    }
                    int round = Math.round(ta4Var.h ? ta4Var.g : ta4Var.f);
                    int i = this.O;
                    if (round != i) {
                        ta4Var.a(i);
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
        bmVar = this.e;
        imageReceiver = this.d;
        if (z2) {
            imageReceiver.I();
            bmVar.a();
            this.y.d.I();
        }
        this.Q = tL_messageActionStarGiftUnique;
        this.p = s87Var == null && s87Var.j2;
        if (tL_messageActionStarGiftUnique == null) {
        }
    }

    public final void g(s87 s87Var, TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        mqb mqbVar;
        float f;
        mqb mqbVar2;
        int i;
        int M;
        float f2 = this.O;
        boolean O3 = s87Var.O3();
        boolean z = !tL_messageActionStarGiftUnique.upgrade;
        int i2 = this.a;
        long e = z == O3 ? xgc.h(i2).e() : s87.B0(s87Var.k);
        TLRPC.Peer peer = tL_messageActionStarGiftUnique.from_id;
        if (peer != null) {
            e = uh3.n(peer);
        }
        String s = uh3.s(e);
        float M2 = ol.M(10.0f) + 0.0f + ol.M(110.0f) + ol.M(9.33f);
        if (this.p) {
            mqbVar = new mqb(tL_starGiftUnique.title, 14.0f, ol.o());
            this.r = mqbVar;
        } else if (tL_messageActionStarGiftUnique.peer != null || lhc.C(s87.B0(s87Var.k))) {
            mqbVar = new mqb(of6.M0(2131749829, null), 14.0f, ol.o());
            this.r = mqbVar;
        } else if (s87.B0(s87Var.k) != xgc.h(i2).e()) {
            mqb mqbVar3 = new mqb(of6.a0(null, null, 2131749830, s), 14.0f, ol.o());
            this.r = mqbVar3;
            mqbVar = mqbVar3;
        } else if (tL_starGiftUnique.crafted) {
            mqbVar = new mqb(of6.M0(2131750414, null), 14.0f, ol.o());
            this.r = mqbVar;
        } else if (tL_messageActionStarGiftUnique.resale_amount != null) {
            mqbVar = new mqb(of6.M0(2131750401, null), 14.0f, ol.o());
            this.r = mqbVar;
        } else {
            mqbVar = new mqb(of6.M0(2131750379, null), 14.0f, ol.o());
            this.r = mqbVar;
        }
        this.q = (mqbVar.h() / 2.0f) + M2;
        float h = this.r.h() + M2 + ol.M(3.0f);
        if (this.p) {
            f = 2.0f;
            mqbVar2 = new mqb(of6.H(',', "Gift2CollectionNumber", tL_starGiftUnique.num), 12.0f, ol.o());
            this.t = mqbVar2;
            i = i2;
        } else {
            f = 2.0f;
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            i = i2;
            mqbVar2 = new mqb(my6.m(tL_starGiftUnique.num, ',', sb), 12.0f, null);
            this.t = mqbVar2;
        }
        this.s = (mqbVar2.h() / f) + h;
        float h2 = this.t.h() + h + ol.M(this.p ? 14.0f : 11.0f);
        ArrayList arrayList = this.w;
        arrayList.clear();
        this.u = 0.0f;
        this.v = 0.0f;
        TLRPC.TL_textWithEntities tL_textWithEntities = tL_messageActionStarGiftUnique.message;
        qz4 qz4Var = this.y;
        if (tL_textWithEntities != null) {
            TextPaint textPaint = qz4Var.c;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities.text);
            s87.b(spannableStringBuilder, tL_textWithEntities.entities, false, false, false, false, 0);
            Spannable B5 = s87.B5(sx3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
            TLObject b2 = tL_messageActionStarGiftUnique.name_hidden ? null : tL_messageActionStarGiftUnique.from_id != null ? yg7.s1(i).b2(uh3.n(tL_messageActionStarGiftUnique.from_id)) : yg7.s1(i).b2(s87Var.Z0());
            this.z = true;
            qz4Var.c(b2);
            qz4Var.m = B5;
            qz4Var.s = -1;
            qz4Var.b(((int) f2) - ol.M(24.0f));
            if (!this.N) {
                StaticLayout staticLayout = qz4Var.n;
                if ((staticLayout != null ? staticLayout.getLineCount() : 0) > 3) {
                    this.N = true;
                    this.O = (int) ((Math.min(0.4f, ((qz4Var.n != null ? r4.getLineCount() : 0) - 3) * 0.1f) + 1.0f) * this.O);
                    g(s87Var, tL_messageActionStarGiftUnique, tL_starGiftUnique);
                    return;
                }
            }
            float M3 = h2 + ol.M(4.0f);
            this.x = M3;
            h2 = M3 + qz4Var.u + ol.M(3.0f);
        } else {
            this.z = false;
            qz4Var.c(null);
            qz4Var.m = null;
            qz4Var.s = -1;
            if (this.m != null) {
                if (!arrayList.isEmpty()) {
                    h2 += ol.M(6.0f);
                }
                q0b q0bVar = new q0b(h2, of6.M0(2131750340, null), this.m.name);
                arrayList.add(q0bVar);
                float f3 = f2 * 0.5f;
                mqb mqbVar4 = q0bVar.b;
                mqbVar4.p = f3;
                this.u = Math.max(this.u, mqbVar4.c);
                mqb mqbVar5 = q0bVar.c;
                mqbVar5.p = f3;
                this.v = Math.max(this.v, mqbVar5.c);
                h2 += q0bVar.a();
            }
            if (this.k != null) {
                if (!arrayList.isEmpty()) {
                    h2 += ol.M(6.0f);
                }
                q0b q0bVar2 = new q0b(h2, of6.M0(2131750341, null), this.k.name);
                arrayList.add(q0bVar2);
                float f4 = f2 * 0.5f;
                mqb mqbVar6 = q0bVar2.b;
                mqbVar6.p = f4;
                this.u = Math.max(this.u, mqbVar6.c);
                mqb mqbVar7 = q0bVar2.c;
                mqbVar7.p = f4;
                this.v = Math.max(this.v, mqbVar7.c);
                h2 = q0bVar2.a() + h2;
            }
            if (this.l != null) {
                if (!arrayList.isEmpty()) {
                    h2 += ol.M(6.0f);
                }
                q0b q0bVar3 = new q0b(h2, of6.M0(2131750333, null), this.l.name);
                arrayList.add(q0bVar3);
                float f5 = f2 * 0.5f;
                mqb mqbVar8 = q0bVar3.b;
                mqbVar8.p = f5;
                this.u = Math.max(this.u, mqbVar8.c);
                mqb mqbVar9 = q0bVar3.c;
                mqbVar9.p = f5;
                this.v = Math.max(this.v, mqbVar9.c);
                h2 += q0bVar3.a();
            }
        }
        float M4 = h2 + ol.M(11.66f);
        if (this.p) {
            M = ol.M(10.0f);
        } else {
            this.A = M4;
            this.C = new mqb(of6.M0(2131749826, null), 14.0f, ol.o());
            float M5 = ol.M(30.0f);
            this.B = M5;
            M4 += M5;
            M = ol.M(11.0f);
        }
        this.P = (int) (M4 + M);
    }

    public final void h(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, String str) {
        Spanned spanned;
        float f = this.O;
        float M = ol.M(10.0f) + 0.0f + ol.M(110.0f) + ol.M(9.33f);
        mqb mqbVar = new mqb(of6.a0(null, null, 2131749830, uh3.s(j)), 14.0f, ol.o());
        this.r = mqbVar;
        this.q = (mqbVar.h() / 2.0f) + M;
        float h = this.r.h() + M + ol.M(3.0f);
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        mqb mqbVar2 = new mqb(my6.m(tL_starGiftUnique.num, ',', sb), 12.0f, null);
        this.t = mqbVar2;
        this.s = (mqbVar2.h() / 2.0f) + h;
        float h2 = this.t.h() + h + ol.M(11.0f);
        this.w.clear();
        this.u = 0.0f;
        this.v = 0.0f;
        qz4 qz4Var = this.y;
        TextPaint textPaint = qz4Var.c;
        if (tL_textWithEntities == null || TextUtils.isEmpty(tL_textWithEntities.text)) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(of6.M0(2131749685, null));
            spannableStringBuilder.setSpan(new ForegroundColorSpan(-1593835521), 0, spannableStringBuilder.length(), 33);
            spanned = spannableStringBuilder;
        } else {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(tL_textWithEntities.text);
            s87.b(spannableStringBuilder2, tL_textWithEntities.entities, false, false, false, false, 0);
            spanned = s87.B5(sx3.m(spannableStringBuilder2, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
        }
        TLObject b2 = j != 0 ? yg7.s1(this.a).b2(j) : null;
        this.z = true;
        qz4Var.c(b2);
        qz4Var.m = spanned;
        qz4Var.s = -1;
        qz4Var.b(((int) f) - ol.M(24.0f));
        if (!this.N) {
            StaticLayout staticLayout = qz4Var.n;
            if ((staticLayout != null ? staticLayout.getLineCount() : 0) > 3) {
                this.N = true;
                this.O = (int) ((Math.min(0.4f, ((qz4Var.n != null ? r5.getLineCount() : 0) - 3) * 0.1f) + 1.0f) * this.O);
                h(tL_starGiftUnique, j, tL_textWithEntities, str);
                return;
            }
        }
        float M2 = h2 + ol.M(4.0f);
        this.x = M2;
        float M3 = M2 + qz4Var.u + ol.M(3.0f) + ol.M(11.66f);
        this.A = M3;
        this.C = new mqb(str, 14.0f, ol.o());
        float M4 = ol.M(30.0f);
        this.B = M4;
        this.P = (int) (M3 + M4 + ol.M(11.0f));
    }
}
