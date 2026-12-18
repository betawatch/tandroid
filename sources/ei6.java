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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class ei6 extends View {
    public final Drawable H;
    public final Paint I;
    public boolean J;
    public y2c K;
    public final Paint L;
    public boolean M;
    public y2c N;
    public boolean O;
    public y2c P;
    public boolean Q;
    public final TextPaint R;
    public StaticLayout S;
    public float T;
    public float U;
    public boolean V;
    public boolean W;
    public int a;
    public final ImageReceiver a0;
    public int b;
    public boolean b0;
    public boolean c;
    public int c0;
    public boolean d;
    public di6 d0;
    public final float e;
    public float e0;
    public final int f;
    public float f0;
    public float g0;
    public final int h;
    public float h0;
    public int i0;
    public final RectF j0;
    public final RectF k0;
    private final Path l0;
    private final Path m0;
    public float n;
    public final RectF n0;
    public final RectF o0;
    public final hn p0;
    public final hn q0;
    public final TextPaint r;
    public final hn r0;
    public StaticLayout s;
    public final hn s0;
    public final hn t0;
    public final hn u0;
    public final hn v0;
    public float w;
    public final hn w0;
    public float x;
    public final RectF y;

    public ei6(Context context, float f) {
        super(context);
        this.c = true;
        this.n = 1.0f;
        TextPaint textPaint = new TextPaint(1);
        this.r = textPaint;
        this.y = new RectF(4.0f, 4.33f, 7.66f, 3.0f);
        this.I = new Paint(1);
        this.L = new Paint(1);
        this.R = new TextPaint(1);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.a0 = imageReceiver;
        this.j0 = new RectF();
        this.k0 = new RectF();
        this.l0 = new Path();
        this.m0 = new Path();
        this.n0 = new RectF();
        this.o0 = new RectF();
        i83 i83Var = i83.h;
        this.p0 = new hn(this, 0L, 350L, i83Var);
        this.q0 = new hn(this, 0L, 350L, i83Var);
        this.r0 = new hn(this, 0L, 350L, i83Var);
        this.s0 = new hn(this, 0L, 350L, i83Var);
        this.t0 = new hn(this, 0L, 350L, i83Var);
        this.u0 = new hn(this, 0L, 350L, i83Var);
        this.v0 = new hn(this, 0L, 350L, i83Var);
        this.w0 = new hn(this, 0L, 350L, i83Var);
        this.e = f;
        imageReceiver.N0 = true;
        this.f = (int) (f * 3.0f);
        this.h = (int) (f * 1.0f);
        this.H = y40.e(context, R.drawable.story_link);
        textPaint.setTextSize(24.0f * f);
        textPaint.setTypeface(cm.q1("fonts/rcondensedbold.ttf"));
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
        float d;
        float f12;
        y2c y2cVar;
        y2c y2cVar2;
        Canvas canvas2 = canvas;
        d();
        float e = this.v0.e(false, this.e0);
        float e2 = this.w0.e(false, this.f0);
        float d2 = this.t0.d(this.c0 == 0);
        float d3 = this.s0.d(e());
        float f13 = this.e;
        float U1 = cm.U1(0.2f * e2, 16.66f * f13, d3);
        int i3 = this.f;
        float f14 = i3;
        int i4 = this.h;
        float f15 = i4;
        RectF rectF = this.j0;
        rectF.set(f14, f15, f14 + e, f15 + e2);
        int f16 = lq2.f(d3, this.i0, lq2.f(d2, -1, -14670807));
        Paint paint = this.I;
        paint.setColor(f16);
        this.m0.rewind();
        Path path = this.m0;
        Path.Direction direction = Path.Direction.CW;
        path.addRoundRect(rectF, U1, U1, direction);
        canvas2.drawPath(this.m0, paint);
        if (d3 > 0.0f) {
            canvas2.save();
            canvas2.clipPath(this.m0);
            canvas2.translate(f14, f15);
            float d4 = this.p0.d(this.J);
            float f17 = (7.33f * f13) + 0.0f;
            y2c y2cVar3 = this.K;
            if (y2cVar3 == null || d4 <= 0.0f) {
                f4 = d3;
                f5 = e;
                f = e2;
                i = i3;
                f3 = 1.0f;
                f6 = d4;
                f7 = f17;
            } else {
                f6 = d4;
                f = e2;
                f3 = 1.0f;
                f5 = e;
                i = i3;
                y2cVar3.c(f13 * 10.0f, le9.e(1.0f, d4, (f13 * 15.0f) + this.K.h(), (y2cVar3.h() / 2.0f) + f17), d3, -15033089, canvas2);
                f4 = d3;
                f7 = fr1.g(f13, 7.0f, this.K.h(), f6, f17);
            }
            float e3 = this.u0.e(false, this.g0);
            Paint paint2 = this.L;
            paint2.setAlpha(25);
            float f18 = f13 * 10.0f;
            float f19 = f5 - f18;
            float f20 = f7 + e3;
            RectF rectF2 = this.k0;
            rectF2.set(f18, f7, f19, f20);
            this.l0.rewind();
            float f21 = f13 * 5.0f;
            this.l0.addRoundRect(rectF2, f21, f21, direction);
            canvas2.drawPath(this.l0, paint2);
            canvas2.save();
            canvas2.clipPath(this.l0);
            paint2.setAlpha(v18.d4);
            canvas2.drawRect(f18, f7, 13.0f * f13, f20, paint2);
            float f22 = f7;
            canvas.restore();
            float f23 = (5.66f * f13) + f22;
            if (this.O) {
                y2c y2cVar4 = this.P;
                if (y2cVar4 != null) {
                    float h = (y2cVar4.h() / 2.0f) + f23;
                    int color = paint2.getColor();
                    f8 = f22;
                    f10 = f4;
                    f2 = f14;
                    f11 = 2.66f;
                    y2cVar4.c(f13 * 20.0f, h, f10, color, canvas);
                    f9 = xv2.i(f13, 2.66f, this.P.h(), f23);
                    if (this.M || (y2cVar2 = this.N) == null) {
                        canvas2 = canvas;
                    } else {
                        canvas2 = canvas;
                        y2cVar2.c(f13 * 20.0f, (y2cVar2.h() / 2.0f) + f9, f10, lq2.f(d2, -13421773, -1), canvas2);
                        f9 = xv2.i(f13, f11, this.N.h(), f9);
                    }
                    if (this.Q && this.S != null) {
                        canvas2.save();
                        canvas2.translate((f13 * 20.0f) - this.U, f9);
                        int f24 = lq2.f(d2, -13421773, -1);
                        TextPaint textPaint = this.R;
                        textPaint.setColor(f24);
                        textPaint.setAlpha((int) (f10 * 255.0f));
                        this.S.draw(canvas2);
                        canvas2.restore();
                        f9 = xv2.i(f13, f11, this.S.getHeight(), f9);
                    }
                    d = this.q0.d(this.V);
                    if (d <= 0.0f) {
                        float d5 = this.r0.d(this.W);
                        float f25 = f13 * 20.0f;
                        float f26 = f13 * f11;
                        float f27 = f26 + f9;
                        float f28 = f5 - f25;
                        float f29 = this.h0 + f27;
                        f12 = f10;
                        RectF rectF3 = this.n0;
                        rectF3.set(f25, f27, f28, f29);
                        float f30 = 6.0f * f13;
                        float f31 = f19 - f30;
                        float f32 = 48.0f * f13;
                        float f33 = f30 + f8;
                        i2 = i4;
                        RectF rectF4 = this.o0;
                        rectF4.set(f31 - f32, f33, f31, f32 + f33);
                        cm.Y1(d5, rectF3, rectF4, rectF2);
                        float f34 = rectF2.left;
                        float f35 = rectF2.top;
                        float width = rectF2.width();
                        float height = rectF2.height();
                        ImageReceiver imageReceiver = this.a0;
                        imageReceiver.h0(f34, f35, width, height);
                        imageReceiver.setAlpha(d * f12);
                        imageReceiver.g(canvas2);
                        f9 = cyb.e(f26, this.h0, f3 - d5, f9);
                    } else {
                        f12 = f10;
                        i2 = i4;
                    }
                    float i5 = xv2.i(f13, 7.0f, f9, f21);
                    y2cVar = this.K;
                    if (y2cVar != null || f3 - f6 <= 0.0f) {
                        d3 = f12;
                    } else {
                        d3 = f12;
                        y2cVar.c(f18, fr1.g(f13, 15.0f, this.K.h(), f6, (y2cVar.h() / 2.0f) + i5), d3, -15033089, canvas2);
                        this.K.h();
                    }
                    canvas2.restore();
                } else {
                    f8 = f22;
                    f9 = f23;
                }
            } else {
                f8 = f22;
                f9 = f23;
            }
            f10 = f4;
            f2 = f14;
            f11 = 2.66f;
            if (this.M) {
            }
            canvas2 = canvas;
            if (this.Q) {
                canvas2.save();
                canvas2.translate((f13 * 20.0f) - this.U, f9);
                int f242 = lq2.f(d2, -13421773, -1);
                TextPaint textPaint2 = this.R;
                textPaint2.setColor(f242);
                textPaint2.setAlpha((int) (f10 * 255.0f));
                this.S.draw(canvas2);
                canvas2.restore();
                f9 = xv2.i(f13, f11, this.S.getHeight(), f9);
            }
            d = this.q0.d(this.V);
            if (d <= 0.0f) {
            }
            float i52 = xv2.i(f13, 7.0f, f9, f21);
            y2cVar = this.K;
            if (y2cVar != null) {
            }
            d3 = f12;
            canvas2.restore();
        } else {
            f = e2;
            i = i3;
            f2 = f14;
            i2 = i4;
            f3 = 1.0f;
        }
        if (d3 < f3) {
            RectF rectF5 = this.y;
            float f36 = rectF5.left;
            float f37 = f13 * 30.0f;
            Drawable drawable = this.H;
            drawable.setBounds(i + ((int) (f36 * f13)), i2 + ((int) ((f - f37) / 2.0f)), i + ((int) ((f36 + 30.0f) * f13)), i2 + ((int) ((f37 + f) / 2.0f)));
            int i6 = (int) ((f3 - d3) * 255.0f);
            drawable.setAlpha(i6);
            drawable.draw(canvas2);
            if (this.s != null) {
                canvas2.save();
                canvas2.translate(((rectF5.left + 30.0f + 3.25f) * f13) + f2, (f / 2.0f) + f15);
                float f38 = this.n;
                canvas2.scale(f38, f38);
                canvas2.translate(-this.x, (-this.s.getHeight()) / 2.0f);
                this.r.setAlpha(i6);
                this.s.draw(canvas2);
                canvas2.restore();
            }
        }
    }

    public final void b(int i, di6 di6Var, boolean z) {
        this.a = i;
        if (this.d0 != di6Var || z) {
            this.d0 = di6Var;
            this.c = true;
            this.d = z;
            requestLayout();
        }
    }

    public final void c(int i, int i2) {
        Drawable drawable = this.H;
        TextPaint textPaint = this.r;
        if (i == 0) {
            this.i0 = i2;
            int i3 = cm.B(i2) < 0.721f ? -1 : -16777216;
            textPaint.setColor(i3);
            drawable.setColorFilter(new PorterDuffColorFilter(i3, PorterDuff.Mode.SRC_IN));
        } else if (i == 1) {
            this.i0 = -16777216;
            textPaint.setColor(-1);
            drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        } else if (i == 2) {
            this.i0 = 1275068416;
            textPaint.setColor(-1);
            drawable.setColorFilter(null);
        } else {
            this.i0 = -1;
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
        if (!this.c || this.d0 == null) {
            return;
        }
        boolean e = e();
        di6 di6Var = this.d0;
        int i4 = this.f;
        float f6 = this.e;
        if (e) {
            boolean isEmpty = TextUtils.isEmpty(di6Var.b);
            di6 di6Var2 = this.d0;
            String str2 = isEmpty ? di6Var2.c : di6Var2.b;
            TLRPC.WebPage webPage = di6Var2.d;
            float f7 = (this.b - i4) - i4;
            this.f0 = 0.0f;
            this.e0 = 0.0f;
            this.g0 = 0.0f;
            int f8 = muc.f(ztc.h(this.a).f());
            vo7 vo7Var = ep7.s1(this.a).K3;
            uo7 d = (vo7Var == null || f8 < 7) ? null : vo7Var.d(f8);
            if (d == null) {
                int[] iArr = j6c.l8;
                f = j6c.v0(null, iArr[f8 % iArr.length], false);
            } else {
                f = d.f();
            }
            this.L.setColor(f);
            this.f0 = (7.33f * f6) + this.f0;
            this.J = this.d0.f;
            y2c y2cVar = new y2c(str2, 16.0f, null);
            y2cVar.a.setTextSize(16.0f * f6);
            float f9 = 20.0f * f6;
            y2cVar.o(f7 - f9);
            this.K = y2cVar;
            this.e0 = Math.max(this.e0, Math.min(f9 + y2cVar.c, f7));
            float f10 = 7.0f * f6;
            this.f0 = this.K.h() + this.f0 + f10;
            this.V = webPage.photo != null || ug7.P4(webPage.document);
            di6 di6Var3 = this.d0;
            boolean z = di6Var3.e;
            this.W = !z;
            int i5 = (!this.b0 || (di6Var3.a & 4) == 0) ? ((int) (!z ? 48.0f : (f7 / f6) - 40.0f)) << 1 : di6Var3.i;
            ImageReceiver imageReceiver = this.a0;
            imageReceiver.p0((int) (4.0f * f6));
            TLRPC.Photo photo = webPage.photo;
            if (photo != null) {
                TLRPC.PhotoSize x = kj4.x(photo.sizes, 1, false, null, false);
                f2 = 40.0f;
                TLRPC.PhotoSize x2 = kj4.x(webPage.photo.sizes, (int) (i5 * f6), false, x, false);
                if (x2 != null) {
                    i2 = x2.w;
                    i = x2.h;
                } else {
                    i = 0;
                    i2 = 0;
                }
                imageReceiver.Y(qy5.i(x2, webPage.photo), nk4.o(i5, i5, "_"), this.b0 ? null : qy5.i(x, webPage.photo), this.b0 ? null : nk4.o(i5, i5, "_"), null, 0L, null, null, 0);
            } else {
                f2 = 40.0f;
                TLRPC.Document document = webPage.document;
                if (document != null) {
                    TLRPC.PhotoSize x3 = kj4.x(document.thumbs, 1, false, null, false);
                    TLRPC.PhotoSize x4 = kj4.x(webPage.document.thumbs, (int) (i5 * f6), false, x3, false);
                    if (x4 != null) {
                        i2 = x4.w;
                        i = x4.h;
                    } else {
                        i = 0;
                        i2 = 0;
                    }
                    imageReceiver.Y(qy5.c(x4, webPage.document), nk4.o(i5, i5, "_"), this.b0 ? null : qy5.c(x3, webPage.document), this.b0 ? null : nk4.o(i5, i5, "_"), null, 0L, null, null, 0);
                } else {
                    i = 0;
                    i2 = 0;
                }
            }
            this.g0 = (5.66f * f6) + this.g0;
            boolean isEmpty2 = TextUtils.isEmpty(webPage.site_name);
            this.O = !isEmpty2;
            if (isEmpty2) {
                i3 = 0;
            } else {
                y2c y2cVar2 = new y2c(webPage.site_name, 14.0f, cm.o());
                y2cVar2.a.setTextSize(f6 * 14.0f);
                float f11 = f6 * f2;
                y2cVar2.o((int) Math.ceil((f7 - f11) - ((this.V && this.W) ? f6 * 60.0f : 0.0f)));
                this.P = y2cVar2;
                this.e0 = Math.max(this.e0, Math.min(f11 + y2cVar2.c + ((this.V && this.W) ? f6 * 60.0f : 0.0f), f7));
                this.g0 = (f6 * 2.66f) + this.P.h() + this.g0;
                i3 = this.P.b.getLineCount();
            }
            boolean isEmpty3 = TextUtils.isEmpty(webPage.title);
            this.M = !isEmpty3;
            if (isEmpty3) {
                f3 = 2.66f;
                f4 = 14.0f;
            } else {
                y2c y2cVar3 = new y2c(webPage.title, 14.0f, cm.o());
                y2cVar3.a.setTextSize(f6 * 14.0f);
                float f12 = f6 * f2;
                f3 = 2.66f;
                f4 = 14.0f;
                y2cVar3.o((int) Math.ceil((f7 - f12) - ((this.V && this.W) ? f6 * 60.0f : 0.0f)));
                this.N = y2cVar3;
                this.e0 = Math.max(this.e0, Math.min(f12 + y2cVar3.c + ((this.V && this.W) ? 60.0f * f6 : 0.0f), f7));
                this.g0 = (f6 * 2.66f) + this.N.h() + this.g0;
                i3 += this.N.b.getLineCount();
            }
            boolean isEmpty4 = TextUtils.isEmpty(webPage.description);
            this.Q = !isEmpty4;
            if (!isEmpty4) {
                TextPaint textPaint = this.R;
                textPaint.setTextSize(f6 * f4);
                float f13 = f6 * f2;
                int i6 = 3 - i3;
                this.S = bf2.K1(webPage.description, textPaint, (int) Math.ceil(Math.max(1.0f, f7 - f13)), (int) Math.ceil(Math.max(1.0f, f7 - ((40 + ((this.V && this.W) ? 60 : 0)) * f6))), i6, 4);
                this.T = 0.0f;
                this.U = Float.MAX_VALUE;
                int i7 = 0;
                while (i7 < this.S.getLineCount()) {
                    this.T = Math.max(this.T, this.S.getLineWidth(i7) + (this.V && this.W && i7 < i6 ? f6 * 48.0f : 0.0f));
                    this.U = Math.min(this.U, this.S.getLineLeft(i7));
                    i7++;
                }
                this.e0 = Math.max(this.e0, Math.min(f13 + this.T, f7));
                this.g0 = (f6 * f3) + this.g0 + this.S.getHeight();
            }
            if (this.V && !this.W) {
                if (i2 <= 0 || i <= 0) {
                    f5 = 120.0f * f6;
                    this.h0 = f5;
                } else {
                    f5 = Math.min((Math.max(0.0f, this.e0 - (f6 * f2)) / i2) * i, 200.0f * f6);
                    this.h0 = f5;
                }
                this.g0 = (f6 * f3) + this.g0 + f5;
            }
            float f14 = f10 + this.g0;
            this.g0 = f14;
            this.f0 = (f6 * 11.0f) + this.f0 + f14;
        } else {
            boolean isEmpty5 = TextUtils.isEmpty(di6Var.b);
            di6 di6Var4 = this.d0;
            if (isEmpty5) {
                String str3 = di6Var4.c;
                if (str3.startsWith("https://")) {
                    str3 = str3.substring(8);
                }
                str = str3.toUpperCase();
            } else {
                str = di6Var4.b;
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
            this.e0 = (this.w * min) + ((rectF.left + 30.0f + 3.25f + rectF.right) * f6);
            this.f0 = Math.max(f6 * 30.0f, this.s.getHeight() * this.n) + ((rectF.top + rectF.bottom) * f6);
        }
        if (this.d) {
            invalidate();
        } else {
            this.p0.f(this.J, true);
            this.r0.f(this.W, true);
            this.q0.f(this.V, true);
            this.u0.e(true, this.g0);
        }
        this.c = false;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        a(canvas);
    }

    public final boolean e() {
        di6 di6Var = this.d0;
        return (di6Var == null || di6Var.d == null) ? false : true;
    }

    public int getPhotoSide() {
        float f;
        if (this.W) {
            f = 48.0f;
        } else {
            int i = this.b;
            int i2 = this.f;
            f = (((i - i2) - i2) / this.e) - 40.0f;
        }
        return ((int) f) << 1;
    }

    public int getPreviewType() {
        return this.c0;
    }

    public float getRadius() {
        float f;
        float f2;
        if (e()) {
            f = 16.66f;
            f2 = this.e;
        } else {
            f = 0.2f;
            f2 = this.f0;
        }
        return f2 * f;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a0.H();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a0.J();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        d();
        int ceil = (int) Math.ceil(this.e0);
        int i3 = this.f;
        int i4 = ceil + i3 + i3;
        int ceil2 = (int) Math.ceil(this.f0);
        int i5 = this.h;
        setMeasuredDimension(i4, ceil2 + i5 + i5);
    }

    public void setMaxWidth(int i) {
        this.b = i;
        this.c = true;
    }

    public void setPreviewType(int i) {
        this.c0 = i;
        invalidate();
    }
}
