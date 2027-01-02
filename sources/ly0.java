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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class ly0 extends FrameLayout implements xue {
    public float H;
    public boolean I;
    public final Paint J;
    public final /* synthetic */ ny0 K;
    public VelocityTracker a;
    public int b;
    public int c;
    public int d;
    public boolean e;
    public boolean f;
    public AnimatorSet h;
    public final a29 n;
    public final Rect r;
    public final Paint s;
    public boolean w;
    public int x;
    public float y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ly0(ny0 ny0Var, Context context) {
        super(context);
        this.K = ny0Var;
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
        this.n = new a29((byte) 4);
        setWillNotDraw(false);
    }

    public final void a() {
        AnimatorSet animatorSet = this.h;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.h = null;
        }
        this.K.l0();
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
        this.K.x(hashSet);
    }

    public final void b(float f, float f2) {
        ny0 ny0Var = this.K;
        byte b = 0;
        if ((ny0Var.b.getTranslationY() >= pm.d1(false, 0.8f) || (f2 >= 3500.0f && Math.abs(f2) >= Math.abs(f))) && (f2 >= 0.0f || Math.abs(f2) < 3500.0f)) {
            ny0Var.dismiss();
            return;
        }
        this.e = false;
        this.h = new AnimatorSet();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new jy0(this, (byte) 4));
        this.h.playTogether(ObjectAnimator.ofFloat(ny0Var.b, "translationY", 0.0f), ofFloat);
        this.h.setDuration((int) ((Math.max(0.0f, r1) / pm.d1(false, 0.8f)) * 250.0f));
        this.h.setInterpolator(q33.f);
        this.h.addListener(new ky0(this, b));
        jq7.e().k(jq7.l1, 512);
        this.h.start();
    }

    public final void c(Canvas canvas, float f) {
        int i = Build.VERSION.SDK_INT;
        Paint paint = this.s;
        ny0 ny0Var = this.K;
        if (i >= 26) {
            int i2 = ny0Var.H0;
            if (i2 >= 0) {
                paint.setColor(eve.u0(i2, ny0Var.K0));
            } else {
                paint.setColor(ny0Var.I0);
            }
        } else {
            paint.setColor(-16777216);
        }
        if (!ny0Var.W0 || ny0Var.b.getVisibility() == 0) {
            boolean z = ny0Var.h;
            float f2 = 0.0f;
            if ((!z || ny0Var.U == 0) && ny0Var.G0 == 0.0f) {
                return;
            }
            int I = z ? ny0Var.I() : 0;
            float max = (ny0Var.s || (i >= 29 && ny0Var.H() > 0)) ? ny0Var.r ? Math.max(0.0f, Math.min(I - ny0Var.G0, ny0Var.b.getTranslationY())) : Math.max(0.0f, ny0Var.I() - (ny0Var.b.getMeasuredHeight() - ny0Var.b.getTranslationY())) : 0.0f;
            int alpha = paint.getAlpha();
            if (ny0Var.W0) {
                f *= ny0Var.b.getAlpha();
            }
            boolean z2 = ny0Var.W0;
            ViewGroup viewGroup = ny0Var.b;
            int x = z2 ? (int) viewGroup.getX() : viewGroup.getLeft();
            if (f < 1.0f) {
                paint.setAlpha((int) (alpha * f));
            }
            canvas.drawRect(ny0Var.v0 + x, ((getMeasuredHeight() - I) + max) - ny0Var.G0, ny0Var.b.getRight() - ny0Var.v0, getMeasuredHeight() + max, paint);
            paint.setAlpha(alpha);
            int i3 = ny0Var.g1;
            if (i3 != 0) {
                paint.setColor(i3);
                int alpha2 = paint.getAlpha();
                float T0 = pm.T0(I);
                if (f < 1.0f) {
                    paint.setAlpha((int) (alpha2 * f * T0));
                } else {
                    f2 = max;
                }
                if (paint.getAlpha() > 0) {
                    canvas.drawRect(x + ny0Var.v0, ((getMeasuredHeight() - I) + f2) - ny0Var.G0, ny0Var.b.getRight() - ny0Var.v0, getMeasuredHeight() + f2, paint);
                }
                paint.setAlpha(alpha2);
            }
        }
    }

    public final boolean d(MotionEvent motionEvent, boolean z) {
        ny0 ny0Var = this.K;
        ey0 ey0Var = ny0Var.c;
        int i = ny0Var.k0;
        if (!ny0Var.L) {
            byte b = 1;
            if (!ny0Var.Z(motionEvent)) {
                byte b2 = 3;
                byte b3 = 2;
                if (ny0Var.B(motionEvent) || this.I) {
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
                        if (!ny0Var.F0 && this.e && !this.f && x > 0.0f && x / 3.0f > Math.abs(y) && Math.abs(x) >= i) {
                            this.b = (int) motionEvent.getX();
                            this.e = false;
                            this.f = true;
                        } else if (this.f) {
                            float f = this.H + x;
                            this.H = f;
                            ny0Var.b.setTranslationX(Math.max(f, 0.0f));
                            this.b = (int) motionEvent.getX();
                            ey0Var.invalidate();
                        }
                    } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.d && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
                        VelocityTracker velocityTracker2 = this.a;
                        if (velocityTracker2 == null) {
                            velocityTracker2 = VelocityTracker.obtain();
                            this.a = velocityTracker2;
                        }
                        float xVelocity = velocityTracker2.getXVelocity();
                        float yVelocity = this.a.getYVelocity();
                        if (this.H >= ny0Var.b.getMeasuredWidth() / 3.0f || (xVelocity >= 3500.0f && xVelocity >= yVelocity)) {
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.H, getMeasuredWidth());
                            ofFloat.addUpdateListener(new jy0(this, b3));
                            ofFloat.addListener(new ky0(this, b3));
                            q33 q33Var = q33.h;
                            ofFloat.setInterpolator(q33Var);
                            ofFloat.setDuration(320L);
                            ofFloat.start();
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
                            ofFloat2.addUpdateListener(new jy0(this, b2));
                            ofFloat2.setInterpolator(q33Var);
                            ofFloat2.setDuration(320L);
                            ofFloat2.start();
                        } else {
                            float max = Math.max(this.H, 0.0f);
                            this.H = max;
                            ValueAnimator ofFloat3 = ValueAnimator.ofFloat(max, 0.0f);
                            ofFloat3.addUpdateListener(new jy0(this, b));
                            ofFloat3.addListener(new ky0(this, b));
                            ofFloat3.setInterpolator(q33.f);
                            ofFloat3.setDuration(220L);
                            ofFloat3.start();
                        }
                        this.e = false;
                        this.f = false;
                        this.d = -1;
                        this.I = false;
                    }
                } else if (ny0Var.A() && motionEvent != null && ((motionEvent.getAction() == 0 || motionEvent.getAction() == 2) && !this.f && !this.e && motionEvent.getPointerCount() == 1)) {
                    this.b = (int) motionEvent.getX();
                    int y2 = (int) motionEvent.getY();
                    this.c = y2;
                    if (ny0Var.Q(this.b, y2)) {
                        ny0Var.dismiss();
                        return true;
                    }
                    this.d = motionEvent.getPointerId(0);
                    this.e = true;
                    a();
                    VelocityTracker velocityTracker3 = this.a;
                    if (velocityTracker3 != null) {
                        velocityTracker3.clear();
                    }
                } else if (ny0Var.z() && motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.d) {
                    if (this.a == null) {
                        this.a = VelocityTracker.obtain();
                    }
                    float abs = Math.abs((int) (motionEvent.getX() - this.b));
                    float y3 = ((int) motionEvent.getY()) - this.c;
                    this.a.addMovement(motionEvent);
                    if (!ny0Var.F0 && this.e && !this.f && y3 > 0.0f && y3 / 3.0f > Math.abs(abs) && Math.abs(y3) >= i) {
                        this.c = (int) motionEvent.getY();
                        this.e = false;
                        this.f = true;
                        requestDisallowInterceptTouchEvent(true);
                    } else if (this.f) {
                        float f2 = this.y + y3;
                        this.y = f2;
                        float max2 = Math.max(f2, 0.0f);
                        this.y = max2;
                        ny0Var.b.setTranslationY(Math.max(max2, 0.0f));
                        ny0Var.b0();
                        this.c = (int) motionEvent.getY();
                        ey0Var.invalidate();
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
                if ((z || !this.e) && !this.f && (ny0Var.z() || ny0Var.B(motionEvent))) {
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
        ny0 ny0Var = this.K;
        if (ny0Var.b != null && this.x > 0) {
            int i3 = ny0Var.d1;
            Paint paint2 = this.J;
            paint2.setColor(i3);
            canvas.drawRect(0.0f, (ny0Var.b.getTranslationY() + (getMeasuredHeight() - this.x)) - 1.0f, getMeasuredWidth(), ny0Var.b.getTranslationY() + getMeasuredHeight(), paint2);
        }
        int i4 = Build.VERSION.SDK_INT;
        Paint paint3 = this.s;
        if (i4 >= 26) {
            int i5 = ny0Var.H0;
            if (i5 >= 0) {
                paint3.setColor(eve.u0(i5, ny0Var.K0));
            } else {
                paint3.setColor(ny0Var.I0);
            }
        } else {
            paint3.setColor(-16777216);
        }
        if (ny0Var.r) {
            c(canvas, 1.0f);
        }
        if (paint3.getAlpha() >= 255 || !ny0Var.h) {
            super.dispatchDraw(canvas);
        } else {
            float f = 0.0f;
            if (ny0Var.s || (i4 >= 29 && ny0Var.H() > 0)) {
                f = Math.max(0.0f, ny0Var.I() - (ny0Var.b.getMeasuredHeight() - ny0Var.b.getTranslationY()));
            }
            int I = ny0Var.h ? ny0Var.I() : 0;
            canvas.save();
            canvas.clipRect(ny0Var.b.getLeft() + ny0Var.v0, ((getMeasuredHeight() - I) + f) - ny0Var.G0, ny0Var.b.getRight() - ny0Var.v0, getMeasuredHeight() + f, Region.Op.DIFFERENCE);
            super.dispatchDraw(canvas);
            canvas.restore();
        }
        if (ny0Var.n) {
            if ((getMeasuredHeight() - ny0Var.b.getY()) - ny0Var.b.getMeasuredHeight() > pm.M(48.0f)) {
                int i6 = ny0Var.d0;
                paint3.setColor(i6 >= 0 ? eve.u0(i6, ny0Var.K0) : 0);
                canvas.drawRect(ny0Var.b.getLeft() + ny0Var.v0, ny0Var.b.getY() + ny0Var.b.getMeasuredHeight(), ny0Var.b.getRight() - ny0Var.v0, getMeasuredHeight(), paint3);
                return;
            }
            return;
        }
        c(canvas, ny0Var.r ? ny0Var.E0 * 0.7f : 1.0f);
        if (ny0Var.h && (i2 = ny0Var.W) != 0 && i2 > ny0Var.V && ny0Var.X) {
            Point point2 = pm.q;
            if (point2.x > point2.y) {
                canvas.drawRect(ny0Var.b.getRight() - ny0Var.v0, ny0Var.b.getTranslationY(), ny0Var.b.getRight() + ny0Var.W, getMeasuredHeight(), paint3);
                paint = paint3;
                if (ny0Var.h && (i = ny0Var.V) != 0 && i > ny0Var.W && ny0Var.X) {
                    point = pm.q;
                    if (point.x > point.y) {
                        Paint paint4 = paint;
                        canvas.drawRect(0.0f, ny0Var.b.getTranslationY(), ny0Var.b.getLeft() + ny0Var.v0, getMeasuredHeight(), paint4);
                        paint = paint4;
                    }
                }
                if (ny0Var.b.getY() + ny0Var.b.getMeasuredHeight() >= getMeasuredHeight()) {
                    int i7 = ny0Var.d0;
                    paint.setColor(i7 >= 0 ? eve.u0(i7, ny0Var.K0) : 0);
                    canvas.drawRect(ny0Var.b.getLeft() + ny0Var.v0, ny0Var.b.getY() + ny0Var.b.getMeasuredHeight(), ny0Var.b.getRight() - ny0Var.v0, getMeasuredHeight(), paint);
                    return;
                }
                return;
            }
        }
        paint = paint3;
        if (ny0Var.h) {
            point = pm.q;
            if (point.x > point.y) {
            }
        }
        if (ny0Var.b.getY() + ny0Var.b.getMeasuredHeight() >= getMeasuredHeight()) {
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        return view instanceof CameraView ? super.drawChild(canvas, view, j) : super.drawChild(canvas, view, j);
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.n.d();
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
        ny0 ny0Var = this.K;
        if (alpha >= 255 || !ny0Var.h) {
            canvas2 = canvas;
            z = false;
        } else {
            float f = 0.0f;
            if (ny0Var.s || (Build.VERSION.SDK_INT >= 29 && ny0Var.H() > 0)) {
                f = Math.max(0.0f, ny0Var.I() - (ny0Var.b.getMeasuredHeight() - ny0Var.b.getTranslationY()));
            }
            int I = ny0Var.h ? ny0Var.I() : 0;
            canvas.save();
            canvas.clipRect(ny0Var.b.getLeft() + ny0Var.v0, ((getMeasuredHeight() - I) + f) - ny0Var.G0, ny0Var.b.getRight() - ny0Var.v0, getMeasuredHeight() + f, Region.Op.DIFFERENCE);
            canvas2 = canvas;
            z = true;
        }
        super.onDraw(canvas2);
        if (ny0Var.h && ny0Var.f != null && ny0Var.e != 0) {
            int i = ny0Var.d0;
            paint.setColor(i >= 0 ? eve.u0(i, ny0Var.K0) : 0);
            canvas2.drawRect(ny0Var.b.getLeft() + ny0Var.v0, (getMeasuredHeight() - ny0Var.e) - (ny0Var.h ? ny0Var.I() : 0), ny0Var.b.getRight() - ny0Var.v0, getMeasuredHeight() - (ny0Var.h ? ny0Var.I() : 0), paint);
        }
        ny0Var.X();
        if (z) {
            canvas2.restore();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        ny0 ny0Var = this.K;
        return (ny0Var.z() || ny0Var.B(motionEvent)) ? d(motionEvent, true) : super.onInterceptTouchEvent(motionEvent);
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
        ny0 ny0Var = this.K;
        ny0Var.Y();
        int i14 = 1;
        ny0Var.K--;
        ViewGroup viewGroup = ny0Var.b;
        byte b = 0;
        if (viewGroup != null) {
            int measuredHeight = (i13 - i2) - viewGroup.getMeasuredHeight();
            if (ny0Var.f != null) {
                i5 = ny0Var.M() + i;
                i6 = i3 - (ny0Var.f != null ? (int) (r8.getSystemWindowInsetRight() * 1.0f) : 0);
                if (ny0Var.I) {
                    measuredHeight = 0;
                } else if (!ny0Var.w) {
                    float f = measuredHeight;
                    float systemWindowInsetBottom = ny0Var.f.getSystemWindowInsetBottom();
                    int i15 = ny0.j1;
                    measuredHeight = (int) (f - ((systemWindowInsetBottom * 1.0f) - (ny0Var.h ? 0 : ny0Var.I())));
                    if (Build.VERSION.SDK_INT >= 29) {
                        measuredHeight -= ny0Var.H();
                    }
                }
            } else {
                i5 = i;
                i6 = i3;
            }
            int measuredWidth = ((i6 - i5) - ny0Var.b.getMeasuredWidth()) / 2;
            if (ny0Var.f != null) {
                measuredWidth += ny0Var.M();
            }
            if (ny0Var.R0 && ny0Var.J == null && this.w && !ny0Var.L) {
                boolean z2 = ny0Var.S0;
                ViewGroup viewGroup2 = ny0Var.b;
                if (z2) {
                    ny0Var.b.setTranslationY(!ny0Var.S0 ? r10.getBottom() - (ny0Var.b.getMeasuredHeight() + measuredHeight) : r10.getTop() - measuredHeight);
                    ny0Var.b0();
                    ny0Var.k0(ny0Var.b.getTranslationY());
                    valueAnimator = ny0Var.Q0;
                    if (valueAnimator != null) {
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(ny0Var.b.getTranslationY(), 0.0f);
                    ny0Var.Q0 = ofFloat;
                    ofFloat.addUpdateListener(new jy0(this, b));
                    ny0Var.Q0.addListener(new ky0(this, (byte) 3));
                    ny0Var.Q0.setDuration(250L).setInterpolator(kb.w);
                    ny0Var.Q0.start();
                    ny0Var.h1 = -1L;
                    ViewGroup viewGroup3 = ny0Var.b;
                    viewGroup3.layout(measuredWidth, measuredHeight, viewGroup3.getMeasuredWidth() + measuredWidth, ny0Var.b.getMeasuredHeight() + measuredHeight);
                } else {
                    ny0Var.b.setTranslationY(!ny0Var.S0 ? r10.getBottom() - (ny0Var.b.getMeasuredHeight() + measuredHeight) : r10.getTop() - measuredHeight);
                    ny0Var.b0();
                    ny0Var.k0(ny0Var.b.getTranslationY());
                    valueAnimator = ny0Var.Q0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(ny0Var.b.getTranslationY(), 0.0f);
                    ny0Var.Q0 = ofFloat2;
                    ofFloat2.addUpdateListener(new jy0(this, b));
                    ny0Var.Q0.addListener(new ky0(this, (byte) 3));
                    ny0Var.Q0.setDuration(250L).setInterpolator(kb.w);
                    ny0Var.Q0.start();
                    ny0Var.h1 = -1L;
                    ViewGroup viewGroup32 = ny0Var.b;
                    viewGroup32.layout(measuredWidth, measuredHeight, viewGroup32.getMeasuredWidth() + measuredWidth, ny0Var.b.getMeasuredHeight() + measuredHeight);
                }
            }
            if (ny0Var.h1 > 0) {
            }
            ViewGroup viewGroup322 = ny0Var.b;
            viewGroup322.layout(measuredWidth, measuredHeight, viewGroup322.getMeasuredWidth() + measuredWidth, ny0Var.b.getMeasuredHeight() + measuredHeight);
        } else {
            i5 = i;
            i6 = i3;
        }
        int childCount = getChildCount();
        int i16 = 0;
        while (i16 < childCount) {
            View childAt = getChildAt(i16);
            if (childAt.getVisibility() != 8 && childAt != ny0Var.b) {
                if (ny0Var.h) {
                    ny0Var.I();
                }
                if (!ny0Var.d0(childAt)) {
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                    int measuredWidth2 = childAt.getMeasuredWidth();
                    int measuredHeight2 = childAt.getMeasuredHeight();
                    int i17 = layoutParams.gravity;
                    if (i17 == -1) {
                        i17 = 51;
                    }
                    int i18 = i17 & jq7.w1;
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
                            if (ny0Var.f != null) {
                                i9 += ny0Var.M();
                            }
                            childAt.layout(i9, i12, measuredWidth2 + i9, measuredHeight2 + i12);
                        } else {
                            i10 = (i13 - i2) - measuredHeight2;
                            i11 = layoutParams.bottomMargin;
                        }
                        i12 = i10 - i11;
                        if (ny0Var.f != null) {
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
                    if (ny0Var.f != null) {
                    }
                    childAt.layout(i9, i12, measuredWidth2 + i9, measuredHeight2 + i12);
                }
            }
            i16++;
            i14 = 1;
        }
        if (ny0Var.K == 0 && (o1Var = ny0Var.J) != null && !ny0Var.y) {
            pm.r(o1Var);
            ny0Var.J.run();
            ny0Var.J = null;
        }
        if (ny0Var.y && ny0Var.d) {
            o1 o1Var2 = ny0Var.J;
            if (o1Var2 != null) {
                pm.r(o1Var2);
                ny0Var.J.run();
            }
            ny0Var.y = false;
        }
        this.w = false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x00ed, code lost:
    
        if (r3 > (pm.M(10.0f) + pm.n)) goto L54;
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
        ny0 ny0Var = this.K;
        int i5 = ny0Var.e;
        if (rect.bottom == 0 || rect.top == 0) {
            ny0Var.e = 0;
            i3 = 0;
        } else {
            float height = rootView.getHeight();
            if (rect.top != 0) {
                float f2 = pm.m;
                int i6 = ny0.j1;
                f = f2 * 1.0f;
            } else {
                f = 0.0f;
            }
            float f3 = height - f;
            float s1 = pm.s1(rootView);
            int i7 = ny0.j1;
            int max = Math.max(0, ((int) (f3 - (s1 * 1.0f))) - (rect.bottom - rect.top));
            ny0Var.e = max;
            if (max < pm.M(20.0f)) {
                ny0Var.e = 0;
                i3 = 0;
            } else {
                i3 = ny0Var.e;
            }
            ny0Var.U -= i3;
        }
        if (i5 != i3) {
            this.w = true;
        }
        ny0Var.d = i3 > pm.M(20.0f);
        WindowInsets windowInsets3 = ny0Var.f;
        if (windowInsets3 != null) {
            ny0Var.U = windowInsets3.getSystemWindowInsetBottom();
            ny0Var.V = ny0Var.f.getSystemWindowInsetLeft();
            ny0Var.W = ny0Var.f.getSystemWindowInsetRight();
            if (Build.VERSION.SDK_INT >= 29) {
                ny0Var.U = ny0Var.H() + ny0Var.U;
            }
            if (ny0Var.d && rect.bottom != 0 && rect.top != 0) {
                ny0Var.U -= ny0Var.e;
            }
            if (!ny0Var.h && !ny0Var.w && !ny0Var.x) {
                i4 = size2 - ny0Var.I();
                this.x = size2 - i4;
                setMeasuredDimension(size, size2);
                windowInsets = ny0Var.f;
                if (windowInsets != null && !ny0Var.w) {
                    float systemWindowInsetBottom = windowInsets.getSystemWindowInsetBottom();
                    int i8 = ny0.j1;
                    int i9 = (int) (systemWindowInsetBottom * 1.0f);
                    if (Build.VERSION.SDK_INT >= 29) {
                        i9 += ny0Var.H();
                    }
                    if (ny0Var.x) {
                    }
                    size2 -= i9;
                }
                int i10 = size2;
                windowInsets2 = ny0Var.f;
                if (windowInsets2 != null) {
                    size -= ny0Var.M() + (windowInsets2 != null ? (int) (windowInsets2.getSystemWindowInsetRight() * 1.0f) : 0);
                }
                int i11 = size;
                ny0Var.L0 = i11 >= i10;
                viewGroup = ny0Var.b;
                if (viewGroup != null) {
                    if (ny0Var.X) {
                        viewGroup.measure(View.MeasureSpec.makeMeasureSpec((ny0Var.v0 << 1) + i11, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i10, TLObject.FLAG_31));
                    } else {
                        if (pm.S1()) {
                            float M = pm.M(500.0f);
                            Point point = pm.q;
                            makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(((int) Math.min(M, Math.min(point.x, point.y) * 0.8f)) + (ny0Var.v0 << 1), TLObject.FLAG_30);
                        } else {
                            makeMeasureSpec = View.MeasureSpec.makeMeasureSpec((ny0Var.L0 ? i11 : (int) Math.max(i11 * 0.8f, Math.min(pm.M(480.0f), i11))) + (ny0Var.v0 << 1), TLObject.FLAG_30);
                        }
                        ny0Var.b.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(i10, TLObject.FLAG_31));
                    }
                }
                childCount = getChildCount();
                for (int i12 = 0; i12 < childCount; i12++) {
                    View childAt = getChildAt(i12);
                    if (childAt.getVisibility() != 8 && childAt != ny0Var.b) {
                        if (childAt instanceof qv5) {
                            measureChildWithMargins(childAt, View.MeasureSpec.makeMeasureSpec(i11, TLObject.FLAG_30), 0, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30), 0);
                        } else if (!ny0Var.e0(childAt)) {
                            measureChildWithMargins(childAt, View.MeasureSpec.makeMeasureSpec(i11, TLObject.FLAG_30), 0, View.MeasureSpec.makeMeasureSpec(i10, TLObject.FLAG_30), 0);
                        }
                    }
                }
            }
        }
        i4 = size2;
        this.x = size2 - i4;
        setMeasuredDimension(size, size2);
        windowInsets = ny0Var.f;
        if (windowInsets != null) {
            float systemWindowInsetBottom2 = windowInsets.getSystemWindowInsetBottom();
            int i82 = ny0.j1;
            int i92 = (int) (systemWindowInsetBottom2 * 1.0f);
            if (Build.VERSION.SDK_INT >= 29) {
            }
            if (ny0Var.x) {
            }
            size2 -= i92;
        }
        int i102 = size2;
        windowInsets2 = ny0Var.f;
        if (windowInsets2 != null) {
        }
        int i112 = size;
        ny0Var.L0 = i112 >= i102;
        viewGroup = ny0Var.b;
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
        ny0 ny0Var = this.K;
        if (ny0Var.L || !ny0Var.s0) {
            return;
        }
        a();
        float translationY = ny0Var.b.getTranslationY();
        if (translationY <= 0.0f || i2 <= 0) {
            return;
        }
        float f = translationY - i2;
        iArr[1] = i2;
        ny0Var.b.setTranslationY(f >= 0.0f ? f : 0.0f);
        ny0Var.b0();
        ny0Var.c.invalidate();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        ny0 ny0Var = this.K;
        if (ny0Var.L || !ny0Var.s0) {
            return;
        }
        a();
        if (i4 != 0) {
            float translationY = ny0Var.b.getTranslationY() - i4;
            if (translationY < 0.0f) {
                translationY = 0.0f;
            }
            ny0Var.b.setTranslationY(translationY);
            ny0Var.b0();
            ny0Var.c.invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        this.n.b = i;
        ny0 ny0Var = this.K;
        if (ny0Var.L || !ny0Var.s0) {
            return;
        }
        a();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        ny0 ny0Var = this.K;
        return !ny0Var.L && ny0Var.s0 && i == 2 && !ny0Var.z();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        this.n.b = 0;
        ny0 ny0Var = this.K;
        if (ny0Var.L || !ny0Var.s0) {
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

    @Override // xue
    public final void updateColors() {
        ny0 ny0Var = this.K;
        try {
            int i = ny0.j1;
            ny0Var.y0();
        } catch (Exception e) {
            xc4.g(e, true);
        }
        ny0Var.m0();
    }
}
