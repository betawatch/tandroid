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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public class jzb extends FrameLayout implements nu7, bwb {
    public ValueAnimator E;
    public TextPaint F;
    public StaticLayout G;
    public lg2 H;
    public final lf0 I;
    public final int J;
    public hub K;
    public final byte L;
    public int M;
    public float N;
    public ba2 O;
    public boolean P;
    public final ImageReceiver Q;
    public zc0 R;
    public final b97 S;
    public final b97 T;
    public TLRPC.WallPaper U;
    public long V;
    public int W;
    public final float a;
    public boolean a0;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public izb f;
    public izb h;
    public float n;
    public final Paint r;
    public final Paint s;
    public final RectF w;
    private final Path x;
    public final ewb y;

    /* JADX WARN: Multi-variable type inference failed */
    public jzb(int i, int i2, ewb ewbVar, Context context) {
        super(context);
        this.a = am.M(8.0f);
        this.b = am.M(6.0f);
        this.c = am.M(4.0f);
        this.d = am.M(21.0f);
        this.e = am.M(41.0f);
        this.f = new izb(this);
        this.n = 1.0f;
        Paint paint = new Paint(1);
        this.r = paint;
        this.s = new Paint(1);
        this.w = new RectF();
        this.x = new Path();
        this.S = new b97(0, true, false, null);
        this.T = new b97(0, false, false, null);
        this.L = i2;
        this.J = i;
        this.y = ewbVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.Q = imageReceiver;
        imageReceiver.q0(am.M(8.0f));
        hxb.h(jwb.i5, ewbVar, this);
        lf0 lf0Var = new lf0(context);
        this.I = lf0Var;
        lf0Var.getImageReceiver().B0 = true;
        lf0Var.getImageReceiver().v0 = false;
        lf0Var.getImageReceiver().M(0);
        if (i2 == 0 || i2 == 3 || i2 == 2) {
            addView(lf0Var, b1f.d(28, 28.0f, 81, 0.0f, 0.0f, 0.0f, 12.0f));
        } else {
            addView(lf0Var, b1f.d(36, 36.0f, 81, 0.0f, 0.0f, 0.0f, 12.0f));
        }
        paint.setStrokeWidth(am.M(2.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(551805923);
    }

    public static Bitmap f(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        float max = Math.max(am.M(120.0f) / bitmap.getWidth(), am.M(140.0f) / bitmap.getHeight());
        if (bitmap.getWidth() <= 0 || bitmap.getHeight() <= 0 || Math.abs(max - 1.0f) < 0.0125f) {
            return bitmap;
        }
        int width = (int) (bitmap.getWidth() * max);
        int height = (int) (bitmap.getHeight() * max);
        return (height <= 0 || width <= 0) ? bitmap : Bitmap.createScaledBitmap(bitmap, width, height, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public StaticLayout getNoThemeStaticLayout() {
        StaticLayout staticLayout = this.G;
        if (staticLayout != null) {
            return staticLayout;
        }
        TextPaint textPaint = new TextPaint(ru7.M1);
        this.F = textPaint;
        textPaint.setColor(jwb.w0(jwb.Of, this.y));
        this.F.setTextSize(am.M(d()));
        this.F.setTypeface(am.o());
        int M = am.M(52.0f);
        byte b = this.L;
        if (b == 3 || b == 4) {
            M = am.M(77.0f);
        }
        String c = c();
        TextPaint textPaint2 = this.F;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        StaticLayout d = u8b.d(c, textPaint2, true, M, 3);
        this.G = d;
        return d;
    }

    public String c() {
        return jh6.M0(2131752176, null);
    }

    public int d() {
        return 14;
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.n4) {
            invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        izb izbVar;
        izb izbVar2;
        if (this.H == null) {
            super.dispatchDraw(canvas);
            return;
        }
        if (this.O != null) {
            canvas.save();
            canvas.clipPath(this.x);
            this.O.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            this.O.draw(canvas);
            canvas.restore();
        }
        if (this.n != 1.0f && (izbVar2 = this.h) != null) {
            izbVar2.b(canvas, 1.0f);
        }
        float f = this.n;
        if (f != 0.0f) {
            this.f.b(canvas, f);
        }
        if (this.n != 1.0f && (izbVar = this.h) != null) {
            izbVar.a(canvas, 1.0f);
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
        if (this.I.getImageReceiver().y() != null) {
            am.r(this.K);
            this.I.setVisibility(0);
            if (!this.I.getImageReceiver().y().l0) {
                this.I.getImageReceiver().y().J(0, true, false);
                this.I.getImageReceiver().y().start();
            }
            this.I.animate().scaleX(2.0f).scaleY(2.0f).setDuration(300L).setInterpolator(am.H).start();
            hub hubVar = new hub(this, (byte) 7);
            this.K = hubVar;
            am.g3(hubVar, 2500L);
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
    public final void g(lg2 lg2Var, long j, boolean z) {
        long j2;
        izb izbVar;
        lg2 lg2Var2;
        long h;
        TLRPC.TL_theme tL_theme;
        TLRPC.Document document;
        p14 p14Var;
        tq5 tq5Var;
        lg2 lg2Var3;
        Drawable xm7Var;
        lg2 lg2Var4;
        int i;
        int i2;
        int i3;
        int i4;
        xm7 xm7Var2;
        p14 p14Var2;
        ba2 ba2Var;
        ba2 ba2Var2;
        boolean z2 = this.H != lg2Var;
        int i5 = this.W;
        int i6 = lg2Var.c;
        boolean z3 = i5 != i6;
        this.W = i6;
        this.H = lg2Var;
        TLRPC.Document e = lg2Var.a.e();
        p14 p14Var3 = lg2Var.a;
        if (p14Var3.d instanceof TLRPC.TL_chatThemeUniqueGift) {
            Long l = (Long) yg2.e(p14Var3.g).r.get(((TLRPC.TL_chatThemeUniqueGift) p14Var3.d).gift.slug);
            if (l != null) {
                j2 = l.longValue();
                this.V = j2;
                if (j == j2) {
                    this.V = 0L;
                    j2 = 0;
                }
                String str = null;
                if (j2 == 0) {
                    if (this.R == null) {
                        this.R = new zc0((ewb) null);
                    }
                    TLObject b2 = li7.s1(this.J).b2(this.V);
                    this.R.o(b2);
                    this.Q.U(b2, this.R, null);
                } else {
                    this.Q.f();
                }
                if (z2) {
                    hub hubVar = this.K;
                    if (hubVar != null) {
                        am.r(hubVar);
                        this.K = null;
                    }
                    this.I.animate().cancel();
                    this.I.setScaleX(1.0f);
                    this.I.setScaleY(1.0f);
                }
                if (z2) {
                    Drawable f = e != null ? ur3.f(e, jwb.c7, 0.2f, null) : null;
                    if (f == null) {
                        ay3.k(lg2Var.a.e);
                        f = ay3.g(lg2Var.a.e);
                    }
                    this.I.n(vs5.b(e), "50_50", f, null);
                    lg2Var.a.getClass();
                    TLRPC.WallPaper wallPaper = this.U;
                    boolean z4 = this.P;
                    if (wallPaper != null) {
                        if (z4 && (ba2Var2 = this.O) != null) {
                            ba2Var2.g(this);
                        }
                        ba2 ba2Var3 = new ba2(wallPaper, false, true);
                        this.O = ba2Var3;
                        ba2Var3.b = this;
                        xm7 xm7Var3 = ba2Var3.f;
                        if (xm7Var3 != null) {
                            xm7Var3.s(this);
                        }
                        if (this.P) {
                            this.O.f(this);
                        }
                    } else {
                        if (z4 && (ba2Var = this.O) != null) {
                            ba2Var.g(this);
                        }
                        this.O = null;
                    }
                }
                this.I.setVisibility((lg2Var.a.l() || this.U == null) ? 0 : 8);
                if (!z2 || z3) {
                    if (z) {
                        this.n = 1.0f;
                    } else {
                        this.n = 0.0f;
                        this.h = this.f;
                        this.f = new izb(this);
                        invalidate();
                    }
                    izbVar = this.f;
                    lg2Var2 = this.H;
                    if (lg2Var2 != null && (p14Var = lg2Var2.a) != null) {
                        o14 o14Var = (o14) p14Var.f.get(lg2Var2.c);
                        int i7 = o14Var.h;
                        if (this.V != 0) {
                            i7 = o14Var.k;
                        }
                        Paint paint = izbVar.c;
                        Paint paint2 = izbVar.a;
                        Paint paint3 = izbVar.b;
                        paint.setColor(i7);
                        paint3.setColor(o14Var.i);
                        int w0 = !this.H.a.l() ? jwb.w0(jwb.Di, this.y) : o14Var.j;
                        int alpha = paint2.getAlpha();
                        paint2.setColor(w0);
                        paint2.setAlpha(alpha);
                        lg2 lg2Var5 = this.H;
                        tq5Var = (tq5) lg2Var5.a.f.get(lg2Var5.c);
                        if (tq5Var != null) {
                            o14 o14Var2 = (o14) tq5Var;
                            if (o14Var2.a() != 0) {
                                lg2 lg2Var6 = this.H;
                                int i8 = ((o14) lg2Var6.a.f.get(lg2Var6.c)).d;
                                ArrayList<Integer> arrayList = o14Var2.b(i8).message_colors;
                                if (arrayList.size() > 1) {
                                    int[] iArr = new int[arrayList.size()];
                                    for (int i9 = 0; i9 != arrayList.size(); i9++) {
                                        iArr[i9] = arrayList.get(i9).intValue() | (-16777216);
                                    }
                                    float M = this.c + am.M(8.0f);
                                    paint3.setShader(new LinearGradient(0.0f, M, 0.0f, M + this.d, iArr, (float[]) null, Shader.TileMode.CLAMP));
                                } else {
                                    paint3.setShader(null);
                                }
                                paint3.setAlpha(ru7.d4);
                                lg2Var4 = this.H;
                                if (lg2Var4 != null) {
                                    if (i8 >= 0) {
                                        TLRPC.WallPaperSettings wallPaperSettings = o14Var2.b(i8).wallpaper.settings;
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
                                        xm7Var2 = new xm7(false, i13, i2, i3, i4);
                                        this.M = xm7Var2.e();
                                    } else {
                                        xm7 xm7Var4 = new xm7(false, i, i13, i13, i);
                                        this.M = -16777216;
                                        xm7Var2 = xm7Var4;
                                    }
                                    lg2Var4 = this.H;
                                    lg2Var4.b = xm7Var2;
                                }
                                izbVar.d = lg2Var4.b;
                                invalidate();
                            }
                        }
                        lg2 lg2Var7 = this.H;
                        o14 o14Var3 = (o14) lg2Var7.a.f.get(lg2Var7.c);
                        lg2Var3 = this.H;
                        if (lg2Var3 != null) {
                            lg2Var4 = lg2Var3;
                        } else {
                            int i14 = o14Var3.k;
                            int i15 = o14Var3.l;
                            int i16 = o14Var3.m;
                            int i17 = o14Var3.n;
                            if (o14Var3.a.i(false) != null) {
                                if (i15 != 0) {
                                    xm7 xm7Var5 = new xm7(false, i14, i15, i16, i17);
                                    this.M = xm7Var5.e();
                                    xm7Var = xm7Var5;
                                } else {
                                    Drawable xm7Var6 = new xm7(false, i14, i14, i14, i14);
                                    this.M = -16777216;
                                    xm7Var = xm7Var6;
                                }
                            } else if (i14 != 0) {
                                xm7Var = i15 != 0 ? new xm7(false, i14, i15, i16, i17) : new ColorDrawable(i14);
                            } else {
                                iwb iwbVar = o14Var3.a;
                                if (iwbVar == null || (iwbVar.Q <= 0 && iwbVar.c == null)) {
                                    p14 p14Var4 = this.H.a;
                                    if (p14Var4 == null || !p14Var4.l()) {
                                        xm7Var = new xm7(false, -2368069, -9722489, -2762611, -7817084);
                                    }
                                    xm7Var = null;
                                } else {
                                    float M2 = am.M(112.0f);
                                    float M3 = am.M(134.0f);
                                    iwb iwbVar2 = o14Var3.a;
                                    Bitmap g1 = am.g1(M2, M3, iwbVar2.c, iwbVar2.b, iwbVar2.Q);
                                    if (g1 != null) {
                                        BitmapDrawable bitmapDrawable = new BitmapDrawable(g1);
                                        bitmapDrawable.setFilterBitmap(true);
                                        xm7Var = bitmapDrawable;
                                    }
                                    xm7Var = null;
                                }
                            }
                            lg2Var4 = this.H;
                            lg2Var4.b = xm7Var;
                        }
                        izbVar.d = lg2Var4.b;
                        invalidate();
                    }
                    h = lg2Var.a.h(this.W);
                    p14 p14Var5 = lg2Var.a;
                    int i18 = this.W;
                    if (h == 0) {
                        TLRPC.WallPaper j3 = p14Var5.j(i18);
                        if (j3 != null) {
                            lg2Var.a.p(this.W, new zf(this, h, lg2Var, j3.settings.intensity));
                        }
                    } else {
                        SparseArray sparseArray = p14Var5.i(i18).b0;
                        hwb hwbVar = sparseArray != null ? (hwb) sparseArray.get(((o14) lg2Var.a.f.get(this.W)).e) : null;
                        if (hwbVar != null && (tL_theme = hwbVar.r) != null && tL_theme.settings.size() > 0) {
                            TLRPC.WallPaper wallPaper2 = hwbVar.r.settings.get(0).wallpaper;
                            if (wallPaper2 != null && (document = wallPaper2.document) != null) {
                                vs5 c = vs5.c(gf4.x(document.thumbs, ru7.E1, false, null, false), document);
                                ImageReceiver imageReceiver = new ImageReceiver(null);
                                imageReceiver.A1 = false;
                                imageReceiver.d0(c, "120_140", null, null, null, 1);
                                imageReceiver.h1 = new zb8((Object) this, (Object) lg2Var, (Object) wallPaper2, (byte) 18);
                                us5.z().J(imageReceiver, null);
                            }
                        } else if (hwbVar != null && hwbVar.r == null) {
                            int i19 = (int) (hwbVar.p * 100.0f);
                            Drawable drawable = lg2Var.b;
                            if (drawable instanceof xm7) {
                                xm7 xm7Var7 = (xm7) drawable;
                                xm7Var7.u(i19, xm7Var7.t);
                            }
                            yg2.s.b(new hz8((Object) this, (Object) lg2Var, i19, (byte) 28));
                        }
                    }
                }
                if (!z) {
                    this.I.animate().cancel();
                    this.I.setScaleX(1.0f);
                    this.I.setScaleY(1.0f);
                    am.r(this.K);
                    if (this.I.getImageReceiver().y() != null) {
                        this.I.getImageReceiver().y().stop();
                        this.I.getImageReceiver().y().J(0, false, false);
                    }
                }
                p14Var2 = this.H.a;
                if (p14Var2 != null || p14Var2.l()) {
                    setContentDescription(jh6.M0(2131752176, null));
                }
                mxb mxbVar = this.H.a.c;
                if (mxbVar != null && (str = mxbVar.b) == null) {
                    str = mxbVar.a;
                }
                setContentDescription(str);
                return;
            }
        }
        j2 = 0;
        this.V = j2;
        if (j == j2) {
        }
        String str2 = null;
        if (j2 == 0) {
        }
        if (z2) {
        }
        if (z2) {
        }
        this.I.setVisibility((lg2Var.a.l() || this.U == null) ? 0 : 8);
        if (!z2) {
        }
        if (z) {
        }
        izbVar = this.f;
        lg2Var2 = this.H;
        if (lg2Var2 != null) {
            o14 o14Var4 = (o14) p14Var.f.get(lg2Var2.c);
            int i72 = o14Var4.h;
            if (this.V != 0) {
            }
            Paint paint4 = izbVar.c;
            Paint paint22 = izbVar.a;
            Paint paint32 = izbVar.b;
            paint4.setColor(i72);
            paint32.setColor(o14Var4.i);
            if (!this.H.a.l()) {
            }
            int alpha2 = paint22.getAlpha();
            paint22.setColor(w0);
            paint22.setAlpha(alpha2);
            lg2 lg2Var52 = this.H;
            tq5Var = (tq5) lg2Var52.a.f.get(lg2Var52.c);
            if (tq5Var != null) {
            }
            lg2 lg2Var72 = this.H;
            o14 o14Var32 = (o14) lg2Var72.a.f.get(lg2Var72.c);
            lg2Var3 = this.H;
            if (lg2Var3 != null) {
            }
            izbVar.d = lg2Var4.b;
            invalidate();
        }
        h = lg2Var.a.h(this.W);
        p14 p14Var52 = lg2Var.a;
        int i182 = this.W;
        if (h == 0) {
        }
        if (!z) {
        }
        p14Var2 = this.H.a;
        if (p14Var2 != null) {
        }
        setContentDescription(jh6.M0(2131752176, null));
    }

    public final void h(boolean z, boolean z2) {
        if (!z2) {
            ValueAnimator valueAnimator = this.E;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.a0 = z;
            this.N = z ? 1.0f : 0.0f;
            invalidate();
            return;
        }
        if (this.a0 != z) {
            float f = this.N;
            ValueAnimator valueAnimator2 = this.E;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f, z ? 1.0f : 0.0f);
            this.E = ofFloat;
            ofFloat.addUpdateListener(new pmb(this, (byte) 5));
            this.E.addListener(new z8a((byte) 7, this, z));
            this.E.setDuration(250L);
            this.E.start();
        }
        this.a0 = z;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ru7.e().b(this, ru7.n4);
        this.P = true;
        ba2 ba2Var = this.O;
        if (ba2Var != null) {
            ba2Var.f(this);
        }
        this.Q.I();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ru7.e().n(this, ru7.n4);
        this.P = false;
        ba2 ba2Var = this.O;
        if (ba2Var != null) {
            ba2Var.g(this);
        }
        this.Q.K();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        accessibilityNodeInfo.setSelected(this.a0);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.L;
        if (b == 1 || b == 4) {
            int size = View.MeasureSpec.getSize(i);
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) (size * 1.2f), TLObject.FLAG_30));
        } else {
            int M = am.M(b == 0 ? 77.0f : 83.0f);
            int size2 = View.MeasureSpec.getSize(i2);
            if (size2 == 0) {
                size2 = (int) (M * 1.35f);
            }
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        lf0 lf0Var = this.I;
        lf0Var.setPivotY(lf0Var.getMeasuredHeight());
        lf0Var.setPivotX(lf0Var.getMeasuredWidth() / 2.0f);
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
        int i2 = jwb.i5;
        ewb ewbVar = this.y;
        this.s.setColor(jwb.w0(i2, ewbVar));
        TextPaint textPaint = this.F;
        if (textPaint != null) {
            textPaint.setColor(jwb.w0(jwb.Of, ewbVar));
        }
        invalidate();
    }

    public void setFallbackWallpaper(TLRPC.WallPaper wallPaper) {
        if (this.U != wallPaper) {
            this.U = wallPaper;
            lg2 lg2Var = this.H;
            if (lg2Var != null) {
                this.H = null;
                g(lg2Var, 0L, false);
            }
        }
    }

    @Override // bwb
    public final void updateColors() {
        ewb ewbVar = this.y;
        try {
            this.s.setColor(jwb.w0(jwb.i5, ewbVar));
            TextPaint textPaint = this.F;
            if (textPaint != null) {
                textPaint.setColor(jwb.w0(jwb.Of, ewbVar));
            }
            invalidate();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
    }
}
