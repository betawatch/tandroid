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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class q9c extends FrameLayout implements r18, c6c {
    public ValueAnimator H;
    public TextPaint I;
    public StaticLayout J;
    public xh2 K;
    public final xf0 L;
    public final int M;
    public stb N;
    public final byte O;
    public int P;
    public float Q;
    public eb2 R;
    public boolean S;
    public final ImageReceiver T;
    public ld0 U;
    public final sf7 V;
    public final sf7 W;
    public final float a;
    public TLRPC.WallPaper a0;
    public final float b;
    public long b0;
    public final float c;
    public int c0;
    public final float d;
    public boolean d0;
    public final float e;
    public p9c f;
    public p9c h;
    public float n;
    public final Paint r;
    public final Paint s;
    public final RectF w;
    private final Path x;
    public final f6c y;

    /* JADX WARN: Multi-variable type inference failed */
    public q9c(int i, int i2, f6c f6cVar, Context context) {
        super(context);
        this.a = cm.M(8.0f);
        this.b = cm.M(6.0f);
        this.c = cm.M(4.0f);
        this.d = cm.M(21.0f);
        this.e = cm.M(41.0f);
        this.f = new p9c(this);
        this.n = 1.0f;
        Paint paint = new Paint(1);
        this.r = paint;
        this.s = new Paint(1);
        this.w = new RectF();
        this.x = new Path();
        this.V = new sf7(0, true, false, null);
        this.W = new sf7(0, false, false, null);
        this.O = i2;
        this.M = i;
        this.y = f6cVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.T = imageReceiver;
        imageReceiver.p0(cm.M(8.0f));
        m7c.h(j6c.c5, f6cVar, this);
        xf0 xf0Var = new xf0(context);
        this.L = xf0Var;
        xf0Var.getImageReceiver().E0 = true;
        xf0Var.getImageReceiver().y0 = false;
        xf0Var.getImageReceiver().L(0);
        if (i2 == 0 || i2 == 3 || i2 == 2) {
            addView(xf0Var, zdf.d(28, 28.0f, 81, 0.0f, 0.0f, 0.0f, 12.0f));
        } else {
            addView(xf0Var, zdf.d(36, 36.0f, 81, 0.0f, 0.0f, 0.0f, 12.0f));
        }
        paint.setStrokeWidth(cm.M(2.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(551805923);
    }

    public static Bitmap f(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        float max = Math.max(cm.M(120.0f) / bitmap.getWidth(), cm.M(140.0f) / bitmap.getHeight());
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
        TextPaint textPaint = new TextPaint(v18.M1);
        this.I = textPaint;
        textPaint.setColor(j6c.u0(j6c.If, this.y));
        this.I.setTextSize(cm.M(d()));
        this.I.setTypeface(cm.o());
        int M = cm.M(52.0f);
        byte b = this.O;
        if (b == 3 || b == 4) {
            M = cm.M(77.0f);
        }
        String c = c();
        TextPaint textPaint2 = this.I;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        StaticLayout d = gib.d(c, textPaint2, true, M, 3);
        this.J = d;
        return d;
    }

    public String c() {
        return on6.M0(2131752176, null);
    }

    public int d() {
        return 14;
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.n4) {
            invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        p9c p9cVar;
        p9c p9cVar2;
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
        if (this.n != 1.0f && (p9cVar2 = this.h) != null) {
            p9cVar2.b(canvas, 1.0f);
        }
        float f = this.n;
        if (f != 0.0f) {
            this.f.b(canvas, f);
        }
        if (this.n != 1.0f && (p9cVar = this.h) != null) {
            p9cVar.a(canvas, 1.0f);
        }
        float f2 = this.n;
        if (f2 != 0.0f) {
            this.f.a(canvas, f2);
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
            cm.r(this.N);
            this.L.setVisibility(0);
            if (!this.L.getImageReceiver().x().m0) {
                this.L.getImageReceiver().x().J(0, true, false);
                this.L.getImageReceiver().x().start();
            }
            this.L.animate().scaleX(2.0f).scaleY(2.0f).setDuration(300L).setInterpolator(cm.H).start();
            stb stbVar = new stb(this, (byte) 16);
            this.N = stbVar;
            cm.g3(stbVar, 2500L);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x018f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(xh2 xh2Var, long j, boolean z) {
        long j2;
        p9c p9cVar;
        xh2 xh2Var2;
        long h;
        TLRPC.TL_theme tL_theme;
        TLRPC.Document document;
        a54 a54Var;
        lw5 lw5Var;
        xh2 xh2Var3;
        Drawable rt7Var;
        xh2 xh2Var4;
        int i;
        int i2;
        int i3;
        int i4;
        rt7 rt7Var2;
        a54 a54Var2;
        eb2 eb2Var;
        eb2 eb2Var2;
        boolean z2 = this.K != xh2Var;
        int i5 = this.c0;
        int i6 = xh2Var.c;
        boolean z3 = i5 != i6;
        this.c0 = i6;
        this.K = xh2Var;
        TLRPC.Document e = xh2Var.a.e();
        a54 a54Var3 = xh2Var.a;
        if (a54Var3.d instanceof TLRPC.TL_chatThemeUniqueGift) {
            Long l = (Long) ki2.e(a54Var3.g).r.get(((TLRPC.TL_chatThemeUniqueGift) a54Var3.d).gift.slug);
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
                        this.U = new ld0((f6c) null);
                    }
                    TLObject b2 = ep7.s1(this.M).b2(this.b0);
                    this.U.o(b2);
                    this.T.T(b2, this.U, null);
                } else {
                    this.T.f();
                }
                if (z2) {
                    stb stbVar = this.N;
                    if (stbVar != null) {
                        cm.r(stbVar);
                        this.N = null;
                    }
                    this.L.animate().cancel();
                    this.L.setScaleX(1.0f);
                    this.L.setScaleY(1.0f);
                }
                if (z2) {
                    Drawable f = e != null ? av3.f(e, j6c.W6, 0.2f, null) : null;
                    if (f == null) {
                        m14.k(xh2Var.a.e);
                        f = m14.g(xh2Var.a.e);
                    }
                    this.L.m(qy5.b(e), "50_50", f, null);
                    xh2Var.a.getClass();
                    TLRPC.WallPaper wallPaper = this.a0;
                    boolean z4 = this.S;
                    if (wallPaper != null) {
                        if (z4 && (eb2Var2 = this.R) != null) {
                            eb2Var2.g(this);
                        }
                        eb2 eb2Var3 = new eb2(wallPaper, false, true);
                        this.R = eb2Var3;
                        eb2Var3.b = this;
                        rt7 rt7Var3 = eb2Var3.f;
                        if (rt7Var3 != null) {
                            rt7Var3.t(this);
                        }
                        if (this.S) {
                            this.R.f(this);
                        }
                    } else {
                        if (z4 && (eb2Var = this.R) != null) {
                            eb2Var.g(this);
                        }
                        this.R = null;
                    }
                }
                this.L.setVisibility((xh2Var.a.l() || this.a0 == null) ? 0 : 8);
                if (!z2 || z3) {
                    if (z) {
                        this.n = 1.0f;
                    } else {
                        this.n = 0.0f;
                        this.h = this.f;
                        this.f = new p9c(this);
                        invalidate();
                    }
                    p9cVar = this.f;
                    xh2Var2 = this.K;
                    if (xh2Var2 != null && (a54Var = xh2Var2.a) != null) {
                        z44 z44Var = (z44) a54Var.f.get(xh2Var2.c);
                        int i7 = z44Var.h;
                        if (this.b0 != 0) {
                            i7 = z44Var.k;
                        }
                        Paint paint = p9cVar.c;
                        Paint paint2 = p9cVar.a;
                        Paint paint3 = p9cVar.b;
                        paint.setColor(i7);
                        paint3.setColor(z44Var.i);
                        int u0 = !this.K.a.l() ? j6c.u0(j6c.xi, this.y) : z44Var.j;
                        int alpha = paint2.getAlpha();
                        paint2.setColor(u0);
                        paint2.setAlpha(alpha);
                        xh2 xh2Var5 = this.K;
                        lw5Var = (lw5) xh2Var5.a.f.get(xh2Var5.c);
                        if (lw5Var != null) {
                            z44 z44Var2 = (z44) lw5Var;
                            if (z44Var2.a() != 0) {
                                xh2 xh2Var6 = this.K;
                                int i8 = ((z44) xh2Var6.a.f.get(xh2Var6.c)).d;
                                ArrayList<Integer> arrayList = z44Var2.b(i8).message_colors;
                                if (arrayList.size() > 1) {
                                    int[] iArr = new int[arrayList.size()];
                                    for (int i9 = 0; i9 != arrayList.size(); i9++) {
                                        iArr[i9] = arrayList.get(i9).intValue() | (-16777216);
                                    }
                                    float M = this.c + cm.M(8.0f);
                                    paint3.setShader(new LinearGradient(0.0f, M, 0.0f, M + this.d, iArr, (float[]) null, Shader.TileMode.CLAMP));
                                } else {
                                    paint3.setShader(null);
                                }
                                paint3.setAlpha(v18.d4);
                                xh2Var4 = this.K;
                                if (xh2Var4 != null) {
                                    if (i8 >= 0) {
                                        TLRPC.WallPaperSettings wallPaperSettings = z44Var2.b(i8).wallpaper.settings;
                                        int i10 = wallPaperSettings.background_color;
                                        int i11 = wallPaperSettings.second_background_color;
                                        int i12 = wallPaperSettings.third_background_color;
                                        i4 = wallPaperSettings.fourth_background_color;
                                        i = i10;
                                        i2 = i11;
                                        i3 = i12;
                                    } else {
                                        i = 0;
                                        i2 = 0;
                                        i3 = 0;
                                        i4 = 0;
                                    }
                                    int i13 = i;
                                    if (i2 != 0) {
                                        rt7Var2 = new rt7(false, i13, i2, i3, i4);
                                        this.P = rt7Var2.f();
                                    } else {
                                        rt7 rt7Var4 = new rt7(false, i, i13, i13, i);
                                        this.P = -16777216;
                                        rt7Var2 = rt7Var4;
                                    }
                                    xh2Var4 = this.K;
                                    xh2Var4.b = rt7Var2;
                                }
                                p9cVar.d = xh2Var4.b;
                                invalidate();
                            }
                        }
                        xh2 xh2Var7 = this.K;
                        z44 z44Var3 = (z44) xh2Var7.a.f.get(xh2Var7.c);
                        xh2Var3 = this.K;
                        if (xh2Var3 != null) {
                            xh2Var4 = xh2Var3;
                        } else {
                            int i14 = z44Var3.k;
                            int i15 = z44Var3.l;
                            int i16 = z44Var3.m;
                            int i17 = z44Var3.n;
                            if (z44Var3.a.i(false) != null) {
                                if (i15 != 0) {
                                    rt7 rt7Var5 = new rt7(false, i14, i15, i16, i17);
                                    this.P = rt7Var5.f();
                                    rt7Var = rt7Var5;
                                } else {
                                    Drawable rt7Var6 = new rt7(false, i14, i14, i14, i14);
                                    this.P = -16777216;
                                    rt7Var = rt7Var6;
                                }
                            } else if (i14 != 0) {
                                rt7Var = i15 != 0 ? new rt7(false, i14, i15, i16, i17) : new ColorDrawable(i14);
                            } else {
                                i6c i6cVar = z44Var3.a;
                                if (i6cVar == null || (i6cVar.T <= 0 && i6cVar.c == null)) {
                                    a54 a54Var4 = this.K.a;
                                    if (a54Var4 == null || !a54Var4.l()) {
                                        rt7Var = new rt7(false, -2368069, -9722489, -2762611, -7817084);
                                    }
                                    rt7Var = null;
                                } else {
                                    float M2 = cm.M(112.0f);
                                    float M3 = cm.M(134.0f);
                                    i6c i6cVar2 = z44Var3.a;
                                    Bitmap g1 = cm.g1(M2, M3, i6cVar2.c, i6cVar2.b, i6cVar2.T);
                                    if (g1 != null) {
                                        BitmapDrawable bitmapDrawable = new BitmapDrawable(g1);
                                        bitmapDrawable.setFilterBitmap(true);
                                        rt7Var = bitmapDrawable;
                                    }
                                    rt7Var = null;
                                }
                            }
                            xh2Var4 = this.K;
                            xh2Var4.b = rt7Var;
                        }
                        p9cVar.d = xh2Var4.b;
                        invalidate();
                    }
                    h = xh2Var.a.h(this.c0);
                    a54 a54Var5 = xh2Var.a;
                    int i18 = this.c0;
                    if (h == 0) {
                        TLRPC.WallPaper j3 = a54Var5.j(i18);
                        if (j3 != null) {
                            xh2Var.a.p(this.c0, new bg(this, h, xh2Var, j3.settings.intensity));
                        }
                    } else {
                        SparseArray sparseArray = a54Var5.i(i18).e0;
                        h6c h6cVar = sparseArray != null ? (h6c) sparseArray.get(((z44) xh2Var.a.f.get(this.c0)).e) : null;
                        if (h6cVar != null && (tL_theme = h6cVar.r) != null && tL_theme.settings.size() > 0) {
                            TLRPC.WallPaper wallPaper2 = h6cVar.r.settings.get(0).wallpaper;
                            if (wallPaper2 != null && (document = wallPaper2.document) != null) {
                                qy5 c = qy5.c(kj4.x(document.thumbs, v18.E1, false, null, false), document);
                                ImageReceiver imageReceiver = new ImageReceiver(null);
                                imageReceiver.C1 = false;
                                imageReceiver.c0(c, "120_140", null, null, null, 1);
                                imageReceiver.k1 = new xj8((Object) this, (Object) xh2Var, (Object) wallPaper2, (byte) 18);
                                py5.z().J(imageReceiver, null);
                            }
                        } else if (h6cVar != null && h6cVar.r == null) {
                            int i19 = (int) (h6cVar.p * 100.0f);
                            Drawable drawable = xh2Var.b;
                            if (drawable instanceof rt7) {
                                rt7 rt7Var7 = (rt7) drawable;
                                rt7Var7.v(i19, rt7Var7.t);
                            }
                            ki2.s.b(new e59((Object) this, (Object) xh2Var, i19, (byte) 29));
                        }
                    }
                }
                if (!z) {
                    this.L.animate().cancel();
                    this.L.setScaleX(1.0f);
                    this.L.setScaleY(1.0f);
                    cm.r(this.N);
                    if (this.L.getImageReceiver().x() != null) {
                        this.L.getImageReceiver().x().stop();
                        this.L.getImageReceiver().x().J(0, false, false);
                    }
                }
                a54Var2 = this.K.a;
                if (a54Var2 != null || a54Var2.l()) {
                    setContentDescription(on6.M0(2131752176, null));
                }
                r7c r7cVar = this.K.a.c;
                if (r7cVar != null && (str = r7cVar.b) == null) {
                    str = r7cVar.a;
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
        this.L.setVisibility((xh2Var.a.l() || this.a0 == null) ? 0 : 8);
        if (!z2) {
        }
        if (z) {
        }
        p9cVar = this.f;
        xh2Var2 = this.K;
        if (xh2Var2 != null) {
            z44 z44Var4 = (z44) a54Var.f.get(xh2Var2.c);
            int i72 = z44Var4.h;
            if (this.b0 != 0) {
            }
            Paint paint4 = p9cVar.c;
            Paint paint22 = p9cVar.a;
            Paint paint32 = p9cVar.b;
            paint4.setColor(i72);
            paint32.setColor(z44Var4.i);
            if (!this.K.a.l()) {
            }
            int alpha2 = paint22.getAlpha();
            paint22.setColor(u0);
            paint22.setAlpha(alpha2);
            xh2 xh2Var52 = this.K;
            lw5Var = (lw5) xh2Var52.a.f.get(xh2Var52.c);
            if (lw5Var != null) {
            }
            xh2 xh2Var72 = this.K;
            z44 z44Var32 = (z44) xh2Var72.a.f.get(xh2Var72.c);
            xh2Var3 = this.K;
            if (xh2Var3 != null) {
            }
            p9cVar.d = xh2Var4.b;
            invalidate();
        }
        h = xh2Var.a.h(this.c0);
        a54 a54Var52 = xh2Var.a;
        int i182 = this.c0;
        if (h == 0) {
        }
        if (!z) {
        }
        a54Var2 = this.K.a;
        if (a54Var2 != null) {
        }
        setContentDescription(on6.M0(2131752176, null));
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
            ofFloat.addUpdateListener(new grb(this, (byte) 8));
            this.H.addListener(new tsa((byte) 6, this, z));
            this.H.setDuration(250L);
            this.H.start();
        }
        this.d0 = z;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v18.e().b(this, v18.n4);
        this.S = true;
        eb2 eb2Var = this.R;
        if (eb2Var != null) {
            eb2Var.f(this);
        }
        this.T.H();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v18.e().n(this, v18.n4);
        this.S = false;
        eb2 eb2Var = this.R;
        if (eb2Var != null) {
            eb2Var.g(this);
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
            int M = cm.M(b == 0 ? 77.0f : 83.0f);
            int size2 = View.MeasureSpec.getSize(i2);
            if (size2 == 0) {
                size2 = (int) (M * 1.35f);
            }
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        xf0 xf0Var = this.L;
        xf0Var.setPivotY(xf0Var.getMeasuredHeight());
        xf0Var.setPivotX(xf0Var.getMeasuredWidth() / 2.0f);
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
        int i2 = j6c.c5;
        f6c f6cVar = this.y;
        this.s.setColor(j6c.u0(i2, f6cVar));
        TextPaint textPaint = this.I;
        if (textPaint != null) {
            textPaint.setColor(j6c.u0(j6c.If, f6cVar));
        }
        invalidate();
    }

    public void setFallbackWallpaper(TLRPC.WallPaper wallPaper) {
        if (this.a0 != wallPaper) {
            this.a0 = wallPaper;
            xh2 xh2Var = this.K;
            if (xh2Var != null) {
                this.K = null;
                g(xh2Var, 0L, false);
            }
        }
    }

    @Override // c6c
    public final void updateColors() {
        f6c f6cVar = this.y;
        try {
            this.s.setColor(j6c.u0(j6c.c5, f6cVar));
            TextPaint textPaint = this.I;
            if (textPaint != null) {
                textPaint.setColor(j6c.u0(j6c.If, f6cVar));
            }
            invalidate();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
