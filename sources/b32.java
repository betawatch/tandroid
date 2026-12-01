// default package

import android.graphics.Typeface;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewGroup;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class b32 extends GestureDetector.SimpleOnGestureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ ViewGroup c;

    public /* synthetic */ b32(ViewGroup viewGroup, int i, byte b) {
        this.a = b;
        this.c = viewGroup;
        this.b = i;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        switch (this.a) {
            case 1:
                q63 q63Var = (q63) this.c;
                n63 n63Var = q63Var.r;
                if (q63Var.n) {
                    q63Var.removeCallbacks(n63Var);
                }
                q63Var.n = true;
                q63Var.postDelayed(n63Var, 200L);
                q63Var.h.run();
                return true;
            case 2:
                return true;
            default:
                return super.onDown(motionEvent);
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        yv0 yv0Var;
        byte b = this.a;
        ViewGroup viewGroup = this.c;
        switch (b) {
            case 0:
                d32 d32Var = (d32) viewGroup;
                if (d32Var.d || !d32Var.N) {
                    return false;
                }
                if (d32Var.K && !d32Var.M) {
                    return false;
                }
                if (d32Var.O && !d32Var.b(false)) {
                    return false;
                }
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                float x2 = motionEvent2.getX();
                float y2 = motionEvent2.getY();
                Typeface typeface = gl.a;
                float f3 = x2 - x;
                float f4 = y2 - y;
                float sqrt = (float) Math.sqrt((f4 * f4) + (f3 * f3));
                float eventTime = motionEvent2.getEventTime() - motionEvent.getEventTime();
                if (f2 >= gl.M(650.0f) && ((sqrt > gl.M(200.0f) || eventTime > 250.0f) && ((yv0Var = d32Var.y) == null || yv0Var.getScrollY() == 0))) {
                    d32Var.x = true;
                    float f5 = d32Var.r;
                    if (f5 < d32Var.I && !d32Var.K) {
                        d32Var.d(0.0f);
                    } else if (d32Var.K && d32Var.M && (d32Var.R == (-d32Var.f) + d32Var.e || (f5 <= (-r7) && f2 < gl.M(1200.0f)))) {
                        d32Var.d((-d32Var.f) + d32Var.e);
                    } else {
                        c32 c32Var = d32Var.G;
                        if (c32Var != null) {
                            c32Var.c(false);
                        }
                    }
                } else {
                    if (f2 > -700.0f) {
                        return false;
                    }
                    float f6 = d32Var.r;
                    float f7 = (-d32Var.f) + d32Var.e;
                    if (f6 <= f7) {
                        return false;
                    }
                    d32Var.x = true;
                    d32Var.d(f7);
                }
                return true;
            case 1:
            default:
                return super.onFling(motionEvent, motionEvent2, f, f2);
            case 2:
                wn8 wn8Var = (wn8) viewGroup;
                if (!wn8Var.f && !wn8Var.h && f >= 600.0f) {
                    wn8Var.e = false;
                    wn8Var.h = false;
                    wn8Var.a(0.0f, f / 6000.0f);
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
        yv0 yv0Var;
        MotionEvent motionEvent3;
        byte b = this.a;
        int i = this.b;
        ViewGroup viewGroup = this.c;
        int i2 = 0;
        switch (b) {
            case 0:
                d32 d32Var = (d32) viewGroup;
                if (d32Var.T) {
                    f3 = f2;
                } else {
                    float f4 = d32Var.S + f2;
                    d32Var.S = f4;
                    float abs = Math.abs(f4);
                    float f5 = d32Var.U;
                    if (abs > f5) {
                        d32Var.T = true;
                        float f6 = d32Var.S;
                        f3 = f6 > 0.0f ? f6 - f5 : f6 + f5;
                    } else {
                        f3 = 0.0f;
                    }
                }
                if (!d32Var.c && !d32Var.d && d32Var.N && (!d32Var.O || d32Var.r != (-d32Var.f) + d32Var.e || d32Var.b(false))) {
                    if (((Boolean) d32Var.J.i(null)).booleanValue() && d32Var.r == (-d32Var.f) + d32Var.e) {
                        d32Var.d = true;
                    } else {
                        float f7 = i;
                        if (Math.abs(f3) >= f7 && Math.abs(f3) * 1.5f >= Math.abs(f) && (d32Var.r != (-d32Var.f) + d32Var.e || (yv0Var = d32Var.y) == null || (f3 < 0.0f && yv0Var.getScrollY() == 0))) {
                            d32Var.c = true;
                            MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                            while (i2 < d32Var.getChildCount()) {
                                d32Var.getChildAt(i2).dispatchTouchEvent(obtain);
                                i2++;
                            }
                            obtain.recycle();
                            return true;
                        }
                        yv0 yv0Var2 = d32Var.y;
                        if (yv0Var2 != null) {
                            break;
                        }
                        if (Math.abs(f) >= f7) {
                            break;
                        }
                    }
                }
                if (d32Var.c) {
                    if (f3 < 0.0f) {
                        float f8 = d32Var.r;
                        if (f8 > (-d32Var.f) + d32Var.e) {
                            d32Var.r = f8 - f3;
                        } else {
                            if (d32Var.y != null) {
                                float scrollY = r5.getScrollY() + f3;
                                d32Var.y.setScrollY((int) aze.a(scrollY, 0.0f, Math.max(r1.getContentHeight(), d32Var.y.getHeight()) - d32Var.e));
                                if (scrollY < 0.0f) {
                                    d32Var.r -= scrollY;
                                }
                            } else {
                                d32Var.r = f8 - f3;
                            }
                        }
                    } else if (f3 > 0.0f) {
                        float f9 = d32Var.r - f3;
                        d32Var.r = f9;
                        if (d32Var.y != null && f9 < (-d32Var.f) + d32Var.e) {
                            float scrollY2 = r1.getScrollY() - ((d32Var.r + d32Var.f) - d32Var.e);
                            d32Var.y.setScrollY((int) aze.a(scrollY2, 0.0f, Math.max(r3.getContentHeight(), d32Var.y.getHeight()) - d32Var.e));
                        }
                    }
                    float a = aze.a(d32Var.r, (-d32Var.f) + d32Var.e, (d32Var.getHeight() - d32Var.f) + d32Var.e);
                    d32Var.r = a;
                    if (d32Var.K && !d32Var.M) {
                        d32Var.r = Math.min(a, (-d32Var.f) + d32Var.e);
                    }
                    d32Var.c();
                }
                return true;
            case 1:
                q63 q63Var = (q63) viewGroup;
                if (q63Var.n || q63Var.f) {
                    float f10 = i;
                    if (Math.abs(f) >= f10 || Math.abs(f2) >= f10) {
                        q63Var.n = false;
                        q63Var.f = false;
                        q63Var.removeCallbacks(q63Var.r);
                        q63Var.removeCallbacks(q63Var.h);
                    }
                }
                return false;
            default:
                wn8 wn8Var = (wn8) viewGroup;
                if (wn8Var.e || wn8Var.h) {
                    motionEvent3 = motionEvent2;
                } else {
                    if (wn8Var.E || wn8Var.b != 1.0f || f > (-i) || Math.abs(f) < Math.abs(1.5f * f2)) {
                        motionEvent3 = motionEvent2;
                    } else {
                        motionEvent3 = motionEvent2;
                        if (!wn8Var.d(wn8Var.getChildAt(wn8Var.b > 0.5f ? 1 : 0), motionEvent3)) {
                            wn8Var.e = true;
                            MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                            while (i2 < wn8Var.getChildCount()) {
                                wn8Var.getChildAt(i2).dispatchTouchEvent(obtain2);
                                i2++;
                            }
                            obtain2.recycle();
                        }
                    }
                    wn8Var.h = true;
                }
                if (wn8Var.e) {
                    wn8Var.c = -1.0f;
                    wn8Var.b = 1.0f - Math.max(0.0f, Math.min(1.0f, (motionEvent3.getX() - motionEvent.getX()) / wn8Var.getWidth()));
                    wn8Var.c(true);
                }
                return wn8Var.e;
        }
    }
}
