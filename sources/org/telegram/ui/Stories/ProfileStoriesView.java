package org.telegram.ui.Stories;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.OvershootInterpolator;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public class ProfileStoriesView extends View implements tw7 {
    public static final /* synthetic */ int t0 = 0;
    public hd9 E;
    public boolean F;
    public boolean G;
    public float H;
    public float I;
    public float J;
    public int K;
    public xhb L;
    public final mib M;
    public final yhb N;
    public float O;
    public float P;
    public final RectF Q;
    public final RectF R;
    public final RectF S;
    private final Path T;
    public final gn U;
    public final gn V;
    public final gn W;
    public final Paint a;
    public float a0;
    public final Paint b;
    public ValueAnimator b0;
    public final int c;
    private final Path c0;
    public final long d;
    public final Matrix d0;
    public final boolean e;
    public final PathMeasure e0;
    public final bm6 f;
    private final Path f0;
    public float g0;
    public final z09 h;
    public float h0;
    public float i0;
    public float j0;
    public float k0;
    public boolean l0;
    public final gn m0;
    public final io n;
    public final gn n0;
    public final hm8 o0;
    public final i69 p0;
    public long q0;
    public int r;
    public float r0;
    public int s;
    public float s0;
    public k69 w;
    public final ArrayList x;
    public boolean y;

    public ProfileStoriesView(Context context, int i, long j, boolean z, bm6 bm6Var, z09 z09Var, k0c k0cVar) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        Paint paint3 = new Paint(1);
        io ioVar = new io(false, true, true);
        this.n = ioVar;
        Paint paint4 = new Paint(1);
        this.x = new ArrayList();
        Paint paint5 = new Paint(1);
        this.H = 1.0f;
        this.I = 1.0f;
        this.M = new mib(this);
        this.Q = new RectF();
        this.R = new RectF();
        this.S = new RectF();
        this.T = new Path();
        a73 a73Var = a73.h;
        this.U = new gn(this, 0L, 480L, a73Var);
        this.V = new gn(this, 0L, 240L, a73Var);
        this.W = new gn(this, 0L, 150L, a73.f);
        this.a0 = 1.0f;
        this.c0 = new Path();
        this.d0 = new Matrix();
        this.e0 = new PathMeasure();
        this.f0 = new Path();
        this.m0 = new gn(this, 0L, 350L, a73Var);
        this.n0 = new gn(this, 0L, 350L, a73Var);
        c19 c19Var = (c19) this;
        this.o0 = new hm8(c19Var, (byte) 4);
        this.p0 = new i69(c19Var, (byte) 0);
        this.c = i;
        this.d = j;
        this.e = z;
        this.f = bm6Var;
        this.h = z09Var;
        z09Var.getImageReceiver().E1 = new i69(c19Var, (byte) 1);
        this.N = pk7.u1(i).Q1();
        paint.setColor(1526726655);
        paint.getAlpha();
        paint.setStrokeWidth(bm.O(1.5f));
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        paint2.setColor(p0c.u0(p0c.Wk, k0cVar));
        paint2.setStrokeWidth(bm.O(1.5f));
        paint2.setStyle(style);
        paint2.setStrokeCap(cap);
        paint3.setColor(p0c.u0(p0c.X5, k0cVar));
        ioVar.w(bm.M(18.0f));
        ioVar.n(0.4f, 320L, a73Var);
        ioVar.x(bm.o());
        ioVar.u(-1);
        ioVar.q(true);
        ioVar.setCallback(this);
        paint4.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        paint5.setStrokeWidth(bm.O(2.33f));
        paint5.setStyle(style);
        f(false, false);
    }

    public static k69 d(k69 k69Var, k69 k69Var2, k69 k69Var3) {
        if (k69Var3 == null) {
            return null;
        }
        RectF rectF = k69Var3.n;
        if (k69Var == null) {
            if (k69Var2 != null) {
                return k69Var2;
            }
            return null;
        }
        RectF rectF2 = k69Var.n;
        if (k69Var2 != null) {
            RectF rectF3 = k69Var2.n;
            if (Math.min(Math.abs(rectF2.left - rectF.right), Math.abs(rectF2.right - rectF.left)) <= Math.min(Math.abs(rectF3.left - rectF.right), Math.abs(rectF3.right - rectF.left))) {
                return k69Var2;
            }
        }
        return k69Var;
    }

    private float getExpandRight() {
        return this.j0 - (this.m0.e(this.l0) * bm.M(71.0f));
    }

    public final void a(Canvas canvas, k69 k69Var, k69 k69Var2) {
        if (k69Var2 == null) {
            return;
        }
        RectF rectF = k69Var2.m;
        RectF rectF2 = bm.P;
        rectF2.set(rectF);
        float f = -(bm.O(1.66f) * k69Var2.j);
        rectF2.inset(f, f);
        float centerX = rectF.centerX();
        float width = rectF.width() / 2.0f;
        RectF rectF3 = k69Var.m;
        float centerX2 = rectF3.centerX();
        float width2 = rectF3.width() / 2.0f;
        this.T.rewind();
        Path path = this.T;
        if (centerX > centerX2) {
            float degrees = (float) Math.toDegrees(Math.acos(Math.abs((((centerX2 + width2) + (centerX - width)) / 2.0f) - centerX2) / width2));
            path.arcTo(rectF2, 180.0f + degrees, (-degrees) * 2.0f);
            this.T.arcTo(rectF3, degrees, 360.0f - (2.0f * degrees));
        } else {
            float degrees2 = (float) Math.toDegrees(Math.acos(Math.abs((((centerX2 - width2) + (centerX + width)) / 2.0f) - centerX2) / width2));
            float f2 = 2.0f * degrees2;
            path.arcTo(rectF2, -degrees2, f2);
            this.T.arcTo(rectF3, 180.0f - degrees2, -(360.0f - f2));
        }
        this.T.close();
        canvas.save();
        canvas.clipPath(this.T);
    }

    public final void b(float f, float f2, Canvas canvas, Paint paint, RectF rectF) {
        if (!bf2.b0(znc.t0, this.d)) {
            canvas.drawArc(rectF, f, f2, false, paint);
            return;
        }
        float height = rectF.height() * 0.32f;
        if (Math.abs(f2) == 360.0f) {
            canvas.drawRoundRect(rectF, height, height, paint);
            return;
        }
        float f3 = f + f2;
        float f4 = (((int) f3) / 90) * 90;
        float f5 = (-199.0f) + f4;
        this.c0.rewind();
        this.c0.addRoundRect(rectF, height, height, Path.Direction.CW);
        Matrix matrix = this.d0;
        matrix.reset();
        matrix.postRotate(f4, rectF.centerX(), rectF.centerY());
        this.c0.transform(matrix);
        Path path = this.c0;
        PathMeasure pathMeasure = this.e0;
        pathMeasure.setPath(path, false);
        float length = pathMeasure.getLength();
        this.f0.reset();
        pathMeasure.getSegment(((f3 - f5) / 360.0f) * length, length * (((f3 - f2) - f5) / 360.0f), this.f0, true);
        this.f0.rLineTo(0.0f, 0.0f);
        canvas.drawPath(this.f0, paint);
    }

    public final void c(Canvas canvas, k69 k69Var, k69 k69Var2, k69 k69Var3, Paint paint) {
        k69 k69Var4 = k69Var;
        RectF rectF = k69Var2.n;
        if (k69Var4 != null) {
            RectF rectF2 = k69Var4.n;
            if (k69Var3 != null) {
                RectF rectF3 = k69Var3.n;
                float centerX = rectF2.centerX();
                float width = rectF2.width() / 2.0f;
                float centerX2 = rectF.centerX();
                float width2 = rectF.width() / 2.0f;
                float centerX3 = rectF3.centerX();
                float width3 = rectF3.width() / 2.0f;
                boolean z = centerX > centerX2;
                float degrees = (float) (z ? Math.toDegrees(Math.acos(Math.abs((((centerX2 + width2) + (centerX - width)) / 2.0f) - centerX2) / width2)) : Math.toDegrees(Math.acos(Math.abs((((centerX2 - width2) + (centerX + width)) / 2.0f) - centerX2) / width2)));
                boolean z2 = centerX3 > centerX2;
                float degrees2 = (float) (z2 ? Math.toDegrees(Math.acos(Math.abs((((centerX2 + width2) + (centerX3 - width3)) / 2.0f) - centerX2) / width2)) : Math.toDegrees(Math.acos(Math.abs((((centerX2 - width2) + (centerX3 + width3)) / 2.0f) - centerX2) / width2)));
                if (z) {
                    if (z2) {
                        float max = Math.max(degrees, degrees2);
                        b(max, 360.0f - (2.0f * max), canvas, paint, rectF);
                        return;
                    } else {
                        b(degrees2 + 180.0f, 180.0f - (degrees + degrees2), canvas, paint, rectF);
                        b(degrees, (180.0f - degrees2) - degrees, canvas, paint, rectF);
                        return;
                    }
                }
                if (z2) {
                    b(degrees + 180.0f, 180.0f - (degrees2 + degrees), canvas, paint, rectF);
                    b(degrees2, (180.0f - degrees2) - degrees, canvas, paint, rectF);
                    return;
                } else {
                    float max2 = Math.max(degrees, degrees2);
                    b(max2 + 180.0f, 360.0f - (max2 * 2.0f), canvas, paint, rectF);
                    return;
                }
            }
        } else {
            if (k69Var3 == null) {
                b(0.0f, 360.0f, canvas, paint, rectF);
                return;
            }
            k69Var4 = k69Var3;
        }
        RectF rectF4 = k69Var4.n;
        float centerX4 = rectF4.centerX();
        float width4 = rectF4.width() / 2.0f;
        float centerX5 = rectF.centerX();
        if (Math.abs(centerX4 - centerX5) > width4 + (rectF.width() / 2.0f)) {
            b(0.0f, 360.0f, canvas, paint, rectF);
        } else if (centerX4 > centerX5) {
            float degrees3 = (float) Math.toDegrees(Math.acos(Math.abs((((centerX5 + r7) + (centerX4 - width4)) / 2.0f) - centerX5) / r7));
            b(degrees3, 360.0f - (2.0f * degrees3), canvas, paint, rectF);
        } else {
            float degrees4 = (float) Math.toDegrees(Math.acos(Math.abs((((centerX5 - r7) + (centerX4 + width4)) / 2.0f) - centerX5) / r7));
            b(degrees4 + 180.0f, 360.0f - (degrees4 * 2.0f), canvas, paint, rectF);
        }
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.D5) {
            f(true, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0838  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x088a  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x08b1  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x08d7  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x08a8  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x055a  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x05c8  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0605  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x05fa  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x05b0  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        ArrayList arrayList;
        float f;
        float f2;
        mib mibVar;
        float f3;
        long j;
        ArrayList arrayList2;
        Paint paint;
        RectF rectF;
        mib mibVar2;
        ArrayList arrayList3;
        float f4;
        float f5;
        Paint paint2;
        RectF rectF2;
        Paint paint3;
        float f6;
        ProfileStoriesView profileStoriesView;
        float f7;
        float f8;
        ArrayList arrayList4;
        k69 k69Var;
        k69 k69Var2;
        Paint paint4;
        z09 z09Var;
        ArrayList arrayList5;
        boolean z;
        ArrayList arrayList6;
        float f9;
        RectF rectF3;
        float f10;
        Paint paint5;
        int i;
        float f11;
        mib mibVar3;
        Paint paint6;
        float f12;
        ProfileStoriesView profileStoriesView2;
        Canvas canvas2;
        float f13;
        RectF rectF4;
        RectF rectF5;
        Paint a;
        Paint paint7;
        ArrayList arrayList7;
        float f14;
        xhb xhbVar;
        ProfileStoriesView profileStoriesView3 = this;
        Canvas canvas3 = canvas;
        float f15 = profileStoriesView3.n0.f(false, profileStoriesView3.h0);
        bm6 bm6Var = profileStoriesView3.f;
        float i2 = Utilities.i((bm6Var.getScaleX() - 1.0f) / 0.4f, 1.0f, 0.0f);
        float V1 = bm.V1(bm.O(4.0f), bm.O(3.5f), i2) * profileStoriesView3.I;
        float scaleX = (bm6Var.getScaleX() * V1) + bm6Var.getX();
        float scaleY = (bm6Var.getScaleY() * V1) + bm6Var.getY();
        float f16 = V1 * 2.0f;
        float scaleX2 = bm6Var.getScaleX() * (bm6Var.getWidth() - f16);
        float scaleY2 = (bm6Var.getScaleY() * (bm6Var.getHeight() - f16)) + scaleY;
        RectF rectF6 = profileStoriesView3.Q;
        rectF6.set(scaleX, scaleY, scaleX2 + scaleX, scaleY2);
        float f17 = profileStoriesView3.g0;
        int i3 = 0;
        while (true) {
            arrayList = profileStoriesView3.x;
            if (i3 >= arrayList.size()) {
                break;
            }
            k69 k69Var3 = (k69) arrayList.get(i3);
            float f18 = k69Var3.h.f(false, k69Var3.e);
            k69Var3.j = f18;
            if (f18 > 0.0f || k69Var3.e > 0.0f) {
                k69Var3.i = k69Var3.g.f(false, k69Var3.c);
                k69Var3.k = k69Var3.f.e(k69Var3.d);
                if (i3 > 0 && ((k69) arrayList.get(i3 - 1)).i > k69Var3.i) {
                    Collections.sort(arrayList, new wt7((byte) 15));
                    break;
                }
            } else {
                k69Var3.b.J();
                arrayList.remove(i3);
                i3--;
            }
            i3++;
        }
        float i4 = Utilities.i(1.0f - (profileStoriesView3.O / 0.2f), 1.0f, 0.0f);
        yhb yhbVar = profileStoriesView3.N;
        long j2 = profileStoriesView3.d;
        boolean P = yhbVar.P(j2);
        boolean L = yhbVar.L(j2);
        gn gnVar = profileStoriesView3.W;
        if (!L && (xhbVar = profileStoriesView3.L) != null && xhbVar.w) {
            profileStoriesView3.F = false;
            profileStoriesView3.G = false;
            gnVar.getClass();
            gnVar.f(true, 0.0f);
        }
        float V12 = bm.V1(0.0f, gnVar.e((L && !P) || (profileStoriesView3.F && !profileStoriesView3.G)), profileStoriesView3.J);
        canvas3.save();
        float f19 = profileStoriesView3.H;
        canvas3.scale(f19, f19, rectF6.centerX(), rectF6.centerY());
        float V13 = bm.V1(rectF6.centerY(), profileStoriesView3.k0, profileStoriesView3.O);
        profileStoriesView3.L = null;
        gn gnVar2 = profileStoriesView3.V;
        gn gnVar3 = profileStoriesView3.U;
        z09 z09Var2 = profileStoriesView3.h;
        mib mibVar4 = profileStoriesView3.M;
        RectF rectF7 = profileStoriesView3.R;
        if (V12 > 0.0f) {
            rectF7.set(rectF6);
            f2 = V12;
            rectF7.inset(-bm.O(3.775f), -bm.O(3.775f));
            Paint a2 = mibVar4.a(rectF7);
            if (profileStoriesView3.E == null) {
                hd9 hd9Var = new hd9(profileStoriesView3);
                profileStoriesView3.E = hd9Var;
                mibVar = mibVar4;
                f3 = f15;
                arrayList2 = arrayList;
                hd9Var.d(null, true, false);
                profileStoriesView3.E.s = bf2.b0(znc.t0, j2);
            } else {
                mibVar = mibVar4;
                f3 = f15;
                arrayList2 = arrayList;
            }
            if (!yhbVar.L(j2) || yhbVar.P(j2)) {
                f14 = 1.0f;
            } else {
                ArrayList E = yhbVar.E(j2);
                if (E != null) {
                    if (E.size() > 0) {
                        profileStoriesView3.L = (xhb) E.get(0);
                    }
                    float f20 = 0.0f;
                    for (int i5 = 0; i5 < E.size(); i5++) {
                        f20 += ((xhb) E.get(i5)).h;
                    }
                    f14 = f20 / E.size();
                } else {
                    f14 = 0.0f;
                }
            }
            profileStoriesView3.E.q = 0;
            int alpha = a2.getAlpha();
            a2.setAlpha((int) (alpha * i4 * f2));
            a2.setStrokeWidth(bm.O(2.33f));
            hd9 hd9Var2 = profileStoriesView3.E;
            hd9Var2.r = a2;
            f = i2;
            j = j2;
            hd9Var2.f((int) rectF7.left, (int) rectF7.top, (int) rectF7.right, (int) rectF7.bottom);
            profileStoriesView3.E.e(true, Utilities.i(f14, 1.0f, 0.0f));
            if (z09Var2.R) {
                profileStoriesView3.E.a(canvas3);
            }
            a2.setAlpha(alpha);
            profileStoriesView3.F = true;
            boolean z2 = profileStoriesView3.G;
            boolean z3 = profileStoriesView3.E.f >= 0.98f;
            profileStoriesView3.G = z3;
            if (z2 != z3) {
                gnVar3.f(true, profileStoriesView3.s);
                gnVar2.f(true, profileStoriesView3.r);
                AnimatorSet animatorSet = new AnimatorSet();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 1.05f);
                ofFloat.setDuration(100L);
                ofFloat.setInterpolator(a73.g);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(1.05f, 1.0f);
                ofFloat2.setDuration(250L);
                ofFloat2.setInterpolator(new OvershootInterpolator());
                s39 s39Var = new s39(profileStoriesView3, (byte) 2);
                ofFloat.addUpdateListener(s39Var);
                ofFloat2.addUpdateListener(s39Var);
                animatorSet.playSequentially(ofFloat, ofFloat2);
                animatorSet.addListener(new o29(profileStoriesView3, (byte) 2));
                animatorSet.start();
            }
            paint = a2;
        } else {
            f = i2;
            f2 = V12;
            mibVar = mibVar4;
            f3 = f15;
            j = j2;
            arrayList2 = arrayList;
            profileStoriesView3.F = false;
            paint = null;
        }
        Paint paint8 = profileStoriesView3.a;
        Paint paint9 = profileStoriesView3.b;
        RectF rectF8 = profileStoriesView3.S;
        if (f2 < 1.0f) {
            f4 = 255.0f;
            f6 = (1.0f - f2) * Utilities.i(1.0f - (profileStoriesView3.O / 0.2f), 1.0f, 0.0f);
            f5 = 1.5f;
            float f21 = gnVar3.f(false, profileStoriesView3.s);
            float f22 = gnVar2.f(false, profileStoriesView3.r);
            if (P) {
                rectF7.set(rectF6);
                rectF7.inset(-bm.O(3.775f), -bm.O(3.775f));
                if (oib.d == null) {
                    u75 u75Var = new u75();
                    oib.d = u75Var;
                    u75Var.a = true;
                    u75Var.b = true;
                    u75Var.c.setStrokeWidth(bm.O(2.0f));
                    oib.d.c.setStyle(Paint.Style.STROKE);
                    oib.d.c.setStrokeCap(Paint.Cap.ROUND);
                }
                int v0 = p0c.v0(null, p0c.gk, false);
                int v02 = p0c.v0(null, p0c.k7, false);
                oib.d.d(fp2.f(0.25f, v0, v02), v02, 0, 0);
                oib.d.b(rectF7.left, rectF7.top, rectF7.right, rectF7.bottom);
                Paint paint10 = oib.d.c;
                paint10.setStrokeWidth(bm.M(2.0f));
                paint10.setAlpha((int) (f6 * 255.0f));
                if (bf2.b0(znc.t0, j)) {
                    float height = rectF7.height() * 0.32f;
                    canvas3.drawRoundRect(rectF7, height, height, paint10);
                } else {
                    canvas3.drawCircle(rectF7.centerX(), rectF7.centerY(), rectF7.width() / 2.0f, paint10);
                }
            } else if ((profileStoriesView3.w != null || profileStoriesView3.K > 0) && f6 > 0.0f) {
                rectF7.set(rectF6);
                rectF7.inset(-bm.O(3.775f), -bm.O(3.775f));
                rectF8.set(rectF6);
                rectF8.inset(-bm.O(3.41f), -bm.O(3.41f));
                float f23 = f;
                bm.Z1(f23, rectF7, rectF8, rectF8);
                RectF rectF9 = rectF8;
                Paint paint11 = paint;
                float V14 = bm.V1(0.0f, (float) ((bm.O(4.23f) / (rectF6.width() * 3.141592653589793d)) * 360.0d), Utilities.i(f21 - 1.0f, 1.0f, 0.0f) * f6);
                int min = Math.min(profileStoriesView3.s, 50);
                float min2 = Math.min(f21, 50.0f);
                int i6 = min > 20 ? 3 : 5;
                if (min <= 1) {
                    i6 = 0;
                }
                float V15 = bm.V1(i6 << 1, V14, f23);
                float max = (360.0f - (Math.max(0.0f, min2) * V15)) / Math.max(1.0f, min2);
                paint8.setColor(fp2.f(profileStoriesView3.P, 1526726655, 973078528));
                paint8.getAlpha();
                float f24 = (-90.0f) - (V15 / 2.0f);
                boolean z4 = false;
                int i7 = 0;
                while (true) {
                    z09Var = z09Var2;
                    if (i7 >= min) {
                        break;
                    }
                    if (i7 < arrayList2.size()) {
                        ArrayList arrayList8 = arrayList2;
                        arrayList7 = arrayList8;
                        if (((k69) arrayList8.get(i7)).l) {
                            z4 = true;
                        }
                    } else {
                        arrayList7 = arrayList2;
                    }
                    i7++;
                    z09Var2 = z09Var;
                    arrayList2 = arrayList7;
                }
                ArrayList arrayList9 = arrayList2;
                if (z4) {
                    RectF rectF10 = bm.P;
                    rectF10.set(rectF9);
                    rectF10.inset(-bm.M(12.0f), -bm.M(12.0f));
                    canvas3.saveLayerAlpha(rectF10, xw7.d4, 31);
                    float y = xr1.y(profileStoriesView3.a0, 1.0f, 2.5f, 1.0f);
                    if (y != 1.0f) {
                        canvas3.save();
                        canvas3.scale(y, y, rectF7.centerX(), rectF7.centerY());
                    }
                    int alpha2 = paint9.getAlpha();
                    paint9.setAlpha((int) (alpha2 * f6));
                    rectF10.set(rectF9);
                    rectF10.inset(-bm.M(3.0f), -bm.M(3.0f));
                    paint9.setStrokeWidth(bm.O(2.5f));
                    profileStoriesView3.b(0.0f, 360.0f, canvas3, paint9, rectF9);
                    paint9.setAlpha(alpha2);
                    if (y != 1.0f) {
                        canvas3.restore();
                    }
                    paint3 = paint8;
                    arrayList3 = arrayList9;
                    rectF = rectF7;
                    rectF2 = rectF9;
                    mibVar2 = mibVar;
                    paint = paint11;
                    paint2 = paint9;
                    profileStoriesView3 = profileStoriesView3;
                    canvas3 = canvas3;
                } else {
                    ProfileStoriesView profileStoriesView4 = profileStoriesView3;
                    Paint paint12 = paint9;
                    Paint paint13 = paint8;
                    Canvas canvas4 = canvas3;
                    int i8 = 0;
                    while (i8 < min) {
                        float f25 = i8;
                        Paint paint14 = paint12;
                        float f26 = f24;
                        float i9 = 1.0f - Utilities.i(f22 - f25, 1.0f, 0.0f);
                        Paint paint15 = paint13;
                        float i10 = 1.0f - Utilities.i((min - min2) - f25, 1.0f, 0.0f);
                        if (i10 < 0.0f) {
                            profileStoriesView2 = profileStoriesView4;
                            canvas2 = canvas4;
                            f9 = V15;
                            f24 = f26;
                            rectF5 = rectF9;
                            arrayList6 = arrayList9;
                            i = min;
                            mibVar3 = mibVar;
                            f13 = max;
                            rectF4 = rectF7;
                            paint5 = paint14;
                            f11 = min2;
                            paint6 = paint15;
                        } else {
                            float y2 = i8 == 0 ? xr1.y(profileStoriesView4.a0, 1.0f, 2.5f, 1.0f) : 1.0f;
                            if (y2 != 1.0f) {
                                canvas4.save();
                                canvas4.scale(y2, y2, rectF7.centerX(), rectF7.centerY());
                            }
                            if (i8 < arrayList9.size()) {
                                arrayList5 = arrayList9;
                                if (((k69) arrayList5.get(i8)).l) {
                                    z = true;
                                    if (i9 >= 1.0f) {
                                        mib mibVar5 = mibVar;
                                        if (z) {
                                            a = paint11;
                                            paint7 = paint14;
                                        } else {
                                            a = mibVar5.a(rectF7);
                                            paint7 = a;
                                        }
                                        f9 = V15;
                                        int alpha3 = paint7.getAlpha();
                                        arrayList6 = arrayList5;
                                        Paint paint16 = paint7;
                                        paint16.setAlpha((int) ho4.f(1.0f, i9, alpha3, f6));
                                        paint16.setStrokeWidth(bm.O(z ? 3.0f : 2.33f));
                                        f12 = i9;
                                        rectF3 = rectF7;
                                        paint5 = paint14;
                                        f11 = min2;
                                        paint6 = paint15;
                                        f10 = f26;
                                        i = min;
                                        mibVar3 = mibVar5;
                                        profileStoriesView4.b(f10, (-max) * i10, canvas4, paint16, rectF3);
                                        paint16.setAlpha(alpha3);
                                        paint11 = a;
                                    } else {
                                        arrayList6 = arrayList5;
                                        f9 = V15;
                                        rectF3 = rectF7;
                                        f10 = f26;
                                        paint5 = paint14;
                                        i = min;
                                        f11 = min2;
                                        mibVar3 = mibVar;
                                        paint6 = paint15;
                                        f12 = i9;
                                    }
                                    if (f12 <= 0.0f) {
                                        Paint paint17 = z ? paint5 : paint6;
                                        int alpha4 = paint17.getAlpha();
                                        paint17.setAlpha((int) (alpha4 * f12 * f6));
                                        paint17.setStrokeWidth(bm.O(z ? 3.0f : 1.5f));
                                        float f27 = (-max) * i10;
                                        profileStoriesView2 = this;
                                        canvas2 = canvas;
                                        f13 = max;
                                        rectF4 = rectF3;
                                        rectF5 = rectF9;
                                        profileStoriesView2.b(f10, f27, canvas2, paint17, rectF5);
                                        paint17.setAlpha(alpha4);
                                    } else {
                                        profileStoriesView2 = this;
                                        canvas2 = canvas;
                                        f13 = max;
                                        rectF4 = rectF3;
                                        rectF5 = rectF9;
                                    }
                                    if (y2 != 1.0f) {
                                        canvas2.restore();
                                    }
                                    f24 = f10 - ((f9 * i10) + (f13 * i10));
                                }
                            } else {
                                arrayList5 = arrayList9;
                            }
                            z = false;
                            if (i9 >= 1.0f) {
                            }
                            if (f12 <= 0.0f) {
                            }
                            if (y2 != 1.0f) {
                            }
                            f24 = f10 - ((f9 * i10) + (f13 * i10));
                        }
                        i8++;
                        canvas4 = canvas2;
                        rectF9 = rectF5;
                        paint13 = paint6;
                        min2 = f11;
                        V15 = f9;
                        arrayList9 = arrayList6;
                        profileStoriesView4 = profileStoriesView2;
                        paint12 = paint5;
                        rectF7 = rectF4;
                        max = f13;
                        mibVar = mibVar3;
                        min = i;
                    }
                    paint3 = paint13;
                    arrayList3 = arrayList9;
                    rectF = rectF7;
                    rectF2 = rectF9;
                    mibVar2 = mibVar;
                    paint2 = paint12;
                    profileStoriesView3 = profileStoriesView4;
                    canvas3 = canvas4;
                    paint = paint11;
                }
                if (z4) {
                    oib.k(f6, profileStoriesView3.J, canvas3, rectF2, z09Var.getImageReceiver().R0);
                    canvas3.restore();
                }
            }
            rectF = rectF7;
            mibVar2 = mibVar;
            arrayList3 = arrayList2;
            paint2 = paint9;
            rectF2 = rectF8;
            paint3 = paint8;
            paint = paint;
        } else {
            rectF = rectF7;
            mibVar2 = mibVar;
            arrayList3 = arrayList2;
            f4 = 255.0f;
            f5 = 1.5f;
            paint2 = paint9;
            rectF2 = rectF8;
            paint3 = paint8;
            f6 = i4;
        }
        profileStoriesView3.getExpandRight();
        if (profileStoriesView3.O <= 0.0f || f6 >= 1.0f) {
            profileStoriesView = profileStoriesView3;
            f7 = 18.0f;
            f8 = f17;
        } else {
            int i11 = 0;
            while (true) {
                arrayList4 = arrayList3;
                if (i11 >= arrayList3.size()) {
                    break;
                }
                float f28 = ((k69) arrayList4.get(i11)).j;
                bm.M(14.0f);
                i11++;
            }
            float f29 = f17;
            int i12 = 0;
            float f30 = 0.0f;
            while (i12 < arrayList4.size()) {
                k69 k69Var4 = (k69) arrayList4.get(i12);
                float f31 = k69Var4.j;
                RectF rectF11 = k69Var4.n;
                int i13 = i12;
                float f32 = k69Var4.k;
                float M = (bm.M(28.0f) / 2.0f) * f31;
                float f33 = profileStoriesView3.g0 + M + f30;
                float M2 = f30 + (bm.M(18.0f) * f31);
                float f34 = f33 + M;
                float max2 = Math.max(f29, f34);
                rectF.set(f33 - M, V13 - M, f34, V13 + M);
                float f35 = profileStoriesView3.O;
                float V16 = bm.V1(rectF6.centerX(), rectF.centerX(), f35);
                float V17 = bm.V1(rectF6.centerY(), rectF.centerY(), f35);
                float V18 = bm.V1(Math.min(rectF6.width(), rectF6.height()), Math.min(rectF.width(), rectF.height()), f35) / 2.0f;
                rectF2.set(V16 - V18, V17 - V18, V16 + V18, V17 + V18);
                k69Var4.m.set(rectF2);
                rectF11.set(rectF2);
                float f36 = (-bm.V1(bm.O(2.66f), bm.V1(bm.O(1.33f), bm.O(2.33f), profileStoriesView3.O), profileStoriesView3.O * f32)) * f31;
                rectF11.inset(f36, f36);
                i12 = i13 + 1;
                f29 = max2;
                f30 = M2;
            }
            f7 = 18.0f;
            paint3.setColor(fp2.f(profileStoriesView3.O, 1526726655, -2135178036));
            paint3.getAlpha();
            Paint a3 = mibVar2.a(rectF);
            a3.setStrokeWidth(bm.V1(bm.O(2.33f), bm.O(f5), profileStoriesView3.O));
            paint3.setStrokeWidth(bm.V1(bm.O(1.125f), bm.O(f5), profileStoriesView3.O));
            paint2.setStrokeWidth(bm.V1(bm.O(1.125f), bm.O(f5), profileStoriesView3.O));
            int i14 = 0;
            while (i14 < arrayList4.size()) {
                k69 k69Var5 = (k69) arrayList4.get(i14);
                int i15 = i14 - 2;
                k69 k69Var6 = i15 >= 0 ? (k69) arrayList4.get(i15) : null;
                int i16 = i14 - 1;
                k69 d = d(k69Var6, i16 >= 0 ? (k69) arrayList4.get(i16) : null, k69Var5);
                int i17 = i14 + 1;
                int i18 = i14 + 2;
                k69 d2 = d(i17 < arrayList4.size() ? (k69) arrayList4.get(i17) : null, i18 < arrayList4.size() ? (k69) arrayList4.get(i18) : null, k69Var5);
                if (d != null) {
                    RectF rectF12 = d.n;
                    float centerX = rectF12.centerX();
                    RectF rectF13 = k69Var5.n;
                    RectF rectF14 = k69Var5.n;
                    if (Math.abs(centerX - rectF13.centerX()) < Math.abs((rectF14.width() / 2.0f) - (rectF12.width() / 2.0f)) || Math.abs(rectF12.centerX() - rectF14.centerX()) > (rectF14.width() / 2.0f) + (rectF12.width() / 2.0f)) {
                        k69Var = null;
                        if (d2 != null) {
                            RectF rectF15 = d2.n;
                            float centerX2 = rectF15.centerX();
                            RectF rectF16 = k69Var5.n;
                            RectF rectF17 = k69Var5.n;
                            if (Math.abs(centerX2 - rectF16.centerX()) < Math.abs((rectF17.width() / 2.0f) - (rectF15.width() / 2.0f)) || Math.abs(rectF15.centerX() - rectF17.centerX()) > (rectF17.width() / 2.0f) + (rectF15.width() / 2.0f)) {
                                k69Var2 = null;
                                if (k69Var5.k < 1.0f) {
                                    int alpha5 = a3.getAlpha();
                                    a3.setAlpha((int) ((1.0f - f6) * (1.0f - k69Var5.k) * alpha5 * k69Var5.j));
                                    profileStoriesView3.c(canvas, k69Var, k69Var5, k69Var2, a3);
                                    paint4 = a3;
                                    paint4.setAlpha(alpha5);
                                } else {
                                    paint4 = a3;
                                }
                                if (k69Var5.k > 0.0f) {
                                    Paint paint18 = k69Var5.l ? paint2 : paint3;
                                    int alpha6 = paint18.getAlpha();
                                    paint18.setAlpha((int) ((1.0f - f6) * alpha6 * k69Var5.j * k69Var5.k));
                                    profileStoriesView3 = this;
                                    profileStoriesView3.c(canvas, k69Var, k69Var5, k69Var2, paint18);
                                    paint18.setAlpha(alpha6);
                                } else {
                                    profileStoriesView3 = this;
                                }
                                i14 = i17;
                                a3 = paint4;
                            }
                        }
                        k69Var2 = d2;
                        if (k69Var5.k < 1.0f) {
                        }
                        if (k69Var5.k > 0.0f) {
                        }
                        i14 = i17;
                        a3 = paint4;
                    }
                }
                k69Var = d;
                if (d2 != null) {
                }
                k69Var2 = d2;
                if (k69Var5.k < 1.0f) {
                }
                if (k69Var5.k > 0.0f) {
                }
                i14 = i17;
                a3 = paint4;
            }
            Paint paint19 = a3;
            float f37 = f29;
            profileStoriesView = profileStoriesView3;
            canvas.saveLayerAlpha(0.0f, 0.0f, profileStoriesView3.getWidth(), profileStoriesView3.getHeight(), (int) ((1.0f - f6) * profileStoriesView3.O * f4), 31);
            canvas3 = canvas;
            for (int size = arrayList4.size() - 1; size >= 0; size--) {
                k69 k69Var7 = (k69) arrayList4.get(size);
                ImageReceiver imageReceiver = k69Var7.b;
                ImageReceiver imageReceiver2 = k69Var7.b;
                if (imageReceiver.R0) {
                    int saveCount = canvas3.getSaveCount();
                    int i19 = size - 1;
                    int i20 = size - 2;
                    profileStoriesView.a(canvas3, k69Var7, d(i19 >= 0 ? (k69) arrayList4.get(i19) : null, i20 >= 0 ? (k69) arrayList4.get(i20) : null, k69Var7));
                    imageReceiver2.i0(k69Var7.m);
                    imageReceiver2.g(canvas3);
                    canvas3.restoreToCount(saveCount);
                }
            }
            canvas3.restore();
            paint = paint19;
            f8 = f37;
        }
        if (paint != null) {
            paint.setStrokeWidth(bm.O(2.3f));
        }
        canvas3.restore();
        float max3 = Math.max(0.0f, (profileStoriesView.O - 0.5f) * 2.0f);
        if (max3 > 0.0f) {
            float V19 = bm.V1(rectF6.right + bm.M(16.0f), f8 + bm.M(12.0f), profileStoriesView.O);
            float V110 = bm.V1(profileStoriesView.getWidth(), f3, profileStoriesView.O);
            float V111 = bm.V1(rectF6.centerY(), profileStoriesView.i0, profileStoriesView.O);
            io ioVar = profileStoriesView.n;
            ioVar.setBounds((int) V19, (int) (V111 - bm.M(f7)), (int) V110, (int) (V111 + bm.M(f7)));
            ioVar.C = (int) (max3 * f4);
            ioVar.draw(canvas3);
        }
    }

    public final void f(boolean z, boolean z2) {
        ArrayList<TL_stories.StoryItem> arrayList;
        int i;
        int i2;
        ArrayList arrayList2;
        yhb yhbVar;
        int i3;
        boolean z3;
        String str;
        TLRPC.PeerColor peerColor;
        TLRPC.PeerColor peerColor2;
        TL_stories.StoryItem storyItem;
        int i4;
        int i5;
        int i6;
        if (this.e) {
            return;
        }
        int i7 = this.c;
        long e = znc.h(i7).e();
        long j = this.d;
        int i8 = 0;
        boolean z4 = j == e;
        int currentTime = ConnectionsManager.getInstance(i7).getCurrentTime();
        TL_stories.PeerStories y = pk7.u1(i7).Q1().y(j);
        TL_stories.PeerStories x = pk7.u1(i7).Q1().x(j);
        TL_stories.PeerStories peerStories = j == 0 ? null : y;
        int max = y != null ? Math.max(0, y.max_read_id) : 0;
        if (x != null) {
            max = Math.max(max, x.max_read_id);
        }
        if (peerStories == null || (arrayList = peerStories.stories) == null) {
            arrayList = new ArrayList<>();
        }
        ArrayList arrayList3 = new ArrayList();
        boolean z5 = true;
        int i9 = this.r;
        this.r = 0;
        boolean z6 = z4;
        int i10 = 0;
        while (i8 < arrayList.size()) {
            TL_stories.StoryItem storyItem2 = arrayList.get(i8);
            int i11 = i8;
            if (!(storyItem2 instanceof TL_stories.TL_storyItemDeleted)) {
                if (storyItem2.id > max) {
                    this.r++;
                }
                i10++;
            }
            i8 = i11 + 1;
        }
        int i12 = 0;
        while (true) {
            i = i9;
            if (i12 >= arrayList.size()) {
                i2 = 3;
                break;
            }
            TL_stories.StoryItem storyItem3 = arrayList.get(i12);
            if (storyItem3 instanceof TL_stories.TL_storyItemDeleted) {
                i6 = i12;
            } else {
                if (storyItem3 instanceof TL_stories.TL_storyItemSkipped) {
                    int i13 = storyItem3.id;
                    i6 = i12;
                    if (x != null) {
                        for (int i14 = 0; i14 < x.stories.size(); i14++) {
                            if (x.stories.get(i14).id == i13) {
                                storyItem3 = x.stories.get(i14);
                                break;
                            }
                        }
                    }
                    storyItem3 = storyItem3;
                    boolean z7 = storyItem3 instanceof TL_stories.TL_storyItemSkipped;
                    if (z7) {
                        if (y != null) {
                            int i15 = 0;
                            while (true) {
                                if (i15 >= y.stories.size()) {
                                    break;
                                }
                                if (y.stories.get(i15).id == i13) {
                                    y.stories.get(i15);
                                    break;
                                }
                                i15++;
                            }
                        }
                    } else if (z7) {
                        continue;
                    }
                } else {
                    i6 = i12;
                }
                int i16 = storyItem3.expire_date;
                if ((i16 == 0 || currentTime <= i16) && (z6 || storyItem3.id > max)) {
                    arrayList3.add(storyItem3);
                    i2 = 3;
                    if (arrayList3.size() >= 3) {
                        break;
                    }
                }
            }
            i12 = i6 + 1;
            i9 = i;
        }
        if (arrayList3.size() < i2) {
            for (int i17 = 0; i17 < arrayList.size(); i17 = i4 + 1) {
                TL_stories.StoryItem storyItem4 = arrayList.get(i17);
                if (storyItem4 instanceof TL_stories.TL_storyItemSkipped) {
                    int i18 = storyItem4.id;
                    i4 = i17;
                    if (x != null) {
                        int i19 = 0;
                        while (true) {
                            if (i19 >= x.stories.size()) {
                                break;
                            }
                            if (x.stories.get(i19).id == i18) {
                                storyItem4 = x.stories.get(i19);
                                break;
                            }
                            i19++;
                        }
                    }
                    boolean z8 = storyItem4 instanceof TL_stories.TL_storyItemSkipped;
                    if (z8) {
                        if (y != null) {
                            int i20 = 0;
                            while (true) {
                                if (i20 >= y.stories.size()) {
                                    break;
                                }
                                if (y.stories.get(i20).id == i18) {
                                    y.stories.get(i20);
                                    break;
                                }
                                i20++;
                            }
                        }
                    } else if (z8) {
                        continue;
                    }
                } else {
                    i4 = i17;
                }
                if (!(storyItem4 instanceof TL_stories.TL_storyItemDeleted) && (((i5 = storyItem4.expire_date) == 0 || currentTime <= i5) && !arrayList3.contains(storyItem4))) {
                    arrayList3.add(storyItem4);
                    if (arrayList3.size() >= 3) {
                        break;
                    }
                }
            }
        }
        int i21 = 0;
        while (true) {
            arrayList2 = this.x;
            int size = arrayList2.size();
            yhbVar = this.N;
            i3 = -1;
            if (i21 >= size) {
                break;
            }
            k69 k69Var = (k69) arrayList2.get(i21);
            int i22 = 0;
            while (true) {
                if (i22 >= arrayList3.size()) {
                    i22 = -1;
                    storyItem = null;
                    break;
                } else {
                    storyItem = (TL_stories.StoryItem) arrayList3.get(i22);
                    if (storyItem.id == k69Var.a) {
                        break;
                    } else {
                        i22++;
                    }
                }
            }
            if (i22 == -1) {
                k69Var.e = 0.0f;
            } else {
                k69Var.c = i22;
                k69Var.d = (z6 || !(peerStories == null || storyItem == null || storyItem.id > yhbVar.w(j))) ? z5 : false;
            }
            if (!z) {
                boolean z9 = z5;
                k69Var.f.g(k69Var.d, z9);
                k69Var.g.f(z9, k69Var.c);
                k69Var.h.f(z9, k69Var.e);
            }
            i21++;
            z5 = true;
        }
        int i23 = 0;
        while (i23 < arrayList3.size()) {
            TL_stories.StoryItem storyItem5 = (TL_stories.StoryItem) arrayList3.get(i23);
            int i24 = 0;
            while (true) {
                if (i24 >= arrayList2.size()) {
                    i24 = i3;
                    break;
                } else if (((k69) arrayList2.get(i24)).a == storyItem5.id) {
                    break;
                } else {
                    i24++;
                }
            }
            if (i24 == i3) {
                storyItem5.dialogId = j;
                k69 k69Var2 = new k69(this, storyItem5);
                k69Var2.c = i23;
                k69Var2.e = 1.0f;
                gn gnVar = k69Var2.h;
                gnVar.f(true, 0.0f);
                boolean z10 = z6 || (peerStories != null && storyItem5.id <= peerStories.max_read_id);
                k69Var2.d = z10;
                if (!z) {
                    k69Var2.f.g(z10, true);
                    k69Var2.g.f(true, k69Var2.c);
                    gnVar.f(true, k69Var2.e);
                }
                arrayList2.add(k69Var2);
            }
            i23++;
            i3 = -1;
        }
        this.w = null;
        int i25 = 0;
        while (true) {
            if (i25 >= arrayList2.size()) {
                break;
            }
            k69 k69Var3 = (k69) arrayList2.get(i25);
            if (k69Var3.e > 0.0f) {
                this.w = k69Var3;
                break;
            }
            i25++;
        }
        ArrayList E = yhbVar.E(j);
        this.K = E == null ? 0 : E.size();
        int max2 = Math.max(arrayList3.size(), i10);
        int i26 = (max2 != 0 || this.K == 0) ? max2 : 1;
        if (z2 && z && i26 == this.s + 1 && this.r == i + 1) {
            ValueAnimator valueAnimator = this.b0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            boolean[] zArr = {false};
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.b0 = ofFloat;
            ofFloat.addUpdateListener(new fl(this, zArr, (byte) 24));
            this.b0.addListener(new sa8(this, zArr, (byte) 6));
            o40.p(3.0f, this.b0);
            this.b0.setDuration(400L);
            this.b0.setStartDelay(120L);
            this.b0.start();
        }
        this.s = i26;
        if (i26 > 0) {
            z3 = false;
            str = wi6.G(i26, "Stories", new Object[0]);
        } else {
            z3 = false;
            str = "";
        }
        if (z && !wi6.a0) {
            z3 = true;
        }
        this.n.t(str, z3, true);
        mib mibVar = this.M;
        if (j >= 0) {
            TLRPC.User Z1 = pk7.u1(i7).Z1(Long.valueOf(j));
            if (Z1 != null) {
                TLRPC.EmojiStatus emojiStatus = Z1.emoji_status;
                if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                    mibVar.c(fk7.a(emojiStatus), z);
                }
            }
            mibVar.getClass();
            int i27 = (Z1 == null || (peerColor2 = Z1.profile_color) == null) ? -1 : peerColor2.color;
            gk7 gk7Var = pk7.u1(mibVar.a).I3;
            mibVar.c(gk7Var == null ? null : gk7Var.d(i27), z);
        } else {
            TLRPC.Chat M0 = pk7.u1(i7).M0(Long.valueOf(-j));
            if (M0 != null) {
                TLRPC.EmojiStatus emojiStatus2 = M0.emoji_status;
                if (emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible) {
                    mibVar.c(fk7.a(emojiStatus2), z);
                }
            }
            mibVar.getClass();
            int i28 = (M0 == null || (peerColor = M0.profile_color) == null) ? -1 : peerColor.color;
            gk7 gk7Var2 = pk7.u1(mibVar.a).I3;
            mibVar.c(gk7Var2 == null ? null : gk7Var2.d(i28), z);
        }
        invalidate();
    }

    public float getFragmentTransitionProgress() {
        return this.J;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.y = true;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.x;
            if (i >= arrayList.size()) {
                xw7.f(this.c).b(this, xw7.D5);
                return;
            } else {
                ((k69) arrayList.get(i)).b.H();
                i++;
            }
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = 0;
        this.y = false;
        while (true) {
            ArrayList arrayList = this.x;
            if (i >= arrayList.size()) {
                xw7.f(this.c).n(this, xw7.D5);
                return;
            } else {
                ((k69) arrayList.get(i)).b.J();
                i++;
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean contains = this.O < 0.9f ? this.R.contains(motionEvent.getX(), motionEvent.getY()) : motionEvent.getX() >= this.g0 && motionEvent.getX() <= this.h0 && Math.abs(motionEvent.getY() - this.i0) < ((float) bm.M(32.0f));
        i69 i69Var = this.p0;
        if (contains && motionEvent.getAction() == 0) {
            this.q0 = System.currentTimeMillis();
            this.r0 = motionEvent.getX();
            this.s0 = motionEvent.getY();
            bm.r(i69Var);
            bm.h3(i69Var, ViewConfiguration.getLongPressTimeout());
            return true;
        }
        if (motionEvent.getAction() == 1) {
            bm.r(i69Var);
            if (contains && System.currentTimeMillis() - this.q0 <= ViewConfiguration.getTapTimeout() && t7f.a(this.r0, this.s0, motionEvent.getX(), motionEvent.getY()) <= bm.M(12.0f)) {
                yhb yhbVar = this.N;
                long j = this.d;
                if (yhbVar.L(j) || yhbVar.J(j) || !this.x.isEmpty()) {
                    e(this.o0);
                    return true;
                }
            }
        } else if (motionEvent.getAction() == 3) {
            this.q0 = -1L;
            bm.r(i69Var);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setActionBarActionMode(float f) {
        if (p0c.I.o()) {
            return;
        }
        this.P = f;
        invalidate();
    }

    public void setExpandProgress(float f) {
        if (this.O != f) {
            this.O = f;
            invalidate();
        }
    }

    public void setFragmentTransitionProgress(float f) {
        if (this.J == f) {
            return;
        }
        this.J = f;
        invalidate();
    }

    public void setProgressToStoriesInsets(float f) {
        if (this.I == f) {
            return;
        }
        this.I = f;
        invalidate();
    }

    public void setStories(TL_stories.PeerStories peerStories) {
        f(true, false);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.n || super.verifyDrawable(drawable);
    }

    public void e(hm8 hm8Var) {
    }
}
