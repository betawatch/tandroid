// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public class md6 extends View {
    public final Drawable E;
    public final Paint F;
    public boolean G;
    public dxb H;
    public final Paint I;
    public boolean J;
    public dxb K;
    public boolean L;
    public dxb M;
    public boolean N;
    public final TextPaint O;
    public StaticLayout P;
    public float Q;
    public float R;
    public boolean S;
    public boolean T;
    public final ImageReceiver U;
    public boolean V;
    public int W;
    public int a;
    public ld6 a0;
    public int b;
    public float b0;
    public boolean c;
    public float c0;
    public boolean d;
    public float d0;
    public final float e;
    public float e0;
    public final int f;
    public int f0;
    public final RectF g0;
    public final int h;
    public final RectF h0;
    private final Path i0;
    private final Path j0;
    public final RectF k0;
    public final RectF l0;
    public final gn m0;
    public float n;
    public final gn n0;
    public final gn o0;
    public final gn p0;
    public final gn q0;
    public final TextPaint r;
    public final gn r0;
    public StaticLayout s;
    public final gn s0;
    public final gn t0;
    public float w;
    public float x;
    public final RectF y;

    public md6(Context context, float f) {
        super(context);
        this.c = true;
        this.n = 1.0f;
        TextPaint textPaint = new TextPaint(1);
        this.r = textPaint;
        this.y = new RectF(4.0f, 4.33f, 7.66f, 3.0f);
        this.F = new Paint(1);
        this.I = new Paint(1);
        this.O = new TextPaint(1);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.U = imageReceiver;
        this.g0 = new RectF();
        this.h0 = new RectF();
        this.i0 = new Path();
        this.j0 = new Path();
        this.k0 = new RectF();
        this.l0 = new RectF();
        a73 a73Var = a73.h;
        this.m0 = new gn(this, 0L, 350L, a73Var);
        this.n0 = new gn(this, 0L, 350L, a73Var);
        this.o0 = new gn(this, 0L, 350L, a73Var);
        this.p0 = new gn(this, 0L, 350L, a73Var);
        this.q0 = new gn(this, 0L, 350L, a73Var);
        this.r0 = new gn(this, 0L, 350L, a73Var);
        this.s0 = new gn(this, 0L, 350L, a73Var);
        this.t0 = new gn(this, 0L, 350L, a73Var);
        this.e = f;
        imageReceiver.K0 = true;
        this.f = (int) (f * 3.0f);
        this.h = (int) (f * 1.0f);
        this.E = o40.e(context, R.drawable.story_link);
        textPaint.setTextSize(24.0f * f);
        textPaint.setTypeface(bm.r1("fonts/rcondensedbold.ttf"));
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0258  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Canvas canvas) {
        float f;
        int i;
        float f2;
        int i2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        float e;
        float f12;
        dxb dxbVar;
        dxb dxbVar2;
        Canvas canvas2 = canvas;
        d();
        float f13 = this.s0.f(false, this.b0);
        float f14 = this.t0.f(false, this.c0);
        float e2 = this.q0.e(this.W == 0);
        float e3 = this.p0.e(e());
        float f15 = this.e;
        float V1 = bm.V1(0.2f * f14, 16.66f * f15, e3);
        int i3 = this.f;
        float f16 = i3;
        int i4 = this.h;
        float f17 = i4;
        RectF rectF = this.g0;
        rectF.set(f16, f17, f16 + f13, f17 + f14);
        int f18 = fp2.f(e3, this.f0, fp2.f(e2, -1, -14670807));
        Paint paint = this.F;
        paint.setColor(f18);
        this.j0.rewind();
        Path path = this.j0;
        Path.Direction direction = Path.Direction.CW;
        path.addRoundRect(rectF, V1, V1, direction);
        canvas2.drawPath(this.j0, paint);
        if (e3 > 0.0f) {
            canvas2.save();
            canvas2.clipPath(this.j0);
            canvas2.translate(f16, f17);
            float e4 = this.m0.e(this.G);
            float f19 = (7.33f * f15) + 0.0f;
            dxb dxbVar3 = this.H;
            if (dxbVar3 == null || e4 <= 0.0f) {
                f4 = e3;
                f5 = f13;
                f = f14;
                i = i3;
                f3 = 1.0f;
                f6 = e4;
                f7 = f19;
            } else {
                f6 = e4;
                f = f14;
                f3 = 1.0f;
                f5 = f13;
                i = i3;
                dxbVar3.c(f15 * 10.0f, j47.z(1.0f, e4, (f15 * 15.0f) + this.H.h(), (dxbVar3.h() / 2.0f) + f19), e3, -15033089, canvas2);
                f4 = e3;
                f7 = xr1.j(f15, 7.0f, this.H.h(), f6, f19);
            }
            float f20 = this.r0.f(false, this.d0);
            Paint paint2 = this.I;
            paint2.setAlpha(25);
            float f21 = f15 * 10.0f;
            float f22 = f5 - f21;
            float f23 = f7 + f20;
            RectF rectF2 = this.h0;
            rectF2.set(f21, f7, f22, f23);
            this.i0.rewind();
            float f24 = f15 * 5.0f;
            this.i0.addRoundRect(rectF2, f24, f24, direction);
            canvas2.drawPath(this.i0, paint2);
            canvas2.save();
            canvas2.clipPath(this.i0);
            paint2.setAlpha(xw7.d4);
            canvas2.drawRect(f21, f7, 13.0f * f15, f23, paint2);
            float f25 = f7;
            canvas.restore();
            float f26 = (5.66f * f15) + f25;
            if (this.L) {
                dxb dxbVar4 = this.M;
                if (dxbVar4 != null) {
                    float h = (dxbVar4.h() / 2.0f) + f26;
                    int color = paint2.getColor();
                    f8 = f25;
                    f10 = f4;
                    f2 = f16;
                    f11 = 2.66f;
                    dxbVar4.c(f15 * 20.0f, h, f10, color, canvas);
                    f9 = xu2.f(f15, 2.66f, this.M.h(), f26);
                    if (this.J || (dxbVar2 = this.K) == null) {
                        canvas2 = canvas;
                    } else {
                        canvas2 = canvas;
                        dxbVar2.c(f15 * 20.0f, (dxbVar2.h() / 2.0f) + f9, f10, fp2.f(e2, -13421773, -1), canvas2);
                        f9 = xu2.f(f15, f11, this.K.h(), f9);
                    }
                    if (this.N && this.P != null) {
                        canvas2.save();
                        canvas2.translate((f15 * 20.0f) - this.R, f9);
                        int f27 = fp2.f(e2, -13421773, -1);
                        TextPaint textPaint = this.O;
                        textPaint.setColor(f27);
                        textPaint.setAlpha((int) (f10 * 255.0f));
                        this.P.draw(canvas2);
                        canvas2.restore();
                        f9 = xu2.f(f15, f11, this.P.getHeight(), f9);
                    }
                    e = this.n0.e(this.S);
                    if (e <= 0.0f) {
                        float e5 = this.o0.e(this.T);
                        float f28 = f15 * 20.0f;
                        float f29 = f15 * f11;
                        float f30 = f29 + f9;
                        float f31 = f5 - f28;
                        float f32 = this.e0 + f30;
                        f12 = f10;
                        RectF rectF3 = this.k0;
                        rectF3.set(f28, f30, f31, f32);
                        float f33 = 6.0f * f15;
                        float f34 = f22 - f33;
                        float f35 = 48.0f * f15;
                        float f36 = f33 + f8;
                        i2 = i4;
                        RectF rectF4 = this.l0;
                        rectF4.set(f34 - f35, f36, f34, f35 + f36);
                        bm.Z1(e5, rectF3, rectF4, rectF2);
                        float f37 = rectF2.left;
                        float f38 = rectF2.top;
                        float width = rectF2.width();
                        float height = rectF2.height();
                        ImageReceiver imageReceiver = this.U;
                        imageReceiver.g0(f37, f38, width, height);
                        imageReceiver.setAlpha(e * f12);
                        imageReceiver.g(canvas2);
                        f9 = nu9.v(f29, this.e0, f3 - e5, f9);
                    } else {
                        f12 = f10;
                        i2 = i4;
                    }
                    float f39 = xu2.f(f15, 7.0f, f9, f24);
                    dxbVar = this.H;
                    if (dxbVar != null || f3 - f6 <= 0.0f) {
                        e3 = f12;
                    } else {
                        e3 = f12;
                        dxbVar.c(f21, xr1.j(f15, 15.0f, this.H.h(), f6, (dxbVar.h() / 2.0f) + f39), e3, -15033089, canvas2);
                        this.H.h();
                    }
                    canvas2.restore();
                } else {
                    f8 = f25;
                    f9 = f26;
                }
            } else {
                f8 = f25;
                f9 = f26;
            }
            f10 = f4;
            f2 = f16;
            f11 = 2.66f;
            if (this.J) {
            }
            canvas2 = canvas;
            if (this.N) {
                canvas2.save();
                canvas2.translate((f15 * 20.0f) - this.R, f9);
                int f272 = fp2.f(e2, -13421773, -1);
                TextPaint textPaint2 = this.O;
                textPaint2.setColor(f272);
                textPaint2.setAlpha((int) (f10 * 255.0f));
                this.P.draw(canvas2);
                canvas2.restore();
                f9 = xu2.f(f15, f11, this.P.getHeight(), f9);
            }
            e = this.n0.e(this.S);
            if (e <= 0.0f) {
            }
            float f392 = xu2.f(f15, 7.0f, f9, f24);
            dxbVar = this.H;
            if (dxbVar != null) {
            }
            e3 = f12;
            canvas2.restore();
        } else {
            f = f14;
            i = i3;
            f2 = f16;
            i2 = i4;
            f3 = 1.0f;
        }
        if (e3 < f3) {
            RectF rectF5 = this.y;
            float f40 = rectF5.left;
            float f41 = f15 * 30.0f;
            Drawable drawable = this.E;
            drawable.setBounds(i + ((int) (f40 * f15)), i2 + ((int) ((f - f41) / 2.0f)), i + ((int) ((f40 + 30.0f) * f15)), i2 + ((int) ((f41 + f) / 2.0f)));
            int i5 = (int) ((f3 - e3) * 255.0f);
            drawable.setAlpha(i5);
            drawable.draw(canvas2);
            if (this.s != null) {
                canvas2.save();
                canvas2.translate(((rectF5.left + 30.0f + 3.25f) * f15) + f2, (f / 2.0f) + f17);
                float f42 = this.n;
                canvas2.scale(f42, f42);
                canvas2.translate(-this.x, (-this.s.getHeight()) / 2.0f);
                this.r.setAlpha(i5);
                this.s.draw(canvas2);
                canvas2.restore();
            }
        }
    }

    public final void b(int i, ld6 ld6Var, boolean z) {
        this.a = i;
        if (this.a0 != ld6Var || z) {
            this.a0 = ld6Var;
            this.c = true;
            this.d = z;
            requestLayout();
        }
    }

    public final void c(int i, int i2) {
        Drawable drawable = this.E;
        TextPaint textPaint = this.r;
        if (i == 0) {
            this.f0 = i2;
            int i3 = bm.B(i2) < 0.721f ? -1 : -16777216;
            textPaint.setColor(i3);
            drawable.setColorFilter(new PorterDuffColorFilter(i3, PorterDuff.Mode.SRC_IN));
        } else if (i == 1) {
            this.f0 = -16777216;
            textPaint.setColor(-1);
            drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        } else if (i == 2) {
            this.f0 = 1275068416;
            textPaint.setColor(-1);
            drawable.setColorFilter(null);
        } else {
            this.f0 = -1;
            textPaint.setColor(-13397548);
            drawable.setColorFilter(new PorterDuffColorFilter(-13397548, PorterDuff.Mode.SRC_IN));
        }
        invalidate();
    }

    public final void d() {
        String str;
        float min;
        int f;
        float f2;
        int i;
        int i2;
        int i3;
        float f3;
        float f4;
        float f5;
        if (!this.c || this.a0 == null) {
            return;
        }
        boolean e = e();
        ld6 ld6Var = this.a0;
        int i4 = this.f;
        float f6 = this.e;
        if (e) {
            boolean isEmpty = TextUtils.isEmpty(ld6Var.b);
            ld6 ld6Var2 = this.a0;
            String str2 = isEmpty ? ld6Var2.c : ld6Var2.b;
            TLRPC.WebPage webPage = ld6Var2.d;
            float f7 = (this.b - i4) - i4;
            this.c0 = 0.0f;
            this.b0 = 0.0f;
            this.d0 = 0.0f;
            int f8 = moc.f(znc.h(this.a).f());
            gk7 gk7Var = pk7.u1(this.a).H3;
            fk7 d = (gk7Var == null || f8 < 7) ? null : gk7Var.d(f8);
            if (d == null) {
                int[] iArr = p0c.l8;
                f = p0c.v0(null, iArr[f8 % iArr.length], false);
            } else {
                f = d.f();
            }
            this.I.setColor(f);
            this.c0 = (7.33f * f6) + this.c0;
            this.G = this.a0.f;
            dxb dxbVar = new dxb(str2, 16.0f, null);
            dxbVar.a.setTextSize(16.0f * f6);
            float f9 = 20.0f * f6;
            dxbVar.o(f7 - f9);
            this.H = dxbVar;
            this.b0 = Math.max(this.b0, Math.min(f9 + dxbVar.c, f7));
            float f10 = 7.0f * f6;
            this.c0 = this.H.h() + this.c0 + f10;
            this.S = webPage.photo != null || fc7.U4(webPage.document);
            ld6 ld6Var3 = this.a0;
            boolean z = ld6Var3.e;
            this.T = !z;
            int i5 = (!this.V || (ld6Var3.a & 4) == 0) ? ((int) (!z ? 48.0f : (f7 / f6) - 40.0f)) << 1 : ld6Var3.i;
            ImageReceiver imageReceiver = this.U;
            imageReceiver.o0((int) (4.0f * f6));
            TLRPC.Photo photo = webPage.photo;
            if (photo != null) {
                TLRPC.PhotoSize y = uf4.y(photo.sizes, 1, false, null, false);
                f2 = 40.0f;
                TLRPC.PhotoSize y2 = uf4.y(webPage.photo.sizes, (int) (i5 * f6), false, y, false);
                if (y2 != null) {
                    i2 = y2.w;
                    i = y2.h;
                } else {
                    i = 0;
                    i2 = 0;
                }
                imageReceiver.X(gu5.i(y2, webPage.photo), ho4.m(i5, i5, "_"), this.V ? null : gu5.i(y, webPage.photo), this.V ? null : ho4.m(i5, i5, "_"), null, 0L, null, null, 0);
            } else {
                f2 = 40.0f;
                TLRPC.Document document = webPage.document;
                if (document != null) {
                    TLRPC.PhotoSize y3 = uf4.y(document.thumbs, 1, false, null, false);
                    TLRPC.PhotoSize y4 = uf4.y(webPage.document.thumbs, (int) (i5 * f6), false, y3, false);
                    if (y4 != null) {
                        i2 = y4.w;
                        i = y4.h;
                    } else {
                        i = 0;
                        i2 = 0;
                    }
                    imageReceiver.X(gu5.c(y4, webPage.document), ho4.m(i5, i5, "_"), this.V ? null : gu5.c(y3, webPage.document), this.V ? null : ho4.m(i5, i5, "_"), null, 0L, null, null, 0);
                } else {
                    i = 0;
                    i2 = 0;
                }
            }
            this.d0 = (5.66f * f6) + this.d0;
            boolean isEmpty2 = TextUtils.isEmpty(webPage.site_name);
            this.L = !isEmpty2;
            if (isEmpty2) {
                i3 = 0;
            } else {
                dxb dxbVar2 = new dxb(webPage.site_name, 14.0f, bm.o());
                dxbVar2.a.setTextSize(f6 * 14.0f);
                float f11 = f6 * f2;
                dxbVar2.o((int) Math.ceil((f7 - f11) - ((this.S && this.T) ? f6 * 60.0f : 0.0f)));
                this.M = dxbVar2;
                this.b0 = Math.max(this.b0, Math.min(f11 + dxbVar2.c + ((this.S && this.T) ? f6 * 60.0f : 0.0f), f7));
                this.d0 = (f6 * 2.66f) + this.M.h() + this.d0;
                i3 = this.M.b.getLineCount();
            }
            boolean isEmpty3 = TextUtils.isEmpty(webPage.title);
            this.J = !isEmpty3;
            if (isEmpty3) {
                f3 = 2.66f;
                f4 = 14.0f;
            } else {
                dxb dxbVar3 = new dxb(webPage.title, 14.0f, bm.o());
                dxbVar3.a.setTextSize(f6 * 14.0f);
                float f12 = f6 * f2;
                f3 = 2.66f;
                f4 = 14.0f;
                dxbVar3.o((int) Math.ceil((f7 - f12) - ((this.S && this.T) ? f6 * 60.0f : 0.0f)));
                this.K = dxbVar3;
                this.b0 = Math.max(this.b0, Math.min(f12 + dxbVar3.c + ((this.S && this.T) ? 60.0f * f6 : 0.0f), f7));
                this.d0 = (f6 * 2.66f) + this.K.h() + this.d0;
                i3 += this.K.b.getLineCount();
            }
            boolean isEmpty4 = TextUtils.isEmpty(webPage.description);
            this.N = !isEmpty4;
            if (!isEmpty4) {
                TextPaint textPaint = this.O;
                textPaint.setTextSize(f6 * f4);
                float f13 = f6 * f2;
                int i6 = 3 - i3;
                this.P = yd2.L1(webPage.description, textPaint, (int) Math.ceil(Math.max(1.0f, f7 - f13)), (int) Math.ceil(Math.max(1.0f, f7 - ((40 + ((this.S && this.T) ? 60 : 0)) * f6))), i6, 4);
                this.Q = 0.0f;
                this.R = Float.MAX_VALUE;
                int i7 = 0;
                while (i7 < this.P.getLineCount()) {
                    this.Q = Math.max(this.Q, this.P.getLineWidth(i7) + (this.S && this.T && i7 < i6 ? f6 * 48.0f : 0.0f));
                    this.R = Math.min(this.R, this.P.getLineLeft(i7));
                    i7++;
                }
                this.b0 = Math.max(this.b0, Math.min(f13 + this.Q, f7));
                this.d0 = (f6 * f3) + this.d0 + this.P.getHeight();
            }
            if (this.S && !this.T) {
                if (i2 <= 0 || i <= 0) {
                    f5 = 120.0f * f6;
                    this.e0 = f5;
                } else {
                    f5 = Math.min((Math.max(0.0f, this.b0 - (f6 * f2)) / i2) * i, 200.0f * f6);
                    this.e0 = f5;
                }
                this.d0 = (f6 * f3) + this.d0 + f5;
            }
            float f14 = f10 + this.d0;
            this.d0 = f14;
            this.c0 = (f6 * 11.0f) + this.c0 + f14;
        } else {
            boolean isEmpty5 = TextUtils.isEmpty(ld6Var.b);
            ld6 ld6Var4 = this.a0;
            if (isEmpty5) {
                String str3 = ld6Var4.c;
                if (str3.startsWith("https://")) {
                    str3 = str3.substring(8);
                }
                str = str3.toUpperCase();
            } else {
                str = ld6Var4.b;
            }
            float f15 = (this.b - i4) - i4;
            RectF rectF = this.y;
            float f16 = f15 - ((((rectF.left + 30.0f) + 3.25f) + rectF.right) * f6);
            this.n = 1.0f;
            double d2 = f16;
            float ceil = (int) Math.ceil(d2);
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            TextPaint textPaint2 = this.r;
            this.s = new StaticLayout(TextUtils.ellipsize(str, textPaint2, ceil, truncateAt), textPaint2, (int) Math.ceil(d2), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.w = 0.0f;
            this.x = Float.MAX_VALUE;
            for (int i8 = 0; i8 < this.s.getLineCount(); i8++) {
                this.w = Math.max(this.w, this.s.getLineWidth(i8));
                this.x = Math.min(this.x, this.s.getLineLeft(i8));
            }
            if (this.s.getLineCount() > 2) {
                min = 0.3f;
                this.n = 0.3f;
            } else {
                min = Math.min(1.0f, f16 / this.w);
                this.n = min;
            }
            this.b0 = (this.w * min) + ((rectF.left + 30.0f + 3.25f + rectF.right) * f6);
            this.c0 = Math.max(f6 * 30.0f, this.s.getHeight() * this.n) + ((rectF.top + rectF.bottom) * f6);
        }
        if (this.d) {
            invalidate();
        } else {
            this.m0.g(this.G, true);
            this.o0.g(this.T, true);
            this.n0.g(this.S, true);
            this.r0.f(true, this.d0);
        }
        this.c = false;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        a(canvas);
    }

    public final boolean e() {
        ld6 ld6Var = this.a0;
        return (ld6Var == null || ld6Var.d == null) ? false : true;
    }

    public int getPhotoSide() {
        float f;
        if (this.T) {
            f = 48.0f;
        } else {
            int i = this.b;
            int i2 = this.f;
            f = (((i - i2) - i2) / this.e) - 40.0f;
        }
        return ((int) f) << 1;
    }

    public int getPreviewType() {
        return this.W;
    }

    public float getRadius() {
        float f;
        float f2;
        if (e()) {
            f = 16.66f;
            f2 = this.e;
        } else {
            f = 0.2f;
            f2 = this.c0;
        }
        return f2 * f;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.U.H();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.U.J();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        d();
        int ceil = (int) Math.ceil(this.b0);
        int i3 = this.f;
        int i4 = ceil + i3 + i3;
        int ceil2 = (int) Math.ceil(this.c0);
        int i5 = this.h;
        setMeasuredDimension(i4, ceil2 + i5 + i5);
    }

    public void setMaxWidth(int i) {
        this.b = i;
        this.c = true;
    }

    public void setPreviewType(int i) {
        this.W = i;
        invalidate();
    }
}
