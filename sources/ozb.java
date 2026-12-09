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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public class ozb extends FrameLayout implements zu7, fwb {
    public ValueAnimator E;
    public TextPaint F;
    public StaticLayout G;
    public mg2 H;
    public final lf0 I;
    public final int J;
    public psb K;
    public final byte L;
    public int M;
    public float N;
    public da2 O;
    public boolean P;
    public final ImageReceiver Q;
    public zc0 R;
    public final n97 S;
    public final n97 T;
    public TLRPC.WallPaper U;
    public long V;
    public int W;
    public final float a;
    public boolean a0;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public nzb f;
    public nzb h;
    public float n;
    public final Paint r;
    public final Paint s;
    public final RectF w;
    private final Path x;
    public final iwb y;

    /* JADX WARN: Multi-variable type inference failed */
    public ozb(int i, int i2, iwb iwbVar, Context context) {
        super(context);
        this.a = bm.M(8.0f);
        this.b = bm.M(6.0f);
        this.c = bm.M(4.0f);
        this.d = bm.M(21.0f);
        this.e = bm.M(41.0f);
        this.f = new nzb(this);
        this.n = 1.0f;
        Paint paint = new Paint(1);
        this.r = paint;
        this.s = new Paint(1);
        this.w = new RectF();
        this.x = new Path();
        this.S = new n97(0, true, false, null);
        this.T = new n97(0, false, false, null);
        this.L = i2;
        this.J = i;
        this.y = iwbVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.Q = imageReceiver;
        imageReceiver.q0(bm.M(8.0f));
        lxb.h(nwb.i5, iwbVar, this);
        lf0 lf0Var = new lf0(context);
        this.I = lf0Var;
        lf0Var.getImageReceiver().B0 = true;
        lf0Var.getImageReceiver().v0 = false;
        lf0Var.getImageReceiver().M(0);
        if (i2 == 0 || i2 == 3 || i2 == 2) {
            addView(lf0Var, k1f.d(28, 28.0f, 81, 0.0f, 0.0f, 0.0f, 12.0f));
        } else {
            addView(lf0Var, k1f.d(36, 36.0f, 81, 0.0f, 0.0f, 0.0f, 12.0f));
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
        TextPaint textPaint = new TextPaint(dv7.M1);
        this.F = textPaint;
        textPaint.setColor(nwb.w0(nwb.Of, this.y));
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
        StaticLayout d = z8b.d(c, textPaint2, true, M, 3);
        this.G = d;
        return d;
    }

    public String c() {
        return kh6.M0(2131752175, null);
    }

    public int d() {
        return 14;
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == dv7.n4) {
            invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        nzb nzbVar;
        nzb nzbVar2;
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
        if (this.n != 1.0f && (nzbVar2 = this.h) != null) {
            nzbVar2.b(canvas, 1.0f);
        }
        float f = this.n;
        if (f != 0.0f) {
            this.f.b(canvas, f);
        }
        if (this.n != 1.0f && (nzbVar = this.h) != null) {
            nzbVar.a(canvas, 1.0f);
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
            psb psbVar = new psb(this, (byte) 9);
            this.K = psbVar;
            bm.g3(psbVar, 2500L);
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
    public final void g(mg2 mg2Var, long j, boolean z) {
        long j2;
        nzb nzbVar;
        mg2 mg2Var2;
        long h;
        TLRPC.TL_theme tL_theme;
        TLRPC.Document document;
        r14 r14Var;
        uq5 uq5Var;
        mg2 mg2Var3;
        Drawable kn7Var;
        mg2 mg2Var4;
        int i;
        int i2;
        int i3;
        int i4;
        kn7 kn7Var2;
        r14 r14Var2;
        da2 da2Var;
        da2 da2Var2;
        boolean z2 = this.H != mg2Var;
        int i5 = this.W;
        int i6 = mg2Var.c;
        boolean z3 = i5 != i6;
        this.W = i6;
        this.H = mg2Var;
        TLRPC.Document e = mg2Var.a.e();
        r14 r14Var3 = mg2Var.a;
        if (r14Var3.d instanceof TLRPC.TL_chatThemeUniqueGift) {
            Long l = (Long) zg2.e(r14Var3.g).r.get(((TLRPC.TL_chatThemeUniqueGift) r14Var3.d).gift.slug);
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
                        this.R = new zc0((iwb) null);
                    }
                    TLObject b2 = xi7.s1(this.J).b2(this.V);
                    this.R.o(b2);
                    this.Q.U(b2, this.R, null);
                } else {
                    this.Q.f();
                }
                if (z2) {
                    psb psbVar = this.K;
                    if (psbVar != null) {
                        bm.r(psbVar);
                        this.K = null;
                    }
                    this.I.animate().cancel();
                    this.I.setScaleX(1.0f);
                    this.I.setScaleY(1.0f);
                }
                if (z2) {
                    Drawable f = e != null ? vr3.f(e, nwb.c7, 0.2f, null) : null;
                    if (f == null) {
                        dy3.k(mg2Var.a.e);
                        f = dy3.g(mg2Var.a.e);
                    }
                    this.I.n(ws5.b(e), "50_50", f, null);
                    mg2Var.a.getClass();
                    TLRPC.WallPaper wallPaper = this.U;
                    boolean z4 = this.P;
                    if (wallPaper != null) {
                        if (z4 && (da2Var2 = this.O) != null) {
                            da2Var2.g(this);
                        }
                        da2 da2Var3 = new da2(wallPaper, false, true);
                        this.O = da2Var3;
                        da2Var3.b = this;
                        kn7 kn7Var3 = da2Var3.f;
                        if (kn7Var3 != null) {
                            kn7Var3.s(this);
                        }
                        if (this.P) {
                            this.O.f(this);
                        }
                    } else {
                        if (z4 && (da2Var = this.O) != null) {
                            da2Var.g(this);
                        }
                        this.O = null;
                    }
                }
                this.I.setVisibility((mg2Var.a.l() || this.U == null) ? 0 : 8);
                if (!z2 || z3) {
                    if (z) {
                        this.n = 1.0f;
                    } else {
                        this.n = 0.0f;
                        this.h = this.f;
                        this.f = new nzb(this);
                        invalidate();
                    }
                    nzbVar = this.f;
                    mg2Var2 = this.H;
                    if (mg2Var2 != null && (r14Var = mg2Var2.a) != null) {
                        q14 q14Var = (q14) r14Var.f.get(mg2Var2.c);
                        int i7 = q14Var.h;
                        if (this.V != 0) {
                            i7 = q14Var.k;
                        }
                        Paint paint = nzbVar.c;
                        Paint paint2 = nzbVar.a;
                        Paint paint3 = nzbVar.b;
                        paint.setColor(i7);
                        paint3.setColor(q14Var.i);
                        int w0 = !this.H.a.l() ? nwb.w0(nwb.Di, this.y) : q14Var.j;
                        int alpha = paint2.getAlpha();
                        paint2.setColor(w0);
                        paint2.setAlpha(alpha);
                        mg2 mg2Var5 = this.H;
                        uq5Var = (uq5) mg2Var5.a.f.get(mg2Var5.c);
                        if (uq5Var != null) {
                            q14 q14Var2 = (q14) uq5Var;
                            if (q14Var2.a() != 0) {
                                mg2 mg2Var6 = this.H;
                                int i8 = ((q14) mg2Var6.a.f.get(mg2Var6.c)).d;
                                ArrayList<Integer> arrayList = q14Var2.b(i8).message_colors;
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
                                paint3.setAlpha(dv7.d4);
                                mg2Var4 = this.H;
                                if (mg2Var4 != null) {
                                    if (i8 >= 0) {
                                        TLRPC.WallPaperSettings wallPaperSettings = q14Var2.b(i8).wallpaper.settings;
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
                                        kn7Var2 = new kn7(false, i13, i2, i3, i4);
                                        this.M = kn7Var2.e();
                                    } else {
                                        kn7 kn7Var4 = new kn7(false, i, i13, i13, i);
                                        this.M = -16777216;
                                        kn7Var2 = kn7Var4;
                                    }
                                    mg2Var4 = this.H;
                                    mg2Var4.b = kn7Var2;
                                }
                                nzbVar.d = mg2Var4.b;
                                invalidate();
                            }
                        }
                        mg2 mg2Var7 = this.H;
                        q14 q14Var3 = (q14) mg2Var7.a.f.get(mg2Var7.c);
                        mg2Var3 = this.H;
                        if (mg2Var3 != null) {
                            mg2Var4 = mg2Var3;
                        } else {
                            int i14 = q14Var3.k;
                            int i15 = q14Var3.l;
                            int i16 = q14Var3.m;
                            int i17 = q14Var3.n;
                            if (q14Var3.a.i(false) != null) {
                                if (i15 != 0) {
                                    kn7 kn7Var5 = new kn7(false, i14, i15, i16, i17);
                                    this.M = kn7Var5.e();
                                    kn7Var = kn7Var5;
                                } else {
                                    Drawable kn7Var6 = new kn7(false, i14, i14, i14, i14);
                                    this.M = -16777216;
                                    kn7Var = kn7Var6;
                                }
                            } else if (i14 != 0) {
                                kn7Var = i15 != 0 ? new kn7(false, i14, i15, i16, i17) : new ColorDrawable(i14);
                            } else {
                                mwb mwbVar = q14Var3.a;
                                if (mwbVar == null || (mwbVar.Q <= 0 && mwbVar.c == null)) {
                                    r14 r14Var4 = this.H.a;
                                    if (r14Var4 == null || !r14Var4.l()) {
                                        kn7Var = new kn7(false, -2368069, -9722489, -2762611, -7817084);
                                    }
                                    kn7Var = null;
                                } else {
                                    float M2 = bm.M(112.0f);
                                    float M3 = bm.M(134.0f);
                                    mwb mwbVar2 = q14Var3.a;
                                    Bitmap g1 = bm.g1(M2, M3, mwbVar2.c, mwbVar2.b, mwbVar2.Q);
                                    if (g1 != null) {
                                        BitmapDrawable bitmapDrawable = new BitmapDrawable(g1);
                                        bitmapDrawable.setFilterBitmap(true);
                                        kn7Var = bitmapDrawable;
                                    }
                                    kn7Var = null;
                                }
                            }
                            mg2Var4 = this.H;
                            mg2Var4.b = kn7Var;
                        }
                        nzbVar.d = mg2Var4.b;
                        invalidate();
                    }
                    h = mg2Var.a.h(this.W);
                    r14 r14Var5 = mg2Var.a;
                    int i18 = this.W;
                    if (h == 0) {
                        TLRPC.WallPaper j3 = r14Var5.j(i18);
                        if (j3 != null) {
                            mg2Var.a.p(this.W, new ag(this, h, mg2Var, j3.settings.intensity));
                        }
                    } else {
                        SparseArray sparseArray = r14Var5.i(i18).b0;
                        lwb lwbVar = sparseArray != null ? (lwb) sparseArray.get(((q14) mg2Var.a.f.get(this.W)).e) : null;
                        if (lwbVar != null && (tL_theme = lwbVar.r) != null && tL_theme.settings.size() > 0) {
                            TLRPC.WallPaper wallPaper2 = lwbVar.r.settings.get(0).wallpaper;
                            if (wallPaper2 != null && (document = wallPaper2.document) != null) {
                                ws5 c = ws5.c(hf4.x(document.thumbs, dv7.E1, false, null, false), document);
                                ImageReceiver imageReceiver = new ImageReceiver(null);
                                imageReceiver.A1 = false;
                                imageReceiver.d0(c, "120_140", null, null, null, 1);
                                imageReceiver.h1 = new ic8((Object) this, (Object) mg2Var, (Object) wallPaper2, (byte) 18);
                                vs5.z().J(imageReceiver, null);
                            }
                        } else if (lwbVar != null && lwbVar.r == null) {
                            int i19 = (int) (lwbVar.p * 100.0f);
                            Drawable drawable = mg2Var.b;
                            if (drawable instanceof kn7) {
                                kn7 kn7Var7 = (kn7) drawable;
                                kn7Var7.u(i19, kn7Var7.t);
                            }
                            zg2.s.b(new qz8((Object) this, (Object) mg2Var, i19, (byte) 28));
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
                r14Var2 = this.H.a;
                if (r14Var2 != null || r14Var2.l()) {
                    setContentDescription(kh6.M0(2131752175, null));
                }
                qxb qxbVar = this.H.a.c;
                if (qxbVar != null && (str = qxbVar.b) == null) {
                    str = qxbVar.a;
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
        this.I.setVisibility((mg2Var.a.l() || this.U == null) ? 0 : 8);
        if (!z2) {
        }
        if (z) {
        }
        nzbVar = this.f;
        mg2Var2 = this.H;
        if (mg2Var2 != null) {
            q14 q14Var4 = (q14) r14Var.f.get(mg2Var2.c);
            int i72 = q14Var4.h;
            if (this.V != 0) {
            }
            Paint paint4 = nzbVar.c;
            Paint paint22 = nzbVar.a;
            Paint paint32 = nzbVar.b;
            paint4.setColor(i72);
            paint32.setColor(q14Var4.i);
            if (!this.H.a.l()) {
            }
            int alpha2 = paint22.getAlpha();
            paint22.setColor(w0);
            paint22.setAlpha(alpha2);
            mg2 mg2Var52 = this.H;
            uq5Var = (uq5) mg2Var52.a.f.get(mg2Var52.c);
            if (uq5Var != null) {
            }
            mg2 mg2Var72 = this.H;
            q14 q14Var32 = (q14) mg2Var72.a.f.get(mg2Var72.c);
            mg2Var3 = this.H;
            if (mg2Var3 != null) {
            }
            nzbVar.d = mg2Var4.b;
            invalidate();
        }
        h = mg2Var.a.h(this.W);
        r14 r14Var52 = mg2Var.a;
        int i182 = this.W;
        if (h == 0) {
        }
        if (!z) {
        }
        r14Var2 = this.H.a;
        if (r14Var2 != null) {
        }
        setContentDescription(kh6.M0(2131752175, null));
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
            ofFloat.addUpdateListener(new whb(this, b));
            this.E.addListener(new h9a(b, this, z));
            this.E.setDuration(250L);
            this.E.start();
        }
        this.a0 = z;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        dv7.e().b(this, dv7.n4);
        this.P = true;
        da2 da2Var = this.O;
        if (da2Var != null) {
            da2Var.f(this);
        }
        this.Q.I();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        dv7.e().n(this, dv7.n4);
        this.P = false;
        da2 da2Var = this.O;
        if (da2Var != null) {
            da2Var.g(this);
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
        int i2 = nwb.i5;
        iwb iwbVar = this.y;
        this.s.setColor(nwb.w0(i2, iwbVar));
        TextPaint textPaint = this.F;
        if (textPaint != null) {
            textPaint.setColor(nwb.w0(nwb.Of, iwbVar));
        }
        invalidate();
    }

    public void setFallbackWallpaper(TLRPC.WallPaper wallPaper) {
        if (this.U != wallPaper) {
            this.U = wallPaper;
            mg2 mg2Var = this.H;
            if (mg2Var != null) {
                this.H = null;
                g(mg2Var, 0L, false);
            }
        }
    }

    @Override // fwb
    public final void updateColors() {
        iwb iwbVar = this.y;
        try {
            this.s.setColor(nwb.w0(nwb.i5, iwbVar));
            TextPaint textPaint = this.F;
            if (textPaint != null) {
                textPaint.setColor(nwb.w0(nwb.Of, iwbVar));
            }
            invalidate();
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
    }
}
