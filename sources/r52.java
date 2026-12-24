// default package

import android.graphics.Typeface;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewGroup;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class r52 extends GestureDetector.SimpleOnGestureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ ViewGroup c;

    public /* synthetic */ r52(ViewGroup viewGroup, int i, byte b) {
        this.a = b;
        this.c = viewGroup;
        this.b = i;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        switch (this.a) {
            case 1:
                ma3 ma3Var = (ma3) this.c;
                ja3 ja3Var = ma3Var.r;
                if (ma3Var.n) {
                    ma3Var.removeCallbacks(ja3Var);
                }
                ma3Var.n = true;
                ma3Var.postDelayed(ja3Var, 200L);
                ma3Var.h.run();
                return true;
            case 2:
                return true;
            default:
                return super.onDown(motionEvent);
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        hy0 hy0Var;
        byte b = this.a;
        ViewGroup viewGroup = this.c;
        switch (b) {
            case 0:
                t52 t52Var = (t52) viewGroup;
                if (t52Var.d || !t52Var.Q) {
                    return false;
                }
                if (t52Var.N && !t52Var.P) {
                    return false;
                }
                if (t52Var.R && !t52Var.b(false)) {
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
                if (f2 >= cn.M(650.0f) && ((sqrt > cn.M(200.0f) || eventTime > 250.0f) && ((hy0Var = t52Var.y) == null || hy0Var.getScrollY() == 0))) {
                    t52Var.x = true;
                    float f5 = t52Var.r;
                    if (f5 < t52Var.L && !t52Var.N) {
                        t52Var.d(0.0f);
                    } else if (t52Var.N && t52Var.P && (t52Var.U == (-t52Var.f) + t52Var.e || (f5 <= (-r7) && f2 < cn.M(1200.0f)))) {
                        t52Var.d((-t52Var.f) + t52Var.e);
                    } else {
                        s52 s52Var = t52Var.J;
                        if (s52Var != null) {
                            s52Var.d(false);
                        }
                    }
                } else {
                    if (f2 > -700.0f) {
                        return false;
                    }
                    float f6 = t52Var.r;
                    float f7 = (-t52Var.f) + t52Var.e;
                    if (f6 <= f7) {
                        return false;
                    }
                    t52Var.x = true;
                    t52Var.d(f7);
                }
                return true;
            case 1:
            default:
                return super.onFling(motionEvent, motionEvent2, f, f2);
            case 2:
                h09 h09Var = (h09) viewGroup;
                if (!h09Var.f && !h09Var.h && f >= 600.0f) {
                    h09Var.e = false;
                    h09Var.h = false;
                    h09Var.a(0.0f, f / 6000.0f);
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
        hy0 hy0Var;
        MotionEvent motionEvent3;
        byte b = this.a;
        int i = this.b;
        ViewGroup viewGroup = this.c;
        int i2 = 0;
        switch (b) {
            case 0:
                t52 t52Var = (t52) viewGroup;
                if (t52Var.W) {
                    f3 = f2;
                } else {
                    float f4 = t52Var.V + f2;
                    t52Var.V = f4;
                    float abs = Math.abs(f4);
                    float f5 = t52Var.a0;
                    if (abs > f5) {
                        t52Var.W = true;
                        float f6 = t52Var.V;
                        f3 = f6 > 0.0f ? f6 - f5 : f6 + f5;
                    } else {
                        f3 = 0.0f;
                    }
                }
                if (!t52Var.c && !t52Var.d && t52Var.Q && (!t52Var.R || t52Var.r != (-t52Var.f) + t52Var.e || t52Var.b(false))) {
                    if (((Boolean) t52Var.M.l(null)).booleanValue() && t52Var.r == (-t52Var.f) + t52Var.e) {
                        t52Var.d = true;
                    } else {
                        float f7 = i;
                        if (Math.abs(f3) >= f7 && Math.abs(f3) * 1.5f >= Math.abs(f) && (t52Var.r != (-t52Var.f) + t52Var.e || (hy0Var = t52Var.y) == null || (f3 < 0.0f && hy0Var.getScrollY() == 0))) {
                            t52Var.c = true;
                            MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                            while (i2 < t52Var.getChildCount()) {
                                t52Var.getChildAt(i2).dispatchTouchEvent(obtain);
                                i2++;
                            }
                            obtain.recycle();
                            return true;
                        }
                        hy0 hy0Var2 = t52Var.y;
                        if (hy0Var2 != null) {
                            break;
                        }
                        if (Math.abs(f) >= f7) {
                            break;
                        }
                    }
                }
                if (t52Var.c) {
                    if (f3 < 0.0f) {
                        float f8 = t52Var.r;
                        if (f8 > (-t52Var.f) + t52Var.e) {
                            t52Var.r = f8 - f3;
                        } else {
                            if (t52Var.y != null) {
                                float scrollY = r5.getScrollY() + f3;
                                t52Var.y.setScrollY((int) qhf.a(scrollY, 0.0f, Math.max(r1.getContentHeight(), t52Var.y.getHeight()) - t52Var.e));
                                if (scrollY < 0.0f) {
                                    t52Var.r -= scrollY;
                                }
                            } else {
                                t52Var.r = f8 - f3;
                            }
                        }
                    } else if (f3 > 0.0f) {
                        float f9 = t52Var.r - f3;
                        t52Var.r = f9;
                        if (t52Var.y != null && f9 < (-t52Var.f) + t52Var.e) {
                            float scrollY2 = r1.getScrollY() - ((t52Var.r + t52Var.f) - t52Var.e);
                            t52Var.y.setScrollY((int) qhf.a(scrollY2, 0.0f, Math.max(r3.getContentHeight(), t52Var.y.getHeight()) - t52Var.e));
                        }
                    }
                    float a = qhf.a(t52Var.r, (-t52Var.f) + t52Var.e, (t52Var.getHeight() - t52Var.f) + t52Var.e);
                    t52Var.r = a;
                    if (t52Var.N && !t52Var.P) {
                        t52Var.r = Math.min(a, (-t52Var.f) + t52Var.e);
                    }
                    t52Var.c();
                }
                return true;
            case 1:
                ma3 ma3Var = (ma3) viewGroup;
                if (ma3Var.n || ma3Var.f) {
                    float f10 = i;
                    if (Math.abs(f) >= f10 || Math.abs(f2) >= f10) {
                        ma3Var.n = false;
                        ma3Var.f = false;
                        ma3Var.removeCallbacks(ma3Var.r);
                        ma3Var.removeCallbacks(ma3Var.h);
                    }
                }
                return false;
            default:
                h09 h09Var = (h09) viewGroup;
                if (h09Var.e || h09Var.h) {
                    motionEvent3 = motionEvent2;
                } else {
                    if (h09Var.H || h09Var.b != 1.0f || f > (-i) || Math.abs(f) < Math.abs(1.5f * f2)) {
                        motionEvent3 = motionEvent2;
                    } else {
                        motionEvent3 = motionEvent2;
                        if (!h09Var.d(h09Var.getChildAt(h09Var.b > 0.5f ? 1 : 0), motionEvent3)) {
                            h09Var.e = true;
                            MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                            while (i2 < h09Var.getChildCount()) {
                                h09Var.getChildAt(i2).dispatchTouchEvent(obtain2);
                                i2++;
                            }
                            obtain2.recycle();
                        }
                    }
                    h09Var.h = true;
                }
                if (h09Var.e) {
                    h09Var.c = -1.0f;
                    h09Var.b = 1.0f - Math.max(0.0f, Math.min(1.0f, (motionEvent3.getX() - motionEvent.getX()) / h09Var.getWidth()));
                    h09Var.c(true);
                }
                return h09Var.e;
        }
    }
}
