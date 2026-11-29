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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class cub extends FrameLayout implements kp7, tqb {
    public ValueAnimator E;
    public TextPaint F;
    public StaticLayout G;
    public tf2 H;
    public final df0 I;
    public final int J;
    public bab K;
    public final byte L;
    public int M;
    public float N;
    public j92 O;
    public boolean P;
    public final ImageReceiver Q;
    public rc0 R;
    public final s57 S;
    public final s57 T;
    public TLRPC.WallPaper U;
    public long V;
    public int W;
    public final float a;
    public boolean a0;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public bub f;
    public bub h;
    public float n;
    public final Paint r;
    public final Paint s;
    public final RectF w;
    private final Path x;
    public final wqb y;

    /* JADX WARN: Multi-variable type inference failed */
    public cub(int i, int i2, wqb wqbVar, Context context) {
        super(context);
        this.a = hm.L(8.0f);
        this.b = hm.L(6.0f);
        this.c = hm.L(4.0f);
        this.d = hm.L(21.0f);
        this.e = hm.L(41.0f);
        this.f = new bub(this);
        this.n = 1.0f;
        Paint paint = new Paint(1);
        this.r = paint;
        this.s = new Paint(1);
        this.w = new RectF();
        this.x = new Path();
        this.S = new s57(0, true, false, null);
        this.T = new s57(0, false, false, null);
        this.L = i2;
        this.J = i;
        this.y = wqbVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.Q = imageReceiver;
        imageReceiver.q0(hm.L(8.0f));
        asb.h(brb.i5, wqbVar, this);
        df0 df0Var = new df0(context);
        this.I = df0Var;
        df0Var.getImageReceiver().B0 = true;
        df0Var.getImageReceiver().v0 = false;
        df0Var.getImageReceiver().M(0);
        if (i2 == 0 || i2 == 3 || i2 == 2) {
            addView(df0Var, dve.d(28, 28.0f, 81, 0.0f, 0.0f, 0.0f, 12.0f));
        } else {
            addView(df0Var, dve.d(36, 36.0f, 81, 0.0f, 0.0f, 0.0f, 12.0f));
        }
        paint.setStrokeWidth(hm.L(2.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(551805923);
    }

    public static Bitmap f(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        float max = Math.max(hm.L(120.0f) / bitmap.getWidth(), hm.L(140.0f) / bitmap.getHeight());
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
        TextPaint textPaint = new TextPaint(op7.M1);
        this.F = textPaint;
        textPaint.setColor(brb.v0(brb.Of, this.y));
        this.F.setTextSize(hm.L(d()));
        this.F.setTypeface(hm.o());
        int L = hm.L(52.0f);
        byte b = this.L;
        if (b == 3 || b == 4) {
            L = hm.L(77.0f);
        }
        String c = c();
        TextPaint textPaint2 = this.F;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        StaticLayout d = i3b.d(c, textPaint2, true, L, 3);
        this.G = d;
        return d;
    }

    public String c() {
        return nd6.M0(2131752150, null);
    }

    public int d() {
        return 14;
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.l4) {
            invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        bub bubVar;
        bub bubVar2;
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
        if (this.n != 1.0f && (bubVar2 = this.h) != null) {
            bubVar2.b(canvas, 1.0f);
        }
        float f = this.n;
        if (f != 0.0f) {
            this.f.b(canvas, f);
        }
        if (this.n != 1.0f && (bubVar = this.h) != null) {
            bubVar.a(canvas, 1.0f);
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
            hm.r(this.K);
            this.I.setVisibility(0);
            if (!this.I.getImageReceiver().y().l0) {
                this.I.getImageReceiver().y().I(0, true, false);
                this.I.getImageReceiver().y().start();
            }
            this.I.animate().scaleX(2.0f).scaleY(2.0f).setDuration(300L).setInterpolator(hm.H).start();
            bab babVar = new bab(this, (byte) 26);
            this.K = babVar;
            hm.d3(babVar, 2500L);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x03ca  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x018f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(tf2 tf2Var, long j, boolean z) {
        long j2;
        bub bubVar;
        tf2 tf2Var2;
        long h;
        TLRPC.TL_theme tL_theme;
        TLRPC.Document document;
        j04 j04Var;
        bn5 bn5Var;
        tf2 tf2Var3;
        Drawable drawable;
        tf2 tf2Var4;
        int i;
        int i2;
        int i3;
        int i4;
        lj7 lj7Var;
        j04 j04Var2;
        j92 j92Var;
        j92 j92Var2;
        boolean z2 = this.H != tf2Var;
        int i5 = this.W;
        int i6 = tf2Var.c;
        boolean z3 = i5 != i6;
        this.W = i6;
        this.H = tf2Var;
        TLRPC.Document e = tf2Var.a.e();
        j04 j04Var3 = tf2Var.a;
        if (j04Var3.d instanceof TLRPC.TL_chatThemeUniqueGift) {
            Long l = (Long) gg2.e(j04Var3.g).r.get(((TLRPC.TL_chatThemeUniqueGift) j04Var3.d).gift.slug);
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
                        this.R = new rc0((wqb) null);
                    }
                    TLObject c2 = ye7.t1(this.J).c2(this.V);
                    this.R.o(c2);
                    this.Q.U(c2, this.R, null);
                } else {
                    this.Q.f();
                }
                if (z2) {
                    bab babVar = this.K;
                    if (babVar != null) {
                        hm.r(babVar);
                        this.K = null;
                    }
                    this.I.animate().cancel();
                    this.I.setScaleX(1.0f);
                    this.I.setScaleY(1.0f);
                }
                if (z2) {
                    Drawable f = e != null ? sq3.f(e, brb.c7, 0.2f, null) : null;
                    if (f == null) {
                        uw3.k(tf2Var.a.e);
                        f = uw3.g(tf2Var.a.e);
                    }
                    this.I.n(ep5.b(e), "50_50", f, null);
                    tf2Var.a.getClass();
                    TLRPC.WallPaper wallPaper = this.U;
                    boolean z4 = this.P;
                    if (wallPaper != null) {
                        if (z4 && (j92Var2 = this.O) != null) {
                            j92Var2.g(this);
                        }
                        j92 j92Var3 = new j92(wallPaper, false, true);
                        this.O = j92Var3;
                        j92Var3.b = this;
                        lj7 lj7Var2 = j92Var3.f;
                        if (lj7Var2 != null) {
                            lj7Var2.p(this);
                        }
                        if (this.P) {
                            this.O.f(this);
                        }
                    } else {
                        if (z4 && (j92Var = this.O) != null) {
                            j92Var.g(this);
                        }
                        this.O = null;
                    }
                }
                this.I.setVisibility((tf2Var.a.l() || this.U == null) ? 0 : 8);
                if (!z2 || z3) {
                    if (z) {
                        this.n = 1.0f;
                    } else {
                        this.n = 0.0f;
                        this.h = this.f;
                        this.f = new bub(this);
                        invalidate();
                    }
                    bubVar = this.f;
                    tf2Var2 = this.H;
                    if (tf2Var2 != null && (j04Var = tf2Var2.a) != null) {
                        i04 i04Var = (i04) j04Var.f.get(tf2Var2.c);
                        int i7 = i04Var.h;
                        if (this.V != 0) {
                            i7 = i04Var.k;
                        }
                        Paint paint = bubVar.c;
                        Paint paint2 = bubVar.a;
                        Paint paint3 = bubVar.b;
                        paint.setColor(i7);
                        paint3.setColor(i04Var.i);
                        int v0 = !this.H.a.l() ? brb.v0(brb.Fi, this.y) : i04Var.j;
                        int alpha = paint2.getAlpha();
                        paint2.setColor(v0);
                        paint2.setAlpha(alpha);
                        tf2 tf2Var5 = this.H;
                        bn5Var = (bn5) tf2Var5.a.f.get(tf2Var5.c);
                        if (bn5Var != null) {
                            i04 i04Var2 = (i04) bn5Var;
                            if (i04Var2.a() != 0) {
                                tf2 tf2Var6 = this.H;
                                int i8 = ((i04) tf2Var6.a.f.get(tf2Var6.c)).d;
                                ArrayList<Integer> arrayList = i04Var2.b(i8).message_colors;
                                if (arrayList.size() > 1) {
                                    int[] iArr = new int[arrayList.size()];
                                    for (int i9 = 0; i9 != arrayList.size(); i9++) {
                                        iArr[i9] = arrayList.get(i9).intValue() | (-16777216);
                                    }
                                    float L = this.c + hm.L(8.0f);
                                    paint3.setShader(new LinearGradient(0.0f, L, 0.0f, L + this.d, iArr, (float[]) null, Shader.TileMode.CLAMP));
                                } else {
                                    paint3.setShader(null);
                                }
                                paint3.setAlpha(op7.d4);
                                tf2Var4 = this.H;
                                if (tf2Var4 != null) {
                                    if (i8 >= 0) {
                                        TLRPC.WallPaperSettings wallPaperSettings = i04Var2.b(i8).wallpaper.settings;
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
                                    if (i2 != 0) {
                                        lj7Var = new lj7(i, i2, i3, i4, true, false);
                                        this.M = lj7Var.f();
                                    } else {
                                        lj7 lj7Var3 = new lj7(i, i, i, i, true, false);
                                        this.M = -16777216;
                                        lj7Var = lj7Var3;
                                    }
                                    tf2Var4 = this.H;
                                    tf2Var4.b = lj7Var;
                                }
                                bubVar.d = tf2Var4.b;
                                invalidate();
                            }
                        }
                        tf2 tf2Var7 = this.H;
                        i04 i04Var3 = (i04) tf2Var7.a.f.get(tf2Var7.c);
                        tf2Var3 = this.H;
                        if (tf2Var3 != null) {
                            tf2Var4 = tf2Var3;
                        } else {
                            int i13 = i04Var3.k;
                            int i14 = i04Var3.l;
                            int i15 = i04Var3.m;
                            int i16 = i04Var3.n;
                            if (i04Var3.a.i(false) != null) {
                                if (i14 != 0) {
                                    lj7 lj7Var4 = new lj7(i13, i14, i15, i16, true, false);
                                    this.M = lj7Var4.f();
                                    drawable = lj7Var4;
                                } else {
                                    Drawable lj7Var5 = new lj7(i13, i13, i13, i13, true, false);
                                    this.M = -16777216;
                                    drawable = lj7Var5;
                                }
                            } else if (i13 != 0) {
                                drawable = i14 != 0 ? new lj7(i13, i14, i15, i16, true, false) : new ColorDrawable(i13);
                            } else {
                                arb arbVar = i04Var3.a;
                                if (arbVar == null || (arbVar.Q <= 0 && arbVar.c == null)) {
                                    j04 j04Var4 = this.H.a;
                                    if (j04Var4 == null || !j04Var4.l()) {
                                        drawable = new lj7(-2368069, -9722489, -2762611, -7817084, true, false);
                                    }
                                    drawable = null;
                                } else {
                                    float L2 = hm.L(112.0f);
                                    float L3 = hm.L(134.0f);
                                    arb arbVar2 = i04Var3.a;
                                    Bitmap d1 = hm.d1(L2, L3, arbVar2.c, arbVar2.b, arbVar2.Q);
                                    if (d1 != null) {
                                        BitmapDrawable bitmapDrawable = new BitmapDrawable(d1);
                                        bitmapDrawable.setFilterBitmap(true);
                                        drawable = bitmapDrawable;
                                    }
                                    drawable = null;
                                }
                            }
                            tf2Var4 = this.H;
                            tf2Var4.b = drawable;
                        }
                        bubVar.d = tf2Var4.b;
                        invalidate();
                    }
                    h = tf2Var.a.h(this.W);
                    j04 j04Var5 = tf2Var.a;
                    int i17 = this.W;
                    if (h == 0) {
                        TLRPC.WallPaper j3 = j04Var5.j(i17);
                        if (j3 != null) {
                            tf2Var.a.p(this.W, new gg(this, h, tf2Var, j3.settings.intensity, (byte) 5));
                        }
                    } else {
                        SparseArray sparseArray = j04Var5.i(i17).b0;
                        zqb zqbVar = sparseArray != null ? (zqb) sparseArray.get(((i04) tf2Var.a.f.get(this.W)).e) : null;
                        if (zqbVar != null && (tL_theme = zqbVar.r) != null && tL_theme.settings.size() > 0) {
                            TLRPC.WallPaper wallPaper2 = zqbVar.r.settings.get(0).wallpaper;
                            if (wallPaper2 != null && (document = wallPaper2.document) != null) {
                                ep5 c = ep5.c(ad4.w(document.thumbs, op7.E1, false, null, false), document);
                                ImageReceiver imageReceiver = new ImageReceiver(null);
                                imageReceiver.A1 = false;
                                imageReceiver.d0(c, "120_140", null, null, null, 1);
                                imageReceiver.h1 = new w68((Object) this, (Object) tf2Var, (Object) wallPaper2, (byte) 18);
                                dp5.z().I(imageReceiver, null);
                            }
                        } else if (zqbVar != null && zqbVar.r == null) {
                            int i18 = (int) (zqbVar.p * 100.0f);
                            Drawable drawable2 = tf2Var.b;
                            if (drawable2 instanceof lj7) {
                                lj7 lj7Var6 = (lj7) drawable2;
                                lj7Var6.r(i18, lj7Var6.u);
                            }
                            gg2.s.c(new p59((Object) this, (Object) tf2Var, i18, (byte) 25));
                        }
                    }
                }
                if (!z) {
                    this.I.animate().cancel();
                    this.I.setScaleX(1.0f);
                    this.I.setScaleY(1.0f);
                    hm.r(this.K);
                    if (this.I.getImageReceiver().y() != null) {
                        this.I.getImageReceiver().y().stop();
                        this.I.getImageReceiver().y().I(0, false, false);
                    }
                }
                j04Var2 = this.H.a;
                if (j04Var2 != null || j04Var2.l()) {
                    setContentDescription(nd6.M0(2131752150, null));
                }
                fsb fsbVar = this.H.a.c;
                if (fsbVar != null && (str = fsbVar.b) == null) {
                    str = fsbVar.a;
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
        this.I.setVisibility((tf2Var.a.l() || this.U == null) ? 0 : 8);
        if (!z2) {
        }
        if (z) {
        }
        bubVar = this.f;
        tf2Var2 = this.H;
        if (tf2Var2 != null) {
            i04 i04Var4 = (i04) j04Var.f.get(tf2Var2.c);
            int i72 = i04Var4.h;
            if (this.V != 0) {
            }
            Paint paint4 = bubVar.c;
            Paint paint22 = bubVar.a;
            Paint paint32 = bubVar.b;
            paint4.setColor(i72);
            paint32.setColor(i04Var4.i);
            if (!this.H.a.l()) {
            }
            int alpha2 = paint22.getAlpha();
            paint22.setColor(v0);
            paint22.setAlpha(alpha2);
            tf2 tf2Var52 = this.H;
            bn5Var = (bn5) tf2Var52.a.f.get(tf2Var52.c);
            if (bn5Var != null) {
            }
            tf2 tf2Var72 = this.H;
            i04 i04Var32 = (i04) tf2Var72.a.f.get(tf2Var72.c);
            tf2Var3 = this.H;
            if (tf2Var3 != null) {
            }
            bubVar.d = tf2Var4.b;
            invalidate();
        }
        h = tf2Var.a.h(this.W);
        j04 j04Var52 = tf2Var.a;
        int i172 = this.W;
        if (h == 0) {
        }
        if (!z) {
        }
        j04Var2 = this.H.a;
        if (j04Var2 != null) {
        }
        setContentDescription(nd6.M0(2131752150, null));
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
            ofFloat.addUpdateListener(new pia(this, (byte) 27));
            this.E.addListener(new b4a((byte) 7, this, z));
            this.E.setDuration(250L);
            this.E.start();
        }
        this.a0 = z;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        op7.e().b(this, op7.l4);
        this.P = true;
        j92 j92Var = this.O;
        if (j92Var != null) {
            j92Var.f(this);
        }
        this.Q.I();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        op7.e().n(this, op7.l4);
        this.P = false;
        j92 j92Var = this.O;
        if (j92Var != null) {
            j92Var.g(this);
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
            int L = hm.L(b == 0 ? 77.0f : 83.0f);
            int size2 = View.MeasureSpec.getSize(i2);
            if (size2 == 0) {
                size2 = (int) (L * 1.35f);
            }
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(L, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        df0 df0Var = this.I;
        df0Var.setPivotY(df0Var.getMeasuredHeight());
        df0Var.setPivotX(df0Var.getMeasuredWidth() / 2.0f);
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
        int i2 = brb.i5;
        wqb wqbVar = this.y;
        this.s.setColor(brb.v0(i2, wqbVar));
        TextPaint textPaint = this.F;
        if (textPaint != null) {
            textPaint.setColor(brb.v0(brb.Of, wqbVar));
        }
        invalidate();
    }

    public void setFallbackWallpaper(TLRPC.WallPaper wallPaper) {
        if (this.U != wallPaper) {
            this.U = wallPaper;
            tf2 tf2Var = this.H;
            if (tf2Var != null) {
                this.H = null;
                g(tf2Var, 0L, false);
            }
        }
    }

    @Override // tqb
    public final void updateColors() {
        wqb wqbVar = this.y;
        try {
            this.s.setColor(brb.v0(brb.i5, wqbVar));
            TextPaint textPaint = this.F;
            if (textPaint != null) {
                textPaint.setColor(brb.v0(brb.Of, wqbVar));
            }
            invalidate();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
