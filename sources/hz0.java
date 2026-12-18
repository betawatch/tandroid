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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public abstract class hz0 extends FrameLayout implements c6c {
    public float H;
    public boolean I;
    public final Paint J;
    public final /* synthetic */ jz0 K;
    public VelocityTracker a;
    public int b;
    public int c;
    public int d;
    public boolean e;
    public boolean f;
    public AnimatorSet h;
    public final mg9 n;
    public final Rect r;
    public final Paint s;
    public boolean w;
    public int x;
    public float y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hz0(jz0 jz0Var, Context context) {
        super(context);
        this.K = jz0Var;
        this.a = null;
        this.d = -1;
        this.e = false;
        this.f = false;
        this.h = null;
        this.r = new Rect();
        this.s = new Paint();
        this.y = 0.0f;
        this.H = 0.0f;
        this.J = new Paint(1);
        this.n = new mg9((byte) 3);
        setWillNotDraw(false);
    }

    public final void a() {
        AnimatorSet animatorSet = this.h;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.h = null;
        }
        this.K.j0();
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
        this.K.x(hashSet);
    }

    public final void b(float f, float f2) {
        jz0 jz0Var = this.K;
        byte b = 0;
        if ((jz0Var.b.getTranslationY() >= cm.c1(false, 0.8f) || (f2 >= 3500.0f && Math.abs(f2) >= Math.abs(f))) && (f2 >= 0.0f || Math.abs(f2) < 3500.0f)) {
            jz0Var.dismiss();
            return;
        }
        this.e = false;
        this.h = new AnimatorSet();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new fz0(this, (byte) 4));
        this.h.playTogether(ObjectAnimator.ofFloat(jz0Var.b, "translationY", 0.0f), ofFloat);
        this.h.setDuration((int) ((Math.max(0.0f, r1) / cm.c1(false, 0.8f)) * 250.0f));
        this.h.setInterpolator(i83.f);
        this.h.addListener(new gz0(this, b));
        v18.e().k(v18.l1, 512);
        this.h.start();
    }

    public final void c(Canvas canvas, float f) {
        int i = Build.VERSION.SDK_INT;
        Paint paint = this.s;
        jz0 jz0Var = this.K;
        if (i >= 26) {
            int i2 = jz0Var.H0;
            if (i2 >= 0) {
                paint.setColor(j6c.u0(i2, jz0Var.K0));
            } else {
                paint.setColor(jz0Var.I0);
            }
        } else {
            paint.setColor(-16777216);
        }
        if (!jz0Var.W0 || jz0Var.b.getVisibility() == 0) {
            boolean z = jz0Var.h;
            float f2 = 0.0f;
            if ((!z || jz0Var.U == 0) && jz0Var.G0 == 0.0f) {
                return;
            }
            int I = z ? jz0Var.I() : 0;
            float max = (jz0Var.s || (i >= 29 && jz0Var.H() > 0)) ? jz0Var.r ? Math.max(0.0f, Math.min(I - jz0Var.G0, jz0Var.b.getTranslationY())) : Math.max(0.0f, jz0Var.I() - (jz0Var.b.getMeasuredHeight() - jz0Var.b.getTranslationY())) : 0.0f;
            int alpha = paint.getAlpha();
            if (jz0Var.W0) {
                f *= jz0Var.b.getAlpha();
            }
            boolean z2 = jz0Var.W0;
            ViewGroup viewGroup = jz0Var.b;
            int x = z2 ? (int) viewGroup.getX() : viewGroup.getLeft();
            if (f < 1.0f) {
                paint.setAlpha((int) (alpha * f));
            }
            canvas.drawRect(jz0Var.v0 + x, ((getMeasuredHeight() - I) + max) - jz0Var.G0, jz0Var.b.getRight() - jz0Var.v0, getMeasuredHeight() + max, paint);
            paint.setAlpha(alpha);
            int i3 = jz0Var.g1;
            if (i3 != 0) {
                paint.setColor(i3);
                int alpha2 = paint.getAlpha();
                float S0 = cm.S0(I);
                if (f < 1.0f) {
                    paint.setAlpha((int) (alpha2 * f * S0));
                } else {
                    f2 = max;
                }
                if (paint.getAlpha() > 0) {
                    canvas.drawRect(x + jz0Var.v0, ((getMeasuredHeight() - I) + f2) - jz0Var.G0, jz0Var.b.getRight() - jz0Var.v0, getMeasuredHeight() + f2, paint);
                }
                paint.setAlpha(alpha2);
            }
        }
    }

    public final boolean d(MotionEvent motionEvent, boolean z) {
        jz0 jz0Var = this.K;
        az0 az0Var = jz0Var.c;
        int i = jz0Var.k0;
        if (!jz0Var.L) {
            byte b = 1;
            if (!jz0Var.Y(motionEvent)) {
                byte b2 = 3;
                byte b3 = 2;
                if (jz0Var.B(motionEvent) || this.I) {
                    if (motionEvent != null && ((motionEvent.getAction() == 0 || motionEvent.getAction() == 2) && !this.f && !this.e && motionEvent.getPointerCount() == 1)) {
                        this.I = true;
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
                        if (!jz0Var.F0 && this.e && !this.f && x > 0.0f && x / 3.0f > Math.abs(y) && Math.abs(x) >= i) {
                            this.b = (int) motionEvent.getX();
                            this.e = false;
                            this.f = true;
                        } else if (this.f) {
                            float f = this.H + x;
                            this.H = f;
                            jz0Var.b.setTranslationX(Math.max(f, 0.0f));
                            this.b = (int) motionEvent.getX();
                            az0Var.invalidate();
                        }
                    } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.d && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
                        VelocityTracker velocityTracker2 = this.a;
                        if (velocityTracker2 == null) {
                            velocityTracker2 = VelocityTracker.obtain();
                            this.a = velocityTracker2;
                        }
                        float xVelocity = velocityTracker2.getXVelocity();
                        float yVelocity = this.a.getYVelocity();
                        if (this.H >= jz0Var.b.getMeasuredWidth() / 3.0f || (xVelocity >= 3500.0f && xVelocity >= yVelocity)) {
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.H, getMeasuredWidth());
                            ofFloat.addUpdateListener(new fz0(this, b3));
                            ofFloat.addListener(new gz0(this, b3));
                            i83 i83Var = i83.h;
                            ofFloat.setInterpolator(i83Var);
                            ofFloat.setDuration(320L);
                            ofFloat.start();
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
                            ofFloat2.addUpdateListener(new fz0(this, b2));
                            ofFloat2.setInterpolator(i83Var);
                            ofFloat2.setDuration(320L);
                            ofFloat2.start();
                        } else {
                            float max = Math.max(this.H, 0.0f);
                            this.H = max;
                            ValueAnimator ofFloat3 = ValueAnimator.ofFloat(max, 0.0f);
                            ofFloat3.addUpdateListener(new fz0(this, b));
                            ofFloat3.addListener(new gz0(this, b));
                            ofFloat3.setInterpolator(i83.f);
                            ofFloat3.setDuration(220L);
                            ofFloat3.start();
                        }
                        this.e = false;
                        this.f = false;
                        this.d = -1;
                        this.I = false;
                    }
                } else if (jz0Var.A() && motionEvent != null && ((motionEvent.getAction() == 0 || motionEvent.getAction() == 2) && !this.f && !this.e && motionEvent.getPointerCount() == 1)) {
                    this.b = (int) motionEvent.getX();
                    int y2 = (int) motionEvent.getY();
                    this.c = y2;
                    if (jz0Var.P(this.b, y2)) {
                        jz0Var.dismiss();
                        return true;
                    }
                    this.d = motionEvent.getPointerId(0);
                    this.e = true;
                    a();
                    VelocityTracker velocityTracker3 = this.a;
                    if (velocityTracker3 != null) {
                        velocityTracker3.clear();
                    }
                } else if (jz0Var.z() && motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.d) {
                    if (this.a == null) {
                        this.a = VelocityTracker.obtain();
                    }
                    float abs = Math.abs((int) (motionEvent.getX() - this.b));
                    float y3 = ((int) motionEvent.getY()) - this.c;
                    this.a.addMovement(motionEvent);
                    if (!jz0Var.F0 && this.e && !this.f && y3 > 0.0f && y3 / 3.0f > Math.abs(abs) && Math.abs(y3) >= i) {
                        this.c = (int) motionEvent.getY();
                        this.e = false;
                        this.f = true;
                        requestDisallowInterceptTouchEvent(true);
                    } else if (this.f) {
                        float f2 = this.y + y3;
                        this.y = f2;
                        float max2 = Math.max(f2, 0.0f);
                        this.y = max2;
                        jz0Var.b.setTranslationY(Math.max(max2, 0.0f));
                        jz0Var.a0();
                        this.c = (int) motionEvent.getY();
                        az0Var.invalidate();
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
                if ((z || !this.e) && !this.f && (jz0Var.z() || jz0Var.B(motionEvent))) {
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
        jz0 jz0Var = this.K;
        if (jz0Var.b != null && this.x > 0) {
            int i3 = jz0Var.d1;
            Paint paint2 = this.J;
            paint2.setColor(i3);
            canvas.drawRect(0.0f, (jz0Var.b.getTranslationY() + (getMeasuredHeight() - this.x)) - 1.0f, getMeasuredWidth(), jz0Var.b.getTranslationY() + getMeasuredHeight(), paint2);
        }
        int i4 = Build.VERSION.SDK_INT;
        Paint paint3 = this.s;
        if (i4 >= 26) {
            int i5 = jz0Var.H0;
            if (i5 >= 0) {
                paint3.setColor(j6c.u0(i5, jz0Var.K0));
            } else {
                paint3.setColor(jz0Var.I0);
            }
        } else {
            paint3.setColor(-16777216);
        }
        if (jz0Var.r) {
            c(canvas, 1.0f);
        }
        if (paint3.getAlpha() >= 255 || !jz0Var.h) {
            super.dispatchDraw(canvas);
        } else {
            float f = 0.0f;
            if (jz0Var.s || (i4 >= 29 && jz0Var.H() > 0)) {
                f = Math.max(0.0f, jz0Var.I() - (jz0Var.b.getMeasuredHeight() - jz0Var.b.getTranslationY()));
            }
            int I = jz0Var.h ? jz0Var.I() : 0;
            canvas.save();
            canvas.clipRect(jz0Var.b.getLeft() + jz0Var.v0, ((getMeasuredHeight() - I) + f) - jz0Var.G0, jz0Var.b.getRight() - jz0Var.v0, getMeasuredHeight() + f, Region.Op.DIFFERENCE);
            super.dispatchDraw(canvas);
            canvas.restore();
        }
        if (jz0Var.n) {
            if ((getMeasuredHeight() - jz0Var.b.getY()) - jz0Var.b.getMeasuredHeight() > cm.M(48.0f)) {
                int i6 = jz0Var.d0;
                paint3.setColor(i6 >= 0 ? j6c.u0(i6, jz0Var.K0) : 0);
                canvas.drawRect(jz0Var.b.getLeft() + jz0Var.v0, jz0Var.b.getY() + jz0Var.b.getMeasuredHeight(), jz0Var.b.getRight() - jz0Var.v0, getMeasuredHeight(), paint3);
                return;
            }
            return;
        }
        c(canvas, jz0Var.r ? jz0Var.E0 * 0.7f : 1.0f);
        if (jz0Var.h && (i2 = jz0Var.W) != 0 && i2 > jz0Var.V && jz0Var.X) {
            Point point2 = cm.q;
            if (point2.x > point2.y) {
                canvas.drawRect(jz0Var.b.getRight() - jz0Var.v0, jz0Var.b.getTranslationY(), jz0Var.b.getRight() + jz0Var.W, getMeasuredHeight(), paint3);
                paint = paint3;
                if (jz0Var.h && (i = jz0Var.V) != 0 && i > jz0Var.W && jz0Var.X) {
                    point = cm.q;
                    if (point.x > point.y) {
                        Paint paint4 = paint;
                        canvas.drawRect(0.0f, jz0Var.b.getTranslationY(), jz0Var.b.getLeft() + jz0Var.v0, getMeasuredHeight(), paint4);
                        paint = paint4;
                    }
                }
                if (jz0Var.b.getY() + jz0Var.b.getMeasuredHeight() >= getMeasuredHeight()) {
                    int i7 = jz0Var.d0;
                    paint.setColor(i7 >= 0 ? j6c.u0(i7, jz0Var.K0) : 0);
                    canvas.drawRect(jz0Var.b.getLeft() + jz0Var.v0, jz0Var.b.getY() + jz0Var.b.getMeasuredHeight(), jz0Var.b.getRight() - jz0Var.v0, getMeasuredHeight(), paint);
                    return;
                }
                return;
            }
        }
        paint = paint3;
        if (jz0Var.h) {
            point = cm.q;
            if (point.x > point.y) {
            }
        }
        if (jz0Var.b.getY() + jz0Var.b.getMeasuredHeight() >= getMeasuredHeight()) {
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
        jz0 jz0Var = this.K;
        if (alpha >= 255 || !jz0Var.h) {
            canvas2 = canvas;
            z = false;
        } else {
            float f = 0.0f;
            if (jz0Var.s || (Build.VERSION.SDK_INT >= 29 && jz0Var.H() > 0)) {
                f = Math.max(0.0f, jz0Var.I() - (jz0Var.b.getMeasuredHeight() - jz0Var.b.getTranslationY()));
            }
            int I = jz0Var.h ? jz0Var.I() : 0;
            canvas.save();
            canvas.clipRect(jz0Var.b.getLeft() + jz0Var.v0, ((getMeasuredHeight() - I) + f) - jz0Var.G0, jz0Var.b.getRight() - jz0Var.v0, getMeasuredHeight() + f, Region.Op.DIFFERENCE);
            canvas2 = canvas;
            z = true;
        }
        super.onDraw(canvas2);
        if (jz0Var.h && jz0Var.f != null && jz0Var.e != 0) {
            int i = jz0Var.d0;
            paint.setColor(i >= 0 ? j6c.u0(i, jz0Var.K0) : 0);
            canvas2.drawRect(jz0Var.b.getLeft() + jz0Var.v0, (getMeasuredHeight() - jz0Var.e) - (jz0Var.h ? jz0Var.I() : 0), jz0Var.b.getRight() - jz0Var.v0, getMeasuredHeight() - (jz0Var.h ? jz0Var.I() : 0), paint);
        }
        jz0Var.W();
        if (z) {
            canvas2.restore();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        jz0 jz0Var = this.K;
        return (jz0Var.z() || jz0Var.B(motionEvent)) ? d(motionEvent, true) : super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Code restructure failed: missing block: B:99:0x00b9, code lost:
    
        if (java.lang.System.currentTimeMillis() < r2.h1) goto L45;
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
        o1 o1Var;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        ValueAnimator valueAnimator;
        int i13 = i4 - this.x;
        jz0 jz0Var = this.K;
        jz0Var.X();
        int i14 = 1;
        jz0Var.K--;
        ViewGroup viewGroup = jz0Var.b;
        byte b = 0;
        if (viewGroup != null) {
            int measuredHeight = (i13 - i2) - viewGroup.getMeasuredHeight();
            if (jz0Var.f != null) {
                i5 = jz0Var.K() + i;
                i6 = i3 - (jz0Var.f != null ? (int) (r8.getSystemWindowInsetRight() * 1.0f) : 0);
                if (jz0Var.I) {
                    measuredHeight = 0;
                } else if (!jz0Var.w) {
                    float f = measuredHeight;
                    float systemWindowInsetBottom = jz0Var.f.getSystemWindowInsetBottom();
                    int i15 = jz0.j1;
                    measuredHeight = (int) (f - ((systemWindowInsetBottom * 1.0f) - (jz0Var.h ? 0 : jz0Var.I())));
                    if (Build.VERSION.SDK_INT >= 29) {
                        measuredHeight -= jz0Var.H();
                    }
                }
            } else {
                i5 = i;
                i6 = i3;
            }
            int measuredWidth = ((i6 - i5) - jz0Var.b.getMeasuredWidth()) / 2;
            if (jz0Var.f != null) {
                measuredWidth += jz0Var.K();
            }
            if (jz0Var.R0 && jz0Var.J == null && this.w && !jz0Var.L) {
                boolean z2 = jz0Var.S0;
                ViewGroup viewGroup2 = jz0Var.b;
                if (z2) {
                    jz0Var.b.setTranslationY(!jz0Var.S0 ? r10.getBottom() - (jz0Var.b.getMeasuredHeight() + measuredHeight) : r10.getTop() - measuredHeight);
                    jz0Var.a0();
                    jz0Var.i0(jz0Var.b.getTranslationY());
                    valueAnimator = jz0Var.Q0;
                    if (valueAnimator != null) {
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(jz0Var.b.getTranslationY(), 0.0f);
                    jz0Var.Q0 = ofFloat;
                    ofFloat.addUpdateListener(new fz0(this, b));
                    jz0Var.Q0.addListener(new gz0(this, (byte) 3));
                    jz0Var.Q0.setDuration(250L).setInterpolator(kb.w);
                    jz0Var.Q0.start();
                    jz0Var.h1 = -1L;
                    ViewGroup viewGroup3 = jz0Var.b;
                    viewGroup3.layout(measuredWidth, measuredHeight, viewGroup3.getMeasuredWidth() + measuredWidth, jz0Var.b.getMeasuredHeight() + measuredHeight);
                } else {
                    jz0Var.b.setTranslationY(!jz0Var.S0 ? r10.getBottom() - (jz0Var.b.getMeasuredHeight() + measuredHeight) : r10.getTop() - measuredHeight);
                    jz0Var.a0();
                    jz0Var.i0(jz0Var.b.getTranslationY());
                    valueAnimator = jz0Var.Q0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(jz0Var.b.getTranslationY(), 0.0f);
                    jz0Var.Q0 = ofFloat2;
                    ofFloat2.addUpdateListener(new fz0(this, b));
                    jz0Var.Q0.addListener(new gz0(this, (byte) 3));
                    jz0Var.Q0.setDuration(250L).setInterpolator(kb.w);
                    jz0Var.Q0.start();
                    jz0Var.h1 = -1L;
                    ViewGroup viewGroup32 = jz0Var.b;
                    viewGroup32.layout(measuredWidth, measuredHeight, viewGroup32.getMeasuredWidth() + measuredWidth, jz0Var.b.getMeasuredHeight() + measuredHeight);
                }
            }
            if (jz0Var.h1 > 0) {
            }
            ViewGroup viewGroup322 = jz0Var.b;
            viewGroup322.layout(measuredWidth, measuredHeight, viewGroup322.getMeasuredWidth() + measuredWidth, jz0Var.b.getMeasuredHeight() + measuredHeight);
        } else {
            i5 = i;
            i6 = i3;
        }
        int childCount = getChildCount();
        int i16 = 0;
        while (i16 < childCount) {
            View childAt = getChildAt(i16);
            if (childAt.getVisibility() != 8 && childAt != jz0Var.b) {
                if (jz0Var.h) {
                    jz0Var.I();
                }
                if (!jz0Var.c0(childAt)) {
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                    int measuredWidth2 = childAt.getMeasuredWidth();
                    int measuredHeight2 = childAt.getMeasuredHeight();
                    int i17 = layoutParams.gravity;
                    if (i17 == -1) {
                        i17 = 51;
                    }
                    int i18 = i17 & v18.w1;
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
                            if (jz0Var.f != null) {
                                i9 += jz0Var.K();
                            }
                            childAt.layout(i9, i12, measuredWidth2 + i9, measuredHeight2 + i12);
                        } else {
                            i10 = (i13 - i2) - measuredHeight2;
                            i11 = layoutParams.bottomMargin;
                        }
                        i12 = i10 - i11;
                        if (jz0Var.f != null) {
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
                    if (jz0Var.f != null) {
                    }
                    childAt.layout(i9, i12, measuredWidth2 + i9, measuredHeight2 + i12);
                }
            }
            i16++;
            i14 = 1;
        }
        if (jz0Var.K == 0 && (o1Var = jz0Var.J) != null && !jz0Var.y) {
            cm.r(o1Var);
            jz0Var.J.run();
            jz0Var.J = null;
        }
        if (jz0Var.y && jz0Var.d) {
            o1 o1Var2 = jz0Var.J;
            if (o1Var2 != null) {
                cm.r(o1Var2);
                jz0Var.J.run();
            }
            jz0Var.y = false;
        }
        this.w = false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x00ed, code lost:
    
        if (r3 > (cm.M(10.0f) + cm.n)) goto L54;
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
        jz0 jz0Var = this.K;
        int i5 = jz0Var.e;
        if (rect.bottom == 0 || rect.top == 0) {
            jz0Var.e = 0;
            i3 = 0;
        } else {
            float height = rootView.getHeight();
            if (rect.top != 0) {
                float f2 = cm.m;
                int i6 = jz0.j1;
                f = f2 * 1.0f;
            } else {
                f = 0.0f;
            }
            float f3 = height - f;
            float r1 = cm.r1(rootView);
            int i7 = jz0.j1;
            int max = Math.max(0, ((int) (f3 - (r1 * 1.0f))) - (rect.bottom - rect.top));
            jz0Var.e = max;
            if (max < cm.M(20.0f)) {
                jz0Var.e = 0;
                i3 = 0;
            } else {
                i3 = jz0Var.e;
            }
            jz0Var.U -= i3;
        }
        if (i5 != i3) {
            this.w = true;
        }
        jz0Var.d = i3 > cm.M(20.0f);
        WindowInsets windowInsets3 = jz0Var.f;
        if (windowInsets3 != null) {
            jz0Var.U = windowInsets3.getSystemWindowInsetBottom();
            jz0Var.V = jz0Var.f.getSystemWindowInsetLeft();
            jz0Var.W = jz0Var.f.getSystemWindowInsetRight();
            if (Build.VERSION.SDK_INT >= 29) {
                jz0Var.U = jz0Var.H() + jz0Var.U;
            }
            if (jz0Var.d && rect.bottom != 0 && rect.top != 0) {
                jz0Var.U -= jz0Var.e;
            }
            if (!jz0Var.h && !jz0Var.w && !jz0Var.x) {
                i4 = size2 - jz0Var.I();
                this.x = size2 - i4;
                setMeasuredDimension(size, size2);
                windowInsets = jz0Var.f;
                if (windowInsets != null && !jz0Var.w) {
                    float systemWindowInsetBottom = windowInsets.getSystemWindowInsetBottom();
                    int i8 = jz0.j1;
                    int i9 = (int) (systemWindowInsetBottom * 1.0f);
                    if (Build.VERSION.SDK_INT >= 29) {
                        i9 += jz0Var.H();
                    }
                    if (jz0Var.x) {
                    }
                    size2 -= i9;
                }
                int i10 = size2;
                windowInsets2 = jz0Var.f;
                if (windowInsets2 != null) {
                    size -= jz0Var.K() + (windowInsets2 != null ? (int) (windowInsets2.getSystemWindowInsetRight() * 1.0f) : 0);
                }
                int i11 = size;
                jz0Var.L0 = i11 >= i10;
                viewGroup = jz0Var.b;
                if (viewGroup != null) {
                    if (jz0Var.X) {
                        viewGroup.measure(View.MeasureSpec.makeMeasureSpec((jz0Var.v0 << 1) + i11, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i10, TLObject.FLAG_31));
                    } else {
                        if (cm.R1()) {
                            float M = cm.M(500.0f);
                            Point point = cm.q;
                            makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(((int) Math.min(M, Math.min(point.x, point.y) * 0.8f)) + (jz0Var.v0 << 1), TLObject.FLAG_30);
                        } else {
                            makeMeasureSpec = View.MeasureSpec.makeMeasureSpec((jz0Var.L0 ? i11 : (int) Math.max(i11 * 0.8f, Math.min(cm.M(480.0f), i11))) + (jz0Var.v0 << 1), TLObject.FLAG_30);
                        }
                        jz0Var.b.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(i10, TLObject.FLAG_31));
                    }
                }
                childCount = getChildCount();
                for (int i12 = 0; i12 < childCount; i12++) {
                    View childAt = getChildAt(i12);
                    if (childAt.getVisibility() != 8 && childAt != jz0Var.b) {
                        if (childAt instanceof u56) {
                            measureChildWithMargins(childAt, View.MeasureSpec.makeMeasureSpec(i11, TLObject.FLAG_30), 0, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30), 0);
                        } else if (!jz0Var.d0(childAt)) {
                            measureChildWithMargins(childAt, View.MeasureSpec.makeMeasureSpec(i11, TLObject.FLAG_30), 0, View.MeasureSpec.makeMeasureSpec(i10, TLObject.FLAG_30), 0);
                        }
                    }
                }
            }
        }
        i4 = size2;
        this.x = size2 - i4;
        setMeasuredDimension(size, size2);
        windowInsets = jz0Var.f;
        if (windowInsets != null) {
            float systemWindowInsetBottom2 = windowInsets.getSystemWindowInsetBottom();
            int i82 = jz0.j1;
            int i92 = (int) (systemWindowInsetBottom2 * 1.0f);
            if (Build.VERSION.SDK_INT >= 29) {
            }
            if (jz0Var.x) {
            }
            size2 -= i92;
        }
        int i102 = size2;
        windowInsets2 = jz0Var.f;
        if (windowInsets2 != null) {
        }
        int i112 = size;
        jz0Var.L0 = i112 >= i102;
        viewGroup = jz0Var.b;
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
        jz0 jz0Var = this.K;
        if (jz0Var.L || !jz0Var.s0) {
            return;
        }
        a();
        float translationY = jz0Var.b.getTranslationY();
        if (translationY <= 0.0f || i2 <= 0) {
            return;
        }
        float f = translationY - i2;
        iArr[1] = i2;
        jz0Var.b.setTranslationY(f >= 0.0f ? f : 0.0f);
        jz0Var.a0();
        jz0Var.c.invalidate();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        jz0 jz0Var = this.K;
        if (jz0Var.L || !jz0Var.s0) {
            return;
        }
        a();
        if (i4 != 0) {
            float translationY = jz0Var.b.getTranslationY() - i4;
            if (translationY < 0.0f) {
                translationY = 0.0f;
            }
            jz0Var.b.setTranslationY(translationY);
            jz0Var.a0();
            jz0Var.c.invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        this.n.b = i;
        jz0 jz0Var = this.K;
        if (jz0Var.L || !jz0Var.s0) {
            return;
        }
        a();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        jz0 jz0Var = this.K;
        return !jz0Var.L && jz0Var.s0 && i == 2 && !jz0Var.z();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        this.n.b = 0;
        jz0 jz0Var = this.K;
        if (jz0Var.L || !jz0Var.s0) {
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

    @Override // c6c
    public final void updateColors() {
        jz0 jz0Var = this.K;
        try {
            int i = jz0.j1;
            jz0Var.w0();
        } catch (Exception e) {
            pj4.g(e, true);
        }
        jz0Var.k0();
    }
}
