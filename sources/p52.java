// default package

import android.graphics.Typeface;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewGroup;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class p52 extends GestureDetector.SimpleOnGestureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ ViewGroup c;

    public /* synthetic */ p52(ViewGroup viewGroup, int i, byte b) {
        this.a = b;
        this.c = viewGroup;
        this.b = i;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        switch (this.a) {
            case 1:
                ka3 ka3Var = (ka3) this.c;
                ha3 ha3Var = ka3Var.r;
                if (ka3Var.n) {
                    ka3Var.removeCallbacks(ha3Var);
                }
                ka3Var.n = true;
                ka3Var.postDelayed(ha3Var, 200L);
                ka3Var.h.run();
                return true;
            case 2:
                return true;
            default:
                return super.onDown(motionEvent);
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        gy0 gy0Var;
        byte b = this.a;
        ViewGroup viewGroup = this.c;
        switch (b) {
            case 0:
                r52 r52Var = (r52) viewGroup;
                if (r52Var.d || !r52Var.Q) {
                    return false;
                }
                if (r52Var.N && !r52Var.P) {
                    return false;
                }
                if (r52Var.R && !r52Var.b(false)) {
                    return false;
                }
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                float x2 = motionEvent2.getX();
                float y2 = motionEvent2.getY();
                Typeface typeface = cn.a;
                float f3 = x2 - x;
                float f4 = y2 - y;
                float sqrt = (float) Math.sqrt((f4 * f4) + (f3 * f3));
                float eventTime = motionEvent2.getEventTime() - motionEvent.getEventTime();
                if (f2 >= cn.M(650.0f) && ((sqrt > cn.M(200.0f) || eventTime > 250.0f) && ((gy0Var = r52Var.y) == null || gy0Var.getScrollY() == 0))) {
                    r52Var.x = true;
                    float f5 = r52Var.r;
                    if (f5 < r52Var.L && !r52Var.N) {
                        r52Var.d(0.0f);
                    } else if (r52Var.N && r52Var.P && (r52Var.U == (-r52Var.f) + r52Var.e || (f5 <= (-r7) && f2 < cn.M(1200.0f)))) {
                        r52Var.d((-r52Var.f) + r52Var.e);
                    } else {
                        q52 q52Var = r52Var.J;
                        if (q52Var != null) {
                            q52Var.d(false);
                        }
                    }
                } else {
                    if (f2 > -700.0f) {
                        return false;
                    }
                    float f6 = r52Var.r;
                    float f7 = (-r52Var.f) + r52Var.e;
                    if (f6 <= f7) {
                        return false;
                    }
                    r52Var.x = true;
                    r52Var.d(f7);
                }
                return true;
            case 1:
            default:
                return super.onFling(motionEvent, motionEvent2, f, f2);
            case 2:
                iz8 iz8Var = (iz8) viewGroup;
                if (!iz8Var.f && !iz8Var.h && f >= 600.0f) {
                    iz8Var.e = false;
                    iz8Var.h = false;
                    iz8Var.a(0.0f, f / 6000.0f);
                }
                return false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:91:0x0195, code lost:
    
        if (r6.canScrollHorizontally(r19 >= 0.0f ? 1 : -1) == false) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01ac, code lost:
    
        r0.d = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01aa, code lost:
    
        if ((java.lang.Math.abs(r19) * 1.5f) >= java.lang.Math.abs(r1)) goto L101;
     */
    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        float f3;
        gy0 gy0Var;
        MotionEvent motionEvent3;
        byte b = this.a;
        int i = this.b;
        ViewGroup viewGroup = this.c;
        int i2 = 0;
        switch (b) {
            case 0:
                r52 r52Var = (r52) viewGroup;
                if (r52Var.W) {
                    f3 = f2;
                } else {
                    float f4 = r52Var.V + f2;
                    r52Var.V = f4;
                    float abs = Math.abs(f4);
                    float f5 = r52Var.a0;
                    if (abs > f5) {
                        r52Var.W = true;
                        float f6 = r52Var.V;
                        f3 = f6 > 0.0f ? f6 - f5 : f6 + f5;
                    } else {
                        f3 = 0.0f;
                    }
                }
                if (!r52Var.c && !r52Var.d && r52Var.Q && (!r52Var.R || r52Var.r != (-r52Var.f) + r52Var.e || r52Var.b(false))) {
                    if (((Boolean) r52Var.M.l(null)).booleanValue() && r52Var.r == (-r52Var.f) + r52Var.e) {
                        r52Var.d = true;
                    } else {
                        float f7 = i;
                        if (Math.abs(f3) >= f7 && Math.abs(f3) * 1.5f >= Math.abs(f) && (r52Var.r != (-r52Var.f) + r52Var.e || (gy0Var = r52Var.y) == null || (f3 < 0.0f && gy0Var.getScrollY() == 0))) {
                            r52Var.c = true;
                            MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                            while (i2 < r52Var.getChildCount()) {
                                r52Var.getChildAt(i2).dispatchTouchEvent(obtain);
                                i2++;
                            }
                            obtain.recycle();
                            return true;
                        }
                        gy0 gy0Var2 = r52Var.y;
                        if (gy0Var2 != null) {
                            break;
                        }
                        if (Math.abs(f) >= f7) {
                            break;
                        }
                    }
                }
                if (r52Var.c) {
                    if (f3 < 0.0f) {
                        float f8 = r52Var.r;
                        if (f8 > (-r52Var.f) + r52Var.e) {
                            r52Var.r = f8 - f3;
                        } else {
                            if (r52Var.y != null) {
                                float scrollY = r5.getScrollY() + f3;
                                r52Var.y.setScrollY((int) igf.a(scrollY, 0.0f, Math.max(r1.getContentHeight(), r52Var.y.getHeight()) - r52Var.e));
                                if (scrollY < 0.0f) {
                                    r52Var.r -= scrollY;
                                }
                            } else {
                                r52Var.r = f8 - f3;
                            }
                        }
                    } else if (f3 > 0.0f) {
                        float f9 = r52Var.r - f3;
                        r52Var.r = f9;
                        if (r52Var.y != null && f9 < (-r52Var.f) + r52Var.e) {
                            float scrollY2 = r1.getScrollY() - ((r52Var.r + r52Var.f) - r52Var.e);
                            r52Var.y.setScrollY((int) igf.a(scrollY2, 0.0f, Math.max(r3.getContentHeight(), r52Var.y.getHeight()) - r52Var.e));
                        }
                    }
                    float a = igf.a(r52Var.r, (-r52Var.f) + r52Var.e, (r52Var.getHeight() - r52Var.f) + r52Var.e);
                    r52Var.r = a;
                    if (r52Var.N && !r52Var.P) {
                        r52Var.r = Math.min(a, (-r52Var.f) + r52Var.e);
                    }
                    r52Var.c();
                }
                return true;
            case 1:
                ka3 ka3Var = (ka3) viewGroup;
                if (ka3Var.n || ka3Var.f) {
                    float f10 = i;
                    if (Math.abs(f) >= f10 || Math.abs(f2) >= f10) {
                        ka3Var.n = false;
                        ka3Var.f = false;
                        ka3Var.removeCallbacks(ka3Var.r);
                        ka3Var.removeCallbacks(ka3Var.h);
                    }
                }
                return false;
            default:
                iz8 iz8Var = (iz8) viewGroup;
                if (iz8Var.e || iz8Var.h) {
                    motionEvent3 = motionEvent2;
                } else {
                    if (iz8Var.H || iz8Var.b != 1.0f || f > (-i) || Math.abs(f) < Math.abs(1.5f * f2)) {
                        motionEvent3 = motionEvent2;
                    } else {
                        motionEvent3 = motionEvent2;
                        if (!iz8Var.d(iz8Var.getChildAt(iz8Var.b > 0.5f ? 1 : 0), motionEvent3)) {
                            iz8Var.e = true;
                            MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                            while (i2 < iz8Var.getChildCount()) {
                                iz8Var.getChildAt(i2).dispatchTouchEvent(obtain2);
                                i2++;
                            }
                            obtain2.recycle();
                        }
                    }
                    iz8Var.h = true;
                }
                if (iz8Var.e) {
                    iz8Var.c = -1.0f;
                    iz8Var.b = 1.0f - Math.max(0.0f, Math.min(1.0f, (motionEvent3.getX() - motionEvent.getX()) / iz8Var.getWidth()));
                    iz8Var.c(true);
                }
                return iz8Var.e;
        }
    }
}
