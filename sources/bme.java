// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class bme extends FrameLayout implements uv7, tie {
    public ValueAnimator H;
    public TextPaint I;
    public StaticLayout J;
    public gg2 K;
    public final cg0 L;
    public final int M;
    public ghb N;
    public final byte O;
    public int P;
    public float Q;
    public v92 R;
    public boolean S;
    public final ImageReceiver T;
    public sd0 U;
    public final x97 V;
    public final x97 W;
    public final float a;
    public s1d a0;
    public final float b;
    public long b0;
    public final float c;
    public int c0;
    public final float d;
    public boolean d0;
    public final float e;
    public qq f;
    public qq h;
    public float n;
    public final Paint r;
    public final Paint s;
    public final RectF w;
    private final Path x;
    public final wie y;

    /* JADX WARN: Multi-variable type inference failed */
    public bme(int i, int i2, wie wieVar, Context context) {
        super(context);
        this.a = nm.M(8.0f);
        this.b = nm.M(6.0f);
        this.c = nm.M(4.0f);
        this.d = nm.M(21.0f);
        this.e = nm.M(41.0f);
        this.f = new qq(this);
        this.n = 1.0f;
        Paint paint = new Paint(1);
        this.r = paint;
        this.s = new Paint(1);
        this.w = new RectF();
        this.x = new Path();
        this.V = new x97(0, true, false, null);
        this.W = new x97(0, false, false, null);
        this.O = i2;
        this.M = i;
        this.y = wieVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.T = imageReceiver;
        imageReceiver.o0(nm.M(8.0f));
        cke.h(aje.c5, wieVar, this);
        cg0 cg0Var = new cg0(context);
        this.L = cg0Var;
        cg0Var.getImageReceiver().E0 = true;
        cg0Var.getImageReceiver().y0 = false;
        cg0Var.getImageReceiver().L(0);
        if (i2 == 0 || i2 == 3 || i2 == 2) {
            addView(cg0Var, nqh.d(28, 28.0f, 81, 0.0f, 0.0f, 0.0f, 12.0f));
        } else {
            addView(cg0Var, nqh.d(36, 36.0f, 81, 0.0f, 0.0f, 0.0f, 12.0f));
        }
        paint.setStrokeWidth(nm.M(2.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(551805923);
    }

    public static Bitmap f(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        float max = Math.max(nm.M(120.0f) / bitmap.getWidth(), nm.M(140.0f) / bitmap.getHeight());
        if (bitmap.getWidth() <= 0 || bitmap.getHeight() <= 0 || Math.abs(max - 1.0f) < 0.0125f) {
            return bitmap;
        }
        int width = (int) (bitmap.getWidth() * max);
        int height = (int) (bitmap.getHeight() * max);
        return (height <= 0 || width <= 0) ? bitmap : Bitmap.createScaledBitmap(bitmap, width, height, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public StaticLayout getNoThemeStaticLayout() {
        StaticLayout staticLayout = this.J;
        if (staticLayout != null) {
            return staticLayout;
        }
        TextPaint textPaint = new TextPaint(yv7.M1);
        this.I = textPaint;
        textPaint.setColor(aje.u0(aje.If, this.y));
        this.I.setTextSize(nm.M(d()));
        this.I.setTypeface(nm.o());
        int M = nm.M(52.0f);
        byte b = this.O;
        if (b == 3 || b == 4) {
            M = nm.M(77.0f);
        }
        String c = c();
        TextPaint textPaint2 = this.I;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        StaticLayout d = t8b.d(c, textPaint2, true, M, 3);
        this.J = d;
        return d;
    }

    public String c() {
        return ki6.M0(2131752141, null);
    }

    public int d() {
        return 14;
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.r4) {
            invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        qq qqVar;
        qq qqVar2;
        if (this.K == null) {
            super.dispatchDraw(canvas);
            return;
        }
        if (this.R != null) {
            canvas.save();
            canvas.clipPath(this.x);
            this.R.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            this.R.draw(canvas);
            canvas.restore();
        }
        if (this.n != 1.0f && (qqVar2 = this.h) != null) {
            qqVar2.f(canvas, 1.0f);
        }
        float f = this.n;
        if (f != 0.0f) {
            this.f.f(canvas, f);
        }
        if (this.n != 1.0f && (qqVar = this.h) != null) {
            qqVar.e(canvas, 1.0f);
        }
        float f2 = this.n;
        if (f2 != 0.0f) {
            this.f.e(canvas, f2);
        }
        float f3 = this.n;
        if (f3 != 1.0f) {
            float f4 = f3 + 0.10666667f;
            this.n = f4;
            if (f4 >= 1.0f) {
                this.n = 1.0f;
            }
            invalidate();
        }
        super.dispatchDraw(canvas);
    }

    public final void e() {
        if (this.L.getImageReceiver().x() != null) {
            nm.r(this.N);
            this.L.setVisibility(0);
            if (!this.L.getImageReceiver().x().m0) {
                this.L.getImageReceiver().x().J(0, true, false);
                this.L.getImageReceiver().x().start();
            }
            this.L.animate().scaleX(2.0f).scaleY(2.0f).setDuration(300L).setInterpolator(nm.H).start();
            ghb ghbVar = new ghb(this, (byte) 22);
            this.N = ghbVar;
            nm.i3(ghbVar, 2500L);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x03bb  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0195  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(gg2 gg2Var, long j, boolean z) {
        long j2;
        qq qqVar;
        gg2 gg2Var2;
        long i;
        TLRPC.TL_theme tL_theme;
        TLRPC.Document document;
        x24 x24Var;
        ur5 ur5Var;
        gg2 gg2Var3;
        Drawable wn7Var;
        gg2 gg2Var4;
        int i2;
        int i3;
        int i4;
        int i5;
        wn7 wn7Var2;
        x24 x24Var2;
        v92 v92Var;
        v92 v92Var2;
        byte b = 0;
        boolean z2 = this.K != gg2Var;
        int i6 = this.c0;
        int i7 = gg2Var.c;
        boolean z3 = i6 != i7;
        this.c0 = i7;
        this.K = gg2Var;
        TLRPC.Document e = gg2Var.a.e();
        x24 x24Var3 = gg2Var.a;
        if (x24Var3.d instanceof wwb) {
            Long l = (Long) sg2.e(x24Var3.g).r.get(((wwb) x24Var3.d).gift.slug);
            if (l != null) {
                j2 = l.longValue();
                this.b0 = j2;
                if (j == j2) {
                    this.b0 = 0L;
                    j2 = 0;
                }
                String str = null;
                if (j2 == 0) {
                    if (this.U == null) {
                        this.U = new sd0((wie) null);
                    }
                    TLObject f2 = gj7.w1(this.M).f2(this.b0);
                    this.U.q(f2);
                    this.T.S(f2, this.U, null);
                } else {
                    this.T.f();
                }
                if (z2) {
                    ghb ghbVar = this.N;
                    if (ghbVar != null) {
                        nm.r(ghbVar);
                        this.N = null;
                    }
                    this.L.animate().cancel();
                    this.L.setScaleX(1.0f);
                    this.L.setScaleY(1.0f);
                }
                if (z2) {
                    Drawable f = e != null ? at3.f(e, aje.W6, 0.2f, null) : null;
                    if (f == null) {
                        nz3.k(gg2Var.a.e);
                        f = nz3.g(gg2Var.a.e);
                    }
                    this.L.m(yt5.b(e), "50_50", f, null);
                    gg2Var.a.getClass();
                    s1d s1dVar = this.a0;
                    boolean z4 = this.S;
                    if (s1dVar != null) {
                        if (z4 && (v92Var2 = this.R) != null) {
                            v92Var2.g(this);
                        }
                        v92 v92Var3 = new v92(s1dVar, false, true);
                        this.R = v92Var3;
                        v92Var3.b = this;
                        wn7 wn7Var3 = v92Var3.f;
                        if (wn7Var3 != null) {
                            wn7Var3.t(this);
                        }
                        if (this.S) {
                            this.R.f(this);
                        }
                    } else {
                        if (z4 && (v92Var = this.R) != null) {
                            v92Var.g(this);
                        }
                        this.R = null;
                    }
                }
                this.L.setVisibility((gg2Var.a.m() || this.a0 == null) ? 0 : 8);
                if (!z2 || z3) {
                    if (z) {
                        this.n = 1.0f;
                    } else {
                        this.n = 0.0f;
                        this.h = this.f;
                        this.f = new qq(this);
                        invalidate();
                    }
                    qqVar = this.f;
                    gg2Var2 = this.K;
                    if (gg2Var2 != null && (x24Var = gg2Var2.a) != null) {
                        w24 w24Var = (w24) x24Var.f.get(gg2Var2.c);
                        int i8 = w24Var.h;
                        if (this.b0 != 0) {
                            i8 = w24Var.k;
                        }
                        Paint paint = (Paint) qqVar.c;
                        Paint paint2 = (Paint) qqVar.a;
                        Paint paint3 = (Paint) qqVar.b;
                        paint.setColor(i8);
                        paint3.setColor(w24Var.i);
                        int u0 = !this.K.a.m() ? aje.u0(aje.xi, this.y) : w24Var.j;
                        int alpha = paint2.getAlpha();
                        paint2.setColor(u0);
                        paint2.setAlpha(alpha);
                        gg2 gg2Var5 = this.K;
                        ur5Var = (ur5) gg2Var5.a.f.get(gg2Var5.c);
                        if (ur5Var != null) {
                            w24 w24Var2 = (w24) ur5Var;
                            if (w24Var2.a() != 0) {
                                gg2 gg2Var6 = this.K;
                                int i9 = ((w24) gg2Var6.a.f.get(gg2Var6.c)).d;
                                ArrayList<Integer> arrayList = w24Var2.b(i9).message_colors;
                                if (arrayList.size() > 1) {
                                    int[] iArr = new int[arrayList.size()];
                                    for (int i10 = 0; i10 != arrayList.size(); i10++) {
                                        iArr[i10] = arrayList.get(i10).intValue() | (-16777216);
                                    }
                                    float M = this.c + nm.M(8.0f);
                                    paint3.setShader(new LinearGradient(0.0f, M, 0.0f, M + this.d, iArr, (float[]) null, Shader.TileMode.CLAMP));
                                } else {
                                    paint3.setShader(null);
                                }
                                paint3.setAlpha(yv7.d4);
                                gg2Var4 = this.K;
                                if (gg2Var4 != null) {
                                    if (i9 >= 0) {
                                        t1d t1dVar = w24Var2.b(i9).wallpaper.settings;
                                        int i11 = t1dVar.background_color;
                                        int i12 = t1dVar.second_background_color;
                                        int i13 = t1dVar.third_background_color;
                                        i5 = t1dVar.fourth_background_color;
                                        i2 = i11;
                                        i3 = i12;
                                        i4 = i13;
                                    } else {
                                        i2 = 0;
                                        i3 = 0;
                                        i4 = 0;
                                        i5 = 0;
                                    }
                                    int i14 = i2;
                                    if (i3 != 0) {
                                        wn7Var2 = new wn7(false, i14, i3, i4, i5);
                                        this.P = wn7Var2.f();
                                    } else {
                                        wn7 wn7Var4 = new wn7(false, i2, i14, i14, i2);
                                        this.P = -16777216;
                                        wn7Var2 = wn7Var4;
                                    }
                                    gg2Var4 = this.K;
                                    gg2Var4.b = wn7Var2;
                                }
                                qqVar.d = gg2Var4.b;
                                invalidate();
                            }
                        }
                        gg2 gg2Var7 = this.K;
                        w24 w24Var3 = (w24) gg2Var7.a.f.get(gg2Var7.c);
                        gg2Var3 = this.K;
                        if (gg2Var3 != null) {
                            gg2Var4 = gg2Var3;
                        } else {
                            int i15 = w24Var3.k;
                            int i16 = w24Var3.l;
                            int i17 = w24Var3.m;
                            int i18 = w24Var3.n;
                            if (w24Var3.a.i(false) != null) {
                                if (i16 != 0) {
                                    wn7 wn7Var5 = new wn7(false, i15, i16, i17, i18);
                                    this.P = wn7Var5.f();
                                    wn7Var = wn7Var5;
                                } else {
                                    Drawable wn7Var6 = new wn7(false, i15, i15, i15, i15);
                                    this.P = -16777216;
                                    wn7Var = wn7Var6;
                                }
                            } else if (i15 != 0) {
                                wn7Var = i16 != 0 ? new wn7(false, i15, i16, i17, i18) : new ColorDrawable(i15);
                            } else {
                                zie zieVar = w24Var3.a;
                                if (zieVar == null || (zieVar.T <= 0 && zieVar.c == null)) {
                                    x24 x24Var4 = this.K.a;
                                    if (x24Var4 == null || !x24Var4.m()) {
                                        wn7Var = new wn7(false, -2368069, -9722489, -2762611, -7817084);
                                    }
                                    wn7Var = null;
                                } else {
                                    float M2 = nm.M(112.0f);
                                    float M3 = nm.M(134.0f);
                                    zie zieVar2 = w24Var3.a;
                                    Bitmap h1 = nm.h1(M2, M3, zieVar2.c, zieVar2.b, zieVar2.T);
                                    if (h1 != null) {
                                        BitmapDrawable bitmapDrawable = new BitmapDrawable(h1);
                                        bitmapDrawable.setFilterBitmap(true);
                                        wn7Var = bitmapDrawable;
                                    }
                                    wn7Var = null;
                                }
                            }
                            gg2Var4 = this.K;
                            gg2Var4.b = wn7Var;
                        }
                        qqVar.d = gg2Var4.b;
                        invalidate();
                    }
                    i = gg2Var.a.i(this.c0);
                    x24 x24Var5 = gg2Var.a;
                    int i19 = this.c0;
                    if (i == 0) {
                        s1d k = x24Var5.k(i19);
                        if (k != null) {
                            gg2Var.a.q(this.c0, new xg(this, i, gg2Var, k.settings.intensity));
                        }
                    } else {
                        SparseArray sparseArray = x24Var5.j(i19).e0;
                        yie yieVar = sparseArray != null ? (yie) sparseArray.get(((w24) gg2Var.a.f.get(this.c0)).e) : null;
                        if (yieVar != null && (tL_theme = yieVar.r) != null && tL_theme.settings.size() > 0) {
                            s1d s1dVar2 = yieVar.r.settings.get(0).wallpaper;
                            if (s1dVar2 != null && (document = s1dVar2.document) != null) {
                                yt5 c = yt5.c(og4.y(document.thumbs, yv7.E1, false, null, false), document);
                                ImageReceiver imageReceiver = new ImageReceiver(null);
                                imageReceiver.C1 = false;
                                imageReceiver.b0(c, "120_140", null, null, null, 1);
                                imageReceiver.k1 = new bd8((Object) this, (Object) gg2Var, (Object) s1dVar2, (byte) 18);
                                xt5.z().J(imageReceiver, null);
                            }
                        } else if (yieVar != null && yieVar.r == null) {
                            int i20 = (int) (yieVar.p * 100.0f);
                            Drawable drawable = gg2Var.b;
                            if (drawable instanceof wn7) {
                                wn7 wn7Var7 = (wn7) drawable;
                                wn7Var7.v(i20, wn7Var7.t);
                            }
                            sg2.s.b(new ame(this, gg2Var, i20, b));
                        }
                    }
                }
                if (!z) {
                    this.L.animate().cancel();
                    this.L.setScaleX(1.0f);
                    this.L.setScaleY(1.0f);
                    nm.r(this.N);
                    if (this.L.getImageReceiver().x() != null) {
                        this.L.getImageReceiver().x().stop();
                        this.L.getImageReceiver().x().J(0, false, false);
                    }
                }
                x24Var2 = this.K.a;
                if (x24Var2 != null || x24Var2.m()) {
                    setContentDescription(ki6.M0(2131752141, null));
                }
                hke hkeVar = this.K.a.c;
                if (hkeVar != null && (str = hkeVar.b) == null) {
                    str = hkeVar.a;
                }
                setContentDescription(str);
                return;
            }
        }
        j2 = 0;
        this.b0 = j2;
        if (j == j2) {
        }
        String str2 = null;
        if (j2 == 0) {
        }
        if (z2) {
        }
        if (z2) {
        }
        this.L.setVisibility((gg2Var.a.m() || this.a0 == null) ? 0 : 8);
        if (!z2) {
        }
        if (z) {
        }
        qqVar = this.f;
        gg2Var2 = this.K;
        if (gg2Var2 != null) {
            w24 w24Var4 = (w24) x24Var.f.get(gg2Var2.c);
            int i82 = w24Var4.h;
            if (this.b0 != 0) {
            }
            Paint paint4 = (Paint) qqVar.c;
            Paint paint22 = (Paint) qqVar.a;
            Paint paint32 = (Paint) qqVar.b;
            paint4.setColor(i82);
            paint32.setColor(w24Var4.i);
            if (!this.K.a.m()) {
            }
            int alpha2 = paint22.getAlpha();
            paint22.setColor(u0);
            paint22.setAlpha(alpha2);
            gg2 gg2Var52 = this.K;
            ur5Var = (ur5) gg2Var52.a.f.get(gg2Var52.c);
            if (ur5Var != null) {
            }
            gg2 gg2Var72 = this.K;
            w24 w24Var32 = (w24) gg2Var72.a.f.get(gg2Var72.c);
            gg2Var3 = this.K;
            if (gg2Var3 != null) {
            }
            qqVar.d = gg2Var4.b;
            invalidate();
        }
        i = gg2Var.a.i(this.c0);
        x24 x24Var52 = gg2Var.a;
        int i192 = this.c0;
        if (i == 0) {
        }
        if (!z) {
        }
        x24Var2 = this.K.a;
        if (x24Var2 != null) {
        }
        setContentDescription(ki6.M0(2131752141, null));
    }

    public final void h(boolean z, boolean z2) {
        if (!z2) {
            ValueAnimator valueAnimator = this.H;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.d0 = z;
            this.Q = z ? 1.0f : 0.0f;
            invalidate();
            return;
        }
        if (this.d0 != z) {
            float f = this.Q;
            ValueAnimator valueAnimator2 = this.H;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f, z ? 1.0f : 0.0f);
            this.H = ofFloat;
            ofFloat.addUpdateListener(new ogb(this, (byte) 10));
            this.H.addListener(new bpa(this, z, (byte) 5));
            this.H.setDuration(250L);
            this.H.start();
        }
        this.d0 = z;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yv7.e().b(this, yv7.r4);
        this.S = true;
        v92 v92Var = this.R;
        if (v92Var != null) {
            v92Var.f(this);
        }
        this.T.H();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yv7.e().n(this, yv7.r4);
        this.S = false;
        v92 v92Var = this.R;
        if (v92Var != null) {
            v92Var.g(this);
        }
        this.T.J();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        accessibilityNodeInfo.setSelected(this.d0);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.O;
        if (b == 1 || b == 4) {
            int size = View.MeasureSpec.getSize(i);
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) (size * 1.2f), TLObject.FLAG_30));
        } else {
            int M = nm.M(b == 0 ? 77.0f : 83.0f);
            int size2 = View.MeasureSpec.getSize(i2);
            if (size2 == 0) {
                size2 = (int) (M * 1.35f);
            }
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        cg0 cg0Var = this.L;
        cg0Var.setPivotY(cg0Var.getMeasuredHeight());
        cg0Var.setPivotX(cg0Var.getMeasuredWidth() / 2.0f);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i == i3 && i2 == i4) {
            return;
        }
        float f = this.c;
        RectF rectF = this.w;
        rectF.set(f, f, i - f, i2 - f);
        this.x.reset();
        Path path = this.x;
        float f2 = this.b;
        path.addRoundRect(rectF, f2, f2, Path.Direction.CW);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        int i2 = aje.c5;
        wie wieVar = this.y;
        this.s.setColor(aje.u0(i2, wieVar));
        TextPaint textPaint = this.I;
        if (textPaint != null) {
            textPaint.setColor(aje.u0(aje.If, wieVar));
        }
        invalidate();
    }

    public void setFallbackWallpaper(s1d s1dVar) {
        if (this.a0 != s1dVar) {
            this.a0 = s1dVar;
            gg2 gg2Var = this.K;
            if (gg2Var != null) {
                this.K = null;
                g(gg2Var, 0L, false);
            }
        }
    }

    @Override // tie
    public final void updateColors() {
        wie wieVar = this.y;
        try {
            this.s.setColor(aje.u0(aje.c5, wieVar));
            TextPaint textPaint = this.I;
            if (textPaint != null) {
                textPaint.setColor(aje.u0(aje.If, wieVar));
            }
            invalidate();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
    }
}
