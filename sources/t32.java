// default package

import android.graphics.Typeface;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewGroup;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class t32 extends GestureDetector.SimpleOnGestureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ ViewGroup c;

    public /* synthetic */ t32(ViewGroup viewGroup, int i, byte b) {
        this.a = b;
        this.c = viewGroup;
        this.b = i;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        switch (this.a) {
            case 1:
                r73 r73Var = (r73) this.c;
                o73 o73Var = r73Var.r;
                if (r73Var.n) {
                    r73Var.removeCallbacks(o73Var);
                }
                r73Var.n = true;
                r73Var.postDelayed(o73Var, 200L);
                r73Var.h.run();
                return true;
            case 2:
                return true;
            default:
                return super.onDown(motionEvent);
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        uw0 uw0Var;
        byte b = this.a;
        ViewGroup viewGroup = this.c;
        switch (b) {
            case 0:
                v32 v32Var = (v32) viewGroup;
                if (v32Var.d || !v32Var.N) {
                    return false;
                }
                if (v32Var.K && !v32Var.M) {
                    return false;
                }
                if (v32Var.O && !v32Var.b(false)) {
                    return false;
                }
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                float x2 = motionEvent2.getX();
                float y2 = motionEvent2.getY();
                Typeface typeface = am.a;
                float f3 = x2 - x;
                float f4 = y2 - y;
                float sqrt = (float) Math.sqrt((f4 * f4) + (f3 * f3));
                float eventTime = motionEvent2.getEventTime() - motionEvent.getEventTime();
                if (f2 >= am.M(650.0f) && ((sqrt > am.M(200.0f) || eventTime > 250.0f) && ((uw0Var = v32Var.y) == null || uw0Var.getScrollY() == 0))) {
                    v32Var.x = true;
                    float f5 = v32Var.r;
                    if (f5 < v32Var.I && !v32Var.K) {
                        v32Var.d(0.0f);
                    } else if (v32Var.K && v32Var.M && (v32Var.R == (-v32Var.f) + v32Var.e || (f5 <= (-r7) && f2 < am.M(1200.0f)))) {
                        v32Var.d((-v32Var.f) + v32Var.e);
                    } else {
                        u32 u32Var = v32Var.G;
                        if (u32Var != null) {
                            u32Var.e(false);
                        }
                    }
                } else {
                    if (f2 > -700.0f) {
                        return false;
                    }
                    float f6 = v32Var.r;
                    float f7 = (-v32Var.f) + v32Var.e;
                    if (f6 <= f7) {
                        return false;
                    }
                    v32Var.x = true;
                    v32Var.d(f7);
                }
                return true;
            case 1:
            default:
                return super.onFling(motionEvent, motionEvent2, f, f2);
            case 2:
                xq8 xq8Var = (xq8) viewGroup;
                if (!xq8Var.f && !xq8Var.h && f >= 600.0f) {
                    xq8Var.e = false;
                    xq8Var.h = false;
                    xq8Var.a(0.0f, f / 6000.0f);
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
        uw0 uw0Var;
        MotionEvent motionEvent3;
        byte b = this.a;
        int i = this.b;
        ViewGroup viewGroup = this.c;
        int i2 = 0;
        switch (b) {
            case 0:
                v32 v32Var = (v32) viewGroup;
                if (v32Var.T) {
                    f3 = f2;
                } else {
                    float f4 = v32Var.S + f2;
                    v32Var.S = f4;
                    float abs = Math.abs(f4);
                    float f5 = v32Var.U;
                    if (abs > f5) {
                        v32Var.T = true;
                        float f6 = v32Var.S;
                        f3 = f6 > 0.0f ? f6 - f5 : f6 + f5;
                    } else {
                        f3 = 0.0f;
                    }
                }
                if (!v32Var.c && !v32Var.d && v32Var.N && (!v32Var.O || v32Var.r != (-v32Var.f) + v32Var.e || v32Var.b(false))) {
                    if (((Boolean) v32Var.J.j(null)).booleanValue() && v32Var.r == (-v32Var.f) + v32Var.e) {
                        v32Var.d = true;
                    } else {
                        float f7 = i;
                        if (Math.abs(f3) >= f7 && Math.abs(f3) * 1.5f >= Math.abs(f) && (v32Var.r != (-v32Var.f) + v32Var.e || (uw0Var = v32Var.y) == null || (f3 < 0.0f && uw0Var.getScrollY() == 0))) {
                            v32Var.c = true;
                            MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                            while (i2 < v32Var.getChildCount()) {
                                v32Var.getChildAt(i2).dispatchTouchEvent(obtain);
                                i2++;
                            }
                            obtain.recycle();
                            return true;
                        }
                        uw0 uw0Var2 = v32Var.y;
                        if (uw0Var2 != null) {
                            break;
                        }
                        if (Math.abs(f) >= f7) {
                            break;
                        }
                    }
                }
                if (v32Var.c) {
                    if (f3 < 0.0f) {
                        float f8 = v32Var.r;
                        if (f8 > (-v32Var.f) + v32Var.e) {
                            v32Var.r = f8 - f3;
                        } else {
                            if (v32Var.y != null) {
                                float scrollY = r5.getScrollY() + f3;
                                v32Var.y.setScrollY((int) i2f.a(scrollY, 0.0f, Math.max(r1.getContentHeight(), v32Var.y.getHeight()) - v32Var.e));
                                if (scrollY < 0.0f) {
                                    v32Var.r -= scrollY;
                                }
                            } else {
                                v32Var.r = f8 - f3;
                            }
                        }
                    } else if (f3 > 0.0f) {
                        float f9 = v32Var.r - f3;
                        v32Var.r = f9;
                        if (v32Var.y != null && f9 < (-v32Var.f) + v32Var.e) {
                            float scrollY2 = r1.getScrollY() - ((v32Var.r + v32Var.f) - v32Var.e);
                            v32Var.y.setScrollY((int) i2f.a(scrollY2, 0.0f, Math.max(r3.getContentHeight(), v32Var.y.getHeight()) - v32Var.e));
                        }
                    }
                    float a = i2f.a(v32Var.r, (-v32Var.f) + v32Var.e, (v32Var.getHeight() - v32Var.f) + v32Var.e);
                    v32Var.r = a;
                    if (v32Var.K && !v32Var.M) {
                        v32Var.r = Math.min(a, (-v32Var.f) + v32Var.e);
                    }
                    v32Var.c();
                }
                return true;
            case 1:
                r73 r73Var = (r73) viewGroup;
                if (r73Var.n || r73Var.f) {
                    float f10 = i;
                    if (Math.abs(f) >= f10 || Math.abs(f2) >= f10) {
                        r73Var.n = false;
                        r73Var.f = false;
                        r73Var.removeCallbacks(r73Var.r);
                        r73Var.removeCallbacks(r73Var.h);
                    }
                }
                return false;
            default:
                xq8 xq8Var = (xq8) viewGroup;
                if (xq8Var.e || xq8Var.h) {
                    motionEvent3 = motionEvent2;
                } else {
                    if (xq8Var.E || xq8Var.b != 1.0f || f > (-i) || Math.abs(f) < Math.abs(1.5f * f2)) {
                        motionEvent3 = motionEvent2;
                    } else {
                        motionEvent3 = motionEvent2;
                        if (!xq8Var.d(xq8Var.getChildAt(xq8Var.b > 0.5f ? 1 : 0), motionEvent3)) {
                            xq8Var.e = true;
                            MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                            while (i2 < xq8Var.getChildCount()) {
                                xq8Var.getChildAt(i2).dispatchTouchEvent(obtain2);
                                i2++;
                            }
                            obtain2.recycle();
                        }
                    }
                    xq8Var.h = true;
                }
                if (xq8Var.e) {
                    xq8Var.c = -1.0f;
                    xq8Var.b = 1.0f - Math.max(0.0f, Math.min(1.0f, (motionEvent3.getX() - motionEvent.getX()) / xq8Var.getWidth()));
                    xq8Var.c(true);
                }
                return xq8Var.e;
        }
    }
}
