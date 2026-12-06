// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.Region;
import android.os.Build;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.camera.CameraView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public abstract class oy0 extends FrameLayout implements kvb {
    public float E;
    public boolean F;
    public final Paint G;
    public final /* synthetic */ qy0 H;
    public VelocityTracker a;
    public int b;
    public int c;
    public int d;
    public boolean e;
    public boolean f;
    public AnimatorSet h;
    public final n79 n;
    public final Rect r;
    public final Paint s;
    public boolean w;
    public int x;
    public float y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oy0(qy0 qy0Var, Context context) {
        super(context);
        this.H = qy0Var;
        this.a = null;
        this.d = -1;
        this.e = false;
        this.f = false;
        this.h = null;
        this.r = new Rect();
        this.s = new Paint();
        this.y = 0.0f;
        this.E = 0.0f;
        this.G = new Paint(1);
        this.n = new n79((byte) 3);
        setWillNotDraw(false);
    }

    public final void a() {
        AnimatorSet animatorSet = this.h;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.h = null;
        }
        this.H.k0();
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
        this.H.y(hashSet);
    }

    public final void b(float f, float f2) {
        qy0 qy0Var = this.H;
        byte b = 0;
        if ((qy0Var.b.getTranslationY() >= ul.b1(false, 0.8f) || (f2 >= 3500.0f && Math.abs(f2) >= Math.abs(f))) && (f2 >= 0.0f || Math.abs(f2) < 3500.0f)) {
            qy0Var.dismiss();
            return;
        }
        this.e = false;
        this.h = new AnimatorSet();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new my0(this, (byte) 4));
        this.h.playTogether(ObjectAnimator.ofFloat(qy0Var.b, "translationY", 0.0f), ofFloat);
        this.h.setDuration((int) ((Math.max(0.0f, r1) / ul.b1(false, 0.8f)) * 250.0f));
        this.h.setInterpolator(n63.f);
        this.h.addListener(new ny0(this, b));
        yt7.e().k(yt7.l1, 512);
        this.h.start();
    }

    public final void c(Canvas canvas, float f) {
        int i = Build.VERSION.SDK_INT;
        Paint paint = this.s;
        qy0 qy0Var = this.H;
        if (i >= 26) {
            int i2 = qy0Var.E0;
            if (i2 >= 0) {
                paint.setColor(svb.w0(i2, qy0Var.H0));
            } else {
                paint.setColor(qy0Var.F0);
            }
        } else {
            paint.setColor(-16777216);
        }
        if (!qy0Var.T0 || qy0Var.b.getVisibility() == 0) {
            boolean z = qy0Var.h;
            float f2 = 0.0f;
            if ((!z || qy0Var.R == 0) && qy0Var.D0 == 0.0f) {
                return;
            }
            int K = z ? qy0Var.K() : 0;
            float max = (qy0Var.s || (i >= 29 && qy0Var.I() > 0)) ? qy0Var.r ? Math.max(0.0f, Math.min(K - qy0Var.D0, qy0Var.b.getTranslationY())) : Math.max(0.0f, qy0Var.K() - (qy0Var.b.getMeasuredHeight() - qy0Var.b.getTranslationY())) : 0.0f;
            int alpha = paint.getAlpha();
            if (qy0Var.T0) {
                f *= qy0Var.b.getAlpha();
            }
            boolean z2 = qy0Var.T0;
            ViewGroup viewGroup = qy0Var.b;
            int x = z2 ? (int) viewGroup.getX() : viewGroup.getLeft();
            if (f < 1.0f) {
                paint.setAlpha((int) (alpha * f));
            }
            canvas.drawRect(qy0Var.s0 + x, ((getMeasuredHeight() - K) + max) - qy0Var.D0, qy0Var.b.getRight() - qy0Var.s0, getMeasuredHeight() + max, paint);
            paint.setAlpha(alpha);
            int i3 = qy0Var.d1;
            if (i3 != 0) {
                paint.setColor(i3);
                int alpha2 = paint.getAlpha();
                float R0 = ul.R0(K);
                if (f < 1.0f) {
                    paint.setAlpha((int) (alpha2 * f * R0));
                } else {
                    f2 = max;
                }
                if (paint.getAlpha() > 0) {
                    canvas.drawRect(x + qy0Var.s0, ((getMeasuredHeight() - K) + f2) - qy0Var.D0, qy0Var.b.getRight() - qy0Var.s0, getMeasuredHeight() + f2, paint);
                }
                paint.setAlpha(alpha2);
            }
        }
    }

    public final boolean d(MotionEvent motionEvent, boolean z) {
        qy0 qy0Var = this.H;
        hy0 hy0Var = qy0Var.c;
        int i = qy0Var.h0;
        if (!qy0Var.I) {
            byte b = 1;
            if (!qy0Var.Z(motionEvent)) {
                byte b2 = 3;
                byte b3 = 2;
                if (qy0Var.D(motionEvent) || this.F) {
                    if (motionEvent != null && ((motionEvent.getAction() == 0 || motionEvent.getAction() == 2) && !this.f && !this.e && motionEvent.getPointerCount() == 1)) {
                        this.F = true;
                        this.b = (int) motionEvent.getX();
                        this.c = (int) motionEvent.getY();
                        this.d = motionEvent.getPointerId(0);
                        this.e = true;
                        a();
                    } else if (motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.d) {
                        float x = motionEvent.getX() - this.b;
                        float y = motionEvent.getY() - this.c;
                        VelocityTracker velocityTracker = this.a;
                        if (velocityTracker == null) {
                            velocityTracker = VelocityTracker.obtain();
                            this.a = velocityTracker;
                        }
                        velocityTracker.addMovement(motionEvent);
                        if (!qy0Var.C0 && this.e && !this.f && x > 0.0f && x / 3.0f > Math.abs(y) && Math.abs(x) >= i) {
                            this.b = (int) motionEvent.getX();
                            this.e = false;
                            this.f = true;
                        } else if (this.f) {
                            float f = this.E + x;
                            this.E = f;
                            qy0Var.b.setTranslationX(Math.max(f, 0.0f));
                            this.b = (int) motionEvent.getX();
                            hy0Var.invalidate();
                        }
                    } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.d && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
                        VelocityTracker velocityTracker2 = this.a;
                        if (velocityTracker2 == null) {
                            velocityTracker2 = VelocityTracker.obtain();
                            this.a = velocityTracker2;
                        }
                        float xVelocity = velocityTracker2.getXVelocity();
                        float yVelocity = this.a.getYVelocity();
                        if (this.E >= qy0Var.b.getMeasuredWidth() / 3.0f || (xVelocity >= 3500.0f && xVelocity >= yVelocity)) {
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.E, getMeasuredWidth());
                            ofFloat.addUpdateListener(new my0(this, b3));
                            ofFloat.addListener(new ny0(this, b3));
                            n63 n63Var = n63.h;
                            ofFloat.setInterpolator(n63Var);
                            ofFloat.setDuration(320L);
                            ofFloat.start();
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
                            ofFloat2.addUpdateListener(new my0(this, b2));
                            ofFloat2.setInterpolator(n63Var);
                            ofFloat2.setDuration(320L);
                            ofFloat2.start();
                        } else {
                            float max = Math.max(this.E, 0.0f);
                            this.E = max;
                            ValueAnimator ofFloat3 = ValueAnimator.ofFloat(max, 0.0f);
                            ofFloat3.addUpdateListener(new my0(this, b));
                            ofFloat3.addListener(new ny0(this, b));
                            ofFloat3.setInterpolator(n63.f);
                            ofFloat3.setDuration(220L);
                            ofFloat3.start();
                        }
                        this.e = false;
                        this.f = false;
                        this.d = -1;
                        this.F = false;
                    }
                } else if (qy0Var.B() && motionEvent != null && ((motionEvent.getAction() == 0 || motionEvent.getAction() == 2) && !this.f && !this.e && motionEvent.getPointerCount() == 1)) {
                    this.b = (int) motionEvent.getX();
                    int y2 = (int) motionEvent.getY();
                    this.c = y2;
                    if (qy0Var.R(this.b, y2)) {
                        qy0Var.dismiss();
                        return true;
                    }
                    this.d = motionEvent.getPointerId(0);
                    this.e = true;
                    a();
                    VelocityTracker velocityTracker3 = this.a;
                    if (velocityTracker3 != null) {
                        velocityTracker3.clear();
                    }
                } else if (qy0Var.A() && motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.d) {
                    if (this.a == null) {
                        this.a = VelocityTracker.obtain();
                    }
                    float abs = Math.abs((int) (motionEvent.getX() - this.b));
                    float y3 = ((int) motionEvent.getY()) - this.c;
                    this.a.addMovement(motionEvent);
                    if (!qy0Var.C0 && this.e && !this.f && y3 > 0.0f && y3 / 3.0f > Math.abs(abs) && Math.abs(y3) >= i) {
                        this.c = (int) motionEvent.getY();
                        this.e = false;
                        this.f = true;
                        requestDisallowInterceptTouchEvent(true);
                    } else if (this.f) {
                        float f2 = this.y + y3;
                        this.y = f2;
                        float max2 = Math.max(f2, 0.0f);
                        this.y = max2;
                        qy0Var.b.setTranslationY(Math.max(max2, 0.0f));
                        qy0Var.b0();
                        this.c = (int) motionEvent.getY();
                        hy0Var.invalidate();
                    }
                } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.d && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
                    VelocityTracker velocityTracker4 = this.a;
                    if (velocityTracker4 == null) {
                        velocityTracker4 = VelocityTracker.obtain();
                        this.a = velocityTracker4;
                    }
                    velocityTracker4.computeCurrentVelocity(1000);
                    if (this.f || this.y > 0.0f) {
                        b(this.a.getXVelocity(), this.a.getYVelocity());
                    } else {
                        this.e = false;
                    }
                    this.f = false;
                    VelocityTracker velocityTracker5 = this.a;
                    if (velocityTracker5 != null) {
                        velocityTracker5.recycle();
                        this.a = null;
                    }
                    this.d = -1;
                }
                if ((z || !this.e) && !this.f && (qy0Var.A() || qy0Var.D(motionEvent))) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void dispatchDraw(Canvas canvas) {
        Paint paint;
        int i;
        Point point;
        int i2;
        qy0 qy0Var = this.H;
        if (qy0Var.b != null && this.x > 0) {
            int i3 = qy0Var.a1;
            Paint paint2 = this.G;
            paint2.setColor(i3);
            canvas.drawRect(0.0f, (qy0Var.b.getTranslationY() + (getMeasuredHeight() - this.x)) - 1.0f, getMeasuredWidth(), qy0Var.b.getTranslationY() + getMeasuredHeight(), paint2);
        }
        int i4 = Build.VERSION.SDK_INT;
        Paint paint3 = this.s;
        if (i4 >= 26) {
            int i5 = qy0Var.E0;
            if (i5 >= 0) {
                paint3.setColor(svb.w0(i5, qy0Var.H0));
            } else {
                paint3.setColor(qy0Var.F0);
            }
        } else {
            paint3.setColor(-16777216);
        }
        if (qy0Var.r) {
            c(canvas, 1.0f);
        }
        if (paint3.getAlpha() >= 255 || !qy0Var.h) {
            super.dispatchDraw(canvas);
        } else {
            float f = 0.0f;
            if (qy0Var.s || (i4 >= 29 && qy0Var.I() > 0)) {
                f = Math.max(0.0f, qy0Var.K() - (qy0Var.b.getMeasuredHeight() - qy0Var.b.getTranslationY()));
            }
            int K = qy0Var.h ? qy0Var.K() : 0;
            canvas.save();
            canvas.clipRect(qy0Var.b.getLeft() + qy0Var.s0, ((getMeasuredHeight() - K) + f) - qy0Var.D0, qy0Var.b.getRight() - qy0Var.s0, getMeasuredHeight() + f, Region.Op.DIFFERENCE);
            super.dispatchDraw(canvas);
            canvas.restore();
        }
        if (qy0Var.n) {
            if ((getMeasuredHeight() - qy0Var.b.getY()) - qy0Var.b.getMeasuredHeight() > ul.M(48.0f)) {
                int i6 = qy0Var.a0;
                paint3.setColor(i6 >= 0 ? svb.w0(i6, qy0Var.H0) : 0);
                canvas.drawRect(qy0Var.b.getLeft() + qy0Var.s0, qy0Var.b.getY() + qy0Var.b.getMeasuredHeight(), qy0Var.b.getRight() - qy0Var.s0, getMeasuredHeight(), paint3);
                return;
            }
            return;
        }
        c(canvas, qy0Var.r ? qy0Var.B0 * 0.7f : 1.0f);
        if (qy0Var.h && (i2 = qy0Var.T) != 0 && i2 > qy0Var.S && qy0Var.U) {
            Point point2 = ul.q;
            if (point2.x > point2.y) {
                canvas.drawRect(qy0Var.b.getRight() - qy0Var.s0, qy0Var.b.getTranslationY(), qy0Var.b.getRight() + qy0Var.T, getMeasuredHeight(), paint3);
                paint = paint3;
                if (qy0Var.h && (i = qy0Var.S) != 0 && i > qy0Var.T && qy0Var.U) {
                    point = ul.q;
                    if (point.x > point.y) {
                        Paint paint4 = paint;
                        canvas.drawRect(0.0f, qy0Var.b.getTranslationY(), qy0Var.b.getLeft() + qy0Var.s0, getMeasuredHeight(), paint4);
                        paint = paint4;
                    }
                }
                if (qy0Var.b.getY() + qy0Var.b.getMeasuredHeight() >= getMeasuredHeight()) {
                    int i7 = qy0Var.a0;
                    paint.setColor(i7 >= 0 ? svb.w0(i7, qy0Var.H0) : 0);
                    canvas.drawRect(qy0Var.b.getLeft() + qy0Var.s0, qy0Var.b.getY() + qy0Var.b.getMeasuredHeight(), qy0Var.b.getRight() - qy0Var.s0, getMeasuredHeight(), paint);
                    return;
                }
                return;
            }
        }
        paint = paint3;
        if (qy0Var.h) {
            point = ul.q;
            if (point.x > point.y) {
            }
        }
        if (qy0Var.b.getY() + qy0Var.b.getMeasuredHeight() >= getMeasuredHeight()) {
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        return view instanceof CameraView ? super.drawChild(canvas, view, j) : super.drawChild(canvas, view, j);
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.n.b();
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        boolean z;
        Paint paint = this.s;
        int alpha = paint.getAlpha();
        qy0 qy0Var = this.H;
        if (alpha >= 255 || !qy0Var.h) {
            canvas2 = canvas;
            z = false;
        } else {
            float f = 0.0f;
            if (qy0Var.s || (Build.VERSION.SDK_INT >= 29 && qy0Var.I() > 0)) {
                f = Math.max(0.0f, qy0Var.K() - (qy0Var.b.getMeasuredHeight() - qy0Var.b.getTranslationY()));
            }
            int K = qy0Var.h ? qy0Var.K() : 0;
            canvas.save();
            canvas.clipRect(qy0Var.b.getLeft() + qy0Var.s0, ((getMeasuredHeight() - K) + f) - qy0Var.D0, qy0Var.b.getRight() - qy0Var.s0, getMeasuredHeight() + f, Region.Op.DIFFERENCE);
            canvas2 = canvas;
            z = true;
        }
        super.onDraw(canvas2);
        if (qy0Var.h && qy0Var.f != null && qy0Var.e != 0) {
            int i = qy0Var.a0;
            paint.setColor(i >= 0 ? svb.w0(i, qy0Var.H0) : 0);
            canvas2.drawRect(qy0Var.b.getLeft() + qy0Var.s0, (getMeasuredHeight() - qy0Var.e) - (qy0Var.h ? qy0Var.K() : 0), qy0Var.b.getRight() - qy0Var.s0, getMeasuredHeight() - (qy0Var.h ? qy0Var.K() : 0), paint);
        }
        qy0Var.X();
        if (z) {
            canvas2.restore();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        qy0 qy0Var = this.H;
        return (qy0Var.A() || qy0Var.D(motionEvent)) ? d(motionEvent, true) : super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Code restructure failed: missing block: B:99:0x00b9, code lost:
    
        if (java.lang.System.currentTimeMillis() < r2.e1) goto L45;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00cf  */
    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        p1 p1Var;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        ValueAnimator valueAnimator;
        int i13 = i4 - this.x;
        qy0 qy0Var = this.H;
        qy0Var.Y();
        int i14 = 1;
        qy0Var.H--;
        ViewGroup viewGroup = qy0Var.b;
        byte b = 0;
        if (viewGroup != null) {
            int measuredHeight = (i13 - i2) - viewGroup.getMeasuredHeight();
            if (qy0Var.f != null) {
                i5 = qy0Var.M() + i;
                i6 = i3 - (qy0Var.f != null ? (int) (r8.getSystemWindowInsetRight() * 1.0f) : 0);
                if (qy0Var.F) {
                    measuredHeight = 0;
                } else if (!qy0Var.w) {
                    float f = measuredHeight;
                    float systemWindowInsetBottom = qy0Var.f.getSystemWindowInsetBottom();
                    int i15 = qy0.g1;
                    measuredHeight = (int) (f - ((systemWindowInsetBottom * 1.0f) - (qy0Var.h ? 0 : qy0Var.K())));
                    if (Build.VERSION.SDK_INT >= 29) {
                        measuredHeight -= qy0Var.I();
                    }
                }
            } else {
                i5 = i;
                i6 = i3;
            }
            int measuredWidth = ((i6 - i5) - qy0Var.b.getMeasuredWidth()) / 2;
            if (qy0Var.f != null) {
                measuredWidth += qy0Var.M();
            }
            if (qy0Var.O0 && qy0Var.G == null && this.w && !qy0Var.I) {
                boolean z2 = qy0Var.P0;
                ViewGroup viewGroup2 = qy0Var.b;
                if (z2) {
                    qy0Var.b.setTranslationY(!qy0Var.P0 ? r10.getBottom() - (qy0Var.b.getMeasuredHeight() + measuredHeight) : r10.getTop() - measuredHeight);
                    qy0Var.b0();
                    qy0Var.j0(qy0Var.b.getTranslationY());
                    valueAnimator = qy0Var.N0;
                    if (valueAnimator != null) {
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(qy0Var.b.getTranslationY(), 0.0f);
                    qy0Var.N0 = ofFloat;
                    ofFloat.addUpdateListener(new my0(this, b));
                    qy0Var.N0.addListener(new ny0(this, (byte) 3));
                    qy0Var.N0.setDuration(250L).setInterpolator(jb.w);
                    qy0Var.N0.start();
                    qy0Var.e1 = -1L;
                    ViewGroup viewGroup3 = qy0Var.b;
                    viewGroup3.layout(measuredWidth, measuredHeight, viewGroup3.getMeasuredWidth() + measuredWidth, qy0Var.b.getMeasuredHeight() + measuredHeight);
                } else {
                    qy0Var.b.setTranslationY(!qy0Var.P0 ? r10.getBottom() - (qy0Var.b.getMeasuredHeight() + measuredHeight) : r10.getTop() - measuredHeight);
                    qy0Var.b0();
                    qy0Var.j0(qy0Var.b.getTranslationY());
                    valueAnimator = qy0Var.N0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(qy0Var.b.getTranslationY(), 0.0f);
                    qy0Var.N0 = ofFloat2;
                    ofFloat2.addUpdateListener(new my0(this, b));
                    qy0Var.N0.addListener(new ny0(this, (byte) 3));
                    qy0Var.N0.setDuration(250L).setInterpolator(jb.w);
                    qy0Var.N0.start();
                    qy0Var.e1 = -1L;
                    ViewGroup viewGroup32 = qy0Var.b;
                    viewGroup32.layout(measuredWidth, measuredHeight, viewGroup32.getMeasuredWidth() + measuredWidth, qy0Var.b.getMeasuredHeight() + measuredHeight);
                }
            }
            if (qy0Var.e1 > 0) {
            }
            ViewGroup viewGroup322 = qy0Var.b;
            viewGroup322.layout(measuredWidth, measuredHeight, viewGroup322.getMeasuredWidth() + measuredWidth, qy0Var.b.getMeasuredHeight() + measuredHeight);
        } else {
            i5 = i;
            i6 = i3;
        }
        int childCount = getChildCount();
        int i16 = 0;
        while (i16 < childCount) {
            View childAt = getChildAt(i16);
            if (childAt.getVisibility() != 8 && childAt != qy0Var.b) {
                if (qy0Var.h) {
                    qy0Var.K();
                }
                if (!qy0Var.d0(childAt)) {
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                    int measuredWidth2 = childAt.getMeasuredWidth();
                    int measuredHeight2 = childAt.getMeasuredHeight();
                    int i17 = layoutParams.gravity;
                    if (i17 == -1) {
                        i17 = 51;
                    }
                    int i18 = i17 & yt7.w1;
                    int i19 = i17 & 7;
                    if (i19 == i14) {
                        i7 = (((i6 - i5) - measuredWidth2) / 2) + layoutParams.leftMargin;
                        i8 = layoutParams.rightMargin;
                    } else if (i19 != 5) {
                        i9 = layoutParams.leftMargin;
                        if (i18 != 16) {
                            i10 = (((i13 - i2) - measuredHeight2) / 2) + layoutParams.topMargin;
                            i11 = layoutParams.bottomMargin;
                        } else if (i18 != 80) {
                            i12 = layoutParams.topMargin;
                            if (qy0Var.f != null) {
                                i9 += qy0Var.M();
                            }
                            childAt.layout(i9, i12, measuredWidth2 + i9, measuredHeight2 + i12);
                        } else {
                            i10 = (i13 - i2) - measuredHeight2;
                            i11 = layoutParams.bottomMargin;
                        }
                        i12 = i10 - i11;
                        if (qy0Var.f != null) {
                        }
                        childAt.layout(i9, i12, measuredWidth2 + i9, measuredHeight2 + i12);
                    } else {
                        i7 = i6 - measuredWidth2;
                        i8 = layoutParams.rightMargin;
                    }
                    i9 = i7 - i8;
                    if (i18 != 16) {
                    }
                    i12 = i10 - i11;
                    if (qy0Var.f != null) {
                    }
                    childAt.layout(i9, i12, measuredWidth2 + i9, measuredHeight2 + i12);
                }
            }
            i16++;
            i14 = 1;
        }
        if (qy0Var.H == 0 && (p1Var = qy0Var.G) != null && !qy0Var.y) {
            ul.r(p1Var);
            qy0Var.G.run();
            qy0Var.G = null;
        }
        if (qy0Var.y && qy0Var.d) {
            p1 p1Var2 = qy0Var.G;
            if (p1Var2 != null) {
                ul.r(p1Var2);
                qy0Var.G.run();
            }
            qy0Var.y = false;
        }
        this.w = false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x00ed, code lost:
    
        if (r3 > (ul.M(10.0f) + ul.n)) goto L54;
     */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x010b  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        WindowInsets windowInsets;
        WindowInsets windowInsets2;
        ViewGroup viewGroup;
        int childCount;
        int makeMeasureSpec;
        float f;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        View rootView = getRootView();
        Rect rect = this.r;
        getWindowVisibleDisplayFrame(rect);
        qy0 qy0Var = this.H;
        int i5 = qy0Var.e;
        if (rect.bottom == 0 || rect.top == 0) {
            qy0Var.e = 0;
            i3 = 0;
        } else {
            float height = rootView.getHeight();
            if (rect.top != 0) {
                float f2 = ul.m;
                int i6 = qy0.g1;
                f = f2 * 1.0f;
            } else {
                f = 0.0f;
            }
            float f3 = height - f;
            float q1 = ul.q1(rootView);
            int i7 = qy0.g1;
            int max = Math.max(0, ((int) (f3 - (q1 * 1.0f))) - (rect.bottom - rect.top));
            qy0Var.e = max;
            if (max < ul.M(20.0f)) {
                qy0Var.e = 0;
                i3 = 0;
            } else {
                i3 = qy0Var.e;
            }
            qy0Var.R -= i3;
        }
        if (i5 != i3) {
            this.w = true;
        }
        qy0Var.d = i3 > ul.M(20.0f);
        WindowInsets windowInsets3 = qy0Var.f;
        if (windowInsets3 != null) {
            qy0Var.R = windowInsets3.getSystemWindowInsetBottom();
            qy0Var.S = qy0Var.f.getSystemWindowInsetLeft();
            qy0Var.T = qy0Var.f.getSystemWindowInsetRight();
            if (Build.VERSION.SDK_INT >= 29) {
                qy0Var.R = qy0Var.I() + qy0Var.R;
            }
            if (qy0Var.d && rect.bottom != 0 && rect.top != 0) {
                qy0Var.R -= qy0Var.e;
            }
            if (!qy0Var.h && !qy0Var.w && !qy0Var.x) {
                i4 = size2 - qy0Var.K();
                this.x = size2 - i4;
                setMeasuredDimension(size, size2);
                windowInsets = qy0Var.f;
                if (windowInsets != null && !qy0Var.w) {
                    float systemWindowInsetBottom = windowInsets.getSystemWindowInsetBottom();
                    int i8 = qy0.g1;
                    int i9 = (int) (systemWindowInsetBottom * 1.0f);
                    if (Build.VERSION.SDK_INT >= 29) {
                        i9 += qy0Var.I();
                    }
                    if (qy0Var.x) {
                    }
                    size2 -= i9;
                }
                int i10 = size2;
                windowInsets2 = qy0Var.f;
                if (windowInsets2 != null) {
                    size -= qy0Var.M() + (windowInsets2 != null ? (int) (windowInsets2.getSystemWindowInsetRight() * 1.0f) : 0);
                }
                int i11 = size;
                qy0Var.I0 = i11 >= i10;
                viewGroup = qy0Var.b;
                if (viewGroup != null) {
                    if (qy0Var.U) {
                        viewGroup.measure(View.MeasureSpec.makeMeasureSpec((qy0Var.s0 << 1) + i11, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i10, TLObject.FLAG_31));
                    } else {
                        if (ul.Q1()) {
                            float M = ul.M(500.0f);
                            Point point = ul.q;
                            makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(((int) Math.min(M, Math.min(point.x, point.y) * 0.8f)) + (qy0Var.s0 << 1), TLObject.FLAG_30);
                        } else {
                            makeMeasureSpec = View.MeasureSpec.makeMeasureSpec((qy0Var.I0 ? i11 : (int) Math.max(i11 * 0.8f, Math.min(ul.M(480.0f), i11))) + (qy0Var.s0 << 1), TLObject.FLAG_30);
                        }
                        qy0Var.b.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(i10, TLObject.FLAG_31));
                    }
                }
                childCount = getChildCount();
                for (int i12 = 0; i12 < childCount; i12++) {
                    View childAt = getChildAt(i12);
                    if (childAt.getVisibility() != 8 && childAt != qy0Var.b) {
                        if (childAt instanceof oy5) {
                            measureChildWithMargins(childAt, View.MeasureSpec.makeMeasureSpec(i11, TLObject.FLAG_30), 0, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30), 0);
                        } else if (!qy0Var.e0(childAt)) {
                            measureChildWithMargins(childAt, View.MeasureSpec.makeMeasureSpec(i11, TLObject.FLAG_30), 0, View.MeasureSpec.makeMeasureSpec(i10, TLObject.FLAG_30), 0);
                        }
                    }
                }
            }
        }
        i4 = size2;
        this.x = size2 - i4;
        setMeasuredDimension(size, size2);
        windowInsets = qy0Var.f;
        if (windowInsets != null) {
            float systemWindowInsetBottom2 = windowInsets.getSystemWindowInsetBottom();
            int i82 = qy0.g1;
            int i92 = (int) (systemWindowInsetBottom2 * 1.0f);
            if (Build.VERSION.SDK_INT >= 29) {
            }
            if (qy0Var.x) {
            }
            size2 -= i92;
        }
        int i102 = size2;
        windowInsets2 = qy0Var.f;
        if (windowInsets2 != null) {
        }
        int i112 = size;
        qy0Var.I0 = i112 >= i102;
        viewGroup = qy0Var.b;
        if (viewGroup != null) {
        }
        childCount = getChildCount();
        while (i12 < childCount) {
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        qy0 qy0Var = this.H;
        if (qy0Var.I || !qy0Var.p0) {
            return;
        }
        a();
        float translationY = qy0Var.b.getTranslationY();
        if (translationY <= 0.0f || i2 <= 0) {
            return;
        }
        float f = translationY - i2;
        iArr[1] = i2;
        qy0Var.b.setTranslationY(f >= 0.0f ? f : 0.0f);
        qy0Var.b0();
        qy0Var.c.invalidate();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        qy0 qy0Var = this.H;
        if (qy0Var.I || !qy0Var.p0) {
            return;
        }
        a();
        if (i4 != 0) {
            float translationY = qy0Var.b.getTranslationY() - i4;
            if (translationY < 0.0f) {
                translationY = 0.0f;
            }
            qy0Var.b.setTranslationY(translationY);
            qy0Var.b0();
            qy0Var.c.invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        this.n.b = i;
        qy0 qy0Var = this.H;
        if (qy0Var.I || !qy0Var.p0) {
            return;
        }
        a();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        qy0 qy0Var = this.H;
        return !qy0Var.I && qy0Var.p0 && i == 2 && !qy0Var.A();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        this.n.b = 0;
        qy0 qy0Var = this.H;
        if (qy0Var.I || !qy0Var.p0) {
            return;
        }
        b(0.0f, 0.0f);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return d(motionEvent, false);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        if (this.e && !this.f) {
            d(null, false);
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    @Override // kvb
    public final void updateColors() {
        qy0 qy0Var = this.H;
        try {
            int i = qy0.g1;
            qy0Var.x0();
        } catch (Exception e) {
            if4.g(e, true);
        }
        qy0Var.l0();
    }
}
