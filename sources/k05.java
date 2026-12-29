// default package

import android.content.Context;
import android.graphics.Point;
import android.os.Build;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class k05 {
    public static final int x;
    public static final int y;
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final c1 f;
    public final j05 g;
    public i05 h;
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean l;
    public boolean m;
    public MotionEvent n;
    public MotionEvent o;
    public MotionEvent p;
    public boolean q;
    public float r;
    public float s;
    public float t;
    public float u;
    public boolean v;
    public VelocityTracker w;

    static {
        ViewConfiguration.getLongPressTimeout();
        x = ViewConfiguration.getTapTimeout();
        y = ViewConfiguration.getDoubleTapTimeout();
    }

    public k05(Context context, j05 j05Var) {
        int scaledTouchSlop;
        int i;
        int i2;
        this.f = new c1(this, (byte) 4);
        this.g = j05Var;
        if (j05Var instanceof i05) {
            this.h = (i05) j05Var;
        }
        this.v = true;
        if (context == null) {
            i = ViewConfiguration.getTouchSlop();
            this.d = ViewConfiguration.getMinimumFlingVelocity();
            this.e = ViewConfiguration.getMaximumFlingVelocity();
            i2 = 100;
            scaledTouchSlop = i;
        } else {
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            int scaledTouchSlop2 = viewConfiguration.getScaledTouchSlop();
            scaledTouchSlop = viewConfiguration.getScaledTouchSlop();
            int scaledDoubleTapSlop = viewConfiguration.getScaledDoubleTapSlop();
            this.d = viewConfiguration.getScaledMinimumFlingVelocity();
            this.e = viewConfiguration.getScaledMaximumFlingVelocity();
            i = scaledTouchSlop2;
            i2 = scaledDoubleTapSlop;
        }
        this.a = i * i;
        this.b = scaledTouchSlop * scaledTouchSlop;
        this.c = i2 * i2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:187:0x0411, code lost:
    
        if (java.lang.Math.sqrt(java.lang.Math.pow(((r2.y + nm.m) / 2.0f) - r4.getY(), 2.0d) + java.lang.Math.pow((r2.x / 2.0f) - r4.getX(), 2.0d)) < nm.M(40.0f)) goto L233;
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x046d, code lost:
    
        if (r2 > r5) goto L224;
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x047a, code lost:
    
        if (r4 > r5) goto L229;
     */
    /* JADX WARN: Removed duplicated region for block: B:204:0x04ab  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x04c2  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0366  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(MotionEvent motionEvent) {
        boolean z;
        MotionEvent motionEvent2;
        MotionEvent motionEvent3;
        long j;
        long j2;
        boolean z2;
        boolean z3;
        MotionEvent motionEvent4;
        boolean z4;
        pm8 pm8Var;
        dc7 dc7Var;
        pm8 pm8Var2;
        i05 i05Var;
        boolean z5;
        boolean onScroll;
        int i;
        int i2;
        boolean z6;
        int action = motionEvent.getAction();
        MotionEvent motionEvent5 = this.o;
        if (motionEvent5 != null) {
            motionEvent5.recycle();
        }
        this.o = MotionEvent.obtain(motionEvent);
        VelocityTracker velocityTracker = this.w;
        if (velocityTracker == null) {
            velocityTracker = VelocityTracker.obtain();
            this.w = velocityTracker;
        }
        velocityTracker.addMovement(motionEvent);
        int i3 = action & ex7.d4;
        boolean z7 = i3 == 6;
        int actionIndex = z7 ? motionEvent.getActionIndex() : -1;
        int pointerCount = motionEvent.getPointerCount();
        float f = 0.0f;
        float f2 = 0.0f;
        for (int i4 = 0; i4 < pointerCount; i4++) {
            if (actionIndex != i4) {
                f += motionEvent.getX(i4);
                f2 += motionEvent.getY(i4);
            }
        }
        float f3 = z7 ? pointerCount - 1 : pointerCount;
        float f4 = f / f3;
        float f5 = f2 / f3;
        j05 j05Var = this.g;
        c1 c1Var = this.f;
        if (i3 != 0) {
            int i5 = this.e;
            if (i3 == 1) {
                boolean z8 = false;
                this.i = false;
                j05Var.f0();
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                if (!this.q) {
                    if (this.k) {
                        c1Var.removeMessages(3);
                        this.k = false;
                    } else if (this.l) {
                        boolean onSingleTapUp = j05Var.onSingleTapUp(motionEvent);
                        if (this.j && (i05Var = this.h) != null) {
                            ((PhotoViewer) i05Var).g1(motionEvent);
                        }
                        z8 = onSingleTapUp;
                    } else {
                        VelocityTracker velocityTracker2 = this.w;
                        int pointerId = motionEvent.getPointerId(0);
                        velocityTracker2.computeCurrentVelocity(1000, i5);
                        float yVelocity = velocityTracker2.getYVelocity(pointerId);
                        float xVelocity = velocityTracker2.getXVelocity(pointerId);
                        float abs = Math.abs(yVelocity);
                        int i6 = this.d;
                        if (abs > i6 || Math.abs(xVelocity) > i6) {
                            z8 = j05Var.onFling(this.n, motionEvent, xVelocity, yVelocity);
                        }
                    }
                    z8 = false;
                }
                MotionEvent motionEvent6 = this.p;
                if (motionEvent6 != null) {
                    motionEvent6.recycle();
                }
                this.p = obtain;
                VelocityTracker velocityTracker3 = this.w;
                if (velocityTracker3 != null) {
                    velocityTracker3.recycle();
                    this.w = null;
                }
                this.q = false;
                this.j = false;
                c1Var.removeMessages(1);
                c1Var.removeMessages(2);
                return z8;
            }
            if (i3 != 2) {
                if (i3 == 3) {
                    c1Var.removeMessages(1);
                    c1Var.removeMessages(2);
                    c1Var.removeMessages(3);
                    this.w.recycle();
                    this.w = null;
                    this.q = false;
                    this.i = false;
                    this.l = false;
                    this.m = false;
                    this.j = false;
                    this.k = false;
                    return false;
                }
                if (i3 == 5) {
                    this.r = f4;
                    this.t = f4;
                    this.s = f5;
                    this.u = f5;
                    c1Var.removeMessages(1);
                    c1Var.removeMessages(2);
                    c1Var.removeMessages(3);
                    this.q = false;
                    this.l = false;
                    this.m = false;
                    this.j = false;
                    this.k = false;
                    return false;
                }
                if (i3 == 6) {
                    this.r = f4;
                    this.t = f4;
                    this.s = f5;
                    this.u = f5;
                    this.w.computeCurrentVelocity(1000, i5);
                    int actionIndex2 = motionEvent.getActionIndex();
                    int pointerId2 = motionEvent.getPointerId(actionIndex2);
                    float xVelocity2 = this.w.getXVelocity(pointerId2);
                    float yVelocity2 = this.w.getYVelocity(pointerId2);
                    for (int i7 = 0; i7 < pointerCount; i7++) {
                        if (i7 != actionIndex2) {
                            int pointerId3 = motionEvent.getPointerId(i7);
                            if ((this.w.getYVelocity(pointerId3) * yVelocity2) + (this.w.getXVelocity(pointerId3) * xVelocity2) < 0.0f) {
                                this.w.clear();
                                return false;
                            }
                        }
                    }
                }
            } else if (!this.k) {
                int i8 = Build.VERSION.SDK_INT;
                int classification = i8 >= 29 ? motionEvent.getClassification() : 0;
                boolean hasMessages = c1Var.hasMessages(2);
                float f6 = this.r - f4;
                float f7 = this.s - f5;
                if (this.q) {
                    i = 29;
                    onScroll = false;
                    z5 = hasMessages;
                } else {
                    if (this.l) {
                        int i9 = (int) (f4 - this.t);
                        int i10 = (int) (f5 - this.u);
                        int i11 = (i10 * i10) + (i9 * i9);
                        boolean z9 = i8 >= 29 && classification == 1;
                        int i12 = this.a;
                        if (hasMessages && z9) {
                            if (i11 > i12) {
                                c1Var.removeMessages(2);
                                i2 = i11;
                                z5 = hasMessages;
                                c1Var.sendMessageDelayed(c1Var.obtainMessage(2, 0, 0), (long) (ViewConfiguration.getLongPressTimeout() * 2.0f));
                            } else {
                                i2 = i11;
                                z5 = hasMessages;
                            }
                            i12 = (int) (i12 * 4.0f);
                        } else {
                            i2 = i11;
                            z5 = hasMessages;
                        }
                        int i13 = i2;
                        if (i13 > i12) {
                            onScroll = j05Var.onScroll(this.n, motionEvent, f6, f7);
                            this.r = f4;
                            this.s = f5;
                            z6 = false;
                            this.l = false;
                            c1Var.removeMessages(3);
                            c1Var.removeMessages(1);
                            c1Var.removeMessages(2);
                        } else {
                            z6 = false;
                            onScroll = false;
                        }
                        if (i13 > this.b) {
                            this.m = z6;
                        }
                    } else {
                        z5 = hasMessages;
                        if (Math.abs(f6) >= 1.0f || Math.abs(f7) >= 1.0f) {
                            onScroll = j05Var.onScroll(this.n, motionEvent, f6, f7);
                            this.r = f4;
                            this.s = f5;
                        } else {
                            i = 29;
                            onScroll = false;
                        }
                    }
                    i = 29;
                }
                if (i8 >= i && classification == 2 && z5) {
                    c1Var.removeMessages(2);
                    c1Var.sendMessage(c1Var.obtainMessage(2, 0, 0));
                }
                return onScroll;
            }
            return false;
        }
        this.j = false;
        i05 i05Var2 = this.h;
        if (i05Var2 != null) {
            PhotoViewer photoViewer = (PhotoViewer) i05Var2;
            if (photoViewer.R0.getVisibility() != 0) {
                boolean[] zArr = photoViewer.A1;
                if (!zArr[0] && !zArr[1]) {
                    float x2 = motionEvent.getX();
                    if ((x2 < Math.min(ex7.S1, photoViewer.i0.getMeasuredWidth() / 8) || x2 > photoViewer.i0.getMeasuredWidth() - r4) && (dc7Var = photoViewer.V4) != null && ((!dc7.Z4(dc7Var.k) && ((pm8Var2 = photoViewer.j0) == null || !pm8Var2.y)) || SystemClock.elapsedRealtime() - photoViewer.y1 < 500 || !photoViewer.i(motionEvent))) {
                        this.j = true;
                    }
                }
            }
            boolean hasMessages2 = c1Var.hasMessages(3);
            if (hasMessages2) {
                c1Var.removeMessages(3);
            }
            MotionEvent motionEvent7 = this.n;
            int i14 = y;
            if (motionEvent7 != null && (motionEvent3 = this.p) != null && hasMessages2 && this.m) {
                long eventTime = motionEvent.getEventTime() - motionEvent3.getEventTime();
                if (eventTime <= i14 && eventTime >= 40) {
                    int x3 = ((int) motionEvent7.getX()) - ((int) motionEvent.getX());
                    int y2 = ((int) motionEvent7.getY()) - ((int) motionEvent.getY());
                    if ((y2 * y2) + (x3 * x3) < this.c) {
                        this.q = true;
                        i05 i05Var3 = this.h;
                        MotionEvent motionEvent8 = this.n;
                        PhotoViewer photoViewer2 = (PhotoViewer) i05Var3;
                        if ((photoViewer2.J2 != null || ((pm8Var = photoViewer2.j0) != null && pm8Var.y)) && photoViewer2.o3) {
                            long n0 = photoViewer2.n0();
                            j = 0;
                            long A0 = photoViewer2.A0();
                            float x4 = motionEvent8.getX();
                            int j0 = photoViewer2.j0(photoViewer2.w4) / 3;
                            float f8 = j0 << 1;
                            if (photoViewer2.i(motionEvent8)) {
                                long j3 = x4 >= f8 ? n0 + 10000 : x4 < ((float) j0) ? n0 - 10000 : n0;
                                if (n0 != j3) {
                                    if (j3 > A0) {
                                        j2 = A0;
                                    } else {
                                        if (j3 < 0) {
                                            z2 = j3 >= -9000;
                                            j2 = 0;
                                            if (z2) {
                                                photoViewer2.D1.c(true);
                                                photoViewer2.D1.b(x4 < ((float) j0));
                                                fef fefVar = photoViewer2.D1;
                                                long j4 = fefVar.o + 10000;
                                                fefVar.o = j4;
                                                fefVar.p = fj6.G((int) (j4 / 1000), "Seconds", new Object[0]);
                                                photoViewer2.D1(j2);
                                                photoViewer2.i0.invalidate();
                                                photoViewer2.t3.h(true, j2 / A0);
                                                photoViewer2.u3.invalidate();
                                            }
                                            z3 = true;
                                            this.h.getClass();
                                            z = z3;
                                            this.r = f4;
                                            this.t = f4;
                                            this.s = f5;
                                            this.u = f5;
                                            motionEvent2 = this.n;
                                            if (motionEvent2 != null) {
                                                motionEvent2.recycle();
                                            }
                                            this.n = MotionEvent.obtain(motionEvent);
                                            this.l = true;
                                            this.m = true;
                                            this.i = true;
                                            this.k = false;
                                            if (this.v) {
                                                c1Var.removeMessages(2);
                                                c1Var.sendMessageDelayed(c1Var.obtainMessage(2, 0, 0), ViewConfiguration.getLongPressTimeout());
                                            }
                                            c1Var.sendEmptyMessageAtTime(1, this.n.getDownTime() + x);
                                            return z | j05Var.onDown(motionEvent);
                                        }
                                        j2 = j3;
                                    }
                                    z2 = true;
                                    if (z2) {
                                    }
                                    z3 = true;
                                    this.h.getClass();
                                    z = z3;
                                    this.r = f4;
                                    this.t = f4;
                                    this.s = f5;
                                    this.u = f5;
                                    motionEvent2 = this.n;
                                    if (motionEvent2 != null) {
                                    }
                                    this.n = MotionEvent.obtain(motionEvent);
                                    this.l = true;
                                    this.m = true;
                                    this.i = true;
                                    this.k = false;
                                    if (this.v) {
                                    }
                                    c1Var.sendEmptyMessageAtTime(1, this.n.getDownTime() + x);
                                    return z | j05Var.onDown(motionEvent);
                                }
                            }
                        } else {
                            j = 0;
                        }
                        if (photoViewer2.K6 && ((photoViewer2.c6 != 1.0f || (photoViewer2.a6 == 0.0f && photoViewer2.Z5 == 0.0f)) && photoViewer2.p6 == j && photoViewer2.p4 == 0)) {
                            ml8 ml8Var = photoViewer2.a1[0];
                            if (ml8Var == null || !ml8Var.p || ml8Var.h == -1) {
                                motionEvent4 = motionEvent8;
                            } else {
                                Point point = nm.q;
                                motionEvent4 = motionEvent8;
                            }
                            if (photoViewer2.c6 == 1.0f) {
                                float x5 = mob.x(3.0f, photoViewer2.c6, (motionEvent4.getX() - (photoViewer2.j0(photoViewer2.w4) / 2)) - photoViewer2.Z5, motionEvent4.getX() - (photoViewer2.j0(photoViewer2.w4) / 2));
                                float x6 = mob.x(3.0f, photoViewer2.c6, (motionEvent4.getY() - (photoViewer2.h0() / 2)) - photoViewer2.a6, motionEvent4.getY() - (photoViewer2.h0() / 2));
                                photoViewer2.K2(3.0f);
                                float f9 = photoViewer2.G6;
                                if (x5 >= f9) {
                                    f9 = photoViewer2.H6;
                                }
                                x5 = f9;
                                float f10 = photoViewer2.I6;
                                if (x6 >= f10) {
                                    f10 = photoViewer2.J6;
                                }
                                x6 = f10;
                                z4 = true;
                                photoViewer2.b(3.0f, x5, x6, true);
                            } else {
                                z4 = true;
                                photoViewer2.b(1.0f, 0.0f, 0.0f, true);
                            }
                            photoViewer2.Q6 = z4;
                            photoViewer2.F0();
                            z3 = true;
                            this.h.getClass();
                            z = z3;
                            this.r = f4;
                            this.t = f4;
                            this.s = f5;
                            this.u = f5;
                            motionEvent2 = this.n;
                            if (motionEvent2 != null) {
                            }
                            this.n = MotionEvent.obtain(motionEvent);
                            this.l = true;
                            this.m = true;
                            this.i = true;
                            this.k = false;
                            if (this.v) {
                            }
                            c1Var.sendEmptyMessageAtTime(1, this.n.getDownTime() + x);
                            return z | j05Var.onDown(motionEvent);
                        }
                        z3 = false;
                        this.h.getClass();
                        z = z3;
                        this.r = f4;
                        this.t = f4;
                        this.s = f5;
                        this.u = f5;
                        motionEvent2 = this.n;
                        if (motionEvent2 != null) {
                        }
                        this.n = MotionEvent.obtain(motionEvent);
                        this.l = true;
                        this.m = true;
                        this.i = true;
                        this.k = false;
                        if (this.v) {
                        }
                        c1Var.sendEmptyMessageAtTime(1, this.n.getDownTime() + x);
                        return z | j05Var.onDown(motionEvent);
                    }
                }
            }
            c1Var.sendEmptyMessageDelayed(3, i14);
        }
        z = false;
        this.r = f4;
        this.t = f4;
        this.s = f5;
        this.u = f5;
        motionEvent2 = this.n;
        if (motionEvent2 != null) {
        }
        this.n = MotionEvent.obtain(motionEvent);
        this.l = true;
        this.m = true;
        this.i = true;
        this.k = false;
        if (this.v) {
        }
        c1Var.sendEmptyMessageAtTime(1, this.n.getDownTime() + x);
        return z | j05Var.onDown(motionEvent);
    }

    public k05(Context context, PhotoViewer photoViewer) {
        this(context, (j05) photoViewer);
    }
}
