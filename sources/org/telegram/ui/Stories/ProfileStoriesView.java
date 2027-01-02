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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public class ProfileStoriesView extends View implements fq7 {
    public static final /* synthetic */ int w0 = 0;
    public r39 H;
    public boolean I;
    public boolean J;
    public float K;
    public float L;
    public float M;
    public int N;
    public n3b O;
    public final b4b P;
    public final o3b Q;
    public float R;
    public float S;
    public final RectF T;
    public final RectF U;
    public final RectF V;
    private final Path W;
    public final Paint a;
    public final un a0;
    public final Paint b;
    public final un b0;
    public final int c;
    public final un c0;
    public final long d;
    public float d0;
    public final boolean e;
    public ValueAnimator e0;
    public final ks5 f;
    private final Path f0;
    public final Matrix g0;
    public final js8 h;
    public final PathMeasure h0;
    private final Path i0;
    public float j0;
    public float k0;
    public float l0;
    public float m0;
    public final wo n;
    public float n0;
    public boolean o0;
    public final un p0;
    public final un q0;
    public int r;
    public final mq6 r0;
    public int s;
    public final bx8 s0;
    public long t0;
    public float u0;
    public float v0;
    public cx8 w;
    public final ArrayList x;
    public boolean y;

    public ProfileStoriesView(Context context, int i, long j, boolean z, ks5 ks5Var, js8 js8Var, ave aveVar) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        Paint paint3 = new Paint(1);
        wo woVar = new wo(false, true, true);
        this.n = woVar;
        Paint paint4 = new Paint(1);
        this.x = new ArrayList();
        Paint paint5 = new Paint(1);
        this.K = 1.0f;
        this.L = 1.0f;
        this.P = new b4b(this);
        this.T = new RectF();
        this.U = new RectF();
        this.V = new RectF();
        this.W = new Path();
        q33 q33Var = q33.h;
        this.a0 = new un(this, 0L, 480L, q33Var);
        this.b0 = new un(this, 0L, 240L, q33Var);
        this.c0 = new un(this, 0L, 150L, q33.f);
        this.d0 = 1.0f;
        this.f0 = new Path();
        this.g0 = new Matrix();
        this.h0 = new PathMeasure();
        this.i0 = new Path();
        this.p0 = new un(this, 0L, 350L, q33Var);
        this.q0 = new un(this, 0L, 350L, q33Var);
        ls8 ls8Var = (ls8) this;
        this.r0 = new mq6((Object) ls8Var, (byte) 13);
        this.s0 = new bx8(ls8Var, (byte) 0);
        this.c = i;
        this.d = j;
        this.e = z;
        this.f = ks5Var;
        this.h = js8Var;
        js8Var.getImageReceiver().L1 = new bx8(ls8Var, (byte) 1);
        this.Q = rd7.w1(i).S1();
        paint.setColor(1526726655);
        paint.getAlpha();
        paint.setStrokeWidth(pm.O(1.5f));
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        paint2.setColor(eve.u0(eve.Wk, aveVar));
        paint2.setStrokeWidth(pm.O(1.5f));
        paint2.setStyle(style);
        paint2.setStrokeCap(cap);
        paint3.setColor(eve.u0(eve.X5, aveVar));
        woVar.w(pm.M(18.0f));
        woVar.n(0.4f, 320L, q33Var);
        woVar.x(pm.o());
        woVar.u(-1);
        woVar.q(true);
        woVar.setCallback(this);
        paint4.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        paint5.setStrokeWidth(pm.O(2.33f));
        paint5.setStyle(style);
        f(false, false);
    }

    public static cx8 d(cx8 cx8Var, cx8 cx8Var2, cx8 cx8Var3) {
        if (cx8Var3 == null) {
            return null;
        }
        RectF rectF = cx8Var3.n;
        if (cx8Var == null) {
            if (cx8Var2 != null) {
                return cx8Var2;
            }
            return null;
        }
        RectF rectF2 = cx8Var.n;
        if (cx8Var2 != null) {
            RectF rectF3 = cx8Var2.n;
            if (Math.min(Math.abs(rectF2.left - rectF.right), Math.abs(rectF2.right - rectF.left)) <= Math.min(Math.abs(rectF3.left - rectF.right), Math.abs(rectF3.right - rectF.left))) {
                return cx8Var2;
            }
        }
        return cx8Var;
    }

    private float getExpandRight() {
        return this.m0 - (this.p0.e(this.o0) * pm.M(71.0f));
    }

    public final void a(Canvas canvas, cx8 cx8Var, cx8 cx8Var2) {
        if (cx8Var2 == null) {
            return;
        }
        RectF rectF = cx8Var2.m;
        RectF rectF2 = pm.P;
        rectF2.set(rectF);
        float f = -(pm.O(1.66f) * cx8Var2.j);
        rectF2.inset(f, f);
        float centerX = rectF.centerX();
        float width = rectF.width() / 2.0f;
        RectF rectF3 = cx8Var.m;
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
        if (!lc2.b0(yhf.w0, this.d)) {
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

    public final void c(Canvas canvas, cx8 cx8Var, cx8 cx8Var2, cx8 cx8Var3, Paint paint) {
        cx8 cx8Var4 = cx8Var;
        RectF rectF = cx8Var2.n;
        if (cx8Var4 != null) {
            RectF rectF2 = cx8Var4.n;
            if (cx8Var3 != null) {
                RectF rectF3 = cx8Var3.n;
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
            if (cx8Var3 == null) {
                b(0.0f, 360.0f, canvas, paint, rectF);
                return;
            }
            cx8Var4 = cx8Var3;
        }
        RectF rectF4 = cx8Var4.n;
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

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.E5) {
            f(true, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0807  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0859  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0880  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x08a7  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0877  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        ArrayList arrayList;
        float f;
        float f2;
        long j;
        b4b b4bVar;
        float f3;
        float f4;
        ArrayList arrayList2;
        Paint paint;
        Paint paint2;
        RectF rectF;
        Paint paint3;
        RectF rectF2;
        RectF rectF3;
        b4b b4bVar2;
        ArrayList arrayList3;
        float f5;
        cx8 cx8Var;
        float f6;
        float f7;
        ProfileStoriesView profileStoriesView;
        float f8;
        cx8 cx8Var2;
        cx8 cx8Var3;
        Paint paint4;
        ProfileStoriesView profileStoriesView2;
        Paint paint5;
        RectF rectF4;
        b4b b4bVar3;
        float f9;
        float f10;
        int i;
        Paint paint6;
        int i2;
        ProfileStoriesView profileStoriesView3;
        RectF rectF5;
        RectF rectF6;
        Paint a;
        ArrayList arrayList4;
        js8 js8Var;
        float f11;
        n3b n3bVar;
        ProfileStoriesView profileStoriesView4 = this;
        Canvas canvas2 = canvas;
        float f12 = profileStoriesView4.q0.f(false, profileStoriesView4.k0);
        ks5 ks5Var = profileStoriesView4.f;
        float i3 = Utilities.i((ks5Var.getScaleX() - 1.0f) / 0.4f, 1.0f, 0.0f);
        float V1 = pm.V1(pm.O(4.0f), pm.O(3.5f), i3) * profileStoriesView4.L;
        float scaleX = (ks5Var.getScaleX() * V1) + ks5Var.getX();
        float scaleY = (ks5Var.getScaleY() * V1) + ks5Var.getY();
        float f13 = 2.0f;
        float f14 = V1 * 2.0f;
        float scaleX2 = ks5Var.getScaleX() * (ks5Var.getWidth() - f14);
        float scaleY2 = (ks5Var.getScaleY() * (ks5Var.getHeight() - f14)) + scaleY;
        RectF rectF7 = profileStoriesView4.T;
        rectF7.set(scaleX, scaleY, scaleX2 + scaleX, scaleY2);
        float f15 = profileStoriesView4.j0;
        int i4 = 0;
        while (true) {
            arrayList = profileStoriesView4.x;
            byte b = 20;
            if (i4 >= arrayList.size()) {
                f = f13;
                break;
            }
            cx8 cx8Var4 = (cx8) arrayList.get(i4);
            f = f13;
            float f16 = cx8Var4.h.f(false, cx8Var4.e);
            cx8Var4.j = f16;
            if (f16 > 0.0f || cx8Var4.e > 0.0f) {
                cx8Var4.i = cx8Var4.g.f(false, cx8Var4.c);
                cx8Var4.k = cx8Var4.f.e(cx8Var4.d);
                if (i4 > 0 && ((cx8) arrayList.get(i4 - 1)).i > cx8Var4.i) {
                    Collections.sort(arrayList, new pe7(b));
                    break;
                }
            } else {
                cx8Var4.b.J();
                arrayList.remove(i4);
                i4--;
            }
            i4++;
            f13 = f;
        }
        float i5 = Utilities.i(1.0f - (profileStoriesView4.R / 0.2f), 1.0f, 0.0f);
        o3b o3bVar = profileStoriesView4.Q;
        long j2 = profileStoriesView4.d;
        boolean P = o3bVar.P(j2);
        boolean L = o3bVar.L(j2);
        un unVar = profileStoriesView4.c0;
        if (!L && (n3bVar = profileStoriesView4.O) != null && n3bVar.w) {
            profileStoriesView4.I = false;
            profileStoriesView4.J = false;
            unVar.getClass();
            unVar.f(true, 0.0f);
        }
        float V12 = pm.V1(0.0f, unVar.e((L && !P) || (profileStoriesView4.I && !profileStoriesView4.J)), profileStoriesView4.M);
        canvas2.save();
        float f17 = profileStoriesView4.K;
        canvas2.scale(f17, f17, rectF7.centerX(), rectF7.centerY());
        float V13 = pm.V1(rectF7.centerY(), profileStoriesView4.n0, profileStoriesView4.R);
        profileStoriesView4.O = null;
        un unVar2 = profileStoriesView4.b0;
        un unVar3 = profileStoriesView4.a0;
        js8 js8Var2 = profileStoriesView4.h;
        b4b b4bVar4 = profileStoriesView4.P;
        RectF rectF8 = profileStoriesView4.U;
        if (V12 > 0.0f) {
            rectF8.set(rectF7);
            f4 = f15;
            rectF8.inset(-pm.O(3.775f), -pm.O(3.775f));
            paint = b4bVar4.a(rectF8);
            if (profileStoriesView4.H == null) {
                r39 r39Var = new r39(profileStoriesView4);
                profileStoriesView4.H = r39Var;
                b4bVar = b4bVar4;
                f3 = f12;
                arrayList2 = arrayList;
                r39Var.d(null, true, false);
                profileStoriesView4.H.s = lc2.b0(yhf.w0, j2);
            } else {
                b4bVar = b4bVar4;
                f3 = f12;
                arrayList2 = arrayList;
            }
            if (!o3bVar.L(j2) || o3bVar.P(j2)) {
                f11 = 1.0f;
            } else {
                ArrayList E = o3bVar.E(j2);
                if (E != null) {
                    if (E.size() > 0) {
                        profileStoriesView4.O = (n3b) E.get(0);
                    }
                    float f18 = 0.0f;
                    for (int i6 = 0; i6 < E.size(); i6++) {
                        f18 += ((n3b) E.get(i6)).h;
                    }
                    f11 = f18 / E.size();
                } else {
                    f11 = 0.0f;
                }
            }
            profileStoriesView4.H.q = 0;
            int alpha = paint.getAlpha();
            paint.setAlpha((int) (alpha * i5 * V12));
            paint.setStrokeWidth(pm.O(2.33f));
            r39 r39Var2 = profileStoriesView4.H;
            r39Var2.r = paint;
            f2 = i3;
            j = j2;
            r39Var2.f((int) rectF8.left, (int) rectF8.top, (int) rectF8.right, (int) rectF8.bottom);
            profileStoriesView4.H.e(true, Utilities.i(f11, 1.0f, 0.0f));
            if (js8Var2.U) {
                profileStoriesView4.H.a(canvas2);
            }
            paint.setAlpha(alpha);
            profileStoriesView4.I = true;
            boolean z = profileStoriesView4.J;
            boolean z2 = profileStoriesView4.H.f >= 0.98f;
            profileStoriesView4.J = z2;
            if (z != z2) {
                unVar3.f(true, profileStoriesView4.s);
                unVar2.f(true, profileStoriesView4.r);
                AnimatorSet animatorSet = new AnimatorSet();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 1.05f);
                ofFloat.setDuration(100L);
                ofFloat.setInterpolator(q33.g);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(1.05f, 1.0f);
                ofFloat2.setDuration(250L);
                ofFloat2.setInterpolator(new OvershootInterpolator());
                ds8 ds8Var = new ds8(profileStoriesView4, (byte) 5);
                ofFloat.addUpdateListener(ds8Var);
                ofFloat2.addUpdateListener(ds8Var);
                animatorSet.playSequentially(ofFloat, ofFloat2);
                animatorSet.addListener(new yp8((Object) profileStoriesView4, (byte) 5));
                animatorSet.start();
            }
        } else {
            f2 = i3;
            j = j2;
            b4bVar = b4bVar4;
            f3 = f12;
            f4 = f15;
            arrayList2 = arrayList;
            profileStoriesView4.I = false;
            paint = null;
        }
        Paint paint7 = profileStoriesView4.a;
        Paint paint8 = profileStoriesView4.b;
        RectF rectF9 = profileStoriesView4.V;
        if (V12 < 1.0f) {
            f5 = 255.0f;
            f7 = (1.0f - V12) * Utilities.i(1.0f - (profileStoriesView4.R / 0.2f), 1.0f, 0.0f);
            float f19 = unVar3.f(false, profileStoriesView4.s);
            float f20 = unVar2.f(false, profileStoriesView4.r);
            if (P) {
                rectF8.set(rectF7);
                rectF8.inset(-pm.O(3.775f), -pm.O(3.775f));
                if (c4b.d == null) {
                    k45 k45Var = new k45();
                    c4b.d = k45Var;
                    k45Var.a = true;
                    k45Var.b = true;
                    k45Var.c.setStrokeWidth(pm.O(f));
                    c4b.d.c.setStyle(Paint.Style.STROKE);
                    c4b.d.c.setStrokeCap(Paint.Cap.ROUND);
                }
                int v0 = eve.v0(null, eve.gk, false);
                int v02 = eve.v0(null, eve.k7, false);
                c4b.d.d(im2.f(0.25f, v0, v02), v02, 0, 0);
                c4b.d.b(rectF8.left, rectF8.top, rectF8.right, rectF8.bottom);
                Paint paint9 = c4b.d.c;
                paint9.setStrokeWidth(pm.M(f));
                paint9.setAlpha((int) (f7 * 255.0f));
                paint5 = paint8;
                if (lc2.b0(yhf.w0, j)) {
                    float height = rectF8.height() * 0.32f;
                    canvas2.drawRoundRect(rectF8, height, height, paint9);
                } else {
                    canvas2.drawCircle(rectF8.centerX(), rectF8.centerY(), rectF8.width() / f, paint9);
                }
            } else {
                paint5 = paint8;
                if ((profileStoriesView4.w != null || profileStoriesView4.N > 0) && f7 > 0.0f) {
                    rectF8.set(rectF7);
                    rectF8.inset(-pm.O(3.775f), -pm.O(3.775f));
                    rectF9.set(rectF7);
                    rectF9.inset(-pm.O(3.41f), -pm.O(3.41f));
                    float f21 = f2;
                    pm.Z1(f21, rectF8, rectF9, rectF9);
                    rectF3 = rectF7;
                    Paint paint10 = paint;
                    float V14 = pm.V1(0.0f, (float) ((pm.O(4.23f) / (rectF3.width() * 3.141592653589793d)) * 360.0d), Utilities.i(f19 - 1.0f, 1.0f, 0.0f) * f7);
                    int min = Math.min(profileStoriesView4.s, 50);
                    float min2 = Math.min(f19, 50.0f);
                    int i7 = min > 20 ? 3 : 5;
                    if (min <= 1) {
                        i7 = 0;
                    }
                    float V15 = pm.V1(i7 << 1, V14, f21);
                    float max = (360.0f - (Math.max(0.0f, min2) * V15)) / Math.max(1.0f, min2);
                    paint7.setColor(im2.f(profileStoriesView4.S, 1526726655, 973078528));
                    paint7.getAlpha();
                    float f22 = (-90.0f) - (V15 / f);
                    int i8 = 0;
                    boolean z3 = false;
                    while (i8 < min) {
                        if (i8 < arrayList2.size()) {
                            arrayList4 = arrayList2;
                            js8Var = js8Var2;
                            if (((cx8) arrayList4.get(i8)).l) {
                                z3 = true;
                            }
                        } else {
                            arrayList4 = arrayList2;
                            js8Var = js8Var2;
                        }
                        i8++;
                        js8Var2 = js8Var;
                        arrayList2 = arrayList4;
                    }
                    arrayList3 = arrayList2;
                    f6 = 1.5f;
                    js8 js8Var3 = js8Var2;
                    if (z3) {
                        RectF rectF10 = pm.P;
                        rectF10.set(rectF9);
                        rectF10.inset(-pm.M(12.0f), -pm.M(12.0f));
                        canvas2.saveLayerAlpha(rectF10, jq7.d4, 31);
                        float x = op1.x(profileStoriesView4.d0, 1.0f, 2.5f, 1.0f);
                        if (x != 1.0f) {
                            canvas2.save();
                            canvas2.scale(x, x, rectF8.centerX(), rectF8.centerY());
                        }
                        int alpha2 = paint5.getAlpha();
                        paint5.setAlpha((int) (alpha2 * f7));
                        rectF10.set(rectF9);
                        rectF10.inset(-pm.M(3.0f), -pm.M(3.0f));
                        paint5.setStrokeWidth(pm.O(2.5f));
                        paint2 = paint7;
                        cx8Var = null;
                        profileStoriesView4.b(0.0f, 360.0f, canvas2, paint5, rectF9);
                        paint5.setAlpha(alpha2);
                        if (x != 1.0f) {
                            canvas2.restore();
                        }
                        paint3 = paint5;
                        profileStoriesView4 = profileStoriesView4;
                        rectF2 = rectF8;
                        paint = paint10;
                        b4bVar2 = b4bVar;
                        rectF = rectF9;
                    } else {
                        ProfileStoriesView profileStoriesView5 = profileStoriesView4;
                        Paint paint11 = paint5;
                        RectF rectF11 = rectF9;
                        cx8Var = null;
                        paint2 = paint7;
                        int i9 = 0;
                        while (i9 < min) {
                            float f23 = i9;
                            Paint paint12 = paint11;
                            float f24 = f22;
                            float i10 = 1.0f - Utilities.i(f20 - f23, 1.0f, 0.0f);
                            float i11 = 1.0f - Utilities.i((min - min2) - f23, 1.0f, 0.0f);
                            if (i11 < 0.0f) {
                                profileStoriesView3 = profileStoriesView5;
                                rectF5 = rectF8;
                                b4bVar3 = b4bVar;
                                rectF6 = rectF11;
                                f22 = f24;
                                f10 = V15;
                                i = min;
                                paint6 = paint12;
                                i2 = i9;
                            } else {
                                float x2 = i9 == 0 ? op1.x(profileStoriesView5.d0, 1.0f, 2.5f, 1.0f) : 1.0f;
                                if (x2 != 1.0f) {
                                    canvas2.save();
                                    canvas2.scale(x2, x2, rectF8.centerX(), rectF8.centerY());
                                }
                                boolean z4 = i9 < arrayList3.size() && ((cx8) arrayList3.get(i9)).l;
                                if (i10 < 1.0f) {
                                    b4b b4bVar5 = b4bVar;
                                    if (z4) {
                                        a = paint12;
                                    } else {
                                        a = b4bVar5.a(rectF8);
                                        paint10 = a;
                                    }
                                    f10 = V15;
                                    int alpha3 = a.getAlpha();
                                    a.setAlpha((int) vd4.g(1.0f, i10, alpha3, f7));
                                    a.setStrokeWidth(pm.O(z4 ? 3.0f : 2.33f));
                                    f9 = f24;
                                    i = min;
                                    paint6 = paint12;
                                    i2 = i9;
                                    Paint paint13 = a;
                                    rectF4 = rectF8;
                                    b4bVar3 = b4bVar5;
                                    b(f9, (-max) * i11, canvas2, paint13, rectF4);
                                    paint13.setAlpha(alpha3);
                                } else {
                                    rectF4 = rectF8;
                                    b4bVar3 = b4bVar;
                                    f9 = f24;
                                    f10 = V15;
                                    i = min;
                                    paint6 = paint12;
                                    i2 = i9;
                                }
                                if (i10 > 0.0f) {
                                    Paint paint14 = z4 ? paint6 : paint2;
                                    int alpha4 = paint14.getAlpha();
                                    paint14.setAlpha((int) (alpha4 * i10 * f7));
                                    paint14.setStrokeWidth(pm.O(z4 ? 3.0f : 1.5f));
                                    profileStoriesView3 = this;
                                    canvas2 = canvas;
                                    rectF5 = rectF4;
                                    rectF6 = rectF11;
                                    profileStoriesView3.b(f9, (-max) * i11, canvas2, paint14, rectF6);
                                    paint14.setAlpha(alpha4);
                                } else {
                                    profileStoriesView3 = this;
                                    canvas2 = canvas;
                                    rectF5 = rectF4;
                                    rectF6 = rectF11;
                                }
                                if (x2 != 1.0f) {
                                    canvas2.restore();
                                }
                                f22 = f9 - ((f10 * i11) + (max * i11));
                            }
                            i9 = i2 + 1;
                            profileStoriesView5 = profileStoriesView3;
                            rectF11 = rectF6;
                            paint11 = paint6;
                            V15 = f10;
                            min = i;
                            b4bVar = b4bVar3;
                            rectF8 = rectF5;
                        }
                        paint3 = paint11;
                        profileStoriesView4 = profileStoriesView5;
                        rectF2 = rectF8;
                        b4bVar2 = b4bVar;
                        rectF = rectF11;
                        paint = paint10;
                    }
                    if (z3) {
                        c4b.k(f7, profileStoriesView4.M, canvas2, rectF, js8Var3.getImageReceiver().U0);
                        canvas2.restore();
                    }
                }
            }
            paint2 = paint7;
            rectF = rectF9;
            paint3 = paint5;
            rectF2 = rectF8;
            rectF3 = rectF7;
            b4bVar2 = b4bVar;
            arrayList3 = arrayList2;
            cx8Var = null;
            f6 = 1.5f;
            paint = paint;
        } else {
            paint2 = paint7;
            rectF = rectF9;
            paint3 = paint8;
            rectF2 = rectF8;
            rectF3 = rectF7;
            b4bVar2 = b4bVar;
            arrayList3 = arrayList2;
            f5 = 255.0f;
            cx8Var = null;
            f6 = 1.5f;
            f7 = i5;
        }
        profileStoriesView4.getExpandRight();
        if (profileStoriesView4.R <= 0.0f || f7 >= 1.0f) {
            profileStoriesView = profileStoriesView4;
            f8 = 18.0f;
        } else {
            for (int i12 = 0; i12 < arrayList3.size(); i12++) {
                float f25 = ((cx8) arrayList3.get(i12)).j;
                pm.M(14.0f);
            }
            float f26 = f4;
            int i13 = 0;
            float f27 = 0.0f;
            while (i13 < arrayList3.size()) {
                cx8 cx8Var5 = (cx8) arrayList3.get(i13);
                float f28 = cx8Var5.j;
                RectF rectF12 = cx8Var5.n;
                float f29 = cx8Var5.k;
                int i14 = i13;
                float M = (pm.M(28.0f) / f) * f28;
                float f30 = profileStoriesView4.j0 + M + f27;
                float M2 = f27 + (pm.M(18.0f) * f28);
                float f31 = f30 + M;
                f26 = Math.max(f26, f31);
                rectF2.set(f30 - M, V13 - M, f31, V13 + M);
                float f32 = profileStoriesView4.R;
                float V16 = pm.V1(rectF3.centerX(), rectF2.centerX(), f32);
                float V17 = pm.V1(rectF3.centerY(), rectF2.centerY(), f32);
                float V18 = pm.V1(Math.min(rectF3.width(), rectF3.height()), Math.min(rectF2.width(), rectF2.height()), f32) / f;
                rectF.set(V16 - V18, V17 - V18, V16 + V18, V17 + V18);
                cx8Var5.m.set(rectF);
                rectF12.set(rectF);
                float f33 = (-pm.V1(pm.O(2.66f), pm.V1(pm.O(1.33f), pm.O(2.33f), profileStoriesView4.R), f29 * profileStoriesView4.R)) * f28;
                rectF12.inset(f33, f33);
                i13 = i14 + 1;
                f27 = M2;
            }
            f8 = 18.0f;
            paint2.setColor(im2.f(profileStoriesView4.R, 1526726655, -2135178036));
            paint2.getAlpha();
            Paint a2 = b4bVar2.a(rectF2);
            a2.setStrokeWidth(pm.V1(pm.O(2.33f), pm.O(f6), profileStoriesView4.R));
            paint2.setStrokeWidth(pm.V1(pm.O(1.125f), pm.O(f6), profileStoriesView4.R));
            paint3.setStrokeWidth(pm.V1(pm.O(1.125f), pm.O(f6), profileStoriesView4.R));
            int i15 = 0;
            while (i15 < arrayList3.size()) {
                cx8 cx8Var6 = (cx8) arrayList3.get(i15);
                int i16 = i15 - 2;
                cx8 cx8Var7 = i16 >= 0 ? (cx8) arrayList3.get(i16) : cx8Var;
                int i17 = i15 - 1;
                cx8 d = d(cx8Var7, i17 >= 0 ? (cx8) arrayList3.get(i17) : cx8Var, cx8Var6);
                int i18 = i15 + 1;
                int i19 = i15 + 2;
                cx8 d2 = d(i18 < arrayList3.size() ? (cx8) arrayList3.get(i18) : cx8Var, i19 < arrayList3.size() ? (cx8) arrayList3.get(i19) : cx8Var, cx8Var6);
                if (d != null) {
                    RectF rectF13 = d.n;
                    float centerX = rectF13.centerX();
                    RectF rectF14 = cx8Var6.n;
                    RectF rectF15 = cx8Var6.n;
                    if (Math.abs(centerX - rectF14.centerX()) < Math.abs((rectF15.width() / f) - (rectF13.width() / f)) || Math.abs(rectF13.centerX() - rectF15.centerX()) > (rectF15.width() / f) + (rectF13.width() / f)) {
                        cx8Var2 = cx8Var;
                        if (d2 != null) {
                            RectF rectF16 = d2.n;
                            float centerX2 = rectF16.centerX();
                            RectF rectF17 = cx8Var6.n;
                            RectF rectF18 = cx8Var6.n;
                            if (Math.abs(centerX2 - rectF17.centerX()) < Math.abs((rectF18.width() / f) - (rectF16.width() / f)) || Math.abs(rectF16.centerX() - rectF18.centerX()) > (rectF18.width() / f) + (rectF16.width() / f)) {
                                cx8Var3 = cx8Var;
                                if (cx8Var6.k < 1.0f) {
                                    int alpha5 = a2.getAlpha();
                                    a2.setAlpha((int) ((1.0f - f7) * (1.0f - cx8Var6.k) * alpha5 * cx8Var6.j));
                                    profileStoriesView4.c(canvas, cx8Var2, cx8Var6, cx8Var3, a2);
                                    paint4 = a2;
                                    paint4.setAlpha(alpha5);
                                } else {
                                    paint4 = a2;
                                }
                                if (cx8Var6.k > 0.0f) {
                                    Paint paint15 = cx8Var6.l ? paint3 : paint2;
                                    int alpha6 = paint15.getAlpha();
                                    paint15.setAlpha((int) ((1.0f - f7) * alpha6 * cx8Var6.j * cx8Var6.k));
                                    c(canvas, cx8Var2, cx8Var6, cx8Var3, paint15);
                                    profileStoriesView2 = this;
                                    paint15.setAlpha(alpha6);
                                } else {
                                    profileStoriesView2 = this;
                                }
                                a2 = paint4;
                                i15 = i18;
                                profileStoriesView4 = profileStoriesView2;
                            }
                        }
                        cx8Var3 = d2;
                        if (cx8Var6.k < 1.0f) {
                        }
                        if (cx8Var6.k > 0.0f) {
                        }
                        a2 = paint4;
                        i15 = i18;
                        profileStoriesView4 = profileStoriesView2;
                    }
                }
                cx8Var2 = d;
                if (d2 != null) {
                }
                cx8Var3 = d2;
                if (cx8Var6.k < 1.0f) {
                }
                if (cx8Var6.k > 0.0f) {
                }
                a2 = paint4;
                i15 = i18;
                profileStoriesView4 = profileStoriesView2;
            }
            profileStoriesView = profileStoriesView4;
            Paint paint16 = a2;
            canvas.saveLayerAlpha(0.0f, 0.0f, profileStoriesView.getWidth(), profileStoriesView.getHeight(), (int) ((1.0f - f7) * profileStoriesView.R * f5), 31);
            canvas2 = canvas;
            for (int size = arrayList3.size() - 1; size >= 0; size--) {
                cx8 cx8Var8 = (cx8) arrayList3.get(size);
                ImageReceiver imageReceiver = cx8Var8.b;
                ImageReceiver imageReceiver2 = cx8Var8.b;
                if (imageReceiver.U0) {
                    int saveCount = canvas2.getSaveCount();
                    int i20 = size - 1;
                    int i21 = size - 2;
                    profileStoriesView.a(canvas2, cx8Var8, d(i20 >= 0 ? (cx8) arrayList3.get(i20) : cx8Var, i21 >= 0 ? (cx8) arrayList3.get(i21) : cx8Var, cx8Var8));
                    imageReceiver2.i0(cx8Var8.m);
                    imageReceiver2.g(canvas2);
                    canvas2.restoreToCount(saveCount);
                }
            }
            canvas2.restore();
            f4 = f26;
            paint = paint16;
        }
        if (paint != null) {
            paint.setStrokeWidth(pm.O(2.3f));
        }
        canvas2.restore();
        float max2 = Math.max(0.0f, (profileStoriesView.R - 0.5f) * f);
        if (max2 > 0.0f) {
            RectF rectF19 = rectF3;
            float V19 = pm.V1(rectF19.right + pm.M(16.0f), f4 + pm.M(12.0f), profileStoriesView.R);
            float V110 = pm.V1(profileStoriesView.getWidth(), f3, profileStoriesView.R);
            float V111 = pm.V1(rectF19.centerY(), profileStoriesView.l0, profileStoriesView.R);
            wo woVar = profileStoriesView.n;
            woVar.setBounds((int) V19, (int) (V111 - pm.M(f8)), (int) V110, (int) (V111 + pm.M(f8)));
            woVar.C = (int) (max2 * f5);
            woVar.draw(canvas2);
        }
    }

    public final void f(boolean z, boolean z2) {
        ArrayList<i0d> arrayList;
        int i;
        int i2;
        ArrayList arrayList2;
        o3b o3bVar;
        int i3;
        boolean z3;
        String str;
        amc amcVar;
        amc amcVar2;
        i0d i0dVar;
        int i4;
        int i5;
        int i6;
        if (this.e) {
            return;
        }
        int i7 = this.c;
        long e = yhf.h(i7).e();
        long j = this.d;
        int i8 = 0;
        boolean z4 = j == e;
        int currentTime = ConnectionsManager.getInstance(i7).getCurrentTime();
        nmc y = rd7.w1(i7).S1().y(j);
        nmc x = rd7.w1(i7).S1().x(j);
        nmc nmcVar = j == 0 ? null : y;
        int max = y != null ? Math.max(0, y.max_read_id) : 0;
        if (x != null) {
            max = Math.max(max, x.max_read_id);
        }
        if (nmcVar == null || (arrayList = nmcVar.stories) == null) {
            arrayList = new ArrayList<>();
        }
        ArrayList arrayList3 = new ArrayList();
        boolean z5 = true;
        int i9 = this.r;
        this.r = 0;
        boolean z6 = z4;
        int i10 = 0;
        while (i8 < arrayList.size()) {
            i0d i0dVar2 = arrayList.get(i8);
            int i11 = i8;
            if (!(i0dVar2 instanceof l0d)) {
                if (i0dVar2.id > max) {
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
            i0d i0dVar3 = arrayList.get(i12);
            if (i0dVar3 instanceof l0d) {
                i6 = i12;
            } else {
                if (i0dVar3 instanceof m0d) {
                    int i13 = i0dVar3.id;
                    i6 = i12;
                    if (x != null) {
                        for (int i14 = 0; i14 < x.stories.size(); i14++) {
                            if (x.stories.get(i14).id == i13) {
                                i0dVar3 = x.stories.get(i14);
                                break;
                            }
                        }
                    }
                    i0dVar3 = i0dVar3;
                    boolean z7 = i0dVar3 instanceof m0d;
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
                int i16 = i0dVar3.expire_date;
                if ((i16 == 0 || currentTime <= i16) && (z6 || i0dVar3.id > max)) {
                    arrayList3.add(i0dVar3);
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
                i0d i0dVar4 = arrayList.get(i17);
                if (i0dVar4 instanceof m0d) {
                    int i18 = i0dVar4.id;
                    i4 = i17;
                    if (x != null) {
                        int i19 = 0;
                        while (true) {
                            if (i19 >= x.stories.size()) {
                                break;
                            }
                            if (x.stories.get(i19).id == i18) {
                                i0dVar4 = x.stories.get(i19);
                                break;
                            }
                            i19++;
                        }
                    }
                    boolean z8 = i0dVar4 instanceof m0d;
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
                if (!(i0dVar4 instanceof l0d) && (((i5 = i0dVar4.expire_date) == 0 || currentTime <= i5) && !arrayList3.contains(i0dVar4))) {
                    arrayList3.add(i0dVar4);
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
            o3bVar = this.Q;
            i3 = -1;
            if (i21 >= size) {
                break;
            }
            cx8 cx8Var = (cx8) arrayList2.get(i21);
            int i22 = 0;
            while (true) {
                if (i22 >= arrayList3.size()) {
                    i22 = -1;
                    i0dVar = null;
                    break;
                } else {
                    i0dVar = (i0d) arrayList3.get(i22);
                    if (i0dVar.id == cx8Var.a) {
                        break;
                    } else {
                        i22++;
                    }
                }
            }
            if (i22 == -1) {
                cx8Var.e = 0.0f;
            } else {
                cx8Var.c = i22;
                cx8Var.d = (z6 || !(nmcVar == null || i0dVar == null || i0dVar.id > o3bVar.w(j))) ? z5 : false;
            }
            if (!z) {
                boolean z9 = z5;
                cx8Var.f.g(cx8Var.d, z9);
                cx8Var.g.f(z9, cx8Var.c);
                cx8Var.h.f(z9, cx8Var.e);
            }
            i21++;
            z5 = true;
        }
        int i23 = 0;
        while (i23 < arrayList3.size()) {
            i0d i0dVar5 = (i0d) arrayList3.get(i23);
            int i24 = 0;
            while (true) {
                if (i24 >= arrayList2.size()) {
                    i24 = i3;
                    break;
                } else if (((cx8) arrayList2.get(i24)).a == i0dVar5.id) {
                    break;
                } else {
                    i24++;
                }
            }
            if (i24 == i3) {
                i0dVar5.dialogId = j;
                cx8 cx8Var2 = new cx8(this, i0dVar5);
                cx8Var2.c = i23;
                cx8Var2.e = 1.0f;
                un unVar = cx8Var2.h;
                unVar.f(true, 0.0f);
                boolean z10 = z6 || (nmcVar != null && i0dVar5.id <= nmcVar.max_read_id);
                cx8Var2.d = z10;
                if (!z) {
                    cx8Var2.f.g(z10, true);
                    cx8Var2.g.f(true, cx8Var2.c);
                    unVar.f(true, cx8Var2.e);
                }
                arrayList2.add(cx8Var2);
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
            cx8 cx8Var3 = (cx8) arrayList2.get(i25);
            if (cx8Var3.e > 0.0f) {
                this.w = cx8Var3;
                break;
            }
            i25++;
        }
        ArrayList E = o3bVar.E(j);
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
            ofFloat.addUpdateListener(new tl(this, zArr, (byte) 24));
            this.e0.addListener(new t38(this, zArr, (byte) 6));
            b50.p(3.0f, this.e0);
            this.e0.setDuration(400L);
            this.e0.setStartDelay(120L);
            this.e0.start();
        }
        this.s = i26;
        if (i26 > 0) {
            z3 = false;
            str = md6.G(i26, "Stories", new Object[0]);
        } else {
            z3 = false;
            str = "";
        }
        if (z && !md6.a0) {
            z3 = true;
        }
        this.n.t(str, z3, true);
        b4b b4bVar = this.P;
        if (j >= 0) {
            w8d b2 = rd7.w1(i7).b2(Long.valueOf(j));
            if (b2 != null) {
                xtb xtbVar = b2.emoji_status;
                if (xtbVar instanceof ztb) {
                    b4bVar.c(hd7.a(xtbVar), z);
                }
            }
            b4bVar.getClass();
            int i27 = (b2 == null || (amcVar2 = b2.profile_color) == null) ? -1 : amcVar2.color;
            vz0 vz0Var = rd7.w1(b4bVar.a).L3;
            b4bVar.c(vz0Var == null ? null : vz0Var.g(i27), z);
        } else {
            jlb O0 = rd7.w1(i7).O0(Long.valueOf(-j));
            if (O0 != null) {
                xtb xtbVar2 = O0.emoji_status;
                if (xtbVar2 instanceof ztb) {
                    b4bVar.c(hd7.a(xtbVar2), z);
                }
            }
            b4bVar.getClass();
            int i28 = (O0 == null || (amcVar = O0.profile_color) == null) ? -1 : amcVar.color;
            vz0 vz0Var2 = rd7.w1(b4bVar.a).L3;
            b4bVar.c(vz0Var2 == null ? null : vz0Var2.g(i28), z);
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
                jq7.f(this.c).b(this, jq7.E5);
                return;
            } else {
                ((cx8) arrayList.get(i)).b.H();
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
                jq7.f(this.c).n(this, jq7.E5);
                return;
            } else {
                ((cx8) arrayList.get(i)).b.J();
                i++;
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean contains = this.R < 0.9f ? this.U.contains(motionEvent.getX(), motionEvent.getY()) : motionEvent.getX() >= this.j0 && motionEvent.getX() <= this.k0 && Math.abs(motionEvent.getY() - this.l0) < ((float) pm.M(32.0f));
        bx8 bx8Var = this.s0;
        if (contains && motionEvent.getAction() == 0) {
            this.t0 = System.currentTimeMillis();
            this.u0 = motionEvent.getX();
            this.v0 = motionEvent.getY();
            pm.r(bx8Var);
            pm.i3(bx8Var, ViewConfiguration.getLongPressTimeout());
            return true;
        }
        if (motionEvent.getAction() == 1) {
            pm.r(bx8Var);
            if (contains && System.currentTimeMillis() - this.t0 <= ViewConfiguration.getTapTimeout() && o3i.a(this.u0, this.v0, motionEvent.getX(), motionEvent.getY()) <= pm.M(12.0f)) {
                o3b o3bVar = this.Q;
                long j = this.d;
                if (o3bVar.L(j) || o3bVar.J(j) || !this.x.isEmpty()) {
                    e(this.r0);
                    return true;
                }
            }
        } else if (motionEvent.getAction() == 3) {
            this.t0 = -1L;
            pm.r(bx8Var);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setActionBarActionMode(float f) {
        if (eve.I.o()) {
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

    public void setStories(nmc nmcVar) {
        f(true, false);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.n || super.verifyDrawable(drawable);
    }

    public void e(mq6 mq6Var) {
    }
}
