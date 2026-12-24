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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public class nua extends FrameLayout implements mc5 {
    public static long F0;
    public static boolean G0;
    private Path A0;
    public ValueAnimator B0;
    public float C0;
    public boolean D0;
    public float E;
    public final gn E0;
    public final RectF F;
    public boolean G;
    public boolean H;
    public StaticLayout I;
    public String J;
    public boolean K;
    public int L;
    public Bitmap M;
    public Paint N;
    public boolean O;
    public final gn P;
    public final io Q;
    public dxb R;
    public CheckBoxBase S;
    public final gt2 T;
    public boolean U;
    public float V;
    public boolean W;
    public int a;
    public boolean a0;
    public final ImageReceiver b;
    public boolean b0;
    public final ImageReceiver c;
    public GradientDrawable c0;
    public final ImageReceiver d;
    public boolean d0;
    public boa e;
    public boolean e0;
    public final int f;
    public boolean f0;
    public boolean g0;
    public boolean h;
    private Path h0;
    public d1b i0;
    public float j0;
    public float k0;
    public float l0;
    public float m0;
    public fc7 n;
    public c1b n0;
    private final Path o0;
    public dxb p0;
    public dxb q0;
    public int r;
    public dxb r0;
    public po4 s;
    public int s0;
    public final Paint t0;
    public final Paint u0;
    public final gn v0;
    public float w;
    public kc1 w0;
    public boolean x;
    public boolean x0;
    public float y;
    public boolean y0;
    public final RectF z0;

    public nua(Context context, gt2 gt2Var, int i) {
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
        this.E = 1.0f;
        this.F = new RectF();
        this.K = true;
        a73 a73Var = a73.h;
        this.P = new gn(this, 0L, 350L, a73Var);
        io ioVar = new io(false, true, true);
        this.Q = ioVar;
        this.h0 = new Path();
        this.o0 = new Path();
        this.s0 = 0;
        this.t0 = new Paint(1);
        this.u0 = new Paint(1);
        this.v0 = new gn(this, 0L, 200L, a73Var);
        this.z0 = new RectF();
        this.E0 = new gn(this, 0L, 320L, a73Var);
        this.T = gt2Var;
        this.f = i;
        j(false, false);
        imageReceiver2.n0(this);
        imageReceiver.n0(this);
        imageReceiver3.n0(this);
        imageReceiver2.h1 = new eea(this, (byte) 4);
        ioVar.setCallback(this);
        ioVar.w(bm.M(12.0f));
        ioVar.u(-1);
        ioVar.x(bm.o());
        ioVar.N = bm.q.x;
        setWillNotDraw(false);
    }

    private float getPadding() {
        if (this.x) {
            return 0.0f;
        }
        return bm.O(this.r == 9 ? 1.0f : 2.0f);
    }

    private void setPrivacyType(int i) {
        if (this.L == i) {
            return;
        }
        this.L = i;
        this.M = null;
        int i2 = i != 1 ? i != 2 ? i != 3 ? i != 100 ? 0 : R.drawable.msg_pin_mini : R.drawable.msg_folders_groups : R.drawable.msg_folders_private : R.drawable.msg_stories_closefriends;
        if (i2 != 0) {
            Context context = getContext();
            HashMap hashMap = (HashMap) this.T.a;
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
                Utilities.stackBlurBitmap(createBitmap, bm.M(1.0f));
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
            this.M = bitmap;
        }
        invalidate();
    }

    @Override // mc5
    public final void a(float f, float f2) {
        if (f > 0.0f) {
            if (this.y == f && this.E == f2) {
                return;
            }
            this.y = f;
            this.E = f2;
            invalidate();
        }
    }

    public final void b(Canvas canvas, float f, float f2, float f3) {
        canvas.save();
        Path path = this.A0;
        if (path == null) {
            path = new Path();
            this.A0 = path;
        }
        path.rewind();
        RectF rectF = bm.P;
        rectF.set(0.0f, 0.0f, f, f2);
        float M = bm.M(12.0f) * f3;
        this.A0.addRoundRect(rectF, M, M, Path.Direction.CW);
        this.A0.close();
        canvas.clipPath(this.A0);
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
        if (this.e0) {
            ImageReceiver imageReceiver = this.c;
            if ((imageReceiver == null || imageReceiver.R0) && this.h && this.R != null) {
                float M = bm.M(5.33f);
                dxb dxbVar = this.R;
                dxbVar.p = (int) (rectF.width() - (2.0f * M));
                dxbVar.t = bm.M(14.0f);
                dxbVar.a.setShadowLayer(bm.M(1.0f), 0.0f, bm.M(0.66f), p0c.p1(0.4f * f, -16777216));
                dxbVar.c(rectF.left + M, rectF.top + bm.M(this.r <= 2 ? 15.0f : 11.33f), 1.0f, p0c.p1(f, -1), canvas);
            }
        }
    }

    public final void d(Canvas canvas, RectF rectF, float f) {
        String str;
        float f2 = f;
        if (this.G) {
            ImageReceiver imageReceiver = this.c;
            if (imageReceiver == null || imageReceiver.R0) {
                float M = (bm.M(20.0f) * this.C0) + rectF.width();
                float width = rectF.width() / M;
                if (f2 < 1.0f) {
                    f2 = (float) Math.pow(f2, 8.0d);
                }
                canvas.save();
                canvas.translate(rectF.left, rectF.top);
                canvas.scale(width, width, 0.0f, rectF.height());
                canvas.clipRect(0.0f, 0.0f, rectF.width(), rectF.height());
                int i = this.r;
                gt2 gt2Var = this.T;
                if (i != 9 && this.I == null && (str = this.J) != null) {
                    this.I = new StaticLayout(this.J, (TextPaint) gt2Var.b, (int) Math.ceil(((TextPaint) gt2Var.b).measureText(str)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                } else if ((i >= 9 || this.J == null) && this.I != null) {
                    this.I = null;
                }
                boolean q = q(M);
                int M2 = bm.M(8.0f);
                StaticLayout staticLayout = this.I;
                int width2 = M2 + (staticLayout != null ? staticLayout.getWidth() : 0) + (this.K ? bm.M(10.0f) : 0);
                canvas.translate(bm.M(5.0f), (((rectF.height() + bm.M(1.0f)) - bm.M(17.0f)) - bm.M(4.0f)) - (q ? bm.M(22.0f) : 0));
                RectF rectF2 = bm.P;
                rectF2.set(0.0f, 0.0f, width2, bm.M(17.0f));
                int alpha = p0c.c2.getAlpha();
                p0c.c2.setAlpha((int) (alpha * f2));
                canvas.drawRoundRect(rectF2, bm.M(4.0f), bm.M(4.0f), p0c.c2);
                p0c.c2.setAlpha(alpha);
                if (this.K) {
                    canvas.save();
                    float M3 = this.I == null ? bm.M(5.0f) : bm.M(4.0f);
                    int M4 = bm.M(17.0f);
                    Drawable drawable = (Drawable) gt2Var.d;
                    Drawable drawable2 = (Drawable) gt2Var.d;
                    canvas.translate(M3, (M4 - drawable.getIntrinsicHeight()) / 2.0f);
                    drawable2.setAlpha((int) (this.w * 255.0f * f2));
                    drawable2.draw(canvas);
                    canvas.restore();
                }
                if (this.I != null) {
                    canvas.translate(bm.M((this.K ? 10 : 0) + 4), (bm.M(17.0f) - this.I.getHeight()) / 2.0f);
                    TextPaint textPaint = (TextPaint) gt2Var.b;
                    TextPaint textPaint2 = (TextPaint) gt2Var.b;
                    int alpha2 = textPaint.getAlpha();
                    textPaint2.setAlpha((int) (alpha2 * f2));
                    this.I.draw(canvas);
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
        nua nuaVar;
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
        po4 po4Var;
        float padding = getPadding() * f;
        float f18 = this.W ? padding : 0.0f;
        float e = this.E0.e(this.D0);
        float measuredWidth = (getMeasuredWidth() - f18) - padding;
        float measuredHeight = (getMeasuredHeight() - 0.0f) - padding;
        ImageReceiver imageReceiver3 = z ? this.b : this.c;
        imageReceiver3.setAlpha(f2);
        RectF rectF4 = imageReceiver3.Q0;
        if ((this.n != null || this.s0 == 1) && imageReceiver3.A() && imageReceiver3.i1 == 1.0f && this.w == 1.0f) {
            f4 = 1.0f;
            f5 = f18;
        } else {
            if (getParent() == null || (po4Var = this.s) == null) {
                f4 = 1.0f;
            } else {
                int measuredWidth2 = ((View) getParent()).getMeasuredWidth();
                int measuredHeight2 = getMeasuredHeight();
                float f19 = -getX();
                po4Var.P = measuredWidth2;
                po4Var.Q = measuredHeight2;
                po4Var.R = f19;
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
        CheckBoxBase checkBoxBase = this.S;
        gt2 gt2Var = this.T;
        if (((checkBoxBase == null || !checkBoxBase.q) && !PhotoViewer.Q0(this.n)) || this.x0) {
            canvas2 = canvas;
            f8 = f5;
        } else {
            canvas2 = canvas;
            f8 = f5;
            canvas2.drawRect(f8, 0.0f, (f5 + measuredWidth) - f7, (measuredHeight + 0.0f) - f7, (Paint) gt2Var.c);
        }
        boolean z3 = this.e0;
        ImageReceiver imageReceiver4 = this.d;
        if (z3 && this.r == z2) {
            float height = getHeight() * 0.72f;
            f9 = 2.0f;
            GradientDrawable gradientDrawable = this.c0;
            if (gradientDrawable != null) {
                gradientDrawable.setBounds(0, 0, getWidth(), getHeight());
                this.c0.draw(canvas2);
            } else if (!this.d0 && imageReceiver3.m() != null) {
                this.d0 = z2;
                Bitmap m = imageReceiver3.m();
                boolean o = p0c.I.o();
                if (m == null) {
                    int[] iArr = {0, 0};
                    if (this.d0) {
                        this.c0 = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, iArr);
                        invalidate();
                        this.d0 = false;
                    }
                } else {
                    int[] b = sxe.b(m, o);
                    if (this.d0) {
                        this.c0 = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, b);
                        invalidate();
                        this.d0 = false;
                    }
                }
            }
            imageReceiver3.g0((measuredWidth - height) / 2.0f, 0.0f, height, getHeight());
        } else {
            f9 = 2.0f;
            if (this.C0 > 0.0f) {
                float M2 = bm.M(this.x0 ? 7.0f : 10.0f) * this.C0;
                float f21 = f8 + M2;
                float f22 = f7 + M2;
                float f23 = M2 * 2.0f;
                float f24 = measuredWidth - f23;
                float f25 = measuredHeight - f23;
                imageReceiver3.g0(f21, f22, f24, f25);
                imageReceiver4.g0(f21, f22, f24, f25);
            } else {
                imageReceiver3.g0(f8, f7, measuredWidth, measuredHeight);
                imageReceiver4.g0(f8, f7, measuredWidth, measuredHeight);
            }
        }
        float M3 = bm.M(18.0f) / this.y;
        float M4 = bm.M(f6) / this.y;
        float M5 = bm.M(8.0f) / this.y;
        int V1 = (int) bm.V1((this.W && this.b0) ? M3 : M4, M5, this.C0);
        if (!this.a0 || !this.b0) {
            M3 = M4;
        }
        imageReceiver3.p0(V1, (int) bm.V1(M3, M5, this.C0), (int) bm.V1(M4, M5, this.C0), (int) bm.V1(M4, M5, this.C0));
        if (this.x0) {
            canvas2.save();
            if (this.y0 || this.D0) {
                canvas2.translate(imageReceiver3.q(), imageReceiver3.r());
                boa boaVar = this.e;
                if (boaVar == null) {
                    boaVar = new boa(this);
                    this.e = boaVar;
                }
                boaVar.a(canvas2, Math.max(this.C0, e));
                float f26 = f6 - (e * 0.075f);
                canvas2.scale(f26, f26);
                canvas2.translate(-imageReceiver3.q(), -imageReceiver3.r());
            }
        }
        if (PhotoViewer.Q0(this.n)) {
            f10 = e;
            nuaVar = this;
            imageReceiver = imageReceiver3;
            f11 = 0.075f;
            rectF2 = rectF;
            f12 = 0.5f;
        } else {
            imageReceiver3.g(canvas2);
            fc7 fc7Var = this.n;
            if (fc7Var == null || !fc7Var.y2() || this.n.P0) {
                f10 = e;
                nuaVar = this;
                imageReceiver = imageReceiver3;
                f11 = 0.075f;
                rectF2 = rectF;
                f12 = 0.5f;
            } else {
                canvas2.save();
                canvas2.clipRect(f8, 0.0f, (f8 + measuredWidth) - f7, (measuredHeight + 0.0f) - f7);
                if (this.j0 != 0.0f) {
                    this.h0.rewind();
                    this.h0.addCircle(this.k0, this.l0, this.m0 * this.j0, Path.Direction.CW);
                    canvas2.clipPath(this.h0, Region.Op.DIFFERENCE);
                }
                imageReceiver4.g(canvas2);
                if (this.n0 != null) {
                    canvas2.clipRect(imageReceiver3.L0, imageReceiver3.M0, imageReceiver3.v(), imageReceiver3.w());
                    imageReceiver2 = imageReceiver3;
                    Canvas canvas4 = canvas2;
                    f15 = e;
                    f16 = f6;
                    f11 = 0.075f;
                    rectF2 = rectF;
                    f12 = 0.5f;
                    i = 1;
                    this.n0.c(canvas4, this, (int) imageReceiver3.N0, (int) imageReceiver3.O0, 1.0f, false);
                    canvas3 = canvas4;
                    nuaVar = this;
                } else {
                    Canvas canvas5 = canvas2;
                    f15 = e;
                    canvas3 = canvas5;
                    f16 = f6;
                    nuaVar = this;
                    imageReceiver2 = imageReceiver3;
                    f11 = 0.075f;
                    rectF2 = rectF;
                    f12 = 0.5f;
                    i = 1;
                    d1b d1bVar = nuaVar.i0;
                    if (d1bVar == null) {
                        d1bVar = new d1b();
                        nuaVar.i0 = d1bVar;
                    }
                    d1bVar.h(fp2.p(-1, 82));
                    nuaVar.i0.setBounds((int) imageReceiver2.L0, (int) imageReceiver2.M0, (int) imageReceiver2.v(), (int) imageReceiver2.w());
                    nuaVar.i0.draw(canvas3);
                }
                canvas3.restore();
                if (nuaVar.n.y4()) {
                    dxb dxbVar = nuaVar.p0;
                    if (dxbVar == null) {
                        f17 = f16;
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ".concat(wi6.M0(2131748154, null)));
                        spannableStringBuilder.setSpan(new gp2(R.drawable.filled_sensitive, 0), 0, i, 33);
                        dxb dxbVar2 = new dxb(spannableStringBuilder, 14.0f, bm.r1("fonts/rmedium.ttf"));
                        nuaVar.p0 = dxbVar2;
                        dxbVar = dxbVar2;
                    } else {
                        f17 = f16;
                    }
                    if (measuredWidth < (bm.M(13.0f) << i) + dxbVar.c && (dxbVar = nuaVar.q0) == null) {
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x ".concat(wi6.M0(2131748153, null)));
                        spannableStringBuilder2.setSpan(new gp2(R.drawable.filled_sensitive, 0), 0, i, 33);
                        dxb dxbVar3 = new dxb(spannableStringBuilder2, 14.0f, bm.r1("fonts/rmedium.ttf"));
                        nuaVar.q0 = dxbVar3;
                        dxbVar = dxbVar3;
                    }
                    if (measuredWidth < (bm.M(26.0f) << i) + dxbVar.c) {
                        dxbVar = nuaVar.r0;
                        if (dxbVar == null) {
                            dxb dxbVar4 = new dxb(new SpannableStringBuilder(wi6.M0(2131748153, null)), 13.0f, bm.r1("fonts/rmedium.ttf"));
                            nuaVar.r0 = dxbVar4;
                            dxbVar = dxbVar4;
                        }
                        i2 = 10;
                        i3 = 28;
                    } else {
                        i2 = 13;
                        i3 = 32;
                    }
                    float f27 = (imageReceiver2.N0 / f9) + imageReceiver2.L0;
                    float f28 = (imageReceiver2.O0 / f9) + imageReceiver2.M0;
                    float M6 = dxbVar.c + bm.M(i2 << 1);
                    float M7 = bm.M(i3) / f9;
                    dxb dxbVar5 = dxbVar;
                    float V12 = bm.V1(0.8f, f17, f17 - nuaVar.j0);
                    RectF rectF5 = bm.P;
                    float f29 = M6 / f9;
                    float f30 = f29 * V12;
                    float f31 = M7 * V12;
                    f10 = f15;
                    rectF5.set(f27 - f30, f28 - f31, f27 + f30, f28 + f31);
                    nuaVar.o0.reset();
                    nuaVar.o0.addRoundRect(rectF5, M7, M7, Path.Direction.CW);
                    canvas3.save();
                    canvas3.clipPath(nuaVar.o0);
                    float alpha = imageReceiver4.getAlpha();
                    imageReceiver4.setAlpha((1.0f - nuaVar.j0) * alpha);
                    imageReceiver4.g(canvas3);
                    imageReceiver4.setAlpha(alpha);
                    canvas3.restore();
                    Paint V0 = p0c.V0("paintChatTimeBackground");
                    int alpha2 = V0.getAlpha();
                    imageReceiver = imageReceiver2;
                    V0.setAlpha((int) ho4.f(1.0f, nuaVar.j0, alpha2, 0.35f));
                    canvas3.drawRoundRect(rectF5, M7, M7, V0);
                    V0.setAlpha(alpha2);
                    canvas3.save();
                    canvas3.scale(V12, V12, f27, f28);
                    Canvas canvas6 = canvas3;
                    dxbVar5.c(bm.M(i2) + (f27 - f29), f28, 1.0f - nuaVar.j0, -1, canvas6);
                    canvas2 = canvas6;
                    canvas2.restore();
                } else {
                    f10 = f15;
                    imageReceiver = imageReceiver2;
                    canvas2 = canvas3;
                }
                nuaVar.invalidate();
            }
            if (!nuaVar.h) {
                float f32 = nuaVar.V;
                if (f32 > 0.0f) {
                    ((Paint) gt2Var.f).setColor(fp2.p(-16777216, (int) (f32 * f12 * 255.0f)));
                    canvas2.drawRect(rectF2, (Paint) gt2Var.f);
                }
            }
        }
        if (nuaVar.f0) {
            Paint paint = nuaVar.t0;
            paint.setColor(805306368);
            canvas2.drawRect(rectF2, paint);
            Paint.Style style = Paint.Style.STROKE;
            Paint paint2 = nuaVar.u0;
            paint2.setStyle(style);
            paint2.setColor(-1);
            paint2.setStrokeWidth(bm.M(3.0f));
            paint2.setStrokeJoin(Paint.Join.ROUND);
            paint2.setStrokeCap(Paint.Cap.ROUND);
            float M8 = bm.M(18.0f);
            RectF rectF6 = bm.P;
            rectF6.set(imageReceiver.q() - M8, imageReceiver.r() - M8, imageReceiver.q() + M8, imageReceiver.r() + M8);
            float currentTimeMillis = ((System.currentTimeMillis() % 1500) / 1500.0f) * 360.0f;
            fc7 fc7Var2 = nuaVar.n;
            canvas2.drawArc(rectF6, currentTimeMillis, nuaVar.v0.f(false, bm.V1(0.15f, 0.95f, fc7Var2 != null ? fc7Var2.K1() : 0.0f)) * 360.0f, false, paint2);
            nuaVar.invalidate();
        }
        ImageReceiver imageReceiver5 = imageReceiver;
        float f33 = imageReceiver5.L0;
        float f34 = imageReceiver5.M0;
        float v = imageReceiver5.v();
        float w = imageReceiver5.w();
        RectF rectF7 = nuaVar.z0;
        rectF7.set(f33, f34, v, w);
        if (nuaVar.y == 1.0f) {
            rectF3 = rectF7;
        } else {
            canvas2.save();
            float f35 = 1.0f / nuaVar.y;
            canvas2.scale(f35, f35, rectF7.left, rectF7.top);
            float f36 = rectF7.left;
            float f37 = rectF7.top;
            float width = (rectF7.width() * nuaVar.y) + f36;
            float height2 = (rectF7.height() * nuaVar.y) + rectF7.top;
            rectF3 = nuaVar.F;
            rectF3.set(f36, f37, width, height2);
        }
        if (nuaVar.H && (drawable = p0c.f3) != null) {
            drawable.setBounds((int) (rectF3.left + bm.M(8.0f)), (int) (rectF3.top + bm.M(8.0f)), (int) ((p0c.f3.getIntrinsicWidth() * 0.75f) + rectF3.left + bm.M(8.0f)), (int) ((p0c.f3.getIntrinsicHeight() * 0.75f) + rectF3.top + bm.M(8.0f)));
            p0c.f3.draw(canvas2);
        }
        nuaVar.d(canvas2, rectF3, f3);
        nuaVar.g(canvas2, rectF3, f3);
        if (nuaVar.h) {
            nuaVar.c(canvas2, rectF3, f3);
        } else {
            nuaVar.f(canvas2, rectF3, f3);
        }
        if (rectF3 != rectF7) {
            canvas2.restore();
        }
        if (nuaVar.x0) {
            canvas2.restore();
        }
        CheckBoxBase checkBoxBase2 = nuaVar.S;
        if (checkBoxBase2 != null) {
            float f38 = nuaVar.s0 != 1 ? 0.0f : 0.0f;
            canvas2.save();
            if (nuaVar.x0 && (nuaVar.y0 || nuaVar.D0)) {
                canvas2.translate(imageReceiver5.q(), imageReceiver5.r());
                boa boaVar2 = nuaVar.e;
                if (boaVar2 == null) {
                    boaVar2 = new boa(nuaVar);
                    nuaVar.e = boaVar2;
                }
                float f39 = f10;
                boaVar2.a(canvas2, Math.max(nuaVar.C0, f39) * f12);
                f13 = 1.0f;
                float f40 = 1.0f - (f39 * f11);
                canvas2.scale(f40, f40);
                canvas2.translate(-imageReceiver5.q(), -imageReceiver5.r());
            } else {
                f13 = 1.0f;
            }
            float f41 = nuaVar.y;
            float f42 = measuredWidth * f41;
            if (f41 != f13) {
                float f43 = f13 / f41;
                canvas2.scale(f43, f43);
            }
            if (nuaVar.s0 == 1) {
                M = ((f42 + bm.M(f9)) - bm.M(25.0f)) - bm.M(4.0f);
                f14 = bm.M(4.0f);
            } else if (nuaVar.x0) {
                M = (f42 + bm.M(f9)) - bm.M((nuaVar.C0 * 5.0f) + 22.0f);
                f14 = (bm.M(5.0f) * nuaVar.C0) + bm.M(-2.0f);
            } else {
                M = (f42 + bm.M(f9)) - bm.M(25.0f);
                f14 = f38;
            }
            float f44 = nuaVar.E;
            if (f44 != 1.0f) {
                canvas2.scale(f44, f44, nuaVar.S.b.width() + M, f14);
            }
            canvas2.translate(M, f14);
            nuaVar.S.a(canvas2);
            if (nuaVar.w0 != null) {
                RectF rectF8 = bm.P;
                rectF8.set(M, f14, nuaVar.S.b.width() + M, nuaVar.S.b.height() + f14);
                kc1 kc1Var = nuaVar.w0;
                kc1Var.i = false;
                kc1Var.c = 0;
                kc1Var.a(rectF8);
            }
            canvas2.restore();
        }
        canvas2.restore();
    }

    public final void f(Canvas canvas, RectF rectF, float f) {
        Bitmap bitmap;
        if (!this.e0 || (bitmap = this.M) == null || bitmap.isRecycled()) {
            return;
        }
        int M = bm.M((rectF.width() / ((bm.M(20.0f) * this.C0) + rectF.width())) * 17.33f);
        canvas.save();
        float f2 = M;
        canvas.translate((rectF.right - f2) - bm.M(5.66f), rectF.top + bm.M(5.66f));
        Paint paint = this.N;
        if (paint == null) {
            paint = new Paint(3);
            this.N = paint;
        }
        paint.setAlpha((int) (f * 255.0f));
        RectF rectF2 = bm.P;
        rectF2.set(0.0f, 0.0f, f2, f2);
        canvas.drawBitmap(this.M, (Rect) null, rectF2, this.N);
        canvas.restore();
    }

    public final void g(Canvas canvas, RectF rectF, float f) {
        if (this.e0) {
            ImageReceiver imageReceiver = this.c;
            if ((imageReceiver == null || imageReceiver.R0) && this.r < 5) {
                float M = (bm.M(20.0f) * this.C0) + rectF.width();
                float width = rectF.width() / M;
                boolean q = q(M);
                float e = this.P.e(this.O);
                float f2 = f * e;
                if (f2 < 1.0f) {
                    f2 = (float) Math.pow(f2, 8.0d);
                }
                if (e > 0.0f) {
                    canvas.save();
                    canvas.translate(rectF.left, rectF.top);
                    canvas.scale(width, width, q ? 0.0f : rectF.width(), rectF.height());
                    canvas.clipRect(0.0f, 0.0f, rectF.width(), rectF.height());
                    float M2 = bm.M(26.0f);
                    io ioVar = this.Q;
                    float c = ioVar.c() + M2;
                    canvas.translate(q ? bm.M(5.0f) : (rectF.width() - bm.M(5.0f)) - c, ((rectF.height() + bm.M(1.0f)) - bm.M(17.0f)) - bm.M(4.0f));
                    RectF rectF2 = bm.P;
                    rectF2.set(0.0f, 0.0f, c, bm.M(17.0f));
                    int alpha = p0c.c2.getAlpha();
                    p0c.c2.setAlpha((int) (alpha * f2));
                    canvas.drawRoundRect(rectF2, bm.M(4.0f), bm.M(4.0f), p0c.c2);
                    p0c.c2.setAlpha(alpha);
                    canvas.save();
                    float M3 = bm.M(3.0f);
                    int M4 = bm.M(17.0f);
                    gt2 gt2Var = this.T;
                    Drawable drawable = (Drawable) gt2Var.e;
                    Drawable drawable2 = (Drawable) gt2Var.e;
                    canvas.translate(M3, (M4 - drawable.getBounds().height()) / 2.0f);
                    drawable2.setAlpha((int) (this.w * 255.0f * f2));
                    drawable2.draw(canvas);
                    canvas.restore();
                    canvas.translate(bm.M(22.0f), 0.0f);
                    ioVar.setBounds(0, 0, (int) c, bm.M(17.0f));
                    ioVar.C = (int) (f2 * 255.0f);
                    ioVar.draw(canvas);
                    canvas.restore();
                }
            }
        }
    }

    public int getMessageId() {
        fc7 fc7Var = this.n;
        if (fc7Var != null) {
            return fc7Var.i1();
        }
        return 0;
    }

    public fc7 getMessageObject() {
        return this.n;
    }

    public int getStyle() {
        return this.s0;
    }

    public final int h(fc7 fc7Var) {
        TL_stories.StoryItem storyItem;
        if (this.g0) {
            return 100;
        }
        if (!this.e0 || fc7Var == null || (storyItem = fc7Var.l) == null) {
            return -1;
        }
        zlb zlbVar = storyItem.parsedPrivacy;
        if (zlbVar == null) {
            zlbVar = new zlb(this.f, storyItem.privacy);
            storyItem.parsedPrivacy = zlbVar;
        }
        int i = zlbVar.a;
        if (i == 2 || i == 1 || i == 3) {
            return i;
        }
        return -1;
    }

    public final void j(boolean z, boolean z2) {
        int i;
        CheckBoxBase checkBoxBase = this.S;
        if ((checkBoxBase != null && checkBoxBase.q) == z) {
            return;
        }
        if (checkBoxBase == null) {
            CheckBoxBase checkBoxBase2 = new CheckBoxBase(21, null, this);
            this.S = checkBoxBase2;
            checkBoxBase2.h(-1, p0c.ui, p0c.e7);
            if (this.x0 && (i = this.a) != 0) {
                CheckBoxBase checkBoxBase3 = this.S;
                int s = p0c.s(i, p0c.p1(0.25f, -1));
                if (checkBoxBase3.x != s) {
                    checkBoxBase3.x = s;
                    checkBoxBase3.b();
                }
            }
            this.S.k(false);
            this.S.d(1);
            this.S.e(0, 0, bm.M(24.0f), bm.M(24.0f));
            if (this.U) {
                this.S.l = true;
            }
        }
        this.S.f(-1, z, z2);
        ValueAnimator valueAnimator = this.B0;
        if (valueAnimator != null) {
            this.B0 = null;
            valueAnimator.cancel();
        }
        if (z2) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.C0, z ? 1.0f : 0.0f);
            this.B0 = ofFloat;
            ofFloat.addUpdateListener(new lf0(this, (byte) 12));
            this.B0.setDuration(200L);
            this.B0.addListener(new uma((byte) 2, this, z));
            this.B0.start();
        } else {
            this.C0 = z ? 1.0f : 0.0f;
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
    public final void k(int i, fc7 fc7Var, boolean z) {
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
        fc7 fc7Var2;
        int i2 = i;
        if (i2 < 1) {
            i2 = 1;
        }
        int i3 = this.r;
        this.r = i2;
        fc7 fc7Var3 = this.n;
        if (fc7Var3 == null) {
            if (fc7Var == null) {
                return;
            }
        } else if (fc7Var != null && fc7Var3.i1() == fc7Var.i1()) {
            fc7 fc7Var4 = this.n;
            if ((fc7Var4 != null ? fc7Var4.m : null) == fc7Var.m) {
                if ((fc7Var4 != null ? fc7Var4.j : null) == fc7Var.j) {
                    TLRPC.MessageMedia messageMedia = (fc7Var4 == null || (storyItem = fc7Var4.l) == null) ? null : storyItem.media;
                    TL_stories.StoryItem storyItem2 = fc7Var.l;
                    TLRPC.MessageMedia messageMedia2 = storyItem2 == null ? null : storyItem2.media;
                    if (messageMedia != null ? !(messageMedia2 == null || ((document = messageMedia.document) == null ? (photo = messageMedia.photo) == null || (photo2 = messageMedia2.photo) == null || photo2.id != photo.id : (document2 = messageMedia2.document) == null || document2.id != document.id)) : messageMedia2 == null) {
                        if (i3 == i2) {
                            int i4 = this.L;
                            if ((i4 == 100) == this.g0 && i4 == h(fc7Var) && !z) {
                                return;
                            }
                        }
                    }
                }
            }
        }
        boolean z3 = (z || i3 == i2 || (fc7Var2 = this.n) == null || fc7Var == null || fc7Var2.i1() != fc7Var.i1() || fc7.E0(this.n.k) != fc7.E0(fc7Var.k)) ? false : true;
        this.n = fc7Var;
        this.e0 = fc7Var != null && fc7Var.G4();
        fc7 fc7Var5 = this.n;
        this.f0 = (fc7Var5 == null || fc7Var5.m == null) ? false : true;
        p();
        io ioVar = this.Q;
        gn gnVar = this.P;
        ImageReceiver imageReceiver2 = this.b;
        ImageReceiver imageReceiver3 = this.c;
        ImageReceiver imageReceiver4 = this.d;
        if (fc7Var == null) {
            imageReceiver3.J();
            imageReceiver2.J();
            imageReceiver4.J();
            this.J = null;
            this.O = false;
            gnVar.f(true, 0.0f);
            ioVar.t("", false, true);
            this.I = null;
            this.G = false;
            this.H = false;
            this.d0 = false;
            this.c0 = null;
            this.L = -1;
            this.M = null;
            this.R = null;
            o();
            return;
        }
        TL_stories.StoryItem storyItem3 = fc7Var.l;
        if (this.U) {
            imageReceiver3.H();
            imageReceiver2.H();
            imageReceiver4.H();
        }
        ImageReceiver imageReceiver5 = z ? imageReceiver2 : imageReceiver3;
        imageReceiver5.B0 = z3;
        imageReceiver5.k1 = z3 ? (byte) 2 : (byte) 1;
        int i5 = this.f;
        String G1 = pk7.u1(i5).G1(fc7Var.k.restriction_reason);
        int i6 = bm.q.x;
        float f3 = bm.p;
        int i7 = (int) ((i6 / i2) / f3);
        if (z) {
            i7 = (((int) (i6 / f3)) * 3) / 5;
        }
        SparseArray sparseArray = (SparseArray) this.T.h;
        String str4 = (String) sparseArray.get(i7);
        boolean z4 = z3;
        if (str4 == null) {
            StringBuilder sb = new StringBuilder();
            sb.append(i7);
            str = G1;
            sb.append("_");
            sb.append(i7);
            sb.append("_isc");
            String sb2 = sb.toString();
            sparseArray.put(i7, sb2);
            str2 = sb2;
        } else {
            str = G1;
            str2 = str4;
        }
        int b1 = (i2 <= 2 || z) ? bm.b1(false) : xw7.q5;
        this.J = null;
        this.I = null;
        this.G = false;
        this.H = false;
        imageReceiver3.e();
        imageReceiver2.e();
        if (!this.e0 || (storyViews = storyItem3.views) == null) {
            z2 = true;
            this.O = false;
            f = 0.0f;
            gnVar.f(true, 0.0f);
            ioVar.t("", false, true);
        } else {
            int i8 = storyViews.views_count;
            this.O = i8 > 0;
            z2 = true;
            ioVar.t(bm.p0(i8, 0), false, true);
            f = 0.0f;
        }
        if (this.O) {
            f = 1.0f;
        }
        gnVar.f(z2, f);
        fc7 fc7Var6 = fc7Var.j != null ? storyItem3 : fc7Var;
        if (TextUtils.isEmpty(str)) {
            if (storyItem3 == 0 || !(storyItem3.media instanceof TLRPC.TL_messageMediaUnsupported)) {
                xhb xhbVar = fc7Var.m;
                if (xhbVar == null || (str3 = xhbVar.f) == null) {
                    ImageReceiver imageReceiver6 = imageReceiver5;
                    TLRPC.Document I0 = fc7Var.I0();
                    TLRPC.Photo G12 = fc7.G1(fc7Var.k);
                    if (fc7.U4(I0)) {
                        this.G = !fc7Var.N3();
                        this.H = fc7Var.N3();
                        if (i2 == 9 || fc7Var.N3()) {
                            f2 = 1.0f;
                        } else {
                            f2 = 1.0f;
                            this.J = bm.h0((int) fc7Var.P0(), false, false);
                        }
                        TLRPC.MessageMedia q1 = fc7.q1(fc7Var);
                        if ((q1 instanceof TLRPC.TL_messageMediaDocument ? ((TLRPC.TL_messageMediaDocument) q1).video_cover : (q1 == null || (webPage = q1.webpage) == null || !webPage.video_cover_photo) ? null : webPage.photo) != null) {
                            TLRPC.PhotoSize y = uf4.y(fc7Var.p0, 50, false, null, false);
                            TLRPC.PhotoSize y2 = uf4.y(fc7Var.p0, b1, false, y, this.e0);
                            if (y2 == y) {
                                y = null;
                            }
                            BitmapDrawable bitmapDrawable = fc7Var.I1;
                            TLObject tLObject = fc7Var.n0;
                            if (bitmapDrawable != null) {
                                imageReceiver6.X(gu5.f(y2, tLObject), str2, null, null, fc7Var.I1, y2 != null ? y2.size : 0L, null, fc7Var6, fc7.d6(fc7Var.k) ? 2 : 1);
                            } else {
                                String str5 = str2;
                                imageReceiver6.X(gu5.f(y2, tLObject), str5, gu5.f(y, fc7Var.n0), str5.concat("_b"), null, y2 != null ? y2.size : 0L, null, fc7Var6, fc7.d6(fc7Var.k) ? 2 : 1);
                            }
                        } else {
                            TLRPC.Document I02 = fc7Var.I0();
                            TLRPC.PhotoSize y3 = uf4.y(I02.thumbs, 50, false, null, false);
                            TLRPC.PhotoSize y4 = uf4.y(I02.thumbs, b1, false, null, this.e0);
                            if (y3 == y4 && !this.e0) {
                                y4 = null;
                            }
                            if (y3 != null) {
                                if (fc7Var.I1 != null) {
                                    imageReceiver6.b0(gu5.c(y4, I02), str2, fc7Var.I1, null, fc7Var6, 0);
                                } else {
                                    imageReceiver6.X(gu5.c(y4, I02), str2, gu5.c(y3, I02), str2.concat("_b"), null, 0L, null, fc7Var6, 0);
                                }
                            }
                            imageReceiver = imageReceiver6;
                        }
                        imageReceiver = imageReceiver6;
                        imageReceiver.B0 = false;
                        if (z4 && imageReceiver.D0 != null && !imageReceiver.C0 && imageReceiver.T != null && imageReceiver.i1 == f2) {
                            imageReceiver.K(2, null);
                        }
                        if (imageReceiver4.m() != null) {
                            imageReceiver4.m().recycle();
                            imageReceiver4.e0(null);
                        }
                        if (imageReceiver.m() != null && this.n.y2() && !this.n.O0) {
                            imageReceiver4.d0(Utilities.D(imageReceiver.m(), false));
                        }
                        if (storyItem3 != 0) {
                            imageReceiver.a(new vob(storyItem3));
                        }
                        setPrivacyType(h(fc7Var));
                        if (this.h) {
                            long E0 = fc7.E0(fc7Var.k);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
                            spannableStringBuilder.append((CharSequence) pk7.u1(i5).C1(E0, false));
                            pd0 pd0Var = new pd0(i2 == 2 ? 16.0f : 13.66f, i5, this);
                            pd0Var.c(E0);
                            spannableStringBuilder.setSpan(pd0Var, 0, 1, 33);
                            this.R = new dxb(spannableStringBuilder, i2 == 2 ? 14.0f : 10.1666f, bm.o());
                        }
                        o();
                        invalidate();
                    }
                    f2 = 1.0f;
                    if (G12 != null && !fc7Var.p0.isEmpty()) {
                        if (!fc7Var.z0) {
                            if (System.currentTimeMillis() - F0 > 5000) {
                                F0 = System.currentTimeMillis();
                                G0 = ot3.q(i5).d(fc7Var);
                            }
                            if (!G0 && !this.e0) {
                                BitmapDrawable bitmapDrawable2 = fc7Var.I1;
                                if (bitmapDrawable2 != null) {
                                    imageReceiver6.X(null, null, null, null, bitmapDrawable2, 0L, null, fc7Var6, 0);
                                } else {
                                    imageReceiver6.X(null, null, gu5.f(uf4.y(fc7Var.p0, 50, false, null, false), fc7Var.n0), "b", null, 0L, null, fc7Var6, 0);
                                }
                                imageReceiver = imageReceiver6;
                                imageReceiver.B0 = false;
                                if (z4) {
                                    imageReceiver.K(2, null);
                                }
                                if (imageReceiver4.m() != null) {
                                }
                                if (imageReceiver.m() != null) {
                                    imageReceiver4.d0(Utilities.D(imageReceiver.m(), false));
                                }
                                if (storyItem3 != 0) {
                                }
                                setPrivacyType(h(fc7Var));
                                if (this.h) {
                                }
                                o();
                                invalidate();
                            }
                        }
                        TLRPC.PhotoSize y5 = uf4.y(fc7Var.p0, 50, false, null, false);
                        TLRPC.PhotoSize y6 = uf4.y(fc7Var.p0, b1, false, y5, this.e0);
                        if (y6 == y5) {
                            y5 = null;
                        }
                        BitmapDrawable bitmapDrawable3 = fc7Var.I1;
                        TLObject tLObject2 = fc7Var.n0;
                        if (bitmapDrawable3 != null) {
                            imageReceiver6.X(gu5.f(y6, tLObject2), str2, null, null, fc7Var.I1, y6 != null ? y6.size : 0L, null, fc7Var6, fc7.d6(fc7Var.k) ? 2 : 1);
                        } else {
                            String str6 = str2;
                            imageReceiver6.X(gu5.f(y6, tLObject2), str6, z ? null : gu5.f(y5, fc7Var.n0), str6.concat("_b"), null, y6 != null ? y6.size : 0L, null, fc7Var6, fc7.d6(fc7Var.k) ? 2 : 1);
                        }
                        imageReceiver = imageReceiver6;
                        imageReceiver.B0 = false;
                        if (z4) {
                        }
                        if (imageReceiver4.m() != null) {
                        }
                        if (imageReceiver.m() != null) {
                        }
                        if (storyItem3 != 0) {
                        }
                        setPrivacyType(h(fc7Var));
                        if (this.h) {
                        }
                        o();
                        invalidate();
                    }
                    imageReceiver = imageReceiver6;
                } else {
                    ImageReceiver imageReceiver7 = imageReceiver5;
                    imageReceiver7.b0(gu5.g(str3), str2, null, null, fc7Var6, 0);
                    imageReceiver = imageReceiver7;
                }
            } else {
                storyItem3.dialogId = fc7.E0(fc7Var.k);
                Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_emoji_recent).mutate();
                mutate.setColorFilter(new PorterDuffColorFilter(1090519039, PorterDuff.Mode.SRC_IN));
                imageReceiver5.e0(new jp2(new ColorDrawable(-13421773), mutate));
                imageReceiver = imageReceiver5;
            }
            f2 = 1.0f;
            imageReceiver.B0 = false;
            if (z4) {
            }
            if (imageReceiver4.m() != null) {
            }
            if (imageReceiver.m() != null) {
            }
            if (storyItem3 != 0) {
            }
            setPrivacyType(h(fc7Var));
            if (this.h) {
            }
            o();
            invalidate();
        }
        imageReceiver = imageReceiver5;
        f2 = 1.0f;
        imageReceiver.e0(getContext().getDrawable(R.drawable.photo_placeholder_in));
        imageReceiver.B0 = false;
        if (z4) {
        }
        if (imageReceiver4.m() != null) {
        }
        if (imageReceiver.m() != null) {
        }
        if (storyItem3 != 0) {
        }
        setPrivacyType(h(fc7Var));
        if (this.h) {
        }
        o();
        invalidate();
    }

    public final void l(boolean z, boolean z2) {
        if (this.D0 == z) {
            return;
        }
        this.D0 = z;
        if (!z2) {
            this.E0.a(z);
        }
        invalidate();
    }

    public final void m(String str, boolean z) {
        this.J = str;
        this.G = true;
        this.H = false;
        StaticLayout staticLayout = this.I;
        if (staticLayout != null && !staticLayout.getText().toString().equals(str)) {
            this.I = null;
        }
        this.K = z;
    }

    public final void n(float f, float f2) {
        this.k0 = f;
        this.l0 = f2;
        this.m0 = (float) Math.sqrt(Math.pow(getHeight(), 2.0d) + Math.pow(getWidth(), 2.0d));
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration((long) u7f.a(this.m0 * 0.3f, 250.0f, 550.0f));
        duration.setInterpolator(a73.j);
        duration.addUpdateListener(new bca(this, (byte) 10));
        duration.addListener(new o29((Object) this, (byte) 24));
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
            fc7 fc7Var = this.n;
            if (fc7Var == null) {
                setContentDescription(null);
                return;
            }
            TL_stories.StoryItem storyItem2 = fc7Var.l;
            boolean G4 = fc7Var.G4();
            StringBuilder sb = new StringBuilder();
            if (G4 && this.g0) {
                sb.append(wi6.M0(2131754748, null));
            }
            if (!fc7Var.N3()) {
                if (fc7Var.q4()) {
                    M0 = wi6.M0(2131754777, null);
                    P0 = fc7Var.P0();
                } else {
                    if (!fc7.V4(fc7Var.k)) {
                        TLRPC.MessageMedia r1 = fc7.r1(fc7Var.k);
                        if (!((r1 == null || (storyItem = r1.storyItem) == null || (messageMedia = storyItem.media) == null) ? false : fc7.U4(messageMedia.document))) {
                            M02 = wi6.M0(2131753933, null);
                        }
                    }
                    M0 = wi6.M0(2131753918, null);
                    P0 = fc7Var.P0();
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
                    sb.append(wi6.z(i));
                }
                if (G4 && storyItem2 != null) {
                    storyViews = storyItem2.views;
                    if (storyViews != null && storyViews.views_count > 0) {
                        sb.append(", ");
                        sb.append(wi6.G(storyItem2.views.views_count, "Views", new Object[0]));
                    }
                    if (storyItem2.date > 0) {
                        sb.append(", ");
                        sb.append(wi6.a0(null, null, 2131754798, wi6.s(storyItem2.date, false)));
                    }
                }
                setContentDescription(sb.toString());
            }
            M02 = wi6.M0(2131754843, null);
            i = 0;
            if (sb.length() > 0) {
            }
            sb.append(M02);
            if (i > 0) {
            }
            if (G4) {
                storyViews = storyItem2.views;
                if (storyViews != null) {
                    sb.append(", ");
                    sb.append(wi6.G(storyItem2.views.views_count, "Views", new Object[0]));
                }
                if (storyItem2.date > 0) {
                }
            }
            setContentDescription(sb.toString());
        } catch (Exception e) {
            zf4.g(e, true);
            try {
                setContentDescription(null);
            } catch (Exception unused) {
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.U = true;
        CheckBoxBase checkBoxBase = this.S;
        if (checkBoxBase != null) {
            checkBoxBase.l = true;
        }
        if (this.n != null) {
            this.c.H();
            this.b.H();
            this.d.H();
        }
        c1b c1bVar = this.n0;
        if (c1bVar != null) {
            if (c1bVar.i) {
                this.n0 = c1b.e(this);
            } else {
                c1bVar.a(this);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.U = false;
        CheckBoxBase checkBoxBase = this.S;
        if (checkBoxBase != null) {
            checkBoxBase.l = false;
        }
        if (this.n != null) {
            this.c.J();
            this.b.J();
            this.d.J();
        }
        c1b c1bVar = this.n0;
        if (c1bVar != null) {
            c1bVar.b(this);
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
            zf4.g(e, true);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        boolean z = this.e0;
        int i3 = z ? (int) (size * 1.25f) : size;
        if (z && this.r == 1) {
            i3 /= 2;
        }
        setMeasuredDimension(size, i3);
        p();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        kc1 kc1Var = this.w0;
        if (kc1Var == null || !kc1Var.b(motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    public final void p() {
        if (getMeasuredHeight() <= 0 || getMeasuredWidth() <= 0) {
            return;
        }
        fc7 fc7Var = this.n;
        if (fc7Var != null && fc7Var.y2()) {
            if (this.n0 == null) {
                this.n0 = c1b.e(this);
            }
        } else {
            c1b c1bVar = this.n0;
            if (c1bVar != null) {
                c1bVar.b(this);
                this.n0 = null;
            }
        }
    }

    public final boolean q(float f) {
        int i;
        if (this.e0 && this.r < 5) {
            int M = bm.M(26.0f) + ((int) this.Q.c());
            if (this.G) {
                int M2 = bm.M(8.0f);
                StaticLayout staticLayout = this.I;
                i = M2 + (staticLayout != null ? staticLayout.getWidth() : 0) + (this.K ? bm.M(10.0f) : 0);
            } else {
                i = 0;
            }
            if (M + ((M <= 0 || i <= 0) ? 0 : bm.M(8.0f)) + i > f) {
                return true;
            }
        }
        return false;
    }

    public void setGradientView(po4 po4Var) {
        this.s = po4Var;
    }

    public void setHighlightProgress(float f) {
        if (this.V != f) {
            this.V = f;
            invalidate();
        }
    }

    public void setReorder(boolean z) {
        this.y0 = z;
        invalidate();
    }

    public void setSpaced(boolean z) {
        if (this.x != z) {
            this.x = z;
            invalidate();
        }
    }

    public void setStyle(int i) {
        if (this.s0 != i) {
            this.s0 = i;
            if (i == 1) {
                CheckBoxBase checkBoxBase = new CheckBoxBase(21, null, this);
                this.S = checkBoxBase;
                checkBoxBase.h(-1, p0c.ui, p0c.e7);
                this.S.k(true);
                this.S.d(0);
                this.S.e(0, 0, bm.M(24.0f), bm.M(24.0f));
                if (this.U) {
                    this.S.l = true;
                }
                kc1 kc1Var = new kc1(this);
                this.w0 = kc1Var;
                kc1Var.h = new jha(this, (byte) 12);
            }
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.Q == drawable || super.verifyDrawable(drawable);
    }

    public void i() {
    }
}
