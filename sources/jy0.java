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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public abstract class jy0 extends FrameLayout implements ptb {
    public float E;
    public boolean F;
    public final Paint G;
    public final /* synthetic */ ly0 H;
    public VelocityTracker a;
    public int b;
    public int c;
    public int d;
    public boolean e;
    public boolean f;
    public AnimatorSet h;
    public final w59 n;
    public final Rect r;
    public final Paint s;
    public boolean w;
    public int x;
    public float y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jy0(ly0 ly0Var, Context context) {
        super(context);
        this.H = ly0Var;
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
        this.n = new w59((byte) 3);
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

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
        this.H.x(hashSet);
    }

    public final void b(float f, float f2) {
        ly0 ly0Var = this.H;
        byte b = 0;
        if ((ly0Var.b.getTranslationY() >= pl.b1(false, 0.8f) || (f2 >= 3500.0f && Math.abs(f2) >= Math.abs(f))) && (f2 >= 0.0f || Math.abs(f2) < 3500.0f)) {
            ly0Var.dismiss();
            return;
        }
        this.e = false;
        this.h = new AnimatorSet();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new hy0(this, (byte) 4));
        this.h.playTogether(ObjectAnimator.ofFloat(ly0Var.b, "translationY", 0.0f), ofFloat);
        this.h.setDuration((int) ((Math.max(0.0f, r1) / pl.b1(false, 0.8f)) * 250.0f));
        this.h.setInterpolator(k63.f);
        this.h.addListener(new iy0(this, b));
        es7.e().k(es7.j1, 512);
        this.h.start();
    }

    public final void c(Canvas canvas, float f) {
        int i = Build.VERSION.SDK_INT;
        Paint paint = this.s;
        ly0 ly0Var = this.H;
        if (i >= 26) {
            int i2 = ly0Var.E0;
            if (i2 >= 0) {
                paint.setColor(wtb.v0(i2, ly0Var.H0));
            } else {
                paint.setColor(ly0Var.F0);
            }
        } else {
            paint.setColor(-16777216);
        }
        if (!ly0Var.T0 || ly0Var.b.getVisibility() == 0) {
            boolean z = ly0Var.h;
            float f2 = 0.0f;
            if ((!z || ly0Var.R == 0) && ly0Var.D0 == 0.0f) {
                return;
            }
            int K = z ? ly0Var.K() : 0;
            float max = (ly0Var.s || (i >= 29 && ly0Var.J() > 0)) ? ly0Var.r ? Math.max(0.0f, Math.min(K - ly0Var.D0, ly0Var.b.getTranslationY())) : Math.max(0.0f, ly0Var.K() - (ly0Var.b.getMeasuredHeight() - ly0Var.b.getTranslationY())) : 0.0f;
            int alpha = paint.getAlpha();
            if (ly0Var.T0) {
                f *= ly0Var.b.getAlpha();
            }
            boolean z2 = ly0Var.T0;
            ViewGroup viewGroup = ly0Var.b;
            int x = z2 ? (int) viewGroup.getX() : viewGroup.getLeft();
            if (f < 1.0f) {
                paint.setAlpha((int) (alpha * f));
            }
            canvas.drawRect(ly0Var.s0 + x, ((getMeasuredHeight() - K) + max) - ly0Var.D0, ly0Var.b.getRight() - ly0Var.s0, getMeasuredHeight() + max, paint);
            paint.setAlpha(alpha);
            int i3 = ly0Var.d1;
            if (i3 != 0) {
                paint.setColor(i3);
                int alpha2 = paint.getAlpha();
                float R0 = pl.R0(K);
                if (f < 1.0f) {
                    paint.setAlpha((int) (alpha2 * f * R0));
                } else {
                    f2 = max;
                }
                if (paint.getAlpha() > 0) {
                    canvas.drawRect(x + ly0Var.s0, ((getMeasuredHeight() - K) + f2) - ly0Var.D0, ly0Var.b.getRight() - ly0Var.s0, getMeasuredHeight() + f2, paint);
                }
                paint.setAlpha(alpha2);
            }
        }
    }

    public final boolean d(MotionEvent motionEvent, boolean z) {
        ly0 ly0Var = this.H;
        cy0 cy0Var = ly0Var.c;
        int i = ly0Var.h0;
        if (!ly0Var.I) {
            byte b = 1;
            if (!ly0Var.Z(motionEvent)) {
                byte b2 = 3;
                byte b3 = 2;
                if (ly0Var.C(motionEvent) || this.F) {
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
                        if (!ly0Var.C0 && this.e && !this.f && x > 0.0f && x / 3.0f > Math.abs(y) && Math.abs(x) >= i) {
                            this.b = (int) motionEvent.getX();
                            this.e = false;
                            this.f = true;
                        } else if (this.f) {
                            float f = this.E + x;
                            this.E = f;
                            ly0Var.b.setTranslationX(Math.max(f, 0.0f));
                            this.b = (int) motionEvent.getX();
                            cy0Var.invalidate();
                        }
                    } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.d && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
                        VelocityTracker velocityTracker2 = this.a;
                        if (velocityTracker2 == null) {
                            velocityTracker2 = VelocityTracker.obtain();
                            this.a = velocityTracker2;
                        }
                        float xVelocity = velocityTracker2.getXVelocity();
                        float yVelocity = this.a.getYVelocity();
                        if (this.E >= ly0Var.b.getMeasuredWidth() / 3.0f || (xVelocity >= 3500.0f && xVelocity >= yVelocity)) {
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.E, getMeasuredWidth());
                            ofFloat.addUpdateListener(new hy0(this, b3));
                            ofFloat.addListener(new iy0(this, b3));
                            k63 k63Var = k63.h;
                            ofFloat.setInterpolator(k63Var);
                            ofFloat.setDuration(320L);
                            ofFloat.start();
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
                            ofFloat2.addUpdateListener(new hy0(this, b2));
                            ofFloat2.setInterpolator(k63Var);
                            ofFloat2.setDuration(320L);
                            ofFloat2.start();
                        } else {
                            float max = Math.max(this.E, 0.0f);
                            this.E = max;
                            ValueAnimator ofFloat3 = ValueAnimator.ofFloat(max, 0.0f);
                            ofFloat3.addUpdateListener(new hy0(this, b));
                            ofFloat3.addListener(new iy0(this, b));
                            ofFloat3.setInterpolator(k63.f);
                            ofFloat3.setDuration(220L);
                            ofFloat3.start();
                        }
                        this.e = false;
                        this.f = false;
                        this.d = -1;
                        this.F = false;
                    }
                } else if (ly0Var.A() && motionEvent != null && ((motionEvent.getAction() == 0 || motionEvent.getAction() == 2) && !this.f && !this.e && motionEvent.getPointerCount() == 1)) {
                    this.b = (int) motionEvent.getX();
                    int y2 = (int) motionEvent.getY();
                    this.c = y2;
                    if (ly0Var.R(this.b, y2)) {
                        ly0Var.dismiss();
                        return true;
                    }
                    this.d = motionEvent.getPointerId(0);
                    this.e = true;
                    a();
                    VelocityTracker velocityTracker3 = this.a;
                    if (velocityTracker3 != null) {
                        velocityTracker3.clear();
                    }
                } else if (ly0Var.z() && motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.d) {
                    if (this.a == null) {
                        this.a = VelocityTracker.obtain();
                    }
                    float abs = Math.abs((int) (motionEvent.getX() - this.b));
                    float y3 = ((int) motionEvent.getY()) - this.c;
                    this.a.addMovement(motionEvent);
                    if (!ly0Var.C0 && this.e && !this.f && y3 > 0.0f && y3 / 3.0f > Math.abs(abs) && Math.abs(y3) >= i) {
                        this.c = (int) motionEvent.getY();
                        this.e = false;
                        this.f = true;
                        requestDisallowInterceptTouchEvent(true);
                    } else if (this.f) {
                        float f2 = this.y + y3;
                        this.y = f2;
                        float max2 = Math.max(f2, 0.0f);
                        this.y = max2;
                        ly0Var.b.setTranslationY(Math.max(max2, 0.0f));
                        ly0Var.b0();
                        this.c = (int) motionEvent.getY();
                        cy0Var.invalidate();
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
                if ((z || !this.e) && !this.f && (ly0Var.z() || ly0Var.C(motionEvent))) {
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
        ly0 ly0Var = this.H;
        if (ly0Var.b != null && this.x > 0) {
            int i3 = ly0Var.a1;
            Paint paint2 = this.G;
            paint2.setColor(i3);
            canvas.drawRect(0.0f, (ly0Var.b.getTranslationY() + (getMeasuredHeight() - this.x)) - 1.0f, getMeasuredWidth(), ly0Var.b.getTranslationY() + getMeasuredHeight(), paint2);
        }
        int i4 = Build.VERSION.SDK_INT;
        Paint paint3 = this.s;
        if (i4 >= 26) {
            int i5 = ly0Var.E0;
            if (i5 >= 0) {
                paint3.setColor(wtb.v0(i5, ly0Var.H0));
            } else {
                paint3.setColor(ly0Var.F0);
            }
        } else {
            paint3.setColor(-16777216);
        }
        if (ly0Var.r) {
            c(canvas, 1.0f);
        }
        if (paint3.getAlpha() >= 255 || !ly0Var.h) {
            super.dispatchDraw(canvas);
        } else {
            float f = 0.0f;
            if (ly0Var.s || (i4 >= 29 && ly0Var.J() > 0)) {
                f = Math.max(0.0f, ly0Var.K() - (ly0Var.b.getMeasuredHeight() - ly0Var.b.getTranslationY()));
            }
            int K = ly0Var.h ? ly0Var.K() : 0;
            canvas.save();
            canvas.clipRect(ly0Var.b.getLeft() + ly0Var.s0, ((getMeasuredHeight() - K) + f) - ly0Var.D0, ly0Var.b.getRight() - ly0Var.s0, getMeasuredHeight() + f, Region.Op.DIFFERENCE);
            super.dispatchDraw(canvas);
            canvas.restore();
        }
        if (ly0Var.n) {
            if ((getMeasuredHeight() - ly0Var.b.getY()) - ly0Var.b.getMeasuredHeight() > pl.M(48.0f)) {
                int i6 = ly0Var.a0;
                paint3.setColor(i6 >= 0 ? wtb.v0(i6, ly0Var.H0) : 0);
                canvas.drawRect(ly0Var.b.getLeft() + ly0Var.s0, ly0Var.b.getY() + ly0Var.b.getMeasuredHeight(), ly0Var.b.getRight() - ly0Var.s0, getMeasuredHeight(), paint3);
                return;
            }
            return;
        }
        c(canvas, ly0Var.r ? ly0Var.B0 * 0.7f : 1.0f);
        if (ly0Var.h && (i2 = ly0Var.T) != 0 && i2 > ly0Var.S && ly0Var.U) {
            Point point2 = pl.q;
            if (point2.x > point2.y) {
                canvas.drawRect(ly0Var.b.getRight() - ly0Var.s0, ly0Var.b.getTranslationY(), ly0Var.b.getRight() + ly0Var.T, getMeasuredHeight(), paint3);
                paint = paint3;
                if (ly0Var.h && (i = ly0Var.S) != 0 && i > ly0Var.T && ly0Var.U) {
                    point = pl.q;
                    if (point.x > point.y) {
                        Paint paint4 = paint;
                        canvas.drawRect(0.0f, ly0Var.b.getTranslationY(), ly0Var.b.getLeft() + ly0Var.s0, getMeasuredHeight(), paint4);
                        paint = paint4;
                    }
                }
                if (ly0Var.b.getY() + ly0Var.b.getMeasuredHeight() >= getMeasuredHeight()) {
                    int i7 = ly0Var.a0;
                    paint.setColor(i7 >= 0 ? wtb.v0(i7, ly0Var.H0) : 0);
                    canvas.drawRect(ly0Var.b.getLeft() + ly0Var.s0, ly0Var.b.getY() + ly0Var.b.getMeasuredHeight(), ly0Var.b.getRight() - ly0Var.s0, getMeasuredHeight(), paint);
                    return;
                }
                return;
            }
        }
        paint = paint3;
        if (ly0Var.h) {
            point = pl.q;
            if (point.x > point.y) {
            }
        }
        if (ly0Var.b.getY() + ly0Var.b.getMeasuredHeight() >= getMeasuredHeight()) {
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
        ly0 ly0Var = this.H;
        if (alpha >= 255 || !ly0Var.h) {
            canvas2 = canvas;
            z = false;
        } else {
            float f = 0.0f;
            if (ly0Var.s || (Build.VERSION.SDK_INT >= 29 && ly0Var.J() > 0)) {
                f = Math.max(0.0f, ly0Var.K() - (ly0Var.b.getMeasuredHeight() - ly0Var.b.getTranslationY()));
            }
            int K = ly0Var.h ? ly0Var.K() : 0;
            canvas.save();
            canvas.clipRect(ly0Var.b.getLeft() + ly0Var.s0, ((getMeasuredHeight() - K) + f) - ly0Var.D0, ly0Var.b.getRight() - ly0Var.s0, getMeasuredHeight() + f, Region.Op.DIFFERENCE);
            canvas2 = canvas;
            z = true;
        }
        super.onDraw(canvas2);
        if (ly0Var.h && ly0Var.f != null && ly0Var.e != 0) {
            int i = ly0Var.a0;
            paint.setColor(i >= 0 ? wtb.v0(i, ly0Var.H0) : 0);
            canvas2.drawRect(ly0Var.b.getLeft() + ly0Var.s0, (getMeasuredHeight() - ly0Var.e) - (ly0Var.h ? ly0Var.K() : 0), ly0Var.b.getRight() - ly0Var.s0, getMeasuredHeight() - (ly0Var.h ? ly0Var.K() : 0), paint);
        }
        ly0Var.X();
        if (z) {
            canvas2.restore();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        ly0 ly0Var = this.H;
        return (ly0Var.z() || ly0Var.C(motionEvent)) ? d(motionEvent, true) : super.onInterceptTouchEvent(motionEvent);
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
        ly0 ly0Var = this.H;
        ly0Var.Y();
        int i14 = 1;
        ly0Var.H--;
        ViewGroup viewGroup = ly0Var.b;
        byte b = 0;
        if (viewGroup != null) {
            int measuredHeight = (i13 - i2) - viewGroup.getMeasuredHeight();
            if (ly0Var.f != null) {
                i5 = ly0Var.M() + i;
                i6 = i3 - (ly0Var.f != null ? (int) (r8.getSystemWindowInsetRight() * 1.0f) : 0);
                if (ly0Var.F) {
                    measuredHeight = 0;
                } else if (!ly0Var.w) {
                    float f = measuredHeight;
                    float systemWindowInsetBottom = ly0Var.f.getSystemWindowInsetBottom();
                    int i15 = ly0.g1;
                    measuredHeight = (int) (f - ((systemWindowInsetBottom * 1.0f) - (ly0Var.h ? 0 : ly0Var.K())));
                    if (Build.VERSION.SDK_INT >= 29) {
                        measuredHeight -= ly0Var.J();
                    }
                }
            } else {
                i5 = i;
                i6 = i3;
            }
            int measuredWidth = ((i6 - i5) - ly0Var.b.getMeasuredWidth()) / 2;
            if (ly0Var.f != null) {
                measuredWidth += ly0Var.M();
            }
            if (ly0Var.O0 && ly0Var.G == null && this.w && !ly0Var.I) {
                boolean z2 = ly0Var.P0;
                ViewGroup viewGroup2 = ly0Var.b;
                if (z2) {
                    ly0Var.b.setTranslationY(!ly0Var.P0 ? r10.getBottom() - (ly0Var.b.getMeasuredHeight() + measuredHeight) : r10.getTop() - measuredHeight);
                    ly0Var.b0();
                    ly0Var.j0(ly0Var.b.getTranslationY());
                    valueAnimator = ly0Var.N0;
                    if (valueAnimator != null) {
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(ly0Var.b.getTranslationY(), 0.0f);
                    ly0Var.N0 = ofFloat;
                    ofFloat.addUpdateListener(new hy0(this, b));
                    ly0Var.N0.addListener(new iy0(this, (byte) 3));
                    ly0Var.N0.setDuration(250L).setInterpolator(hb.w);
                    ly0Var.N0.start();
                    ly0Var.e1 = -1L;
                    ViewGroup viewGroup3 = ly0Var.b;
                    viewGroup3.layout(measuredWidth, measuredHeight, viewGroup3.getMeasuredWidth() + measuredWidth, ly0Var.b.getMeasuredHeight() + measuredHeight);
                } else {
                    ly0Var.b.setTranslationY(!ly0Var.P0 ? r10.getBottom() - (ly0Var.b.getMeasuredHeight() + measuredHeight) : r10.getTop() - measuredHeight);
                    ly0Var.b0();
                    ly0Var.j0(ly0Var.b.getTranslationY());
                    valueAnimator = ly0Var.N0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(ly0Var.b.getTranslationY(), 0.0f);
                    ly0Var.N0 = ofFloat2;
                    ofFloat2.addUpdateListener(new hy0(this, b));
                    ly0Var.N0.addListener(new iy0(this, (byte) 3));
                    ly0Var.N0.setDuration(250L).setInterpolator(hb.w);
                    ly0Var.N0.start();
                    ly0Var.e1 = -1L;
                    ViewGroup viewGroup32 = ly0Var.b;
                    viewGroup32.layout(measuredWidth, measuredHeight, viewGroup32.getMeasuredWidth() + measuredWidth, ly0Var.b.getMeasuredHeight() + measuredHeight);
                }
            }
            if (ly0Var.e1 > 0) {
            }
            ViewGroup viewGroup322 = ly0Var.b;
            viewGroup322.layout(measuredWidth, measuredHeight, viewGroup322.getMeasuredWidth() + measuredWidth, ly0Var.b.getMeasuredHeight() + measuredHeight);
        } else {
            i5 = i;
            i6 = i3;
        }
        int childCount = getChildCount();
        int i16 = 0;
        while (i16 < childCount) {
            View childAt = getChildAt(i16);
            if (childAt.getVisibility() != 8 && childAt != ly0Var.b) {
                if (ly0Var.h) {
                    ly0Var.K();
                }
                if (!ly0Var.d0(childAt)) {
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                    int measuredWidth2 = childAt.getMeasuredWidth();
                    int measuredHeight2 = childAt.getMeasuredHeight();
                    int i17 = layoutParams.gravity;
                    if (i17 == -1) {
                        i17 = 51;
                    }
                    int i18 = i17 & es7.w1;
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
                            if (ly0Var.f != null) {
                                i9 += ly0Var.M();
                            }
                            childAt.layout(i9, i12, measuredWidth2 + i9, measuredHeight2 + i12);
                        } else {
                            i10 = (i13 - i2) - measuredHeight2;
                            i11 = layoutParams.bottomMargin;
                        }
                        i12 = i10 - i11;
                        if (ly0Var.f != null) {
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
                    if (ly0Var.f != null) {
                    }
                    childAt.layout(i9, i12, measuredWidth2 + i9, measuredHeight2 + i12);
                }
            }
            i16++;
            i14 = 1;
        }
        if (ly0Var.H == 0 && (p1Var = ly0Var.G) != null && !ly0Var.y) {
            pl.r(p1Var);
            ly0Var.G.run();
            ly0Var.G = null;
        }
        if (ly0Var.y && ly0Var.d) {
            p1 p1Var2 = ly0Var.G;
            if (p1Var2 != null) {
                pl.r(p1Var2);
                ly0Var.G.run();
            }
            ly0Var.y = false;
        }
        this.w = false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x00ed, code lost:
    
        if (r3 > (pl.M(10.0f) + pl.n)) goto L54;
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
        ly0 ly0Var = this.H;
        int i5 = ly0Var.e;
        if (rect.bottom == 0 || rect.top == 0) {
            ly0Var.e = 0;
            i3 = 0;
        } else {
            float height = rootView.getHeight();
            if (rect.top != 0) {
                float f2 = pl.m;
                int i6 = ly0.g1;
                f = f2 * 1.0f;
            } else {
                f = 0.0f;
            }
            float f3 = height - f;
            float q1 = pl.q1(rootView);
            int i7 = ly0.g1;
            int max = Math.max(0, ((int) (f3 - (q1 * 1.0f))) - (rect.bottom - rect.top));
            ly0Var.e = max;
            if (max < pl.M(20.0f)) {
                ly0Var.e = 0;
                i3 = 0;
            } else {
                i3 = ly0Var.e;
            }
            ly0Var.R -= i3;
        }
        if (i5 != i3) {
            this.w = true;
        }
        ly0Var.d = i3 > pl.M(20.0f);
        WindowInsets windowInsets3 = ly0Var.f;
        if (windowInsets3 != null) {
            ly0Var.R = windowInsets3.getSystemWindowInsetBottom();
            ly0Var.S = ly0Var.f.getSystemWindowInsetLeft();
            ly0Var.T = ly0Var.f.getSystemWindowInsetRight();
            if (Build.VERSION.SDK_INT >= 29) {
                ly0Var.R = ly0Var.J() + ly0Var.R;
            }
            if (ly0Var.d && rect.bottom != 0 && rect.top != 0) {
                ly0Var.R -= ly0Var.e;
            }
            if (!ly0Var.h && !ly0Var.w && !ly0Var.x) {
                i4 = size2 - ly0Var.K();
                this.x = size2 - i4;
                setMeasuredDimension(size, size2);
                windowInsets = ly0Var.f;
                if (windowInsets != null && !ly0Var.w) {
                    float systemWindowInsetBottom = windowInsets.getSystemWindowInsetBottom();
                    int i8 = ly0.g1;
                    int i9 = (int) (systemWindowInsetBottom * 1.0f);
                    if (Build.VERSION.SDK_INT >= 29) {
                        i9 += ly0Var.J();
                    }
                    if (ly0Var.x) {
                    }
                    size2 -= i9;
                }
                int i10 = size2;
                windowInsets2 = ly0Var.f;
                if (windowInsets2 != null) {
                    size -= ly0Var.M() + (windowInsets2 != null ? (int) (windowInsets2.getSystemWindowInsetRight() * 1.0f) : 0);
                }
                int i11 = size;
                ly0Var.I0 = i11 >= i10;
                viewGroup = ly0Var.b;
                if (viewGroup != null) {
                    if (ly0Var.U) {
                        viewGroup.measure(View.MeasureSpec.makeMeasureSpec((ly0Var.s0 << 1) + i11, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i10, TLObject.FLAG_31));
                    } else {
                        if (pl.Q1()) {
                            float M = pl.M(500.0f);
                            Point point = pl.q;
                            makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(((int) Math.min(M, Math.min(point.x, point.y) * 0.8f)) + (ly0Var.s0 << 1), TLObject.FLAG_30);
                        } else {
                            makeMeasureSpec = View.MeasureSpec.makeMeasureSpec((ly0Var.I0 ? i11 : (int) Math.max(i11 * 0.8f, Math.min(pl.M(480.0f), i11))) + (ly0Var.s0 << 1), TLObject.FLAG_30);
                        }
                        ly0Var.b.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(i10, TLObject.FLAG_31));
                    }
                }
                childCount = getChildCount();
                for (int i12 = 0; i12 < childCount; i12++) {
                    View childAt = getChildAt(i12);
                    if (childAt.getVisibility() != 8 && childAt != ly0Var.b) {
                        if (childAt instanceof zx5) {
                            measureChildWithMargins(childAt, View.MeasureSpec.makeMeasureSpec(i11, TLObject.FLAG_30), 0, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30), 0);
                        } else if (!ly0Var.e0(childAt)) {
                            measureChildWithMargins(childAt, View.MeasureSpec.makeMeasureSpec(i11, TLObject.FLAG_30), 0, View.MeasureSpec.makeMeasureSpec(i10, TLObject.FLAG_30), 0);
                        }
                    }
                }
            }
        }
        i4 = size2;
        this.x = size2 - i4;
        setMeasuredDimension(size, size2);
        windowInsets = ly0Var.f;
        if (windowInsets != null) {
            float systemWindowInsetBottom2 = windowInsets.getSystemWindowInsetBottom();
            int i82 = ly0.g1;
            int i92 = (int) (systemWindowInsetBottom2 * 1.0f);
            if (Build.VERSION.SDK_INT >= 29) {
            }
            if (ly0Var.x) {
            }
            size2 -= i92;
        }
        int i102 = size2;
        windowInsets2 = ly0Var.f;
        if (windowInsets2 != null) {
        }
        int i112 = size;
        ly0Var.I0 = i112 >= i102;
        viewGroup = ly0Var.b;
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
        ly0 ly0Var = this.H;
        if (ly0Var.I || !ly0Var.p0) {
            return;
        }
        a();
        float translationY = ly0Var.b.getTranslationY();
        if (translationY <= 0.0f || i2 <= 0) {
            return;
        }
        float f = translationY - i2;
        iArr[1] = i2;
        ly0Var.b.setTranslationY(f >= 0.0f ? f : 0.0f);
        ly0Var.b0();
        ly0Var.c.invalidate();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        ly0 ly0Var = this.H;
        if (ly0Var.I || !ly0Var.p0) {
            return;
        }
        a();
        if (i4 != 0) {
            float translationY = ly0Var.b.getTranslationY() - i4;
            if (translationY < 0.0f) {
                translationY = 0.0f;
            }
            ly0Var.b.setTranslationY(translationY);
            ly0Var.b0();
            ly0Var.c.invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        this.n.b = i;
        ly0 ly0Var = this.H;
        if (ly0Var.I || !ly0Var.p0) {
            return;
        }
        a();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        ly0 ly0Var = this.H;
        return !ly0Var.I && ly0Var.p0 && i == 2 && !ly0Var.z();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        this.n.b = 0;
        ly0 ly0Var = this.H;
        if (ly0Var.I || !ly0Var.p0) {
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

    @Override // ptb
    public final void updateColors() {
        ly0 ly0Var = this.H;
        try {
            int i = ly0.g1;
            ly0Var.x0();
        } catch (Exception e) {
            ve4.g(e, true);
        }
        ly0Var.l0();
    }
}
