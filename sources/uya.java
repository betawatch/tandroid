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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class uya {
    public float A;
    public float B;
    public mob C;
    public final RectF D;
    private final Path E;
    public final Paint F;
    public final s3b G;
    public final w41 H;
    public final w41 I;
    public final w41 J;
    public final RectF K;
    public boolean L;
    public int M;
    public boolean N;
    public int O;
    public int P;
    public TLRPC.TL_messageActionStarGiftUnique Q;
    public a77 R;
    public boolean S;
    public final e94 T;
    public sx4 U;
    public sx4 V;
    public final int a;
    public final View b;
    public final trb c;
    public final ImageReceiver d;
    public final ul e;
    public int g;
    public RadialGradient h;
    public final nz4 j;
    public TL_stars.starGiftAttributeBackdrop k;
    public TL_stars.starGiftAttributePattern l;
    public TL_stars.starGiftAttributeModel m;
    public boolean p;
    public float q;
    public mob r;
    public float s;
    public mob t;
    public float u;
    public float v;
    public float x;
    public final ay4 y;
    public boolean z;
    public final Paint f = new Paint(1);
    public final Matrix i = new Matrix();
    public final RectF n = new RectF();
    private final Path o = new Path();
    public final ArrayList w = new ArrayList();

    public uya(int i, trb trbVar, View view) {
        ay4 ay4Var = new ay4();
        this.y = ay4Var;
        this.D = new RectF();
        this.E = new Path();
        this.F = new Paint();
        this.G = new s3b(1, 25);
        this.K = new RectF();
        this.T = new e94(0, new bna(this, (byte) 5), v43.h, 320L);
        this.a = i;
        this.b = view;
        this.c = trbVar;
        this.j = new nz4(view, 1.0f);
        this.H = new w41(view);
        this.I = new w41(view);
        this.J = new w41(view);
        this.d = new ImageReceiver(view);
        this.e = new ul(hl.M(28.0f), view);
        ay4Var.r = view;
        ay4Var.d.p0(view);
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
        nz4 nz4Var = this.j;
        if (z && nz4Var != null) {
            int i = this.M;
            int i2 = vsb.b;
            if (i != i2) {
                this.M = i2;
                try {
                    nz4Var.f(xrb.v0(xrb.q7, this.c));
                } catch (Exception e) {
                    ed4.g(e, true);
                }
            }
        }
        e94 e94Var = this.T;
        float f = e94Var.f;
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
        this.o.addRoundRect(rectF, hl.M(14.0f), hl.M(14.0f), Path.Direction.CW);
        canvas.save();
        float a = this.I.a(0.0125f);
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        canvas.save();
        canvas.clipPath(this.o);
        canvas.drawPaint(paint);
        canvas.save();
        canvas.translate(f2, hl.M(65.0f));
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = this.k;
        ul ulVar = this.e;
        if (stargiftattributebackdrop2 != null) {
            ulVar.k(Integer.valueOf(stargiftattributebackdrop2.pattern_color | (-16777216)));
        }
        rua.a(canvas, 1, ulVar, rectF.width(), rectF.height(), 1.0f, 1.1f);
        canvas.restore();
        float M = hl.M(10.0f);
        float M2 = hl.M(110.0f);
        float M3 = hl.M(110.0f);
        ImageReceiver imageReceiver = this.d;
        imageReceiver.i0(f2 - (hl.M(110.0f) / 2.0f), M, M2, M3);
        imageReceiver.h(canvas, null);
        int p1 = xrb.p1(0.6f, -1);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop3 = this.k;
        if (stargiftattributebackdrop3 != null) {
            p1 = stargiftattributebackdrop3.text_color | (-16777216);
        }
        int i3 = p1;
        this.r.p = e94Var.f - hl.M(12.0f);
        mob mobVar = this.r;
        mobVar.c(f2 - (mobVar.c / 2.0f), this.q, 1.0f, -1, canvas);
        this.t.p = e94Var.f - hl.M(12.0f);
        mob mobVar2 = this.t;
        Canvas canvas2 = canvas;
        int i4 = i3;
        mobVar2.c(f2 - (mobVar2.c / 2.0f), this.s, 1.0f, i4, canvas2);
        if (this.z) {
            ay4 ay4Var = this.y;
            int i5 = ay4Var.t;
            int i6 = ay4Var.u;
            int i7 = (int) (f2 - (i5 / 2.0f));
            int i8 = (int) this.x;
            int i9 = i5 + i7;
            ay4Var.setBounds(i7, i8, i9, i8 + i6);
            float f4 = this.x;
            RectF rectF2 = this.K;
            rectF2.set(i7, f4, i9, i6 + f4);
            float a2 = this.J.a(0.04f);
            canvas2.save();
            canvas2.scale(a2, a2, rectF2.centerX(), rectF2.centerY());
            ay4Var.draw(canvas2);
            canvas2.restore();
        } else {
            float f5 = 9.0f;
            float M4 = this.u + hl.M(9.0f) + this.v;
            ArrayList arrayList = this.w;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                int i11 = i10 + 1;
                tya tyaVar = (tya) arrayList.get(i10);
                mob mobVar3 = tyaVar.b;
                float f6 = f2 - (M4 / 2.0f);
                mobVar3.c((f6 + this.u) - mobVar3.c, tyaVar.a, 1.0f, i4, canvas2);
                canvas2 = canvas;
                tyaVar.c.c(f6 + this.u + hl.M(r19), tyaVar.a, 1.0f, -1, canvas2);
                i4 = i4;
                i10 = i11;
                f5 = f5;
            }
        }
        int i12 = i4;
        if (!this.p) {
            float B = ls2.B(this.C.c, hl.M(30.0f), 2.0f, f2);
            float f7 = this.A;
            float e2 = se4.e(this.C.c, hl.M(30.0f), 2.0f, f2);
            float f8 = this.A + this.B;
            RectF rectF3 = this.D;
            rectF3.set(B, f7, e2, f8);
            this.E.rewind();
            Path path = this.E;
            float f9 = this.B / 2.0f;
            path.addRoundRect(rectF3, f9, f9, Path.Direction.CW);
            int p12 = xrb.p1(0.13f, -16777216);
            Paint paint2 = this.F;
            paint2.setColor(p12);
            float a3 = this.H.a(0.075f);
            canvas2.scale(a3, a3, rectF3.centerX(), rectF3.centerY());
            canvas2.drawPath(this.E, paint2);
            canvas2.restore();
            nz4Var.setBounds(((int) rectF.right) - hl.M(46.67f), ((int) rectF.top) - hl.M(1.33f), hl.M(1.33f) + ((int) rectF.right), hl.M(46.67f) + ((int) rectF.top));
            nz4Var.y = i12;
            nz4Var.draw(canvas2);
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
        s3b s3bVar = this.G;
        s3bVar.g(rectF2);
        s3bVar.d();
        s3bVar.a(canvas, xrb.p1(0.7f, -1));
        this.C.c(rectF2.left + hl.M(15.0f), rectF2.centerY(), 1.0f, -1, canvas);
        canvas.restore();
        View view = this.b;
        if (view instanceof fl1) {
            ((fl1) view).V();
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
                w41 w41Var = this.J;
                w41 w41Var2 = this.H;
                w41 w41Var3 = this.I;
                if (action != 0) {
                    w41Var3.c((!contains2 || contains || z) ? false : true);
                    w41Var2.c(contains);
                    w41Var.c(z);
                } else if (motionEvent.getAction() == 2) {
                    if (w41Var2.i && !contains) {
                        w41Var2.c(false);
                    } else if (w41Var.i && !z) {
                        w41Var.c(false);
                    } else if (w41Var3.i && !contains2) {
                        w41Var3.c(false);
                    }
                } else {
                    if (motionEvent.getAction() == 1 && w41Var.i) {
                        w41Var.c(false);
                        this.U.run();
                        return true;
                    }
                    if (motionEvent.getAction() == 1 && ((z2 = w41Var2.i) || w41Var3.i)) {
                        sx4 sx4Var = this.V;
                        if (sx4Var != null) {
                            if (z2) {
                                sx4Var.run();
                            }
                        } else if (this.L) {
                            e S = LaunchActivity.S();
                            if (S != null) {
                                ls2.u(null, 2131743527, e31.b0(S), R.raw.fire_on, 36);
                            }
                        } else {
                            sya syaVar = new sya(this.b.getContext(), this.a, a77.B0(this.R.k), this.c, null);
                            syaVar.m2(this.R, null);
                            syaVar.show();
                        }
                        w41Var2.c(false);
                        w41Var3.c(false);
                        return true;
                    }
                    if (motionEvent.getAction() == 3 && (w41Var2.i || w41Var3.i || w41Var.i)) {
                        w41Var2.c(false);
                        w41Var3.c(false);
                        w41Var.c(false);
                        return true;
                    }
                }
                return !w41Var2.i || w41Var3.i || w41Var.i;
            }
        }
        z = false;
        boolean contains22 = this.n.contains(motionEvent.getX() - f, motionEvent.getY() - f2);
        action = motionEvent.getAction();
        w41 w41Var4 = this.J;
        w41 w41Var22 = this.H;
        w41 w41Var32 = this.I;
        if (action != 0) {
        }
        if (w41Var22.i) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(a77 a77Var, boolean z) {
        TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique;
        boolean z2;
        ul ulVar;
        ImageReceiver imageReceiver;
        TLRPC.Message message;
        this.N = false;
        this.R = a77Var;
        if (a77Var != null && (message = a77Var.k) != null) {
            TLRPC.MessageAction messageAction = message.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                if (tL_messageActionStarGiftUnique != null || tL_messageActionStarGiftUnique.refunded || !(tL_messageActionStarGiftUnique.gift instanceof TL_stars.TL_starGiftUnique)) {
                    tL_messageActionStarGiftUnique = null;
                }
                z2 = this.S;
                ulVar = this.e;
                imageReceiver = this.d;
                if (z2 && tL_messageActionStarGiftUnique != null && this.Q == null) {
                    imageReceiver.I();
                    ulVar.a();
                    this.y.d.I();
                }
                this.Q = tL_messageActionStarGiftUnique;
                this.p = a77Var == null && a77Var.j2;
                if (tL_messageActionStarGiftUnique == null) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) tL_messageActionStarGiftUnique.gift;
                    this.k = (TL_stars.starGiftAttributeBackdrop) e1b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
                    this.l = (TL_stars.starGiftAttributePattern) e1b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class);
                    TL_stars.starGiftAttributeModel stargiftattributemodel = this.m;
                    this.m = (TL_stars.starGiftAttributeModel) e1b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class);
                    this.h = null;
                    this.f.setShader(null);
                    TL_stars.starGiftAttributePattern stargiftattributepattern = this.l;
                    if (stargiftattributepattern != null) {
                        ulVar.i(stargiftattributepattern.document, z);
                    } else {
                        ulVar.g(null, z);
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
                        h3b.d1(imageReceiver, this.m.document, lq7.u1);
                    }
                    boolean z3 = tL_starGiftUnique.burned;
                    this.L = z3;
                    nz4 nz4Var = this.j;
                    if (z3) {
                        nz4Var.f(xrb.v0(xrb.q7, this.c));
                        this.M = vsb.b;
                        nz4Var.h(11, xd6.M0(2131749831, null), true);
                    } else {
                        nz4Var.e(this.k, true, false);
                        nz4Var.h(11, xd6.M0(2131749832, null), true);
                    }
                    if (this.p) {
                        this.O = hl.M(200.0f);
                    } else {
                        this.O = b00.y(64.0f, (hl.q.y - a.getCurrentActionBarHeight()) - hl.m, (int) (hl.P1() ? hl.Q0() * 0.6f : (hl.q.x * 0.62f) - hl.M(34.0f)));
                        if (!hl.P1()) {
                            this.O = (int) (this.O * 1.2f);
                        }
                        this.O -= hl.M(8.0f);
                    }
                    g(a77Var, tL_messageActionStarGiftUnique, tL_starGiftUnique);
                    e94 e94Var = this.T;
                    if (!z) {
                        e94Var.c(this.O);
                        return;
                    }
                    int round = Math.round(e94Var.h ? e94Var.g : e94Var.f);
                    int i = this.O;
                    if (round != i) {
                        e94Var.a(i);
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
        ulVar = this.e;
        imageReceiver = this.d;
        if (z2) {
            imageReceiver.I();
            ulVar.a();
            this.y.d.I();
        }
        this.Q = tL_messageActionStarGiftUnique;
        this.p = a77Var == null && a77Var.j2;
        if (tL_messageActionStarGiftUnique == null) {
        }
    }

    public final void g(a77 a77Var, TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        mob mobVar;
        float f;
        mob mobVar2;
        int i;
        int M;
        float f2 = this.O;
        boolean O3 = a77Var.O3();
        boolean z = !tL_messageActionStarGiftUnique.upgrade;
        int i2 = this.a;
        long e = z == O3 ? wec.h(i2).e() : a77.B0(a77Var.k);
        TLRPC.Peer peer = tL_messageActionStarGiftUnique.from_id;
        if (peer != null) {
            e = ig3.n(peer);
        }
        String s = ig3.s(e);
        float M2 = hl.M(10.0f) + 0.0f + hl.M(110.0f) + hl.M(9.33f);
        if (this.p) {
            mobVar = new mob(tL_starGiftUnique.title, 14.0f, hl.o());
            this.r = mobVar;
        } else if (tL_messageActionStarGiftUnique.peer != null || jfc.C(a77.B0(a77Var.k))) {
            mobVar = new mob(xd6.M0(2131749829, null), 14.0f, hl.o());
            this.r = mobVar;
        } else if (a77.B0(a77Var.k) != wec.h(i2).e()) {
            mob mobVar3 = new mob(xd6.a0(null, null, 2131749830, s), 14.0f, hl.o());
            this.r = mobVar3;
            mobVar = mobVar3;
        } else if (tL_starGiftUnique.crafted) {
            mobVar = new mob(xd6.M0(2131750414, null), 14.0f, hl.o());
            this.r = mobVar;
        } else if (tL_messageActionStarGiftUnique.resale_amount != null) {
            mobVar = new mob(xd6.M0(2131750401, null), 14.0f, hl.o());
            this.r = mobVar;
        } else {
            mobVar = new mob(xd6.M0(2131750379, null), 14.0f, hl.o());
            this.r = mobVar;
        }
        this.q = (mobVar.h() / 2.0f) + M2;
        float h = this.r.h() + M2 + hl.M(3.0f);
        if (this.p) {
            f = 2.0f;
            mobVar2 = new mob(xd6.H(',', "Gift2CollectionNumber", tL_starGiftUnique.num), 12.0f, hl.o());
            this.t = mobVar2;
            i = i2;
        } else {
            f = 2.0f;
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            i = i2;
            mobVar2 = new mob(uv6.m(tL_starGiftUnique.num, ',', sb), 12.0f, null);
            this.t = mobVar2;
        }
        this.s = (mobVar2.h() / f) + h;
        float h2 = this.t.h() + h + hl.M(this.p ? 14.0f : 11.0f);
        ArrayList arrayList = this.w;
        arrayList.clear();
        this.u = 0.0f;
        this.v = 0.0f;
        TLRPC.TL_textWithEntities tL_textWithEntities = tL_messageActionStarGiftUnique.message;
        ay4 ay4Var = this.y;
        if (tL_textWithEntities != null) {
            TextPaint textPaint = ay4Var.c;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities.text);
            a77.b(spannableStringBuilder, tL_textWithEntities.entities, false, false, false, false, 0);
            Spannable A5 = a77.A5(bw3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
            TLObject b2 = tL_messageActionStarGiftUnique.name_hidden ? null : tL_messageActionStarGiftUnique.from_id != null ? ef7.s1(i).b2(ig3.n(tL_messageActionStarGiftUnique.from_id)) : ef7.s1(i).b2(a77Var.Z0());
            this.z = true;
            ay4Var.c(b2);
            ay4Var.m = A5;
            ay4Var.s = -1;
            ay4Var.b(((int) f2) - hl.M(24.0f));
            if (!this.N) {
                StaticLayout staticLayout = ay4Var.n;
                if ((staticLayout != null ? staticLayout.getLineCount() : 0) > 3) {
                    this.N = true;
                    this.O = (int) ((Math.min(0.4f, ((ay4Var.n != null ? r4.getLineCount() : 0) - 3) * 0.1f) + 1.0f) * this.O);
                    g(a77Var, tL_messageActionStarGiftUnique, tL_starGiftUnique);
                    return;
                }
            }
            float M3 = h2 + hl.M(4.0f);
            this.x = M3;
            h2 = M3 + ay4Var.u + hl.M(3.0f);
        } else {
            this.z = false;
            ay4Var.c(null);
            ay4Var.m = null;
            ay4Var.s = -1;
            if (this.m != null) {
                if (!arrayList.isEmpty()) {
                    h2 += hl.M(6.0f);
                }
                tya tyaVar = new tya(h2, xd6.M0(2131750340, null), this.m.name);
                arrayList.add(tyaVar);
                float f3 = f2 * 0.5f;
                mob mobVar4 = tyaVar.b;
                mobVar4.p = f3;
                this.u = Math.max(this.u, mobVar4.c);
                mob mobVar5 = tyaVar.c;
                mobVar5.p = f3;
                this.v = Math.max(this.v, mobVar5.c);
                h2 += tyaVar.a();
            }
            if (this.k != null) {
                if (!arrayList.isEmpty()) {
                    h2 += hl.M(6.0f);
                }
                tya tyaVar2 = new tya(h2, xd6.M0(2131750341, null), this.k.name);
                arrayList.add(tyaVar2);
                float f4 = f2 * 0.5f;
                mob mobVar6 = tyaVar2.b;
                mobVar6.p = f4;
                this.u = Math.max(this.u, mobVar6.c);
                mob mobVar7 = tyaVar2.c;
                mobVar7.p = f4;
                this.v = Math.max(this.v, mobVar7.c);
                h2 = tyaVar2.a() + h2;
            }
            if (this.l != null) {
                if (!arrayList.isEmpty()) {
                    h2 += hl.M(6.0f);
                }
                tya tyaVar3 = new tya(h2, xd6.M0(2131750333, null), this.l.name);
                arrayList.add(tyaVar3);
                float f5 = f2 * 0.5f;
                mob mobVar8 = tyaVar3.b;
                mobVar8.p = f5;
                this.u = Math.max(this.u, mobVar8.c);
                mob mobVar9 = tyaVar3.c;
                mobVar9.p = f5;
                this.v = Math.max(this.v, mobVar9.c);
                h2 += tyaVar3.a();
            }
        }
        float M4 = h2 + hl.M(11.66f);
        if (this.p) {
            M = hl.M(10.0f);
        } else {
            this.A = M4;
            this.C = new mob(xd6.M0(2131749826, null), 14.0f, hl.o());
            float M5 = hl.M(30.0f);
            this.B = M5;
            M4 += M5;
            M = hl.M(11.0f);
        }
        this.P = (int) (M4 + M);
    }

    public final void h(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, String str) {
        Spanned spanned;
        float f = this.O;
        float M = hl.M(10.0f) + 0.0f + hl.M(110.0f) + hl.M(9.33f);
        mob mobVar = new mob(xd6.a0(null, null, 2131749830, ig3.s(j)), 14.0f, hl.o());
        this.r = mobVar;
        this.q = (mobVar.h() / 2.0f) + M;
        float h = this.r.h() + M + hl.M(3.0f);
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        mob mobVar2 = new mob(uv6.m(tL_starGiftUnique.num, ',', sb), 12.0f, null);
        this.t = mobVar2;
        this.s = (mobVar2.h() / 2.0f) + h;
        float h2 = this.t.h() + h + hl.M(11.0f);
        this.w.clear();
        this.u = 0.0f;
        this.v = 0.0f;
        ay4 ay4Var = this.y;
        TextPaint textPaint = ay4Var.c;
        if (tL_textWithEntities == null || TextUtils.isEmpty(tL_textWithEntities.text)) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(xd6.M0(2131749685, null));
            spannableStringBuilder.setSpan(new ForegroundColorSpan(-1593835521), 0, spannableStringBuilder.length(), 33);
            spanned = spannableStringBuilder;
        } else {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(tL_textWithEntities.text);
            a77.b(spannableStringBuilder2, tL_textWithEntities.entities, false, false, false, false, 0);
            spanned = a77.A5(bw3.m(spannableStringBuilder2, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
        }
        TLObject b2 = j != 0 ? ef7.s1(this.a).b2(j) : null;
        this.z = true;
        ay4Var.c(b2);
        ay4Var.m = spanned;
        ay4Var.s = -1;
        ay4Var.b(((int) f) - hl.M(24.0f));
        if (!this.N) {
            StaticLayout staticLayout = ay4Var.n;
            if ((staticLayout != null ? staticLayout.getLineCount() : 0) > 3) {
                this.N = true;
                this.O = (int) ((Math.min(0.4f, ((ay4Var.n != null ? r5.getLineCount() : 0) - 3) * 0.1f) + 1.0f) * this.O);
                h(tL_starGiftUnique, j, tL_textWithEntities, str);
                return;
            }
        }
        float M2 = h2 + hl.M(4.0f);
        this.x = M2;
        float M3 = M2 + ay4Var.u + hl.M(3.0f) + hl.M(11.66f);
        this.A = M3;
        this.C = new mob(str, 14.0f, hl.o());
        float M4 = hl.M(30.0f);
        this.B = M4;
        this.P = (int) (M3 + M4 + hl.M(11.0f));
    }
}
