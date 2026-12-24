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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public class ProfileStoriesView extends View implements f38 {
    public static final /* synthetic */ int w0 = 0;
    public ak9 H;
    public boolean I;
    public boolean J;
    public float K;
    public float L;
    public float M;
    public int N;
    public tpb O;
    public final iqb P;
    public final upb Q;
    public float R;
    public float S;
    public final RectF T;
    public final RectF U;
    public final RectF V;
    private final Path W;
    public final Paint a;
    public final io a0;
    public final Paint b;
    public final io b0;
    public final int c;
    public final io c0;
    public final long d;
    public float d0;
    public final boolean e;
    public ValueAnimator e0;
    public final if6 f;
    private final Path f0;
    public final Matrix g0;
    public final q79 h;
    public final PathMeasure h0;
    private final Path i0;
    public float j0;
    public float k0;
    public float l0;
    public float m0;
    public final jp n;
    public float n0;
    public boolean o0;
    public final io p0;
    public final io q0;
    public int r;
    public final dw8 r0;
    public int s;
    public final yc9 s0;
    public long t0;
    public float u0;
    public float v0;
    public zc9 w;
    public final ArrayList x;
    public boolean y;

    public ProfileStoriesView(Context context, int i, long j, boolean z, if6 if6Var, q79 q79Var, h8c h8cVar) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        Paint paint3 = new Paint(1);
        jp jpVar = new jp(false, true, true);
        this.n = jpVar;
        Paint paint4 = new Paint(1);
        this.x = new ArrayList();
        Paint paint5 = new Paint(1);
        this.K = 1.0f;
        this.L = 1.0f;
        this.P = new iqb(this);
        this.T = new RectF();
        this.U = new RectF();
        this.V = new RectF();
        this.W = new Path();
        m93 m93Var = m93.h;
        this.a0 = new io(this, 0L, 480L, m93Var);
        this.b0 = new io(this, 0L, 240L, m93Var);
        this.c0 = new io(this, 0L, 150L, m93.f);
        this.d0 = 1.0f;
        this.f0 = new Path();
        this.g0 = new Matrix();
        this.h0 = new PathMeasure();
        this.i0 = new Path();
        this.p0 = new io(this, 0L, 350L, m93Var);
        this.q0 = new io(this, 0L, 350L, m93Var);
        t79 t79Var = (t79) this;
        this.r0 = new dw8(t79Var, (byte) 4);
        this.s0 = new yc9(t79Var, (byte) 0);
        this.c = i;
        this.d = j;
        this.e = z;
        this.f = if6Var;
        this.h = q79Var;
        q79Var.getImageReceiver().L1 = new yc9(t79Var, (byte) 1);
        this.Q = pq7.v1(i).R1();
        paint.setColor(1526726655);
        paint.getAlpha();
        paint.setStrokeWidth(cn.O(1.5f));
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        paint2.setColor(l8c.u0(l8c.Wk, h8cVar));
        paint2.setStrokeWidth(cn.O(1.5f));
        paint2.setStyle(style);
        paint2.setStrokeCap(cap);
        paint3.setColor(l8c.u0(l8c.X5, h8cVar));
        jpVar.w(cn.M(18.0f));
        jpVar.n(0.4f, 320L, m93Var);
        jpVar.x(cn.o());
        jpVar.u(-1);
        jpVar.q(true);
        jpVar.setCallback(this);
        paint4.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        paint5.setStrokeWidth(cn.O(2.33f));
        paint5.setStyle(style);
        f(false, false);
    }

    public static zc9 d(zc9 zc9Var, zc9 zc9Var2, zc9 zc9Var3) {
        if (zc9Var3 == null) {
            return null;
        }
        RectF rectF = zc9Var3.n;
        if (zc9Var == null) {
            if (zc9Var2 != null) {
                return zc9Var2;
            }
            return null;
        }
        RectF rectF2 = zc9Var.n;
        if (zc9Var2 != null) {
            RectF rectF3 = zc9Var2.n;
            if (Math.min(Math.abs(rectF2.left - rectF.right), Math.abs(rectF2.right - rectF.left)) <= Math.min(Math.abs(rectF3.left - rectF.right), Math.abs(rectF3.right - rectF.left))) {
                return zc9Var2;
            }
        }
        return zc9Var;
    }

    private float getExpandRight() {
        return this.m0 - (this.p0.e(this.o0) * cn.M(71.0f));
    }

    public final void a(Canvas canvas, zc9 zc9Var, zc9 zc9Var2) {
        if (zc9Var2 == null) {
            return;
        }
        RectF rectF = zc9Var2.m;
        RectF rectF2 = cn.P;
        rectF2.set(rectF);
        float f = -(cn.O(1.66f) * zc9Var2.j);
        rectF2.inset(f, f);
        float centerX = rectF.centerX();
        float width = rectF.width() / 2.0f;
        RectF rectF3 = zc9Var.m;
        float centerX2 = rectF3.centerX();
        float width2 = rectF3.width() / 2.0f;
        this.W.rewind();
        Path path = this.W;
        if (centerX > centerX2) {
            float degrees = (float) Math.toDegrees(Math.acos(Math.abs((((centerX2 + width2) + (centerX - width)) / 2.0f) - centerX2) / width2));
            path.arcTo(rectF2, 180.0f + degrees, (-degrees) * 2.0f);
            this.W.arcTo(rectF3, degrees, 360.0f - (2.0f * degrees));
        } else {
            float degrees2 = (float) Math.toDegrees(Math.acos(Math.abs((((centerX2 - width2) + (centerX + width)) / 2.0f) - centerX2) / width2));
            float f2 = 2.0f * degrees2;
            path.arcTo(rectF2, -degrees2, f2);
            this.W.arcTo(rectF3, 180.0f - degrees2, -(360.0f - f2));
        }
        this.W.close();
        canvas.save();
        canvas.clipPath(this.W);
    }

    public final void b(float f, float f2, Canvas canvas, Paint paint, RectF rectF) {
        if (!hh2.b0(hwc.w0, this.d)) {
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
        this.f0.rewind();
        this.f0.addRoundRect(rectF, height, height, Path.Direction.CW);
        Matrix matrix = this.g0;
        matrix.reset();
        matrix.postRotate(f4, rectF.centerX(), rectF.centerY());
        this.f0.transform(matrix);
        Path path = this.f0;
        PathMeasure pathMeasure = this.h0;
        pathMeasure.setPath(path, false);
        float length = pathMeasure.getLength();
        this.i0.reset();
        pathMeasure.getSegment(((f3 - f5) / 360.0f) * length, length * (((f3 - f2) - f5) / 360.0f), this.i0, true);
        this.i0.rLineTo(0.0f, 0.0f);
        canvas.drawPath(this.i0, paint);
    }

    public final void c(Canvas canvas, zc9 zc9Var, zc9 zc9Var2, zc9 zc9Var3, Paint paint) {
        zc9 zc9Var4 = zc9Var;
        RectF rectF = zc9Var2.n;
        if (zc9Var4 != null) {
            RectF rectF2 = zc9Var4.n;
            if (zc9Var3 != null) {
                RectF rectF3 = zc9Var3.n;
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
            if (zc9Var3 == null) {
                b(0.0f, 360.0f, canvas, paint, rectF);
                return;
            }
            zc9Var4 = zc9Var3;
        }
        RectF rectF4 = zc9Var4.n;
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

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.E5) {
            f(true, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0839  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x088b  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x08b2  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x08d8  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x08a9  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x055b  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x05c9  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0606  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x05fb  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x05b1  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        ArrayList arrayList;
        float f;
        float f2;
        iqb iqbVar;
        float f3;
        long j;
        ArrayList arrayList2;
        Paint paint;
        RectF rectF;
        iqb iqbVar2;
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
        zc9 zc9Var;
        zc9 zc9Var2;
        Paint paint4;
        q79 q79Var;
        ArrayList arrayList5;
        boolean z;
        ArrayList arrayList6;
        float f9;
        RectF rectF3;
        float f10;
        Paint paint5;
        int i;
        float f11;
        iqb iqbVar3;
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
        tpb tpbVar;
        ProfileStoriesView profileStoriesView3 = this;
        Canvas canvas3 = canvas;
        float f15 = profileStoriesView3.q0.f(false, profileStoriesView3.k0);
        if6 if6Var = profileStoriesView3.f;
        float i2 = Utilities.i((if6Var.getScaleX() - 1.0f) / 0.4f, 1.0f, 0.0f);
        float V1 = cn.V1(cn.O(4.0f), cn.O(3.5f), i2) * profileStoriesView3.L;
        float scaleX = (if6Var.getScaleX() * V1) + if6Var.getX();
        float scaleY = (if6Var.getScaleY() * V1) + if6Var.getY();
        float f16 = V1 * 2.0f;
        float scaleX2 = if6Var.getScaleX() * (if6Var.getWidth() - f16);
        float scaleY2 = (if6Var.getScaleY() * (if6Var.getHeight() - f16)) + scaleY;
        RectF rectF6 = profileStoriesView3.T;
        rectF6.set(scaleX, scaleY, scaleX2 + scaleX, scaleY2);
        float f17 = profileStoriesView3.j0;
        int i3 = 0;
        while (true) {
            arrayList = profileStoriesView3.x;
            if (i3 >= arrayList.size()) {
                break;
            }
            zc9 zc9Var3 = (zc9) arrayList.get(i3);
            float f18 = zc9Var3.h.f(false, zc9Var3.e);
            zc9Var3.j = f18;
            if (f18 > 0.0f || zc9Var3.e > 0.0f) {
                zc9Var3.i = zc9Var3.g.f(false, zc9Var3.c);
                zc9Var3.k = zc9Var3.f.e(zc9Var3.d);
                if (i3 > 0 && ((zc9) arrayList.get(i3 - 1)).i > zc9Var3.i) {
                    Collections.sort(arrayList, new wv7((byte) 16));
                    break;
                }
            } else {
                zc9Var3.b.J();
                arrayList.remove(i3);
                i3--;
            }
            i3++;
        }
        float i4 = Utilities.i(1.0f - (profileStoriesView3.R / 0.2f), 1.0f, 0.0f);
        upb upbVar = profileStoriesView3.Q;
        long j2 = profileStoriesView3.d;
        boolean P = upbVar.P(j2);
        boolean L = upbVar.L(j2);
        io ioVar = profileStoriesView3.c0;
        if (!L && (tpbVar = profileStoriesView3.O) != null && tpbVar.w) {
            profileStoriesView3.I = false;
            profileStoriesView3.J = false;
            ioVar.getClass();
            ioVar.f(true, 0.0f);
        }
        float V12 = cn.V1(0.0f, ioVar.e((L && !P) || (profileStoriesView3.I && !profileStoriesView3.J)), profileStoriesView3.M);
        canvas3.save();
        float f19 = profileStoriesView3.K;
        canvas3.scale(f19, f19, rectF6.centerX(), rectF6.centerY());
        float V13 = cn.V1(rectF6.centerY(), profileStoriesView3.n0, profileStoriesView3.R);
        profileStoriesView3.O = null;
        io ioVar2 = profileStoriesView3.b0;
        io ioVar3 = profileStoriesView3.a0;
        q79 q79Var2 = profileStoriesView3.h;
        iqb iqbVar4 = profileStoriesView3.P;
        RectF rectF7 = profileStoriesView3.U;
        if (V12 > 0.0f) {
            rectF7.set(rectF6);
            f2 = V12;
            rectF7.inset(-cn.O(3.775f), -cn.O(3.775f));
            Paint a2 = iqbVar4.a(rectF7);
            if (profileStoriesView3.H == null) {
                ak9 ak9Var = new ak9(profileStoriesView3);
                profileStoriesView3.H = ak9Var;
                iqbVar = iqbVar4;
                f3 = f15;
                arrayList2 = arrayList;
                ak9Var.d(null, true, false);
                profileStoriesView3.H.s = hh2.b0(hwc.w0, j2);
            } else {
                iqbVar = iqbVar4;
                f3 = f15;
                arrayList2 = arrayList;
            }
            if (!upbVar.L(j2) || upbVar.P(j2)) {
                f14 = 1.0f;
            } else {
                ArrayList E = upbVar.E(j2);
                if (E != null) {
                    if (E.size() > 0) {
                        profileStoriesView3.O = (tpb) E.get(0);
                    }
                    float f20 = 0.0f;
                    for (int i5 = 0; i5 < E.size(); i5++) {
                        f20 += ((tpb) E.get(i5)).h;
                    }
                    f14 = f20 / E.size();
                } else {
                    f14 = 0.0f;
                }
            }
            profileStoriesView3.H.q = 0;
            int alpha = a2.getAlpha();
            a2.setAlpha((int) (alpha * i4 * f2));
            a2.setStrokeWidth(cn.O(2.33f));
            ak9 ak9Var2 = profileStoriesView3.H;
            ak9Var2.r = a2;
            f = i2;
            j = j2;
            ak9Var2.f((int) rectF7.left, (int) rectF7.top, (int) rectF7.right, (int) rectF7.bottom);
            profileStoriesView3.H.e(true, Utilities.i(f14, 1.0f, 0.0f));
            if (q79Var2.U) {
                profileStoriesView3.H.a(canvas3);
            }
            a2.setAlpha(alpha);
            profileStoriesView3.I = true;
            boolean z2 = profileStoriesView3.J;
            boolean z3 = profileStoriesView3.H.f >= 0.98f;
            profileStoriesView3.J = z3;
            if (z2 != z3) {
                ioVar3.f(true, profileStoriesView3.s);
                ioVar2.f(true, profileStoriesView3.r);
                AnimatorSet animatorSet = new AnimatorSet();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 1.05f);
                ofFloat.setDuration(100L);
                ofFloat.setInterpolator(m93.g);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(1.05f, 1.0f);
                ofFloat2.setDuration(250L);
                ofFloat2.setInterpolator(new OvershootInterpolator());
                f99 f99Var = new f99(profileStoriesView3, (byte) 4);
                ofFloat.addUpdateListener(f99Var);
                ofFloat2.addUpdateListener(f99Var);
                animatorSet.playSequentially(ofFloat, ofFloat2);
                animatorSet.addListener(new j59((Object) profileStoriesView3, (byte) 4));
                animatorSet.start();
            }
            paint = a2;
        } else {
            f = i2;
            f2 = V12;
            iqbVar = iqbVar4;
            f3 = f15;
            j = j2;
            arrayList2 = arrayList;
            profileStoriesView3.I = false;
            paint = null;
        }
        Paint paint8 = profileStoriesView3.a;
        Paint paint9 = profileStoriesView3.b;
        RectF rectF8 = profileStoriesView3.V;
        if (f2 < 1.0f) {
            f4 = 255.0f;
            f6 = (1.0f - f2) * Utilities.i(1.0f - (profileStoriesView3.R / 0.2f), 1.0f, 0.0f);
            f5 = 1.5f;
            float f21 = ioVar3.f(false, profileStoriesView3.s);
            float f22 = ioVar2.f(false, profileStoriesView3.r);
            if (P) {
                rectF7.set(rectF6);
                rectF7.inset(-cn.O(3.775f), -cn.O(3.775f));
                if (kqb.d == null) {
                    jd5 jd5Var = new jd5();
                    kqb.d = jd5Var;
                    jd5Var.a = true;
                    jd5Var.b = true;
                    jd5Var.c.setStrokeWidth(cn.O(2.0f));
                    kqb.d.c.setStyle(Paint.Style.STROKE);
                    kqb.d.c.setStrokeCap(Paint.Cap.ROUND);
                }
                int v0 = l8c.v0(null, l8c.gk, false);
                int v02 = l8c.v0(null, l8c.k7, false);
                kqb.d.d(or2.f(0.25f, v0, v02), v02, 0, 0);
                kqb.d.b(rectF7.left, rectF7.top, rectF7.right, rectF7.bottom);
                Paint paint10 = kqb.d.c;
                paint10.setStrokeWidth(cn.M(2.0f));
                paint10.setAlpha((int) (f6 * 255.0f));
                if (hh2.b0(hwc.w0, j)) {
                    float height = rectF7.height() * 0.32f;
                    canvas3.drawRoundRect(rectF7, height, height, paint10);
                } else {
                    canvas3.drawCircle(rectF7.centerX(), rectF7.centerY(), rectF7.width() / 2.0f, paint10);
                }
            } else if ((profileStoriesView3.w != null || profileStoriesView3.N > 0) && f6 > 0.0f) {
                rectF7.set(rectF6);
                rectF7.inset(-cn.O(3.775f), -cn.O(3.775f));
                rectF8.set(rectF6);
                rectF8.inset(-cn.O(3.41f), -cn.O(3.41f));
                float f23 = f;
                cn.Z1(f23, rectF7, rectF8, rectF8);
                RectF rectF9 = rectF8;
                Paint paint11 = paint;
                float V14 = cn.V1(0.0f, (float) ((cn.O(4.23f) / (rectF6.width() * 3.141592653589793d)) * 360.0d), Utilities.i(f21 - 1.0f, 1.0f, 0.0f) * f6);
                int min = Math.min(profileStoriesView3.s, 50);
                float min2 = Math.min(f21, 50.0f);
                int i6 = min > 20 ? 3 : 5;
                if (min <= 1) {
                    i6 = 0;
                }
                float V15 = cn.V1(i6 << 1, V14, f23);
                float max = (360.0f - (Math.max(0.0f, min2) * V15)) / Math.max(1.0f, min2);
                paint8.setColor(or2.f(profileStoriesView3.S, 1526726655, 973078528));
                paint8.getAlpha();
                float f24 = (-90.0f) - (V15 / 2.0f);
                boolean z4 = false;
                int i7 = 0;
                while (true) {
                    q79Var = q79Var2;
                    if (i7 >= min) {
                        break;
                    }
                    if (i7 < arrayList2.size()) {
                        ArrayList arrayList8 = arrayList2;
                        arrayList7 = arrayList8;
                        if (((zc9) arrayList8.get(i7)).l) {
                            z4 = true;
                        }
                    } else {
                        arrayList7 = arrayList2;
                    }
                    i7++;
                    q79Var2 = q79Var;
                    arrayList2 = arrayList7;
                }
                ArrayList arrayList9 = arrayList2;
                if (z4) {
                    RectF rectF10 = cn.P;
                    rectF10.set(rectF9);
                    rectF10.inset(-cn.M(12.0f), -cn.M(12.0f));
                    canvas3.saveLayerAlpha(rectF10, j38.d4, 31);
                    float x = ds1.x(profileStoriesView3.d0, 1.0f, 2.5f, 1.0f);
                    if (x != 1.0f) {
                        canvas3.save();
                        canvas3.scale(x, x, rectF7.centerX(), rectF7.centerY());
                    }
                    int alpha2 = paint9.getAlpha();
                    paint9.setAlpha((int) (alpha2 * f6));
                    rectF10.set(rectF9);
                    rectF10.inset(-cn.M(3.0f), -cn.M(3.0f));
                    paint9.setStrokeWidth(cn.O(2.5f));
                    profileStoriesView3.b(0.0f, 360.0f, canvas3, paint9, rectF9);
                    paint9.setAlpha(alpha2);
                    if (x != 1.0f) {
                        canvas3.restore();
                    }
                    paint3 = paint8;
                    arrayList3 = arrayList9;
                    rectF = rectF7;
                    rectF2 = rectF9;
                    iqbVar2 = iqbVar;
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
                            iqbVar3 = iqbVar;
                            f13 = max;
                            rectF4 = rectF7;
                            paint5 = paint14;
                            f11 = min2;
                            paint6 = paint15;
                        } else {
                            float x2 = i8 == 0 ? ds1.x(profileStoriesView4.d0, 1.0f, 2.5f, 1.0f) : 1.0f;
                            if (x2 != 1.0f) {
                                canvas4.save();
                                canvas4.scale(x2, x2, rectF7.centerX(), rectF7.centerY());
                            }
                            if (i8 < arrayList9.size()) {
                                arrayList5 = arrayList9;
                                if (((zc9) arrayList5.get(i8)).l) {
                                    z = true;
                                    if (i9 >= 1.0f) {
                                        iqb iqbVar5 = iqbVar;
                                        if (z) {
                                            a = paint11;
                                            paint7 = paint14;
                                        } else {
                                            a = iqbVar5.a(rectF7);
                                            paint7 = a;
                                        }
                                        f9 = V15;
                                        int alpha3 = paint7.getAlpha();
                                        arrayList6 = arrayList5;
                                        Paint paint16 = paint7;
                                        paint16.setAlpha((int) rl4.h(1.0f, i9, alpha3, f6));
                                        paint16.setStrokeWidth(cn.O(z ? 3.0f : 2.33f));
                                        f12 = i9;
                                        rectF3 = rectF7;
                                        paint5 = paint14;
                                        f11 = min2;
                                        paint6 = paint15;
                                        f10 = f26;
                                        i = min;
                                        iqbVar3 = iqbVar5;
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
                                        iqbVar3 = iqbVar;
                                        paint6 = paint15;
                                        f12 = i9;
                                    }
                                    if (f12 <= 0.0f) {
                                        Paint paint17 = z ? paint5 : paint6;
                                        int alpha4 = paint17.getAlpha();
                                        paint17.setAlpha((int) (alpha4 * f12 * f6));
                                        paint17.setStrokeWidth(cn.O(z ? 3.0f : 1.5f));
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
                                    if (x2 != 1.0f) {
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
                            if (x2 != 1.0f) {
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
                        iqbVar = iqbVar3;
                        min = i;
                    }
                    paint3 = paint13;
                    arrayList3 = arrayList9;
                    rectF = rectF7;
                    rectF2 = rectF9;
                    iqbVar2 = iqbVar;
                    paint2 = paint12;
                    profileStoriesView3 = profileStoriesView4;
                    canvas3 = canvas4;
                    paint = paint11;
                }
                if (z4) {
                    kqb.k(f6, profileStoriesView3.M, canvas3, rectF2, q79Var.getImageReceiver().U0);
                    canvas3.restore();
                }
            }
            rectF = rectF7;
            iqbVar2 = iqbVar;
            arrayList3 = arrayList2;
            paint2 = paint9;
            rectF2 = rectF8;
            paint3 = paint8;
            paint = paint;
        } else {
            rectF = rectF7;
            iqbVar2 = iqbVar;
            arrayList3 = arrayList2;
            f4 = 255.0f;
            f5 = 1.5f;
            paint2 = paint9;
            rectF2 = rectF8;
            paint3 = paint8;
            f6 = i4;
        }
        profileStoriesView3.getExpandRight();
        if (profileStoriesView3.R <= 0.0f || f6 >= 1.0f) {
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
                float f28 = ((zc9) arrayList4.get(i11)).j;
                cn.M(14.0f);
                i11++;
            }
            float f29 = f17;
            int i12 = 0;
            float f30 = 0.0f;
            while (i12 < arrayList4.size()) {
                zc9 zc9Var4 = (zc9) arrayList4.get(i12);
                float f31 = zc9Var4.j;
                RectF rectF11 = zc9Var4.n;
                int i13 = i12;
                float f32 = zc9Var4.k;
                float M = (cn.M(28.0f) / 2.0f) * f31;
                float f33 = profileStoriesView3.j0 + M + f30;
                float M2 = f30 + (cn.M(18.0f) * f31);
                float f34 = f33 + M;
                float max2 = Math.max(f29, f34);
                rectF.set(f33 - M, V13 - M, f34, V13 + M);
                float f35 = profileStoriesView3.R;
                float V16 = cn.V1(rectF6.centerX(), rectF.centerX(), f35);
                float V17 = cn.V1(rectF6.centerY(), rectF.centerY(), f35);
                float V18 = cn.V1(Math.min(rectF6.width(), rectF6.height()), Math.min(rectF.width(), rectF.height()), f35) / 2.0f;
                rectF2.set(V16 - V18, V17 - V18, V16 + V18, V17 + V18);
                zc9Var4.m.set(rectF2);
                rectF11.set(rectF2);
                float f36 = (-cn.V1(cn.O(2.66f), cn.V1(cn.O(1.33f), cn.O(2.33f), profileStoriesView3.R), profileStoriesView3.R * f32)) * f31;
                rectF11.inset(f36, f36);
                i12 = i13 + 1;
                f29 = max2;
                f30 = M2;
            }
            f7 = 18.0f;
            paint3.setColor(or2.f(profileStoriesView3.R, 1526726655, -2135178036));
            paint3.getAlpha();
            Paint a3 = iqbVar2.a(rectF);
            a3.setStrokeWidth(cn.V1(cn.O(2.33f), cn.O(f5), profileStoriesView3.R));
            paint3.setStrokeWidth(cn.V1(cn.O(1.125f), cn.O(f5), profileStoriesView3.R));
            paint2.setStrokeWidth(cn.V1(cn.O(1.125f), cn.O(f5), profileStoriesView3.R));
            int i14 = 0;
            while (i14 < arrayList4.size()) {
                zc9 zc9Var5 = (zc9) arrayList4.get(i14);
                int i15 = i14 - 2;
                zc9 zc9Var6 = i15 >= 0 ? (zc9) arrayList4.get(i15) : null;
                int i16 = i14 - 1;
                zc9 d = d(zc9Var6, i16 >= 0 ? (zc9) arrayList4.get(i16) : null, zc9Var5);
                int i17 = i14 + 1;
                int i18 = i14 + 2;
                zc9 d2 = d(i17 < arrayList4.size() ? (zc9) arrayList4.get(i17) : null, i18 < arrayList4.size() ? (zc9) arrayList4.get(i18) : null, zc9Var5);
                if (d != null) {
                    RectF rectF12 = d.n;
                    float centerX = rectF12.centerX();
                    RectF rectF13 = zc9Var5.n;
                    RectF rectF14 = zc9Var5.n;
                    if (Math.abs(centerX - rectF13.centerX()) < Math.abs((rectF14.width() / 2.0f) - (rectF12.width() / 2.0f)) || Math.abs(rectF12.centerX() - rectF14.centerX()) > (rectF14.width() / 2.0f) + (rectF12.width() / 2.0f)) {
                        zc9Var = null;
                        if (d2 != null) {
                            RectF rectF15 = d2.n;
                            float centerX2 = rectF15.centerX();
                            RectF rectF16 = zc9Var5.n;
                            RectF rectF17 = zc9Var5.n;
                            if (Math.abs(centerX2 - rectF16.centerX()) < Math.abs((rectF17.width() / 2.0f) - (rectF15.width() / 2.0f)) || Math.abs(rectF15.centerX() - rectF17.centerX()) > (rectF17.width() / 2.0f) + (rectF15.width() / 2.0f)) {
                                zc9Var2 = null;
                                if (zc9Var5.k < 1.0f) {
                                    int alpha5 = a3.getAlpha();
                                    a3.setAlpha((int) ((1.0f - f6) * (1.0f - zc9Var5.k) * alpha5 * zc9Var5.j));
                                    profileStoriesView3.c(canvas, zc9Var, zc9Var5, zc9Var2, a3);
                                    paint4 = a3;
                                    paint4.setAlpha(alpha5);
                                } else {
                                    paint4 = a3;
                                }
                                if (zc9Var5.k > 0.0f) {
                                    Paint paint18 = zc9Var5.l ? paint2 : paint3;
                                    int alpha6 = paint18.getAlpha();
                                    paint18.setAlpha((int) ((1.0f - f6) * alpha6 * zc9Var5.j * zc9Var5.k));
                                    profileStoriesView3 = this;
                                    profileStoriesView3.c(canvas, zc9Var, zc9Var5, zc9Var2, paint18);
                                    paint18.setAlpha(alpha6);
                                } else {
                                    profileStoriesView3 = this;
                                }
                                i14 = i17;
                                a3 = paint4;
                            }
                        }
                        zc9Var2 = d2;
                        if (zc9Var5.k < 1.0f) {
                        }
                        if (zc9Var5.k > 0.0f) {
                        }
                        i14 = i17;
                        a3 = paint4;
                    }
                }
                zc9Var = d;
                if (d2 != null) {
                }
                zc9Var2 = d2;
                if (zc9Var5.k < 1.0f) {
                }
                if (zc9Var5.k > 0.0f) {
                }
                i14 = i17;
                a3 = paint4;
            }
            Paint paint19 = a3;
            float f37 = f29;
            profileStoriesView = profileStoriesView3;
            canvas.saveLayerAlpha(0.0f, 0.0f, profileStoriesView3.getWidth(), profileStoriesView3.getHeight(), (int) ((1.0f - f6) * profileStoriesView3.R * f4), 31);
            canvas3 = canvas;
            for (int size = arrayList4.size() - 1; size >= 0; size--) {
                zc9 zc9Var7 = (zc9) arrayList4.get(size);
                ImageReceiver imageReceiver = zc9Var7.b;
                ImageReceiver imageReceiver2 = zc9Var7.b;
                if (imageReceiver.U0) {
                    int saveCount = canvas3.getSaveCount();
                    int i19 = size - 1;
                    int i20 = size - 2;
                    profileStoriesView.a(canvas3, zc9Var7, d(i19 >= 0 ? (zc9) arrayList4.get(i19) : null, i20 >= 0 ? (zc9) arrayList4.get(i20) : null, zc9Var7));
                    imageReceiver2.j0(zc9Var7.m);
                    imageReceiver2.g(canvas3);
                    canvas3.restoreToCount(saveCount);
                }
            }
            canvas3.restore();
            paint = paint19;
            f8 = f37;
        }
        if (paint != null) {
            paint.setStrokeWidth(cn.O(2.3f));
        }
        canvas3.restore();
        float max3 = Math.max(0.0f, (profileStoriesView.R - 0.5f) * 2.0f);
        if (max3 > 0.0f) {
            float V19 = cn.V1(rectF6.right + cn.M(16.0f), f8 + cn.M(12.0f), profileStoriesView.R);
            float V110 = cn.V1(profileStoriesView.getWidth(), f3, profileStoriesView.R);
            float V111 = cn.V1(rectF6.centerY(), profileStoriesView.l0, profileStoriesView.R);
            jp jpVar = profileStoriesView.n;
            jpVar.setBounds((int) V19, (int) (V111 - cn.M(f7)), (int) V110, (int) (V111 + cn.M(f7)));
            jpVar.C = (int) (max3 * f4);
            jpVar.draw(canvas3);
        }
    }

    public final void f(boolean z, boolean z2) {
        ArrayList<TL_stories.StoryItem> arrayList;
        int i;
        int i2;
        ArrayList arrayList2;
        upb upbVar;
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
        long e = hwc.h(i7).e();
        long j = this.d;
        int i8 = 0;
        boolean z4 = j == e;
        int currentTime = ConnectionsManager.getInstance(i7).getCurrentTime();
        TL_stories.PeerStories y = pq7.v1(i7).R1().y(j);
        TL_stories.PeerStories x = pq7.v1(i7).R1().x(j);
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
            upbVar = this.Q;
            i3 = -1;
            if (i21 >= size) {
                break;
            }
            zc9 zc9Var = (zc9) arrayList2.get(i21);
            int i22 = 0;
            while (true) {
                if (i22 >= arrayList3.size()) {
                    i22 = -1;
                    storyItem = null;
                    break;
                } else {
                    storyItem = (TL_stories.StoryItem) arrayList3.get(i22);
                    if (storyItem.id == zc9Var.a) {
                        break;
                    } else {
                        i22++;
                    }
                }
            }
            if (i22 == -1) {
                zc9Var.e = 0.0f;
            } else {
                zc9Var.c = i22;
                zc9Var.d = (z6 || !(peerStories == null || storyItem == null || storyItem.id > upbVar.w(j))) ? z5 : false;
            }
            if (!z) {
                boolean z9 = z5;
                zc9Var.f.g(zc9Var.d, z9);
                zc9Var.g.f(z9, zc9Var.c);
                zc9Var.h.f(z9, zc9Var.e);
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
                } else if (((zc9) arrayList2.get(i24)).a == storyItem5.id) {
                    break;
                } else {
                    i24++;
                }
            }
            if (i24 == i3) {
                storyItem5.dialogId = j;
                zc9 zc9Var2 = new zc9(this, storyItem5);
                zc9Var2.c = i23;
                zc9Var2.e = 1.0f;
                io ioVar = zc9Var2.h;
                ioVar.f(true, 0.0f);
                boolean z10 = z6 || (peerStories != null && storyItem5.id <= peerStories.max_read_id);
                zc9Var2.d = z10;
                if (!z) {
                    zc9Var2.f.g(z10, true);
                    zc9Var2.g.f(true, zc9Var2.c);
                    ioVar.f(true, zc9Var2.e);
                }
                arrayList2.add(zc9Var2);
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
            zc9 zc9Var3 = (zc9) arrayList2.get(i25);
            if (zc9Var3.e > 0.0f) {
                this.w = zc9Var3;
                break;
            }
            i25++;
        }
        ArrayList E = upbVar.E(j);
        this.N = E == null ? 0 : E.size();
        int max2 = Math.max(arrayList3.size(), i10);
        int i26 = (max2 != 0 || this.N == 0) ? max2 : 1;
        if (z2 && z && i26 == this.s + 1 && this.r == i + 1) {
            ValueAnimator valueAnimator = this.e0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            boolean[] zArr = {false};
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.e0 = ofFloat;
            ofFloat.addUpdateListener(new gm(this, zArr, (byte) 24));
            this.e0.addListener(new fh8(this, zArr, (byte) 6));
            y50.p(3.0f, this.e0);
            this.e0.setDuration(400L);
            this.e0.setStartDelay(120L);
            this.e0.start();
        }
        this.s = i26;
        if (i26 > 0) {
            z3 = false;
            str = xo6.G(i26, "Stories", new Object[0]);
        } else {
            z3 = false;
            str = "";
        }
        if (z && !xo6.a0) {
            z3 = true;
        }
        this.n.t(str, z3, true);
        iqb iqbVar = this.P;
        if (j >= 0) {
            TLRPC.User a2 = pq7.v1(i7).a2(Long.valueOf(j));
            if (a2 != null) {
                TLRPC.EmojiStatus emojiStatus = a2.emoji_status;
                if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                    iqbVar.c(fq7.a(emojiStatus), z);
                }
            }
            iqbVar.getClass();
            int i27 = (a2 == null || (peerColor2 = a2.profile_color) == null) ? -1 : peerColor2.color;
            gq7 gq7Var = pq7.v1(iqbVar.a).L3;
            iqbVar.c(gq7Var == null ? null : gq7Var.d(i27), z);
        } else {
            TLRPC.Chat N0 = pq7.v1(i7).N0(Long.valueOf(-j));
            if (N0 != null) {
                TLRPC.EmojiStatus emojiStatus2 = N0.emoji_status;
                if (emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible) {
                    iqbVar.c(fq7.a(emojiStatus2), z);
                }
            }
            iqbVar.getClass();
            int i28 = (N0 == null || (peerColor = N0.profile_color) == null) ? -1 : peerColor.color;
            gq7 gq7Var2 = pq7.v1(iqbVar.a).L3;
            iqbVar.c(gq7Var2 == null ? null : gq7Var2.d(i28), z);
        }
        invalidate();
    }

    public float getFragmentTransitionProgress() {
        return this.M;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.y = true;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.x;
            if (i >= arrayList.size()) {
                j38.f(this.c).b(this, j38.E5);
                return;
            } else {
                ((zc9) arrayList.get(i)).b.H();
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
                j38.f(this.c).n(this, j38.E5);
                return;
            } else {
                ((zc9) arrayList.get(i)).b.J();
                i++;
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean contains = this.R < 0.9f ? this.U.contains(motionEvent.getX(), motionEvent.getY()) : motionEvent.getX() >= this.j0 && motionEvent.getX() <= this.k0 && Math.abs(motionEvent.getY() - this.l0) < ((float) cn.M(32.0f));
        yc9 yc9Var = this.s0;
        if (contains && motionEvent.getAction() == 0) {
            this.t0 = System.currentTimeMillis();
            this.u0 = motionEvent.getX();
            this.v0 = motionEvent.getY();
            cn.r(yc9Var);
            cn.h3(yc9Var, ViewConfiguration.getLongPressTimeout());
            return true;
        }
        if (motionEvent.getAction() == 1) {
            cn.r(yc9Var);
            if (contains && System.currentTimeMillis() - this.t0 <= ViewConfiguration.getTapTimeout() && phf.a(this.u0, this.v0, motionEvent.getX(), motionEvent.getY()) <= cn.M(12.0f)) {
                upb upbVar = this.Q;
                long j = this.d;
                if (upbVar.L(j) || upbVar.J(j) || !this.x.isEmpty()) {
                    e(this.r0);
                    return true;
                }
            }
        } else if (motionEvent.getAction() == 3) {
            this.t0 = -1L;
            cn.r(yc9Var);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setActionBarActionMode(float f) {
        if (l8c.I.o()) {
            return;
        }
        this.S = f;
        invalidate();
    }

    public void setExpandProgress(float f) {
        if (this.R != f) {
            this.R = f;
            invalidate();
        }
    }

    public void setFragmentTransitionProgress(float f) {
        if (this.M == f) {
            return;
        }
        this.M = f;
        invalidate();
    }

    public void setProgressToStoriesInsets(float f) {
        if (this.L == f) {
            return;
        }
        this.L = f;
        invalidate();
    }

    public void setStories(TL_stories.PeerStories peerStories) {
        f(true, false);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.n || super.verifyDrawable(drawable);
    }

    public void e(dw8 dw8Var) {
    }
}
