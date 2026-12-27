// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public class v1b extends FrameLayout implements uh5 {
    public static long I0;
    public static boolean J0;
    public boolean A0;
    public boolean B0;
    public final RectF C0;
    private Path D0;
    public ValueAnimator E0;
    public float F0;
    public boolean G0;
    public float H;
    public final go H0;
    public final RectF I;
    public boolean J;
    public boolean K;
    public StaticLayout L;
    public String M;
    public boolean N;
    public int O;
    public Bitmap P;
    public Paint Q;
    public boolean R;
    public final go S;
    public final hp T;
    public eod U;
    public CheckBoxBase V;
    public final iv2 W;
    public int a;
    public boolean a0;
    public final ImageReceiver b;
    public float b0;
    public final ImageReceiver c;
    public boolean c0;
    public final ImageReceiver d;
    public boolean d0;
    public jva e;
    public boolean e0;
    public final int f;
    public GradientDrawable f0;
    public boolean g0;
    public boolean h;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    private Path k0;
    public r8b l0;
    public float m0;
    public vh7 n;
    public float n0;
    public float o0;
    public float p0;
    public q8b q0;
    public int r;
    private final Path r0;
    public it4 s;
    public eod s0;
    public eod t0;
    public eod u0;
    public int v0;
    public float w;
    public final Paint w0;
    public boolean x;
    public final Paint x0;
    public float y;
    public final go y0;
    public xd1 z0;

    public v1b(Context context, iv2 iv2Var, int i) {
        super(context);
        this.a = 0;
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.b = imageReceiver;
        ImageReceiver imageReceiver2 = new ImageReceiver(null);
        this.c = imageReceiver2;
        ImageReceiver imageReceiver3 = new ImageReceiver(null);
        this.d = imageReceiver3;
        this.w = 1.0f;
        this.y = 1.0f;
        this.H = 1.0f;
        this.I = new RectF();
        this.N = true;
        d93 d93Var = d93.h;
        this.S = new go(this, 0L, 350L, d93Var);
        hp hpVar = new hp(false, true, true);
        this.T = hpVar;
        this.k0 = new Path();
        this.r0 = new Path();
        this.v0 = 0;
        this.w0 = new Paint(1);
        this.x0 = new Paint(1);
        this.y0 = new go(this, 0L, 200L, d93Var);
        this.C0 = new RectF();
        this.H0 = new go(this, 0L, 320L, d93Var);
        this.W = iv2Var;
        this.f = i;
        j(false, false);
        imageReceiver2.o0(this);
        imageReceiver.o0(this);
        imageReceiver3.o0(this);
        imageReceiver2.k1 = new qha(this, (byte) 7);
        hpVar.setCallback(this);
        hpVar.w(an.M(12.0f));
        hpVar.u(-1);
        hpVar.x(an.o());
        hpVar.N = an.q.x;
        setWillNotDraw(false);
    }

    private float getPadding() {
        if (this.x) {
            return 0.0f;
        }
        return an.O(this.r == 9 ? 1.0f : 2.0f);
    }

    private void setPrivacyType(int i) {
        if (this.O == i) {
            return;
        }
        this.O = i;
        this.P = null;
        int i2 = i != 1 ? i != 2 ? i != 3 ? i != 100 ? 0 : R.drawable.msg_pin_mini : R.drawable.msg_folders_groups : R.drawable.msg_folders_private : R.drawable.msg_stories_closefriends;
        if (i2 != 0) {
            Context context = getContext();
            HashMap hashMap = (HashMap) this.W.a;
            Bitmap bitmap = (Bitmap) hashMap.get(Integer.valueOf(i2));
            if (bitmap == null) {
                Bitmap decodeResource = BitmapFactory.decodeResource(context.getResources(), i2);
                int width = decodeResource.getWidth();
                int height = decodeResource.getHeight();
                Bitmap.Config config = Bitmap.Config.ARGB_8888;
                Bitmap createBitmap = Bitmap.createBitmap(width, height, config);
                Canvas canvas = new Canvas(createBitmap);
                Paint paint = new Paint(3);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                paint.setColorFilter(new PorterDuffColorFilter(-10461088, mode));
                canvas.drawBitmap(decodeResource, 0.0f, 0.0f, paint);
                Utilities.stackBlurBitmap(createBitmap, an.M(1.0f));
                Bitmap createBitmap2 = Bitmap.createBitmap(decodeResource.getWidth(), decodeResource.getHeight(), config);
                Canvas canvas2 = new Canvas(createBitmap2);
                canvas2.drawBitmap(createBitmap, 0.0f, 0.0f, paint);
                canvas2.drawBitmap(createBitmap, 0.0f, 0.0f, paint);
                canvas2.drawBitmap(createBitmap, 0.0f, 0.0f, paint);
                paint.setColorFilter(new PorterDuffColorFilter(-1, mode));
                canvas2.drawBitmap(decodeResource, 0.0f, 0.0f, paint);
                createBitmap.recycle();
                decodeResource.recycle();
                hashMap.put(Integer.valueOf(i2), createBitmap2);
                bitmap = createBitmap2;
            }
            this.P = bitmap;
        }
        invalidate();
    }

    @Override // uh5
    public final void a(float f, float f2) {
        if (f > 0.0f) {
            if (this.y == f && this.H == f2) {
                return;
            }
            this.y = f;
            this.H = f2;
            invalidate();
        }
    }

    public final void b(Canvas canvas, float f, float f2, float f3) {
        canvas.save();
        Path path = this.D0;
        if (path == null) {
            path = new Path();
            this.D0 = path;
        }
        path.rewind();
        RectF rectF = an.P;
        rectF.set(0.0f, 0.0f, f, f2);
        float M = an.M(12.0f) * f3;
        this.D0.addRoundRect(rectF, M, M, Path.Direction.CW);
        this.D0.close();
        canvas.clipPath(this.D0);
        canvas.scale(f / getWidth(), f2 / getHeight());
        boolean B = this.b.B();
        if (!B || f3 < 1.0f) {
            float f4 = 1.0f - f3;
            e(f4, 1.0f, f4, canvas, false);
        }
        if (B && f3 > 0.0f) {
            e(1.0f - f3, f3, 0.0f, canvas, true);
        }
        canvas.restore();
    }

    public final void c(Canvas canvas, RectF rectF, float f) {
        if (this.h0) {
            ImageReceiver imageReceiver = this.c;
            if ((imageReceiver == null || imageReceiver.U0) && this.h && this.U != null) {
                float M = an.M(5.33f);
                eod eodVar = this.U;
                eodVar.p = (int) (rectF.width() - (2.0f * M));
                eodVar.t = an.M(14.0f);
                eodVar.a.setShadowLayer(an.M(1.0f), 0.0f, an.M(0.66f), ord.q1(0.4f * f, -16777216));
                eodVar.c(rectF.left + M, rectF.top + an.M(this.r <= 2 ? 15.0f : 11.33f), 1.0f, ord.q1(f, -1), canvas);
            }
        }
    }

    public final void d(Canvas canvas, RectF rectF, float f) {
        String str;
        float f2 = f;
        if (this.J) {
            ImageReceiver imageReceiver = this.c;
            if (imageReceiver == null || imageReceiver.U0) {
                float M = (an.M(20.0f) * this.F0) + rectF.width();
                float width = rectF.width() / M;
                if (f2 < 1.0f) {
                    f2 = (float) Math.pow(f2, 8.0d);
                }
                canvas.save();
                canvas.translate(rectF.left, rectF.top);
                canvas.scale(width, width, 0.0f, rectF.height());
                canvas.clipRect(0.0f, 0.0f, rectF.width(), rectF.height());
                int i = this.r;
                iv2 iv2Var = this.W;
                if (i != 9 && this.L == null && (str = this.M) != null) {
                    this.L = new StaticLayout(this.M, (TextPaint) iv2Var.b, (int) Math.ceil(((TextPaint) iv2Var.b).measureText(str)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                } else if ((i >= 9 || this.M == null) && this.L != null) {
                    this.L = null;
                }
                boolean q = q(M);
                int M2 = an.M(8.0f);
                StaticLayout staticLayout = this.L;
                int width2 = M2 + (staticLayout != null ? staticLayout.getWidth() : 0) + (this.N ? an.M(10.0f) : 0);
                canvas.translate(an.M(5.0f), (((rectF.height() + an.M(1.0f)) - an.M(17.0f)) - an.M(4.0f)) - (q ? an.M(22.0f) : 0));
                RectF rectF2 = an.P;
                rectF2.set(0.0f, 0.0f, width2, an.M(17.0f));
                int alpha = ord.c2.getAlpha();
                ord.c2.setAlpha((int) (alpha * f2));
                canvas.drawRoundRect(rectF2, an.M(4.0f), an.M(4.0f), ord.c2);
                ord.c2.setAlpha(alpha);
                if (this.N) {
                    canvas.save();
                    float M3 = this.L == null ? an.M(5.0f) : an.M(4.0f);
                    int M4 = an.M(17.0f);
                    Drawable drawable = (Drawable) iv2Var.d;
                    Drawable drawable2 = (Drawable) iv2Var.d;
                    canvas.translate(M3, (M4 - drawable.getIntrinsicHeight()) / 2.0f);
                    drawable2.setAlpha((int) (this.w * 255.0f * f2));
                    drawable2.draw(canvas);
                    canvas.restore();
                }
                if (this.L != null) {
                    canvas.translate(an.M((this.N ? 10 : 0) + 4), (an.M(17.0f) - this.L.getHeight()) / 2.0f);
                    TextPaint textPaint = (TextPaint) iv2Var.b;
                    TextPaint textPaint2 = (TextPaint) iv2Var.b;
                    int alpha2 = textPaint.getAlpha();
                    textPaint2.setAlpha((int) (alpha2 * f2));
                    this.L.draw(canvas);
                    textPaint2.setAlpha(alpha2);
                }
                canvas.restore();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:132:0x05f3, code lost:
    
        if (r0.getProgress() != 0.0f) goto L172;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(float f, float f2, float f3, Canvas canvas, boolean z) {
        float f4;
        float f5;
        RectF rectF;
        float f6;
        float f7;
        boolean z2;
        Canvas canvas2;
        float f8;
        float f9;
        float f10;
        v1b v1bVar;
        ImageReceiver imageReceiver;
        float f11;
        RectF rectF2;
        float f12;
        RectF rectF3;
        float f13;
        float M;
        float f14;
        Drawable drawable;
        float f15;
        Canvas canvas3;
        float f16;
        ImageReceiver imageReceiver2;
        int i;
        float f17;
        int i2;
        int i3;
        it4 it4Var;
        float padding = getPadding() * f;
        float f18 = this.c0 ? padding : 0.0f;
        float e = this.H0.e(this.G0);
        float measuredWidth = (getMeasuredWidth() - f18) - padding;
        float measuredHeight = (getMeasuredHeight() - 0.0f) - padding;
        ImageReceiver imageReceiver3 = z ? this.b : this.c;
        imageReceiver3.setAlpha(f2);
        RectF rectF4 = imageReceiver3.T0;
        if ((this.n != null || this.v0 == 1) && imageReceiver3.A() && imageReceiver3.l1 == 1.0f && this.w == 1.0f) {
            f4 = 1.0f;
            f5 = f18;
        } else {
            if (getParent() == null || (it4Var = this.s) == null) {
                f4 = 1.0f;
            } else {
                int measuredWidth2 = ((View) getParent()).getMeasuredWidth();
                int measuredHeight2 = getMeasuredHeight();
                float f19 = -getX();
                it4Var.S = measuredWidth2;
                it4Var.T = measuredHeight2;
                it4Var.U = f19;
                this.s.updateColors();
                this.s.f();
                f4 = 1.0f;
                canvas.drawRect(f18, padding, f18 + measuredWidth, padding + measuredHeight, this.s.getPaint());
            }
            f5 = f18;
            invalidate();
        }
        float f20 = this.w;
        if (f20 != f4) {
            f6 = f4;
            f7 = padding;
            rectF = rectF4;
            z2 = true;
            canvas.saveLayerAlpha(0.0f, 0.0f, f5 + padding + measuredWidth, padding + 0.0f + measuredHeight, (int) (f20 * 255.0f), 31);
        } else {
            rectF = rectF4;
            f6 = f4;
            f7 = padding;
            z2 = true;
            canvas.save();
        }
        CheckBoxBase checkBoxBase = this.V;
        iv2 iv2Var = this.W;
        if (((checkBoxBase == null || !checkBoxBase.q) && !PhotoViewer.Q0(this.n)) || this.A0) {
            canvas2 = canvas;
            f8 = f5;
        } else {
            canvas2 = canvas;
            f8 = f5;
            canvas2.drawRect(f8, 0.0f, (f5 + measuredWidth) - f7, (measuredHeight + 0.0f) - f7, (Paint) iv2Var.c);
        }
        boolean z3 = this.h0;
        ImageReceiver imageReceiver4 = this.d;
        if (z3 && this.r == z2) {
            float height = getHeight() * 0.72f;
            f9 = 2.0f;
            GradientDrawable gradientDrawable = this.f0;
            if (gradientDrawable != null) {
                gradientDrawable.setBounds(0, 0, getWidth(), getHeight());
                this.f0.draw(canvas2);
            } else if (!this.g0 && imageReceiver3.m() != null) {
                this.g0 = z2;
                Bitmap m = imageReceiver3.m();
                boolean o = ord.I.o();
                if (m == null) {
                    int[] iArr = {0, 0};
                    if (this.g0) {
                        this.f0 = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, iArr);
                        invalidate();
                        this.g0 = false;
                    }
                } else {
                    int[] b = irg.b(m, o);
                    if (this.g0) {
                        this.f0 = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, b);
                        invalidate();
                        this.g0 = false;
                    }
                }
            }
            imageReceiver3.h0((measuredWidth - height) / 2.0f, 0.0f, height, getHeight());
        } else {
            f9 = 2.0f;
            if (this.F0 > 0.0f) {
                float M2 = an.M(this.A0 ? 7.0f : 10.0f) * this.F0;
                float f21 = f8 + M2;
                float f22 = f7 + M2;
                float f23 = M2 * 2.0f;
                float f24 = measuredWidth - f23;
                float f25 = measuredHeight - f23;
                imageReceiver3.h0(f21, f22, f24, f25);
                imageReceiver4.h0(f21, f22, f24, f25);
            } else {
                imageReceiver3.h0(f8, f7, measuredWidth, measuredHeight);
                imageReceiver4.h0(f8, f7, measuredWidth, measuredHeight);
            }
        }
        float M3 = an.M(18.0f) / this.y;
        float M4 = an.M(f6) / this.y;
        float M5 = an.M(8.0f) / this.y;
        int V1 = (int) an.V1((this.c0 && this.e0) ? M3 : M4, M5, this.F0);
        if (!this.d0 || !this.e0) {
            M3 = M4;
        }
        imageReceiver3.q0(V1, (int) an.V1(M3, M5, this.F0), (int) an.V1(M4, M5, this.F0), (int) an.V1(M4, M5, this.F0));
        if (this.A0) {
            canvas2.save();
            if (this.B0 || this.G0) {
                canvas2.translate(imageReceiver3.q(), imageReceiver3.r());
                jva jvaVar = this.e;
                if (jvaVar == null) {
                    jvaVar = new jva(this);
                    this.e = jvaVar;
                }
                jvaVar.a(canvas2, Math.max(this.F0, e));
                float f26 = f6 - (e * 0.075f);
                canvas2.scale(f26, f26);
                canvas2.translate(-imageReceiver3.q(), -imageReceiver3.r());
            }
        }
        if (PhotoViewer.Q0(this.n)) {
            f10 = e;
            v1bVar = this;
            imageReceiver = imageReceiver3;
            f11 = 0.075f;
            rectF2 = rectF;
            f12 = 0.5f;
        } else {
            imageReceiver3.g(canvas2);
            vh7 vh7Var = this.n;
            if (vh7Var == null || !vh7Var.C2() || this.n.P0) {
                f10 = e;
                v1bVar = this;
                imageReceiver = imageReceiver3;
                f11 = 0.075f;
                rectF2 = rectF;
                f12 = 0.5f;
            } else {
                canvas2.save();
                canvas2.clipRect(f8, 0.0f, (f8 + measuredWidth) - f7, (measuredHeight + 0.0f) - f7);
                if (this.m0 != 0.0f) {
                    this.k0.rewind();
                    this.k0.addCircle(this.n0, this.o0, this.p0 * this.m0, Path.Direction.CW);
                    canvas2.clipPath(this.k0, Region.Op.DIFFERENCE);
                }
                imageReceiver4.g(canvas2);
                if (this.q0 != null) {
                    canvas2.clipRect(imageReceiver3.O0, imageReceiver3.P0, imageReceiver3.v(), imageReceiver3.w());
                    imageReceiver2 = imageReceiver3;
                    Canvas canvas4 = canvas2;
                    f15 = e;
                    f16 = f6;
                    f11 = 0.075f;
                    rectF2 = rectF;
                    f12 = 0.5f;
                    i = 1;
                    this.q0.c(canvas4, this, (int) imageReceiver3.Q0, (int) imageReceiver3.R0, 1.0f, false);
                    canvas3 = canvas4;
                    v1bVar = this;
                } else {
                    Canvas canvas5 = canvas2;
                    f15 = e;
                    canvas3 = canvas5;
                    f16 = f6;
                    v1bVar = this;
                    imageReceiver2 = imageReceiver3;
                    f11 = 0.075f;
                    rectF2 = rectF;
                    f12 = 0.5f;
                    i = 1;
                    r8b r8bVar = v1bVar.l0;
                    if (r8bVar == null) {
                        r8bVar = new r8b();
                        v1bVar.l0 = r8bVar;
                    }
                    r8bVar.h(gr2.p(-1, 82));
                    v1bVar.l0.setBounds((int) imageReceiver2.O0, (int) imageReceiver2.P0, (int) imageReceiver2.v(), (int) imageReceiver2.w());
                    v1bVar.l0.draw(canvas3);
                }
                canvas3.restore();
                if (v1bVar.n.A4()) {
                    eod eodVar = v1bVar.s0;
                    if (eodVar == null) {
                        f17 = f16;
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ".concat(qo6.M0(2131748124, null)));
                        spannableStringBuilder.setSpan(new hr2(R.drawable.filled_sensitive, 0), 0, i, 33);
                        eod eodVar2 = new eod(spannableStringBuilder, 14.0f, an.r1("fonts/rmedium.ttf"));
                        v1bVar.s0 = eodVar2;
                        eodVar = eodVar2;
                    } else {
                        f17 = f16;
                    }
                    if (measuredWidth < (an.M(13.0f) << i) + eodVar.c && (eodVar = v1bVar.t0) == null) {
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x ".concat(qo6.M0(2131748123, null)));
                        spannableStringBuilder2.setSpan(new hr2(R.drawable.filled_sensitive, 0), 0, i, 33);
                        eod eodVar3 = new eod(spannableStringBuilder2, 14.0f, an.r1("fonts/rmedium.ttf"));
                        v1bVar.t0 = eodVar3;
                        eodVar = eodVar3;
                    }
                    if (measuredWidth < (an.M(26.0f) << i) + eodVar.c) {
                        eodVar = v1bVar.u0;
                        if (eodVar == null) {
                            eod eodVar4 = new eod(new SpannableStringBuilder(qo6.M0(2131748123, null)), 13.0f, an.r1("fonts/rmedium.ttf"));
                            v1bVar.u0 = eodVar4;
                            eodVar = eodVar4;
                        }
                        i2 = 10;
                        i3 = 28;
                    } else {
                        i2 = 13;
                        i3 = 32;
                    }
                    float f27 = (imageReceiver2.Q0 / f9) + imageReceiver2.O0;
                    float f28 = (imageReceiver2.R0 / f9) + imageReceiver2.P0;
                    float M6 = eodVar.c + an.M(i2 << 1);
                    float M7 = an.M(i3) / f9;
                    eod eodVar5 = eodVar;
                    float V12 = an.V1(0.8f, f17, f17 - v1bVar.m0);
                    RectF rectF5 = an.P;
                    float f29 = M6 / f9;
                    float f30 = f29 * V12;
                    float f31 = M7 * V12;
                    f10 = f15;
                    rectF5.set(f27 - f30, f28 - f31, f27 + f30, f28 + f31);
                    v1bVar.r0.reset();
                    v1bVar.r0.addRoundRect(rectF5, M7, M7, Path.Direction.CW);
                    canvas3.save();
                    canvas3.clipPath(v1bVar.r0);
                    float alpha = imageReceiver4.getAlpha();
                    imageReceiver4.setAlpha((1.0f - v1bVar.m0) * alpha);
                    imageReceiver4.g(canvas3);
                    imageReceiver4.setAlpha(alpha);
                    canvas3.restore();
                    Paint W0 = ord.W0("paintChatTimeBackground");
                    int alpha2 = W0.getAlpha();
                    imageReceiver = imageReceiver2;
                    W0.setAlpha((int) kl4.h(1.0f, v1bVar.m0, alpha2, 0.35f));
                    canvas3.drawRoundRect(rectF5, M7, M7, W0);
                    W0.setAlpha(alpha2);
                    canvas3.save();
                    canvas3.scale(V12, V12, f27, f28);
                    Canvas canvas6 = canvas3;
                    eodVar5.c(an.M(i2) + (f27 - f29), f28, 1.0f - v1bVar.m0, -1, canvas6);
                    canvas2 = canvas6;
                    canvas2.restore();
                } else {
                    f10 = f15;
                    imageReceiver = imageReceiver2;
                    canvas2 = canvas3;
                }
                v1bVar.invalidate();
            }
            if (!v1bVar.h) {
                float f32 = v1bVar.b0;
                if (f32 > 0.0f) {
                    ((Paint) iv2Var.f).setColor(gr2.p(-16777216, (int) (f32 * f12 * 255.0f)));
                    canvas2.drawRect(rectF2, (Paint) iv2Var.f);
                }
            }
        }
        if (v1bVar.i0) {
            Paint paint = v1bVar.w0;
            paint.setColor(805306368);
            canvas2.drawRect(rectF2, paint);
            Paint.Style style = Paint.Style.STROKE;
            Paint paint2 = v1bVar.x0;
            paint2.setStyle(style);
            paint2.setColor(-1);
            paint2.setStrokeWidth(an.M(3.0f));
            paint2.setStrokeJoin(Paint.Join.ROUND);
            paint2.setStrokeCap(Paint.Cap.ROUND);
            float M8 = an.M(18.0f);
            RectF rectF6 = an.P;
            rectF6.set(imageReceiver.q() - M8, imageReceiver.r() - M8, imageReceiver.q() + M8, imageReceiver.r() + M8);
            float currentTimeMillis = ((System.currentTimeMillis() % 1500) / 1500.0f) * 360.0f;
            vh7 vh7Var2 = v1bVar.n;
            canvas2.drawArc(rectF6, currentTimeMillis, v1bVar.y0.f(false, an.V1(0.15f, 0.95f, vh7Var2 != null ? vh7Var2.K1() : 0.0f)) * 360.0f, false, paint2);
            v1bVar.invalidate();
        }
        ImageReceiver imageReceiver5 = imageReceiver;
        float f33 = imageReceiver5.O0;
        float f34 = imageReceiver5.P0;
        float v = imageReceiver5.v();
        float w = imageReceiver5.w();
        RectF rectF7 = v1bVar.C0;
        rectF7.set(f33, f34, v, w);
        if (v1bVar.y == 1.0f) {
            rectF3 = rectF7;
        } else {
            canvas2.save();
            float f35 = 1.0f / v1bVar.y;
            canvas2.scale(f35, f35, rectF7.left, rectF7.top);
            float f36 = rectF7.left;
            float f37 = rectF7.top;
            float width = (rectF7.width() * v1bVar.y) + f36;
            float height2 = (rectF7.height() * v1bVar.y) + rectF7.top;
            rectF3 = v1bVar.I;
            rectF3.set(f36, f37, width, height2);
        }
        if (v1bVar.K && (drawable = ord.f3) != null) {
            drawable.setBounds((int) (rectF3.left + an.M(8.0f)), (int) (rectF3.top + an.M(8.0f)), (int) ((ord.f3.getIntrinsicWidth() * 0.75f) + rectF3.left + an.M(8.0f)), (int) ((ord.f3.getIntrinsicHeight() * 0.75f) + rectF3.top + an.M(8.0f)));
            ord.f3.draw(canvas2);
        }
        v1bVar.d(canvas2, rectF3, f3);
        v1bVar.g(canvas2, rectF3, f3);
        if (v1bVar.h) {
            v1bVar.c(canvas2, rectF3, f3);
        } else {
            v1bVar.f(canvas2, rectF3, f3);
        }
        if (rectF3 != rectF7) {
            canvas2.restore();
        }
        if (v1bVar.A0) {
            canvas2.restore();
        }
        CheckBoxBase checkBoxBase2 = v1bVar.V;
        if (checkBoxBase2 != null) {
            float f38 = v1bVar.v0 != 1 ? 0.0f : 0.0f;
            canvas2.save();
            if (v1bVar.A0 && (v1bVar.B0 || v1bVar.G0)) {
                canvas2.translate(imageReceiver5.q(), imageReceiver5.r());
                jva jvaVar2 = v1bVar.e;
                if (jvaVar2 == null) {
                    jvaVar2 = new jva(v1bVar);
                    v1bVar.e = jvaVar2;
                }
                float f39 = f10;
                jvaVar2.a(canvas2, Math.max(v1bVar.F0, f39) * f12);
                f13 = 1.0f;
                float f40 = 1.0f - (f39 * f11);
                canvas2.scale(f40, f40);
                canvas2.translate(-imageReceiver5.q(), -imageReceiver5.r());
            } else {
                f13 = 1.0f;
            }
            float f41 = v1bVar.y;
            float f42 = measuredWidth * f41;
            if (f41 != f13) {
                float f43 = f13 / f41;
                canvas2.scale(f43, f43);
            }
            if (v1bVar.v0 == 1) {
                M = ((f42 + an.M(f9)) - an.M(25.0f)) - an.M(4.0f);
                f14 = an.M(4.0f);
            } else if (v1bVar.A0) {
                M = (f42 + an.M(f9)) - an.M((v1bVar.F0 * 5.0f) + 22.0f);
                f14 = (an.M(5.0f) * v1bVar.F0) + an.M(-2.0f);
            } else {
                M = (f42 + an.M(f9)) - an.M(25.0f);
                f14 = f38;
            }
            float f44 = v1bVar.H;
            if (f44 != 1.0f) {
                canvas2.scale(f44, f44, v1bVar.V.b.width() + M, f14);
            }
            canvas2.translate(M, f14);
            v1bVar.V.a(canvas2);
            if (v1bVar.z0 != null) {
                RectF rectF8 = an.P;
                rectF8.set(M, f14, v1bVar.V.b.width() + M, v1bVar.V.b.height() + f14);
                xd1 xd1Var = v1bVar.z0;
                xd1Var.i = false;
                xd1Var.c = 0;
                xd1Var.a(rectF8);
            }
            canvas2.restore();
        }
        canvas2.restore();
    }

    public final void f(Canvas canvas, RectF rectF, float f) {
        Bitmap bitmap;
        if (!this.h0 || (bitmap = this.P) == null || bitmap.isRecycled()) {
            return;
        }
        int M = an.M((rectF.width() / ((an.M(20.0f) * this.F0) + rectF.width())) * 17.33f);
        canvas.save();
        float f2 = M;
        canvas.translate((rectF.right - f2) - an.M(5.66f), rectF.top + an.M(5.66f));
        Paint paint = this.Q;
        if (paint == null) {
            paint = new Paint(3);
            this.Q = paint;
        }
        paint.setAlpha((int) (f * 255.0f));
        RectF rectF2 = an.P;
        rectF2.set(0.0f, 0.0f, f2, f2);
        canvas.drawBitmap(this.P, (Rect) null, rectF2, this.Q);
        canvas.restore();
    }

    public final void g(Canvas canvas, RectF rectF, float f) {
        if (this.h0) {
            ImageReceiver imageReceiver = this.c;
            if ((imageReceiver == null || imageReceiver.U0) && this.r < 5) {
                float M = (an.M(20.0f) * this.F0) + rectF.width();
                float width = rectF.width() / M;
                boolean q = q(M);
                float e = this.S.e(this.R);
                float f2 = f * e;
                if (f2 < 1.0f) {
                    f2 = (float) Math.pow(f2, 8.0d);
                }
                if (e > 0.0f) {
                    canvas.save();
                    canvas.translate(rectF.left, rectF.top);
                    canvas.scale(width, width, q ? 0.0f : rectF.width(), rectF.height());
                    canvas.clipRect(0.0f, 0.0f, rectF.width(), rectF.height());
                    float M2 = an.M(26.0f);
                    hp hpVar = this.T;
                    float c = hpVar.c() + M2;
                    canvas.translate(q ? an.M(5.0f) : (rectF.width() - an.M(5.0f)) - c, ((rectF.height() + an.M(1.0f)) - an.M(17.0f)) - an.M(4.0f));
                    RectF rectF2 = an.P;
                    rectF2.set(0.0f, 0.0f, c, an.M(17.0f));
                    int alpha = ord.c2.getAlpha();
                    ord.c2.setAlpha((int) (alpha * f2));
                    canvas.drawRoundRect(rectF2, an.M(4.0f), an.M(4.0f), ord.c2);
                    ord.c2.setAlpha(alpha);
                    canvas.save();
                    float M3 = an.M(3.0f);
                    int M4 = an.M(17.0f);
                    iv2 iv2Var = this.W;
                    Drawable drawable = (Drawable) iv2Var.e;
                    Drawable drawable2 = (Drawable) iv2Var.e;
                    canvas.translate(M3, (M4 - drawable.getBounds().height()) / 2.0f);
                    drawable2.setAlpha((int) (this.w * 255.0f * f2));
                    drawable2.draw(canvas);
                    canvas.restore();
                    canvas.translate(an.M(22.0f), 0.0f);
                    hpVar.setBounds(0, 0, (int) c, an.M(17.0f));
                    hpVar.C = (int) (f2 * 255.0f);
                    hpVar.draw(canvas);
                    canvas.restore();
                }
            }
        }
    }

    public int getMessageId() {
        vh7 vh7Var = this.n;
        if (vh7Var != null) {
            return vh7Var.i1();
        }
        return 0;
    }

    public vh7 getMessageObject() {
        return this.n;
    }

    public int getStyle() {
        return this.v0;
    }

    public final int h(vh7 vh7Var) {
        TL_stories.StoryItem storyItem;
        if (this.j0) {
            return 100;
        }
        if (!this.h0 || vh7Var == null || (storyItem = vh7Var.l) == null) {
            return -1;
        }
        ntb ntbVar = storyItem.parsedPrivacy;
        if (ntbVar == null) {
            ntbVar = new ntb(this.f, storyItem.privacy);
            storyItem.parsedPrivacy = ntbVar;
        }
        int i = ntbVar.a;
        if (i == 2 || i == 1 || i == 3) {
            return i;
        }
        return -1;
    }

    public final void j(boolean z, boolean z2) {
        int i;
        CheckBoxBase checkBoxBase = this.V;
        byte b = 1;
        if ((checkBoxBase != null && checkBoxBase.q) == z) {
            return;
        }
        if (checkBoxBase == null) {
            CheckBoxBase checkBoxBase2 = new CheckBoxBase(21, null, this);
            this.V = checkBoxBase2;
            checkBoxBase2.h(-1, ord.ui, ord.e7);
            if (this.A0 && (i = this.a) != 0) {
                CheckBoxBase checkBoxBase3 = this.V;
                int s = ord.s(i, ord.q1(0.25f, -1));
                if (checkBoxBase3.x != s) {
                    checkBoxBase3.x = s;
                    checkBoxBase3.b();
                }
            }
            this.V.k(false);
            this.V.d(1);
            this.V.e(0, 0, an.M(24.0f), an.M(24.0f));
            if (this.a0) {
                this.V.l = true;
            }
        }
        this.V.f(-1, z, z2);
        ValueAnimator valueAnimator = this.E0;
        if (valueAnimator != null) {
            this.E0 = null;
            valueAnimator.cancel();
        }
        if (z2) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.F0, z ? 1.0f : 0.0f);
            this.E0 = ofFloat;
            ofFloat.addUpdateListener(new ug0(this, (byte) 12));
            this.E0.setDuration(200L);
            this.E0.addListener(new sza(b, this, z));
            this.E0.start();
        } else {
            this.F0 = z ? 1.0f : 0.0f;
        }
        invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:72:0x045e  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x047b  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x048c  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x04a8  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x04bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(int i, vh7 vh7Var, boolean z) {
        TLRPC.Document document;
        TLRPC.Photo photo;
        TLRPC.Photo photo2;
        TLRPC.Document document2;
        TL_stories.StoryItem storyItem;
        String str;
        String str2;
        boolean z2;
        float f;
        float f2;
        ImageReceiver imageReceiver;
        TLRPC.WebPage webPage;
        String str3;
        TL_stories.StoryViews storyViews;
        vh7 vh7Var2;
        int i2 = i;
        if (i2 < 1) {
            i2 = 1;
        }
        int i3 = this.r;
        this.r = i2;
        vh7 vh7Var3 = this.n;
        if (vh7Var3 == null) {
            if (vh7Var == null) {
                return;
            }
        } else if (vh7Var != null && vh7Var3.i1() == vh7Var.i1()) {
            vh7 vh7Var4 = this.n;
            if ((vh7Var4 != null ? vh7Var4.m : null) == vh7Var.m) {
                if ((vh7Var4 != null ? vh7Var4.j : null) == vh7Var.j) {
                    TLRPC.MessageMedia messageMedia = (vh7Var4 == null || (storyItem = vh7Var4.l) == null) ? null : storyItem.media;
                    TL_stories.StoryItem storyItem2 = vh7Var.l;
                    TLRPC.MessageMedia messageMedia2 = storyItem2 == null ? null : storyItem2.media;
                    if (messageMedia != null ? !(messageMedia2 == null || ((document = messageMedia.document) == null ? (photo = messageMedia.photo) == null || (photo2 = messageMedia2.photo) == null || photo2.id != photo.id : (document2 = messageMedia2.document) == null || document2.id != document.id)) : messageMedia2 == null) {
                        if (i3 == i2) {
                            int i4 = this.O;
                            if ((i4 == 100) == this.j0 && i4 == h(vh7Var) && !z) {
                                return;
                            }
                        }
                    }
                }
            }
        }
        boolean z3 = (z || i3 == i2 || (vh7Var2 = this.n) == null || vh7Var == null || vh7Var2.i1() != vh7Var.i1() || vh7.E0(this.n.k) != vh7.E0(vh7Var.k)) ? false : true;
        this.n = vh7Var;
        this.h0 = vh7Var != null && vh7Var.I4();
        vh7 vh7Var5 = this.n;
        this.i0 = (vh7Var5 == null || vh7Var5.m == null) ? false : true;
        p();
        hp hpVar = this.T;
        go goVar = this.S;
        ImageReceiver imageReceiver2 = this.b;
        ImageReceiver imageReceiver3 = this.c;
        ImageReceiver imageReceiver4 = this.d;
        if (vh7Var == null) {
            imageReceiver3.J();
            imageReceiver2.J();
            imageReceiver4.J();
            this.M = null;
            this.R = false;
            goVar.f(true, 0.0f);
            hpVar.t("", false, true);
            this.L = null;
            this.J = false;
            this.K = false;
            this.g0 = false;
            this.f0 = null;
            this.O = -1;
            this.P = null;
            this.U = null;
            o();
            return;
        }
        TL_stories.StoryItem storyItem3 = vh7Var.l;
        if (this.a0) {
            imageReceiver3.H();
            imageReceiver2.H();
            imageReceiver4.H();
        }
        ImageReceiver imageReceiver5 = z ? imageReceiver2 : imageReceiver3;
        imageReceiver5.E0 = z3;
        imageReceiver5.n1 = z3 ? (byte) 2 : (byte) 1;
        int i5 = this.f;
        String I1 = kq7.w1(i5).I1(vh7Var.k.restriction_reason);
        int i6 = an.q.x;
        float f3 = an.p;
        int i7 = (int) ((i6 / i2) / f3);
        if (z) {
            i7 = (((int) (i6 / f3)) * 3) / 5;
        }
        SparseArray sparseArray = (SparseArray) this.W.h;
        String str4 = (String) sparseArray.get(i7);
        boolean z4 = z3;
        if (str4 == null) {
            StringBuilder sb = new StringBuilder();
            sb.append(i7);
            str = I1;
            sb.append("_");
            sb.append(i7);
            sb.append("_isc");
            String sb2 = sb.toString();
            sparseArray.put(i7, sb2);
            str2 = sb2;
        } else {
            str = I1;
            str2 = str4;
        }
        int b1 = (i2 <= 2 || z) ? an.b1(false) : e38.q5;
        this.M = null;
        this.L = null;
        this.J = false;
        this.K = false;
        imageReceiver3.e();
        imageReceiver2.e();
        if (!this.h0 || (storyViews = storyItem3.views) == null) {
            z2 = true;
            this.R = false;
            f = 0.0f;
            goVar.f(true, 0.0f);
            hpVar.t("", false, true);
        } else {
            int i8 = storyViews.views_count;
            this.R = i8 > 0;
            z2 = true;
            hpVar.t(an.p0(i8, 0), false, true);
            f = 0.0f;
        }
        if (this.R) {
            f = 1.0f;
        }
        goVar.f(z2, f);
        vh7 vh7Var6 = vh7Var.j != null ? storyItem3 : vh7Var;
        if (TextUtils.isEmpty(str)) {
            if (storyItem3 == 0 || !(storyItem3.media instanceof TLRPC.TL_messageMediaUnsupported)) {
                mpb mpbVar = vh7Var.m;
                if (mpbVar == null || (str3 = mpbVar.f) == null) {
                    ImageReceiver imageReceiver6 = imageReceiver5;
                    TLRPC.Document I02 = vh7Var.I0();
                    TLRPC.Photo G1 = vh7.G1(vh7Var.k);
                    if (vh7.W4(I02)) {
                        this.J = !vh7Var.P3();
                        this.K = vh7Var.P3();
                        if (i2 == 9 || vh7Var.P3()) {
                            f2 = 1.0f;
                        } else {
                            f2 = 1.0f;
                            this.M = an.h0((int) vh7Var.P0(), false, false);
                        }
                        TLRPC.MessageMedia q1 = vh7.q1(vh7Var);
                        if ((q1 instanceof TLRPC.TL_messageMediaDocument ? ((TLRPC.TL_messageMediaDocument) q1).video_cover : (q1 == null || (webPage = q1.webpage) == null || !webPage.video_cover_photo) ? null : webPage.photo) != null) {
                            TLRPC.PhotoSize y = hk4.y(vh7Var.p0, 50, false, null, false);
                            TLRPC.PhotoSize y2 = hk4.y(vh7Var.p0, b1, false, y, this.h0);
                            if (y2 == y) {
                                y = null;
                            }
                            BitmapDrawable bitmapDrawable = vh7Var.I1;
                            TLObject tLObject = vh7Var.n0;
                            if (bitmapDrawable != null) {
                                imageReceiver6.Y(oz5.f(y2, tLObject), str2, null, null, vh7Var.I1, y2 != null ? y2.size : 0L, null, vh7Var6, vh7.f6(vh7Var.k) ? 2 : 1);
                            } else {
                                String str5 = str2;
                                imageReceiver6.Y(oz5.f(y2, tLObject), str5, oz5.f(y, vh7Var.n0), str5.concat("_b"), null, y2 != null ? y2.size : 0L, null, vh7Var6, vh7.f6(vh7Var.k) ? 2 : 1);
                            }
                        } else {
                            TLRPC.Document I03 = vh7Var.I0();
                            TLRPC.PhotoSize y3 = hk4.y(I03.thumbs, 50, false, null, false);
                            TLRPC.PhotoSize y4 = hk4.y(I03.thumbs, b1, false, null, this.h0);
                            if (y3 == y4 && !this.h0) {
                                y4 = null;
                            }
                            if (y3 != null) {
                                if (vh7Var.I1 != null) {
                                    imageReceiver6.c0(oz5.c(y4, I03), str2, vh7Var.I1, null, vh7Var6, 0);
                                } else {
                                    imageReceiver6.Y(oz5.c(y4, I03), str2, oz5.c(y3, I03), str2.concat("_b"), null, 0L, null, vh7Var6, 0);
                                }
                            }
                            imageReceiver = imageReceiver6;
                        }
                        imageReceiver = imageReceiver6;
                        imageReceiver.E0 = false;
                        if (z4 && imageReceiver.G0 != null && !imageReceiver.F0 && imageReceiver.W != null && imageReceiver.l1 == f2) {
                            imageReceiver.K(2, null);
                        }
                        if (imageReceiver4.m() != null) {
                            imageReceiver4.m().recycle();
                            imageReceiver4.f0(null);
                        }
                        if (imageReceiver.m() != null && this.n.C2() && !this.n.O0) {
                            imageReceiver4.e0(Utilities.D(imageReceiver.m(), false));
                        }
                        if (storyItem3 != 0) {
                            imageReceiver.a(new jwb(storyItem3));
                        }
                        setPrivacyType(h(vh7Var));
                        if (this.h) {
                            long E0 = vh7.E0(vh7Var.k);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
                            spannableStringBuilder.append((CharSequence) kq7.w1(i5).E1(E0, false));
                            ye0 ye0Var = new ye0(i2 == 2 ? 16.0f : 13.66f, i5, this);
                            ye0Var.c(E0);
                            spannableStringBuilder.setSpan(ye0Var, 0, 1, 33);
                            this.U = new eod(spannableStringBuilder, i2 == 2 ? 14.0f : 10.1666f, an.o());
                        }
                        o();
                        invalidate();
                    }
                    f2 = 1.0f;
                    if (G1 != null && !vh7Var.p0.isEmpty()) {
                        if (!vh7Var.z0) {
                            if (System.currentTimeMillis() - I0 > 5000) {
                                I0 = System.currentTimeMillis();
                                J0 = cx3.q(i5).d(vh7Var);
                            }
                            if (!J0 && !this.h0) {
                                BitmapDrawable bitmapDrawable2 = vh7Var.I1;
                                if (bitmapDrawable2 != null) {
                                    imageReceiver6.Y(null, null, null, null, bitmapDrawable2, 0L, null, vh7Var6, 0);
                                } else {
                                    imageReceiver6.Y(null, null, oz5.f(hk4.y(vh7Var.p0, 50, false, null, false), vh7Var.n0), "b", null, 0L, null, vh7Var6, 0);
                                }
                                imageReceiver = imageReceiver6;
                                imageReceiver.E0 = false;
                                if (z4) {
                                    imageReceiver.K(2, null);
                                }
                                if (imageReceiver4.m() != null) {
                                }
                                if (imageReceiver.m() != null) {
                                    imageReceiver4.e0(Utilities.D(imageReceiver.m(), false));
                                }
                                if (storyItem3 != 0) {
                                }
                                setPrivacyType(h(vh7Var));
                                if (this.h) {
                                }
                                o();
                                invalidate();
                            }
                        }
                        TLRPC.PhotoSize y5 = hk4.y(vh7Var.p0, 50, false, null, false);
                        TLRPC.PhotoSize y6 = hk4.y(vh7Var.p0, b1, false, y5, this.h0);
                        if (y6 == y5) {
                            y5 = null;
                        }
                        BitmapDrawable bitmapDrawable3 = vh7Var.I1;
                        TLObject tLObject2 = vh7Var.n0;
                        if (bitmapDrawable3 != null) {
                            imageReceiver6.Y(oz5.f(y6, tLObject2), str2, null, null, vh7Var.I1, y6 != null ? y6.size : 0L, null, vh7Var6, vh7.f6(vh7Var.k) ? 2 : 1);
                        } else {
                            String str6 = str2;
                            imageReceiver6.Y(oz5.f(y6, tLObject2), str6, z ? null : oz5.f(y5, vh7Var.n0), str6.concat("_b"), null, y6 != null ? y6.size : 0L, null, vh7Var6, vh7.f6(vh7Var.k) ? 2 : 1);
                        }
                        imageReceiver = imageReceiver6;
                        imageReceiver.E0 = false;
                        if (z4) {
                        }
                        if (imageReceiver4.m() != null) {
                        }
                        if (imageReceiver.m() != null) {
                        }
                        if (storyItem3 != 0) {
                        }
                        setPrivacyType(h(vh7Var));
                        if (this.h) {
                        }
                        o();
                        invalidate();
                    }
                    imageReceiver = imageReceiver6;
                } else {
                    ImageReceiver imageReceiver7 = imageReceiver5;
                    imageReceiver7.c0(oz5.g(str3), str2, null, null, vh7Var6, 0);
                    imageReceiver = imageReceiver7;
                }
            } else {
                storyItem3.dialogId = vh7.E0(vh7Var.k);
                Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_emoji_recent).mutate();
                mutate.setColorFilter(new PorterDuffColorFilter(1090519039, PorterDuff.Mode.SRC_IN));
                imageReceiver5.f0(new kr2(new ColorDrawable(-13421773), mutate));
                imageReceiver = imageReceiver5;
            }
            f2 = 1.0f;
            imageReceiver.E0 = false;
            if (z4) {
            }
            if (imageReceiver4.m() != null) {
            }
            if (imageReceiver.m() != null) {
            }
            if (storyItem3 != 0) {
            }
            setPrivacyType(h(vh7Var));
            if (this.h) {
            }
            o();
            invalidate();
        }
        imageReceiver = imageReceiver5;
        f2 = 1.0f;
        imageReceiver.f0(getContext().getDrawable(R.drawable.photo_placeholder_in));
        imageReceiver.E0 = false;
        if (z4) {
        }
        if (imageReceiver4.m() != null) {
        }
        if (imageReceiver.m() != null) {
        }
        if (storyItem3 != 0) {
        }
        setPrivacyType(h(vh7Var));
        if (this.h) {
        }
        o();
        invalidate();
    }

    public final void l(boolean z, boolean z2) {
        if (this.G0 == z) {
            return;
        }
        this.G0 = z;
        if (!z2) {
            this.H0.a(z);
        }
        invalidate();
    }

    public final void m(String str, boolean z) {
        this.M = str;
        this.J = true;
        this.K = false;
        StaticLayout staticLayout = this.L;
        if (staticLayout != null && !staticLayout.getText().toString().equals(str)) {
            this.L = null;
        }
        this.N = z;
    }

    public final void n(float f, float f2) {
        this.n0 = f;
        this.o0 = f2;
        this.p0 = (float) Math.sqrt(Math.pow(getHeight(), 2.0d) + Math.pow(getWidth(), 2.0d));
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration((long) x0h.a(this.p0 * 0.3f, 250.0f, 550.0f));
        duration.setInterpolator(d93.j);
        duration.addUpdateListener(new fga(this, (byte) 13));
        duration.addListener(new e59((Object) this, (byte) 27));
        duration.start();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0088 A[Catch: Exception -> 0x00dc, TRY_ENTER, TryCatch #0 {Exception -> 0x00dc, blocks: (B:3:0x0002, B:5:0x0006, B:8:0x000a, B:10:0x0017, B:12:0x001b, B:13:0x0025, B:15:0x002c, B:17:0x0080, B:20:0x0088, B:21:0x008b, B:23:0x0090, B:26:0x009e, B:28:0x00a2, B:30:0x00a6, B:31:0x00b8, B:33:0x00bc, B:34:0x00d4, B:36:0x0034, B:38:0x003a, B:39:0x007c, B:40:0x0046, B:42:0x004e, B:44:0x0056, B:46:0x005a, B:48:0x005e, B:50:0x0068, B:52:0x0071), top: B:2:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0090 A[Catch: Exception -> 0x00dc, TryCatch #0 {Exception -> 0x00dc, blocks: (B:3:0x0002, B:5:0x0006, B:8:0x000a, B:10:0x0017, B:12:0x001b, B:13:0x0025, B:15:0x002c, B:17:0x0080, B:20:0x0088, B:21:0x008b, B:23:0x0090, B:26:0x009e, B:28:0x00a2, B:30:0x00a6, B:31:0x00b8, B:33:0x00bc, B:34:0x00d4, B:36:0x0034, B:38:0x003a, B:39:0x007c, B:40:0x0046, B:42:0x004e, B:44:0x0056, B:46:0x005a, B:48:0x005e, B:50:0x0068, B:52:0x0071), top: B:2:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00bc A[Catch: Exception -> 0x00dc, TryCatch #0 {Exception -> 0x00dc, blocks: (B:3:0x0002, B:5:0x0006, B:8:0x000a, B:10:0x0017, B:12:0x001b, B:13:0x0025, B:15:0x002c, B:17:0x0080, B:20:0x0088, B:21:0x008b, B:23:0x0090, B:26:0x009e, B:28:0x00a2, B:30:0x00a6, B:31:0x00b8, B:33:0x00bc, B:34:0x00d4, B:36:0x0034, B:38:0x003a, B:39:0x007c, B:40:0x0046, B:42:0x004e, B:44:0x0056, B:46:0x005a, B:48:0x005e, B:50:0x0068, B:52:0x0071), top: B:2:0x0002 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o() {
        String M0;
        double P0;
        String M02;
        TL_stories.StoryItem storyItem;
        TLRPC.MessageMedia messageMedia;
        int i;
        TL_stories.StoryViews storyViews;
        try {
            vh7 vh7Var = this.n;
            if (vh7Var == null) {
                setContentDescription(null);
                return;
            }
            TL_stories.StoryItem storyItem2 = vh7Var.l;
            boolean I4 = vh7Var.I4();
            StringBuilder sb = new StringBuilder();
            if (I4 && this.j0) {
                sb.append(qo6.M0(2131754748, null));
            }
            if (!vh7Var.P3()) {
                if (vh7Var.s4()) {
                    M0 = qo6.M0(2131754777, null);
                    P0 = vh7Var.P0();
                } else {
                    if (!vh7.X4(vh7Var.k)) {
                        TLRPC.MessageMedia r1 = vh7.r1(vh7Var.k);
                        if (!((r1 == null || (storyItem = r1.storyItem) == null || (messageMedia = storyItem.media) == null) ? false : vh7.W4(messageMedia.document))) {
                            M02 = qo6.M0(2131753901, null);
                        }
                    }
                    M0 = qo6.M0(2131753886, null);
                    P0 = vh7Var.P0();
                }
                String str = M0;
                i = (int) P0;
                M02 = str;
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(M02);
                if (i > 0) {
                    sb.append(", ");
                    sb.append(qo6.z(i));
                }
                if (I4 && storyItem2 != null) {
                    storyViews = storyItem2.views;
                    if (storyViews != null && storyViews.views_count > 0) {
                        sb.append(", ");
                        sb.append(qo6.G(storyItem2.views.views_count, "Views", new Object[0]));
                    }
                    if (storyItem2.date > 0) {
                        sb.append(", ");
                        sb.append(qo6.a0(null, null, 2131754798, qo6.s(storyItem2.date, false)));
                    }
                }
                setContentDescription(sb.toString());
            }
            M02 = qo6.M0(2131754843, null);
            i = 0;
            if (sb.length() > 0) {
            }
            sb.append(M02);
            if (i > 0) {
            }
            if (I4) {
                storyViews = storyItem2.views;
                if (storyViews != null) {
                    sb.append(", ");
                    sb.append(qo6.G(storyItem2.views.views_count, "Views", new Object[0]));
                }
                if (storyItem2.date > 0) {
                }
            }
            setContentDescription(sb.toString());
        } catch (Exception e) {
            mk4.g(e, true);
            try {
                setContentDescription(null);
            } catch (Exception unused) {
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a0 = true;
        CheckBoxBase checkBoxBase = this.V;
        if (checkBoxBase != null) {
            checkBoxBase.l = true;
        }
        if (this.n != null) {
            this.c.H();
            this.b.H();
            this.d.H();
        }
        q8b q8bVar = this.q0;
        if (q8bVar != null) {
            if (q8bVar.i) {
                this.q0 = q8b.e(this);
            } else {
                q8bVar.a(this);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a0 = false;
        CheckBoxBase checkBoxBase = this.V;
        if (checkBoxBase != null) {
            checkBoxBase.l = false;
        }
        if (this.n != null) {
            this.c.J();
            this.b.J();
            this.d.J();
        }
        q8b q8bVar = this.q0;
        if (q8bVar != null) {
            q8bVar.b(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        e(1.0f, 1.0f, 1.0f, canvas, false);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        try {
            if (this.n != null) {
                accessibilityNodeInfo.setEnabled(true);
                accessibilityNodeInfo.setClickable(true);
                accessibilityNodeInfo.addAction(16);
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        boolean z = this.h0;
        int i3 = z ? (int) (size * 1.25f) : size;
        if (z && this.r == 1) {
            i3 /= 2;
        }
        setMeasuredDimension(size, i3);
        p();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        xd1 xd1Var = this.z0;
        if (xd1Var == null || !xd1Var.b(motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    public final void p() {
        if (getMeasuredHeight() <= 0 || getMeasuredWidth() <= 0) {
            return;
        }
        vh7 vh7Var = this.n;
        if (vh7Var != null && vh7Var.C2()) {
            if (this.q0 == null) {
                this.q0 = q8b.e(this);
            }
        } else {
            q8b q8bVar = this.q0;
            if (q8bVar != null) {
                q8bVar.b(this);
                this.q0 = null;
            }
        }
    }

    public final boolean q(float f) {
        int i;
        if (this.h0 && this.r < 5) {
            int M = an.M(26.0f) + ((int) this.T.c());
            if (this.J) {
                int M2 = an.M(8.0f);
                StaticLayout staticLayout = this.L;
                i = M2 + (staticLayout != null ? staticLayout.getWidth() : 0) + (this.N ? an.M(10.0f) : 0);
            } else {
                i = 0;
            }
            if (M + ((M <= 0 || i <= 0) ? 0 : an.M(8.0f)) + i > f) {
                return true;
            }
        }
        return false;
    }

    public void setGradientView(it4 it4Var) {
        this.s = it4Var;
    }

    public void setHighlightProgress(float f) {
        if (this.b0 != f) {
            this.b0 = f;
            invalidate();
        }
    }

    public void setReorder(boolean z) {
        this.B0 = z;
        invalidate();
    }

    public void setSpaced(boolean z) {
        if (this.x != z) {
            this.x = z;
            invalidate();
        }
    }

    public void setStyle(int i) {
        if (this.v0 != i) {
            this.v0 = i;
            if (i == 1) {
                CheckBoxBase checkBoxBase = new CheckBoxBase(21, null, this);
                this.V = checkBoxBase;
                checkBoxBase.h(-1, ord.ui, ord.e7);
                this.V.k(true);
                this.V.d(0);
                this.V.e(0, 0, an.M(24.0f), an.M(24.0f));
                if (this.a0) {
                    this.V.l = true;
                }
                xd1 xd1Var = new xd1(this);
                this.z0 = xd1Var;
                xd1Var.h = new yja(this, (byte) 22);
            }
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.T == drawable || super.verifyDrawable(drawable);
    }

    public void i() {
    }
}
