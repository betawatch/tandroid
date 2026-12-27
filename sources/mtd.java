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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class mtd extends FrameLayout implements m28, ypd {
    public ValueAnimator H;
    public TextPaint I;
    public StaticLayout J;
    public ri2 K;
    public final vg0 L;
    public final int M;
    public ptb N;
    public final byte O;
    public int P;
    public float Q;
    public wb2 R;
    public boolean S;
    public final ImageReceiver T;
    public je0 U;
    public final hg7 V;
    public final hg7 W;
    public final float a;
    public TLRPC.WallPaper a0;
    public final float b;
    public long b0;
    public final float c;
    public int c0;
    public final float d;
    public boolean d0;
    public final float e;
    public ltd f;
    public ltd h;
    public float n;
    public final Paint r;
    public final Paint s;
    public final RectF w;
    private final Path x;
    public final bqd y;

    /* JADX WARN: Multi-variable type inference failed */
    public mtd(int i, int i2, bqd bqdVar, Context context) {
        super(context);
        this.a = an.M(8.0f);
        this.b = an.M(6.0f);
        this.c = an.M(4.0f);
        this.d = an.M(21.0f);
        this.e = an.M(41.0f);
        this.f = new ltd(this);
        this.n = 1.0f;
        Paint paint = new Paint(1);
        this.r = paint;
        this.s = new Paint(1);
        this.w = new RectF();
        this.x = new Path();
        this.V = new hg7(0, true, false, null);
        this.W = new hg7(0, false, false, null);
        this.O = i2;
        this.M = i;
        this.y = bqdVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.T = imageReceiver;
        imageReceiver.p0(an.M(8.0f));
        hrd.h(fqd.c5, bqdVar, this);
        vg0 vg0Var = new vg0(context);
        this.L = vg0Var;
        vg0Var.getImageReceiver().E0 = true;
        vg0Var.getImageReceiver().y0 = false;
        vg0Var.getImageReceiver().L(0);
        if (i2 == 0 || i2 == 3 || i2 == 2) {
            addView(vg0Var, hyg.d(28, 28.0f, 81, 0.0f, 0.0f, 0.0f, 12.0f));
        } else {
            addView(vg0Var, hyg.d(36, 36.0f, 81, 0.0f, 0.0f, 0.0f, 12.0f));
        }
        paint.setStrokeWidth(an.M(2.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(551805923);
    }

    public static Bitmap f(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        float max = Math.max(an.M(120.0f) / bitmap.getWidth(), an.M(140.0f) / bitmap.getHeight());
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
        TextPaint textPaint = new TextPaint(q28.M1);
        this.I = textPaint;
        textPaint.setColor(fqd.u0(fqd.If, this.y));
        this.I.setTextSize(an.M(d()));
        this.I.setTypeface(an.o());
        int M = an.M(52.0f);
        byte b = this.O;
        if (b == 3 || b == 4) {
            M = an.M(77.0f);
        }
        String c = c();
        TextPaint textPaint2 = this.I;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        StaticLayout d = yib.d(c, textPaint2, true, M, 3);
        this.J = d;
        return d;
    }

    public String c() {
        return oo6.M0(2131752141, null);
    }

    public int d() {
        return 14;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.r4) {
            invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ltd ltdVar;
        ltd ltdVar2;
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
        if (this.n != 1.0f && (ltdVar2 = this.h) != null) {
            ltdVar2.b(canvas, 1.0f);
        }
        float f = this.n;
        if (f != 0.0f) {
            this.f.b(canvas, f);
        }
        if (this.n != 1.0f && (ltdVar = this.h) != null) {
            ltdVar.a(canvas, 1.0f);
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
            an.r(this.N);
            this.L.setVisibility(0);
            if (!this.L.getImageReceiver().x().m0) {
                this.L.getImageReceiver().x().J(0, true, false);
                this.L.getImageReceiver().x().start();
            }
            this.L.animate().scaleX(2.0f).scaleY(2.0f).setDuration(300L).setInterpolator(an.H).start();
            ptb ptbVar = new ptb(this, (byte) 19);
            this.N = ptbVar;
            an.i3(ptbVar, 2500L);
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
    /* JADX WARN: Removed duplicated region for block: B:59:0x03b5  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x018f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(ri2 ri2Var, long j, boolean z) {
        long j2;
        ltd ltdVar;
        ri2 ri2Var2;
        long i;
        TLRPC.TL_theme tL_theme;
        TLRPC.Document document;
        a64 a64Var;
        hx5 hx5Var;
        ri2 ri2Var3;
        Drawable lu7Var;
        ri2 ri2Var4;
        int i2;
        int i3;
        int i4;
        int i5;
        lu7 lu7Var2;
        a64 a64Var2;
        wb2 wb2Var;
        wb2 wb2Var2;
        byte b = 0;
        boolean z2 = this.K != ri2Var;
        int i6 = this.c0;
        int i7 = ri2Var.c;
        boolean z3 = i6 != i7;
        this.c0 = i7;
        this.K = ri2Var;
        TLRPC.Document e = ri2Var.a.e();
        a64 a64Var3 = ri2Var.a;
        if (a64Var3.d instanceof TLRPC.TL_chatThemeUniqueGift) {
            Long l = (Long) ej2.e(a64Var3.g).r.get(((TLRPC.TL_chatThemeUniqueGift) a64Var3.d).gift.slug);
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
                        this.U = new je0((bqd) null);
                    }
                    TLObject f2 = wp7.w1(this.M).f2(this.b0);
                    this.U.o(f2);
                    this.T.T(f2, this.U, null);
                } else {
                    this.T.f();
                }
                if (z2) {
                    ptb ptbVar = this.N;
                    if (ptbVar != null) {
                        an.r(ptbVar);
                        this.N = null;
                    }
                    this.L.animate().cancel();
                    this.L.setScaleX(1.0f);
                    this.L.setScaleY(1.0f);
                }
                if (z2) {
                    Drawable f = e != null ? aw3.f(e, fqd.W6, 0.2f, null) : null;
                    if (f == null) {
                        o24.k(ri2Var.a.e);
                        f = o24.g(ri2Var.a.e);
                    }
                    this.L.m(mz5.b(e), "50_50", f, null);
                    ri2Var.a.getClass();
                    TLRPC.WallPaper wallPaper = this.a0;
                    boolean z4 = this.S;
                    if (wallPaper != null) {
                        if (z4 && (wb2Var2 = this.R) != null) {
                            wb2Var2.g(this);
                        }
                        wb2 wb2Var3 = new wb2(wallPaper, false, true);
                        this.R = wb2Var3;
                        wb2Var3.b = this;
                        lu7 lu7Var3 = wb2Var3.f;
                        if (lu7Var3 != null) {
                            lu7Var3.t(this);
                        }
                        if (this.S) {
                            this.R.f(this);
                        }
                    } else {
                        if (z4 && (wb2Var = this.R) != null) {
                            wb2Var.g(this);
                        }
                        this.R = null;
                    }
                }
                this.L.setVisibility((ri2Var.a.m() || this.a0 == null) ? 0 : 8);
                if (!z2 || z3) {
                    if (z) {
                        this.n = 1.0f;
                    } else {
                        this.n = 0.0f;
                        this.h = this.f;
                        this.f = new ltd(this);
                        invalidate();
                    }
                    ltdVar = this.f;
                    ri2Var2 = this.K;
                    if (ri2Var2 != null && (a64Var = ri2Var2.a) != null) {
                        z54 z54Var = (z54) a64Var.f.get(ri2Var2.c);
                        int i8 = z54Var.h;
                        if (this.b0 != 0) {
                            i8 = z54Var.k;
                        }
                        Paint paint = ltdVar.c;
                        Paint paint2 = ltdVar.a;
                        Paint paint3 = ltdVar.b;
                        paint.setColor(i8);
                        paint3.setColor(z54Var.i);
                        int u0 = !this.K.a.m() ? fqd.u0(fqd.xi, this.y) : z54Var.j;
                        int alpha = paint2.getAlpha();
                        paint2.setColor(u0);
                        paint2.setAlpha(alpha);
                        ri2 ri2Var5 = this.K;
                        hx5Var = (hx5) ri2Var5.a.f.get(ri2Var5.c);
                        if (hx5Var != null) {
                            z54 z54Var2 = (z54) hx5Var;
                            if (z54Var2.a() != 0) {
                                ri2 ri2Var6 = this.K;
                                int i9 = ((z54) ri2Var6.a.f.get(ri2Var6.c)).d;
                                ArrayList<Integer> arrayList = z54Var2.b(i9).message_colors;
                                if (arrayList.size() > 1) {
                                    int[] iArr = new int[arrayList.size()];
                                    for (int i10 = 0; i10 != arrayList.size(); i10++) {
                                        iArr[i10] = arrayList.get(i10).intValue() | (-16777216);
                                    }
                                    float M = this.c + an.M(8.0f);
                                    paint3.setShader(new LinearGradient(0.0f, M, 0.0f, M + this.d, iArr, (float[]) null, Shader.TileMode.CLAMP));
                                } else {
                                    paint3.setShader(null);
                                }
                                paint3.setAlpha(q28.d4);
                                ri2Var4 = this.K;
                                if (ri2Var4 != null) {
                                    if (i9 >= 0) {
                                        TLRPC.WallPaperSettings wallPaperSettings = z54Var2.b(i9).wallpaper.settings;
                                        int i11 = wallPaperSettings.background_color;
                                        int i12 = wallPaperSettings.second_background_color;
                                        int i13 = wallPaperSettings.third_background_color;
                                        i5 = wallPaperSettings.fourth_background_color;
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
                                        lu7Var2 = new lu7(false, i14, i3, i4, i5);
                                        this.P = lu7Var2.f();
                                    } else {
                                        lu7 lu7Var4 = new lu7(false, i2, i14, i14, i2);
                                        this.P = -16777216;
                                        lu7Var2 = lu7Var4;
                                    }
                                    ri2Var4 = this.K;
                                    ri2Var4.b = lu7Var2;
                                }
                                ltdVar.d = ri2Var4.b;
                                invalidate();
                            }
                        }
                        ri2 ri2Var7 = this.K;
                        z54 z54Var3 = (z54) ri2Var7.a.f.get(ri2Var7.c);
                        ri2Var3 = this.K;
                        if (ri2Var3 != null) {
                            ri2Var4 = ri2Var3;
                        } else {
                            int i15 = z54Var3.k;
                            int i16 = z54Var3.l;
                            int i17 = z54Var3.m;
                            int i18 = z54Var3.n;
                            if (z54Var3.a.i(false) != null) {
                                if (i16 != 0) {
                                    lu7 lu7Var5 = new lu7(false, i15, i16, i17, i18);
                                    this.P = lu7Var5.f();
                                    lu7Var = lu7Var5;
                                } else {
                                    Drawable lu7Var6 = new lu7(false, i15, i15, i15, i15);
                                    this.P = -16777216;
                                    lu7Var = lu7Var6;
                                }
                            } else if (i15 != 0) {
                                lu7Var = i16 != 0 ? new lu7(false, i15, i16, i17, i18) : new ColorDrawable(i15);
                            } else {
                                eqd eqdVar = z54Var3.a;
                                if (eqdVar == null || (eqdVar.T <= 0 && eqdVar.c == null)) {
                                    a64 a64Var4 = this.K.a;
                                    if (a64Var4 == null || !a64Var4.m()) {
                                        lu7Var = new lu7(false, -2368069, -9722489, -2762611, -7817084);
                                    }
                                    lu7Var = null;
                                } else {
                                    float M2 = an.M(112.0f);
                                    float M3 = an.M(134.0f);
                                    eqd eqdVar2 = z54Var3.a;
                                    Bitmap h1 = an.h1(M2, M3, eqdVar2.c, eqdVar2.b, eqdVar2.T);
                                    if (h1 != null) {
                                        BitmapDrawable bitmapDrawable = new BitmapDrawable(h1);
                                        bitmapDrawable.setFilterBitmap(true);
                                        lu7Var = bitmapDrawable;
                                    }
                                    lu7Var = null;
                                }
                            }
                            ri2Var4 = this.K;
                            ri2Var4.b = lu7Var;
                        }
                        ltdVar.d = ri2Var4.b;
                        invalidate();
                    }
                    i = ri2Var.a.i(this.c0);
                    a64 a64Var5 = ri2Var.a;
                    int i19 = this.c0;
                    if (i == 0) {
                        TLRPC.WallPaper k = a64Var5.k(i19);
                        if (k != null) {
                            ri2Var.a.q(this.c0, new ah(this, i, ri2Var, k.settings.intensity));
                        }
                    } else {
                        SparseArray sparseArray = a64Var5.j(i19).e0;
                        dqd dqdVar = sparseArray != null ? (dqd) sparseArray.get(((z54) ri2Var.a.f.get(this.c0)).e) : null;
                        if (dqdVar != null && (tL_theme = dqdVar.r) != null && tL_theme.settings.size() > 0) {
                            TLRPC.WallPaper wallPaper2 = dqdVar.r.settings.get(0).wallpaper;
                            if (wallPaper2 != null && (document = wallPaper2.document) != null) {
                                mz5 c = mz5.c(gk4.y(document.thumbs, q28.E1, false, null, false), document);
                                ImageReceiver imageReceiver = new ImageReceiver(null);
                                imageReceiver.C1 = false;
                                imageReceiver.c0(c, "120_140", null, null, null, 1);
                                imageReceiver.k1 = new ek8((Object) this, (Object) ri2Var, (Object) wallPaper2, (byte) 18);
                                lz5.z().J(imageReceiver, null);
                            }
                        } else if (dqdVar != null && dqdVar.r == null) {
                            int i20 = (int) (dqdVar.p * 100.0f);
                            Drawable drawable = ri2Var.b;
                            if (drawable instanceof lu7) {
                                lu7 lu7Var7 = (lu7) drawable;
                                lu7Var7.v(i20, lu7Var7.t);
                            }
                            ej2.s.b(new ktd(this, ri2Var, i20, b));
                        }
                    }
                }
                if (!z) {
                    this.L.animate().cancel();
                    this.L.setScaleX(1.0f);
                    this.L.setScaleY(1.0f);
                    an.r(this.N);
                    if (this.L.getImageReceiver().x() != null) {
                        this.L.getImageReceiver().x().stop();
                        this.L.getImageReceiver().x().J(0, false, false);
                    }
                }
                a64Var2 = this.K.a;
                if (a64Var2 != null || a64Var2.m()) {
                    setContentDescription(oo6.M0(2131752141, null));
                }
                mrd mrdVar = this.K.a.c;
                if (mrdVar != null && (str = mrdVar.b) == null) {
                    str = mrdVar.a;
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
        this.L.setVisibility((ri2Var.a.m() || this.a0 == null) ? 0 : 8);
        if (!z2) {
        }
        if (z) {
        }
        ltdVar = this.f;
        ri2Var2 = this.K;
        if (ri2Var2 != null) {
            z54 z54Var4 = (z54) a64Var.f.get(ri2Var2.c);
            int i82 = z54Var4.h;
            if (this.b0 != 0) {
            }
            Paint paint4 = ltdVar.c;
            Paint paint22 = ltdVar.a;
            Paint paint32 = ltdVar.b;
            paint4.setColor(i82);
            paint32.setColor(z54Var4.i);
            if (!this.K.a.m()) {
            }
            int alpha2 = paint22.getAlpha();
            paint22.setColor(u0);
            paint22.setAlpha(alpha2);
            ri2 ri2Var52 = this.K;
            hx5Var = (hx5) ri2Var52.a.f.get(ri2Var52.c);
            if (hx5Var != null) {
            }
            ri2 ri2Var72 = this.K;
            z54 z54Var32 = (z54) ri2Var72.a.f.get(ri2Var72.c);
            ri2Var3 = this.K;
            if (ri2Var3 != null) {
            }
            ltdVar.d = ri2Var4.b;
            invalidate();
        }
        i = ri2Var.a.i(this.c0);
        a64 a64Var52 = ri2Var.a;
        int i192 = this.c0;
        if (i == 0) {
        }
        if (!z) {
        }
        a64Var2 = this.K.a;
        if (a64Var2 != null) {
        }
        setContentDescription(oo6.M0(2131752141, null));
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
            ofFloat.addUpdateListener(new zqb(this, (byte) 10));
            this.H.addListener(new tya((byte) 5, this, z));
            this.H.setDuration(250L);
            this.H.start();
        }
        this.d0 = z;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        q28.e().b(this, q28.r4);
        this.S = true;
        wb2 wb2Var = this.R;
        if (wb2Var != null) {
            wb2Var.f(this);
        }
        this.T.H();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        q28.e().n(this, q28.r4);
        this.S = false;
        wb2 wb2Var = this.R;
        if (wb2Var != null) {
            wb2Var.g(this);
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
            int M = an.M(b == 0 ? 77.0f : 83.0f);
            int size2 = View.MeasureSpec.getSize(i2);
            if (size2 == 0) {
                size2 = (int) (M * 1.35f);
            }
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        vg0 vg0Var = this.L;
        vg0Var.setPivotY(vg0Var.getMeasuredHeight());
        vg0Var.setPivotX(vg0Var.getMeasuredWidth() / 2.0f);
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
        int i2 = fqd.c5;
        bqd bqdVar = this.y;
        this.s.setColor(fqd.u0(i2, bqdVar));
        TextPaint textPaint = this.I;
        if (textPaint != null) {
            textPaint.setColor(fqd.u0(fqd.If, bqdVar));
        }
        invalidate();
    }

    public void setFallbackWallpaper(TLRPC.WallPaper wallPaper) {
        if (this.a0 != wallPaper) {
            this.a0 = wallPaper;
            ri2 ri2Var = this.K;
            if (ri2Var != null) {
                this.K = null;
                g(ri2Var, 0L, false);
            }
        }
    }

    @Override // ypd
    public final void updateColors() {
        bqd bqdVar = this.y;
        try {
            this.s.setColor(fqd.u0(fqd.c5, bqdVar));
            TextPaint textPaint = this.I;
            if (textPaint != null) {
                textPaint.setColor(fqd.u0(fqd.If, bqdVar));
            }
            invalidate();
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}
