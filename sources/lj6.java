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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class lj6 extends View {
    public final Drawable H;
    public final Paint I;
    public boolean J;
    public t3c K;
    public final Paint L;
    public boolean M;
    public t3c N;
    public boolean O;
    public t3c P;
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
    public kj6 d0;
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
    public final io p0;
    public final io q0;
    public final TextPaint r;
    public final io r0;
    public StaticLayout s;
    public final io s0;
    public final io t0;
    public final io u0;
    public final io v0;
    public float w;
    public final io w0;
    public float x;
    public final RectF y;

    public lj6(Context context, float f) {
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
        k93 k93Var = k93.h;
        this.p0 = new io(this, 0L, 350L, k93Var);
        this.q0 = new io(this, 0L, 350L, k93Var);
        this.r0 = new io(this, 0L, 350L, k93Var);
        this.s0 = new io(this, 0L, 350L, k93Var);
        this.t0 = new io(this, 0L, 350L, k93Var);
        this.u0 = new io(this, 0L, 350L, k93Var);
        this.v0 = new io(this, 0L, 350L, k93Var);
        this.w0 = new io(this, 0L, 350L, k93Var);
        this.e = f;
        imageReceiver.N0 = true;
        this.f = (int) (f * 3.0f);
        this.h = (int) (f * 1.0f);
        this.H = y50.e(context, R.drawable.story_link);
        textPaint.setTextSize(24.0f * f);
        textPaint.setTypeface(cn.r1("fonts/rcondensedbold.ttf"));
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
        t3c t3cVar;
        t3c t3cVar2;
        Canvas canvas2 = canvas;
        d();
        float f13 = this.v0.f(false, this.e0);
        float f14 = this.w0.f(false, this.f0);
        float e2 = this.t0.e(this.c0 == 0);
        float e3 = this.s0.e(e());
        float f15 = this.e;
        float V1 = cn.V1(0.2f * f14, 16.66f * f15, e3);
        int i3 = this.f;
        float f16 = i3;
        int i4 = this.h;
        float f17 = i4;
        RectF rectF = this.j0;
        rectF.set(f16, f17, f16 + f13, f17 + f14);
        int f18 = mr2.f(e3, this.i0, mr2.f(e2, -1, -14670807));
        Paint paint = this.I;
        paint.setColor(f18);
        this.m0.rewind();
        Path path = this.m0;
        Path.Direction direction = Path.Direction.CW;
        path.addRoundRect(rectF, V1, V1, direction);
        canvas2.drawPath(this.m0, paint);
        if (e3 > 0.0f) {
            canvas2.save();
            canvas2.clipPath(this.m0);
            canvas2.translate(f16, f17);
            float e4 = this.p0.e(this.J);
            float f19 = (7.33f * f15) + 0.0f;
            t3c t3cVar3 = this.K;
            if (t3cVar3 == null || e4 <= 0.0f) {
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
                t3cVar3.c(f15 * 10.0f, hd9.d(1.0f, e4, (f15 * 15.0f) + this.K.h(), (t3cVar3.h() / 2.0f) + f19), e3, -15033089, canvas2);
                f4 = e3;
                f7 = bs1.g(f15, 7.0f, this.K.h(), f6, f19);
            }
            float f20 = this.u0.f(false, this.g0);
            Paint paint2 = this.L;
            paint2.setAlpha(25);
            float f21 = f15 * 10.0f;
            float f22 = f5 - f21;
            float f23 = f7 + f20;
            RectF rectF2 = this.k0;
            rectF2.set(f21, f7, f22, f23);
            this.l0.rewind();
            float f24 = f15 * 5.0f;
            this.l0.addRoundRect(rectF2, f24, f24, direction);
            canvas2.drawPath(this.l0, paint2);
            canvas2.save();
            canvas2.clipPath(this.l0);
            paint2.setAlpha(v28.d4);
            canvas2.drawRect(f21, f7, 13.0f * f15, f23, paint2);
            float f25 = f7;
            canvas.restore();
            float f26 = (5.66f * f15) + f25;
            if (this.O) {
                t3c t3cVar4 = this.P;
                if (t3cVar4 != null) {
                    float h = (t3cVar4.h() / 2.0f) + f26;
                    int color = paint2.getColor();
                    f8 = f25;
                    f10 = f4;
                    f2 = f16;
                    f11 = 2.66f;
                    t3cVar4.c(f15 * 20.0f, h, f10, color, canvas);
                    f9 = yw2.i(f15, 2.66f, this.P.h(), f26);
                    if (this.M || (t3cVar2 = this.N) == null) {
                        canvas2 = canvas;
                    } else {
                        canvas2 = canvas;
                        t3cVar2.c(f15 * 20.0f, (t3cVar2.h() / 2.0f) + f9, f10, mr2.f(e2, -13421773, -1), canvas2);
                        f9 = yw2.i(f15, f11, this.N.h(), f9);
                    }
                    if (this.Q && this.S != null) {
                        canvas2.save();
                        canvas2.translate((f15 * 20.0f) - this.U, f9);
                        int f27 = mr2.f(e2, -13421773, -1);
                        TextPaint textPaint = this.R;
                        textPaint.setColor(f27);
                        textPaint.setAlpha((int) (f10 * 255.0f));
                        this.S.draw(canvas2);
                        canvas2.restore();
                        f9 = yw2.i(f15, f11, this.S.getHeight(), f9);
                    }
                    e = this.q0.e(this.V);
                    if (e <= 0.0f) {
                        float e5 = this.r0.e(this.W);
                        float f28 = f15 * 20.0f;
                        float f29 = f15 * f11;
                        float f30 = f29 + f9;
                        float f31 = f5 - f28;
                        float f32 = this.h0 + f30;
                        f12 = f10;
                        RectF rectF3 = this.n0;
                        rectF3.set(f28, f30, f31, f32);
                        float f33 = 6.0f * f15;
                        float f34 = f22 - f33;
                        float f35 = 48.0f * f15;
                        float f36 = f33 + f8;
                        i2 = i4;
                        RectF rectF4 = this.o0;
                        rectF4.set(f34 - f35, f36, f34, f35 + f36);
                        cn.Z1(e5, rectF3, rectF4, rectF2);
                        float f37 = rectF2.left;
                        float f38 = rectF2.top;
                        float width = rectF2.width();
                        float height = rectF2.height();
                        ImageReceiver imageReceiver = this.a0;
                        imageReceiver.h0(f37, f38, width, height);
                        imageReceiver.setAlpha(e * f12);
                        imageReceiver.g(canvas2);
                        f9 = bxb.f(f29, this.h0, f3 - e5, f9);
                    } else {
                        f12 = f10;
                        i2 = i4;
                    }
                    float i5 = yw2.i(f15, 7.0f, f9, f24);
                    t3cVar = this.K;
                    if (t3cVar != null || f3 - f6 <= 0.0f) {
                        e3 = f12;
                    } else {
                        e3 = f12;
                        t3cVar.c(f21, bs1.g(f15, 15.0f, this.K.h(), f6, (t3cVar.h() / 2.0f) + i5), e3, -15033089, canvas2);
                        this.K.h();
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
            if (this.M) {
            }
            canvas2 = canvas;
            if (this.Q) {
                canvas2.save();
                canvas2.translate((f15 * 20.0f) - this.U, f9);
                int f272 = mr2.f(e2, -13421773, -1);
                TextPaint textPaint2 = this.R;
                textPaint2.setColor(f272);
                textPaint2.setAlpha((int) (f10 * 255.0f));
                this.S.draw(canvas2);
                canvas2.restore();
                f9 = yw2.i(f15, f11, this.S.getHeight(), f9);
            }
            e = this.q0.e(this.V);
            if (e <= 0.0f) {
            }
            float i52 = yw2.i(f15, 7.0f, f9, f24);
            t3cVar = this.K;
            if (t3cVar != null) {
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
            float f39 = rectF5.left;
            float f40 = f15 * 30.0f;
            Drawable drawable = this.H;
            drawable.setBounds(i + ((int) (f39 * f15)), i2 + ((int) ((f - f40) / 2.0f)), i + ((int) ((f39 + 30.0f) * f15)), i2 + ((int) ((f40 + f) / 2.0f)));
            int i6 = (int) ((f3 - e3) * 255.0f);
            drawable.setAlpha(i6);
            drawable.draw(canvas2);
            if (this.s != null) {
                canvas2.save();
                canvas2.translate(((rectF5.left + 30.0f + 3.25f) * f15) + f2, (f / 2.0f) + f17);
                float f41 = this.n;
                canvas2.scale(f41, f41);
                canvas2.translate(-this.x, (-this.s.getHeight()) / 2.0f);
                this.r.setAlpha(i6);
                this.s.draw(canvas2);
                canvas2.restore();
            }
        }
    }

    public final void b(int i, kj6 kj6Var, boolean z) {
        this.a = i;
        if (this.d0 != kj6Var || z) {
            this.d0 = kj6Var;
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
            int i3 = cn.B(i2) < 0.721f ? -1 : -16777216;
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
        kj6 kj6Var = this.d0;
        int i4 = this.f;
        float f6 = this.e;
        if (e) {
            boolean isEmpty = TextUtils.isEmpty(kj6Var.b);
            kj6 kj6Var2 = this.d0;
            String str2 = isEmpty ? kj6Var2.c : kj6Var2.b;
            TLRPC.WebPage webPage = kj6Var2.d;
            float f7 = (this.b - i4) - i4;
            this.f0 = 0.0f;
            this.e0 = 0.0f;
            this.g0 = 0.0f;
            int f8 = lvc.f(yuc.h(this.a).f());
            tp7 tp7Var = cq7.w1(this.a).K3;
            sp7 d = (tp7Var == null || f8 < 7) ? null : tp7Var.d(f8);
            if (d == null) {
                int[] iArr = d7c.l8;
                f = d7c.v0(null, iArr[f8 % iArr.length], false);
            } else {
                f = d.f();
            }
            this.L.setColor(f);
            this.f0 = (7.33f * f6) + this.f0;
            this.J = this.d0.f;
            t3c t3cVar = new t3c(str2, 16.0f, null);
            t3cVar.a.setTextSize(16.0f * f6);
            float f9 = 20.0f * f6;
            t3cVar.o(f7 - f9);
            this.K = t3cVar;
            this.e0 = Math.max(this.e0, Math.min(f9 + t3cVar.c, f7));
            float f10 = 7.0f * f6;
            this.f0 = this.K.h() + this.f0 + f10;
            this.V = webPage.photo != null || qh7.W4(webPage.document);
            kj6 kj6Var3 = this.d0;
            boolean z = kj6Var3.e;
            this.W = !z;
            int i5 = (!this.b0 || (kj6Var3.a & 4) == 0) ? ((int) (!z ? 48.0f : (f7 / f6) - 40.0f)) << 1 : kj6Var3.i;
            ImageReceiver imageReceiver = this.a0;
            imageReceiver.p0((int) (4.0f * f6));
            TLRPC.Photo photo = webPage.photo;
            if (photo != null) {
                TLRPC.PhotoSize y = mk4.y(photo.sizes, 1, false, null, false);
                f2 = 40.0f;
                TLRPC.PhotoSize y2 = mk4.y(webPage.photo.sizes, (int) (i5 * f6), false, y, false);
                if (y2 != null) {
                    i2 = y2.w;
                    i = y2.h;
                } else {
                    i = 0;
                    i2 = 0;
                }
                imageReceiver.Y(tz5.i(y2, webPage.photo), pl4.o(i5, i5, "_"), this.b0 ? null : tz5.i(y, webPage.photo), this.b0 ? null : pl4.o(i5, i5, "_"), null, 0L, null, null, 0);
            } else {
                f2 = 40.0f;
                TLRPC.Document document = webPage.document;
                if (document != null) {
                    TLRPC.PhotoSize y3 = mk4.y(document.thumbs, 1, false, null, false);
                    TLRPC.PhotoSize y4 = mk4.y(webPage.document.thumbs, (int) (i5 * f6), false, y3, false);
                    if (y4 != null) {
                        i2 = y4.w;
                        i = y4.h;
                    } else {
                        i = 0;
                        i2 = 0;
                    }
                    imageReceiver.Y(tz5.c(y4, webPage.document), pl4.o(i5, i5, "_"), this.b0 ? null : tz5.c(y3, webPage.document), this.b0 ? null : pl4.o(i5, i5, "_"), null, 0L, null, null, 0);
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
                t3c t3cVar2 = new t3c(webPage.site_name, 14.0f, cn.o());
                t3cVar2.a.setTextSize(f6 * 14.0f);
                float f11 = f6 * f2;
                t3cVar2.o((int) Math.ceil((f7 - f11) - ((this.V && this.W) ? f6 * 60.0f : 0.0f)));
                this.P = t3cVar2;
                this.e0 = Math.max(this.e0, Math.min(f11 + t3cVar2.c + ((this.V && this.W) ? f6 * 60.0f : 0.0f), f7));
                this.g0 = (f6 * 2.66f) + this.P.h() + this.g0;
                i3 = this.P.b.getLineCount();
            }
            boolean isEmpty3 = TextUtils.isEmpty(webPage.title);
            this.M = !isEmpty3;
            if (isEmpty3) {
                f3 = 2.66f;
                f4 = 14.0f;
            } else {
                t3c t3cVar3 = new t3c(webPage.title, 14.0f, cn.o());
                t3cVar3.a.setTextSize(f6 * 14.0f);
                float f12 = f6 * f2;
                f3 = 2.66f;
                f4 = 14.0f;
                t3cVar3.o((int) Math.ceil((f7 - f12) - ((this.V && this.W) ? f6 * 60.0f : 0.0f)));
                this.N = t3cVar3;
                this.e0 = Math.max(this.e0, Math.min(f12 + t3cVar3.c + ((this.V && this.W) ? 60.0f * f6 : 0.0f), f7));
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
                this.S = dg2.N1(webPage.description, textPaint, (int) Math.ceil(Math.max(1.0f, f7 - f13)), (int) Math.ceil(Math.max(1.0f, f7 - ((40 + ((this.V && this.W) ? 60 : 0)) * f6))), i6, 4);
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
            boolean isEmpty5 = TextUtils.isEmpty(kj6Var.b);
            kj6 kj6Var4 = this.d0;
            if (isEmpty5) {
                String str3 = kj6Var4.c;
                if (str3.startsWith("https://")) {
                    str3 = str3.substring(8);
                }
                str = str3.toUpperCase();
            } else {
                str = kj6Var4.b;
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
            this.p0.g(this.J, true);
            this.r0.g(this.W, true);
            this.q0.g(this.V, true);
            this.u0.f(true, this.g0);
        }
        this.c = false;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        a(canvas);
    }

    public final boolean e() {
        kj6 kj6Var = this.d0;
        return (kj6Var == null || kj6Var.d == null) ? false : true;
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
