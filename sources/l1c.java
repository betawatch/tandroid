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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public class l1c extends FrameLayout implements qv7, zxb {
    public ValueAnimator E;
    public TextPaint F;
    public StaticLayout G;
    public ug2 H;
    public final mf0 I;
    public final int J;
    public wrb K;
    public final byte L;
    public int M;
    public float N;
    public ba2 O;
    public boolean P;
    public final ImageReceiver Q;
    public ad0 R;
    public final ca7 S;
    public final ca7 T;
    public TLRPC.WallPaper U;
    public long V;
    public int W;
    public final float a;
    public boolean a0;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public k1c f;
    public k1c h;
    public float n;
    public final Paint r;
    public final Paint s;
    public final RectF w;
    private final Path x;
    public final cyb y;

    /* JADX WARN: Multi-variable type inference failed */
    public l1c(int i, int i2, cyb cybVar, Context context) {
        super(context);
        this.a = bm.M(8.0f);
        this.b = bm.M(6.0f);
        this.c = bm.M(4.0f);
        this.d = bm.M(21.0f);
        this.e = bm.M(41.0f);
        this.f = new k1c(this);
        this.n = 1.0f;
        Paint paint = new Paint(1);
        this.r = paint;
        this.s = new Paint(1);
        this.w = new RectF();
        this.x = new Path();
        this.S = new ca7(0, true, false, null);
        this.T = new ca7(0, false, false, null);
        this.L = i2;
        this.J = i;
        this.y = cybVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.Q = imageReceiver;
        imageReceiver.q0(bm.M(8.0f));
        izb.h(gyb.c5, cybVar, this);
        mf0 mf0Var = new mf0(context);
        this.I = mf0Var;
        mf0Var.getImageReceiver().B0 = true;
        mf0Var.getImageReceiver().v0 = false;
        mf0Var.getImageReceiver().M(0);
        if (i2 == 0 || i2 == 3 || i2 == 2) {
            addView(mf0Var, l3f.d(28, 28.0f, 81, 0.0f, 0.0f, 0.0f, 12.0f));
        } else {
            addView(mf0Var, l3f.d(36, 36.0f, 81, 0.0f, 0.0f, 0.0f, 12.0f));
        }
        paint.setStrokeWidth(bm.M(2.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(551805923);
    }

    public static Bitmap f(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        float max = Math.max(bm.M(120.0f) / bitmap.getWidth(), bm.M(140.0f) / bitmap.getHeight());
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
        TextPaint textPaint = new TextPaint(uv7.M1);
        this.F = textPaint;
        textPaint.setColor(gyb.u0(gyb.If, this.y));
        this.F.setTextSize(bm.M(d()));
        this.F.setTypeface(bm.o());
        int M = bm.M(52.0f);
        byte b = this.L;
        if (b == 3 || b == 4) {
            M = bm.M(77.0f);
        }
        String c = c();
        TextPaint textPaint2 = this.F;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        StaticLayout d = nab.d(c, textPaint2, true, M, 3);
        this.G = d;
        return d;
    }

    public String c() {
        return ki6.M0(2131752176, null);
    }

    public int d() {
        return 14;
    }

    @Override // qv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == uv7.n4) {
            invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        k1c k1cVar;
        k1c k1cVar2;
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
        if (this.n != 1.0f && (k1cVar2 = this.h) != null) {
            k1cVar2.b(canvas, 1.0f);
        }
        float f = this.n;
        if (f != 0.0f) {
            this.f.b(canvas, f);
        }
        if (this.n != 1.0f && (k1cVar = this.h) != null) {
            k1cVar.a(canvas, 1.0f);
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
            bm.r(this.K);
            this.I.setVisibility(0);
            if (!this.I.getImageReceiver().y().l0) {
                this.I.getImageReceiver().y().J(0, true, false);
                this.I.getImageReceiver().y().start();
            }
            this.I.animate().scaleX(2.0f).scaleY(2.0f).setDuration(300L).setInterpolator(bm.H).start();
            wrb wrbVar = new wrb(this, (byte) 11);
            this.K = wrbVar;
            bm.g3(wrbVar, 2500L);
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
    public final void g(ug2 ug2Var, long j, boolean z) {
        long j2;
        k1c k1cVar;
        ug2 ug2Var2;
        long h;
        TLRPC.TL_theme tL_theme;
        TLRPC.Document document;
        f24 f24Var;
        tr5 tr5Var;
        ug2 ug2Var3;
        Drawable ao7Var;
        ug2 ug2Var4;
        int i;
        int i2;
        int i3;
        int i4;
        ao7 ao7Var2;
        f24 f24Var2;
        ba2 ba2Var;
        ba2 ba2Var2;
        boolean z2 = this.H != ug2Var;
        int i5 = this.W;
        int i6 = ug2Var.c;
        boolean z3 = i5 != i6;
        this.W = i6;
        this.H = ug2Var;
        TLRPC.Document e = ug2Var.a.e();
        f24 f24Var3 = ug2Var.a;
        if (f24Var3.d instanceof TLRPC.TL_chatThemeUniqueGift) {
            Long l = (Long) hh2.e(f24Var3.g).r.get(((TLRPC.TL_chatThemeUniqueGift) f24Var3.d).gift.slug);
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
                        this.R = new ad0((cyb) null);
                    }
                    TLObject b2 = oj7.s1(this.J).b2(this.V);
                    this.R.o(b2);
                    this.Q.U(b2, this.R, null);
                } else {
                    this.Q.f();
                }
                if (z2) {
                    wrb wrbVar = this.K;
                    if (wrbVar != null) {
                        bm.r(wrbVar);
                        this.K = null;
                    }
                    this.I.animate().cancel();
                    this.I.setScaleX(1.0f);
                    this.I.setScaleY(1.0f);
                }
                if (z2) {
                    Drawable f = e != null ? ls3.f(e, gyb.W6, 0.2f, null) : null;
                    if (f == null) {
                        ry3.k(ug2Var.a.e);
                        f = ry3.g(ug2Var.a.e);
                    }
                    this.I.n(vt5.b(e), "50_50", f, null);
                    ug2Var.a.getClass();
                    TLRPC.WallPaper wallPaper = this.U;
                    boolean z4 = this.P;
                    if (wallPaper != null) {
                        if (z4 && (ba2Var2 = this.O) != null) {
                            ba2Var2.g(this);
                        }
                        ba2 ba2Var3 = new ba2(wallPaper, false, true);
                        this.O = ba2Var3;
                        ba2Var3.b = this;
                        ao7 ao7Var3 = ba2Var3.f;
                        if (ao7Var3 != null) {
                            ao7Var3.t(this);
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
                this.I.setVisibility((ug2Var.a.l() || this.U == null) ? 0 : 8);
                if (!z2 || z3) {
                    if (z) {
                        this.n = 1.0f;
                    } else {
                        this.n = 0.0f;
                        this.h = this.f;
                        this.f = new k1c(this);
                        invalidate();
                    }
                    k1cVar = this.f;
                    ug2Var2 = this.H;
                    if (ug2Var2 != null && (f24Var = ug2Var2.a) != null) {
                        e24 e24Var = (e24) f24Var.f.get(ug2Var2.c);
                        int i7 = e24Var.h;
                        if (this.V != 0) {
                            i7 = e24Var.k;
                        }
                        Paint paint = k1cVar.c;
                        Paint paint2 = k1cVar.a;
                        Paint paint3 = k1cVar.b;
                        paint.setColor(i7);
                        paint3.setColor(e24Var.i);
                        int u0 = !this.H.a.l() ? gyb.u0(gyb.xi, this.y) : e24Var.j;
                        int alpha = paint2.getAlpha();
                        paint2.setColor(u0);
                        paint2.setAlpha(alpha);
                        ug2 ug2Var5 = this.H;
                        tr5Var = (tr5) ug2Var5.a.f.get(ug2Var5.c);
                        if (tr5Var != null) {
                            e24 e24Var2 = (e24) tr5Var;
                            if (e24Var2.a() != 0) {
                                ug2 ug2Var6 = this.H;
                                int i8 = ((e24) ug2Var6.a.f.get(ug2Var6.c)).d;
                                ArrayList<Integer> arrayList = e24Var2.b(i8).message_colors;
                                if (arrayList.size() > 1) {
                                    int[] iArr = new int[arrayList.size()];
                                    for (int i9 = 0; i9 != arrayList.size(); i9++) {
                                        iArr[i9] = arrayList.get(i9).intValue() | (-16777216);
                                    }
                                    float M = this.c + bm.M(8.0f);
                                    paint3.setShader(new LinearGradient(0.0f, M, 0.0f, M + this.d, iArr, (float[]) null, Shader.TileMode.CLAMP));
                                } else {
                                    paint3.setShader(null);
                                }
                                paint3.setAlpha(uv7.d4);
                                ug2Var4 = this.H;
                                if (ug2Var4 != null) {
                                    if (i8 >= 0) {
                                        TLRPC.WallPaperSettings wallPaperSettings = e24Var2.b(i8).wallpaper.settings;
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
                                        ao7Var2 = new ao7(false, i13, i2, i3, i4);
                                        this.M = ao7Var2.f();
                                    } else {
                                        ao7 ao7Var4 = new ao7(false, i, i13, i13, i);
                                        this.M = -16777216;
                                        ao7Var2 = ao7Var4;
                                    }
                                    ug2Var4 = this.H;
                                    ug2Var4.b = ao7Var2;
                                }
                                k1cVar.d = ug2Var4.b;
                                invalidate();
                            }
                        }
                        ug2 ug2Var7 = this.H;
                        e24 e24Var3 = (e24) ug2Var7.a.f.get(ug2Var7.c);
                        ug2Var3 = this.H;
                        if (ug2Var3 != null) {
                            ug2Var4 = ug2Var3;
                        } else {
                            int i14 = e24Var3.k;
                            int i15 = e24Var3.l;
                            int i16 = e24Var3.m;
                            int i17 = e24Var3.n;
                            if (e24Var3.a.i(false) != null) {
                                if (i15 != 0) {
                                    ao7 ao7Var5 = new ao7(false, i14, i15, i16, i17);
                                    this.M = ao7Var5.f();
                                    ao7Var = ao7Var5;
                                } else {
                                    Drawable ao7Var6 = new ao7(false, i14, i14, i14, i14);
                                    this.M = -16777216;
                                    ao7Var = ao7Var6;
                                }
                            } else if (i14 != 0) {
                                ao7Var = i15 != 0 ? new ao7(false, i14, i15, i16, i17) : new ColorDrawable(i14);
                            } else {
                                fyb fybVar = e24Var3.a;
                                if (fybVar == null || (fybVar.Q <= 0 && fybVar.c == null)) {
                                    f24 f24Var4 = this.H.a;
                                    if (f24Var4 == null || !f24Var4.l()) {
                                        ao7Var = new ao7(false, -2368069, -9722489, -2762611, -7817084);
                                    }
                                    ao7Var = null;
                                } else {
                                    float M2 = bm.M(112.0f);
                                    float M3 = bm.M(134.0f);
                                    fyb fybVar2 = e24Var3.a;
                                    Bitmap g1 = bm.g1(M2, M3, fybVar2.c, fybVar2.b, fybVar2.Q);
                                    if (g1 != null) {
                                        BitmapDrawable bitmapDrawable = new BitmapDrawable(g1);
                                        bitmapDrawable.setFilterBitmap(true);
                                        ao7Var = bitmapDrawable;
                                    }
                                    ao7Var = null;
                                }
                            }
                            ug2Var4 = this.H;
                            ug2Var4.b = ao7Var;
                        }
                        k1cVar.d = ug2Var4.b;
                        invalidate();
                    }
                    h = ug2Var.a.h(this.W);
                    f24 f24Var5 = ug2Var.a;
                    int i18 = this.W;
                    if (h == 0) {
                        TLRPC.WallPaper j3 = f24Var5.j(i18);
                        if (j3 != null) {
                            ug2Var.a.p(this.W, new ag(this, h, ug2Var, j3.settings.intensity));
                        }
                    } else {
                        SparseArray sparseArray = f24Var5.i(i18).b0;
                        eyb eybVar = sparseArray != null ? (eyb) sparseArray.get(((e24) ug2Var.a.f.get(this.W)).e) : null;
                        if (eybVar != null && (tL_theme = eybVar.r) != null && tL_theme.settings.size() > 0) {
                            TLRPC.WallPaper wallPaper2 = eybVar.r.settings.get(0).wallpaper;
                            if (wallPaper2 != null && (document = wallPaper2.document) != null) {
                                vt5 c = vt5.c(xf4.x(document.thumbs, uv7.E1, false, null, false), document);
                                ImageReceiver imageReceiver = new ImageReceiver(null);
                                imageReceiver.A1 = false;
                                imageReceiver.d0(c, "120_140", null, null, null, 1);
                                imageReceiver.h1 = new hd8((Object) this, (Object) ug2Var, (Object) wallPaper2, (byte) 18);
                                ut5.z().J(imageReceiver, null);
                            }
                        } else if (eybVar != null && eybVar.r == null) {
                            int i19 = (int) (eybVar.p * 100.0f);
                            Drawable drawable = ug2Var.b;
                            if (drawable instanceof ao7) {
                                ao7 ao7Var7 = (ao7) drawable;
                                ao7Var7.v(i19, ao7Var7.t);
                            }
                            hh2.s.b(new ly8((Object) this, (Object) ug2Var, i19, (byte) 29));
                        }
                    }
                }
                if (!z) {
                    this.I.animate().cancel();
                    this.I.setScaleX(1.0f);
                    this.I.setScaleY(1.0f);
                    bm.r(this.K);
                    if (this.I.getImageReceiver().y() != null) {
                        this.I.getImageReceiver().y().stop();
                        this.I.getImageReceiver().y().J(0, false, false);
                    }
                }
                f24Var2 = this.H.a;
                if (f24Var2 != null || f24Var2.l()) {
                    setContentDescription(ki6.M0(2131752176, null));
                }
                nzb nzbVar = this.H.a.c;
                if (nzbVar != null && (str = nzbVar.b) == null) {
                    str = nzbVar.a;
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
        this.I.setVisibility((ug2Var.a.l() || this.U == null) ? 0 : 8);
        if (!z2) {
        }
        if (z) {
        }
        k1cVar = this.f;
        ug2Var2 = this.H;
        if (ug2Var2 != null) {
            e24 e24Var4 = (e24) f24Var.f.get(ug2Var2.c);
            int i72 = e24Var4.h;
            if (this.V != 0) {
            }
            Paint paint4 = k1cVar.c;
            Paint paint22 = k1cVar.a;
            Paint paint32 = k1cVar.b;
            paint4.setColor(i72);
            paint32.setColor(e24Var4.i);
            if (!this.H.a.l()) {
            }
            int alpha2 = paint22.getAlpha();
            paint22.setColor(u0);
            paint22.setAlpha(alpha2);
            ug2 ug2Var52 = this.H;
            tr5Var = (tr5) ug2Var52.a.f.get(ug2Var52.c);
            if (tr5Var != null) {
            }
            ug2 ug2Var72 = this.H;
            e24 e24Var32 = (e24) ug2Var72.a.f.get(ug2Var72.c);
            ug2Var3 = this.H;
            if (ug2Var3 != null) {
            }
            k1cVar.d = ug2Var4.b;
            invalidate();
        }
        h = ug2Var.a.h(this.W);
        f24 f24Var52 = ug2Var.a;
        int i182 = this.W;
        if (h == 0) {
        }
        if (!z) {
        }
        f24Var2 = this.H.a;
        if (f24Var2 != null) {
        }
        setContentDescription(ki6.M0(2131752176, null));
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
            byte b = 7;
            ofFloat.addUpdateListener(new yjb(this, b));
            this.E.addListener(new kaa(b, this, z));
            this.E.setDuration(250L);
            this.E.start();
        }
        this.a0 = z;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        uv7.e().b(this, uv7.n4);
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
        uv7.e().n(this, uv7.n4);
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
            int M = bm.M(b == 0 ? 77.0f : 83.0f);
            int size2 = View.MeasureSpec.getSize(i2);
            if (size2 == 0) {
                size2 = (int) (M * 1.35f);
            }
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        mf0 mf0Var = this.I;
        mf0Var.setPivotY(mf0Var.getMeasuredHeight());
        mf0Var.setPivotX(mf0Var.getMeasuredWidth() / 2.0f);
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
        int i2 = gyb.c5;
        cyb cybVar = this.y;
        this.s.setColor(gyb.u0(i2, cybVar));
        TextPaint textPaint = this.F;
        if (textPaint != null) {
            textPaint.setColor(gyb.u0(gyb.If, cybVar));
        }
        invalidate();
    }

    public void setFallbackWallpaper(TLRPC.WallPaper wallPaper) {
        if (this.U != wallPaper) {
            this.U = wallPaper;
            ug2 ug2Var = this.H;
            if (ug2Var != null) {
                this.H = null;
                g(ug2Var, 0L, false);
            }
        }
    }

    @Override // zxb
    public final void updateColors() {
        cyb cybVar = this.y;
        try {
            this.s.setColor(gyb.u0(gyb.c5, cybVar));
            TextPaint textPaint = this.F;
            if (textPaint != null) {
                textPaint.setColor(gyb.u0(gyb.If, cybVar));
            }
            invalidate();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override // zxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
