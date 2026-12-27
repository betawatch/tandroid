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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public class ProfileStoriesView extends View implements a38 {
    public static final /* synthetic */ int w0 = 0;
    public vj9 H;
    public boolean I;
    public boolean J;
    public float K;
    public float L;
    public float M;
    public int N;
    public mpb O;
    public final bqb P;
    public final npb Q;
    public float R;
    public float S;
    public final RectF T;
    public final RectF U;
    public final RectF V;
    private final Path W;
    public final Paint a;
    public final go a0;
    public final Paint b;
    public final go b0;
    public final int c;
    public final go c0;
    public final long d;
    public float d0;
    public final boolean e;
    public ValueAnimator e0;
    public final af6 f;
    private final Path f0;
    public final Matrix g0;
    public final n79 h;
    public final PathMeasure h0;
    private final Path i0;
    public float j0;
    public float k0;
    public float l0;
    public float m0;
    public final hp n;
    public float n0;
    public boolean o0;
    public final go p0;
    public final go q0;
    public int r;
    public final c89 r0;
    public int s;
    public final uc9 s0;
    public long t0;
    public float u0;
    public float v0;
    public vc9 w;
    public final ArrayList x;
    public boolean y;

    public ProfileStoriesView(Context context, int i, long j, boolean z, af6 af6Var, n79 n79Var, krd krdVar) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        Paint paint3 = new Paint(1);
        hp hpVar = new hp(false, true, true);
        this.n = hpVar;
        Paint paint4 = new Paint(1);
        this.x = new ArrayList();
        Paint paint5 = new Paint(1);
        this.K = 1.0f;
        this.L = 1.0f;
        this.P = new bqb(this);
        this.T = new RectF();
        this.U = new RectF();
        this.V = new RectF();
        this.W = new Path();
        d93 d93Var = d93.h;
        this.a0 = new go(this, 0L, 480L, d93Var);
        this.b0 = new go(this, 0L, 240L, d93Var);
        this.c0 = new go(this, 0L, 150L, d93.f);
        this.d0 = 1.0f;
        this.f0 = new Path();
        this.g0 = new Matrix();
        this.h0 = new PathMeasure();
        this.i0 = new Path();
        this.p0 = new go(this, 0L, 350L, d93Var);
        this.q0 = new go(this, 0L, 350L, d93Var);
        q79 q79Var = (q79) this;
        this.r0 = new c89(q79Var, (byte) 1);
        this.s0 = new uc9(q79Var, (byte) 0);
        this.c = i;
        this.d = j;
        this.e = z;
        this.f = af6Var;
        this.h = n79Var;
        n79Var.getImageReceiver().L1 = new uc9(q79Var, (byte) 1);
        this.Q = kq7.w1(i).S1();
        paint.setColor(1526726655);
        paint.getAlpha();
        paint.setStrokeWidth(an.O(1.5f));
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        paint2.setColor(ord.u0(ord.Wk, krdVar));
        paint2.setStrokeWidth(an.O(1.5f));
        paint2.setStyle(style);
        paint2.setStrokeCap(cap);
        paint3.setColor(ord.u0(ord.X5, krdVar));
        hpVar.w(an.M(18.0f));
        hpVar.n(0.4f, 320L, d93Var);
        hpVar.x(an.o());
        hpVar.u(-1);
        hpVar.q(true);
        hpVar.setCallback(this);
        paint4.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        paint5.setStrokeWidth(an.O(2.33f));
        paint5.setStyle(style);
        f(false, false);
    }

    public static vc9 d(vc9 vc9Var, vc9 vc9Var2, vc9 vc9Var3) {
        if (vc9Var3 == null) {
            return null;
        }
        RectF rectF = vc9Var3.n;
        if (vc9Var == null) {
            if (vc9Var2 != null) {
                return vc9Var2;
            }
            return null;
        }
        RectF rectF2 = vc9Var.n;
        if (vc9Var2 != null) {
            RectF rectF3 = vc9Var2.n;
            if (Math.min(Math.abs(rectF2.left - rectF.right), Math.abs(rectF2.right - rectF.left)) <= Math.min(Math.abs(rectF3.left - rectF.right), Math.abs(rectF3.right - rectF.left))) {
                return vc9Var2;
            }
        }
        return vc9Var;
    }

    private float getExpandRight() {
        return this.m0 - (this.p0.e(this.o0) * an.M(71.0f));
    }

    public final void a(Canvas canvas, vc9 vc9Var, vc9 vc9Var2) {
        if (vc9Var2 == null) {
            return;
        }
        RectF rectF = vc9Var2.m;
        RectF rectF2 = an.P;
        rectF2.set(rectF);
        float f = -(an.O(1.66f) * vc9Var2.j);
        rectF2.inset(f, f);
        float centerX = rectF.centerX();
        float width = rectF.width() / 2.0f;
        RectF rectF3 = vc9Var.m;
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
        if (!yg2.b0(mfe.w0, this.d)) {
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

    public final void c(Canvas canvas, vc9 vc9Var, vc9 vc9Var2, vc9 vc9Var3, Paint paint) {
        vc9 vc9Var4 = vc9Var;
        RectF rectF = vc9Var2.n;
        if (vc9Var4 != null) {
            RectF rectF2 = vc9Var4.n;
            if (vc9Var3 != null) {
                RectF rectF3 = vc9Var3.n;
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
            if (vc9Var3 == null) {
                b(0.0f, 360.0f, canvas, paint, rectF);
                return;
            }
            vc9Var4 = vc9Var3;
        }
        RectF rectF4 = vc9Var4.n;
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

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.E5) {
            f(true, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x082d  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x087f  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x08a6  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x08cc  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x089d  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0551  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x05bf  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x05fc  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x05f1  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x05a7  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        ArrayList arrayList;
        float f;
        float f2;
        bqb bqbVar;
        float f3;
        long j;
        ArrayList arrayList2;
        Paint paint;
        RectF rectF;
        bqb bqbVar2;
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
        vc9 vc9Var;
        vc9 vc9Var2;
        Paint paint4;
        n79 n79Var;
        ArrayList arrayList5;
        boolean z;
        ArrayList arrayList6;
        float f8;
        RectF rectF3;
        float f9;
        Paint paint5;
        int i;
        float f10;
        bqb bqbVar3;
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
        mpb mpbVar;
        ProfileStoriesView profileStoriesView3 = this;
        Canvas canvas3 = canvas;
        float f14 = profileStoriesView3.q0.f(false, profileStoriesView3.k0);
        af6 af6Var = profileStoriesView3.f;
        float i2 = Utilities.i((af6Var.getScaleX() - 1.0f) / 0.4f, 1.0f, 0.0f);
        float V1 = an.V1(an.O(4.0f), an.O(3.5f), i2) * profileStoriesView3.L;
        float scaleX = (af6Var.getScaleX() * V1) + af6Var.getX();
        float scaleY = (af6Var.getScaleY() * V1) + af6Var.getY();
        float f15 = V1 * 2.0f;
        float scaleX2 = af6Var.getScaleX() * (af6Var.getWidth() - f15);
        float scaleY2 = (af6Var.getScaleY() * (af6Var.getHeight() - f15)) + scaleY;
        RectF rectF6 = profileStoriesView3.T;
        rectF6.set(scaleX, scaleY, scaleX2 + scaleX, scaleY2);
        float f16 = profileStoriesView3.j0;
        int i3 = 0;
        while (true) {
            arrayList = profileStoriesView3.x;
            if (i3 >= arrayList.size()) {
                break;
            }
            vc9 vc9Var3 = (vc9) arrayList.get(i3);
            float f17 = vc9Var3.h.f(false, vc9Var3.e);
            vc9Var3.j = f17;
            if (f17 > 0.0f || vc9Var3.e > 0.0f) {
                vc9Var3.i = vc9Var3.g.f(false, vc9Var3.c);
                vc9Var3.k = vc9Var3.f.e(vc9Var3.d);
                if (i3 > 0 && ((vc9) arrayList.get(i3 - 1)).i > vc9Var3.i) {
                    Collections.sort(arrayList, new sv7((byte) 16));
                    break;
                }
            } else {
                vc9Var3.b.J();
                arrayList.remove(i3);
                i3--;
            }
            i3++;
        }
        float i4 = Utilities.i(1.0f - (profileStoriesView3.R / 0.2f), 1.0f, 0.0f);
        npb npbVar = profileStoriesView3.Q;
        long j2 = profileStoriesView3.d;
        boolean P = npbVar.P(j2);
        boolean L = npbVar.L(j2);
        go goVar = profileStoriesView3.c0;
        if (!L && (mpbVar = profileStoriesView3.O) != null && mpbVar.w) {
            profileStoriesView3.I = false;
            profileStoriesView3.J = false;
            goVar.getClass();
            goVar.f(true, 0.0f);
        }
        float V12 = an.V1(0.0f, goVar.e((L && !P) || (profileStoriesView3.I && !profileStoriesView3.J)), profileStoriesView3.M);
        canvas3.save();
        float f18 = profileStoriesView3.K;
        canvas3.scale(f18, f18, rectF6.centerX(), rectF6.centerY());
        float V13 = an.V1(rectF6.centerY(), profileStoriesView3.n0, profileStoriesView3.R);
        profileStoriesView3.O = null;
        go goVar2 = profileStoriesView3.b0;
        go goVar3 = profileStoriesView3.a0;
        n79 n79Var2 = profileStoriesView3.h;
        bqb bqbVar4 = profileStoriesView3.P;
        RectF rectF7 = profileStoriesView3.U;
        if (V12 > 0.0f) {
            rectF7.set(rectF6);
            f2 = V12;
            rectF7.inset(-an.O(3.775f), -an.O(3.775f));
            Paint a2 = bqbVar4.a(rectF7);
            if (profileStoriesView3.H == null) {
                vj9 vj9Var = new vj9(profileStoriesView3);
                profileStoriesView3.H = vj9Var;
                bqbVar = bqbVar4;
                f3 = f14;
                arrayList2 = arrayList;
                vj9Var.d(null, true, false);
                profileStoriesView3.H.s = yg2.b0(mfe.w0, j2);
            } else {
                bqbVar = bqbVar4;
                f3 = f14;
                arrayList2 = arrayList;
            }
            if (!npbVar.L(j2) || npbVar.P(j2)) {
                f13 = 1.0f;
            } else {
                ArrayList E = npbVar.E(j2);
                if (E != null) {
                    if (E.size() > 0) {
                        profileStoriesView3.O = (mpb) E.get(0);
                    }
                    float f19 = 0.0f;
                    for (int i5 = 0; i5 < E.size(); i5++) {
                        f19 += ((mpb) E.get(i5)).h;
                    }
                    f13 = f19 / E.size();
                } else {
                    f13 = 0.0f;
                }
            }
            profileStoriesView3.H.q = 0;
            int alpha = a2.getAlpha();
            a2.setAlpha((int) (alpha * i4 * f2));
            a2.setStrokeWidth(an.O(2.33f));
            vj9 vj9Var2 = profileStoriesView3.H;
            vj9Var2.r = a2;
            f = i2;
            j = j2;
            vj9Var2.f((int) rectF7.left, (int) rectF7.top, (int) rectF7.right, (int) rectF7.bottom);
            profileStoriesView3.H.e(true, Utilities.i(f13, 1.0f, 0.0f));
            if (n79Var2.U) {
                profileStoriesView3.H.a(canvas3);
            }
            a2.setAlpha(alpha);
            profileStoriesView3.I = true;
            boolean z2 = profileStoriesView3.J;
            boolean z3 = profileStoriesView3.H.f >= 0.98f;
            profileStoriesView3.J = z3;
            if (z2 != z3) {
                goVar3.f(true, profileStoriesView3.s);
                goVar2.f(true, profileStoriesView3.r);
                AnimatorSet animatorSet = new AnimatorSet();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 1.05f);
                ofFloat.setDuration(100L);
                ofFloat.setInterpolator(d93.g);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(1.05f, 1.0f);
                ofFloat2.setDuration(250L);
                ofFloat2.setInterpolator(new OvershootInterpolator());
                d79 d79Var = new d79(profileStoriesView3, (byte) 5);
                ofFloat.addUpdateListener(d79Var);
                ofFloat2.addUpdateListener(d79Var);
                animatorSet.playSequentially(ofFloat, ofFloat2);
                animatorSet.addListener(new e59((Object) profileStoriesView3, (byte) 4));
                animatorSet.start();
            }
            paint = a2;
        } else {
            f = i2;
            f2 = V12;
            bqbVar = bqbVar4;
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
            float f20 = goVar3.f(false, profileStoriesView3.s);
            float f21 = goVar2.f(false, profileStoriesView3.r);
            if (P) {
                rectF7.set(rectF6);
                rectF7.inset(-an.O(3.775f), -an.O(3.775f));
                if (dqb.d == null) {
                    dd5 dd5Var = new dd5();
                    dqb.d = dd5Var;
                    dd5Var.a = true;
                    dd5Var.b = true;
                    dd5Var.c.setStrokeWidth(an.O(2.0f));
                    dqb.d.c.setStyle(Paint.Style.STROKE);
                    dqb.d.c.setStrokeCap(Paint.Cap.ROUND);
                }
                int v0 = ord.v0(null, ord.gk, false);
                int v02 = ord.v0(null, ord.k7, false);
                dqb.d.d(gr2.f(0.25f, v0, v02), v02, 0, 0);
                dqb.d.b(rectF7.left, rectF7.top, rectF7.right, rectF7.bottom);
                Paint paint10 = dqb.d.c;
                paint10.setStrokeWidth(an.M(2.0f));
                paint10.setAlpha((int) (f5 * 255.0f));
                if (yg2.b0(mfe.w0, j)) {
                    float height = rectF7.height() * 0.32f;
                    canvas3.drawRoundRect(rectF7, height, height, paint10);
                } else {
                    canvas3.drawCircle(rectF7.centerX(), rectF7.centerY(), rectF7.width() / 2.0f, paint10);
                }
            } else if ((profileStoriesView3.w != null || profileStoriesView3.N > 0) && f5 > 0.0f) {
                rectF7.set(rectF6);
                rectF7.inset(-an.O(3.775f), -an.O(3.775f));
                rectF8.set(rectF6);
                rectF8.inset(-an.O(3.41f), -an.O(3.41f));
                float f22 = f;
                an.Z1(f22, rectF7, rectF8, rectF8);
                RectF rectF9 = rectF8;
                Paint paint11 = paint;
                float V14 = an.V1(0.0f, (float) ((an.O(4.23f) / (rectF6.width() * 3.141592653589793d)) * 360.0d), Utilities.i(f20 - 1.0f, 1.0f, 0.0f) * f5);
                int min = Math.min(profileStoriesView3.s, 50);
                float min2 = Math.min(f20, 50.0f);
                int i6 = min > 20 ? 3 : 5;
                if (min <= 1) {
                    i6 = 0;
                }
                float V15 = an.V1(i6 << 1, V14, f22);
                float max = (360.0f - (Math.max(0.0f, min2) * V15)) / Math.max(1.0f, min2);
                paint8.setColor(gr2.f(profileStoriesView3.S, 1526726655, 973078528));
                paint8.getAlpha();
                float f23 = (-90.0f) - (V15 / 2.0f);
                boolean z4 = false;
                int i7 = 0;
                while (true) {
                    n79Var = n79Var2;
                    if (i7 >= min) {
                        break;
                    }
                    if (i7 < arrayList2.size() && ((vc9) arrayList2.get(i7)).l) {
                        z4 = true;
                    }
                    i7++;
                    n79Var2 = n79Var;
                }
                if (z4) {
                    RectF rectF10 = an.P;
                    rectF10.set(rectF9);
                    rectF10.inset(-an.M(12.0f), -an.M(12.0f));
                    canvas3.saveLayerAlpha(rectF10, e38.d4, 31);
                    float x = xr1.x(profileStoriesView3.d0, 1.0f, 2.5f, 1.0f);
                    if (x != 1.0f) {
                        canvas3.save();
                        canvas3.scale(x, x, rectF7.centerX(), rectF7.centerY());
                    }
                    int alpha2 = paint9.getAlpha();
                    paint9.setAlpha((int) (alpha2 * f5));
                    rectF10.set(rectF9);
                    rectF10.inset(-an.M(3.0f), -an.M(3.0f));
                    paint9.setStrokeWidth(an.O(2.5f));
                    profileStoriesView3.b(0.0f, 360.0f, canvas3, paint9, rectF9);
                    paint9.setAlpha(alpha2);
                    if (x != 1.0f) {
                        canvas3.restore();
                    }
                    paint3 = paint8;
                    rectF = rectF7;
                    rectF2 = rectF9;
                    bqbVar2 = bqbVar;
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
                            bqbVar3 = bqbVar;
                            f12 = max;
                            rectF4 = rectF7;
                            paint5 = paint14;
                            f10 = min2;
                            paint6 = paint15;
                        } else {
                            float x2 = i8 == 0 ? xr1.x(profileStoriesView4.d0, 1.0f, 2.5f, 1.0f) : 1.0f;
                            if (x2 != 1.0f) {
                                canvas4.save();
                                canvas4.scale(x2, x2, rectF7.centerX(), rectF7.centerY());
                            }
                            if (i8 < arrayList2.size()) {
                                arrayList5 = arrayList2;
                                if (((vc9) arrayList5.get(i8)).l) {
                                    z = true;
                                    if (i9 >= 1.0f) {
                                        bqb bqbVar5 = bqbVar;
                                        if (z) {
                                            a = paint11;
                                            paint7 = paint14;
                                        } else {
                                            a = bqbVar5.a(rectF7);
                                            paint7 = a;
                                        }
                                        f8 = V15;
                                        int alpha3 = paint7.getAlpha();
                                        arrayList6 = arrayList5;
                                        Paint paint16 = paint7;
                                        paint16.setAlpha((int) kl4.h(1.0f, i9, alpha3, f5));
                                        paint16.setStrokeWidth(an.O(z ? 3.0f : 2.33f));
                                        f11 = i9;
                                        rectF3 = rectF7;
                                        paint5 = paint14;
                                        f10 = min2;
                                        paint6 = paint15;
                                        f9 = f25;
                                        i = min;
                                        bqbVar3 = bqbVar5;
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
                                        bqbVar3 = bqbVar;
                                        paint6 = paint15;
                                        f11 = i9;
                                    }
                                    if (f11 <= 0.0f) {
                                        Paint paint17 = z ? paint5 : paint6;
                                        int alpha4 = paint17.getAlpha();
                                        paint17.setAlpha((int) (alpha4 * f11 * f5));
                                        paint17.setStrokeWidth(an.O(z ? 3.0f : 1.5f));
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
                        bqbVar = bqbVar3;
                        min = i;
                    }
                    paint3 = paint13;
                    rectF = rectF7;
                    rectF2 = rectF9;
                    bqbVar2 = bqbVar;
                    arrayList3 = arrayList2;
                    paint2 = paint12;
                    profileStoriesView3 = profileStoriesView4;
                    canvas3 = canvas4;
                    paint = paint11;
                }
                if (z4) {
                    dqb.k(f5, profileStoriesView3.M, canvas3, rectF2, n79Var.getImageReceiver().U0);
                    canvas3.restore();
                }
            }
            rectF = rectF7;
            bqbVar2 = bqbVar;
            arrayList3 = arrayList2;
            paint2 = paint9;
            rectF2 = rectF8;
            paint3 = paint8;
            paint = paint;
        } else {
            rectF = rectF7;
            bqbVar2 = bqbVar;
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
                float f27 = ((vc9) arrayList4.get(i11)).j;
                an.M(14.0f);
                i11++;
            }
            float f28 = f16;
            int i12 = 0;
            float f29 = 0.0f;
            while (i12 < arrayList4.size()) {
                vc9 vc9Var4 = (vc9) arrayList4.get(i12);
                float f30 = vc9Var4.j;
                RectF rectF11 = vc9Var4.n;
                int i13 = i12;
                float f31 = vc9Var4.k;
                float M = (an.M(28.0f) / 2.0f) * f30;
                float f32 = profileStoriesView3.j0 + M + f29;
                float M2 = f29 + (an.M(18.0f) * f30);
                float f33 = f32 + M;
                float max2 = Math.max(f28, f33);
                rectF.set(f32 - M, V13 - M, f33, V13 + M);
                float f34 = profileStoriesView3.R;
                float V16 = an.V1(rectF6.centerX(), rectF.centerX(), f34);
                float V17 = an.V1(rectF6.centerY(), rectF.centerY(), f34);
                float V18 = an.V1(Math.min(rectF6.width(), rectF6.height()), Math.min(rectF.width(), rectF.height()), f34) / 2.0f;
                rectF2.set(V16 - V18, V17 - V18, V16 + V18, V17 + V18);
                vc9Var4.m.set(rectF2);
                rectF11.set(rectF2);
                float f35 = (-an.V1(an.O(2.66f), an.V1(an.O(1.33f), an.O(2.33f), profileStoriesView3.R), profileStoriesView3.R * f31)) * f30;
                rectF11.inset(f35, f35);
                i12 = i13 + 1;
                f28 = max2;
                f29 = M2;
            }
            f6 = 18.0f;
            paint3.setColor(gr2.f(profileStoriesView3.R, 1526726655, -2135178036));
            paint3.getAlpha();
            Paint a3 = bqbVar2.a(rectF);
            a3.setStrokeWidth(an.V1(an.O(2.33f), an.O(1.5f), profileStoriesView3.R));
            paint3.setStrokeWidth(an.V1(an.O(1.125f), an.O(1.5f), profileStoriesView3.R));
            paint2.setStrokeWidth(an.V1(an.O(1.125f), an.O(1.5f), profileStoriesView3.R));
            int i14 = 0;
            while (i14 < arrayList4.size()) {
                vc9 vc9Var5 = (vc9) arrayList4.get(i14);
                int i15 = i14 - 2;
                vc9 vc9Var6 = i15 >= 0 ? (vc9) arrayList4.get(i15) : null;
                int i16 = i14 - 1;
                vc9 d = d(vc9Var6, i16 >= 0 ? (vc9) arrayList4.get(i16) : null, vc9Var5);
                int i17 = i14 + 1;
                int i18 = i14 + 2;
                vc9 d2 = d(i17 < arrayList4.size() ? (vc9) arrayList4.get(i17) : null, i18 < arrayList4.size() ? (vc9) arrayList4.get(i18) : null, vc9Var5);
                if (d != null) {
                    RectF rectF12 = d.n;
                    float centerX = rectF12.centerX();
                    RectF rectF13 = vc9Var5.n;
                    RectF rectF14 = vc9Var5.n;
                    if (Math.abs(centerX - rectF13.centerX()) < Math.abs((rectF14.width() / 2.0f) - (rectF12.width() / 2.0f)) || Math.abs(rectF12.centerX() - rectF14.centerX()) > (rectF14.width() / 2.0f) + (rectF12.width() / 2.0f)) {
                        vc9Var = null;
                        if (d2 != null) {
                            RectF rectF15 = d2.n;
                            float centerX2 = rectF15.centerX();
                            RectF rectF16 = vc9Var5.n;
                            RectF rectF17 = vc9Var5.n;
                            if (Math.abs(centerX2 - rectF16.centerX()) < Math.abs((rectF17.width() / 2.0f) - (rectF15.width() / 2.0f)) || Math.abs(rectF15.centerX() - rectF17.centerX()) > (rectF17.width() / 2.0f) + (rectF15.width() / 2.0f)) {
                                vc9Var2 = null;
                                if (vc9Var5.k < 1.0f) {
                                    int alpha5 = a3.getAlpha();
                                    a3.setAlpha((int) ((1.0f - f5) * (1.0f - vc9Var5.k) * alpha5 * vc9Var5.j));
                                    profileStoriesView3.c(canvas, vc9Var, vc9Var5, vc9Var2, a3);
                                    paint4 = a3;
                                    paint4.setAlpha(alpha5);
                                } else {
                                    paint4 = a3;
                                }
                                if (vc9Var5.k > 0.0f) {
                                    Paint paint18 = vc9Var5.l ? paint2 : paint3;
                                    int alpha6 = paint18.getAlpha();
                                    paint18.setAlpha((int) ((1.0f - f5) * alpha6 * vc9Var5.j * vc9Var5.k));
                                    profileStoriesView3 = this;
                                    profileStoriesView3.c(canvas, vc9Var, vc9Var5, vc9Var2, paint18);
                                    paint18.setAlpha(alpha6);
                                } else {
                                    profileStoriesView3 = this;
                                }
                                i14 = i17;
                                a3 = paint4;
                            }
                        }
                        vc9Var2 = d2;
                        if (vc9Var5.k < 1.0f) {
                        }
                        if (vc9Var5.k > 0.0f) {
                        }
                        i14 = i17;
                        a3 = paint4;
                    }
                }
                vc9Var = d;
                if (d2 != null) {
                }
                vc9Var2 = d2;
                if (vc9Var5.k < 1.0f) {
                }
                if (vc9Var5.k > 0.0f) {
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
                vc9 vc9Var7 = (vc9) arrayList4.get(size);
                ImageReceiver imageReceiver = vc9Var7.b;
                ImageReceiver imageReceiver2 = vc9Var7.b;
                if (imageReceiver.U0) {
                    int saveCount = canvas3.getSaveCount();
                    int i19 = size - 1;
                    int i20 = size - 2;
                    profileStoriesView.a(canvas3, vc9Var7, d(i19 >= 0 ? (vc9) arrayList4.get(i19) : null, i20 >= 0 ? (vc9) arrayList4.get(i20) : null, vc9Var7));
                    imageReceiver2.j0(vc9Var7.m);
                    imageReceiver2.g(canvas3);
                    canvas3.restoreToCount(saveCount);
                }
            }
            canvas3.restore();
            paint = paint19;
            f7 = f36;
        }
        if (paint != null) {
            paint.setStrokeWidth(an.O(2.3f));
        }
        canvas3.restore();
        float max3 = Math.max(0.0f, (profileStoriesView.R - 0.5f) * 2.0f);
        if (max3 > 0.0f) {
            float V19 = an.V1(rectF6.right + an.M(16.0f), f7 + an.M(12.0f), profileStoriesView.R);
            float V110 = an.V1(profileStoriesView.getWidth(), f3, profileStoriesView.R);
            float V111 = an.V1(rectF6.centerY(), profileStoriesView.l0, profileStoriesView.R);
            hp hpVar = profileStoriesView.n;
            hpVar.setBounds((int) V19, (int) (V111 - an.M(f6)), (int) V110, (int) (V111 + an.M(f6)));
            hpVar.C = (int) (max3 * f4);
            hpVar.draw(canvas3);
        }
    }

    public final void f(boolean z, boolean z2) {
        ArrayList<TL_stories.StoryItem> arrayList;
        int i;
        int i2;
        ArrayList arrayList2;
        npb npbVar;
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
        long e = mfe.h(i7).e();
        long j = this.d;
        int i8 = 0;
        boolean z4 = j == e;
        int currentTime = ConnectionsManager.getInstance(i7).getCurrentTime();
        TL_stories.PeerStories y = kq7.w1(i7).S1().y(j);
        TL_stories.PeerStories x = kq7.w1(i7).S1().x(j);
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
            npbVar = this.Q;
            i3 = -1;
            if (i21 >= size) {
                break;
            }
            vc9 vc9Var = (vc9) arrayList2.get(i21);
            int i22 = 0;
            while (true) {
                if (i22 >= arrayList3.size()) {
                    i22 = -1;
                    storyItem = null;
                    break;
                } else {
                    storyItem = (TL_stories.StoryItem) arrayList3.get(i22);
                    if (storyItem.id == vc9Var.a) {
                        break;
                    } else {
                        i22++;
                    }
                }
            }
            if (i22 == -1) {
                vc9Var.e = 0.0f;
            } else {
                vc9Var.c = i22;
                vc9Var.d = (z6 || !(peerStories == null || storyItem == null || storyItem.id > npbVar.w(j))) ? z5 : false;
            }
            if (!z) {
                boolean z9 = z5;
                vc9Var.f.g(vc9Var.d, z9);
                vc9Var.g.f(z9, vc9Var.c);
                vc9Var.h.f(z9, vc9Var.e);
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
                } else if (((vc9) arrayList2.get(i24)).a == storyItem5.id) {
                    break;
                } else {
                    i24++;
                }
            }
            if (i24 == i3) {
                storyItem5.dialogId = j;
                vc9 vc9Var2 = new vc9(this, storyItem5);
                vc9Var2.c = i23;
                vc9Var2.e = 1.0f;
                go goVar = vc9Var2.h;
                goVar.f(true, 0.0f);
                boolean z10 = z6 || (peerStories != null && storyItem5.id <= peerStories.max_read_id);
                vc9Var2.d = z10;
                if (!z) {
                    vc9Var2.f.g(z10, true);
                    vc9Var2.g.f(true, vc9Var2.c);
                    goVar.f(true, vc9Var2.e);
                }
                arrayList2.add(vc9Var2);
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
            vc9 vc9Var3 = (vc9) arrayList2.get(i25);
            if (vc9Var3.e > 0.0f) {
                this.w = vc9Var3;
                break;
            }
            i25++;
        }
        ArrayList E = npbVar.E(j);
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
            ofFloat.addUpdateListener(new em(this, zArr, (byte) 24));
            this.e0.addListener(new ah8(this, zArr, (byte) 6));
            w50.p(3.0f, this.e0);
            this.e0.setDuration(400L);
            this.e0.setStartDelay(120L);
            this.e0.start();
        }
        this.s = i26;
        if (i26 > 0) {
            z3 = false;
            str = qo6.G(i26, "Stories", new Object[0]);
        } else {
            z3 = false;
            str = "";
        }
        if (z && !qo6.a0) {
            z3 = true;
        }
        this.n.t(str, z3, true);
        bqb bqbVar = this.P;
        if (j >= 0) {
            TLRPC.User b2 = kq7.w1(i7).b2(Long.valueOf(j));
            if (b2 != null) {
                TLRPC.EmojiStatus emojiStatus = b2.emoji_status;
                if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                    bqbVar.c(aq7.a(emojiStatus), z);
                }
            }
            bqbVar.getClass();
            int i27 = (b2 == null || (peerColor2 = b2.profile_color) == null) ? -1 : peerColor2.color;
            bq7 bq7Var = kq7.w1(bqbVar.a).L3;
            bqbVar.c(bq7Var == null ? null : bq7Var.d(i27), z);
        } else {
            TLRPC.Chat O0 = kq7.w1(i7).O0(Long.valueOf(-j));
            if (O0 != null) {
                TLRPC.EmojiStatus emojiStatus2 = O0.emoji_status;
                if (emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible) {
                    bqbVar.c(aq7.a(emojiStatus2), z);
                }
            }
            bqbVar.getClass();
            int i28 = (O0 == null || (peerColor = O0.profile_color) == null) ? -1 : peerColor.color;
            bq7 bq7Var2 = kq7.w1(bqbVar.a).L3;
            bqbVar.c(bq7Var2 == null ? null : bq7Var2.d(i28), z);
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
                e38.f(this.c).b(this, e38.E5);
                return;
            } else {
                ((vc9) arrayList.get(i)).b.H();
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
                e38.f(this.c).n(this, e38.E5);
                return;
            } else {
                ((vc9) arrayList.get(i)).b.J();
                i++;
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean contains = this.R < 0.9f ? this.U.contains(motionEvent.getX(), motionEvent.getY()) : motionEvent.getX() >= this.j0 && motionEvent.getX() <= this.k0 && Math.abs(motionEvent.getY() - this.l0) < ((float) an.M(32.0f));
        uc9 uc9Var = this.s0;
        if (contains && motionEvent.getAction() == 0) {
            this.t0 = System.currentTimeMillis();
            this.u0 = motionEvent.getX();
            this.v0 = motionEvent.getY();
            an.r(uc9Var);
            an.i3(uc9Var, ViewConfiguration.getLongPressTimeout());
            return true;
        }
        if (motionEvent.getAction() == 1) {
            an.r(uc9Var);
            if (contains && System.currentTimeMillis() - this.t0 <= ViewConfiguration.getTapTimeout() && w0h.a(this.u0, this.v0, motionEvent.getX(), motionEvent.getY()) <= an.M(12.0f)) {
                npb npbVar = this.Q;
                long j = this.d;
                if (npbVar.L(j) || npbVar.J(j) || !this.x.isEmpty()) {
                    e(this.r0);
                    return true;
                }
            }
        } else if (motionEvent.getAction() == 3) {
            this.t0 = -1L;
            an.r(uc9Var);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setActionBarActionMode(float f) {
        if (ord.I.o()) {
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

    public void e(c89 c89Var) {
    }
}
