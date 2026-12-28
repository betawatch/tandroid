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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class ProfileStoriesView extends View implements uv7 {
    public static final /* synthetic */ int w0 = 0;
    public ua9 H;
    public boolean I;
    public boolean J;
    public float K;
    public float L;
    public float M;
    public int N;
    public ceb O;
    public final reb P;
    public final deb Q;
    public float R;
    public float S;
    public final RectF T;
    public final RectF U;
    public final RectF V;
    private final Path W;
    public final Paint a;
    public final sn a0;
    public final Paint b;
    public final sn b0;
    public final int c;
    public final sn c0;
    public final long d;
    public float d0;
    public final boolean e;
    public ValueAnimator e0;
    public final sx5 f;
    private final Path f0;
    public final Matrix g0;
    public final yy8 h;
    public final PathMeasure h0;
    private final Path i0;
    public float j0;
    public float k0;
    public float l0;
    public float m0;
    public final uo n;
    public float n0;
    public boolean o0;
    public final sn p0;
    public final sn q0;
    public int r;
    public final p77 r0;
    public int s;
    public final y39 s0;
    public long t0;
    public float u0;
    public float v0;
    public z39 w;
    public final ArrayList x;
    public boolean y;

    public ProfileStoriesView(Context context, int i, long j, boolean z, sx5 sx5Var, yy8 yy8Var, wie wieVar) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        Paint paint3 = new Paint(1);
        uo uoVar = new uo(false, true, true);
        this.n = uoVar;
        Paint paint4 = new Paint(1);
        this.x = new ArrayList();
        Paint paint5 = new Paint(1);
        this.K = 1.0f;
        this.L = 1.0f;
        this.P = new reb(this);
        this.T = new RectF();
        this.U = new RectF();
        this.V = new RectF();
        this.W = new Path();
        h63 h63Var = h63.h;
        this.a0 = new sn(this, 0L, 480L, h63Var);
        this.b0 = new sn(this, 0L, 240L, h63Var);
        this.c0 = new sn(this, 0L, 150L, h63.f);
        this.d0 = 1.0f;
        this.f0 = new Path();
        this.g0 = new Matrix();
        this.h0 = new PathMeasure();
        this.i0 = new Path();
        this.p0 = new sn(this, 0L, 350L, h63Var);
        this.q0 = new sn(this, 0L, 350L, h63Var);
        az8 az8Var = (az8) this;
        this.r0 = new p77((Object) az8Var, (byte) 12);
        this.s0 = new y39(az8Var, (byte) 0);
        this.c = i;
        this.d = j;
        this.e = z;
        this.f = sx5Var;
        this.h = yy8Var;
        yy8Var.getImageReceiver().L1 = new y39(az8Var, (byte) 1);
        this.Q = gj7.w1(i).S1();
        paint.setColor(1526726655);
        paint.getAlpha();
        paint.setStrokeWidth(nm.O(1.5f));
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        paint2.setColor(aje.u0(aje.Wk, wieVar));
        paint2.setStrokeWidth(nm.O(1.5f));
        paint2.setStyle(style);
        paint2.setStrokeCap(cap);
        paint3.setColor(aje.u0(aje.X5, wieVar));
        uoVar.w(nm.M(18.0f));
        uoVar.n(0.4f, 320L, h63Var);
        uoVar.x(nm.o());
        uoVar.u(-1);
        uoVar.q(true);
        uoVar.setCallback(this);
        paint4.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        paint5.setStrokeWidth(nm.O(2.33f));
        paint5.setStyle(style);
        f(false, false);
    }

    public static z39 d(z39 z39Var, z39 z39Var2, z39 z39Var3) {
        if (z39Var3 == null) {
            return null;
        }
        RectF rectF = z39Var3.n;
        if (z39Var == null) {
            if (z39Var2 != null) {
                return z39Var2;
            }
            return null;
        }
        RectF rectF2 = z39Var.n;
        if (z39Var2 != null) {
            RectF rectF3 = z39Var2.n;
            if (Math.min(Math.abs(rectF2.left - rectF.right), Math.abs(rectF2.right - rectF.left)) <= Math.min(Math.abs(rectF3.left - rectF.right), Math.abs(rectF3.right - rectF.left))) {
                return z39Var2;
            }
        }
        return z39Var;
    }

    private float getExpandRight() {
        return this.m0 - (this.p0.e(this.o0) * nm.M(71.0f));
    }

    public final void a(Canvas canvas, z39 z39Var, z39 z39Var2) {
        if (z39Var2 == null) {
            return;
        }
        RectF rectF = z39Var2.m;
        RectF rectF2 = nm.P;
        rectF2.set(rectF);
        float f = -(nm.O(1.66f) * z39Var2.j);
        rectF2.inset(f, f);
        float centerX = rectF.centerX();
        float width = rectF.width() / 2.0f;
        RectF rectF3 = z39Var.m;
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
        if (!pe2.b0(b6f.w0, this.d)) {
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

    public final void c(Canvas canvas, z39 z39Var, z39 z39Var2, z39 z39Var3, Paint paint) {
        z39 z39Var4 = z39Var;
        RectF rectF = z39Var2.n;
        if (z39Var4 != null) {
            RectF rectF2 = z39Var4.n;
            if (z39Var3 != null) {
                RectF rectF3 = z39Var3.n;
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
            if (z39Var3 == null) {
                b(0.0f, 360.0f, canvas, paint, rectF);
                return;
            }
            z39Var4 = z39Var3;
        }
        RectF rectF4 = z39Var4.n;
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

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.E5) {
            f(true, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x082c  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x087e  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x08a5  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x08cb  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x089c  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0550  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x05be  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x05fb  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x05f0  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x05a6  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        ArrayList arrayList;
        float f;
        float f2;
        reb rebVar;
        float f3;
        long j;
        ArrayList arrayList2;
        Paint paint;
        RectF rectF;
        reb rebVar2;
        ArrayList arrayList3;
        float f4;
        Paint paint2;
        RectF rectF2;
        Paint paint3;
        float f5;
        ProfileStoriesView profileStoriesView;
        float f6;
        float f7;
        ArrayList arrayList4;
        z39 z39Var;
        z39 z39Var2;
        Paint paint4;
        yy8 yy8Var;
        ArrayList arrayList5;
        boolean z;
        ArrayList arrayList6;
        float f8;
        RectF rectF3;
        float f9;
        Paint paint5;
        int i;
        float f10;
        reb rebVar3;
        Paint paint6;
        float f11;
        ProfileStoriesView profileStoriesView2;
        Canvas canvas2;
        float f12;
        RectF rectF4;
        RectF rectF5;
        Paint a;
        Paint paint7;
        float f13;
        ceb cebVar;
        ProfileStoriesView profileStoriesView3 = this;
        Canvas canvas3 = canvas;
        float f14 = profileStoriesView3.q0.f(false, profileStoriesView3.k0);
        sx5 sx5Var = profileStoriesView3.f;
        float i2 = Utilities.i((sx5Var.getScaleX() - 1.0f) / 0.4f, 1.0f, 0.0f);
        float V1 = nm.V1(nm.O(4.0f), nm.O(3.5f), i2) * profileStoriesView3.L;
        float scaleX = (sx5Var.getScaleX() * V1) + sx5Var.getX();
        float scaleY = (sx5Var.getScaleY() * V1) + sx5Var.getY();
        float f15 = V1 * 2.0f;
        float scaleX2 = sx5Var.getScaleX() * (sx5Var.getWidth() - f15);
        float scaleY2 = (sx5Var.getScaleY() * (sx5Var.getHeight() - f15)) + scaleY;
        RectF rectF6 = profileStoriesView3.T;
        rectF6.set(scaleX, scaleY, scaleX2 + scaleX, scaleY2);
        float f16 = profileStoriesView3.j0;
        int i3 = 0;
        while (true) {
            arrayList = profileStoriesView3.x;
            if (i3 >= arrayList.size()) {
                break;
            }
            z39 z39Var3 = (z39) arrayList.get(i3);
            float f17 = z39Var3.h.f(false, z39Var3.e);
            z39Var3.j = f17;
            if (f17 > 0.0f || z39Var3.e > 0.0f) {
                z39Var3.i = z39Var3.g.f(false, z39Var3.c);
                z39Var3.k = z39Var3.f.e(z39Var3.d);
                if (i3 > 0 && ((z39) arrayList.get(i3 - 1)).i > z39Var3.i) {
                    Collections.sort(arrayList, new yk7((byte) 17));
                    break;
                }
            } else {
                z39Var3.b.J();
                arrayList.remove(i3);
                i3--;
            }
            i3++;
        }
        float i4 = Utilities.i(1.0f - (profileStoriesView3.R / 0.2f), 1.0f, 0.0f);
        deb debVar = profileStoriesView3.Q;
        long j2 = profileStoriesView3.d;
        boolean P = debVar.P(j2);
        boolean L = debVar.L(j2);
        sn snVar = profileStoriesView3.c0;
        if (!L && (cebVar = profileStoriesView3.O) != null && cebVar.w) {
            profileStoriesView3.I = false;
            profileStoriesView3.J = false;
            snVar.getClass();
            snVar.f(true, 0.0f);
        }
        float V12 = nm.V1(0.0f, snVar.e((L && !P) || (profileStoriesView3.I && !profileStoriesView3.J)), profileStoriesView3.M);
        canvas3.save();
        float f18 = profileStoriesView3.K;
        canvas3.scale(f18, f18, rectF6.centerX(), rectF6.centerY());
        float V13 = nm.V1(rectF6.centerY(), profileStoriesView3.n0, profileStoriesView3.R);
        profileStoriesView3.O = null;
        sn snVar2 = profileStoriesView3.b0;
        sn snVar3 = profileStoriesView3.a0;
        yy8 yy8Var2 = profileStoriesView3.h;
        reb rebVar4 = profileStoriesView3.P;
        RectF rectF7 = profileStoriesView3.U;
        if (V12 > 0.0f) {
            rectF7.set(rectF6);
            f2 = V12;
            rectF7.inset(-nm.O(3.775f), -nm.O(3.775f));
            Paint a2 = rebVar4.a(rectF7);
            if (profileStoriesView3.H == null) {
                ua9 ua9Var = new ua9(profileStoriesView3);
                profileStoriesView3.H = ua9Var;
                rebVar = rebVar4;
                f3 = f14;
                arrayList2 = arrayList;
                ua9Var.d(null, true, false);
                profileStoriesView3.H.s = pe2.b0(b6f.w0, j2);
            } else {
                rebVar = rebVar4;
                f3 = f14;
                arrayList2 = arrayList;
            }
            if (!debVar.L(j2) || debVar.P(j2)) {
                f13 = 1.0f;
            } else {
                ArrayList E = debVar.E(j2);
                if (E != null) {
                    if (E.size() > 0) {
                        profileStoriesView3.O = (ceb) E.get(0);
                    }
                    float f19 = 0.0f;
                    for (int i5 = 0; i5 < E.size(); i5++) {
                        f19 += ((ceb) E.get(i5)).h;
                    }
                    f13 = f19 / E.size();
                } else {
                    f13 = 0.0f;
                }
            }
            profileStoriesView3.H.q = 0;
            int alpha = a2.getAlpha();
            a2.setAlpha((int) (alpha * i4 * f2));
            a2.setStrokeWidth(nm.O(2.33f));
            ua9 ua9Var2 = profileStoriesView3.H;
            ua9Var2.r = a2;
            f = i2;
            j = j2;
            ua9Var2.f((int) rectF7.left, (int) rectF7.top, (int) rectF7.right, (int) rectF7.bottom);
            profileStoriesView3.H.e(true, Utilities.i(f13, 1.0f, 0.0f));
            if (yy8Var2.U) {
                profileStoriesView3.H.a(canvas3);
            }
            a2.setAlpha(alpha);
            profileStoriesView3.I = true;
            boolean z2 = profileStoriesView3.J;
            boolean z3 = profileStoriesView3.H.f >= 0.98f;
            profileStoriesView3.J = z3;
            if (z2 != z3) {
                snVar3.f(true, profileStoriesView3.s);
                snVar2.f(true, profileStoriesView3.r);
                AnimatorSet animatorSet = new AnimatorSet();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 1.05f);
                ofFloat.setDuration(100L);
                ofFloat.setInterpolator(h63.g);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(1.05f, 1.0f);
                ofFloat2.setDuration(250L);
                ofFloat2.setInterpolator(new OvershootInterpolator());
                py8 py8Var = new py8(profileStoriesView3, (byte) 5);
                ofFloat.addUpdateListener(py8Var);
                ofFloat2.addUpdateListener(py8Var);
                animatorSet.playSequentially(ofFloat, ofFloat2);
                animatorSet.addListener(new kw8(profileStoriesView3, (byte) 5));
                animatorSet.start();
            }
            paint = a2;
        } else {
            f = i2;
            f2 = V12;
            rebVar = rebVar4;
            f3 = f14;
            j = j2;
            arrayList2 = arrayList;
            profileStoriesView3.I = false;
            paint = null;
        }
        Paint paint8 = profileStoriesView3.a;
        Paint paint9 = profileStoriesView3.b;
        RectF rectF8 = profileStoriesView3.V;
        if (f2 < 1.0f) {
            f5 = (1.0f - f2) * Utilities.i(1.0f - (profileStoriesView3.R / 0.2f), 1.0f, 0.0f);
            f4 = 255.0f;
            float f20 = snVar3.f(false, profileStoriesView3.s);
            float f21 = snVar2.f(false, profileStoriesView3.r);
            if (P) {
                rectF7.set(rectF6);
                rectF7.inset(-nm.O(3.775f), -nm.O(3.775f));
                if (teb.d == null) {
                    a95 a95Var = new a95();
                    teb.d = a95Var;
                    a95Var.a = true;
                    a95Var.b = true;
                    a95Var.c.setStrokeWidth(nm.O(2.0f));
                    teb.d.c.setStyle(Paint.Style.STROKE);
                    teb.d.c.setStrokeCap(Paint.Cap.ROUND);
                }
                int v0 = aje.v0(null, aje.gk, false);
                int v02 = aje.v0(null, aje.k7, false);
                teb.d.d(ro2.f(0.25f, v0, v02), v02, 0, 0);
                teb.d.b(rectF7.left, rectF7.top, rectF7.right, rectF7.bottom);
                Paint paint10 = teb.d.c;
                paint10.setStrokeWidth(nm.M(2.0f));
                paint10.setAlpha((int) (f5 * 255.0f));
                if (pe2.b0(b6f.w0, j)) {
                    float height = rectF7.height() * 0.32f;
                    canvas3.drawRoundRect(rectF7, height, height, paint10);
                } else {
                    canvas3.drawCircle(rectF7.centerX(), rectF7.centerY(), rectF7.width() / 2.0f, paint10);
                }
            } else if ((profileStoriesView3.w != null || profileStoriesView3.N > 0) && f5 > 0.0f) {
                rectF7.set(rectF6);
                rectF7.inset(-nm.O(3.775f), -nm.O(3.775f));
                rectF8.set(rectF6);
                rectF8.inset(-nm.O(3.41f), -nm.O(3.41f));
                float f22 = f;
                nm.Z1(f22, rectF7, rectF8, rectF8);
                RectF rectF9 = rectF8;
                Paint paint11 = paint;
                float V14 = nm.V1(0.0f, (float) ((nm.O(4.23f) / (rectF6.width() * 3.141592653589793d)) * 360.0d), Utilities.i(f20 - 1.0f, 1.0f, 0.0f) * f5);
                int min = Math.min(profileStoriesView3.s, 50);
                float min2 = Math.min(f20, 50.0f);
                int i6 = min > 20 ? 3 : 5;
                if (min <= 1) {
                    i6 = 0;
                }
                float V15 = nm.V1(i6 << 1, V14, f22);
                float max = (360.0f - (Math.max(0.0f, min2) * V15)) / Math.max(1.0f, min2);
                paint8.setColor(ro2.f(profileStoriesView3.S, 1526726655, 973078528));
                paint8.getAlpha();
                float f23 = (-90.0f) - (V15 / 2.0f);
                boolean z4 = false;
                int i7 = 0;
                while (true) {
                    yy8Var = yy8Var2;
                    if (i7 >= min) {
                        break;
                    }
                    if (i7 < arrayList2.size() && ((z39) arrayList2.get(i7)).l) {
                        z4 = true;
                    }
                    i7++;
                    yy8Var2 = yy8Var;
                }
                if (z4) {
                    RectF rectF10 = nm.P;
                    rectF10.set(rectF9);
                    rectF10.inset(-nm.M(12.0f), -nm.M(12.0f));
                    canvas3.saveLayerAlpha(rectF10, yv7.d4, 31);
                    float x = mq1.x(profileStoriesView3.d0, 1.0f, 2.5f, 1.0f);
                    if (x != 1.0f) {
                        canvas3.save();
                        canvas3.scale(x, x, rectF7.centerX(), rectF7.centerY());
                    }
                    int alpha2 = paint9.getAlpha();
                    paint9.setAlpha((int) (alpha2 * f5));
                    rectF10.set(rectF9);
                    rectF10.inset(-nm.M(3.0f), -nm.M(3.0f));
                    paint9.setStrokeWidth(nm.O(2.5f));
                    profileStoriesView3.b(0.0f, 360.0f, canvas3, paint9, rectF9);
                    paint9.setAlpha(alpha2);
                    if (x != 1.0f) {
                        canvas3.restore();
                    }
                    paint3 = paint8;
                    rectF = rectF7;
                    rectF2 = rectF9;
                    rebVar2 = rebVar;
                    arrayList3 = arrayList2;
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
                        float f24 = i8;
                        Paint paint14 = paint12;
                        float f25 = f23;
                        float i9 = 1.0f - Utilities.i(f21 - f24, 1.0f, 0.0f);
                        Paint paint15 = paint13;
                        float i10 = 1.0f - Utilities.i((min - min2) - f24, 1.0f, 0.0f);
                        if (i10 < 0.0f) {
                            profileStoriesView2 = profileStoriesView4;
                            canvas2 = canvas4;
                            f8 = V15;
                            f23 = f25;
                            rectF5 = rectF9;
                            arrayList6 = arrayList2;
                            i = min;
                            rebVar3 = rebVar;
                            f12 = max;
                            rectF4 = rectF7;
                            paint5 = paint14;
                            f10 = min2;
                            paint6 = paint15;
                        } else {
                            float x2 = i8 == 0 ? mq1.x(profileStoriesView4.d0, 1.0f, 2.5f, 1.0f) : 1.0f;
                            if (x2 != 1.0f) {
                                canvas4.save();
                                canvas4.scale(x2, x2, rectF7.centerX(), rectF7.centerY());
                            }
                            if (i8 < arrayList2.size()) {
                                arrayList5 = arrayList2;
                                if (((z39) arrayList5.get(i8)).l) {
                                    z = true;
                                    if (i9 >= 1.0f) {
                                        reb rebVar5 = rebVar;
                                        if (z) {
                                            a = paint11;
                                            paint7 = paint14;
                                        } else {
                                            a = rebVar5.a(rectF7);
                                            paint7 = a;
                                        }
                                        f8 = V15;
                                        int alpha3 = paint7.getAlpha();
                                        arrayList6 = arrayList5;
                                        Paint paint16 = paint7;
                                        paint16.setAlpha((int) rh4.h(1.0f, i9, alpha3, f5));
                                        paint16.setStrokeWidth(nm.O(z ? 3.0f : 2.33f));
                                        f11 = i9;
                                        rectF3 = rectF7;
                                        paint5 = paint14;
                                        f10 = min2;
                                        paint6 = paint15;
                                        f9 = f25;
                                        i = min;
                                        rebVar3 = rebVar5;
                                        profileStoriesView4.b(f9, (-max) * i10, canvas4, paint16, rectF3);
                                        paint16.setAlpha(alpha3);
                                        paint11 = a;
                                    } else {
                                        arrayList6 = arrayList5;
                                        f8 = V15;
                                        rectF3 = rectF7;
                                        f9 = f25;
                                        paint5 = paint14;
                                        i = min;
                                        f10 = min2;
                                        rebVar3 = rebVar;
                                        paint6 = paint15;
                                        f11 = i9;
                                    }
                                    if (f11 <= 0.0f) {
                                        Paint paint17 = z ? paint5 : paint6;
                                        int alpha4 = paint17.getAlpha();
                                        paint17.setAlpha((int) (alpha4 * f11 * f5));
                                        paint17.setStrokeWidth(nm.O(z ? 3.0f : 1.5f));
                                        float f26 = (-max) * i10;
                                        profileStoriesView2 = this;
                                        canvas2 = canvas;
                                        f12 = max;
                                        rectF4 = rectF3;
                                        rectF5 = rectF9;
                                        profileStoriesView2.b(f9, f26, canvas2, paint17, rectF5);
                                        paint17.setAlpha(alpha4);
                                    } else {
                                        profileStoriesView2 = this;
                                        canvas2 = canvas;
                                        f12 = max;
                                        rectF4 = rectF3;
                                        rectF5 = rectF9;
                                    }
                                    if (x2 != 1.0f) {
                                        canvas2.restore();
                                    }
                                    f23 = f9 - ((f8 * i10) + (f12 * i10));
                                }
                            } else {
                                arrayList5 = arrayList2;
                            }
                            z = false;
                            if (i9 >= 1.0f) {
                            }
                            if (f11 <= 0.0f) {
                            }
                            if (x2 != 1.0f) {
                            }
                            f23 = f9 - ((f8 * i10) + (f12 * i10));
                        }
                        i8++;
                        canvas4 = canvas2;
                        rectF9 = rectF5;
                        paint13 = paint6;
                        min2 = f10;
                        V15 = f8;
                        arrayList2 = arrayList6;
                        profileStoriesView4 = profileStoriesView2;
                        paint12 = paint5;
                        rectF7 = rectF4;
                        max = f12;
                        rebVar = rebVar3;
                        min = i;
                    }
                    paint3 = paint13;
                    rectF = rectF7;
                    rectF2 = rectF9;
                    rebVar2 = rebVar;
                    arrayList3 = arrayList2;
                    paint2 = paint12;
                    profileStoriesView3 = profileStoriesView4;
                    canvas3 = canvas4;
                    paint = paint11;
                }
                if (z4) {
                    teb.k(f5, profileStoriesView3.M, canvas3, rectF2, yy8Var.getImageReceiver().U0);
                    canvas3.restore();
                }
            }
            rectF = rectF7;
            rebVar2 = rebVar;
            arrayList3 = arrayList2;
            paint2 = paint9;
            rectF2 = rectF8;
            paint3 = paint8;
            paint = paint;
        } else {
            rectF = rectF7;
            rebVar2 = rebVar;
            arrayList3 = arrayList2;
            f4 = 255.0f;
            paint2 = paint9;
            rectF2 = rectF8;
            paint3 = paint8;
            f5 = i4;
        }
        profileStoriesView3.getExpandRight();
        if (profileStoriesView3.R <= 0.0f || f5 >= 1.0f) {
            profileStoriesView = profileStoriesView3;
            f6 = 18.0f;
            f7 = f16;
        } else {
            int i11 = 0;
            while (true) {
                arrayList4 = arrayList3;
                if (i11 >= arrayList3.size()) {
                    break;
                }
                float f27 = ((z39) arrayList4.get(i11)).j;
                nm.M(14.0f);
                i11++;
            }
            float f28 = f16;
            int i12 = 0;
            float f29 = 0.0f;
            while (i12 < arrayList4.size()) {
                z39 z39Var4 = (z39) arrayList4.get(i12);
                float f30 = z39Var4.j;
                RectF rectF11 = z39Var4.n;
                int i13 = i12;
                float f31 = z39Var4.k;
                float M = (nm.M(28.0f) / 2.0f) * f30;
                float f32 = profileStoriesView3.j0 + M + f29;
                float M2 = f29 + (nm.M(18.0f) * f30);
                float f33 = f32 + M;
                float max2 = Math.max(f28, f33);
                rectF.set(f32 - M, V13 - M, f33, V13 + M);
                float f34 = profileStoriesView3.R;
                float V16 = nm.V1(rectF6.centerX(), rectF.centerX(), f34);
                float V17 = nm.V1(rectF6.centerY(), rectF.centerY(), f34);
                float V18 = nm.V1(Math.min(rectF6.width(), rectF6.height()), Math.min(rectF.width(), rectF.height()), f34) / 2.0f;
                rectF2.set(V16 - V18, V17 - V18, V16 + V18, V17 + V18);
                z39Var4.m.set(rectF2);
                rectF11.set(rectF2);
                float f35 = (-nm.V1(nm.O(2.66f), nm.V1(nm.O(1.33f), nm.O(2.33f), profileStoriesView3.R), profileStoriesView3.R * f31)) * f30;
                rectF11.inset(f35, f35);
                i12 = i13 + 1;
                f28 = max2;
                f29 = M2;
            }
            f6 = 18.0f;
            paint3.setColor(ro2.f(profileStoriesView3.R, 1526726655, -2135178036));
            paint3.getAlpha();
            Paint a3 = rebVar2.a(rectF);
            a3.setStrokeWidth(nm.V1(nm.O(2.33f), nm.O(1.5f), profileStoriesView3.R));
            paint3.setStrokeWidth(nm.V1(nm.O(1.125f), nm.O(1.5f), profileStoriesView3.R));
            paint2.setStrokeWidth(nm.V1(nm.O(1.125f), nm.O(1.5f), profileStoriesView3.R));
            int i14 = 0;
            while (i14 < arrayList4.size()) {
                z39 z39Var5 = (z39) arrayList4.get(i14);
                int i15 = i14 - 2;
                z39 z39Var6 = i15 >= 0 ? (z39) arrayList4.get(i15) : null;
                int i16 = i14 - 1;
                z39 d = d(z39Var6, i16 >= 0 ? (z39) arrayList4.get(i16) : null, z39Var5);
                int i17 = i14 + 1;
                int i18 = i14 + 2;
                z39 d2 = d(i17 < arrayList4.size() ? (z39) arrayList4.get(i17) : null, i18 < arrayList4.size() ? (z39) arrayList4.get(i18) : null, z39Var5);
                if (d != null) {
                    RectF rectF12 = d.n;
                    float centerX = rectF12.centerX();
                    RectF rectF13 = z39Var5.n;
                    RectF rectF14 = z39Var5.n;
                    if (Math.abs(centerX - rectF13.centerX()) < Math.abs((rectF14.width() / 2.0f) - (rectF12.width() / 2.0f)) || Math.abs(rectF12.centerX() - rectF14.centerX()) > (rectF14.width() / 2.0f) + (rectF12.width() / 2.0f)) {
                        z39Var = null;
                        if (d2 != null) {
                            RectF rectF15 = d2.n;
                            float centerX2 = rectF15.centerX();
                            RectF rectF16 = z39Var5.n;
                            RectF rectF17 = z39Var5.n;
                            if (Math.abs(centerX2 - rectF16.centerX()) < Math.abs((rectF17.width() / 2.0f) - (rectF15.width() / 2.0f)) || Math.abs(rectF15.centerX() - rectF17.centerX()) > (rectF17.width() / 2.0f) + (rectF15.width() / 2.0f)) {
                                z39Var2 = null;
                                if (z39Var5.k < 1.0f) {
                                    int alpha5 = a3.getAlpha();
                                    a3.setAlpha((int) ((1.0f - f5) * (1.0f - z39Var5.k) * alpha5 * z39Var5.j));
                                    profileStoriesView3.c(canvas, z39Var, z39Var5, z39Var2, a3);
                                    paint4 = a3;
                                    paint4.setAlpha(alpha5);
                                } else {
                                    paint4 = a3;
                                }
                                if (z39Var5.k > 0.0f) {
                                    Paint paint18 = z39Var5.l ? paint2 : paint3;
                                    int alpha6 = paint18.getAlpha();
                                    paint18.setAlpha((int) ((1.0f - f5) * alpha6 * z39Var5.j * z39Var5.k));
                                    profileStoriesView3 = this;
                                    profileStoriesView3.c(canvas, z39Var, z39Var5, z39Var2, paint18);
                                    paint18.setAlpha(alpha6);
                                } else {
                                    profileStoriesView3 = this;
                                }
                                i14 = i17;
                                a3 = paint4;
                            }
                        }
                        z39Var2 = d2;
                        if (z39Var5.k < 1.0f) {
                        }
                        if (z39Var5.k > 0.0f) {
                        }
                        i14 = i17;
                        a3 = paint4;
                    }
                }
                z39Var = d;
                if (d2 != null) {
                }
                z39Var2 = d2;
                if (z39Var5.k < 1.0f) {
                }
                if (z39Var5.k > 0.0f) {
                }
                i14 = i17;
                a3 = paint4;
            }
            Paint paint19 = a3;
            float f36 = f28;
            profileStoriesView = profileStoriesView3;
            canvas.saveLayerAlpha(0.0f, 0.0f, profileStoriesView3.getWidth(), profileStoriesView3.getHeight(), (int) ((1.0f - f5) * profileStoriesView3.R * f4), 31);
            canvas3 = canvas;
            for (int size = arrayList4.size() - 1; size >= 0; size--) {
                z39 z39Var7 = (z39) arrayList4.get(size);
                ImageReceiver imageReceiver = z39Var7.b;
                ImageReceiver imageReceiver2 = z39Var7.b;
                if (imageReceiver.U0) {
                    int saveCount = canvas3.getSaveCount();
                    int i19 = size - 1;
                    int i20 = size - 2;
                    profileStoriesView.a(canvas3, z39Var7, d(i19 >= 0 ? (z39) arrayList4.get(i19) : null, i20 >= 0 ? (z39) arrayList4.get(i20) : null, z39Var7));
                    imageReceiver2.i0(z39Var7.m);
                    imageReceiver2.g(canvas3);
                    canvas3.restoreToCount(saveCount);
                }
            }
            canvas3.restore();
            paint = paint19;
            f7 = f36;
        }
        if (paint != null) {
            paint.setStrokeWidth(nm.O(2.3f));
        }
        canvas3.restore();
        float max3 = Math.max(0.0f, (profileStoriesView.R - 0.5f) * 2.0f);
        if (max3 > 0.0f) {
            float V19 = nm.V1(rectF6.right + nm.M(16.0f), f7 + nm.M(12.0f), profileStoriesView.R);
            float V110 = nm.V1(profileStoriesView.getWidth(), f3, profileStoriesView.R);
            float V111 = nm.V1(rectF6.centerY(), profileStoriesView.l0, profileStoriesView.R);
            uo uoVar = profileStoriesView.n;
            uoVar.setBounds((int) V19, (int) (V111 - nm.M(f6)), (int) V110, (int) (V111 + nm.M(f6)));
            uoVar.C = (int) (max3 * f4);
            uoVar.draw(canvas3);
        }
    }

    public final void f(boolean z, boolean z2) {
        ArrayList<TL_stories.StoryItem> arrayList;
        int i;
        int i2;
        ArrayList arrayList2;
        deb debVar;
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
        long e = b6f.h(i7).e();
        long j = this.d;
        int i8 = 0;
        boolean z4 = j == e;
        int currentTime = ConnectionsManager.getInstance(i7).getCurrentTime();
        nic y = gj7.w1(i7).S1().y(j);
        nic x = gj7.w1(i7).S1().x(j);
        nic nicVar = j == 0 ? null : y;
        int max = y != null ? Math.max(0, y.max_read_id) : 0;
        if (x != null) {
            max = Math.max(max, x.max_read_id);
        }
        if (nicVar == null || (arrayList = nicVar.stories) == null) {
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
            debVar = this.Q;
            i3 = -1;
            if (i21 >= size) {
                break;
            }
            z39 z39Var = (z39) arrayList2.get(i21);
            int i22 = 0;
            while (true) {
                if (i22 >= arrayList3.size()) {
                    i22 = -1;
                    storyItem = null;
                    break;
                } else {
                    storyItem = (TL_stories.StoryItem) arrayList3.get(i22);
                    if (storyItem.id == z39Var.a) {
                        break;
                    } else {
                        i22++;
                    }
                }
            }
            if (i22 == -1) {
                z39Var.e = 0.0f;
            } else {
                z39Var.c = i22;
                z39Var.d = (z6 || !(nicVar == null || storyItem == null || storyItem.id > debVar.w(j))) ? z5 : false;
            }
            if (!z) {
                boolean z9 = z5;
                z39Var.f.g(z39Var.d, z9);
                z39Var.g.f(z9, z39Var.c);
                z39Var.h.f(z9, z39Var.e);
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
                } else if (((z39) arrayList2.get(i24)).a == storyItem5.id) {
                    break;
                } else {
                    i24++;
                }
            }
            if (i24 == i3) {
                storyItem5.dialogId = j;
                z39 z39Var2 = new z39(this, storyItem5);
                z39Var2.c = i23;
                z39Var2.e = 1.0f;
                sn snVar = z39Var2.h;
                snVar.f(true, 0.0f);
                boolean z10 = z6 || (nicVar != null && storyItem5.id <= nicVar.max_read_id);
                z39Var2.d = z10;
                if (!z) {
                    z39Var2.f.g(z10, true);
                    z39Var2.g.f(true, z39Var2.c);
                    snVar.f(true, z39Var2.e);
                }
                arrayList2.add(z39Var2);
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
            z39 z39Var3 = (z39) arrayList2.get(i25);
            if (z39Var3.e > 0.0f) {
                this.w = z39Var3;
                break;
            }
            i25++;
        }
        ArrayList E = debVar.E(j);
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
            ofFloat.addUpdateListener(new rl(this, zArr, (byte) 24));
            this.e0.addListener(new e98(this, zArr, (byte) 6));
            h50.p(3.0f, this.e0);
            this.e0.setDuration(400L);
            this.e0.setStartDelay(120L);
            this.e0.start();
        }
        this.s = i26;
        if (i26 > 0) {
            z3 = false;
            str = ki6.G(i26, "Stories", new Object[0]);
        } else {
            z3 = false;
            str = "";
        }
        if (z && !ki6.a0) {
            z3 = true;
        }
        this.n.t(str, z3, true);
        reb rebVar = this.P;
        if (j >= 0) {
            qzc b2 = gj7.w1(i7).b2(Long.valueOf(j));
            if (b2 != null) {
                TLRPC.EmojiStatus emojiStatus = b2.emoji_status;
                if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                    rebVar.c(xi7.a(emojiStatus), z);
                }
            }
            rebVar.getClass();
            int i27 = (b2 == null || (peerColor2 = b2.profile_color) == null) ? -1 : peerColor2.color;
            l01 l01Var = gj7.w1(rebVar.a).L3;
            rebVar.c(l01Var == null ? null : l01Var.g(i27), z);
        } else {
            tub O0 = gj7.w1(i7).O0(Long.valueOf(-j));
            if (O0 != null) {
                TLRPC.EmojiStatus emojiStatus2 = O0.emoji_status;
                if (emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible) {
                    rebVar.c(xi7.a(emojiStatus2), z);
                }
            }
            rebVar.getClass();
            int i28 = (O0 == null || (peerColor = O0.profile_color) == null) ? -1 : peerColor.color;
            l01 l01Var2 = gj7.w1(rebVar.a).L3;
            rebVar.c(l01Var2 == null ? null : l01Var2.g(i28), z);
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
                yv7.f(this.c).b(this, yv7.E5);
                return;
            } else {
                ((z39) arrayList.get(i)).b.H();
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
                yv7.f(this.c).n(this, yv7.E5);
                return;
            } else {
                ((z39) arrayList.get(i)).b.J();
                i++;
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean contains = this.R < 0.9f ? this.U.contains(motionEvent.getX(), motionEvent.getY()) : motionEvent.getX() >= this.j0 && motionEvent.getX() <= this.k0 && Math.abs(motionEvent.getY() - this.l0) < ((float) nm.M(32.0f));
        y39 y39Var = this.s0;
        if (contains && motionEvent.getAction() == 0) {
            this.t0 = System.currentTimeMillis();
            this.u0 = motionEvent.getX();
            this.v0 = motionEvent.getY();
            nm.r(y39Var);
            nm.i3(y39Var, ViewConfiguration.getLongPressTimeout());
            return true;
        }
        if (motionEvent.getAction() == 1) {
            nm.r(y39Var);
            if (contains && System.currentTimeMillis() - this.t0 <= ViewConfiguration.getTapTimeout() && srh.a(this.u0, this.v0, motionEvent.getX(), motionEvent.getY()) <= nm.M(12.0f)) {
                deb debVar = this.Q;
                long j = this.d;
                if (debVar.L(j) || debVar.J(j) || !this.x.isEmpty()) {
                    e(this.r0);
                    return true;
                }
            }
        } else if (motionEvent.getAction() == 3) {
            this.t0 = -1L;
            nm.r(y39Var);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setActionBarActionMode(float f) {
        if (aje.I.o()) {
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

    public void setStories(nic nicVar) {
        f(true, false);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.n || super.verifyDrawable(drawable);
    }

    public void e(p77 p77Var) {
    }
}
