// default package

import android.graphics.Typeface;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewGroup;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class h32 extends GestureDetector.SimpleOnGestureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ ViewGroup c;

    public /* synthetic */ h32(ViewGroup viewGroup, int i, byte b) {
        this.a = b;
        this.c = viewGroup;
        this.b = i;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        switch (this.a) {
            case 1:
                r63 r63Var = (r63) this.c;
                o63 o63Var = r63Var.r;
                if (r63Var.n) {
                    r63Var.removeCallbacks(o63Var);
                }
                r63Var.n = true;
                r63Var.postDelayed(o63Var, 200L);
                r63Var.h.run();
                return true;
            case 2:
                return true;
            default:
                return super.onDown(motionEvent);
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        mw0 mw0Var;
        byte b = this.a;
        ViewGroup viewGroup = this.c;
        switch (b) {
            case 0:
                j32 j32Var = (j32) viewGroup;
                if (j32Var.d || !j32Var.N) {
                    return false;
                }
                if (j32Var.K && !j32Var.M) {
                    return false;
                }
                if (j32Var.O && !j32Var.b(false)) {
                    return false;
                }
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                float x2 = motionEvent2.getX();
                float y2 = motionEvent2.getY();
                Typeface typeface = hm.a;
                float f3 = x2 - x;
                float f4 = y2 - y;
                float sqrt = (float) Math.sqrt((f4 * f4) + (f3 * f3));
                float eventTime = motionEvent2.getEventTime() - motionEvent.getEventTime();
                if (f2 >= hm.L(650.0f) && ((sqrt > hm.L(200.0f) || eventTime > 250.0f) && ((mw0Var = j32Var.y) == null || mw0Var.getScrollY() == 0))) {
                    j32Var.x = true;
                    float f5 = j32Var.r;
                    if (f5 < j32Var.I && !j32Var.K) {
                        j32Var.d(0.0f);
                    } else if (j32Var.K && j32Var.M && (j32Var.R == (-j32Var.f) + j32Var.e || (f5 <= (-r7) && f2 < hm.L(1200.0f)))) {
                        j32Var.d((-j32Var.f) + j32Var.e);
                    } else {
                        i32 i32Var = j32Var.G;
                        if (i32Var != null) {
                            i32Var.d(false);
                        }
                    }
                } else {
                    if (f2 > -700.0f) {
                        return false;
                    }
                    float f6 = j32Var.r;
                    float f7 = (-j32Var.f) + j32Var.e;
                    if (f6 <= f7) {
                        return false;
                    }
                    j32Var.x = true;
                    j32Var.d(f7);
                }
                return true;
            case 1:
            default:
                return super.onFling(motionEvent, motionEvent2, f, f2);
            case 2:
                rl8 rl8Var = (rl8) viewGroup;
                if (!rl8Var.f && !rl8Var.h && f >= 600.0f) {
                    rl8Var.e = false;
                    rl8Var.h = false;
                    rl8Var.a(0.0f, f / 6000.0f);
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
        mw0 mw0Var;
        MotionEvent motionEvent3;
        byte b = this.a;
        int i = this.b;
        ViewGroup viewGroup = this.c;
        int i2 = 0;
        switch (b) {
            case 0:
                j32 j32Var = (j32) viewGroup;
                if (j32Var.T) {
                    f3 = f2;
                } else {
                    float f4 = j32Var.S + f2;
                    j32Var.S = f4;
                    float abs = Math.abs(f4);
                    float f5 = j32Var.U;
                    if (abs > f5) {
                        j32Var.T = true;
                        float f6 = j32Var.S;
                        f3 = f6 > 0.0f ? f6 - f5 : f6 + f5;
                    } else {
                        f3 = 0.0f;
                    }
                }
                if (!j32Var.c && !j32Var.d && j32Var.N && (!j32Var.O || j32Var.r != (-j32Var.f) + j32Var.e || j32Var.b(false))) {
                    if (((Boolean) j32Var.J.j(null)).booleanValue() && j32Var.r == (-j32Var.f) + j32Var.e) {
                        j32Var.d = true;
                    } else {
                        float f7 = i;
                        if (Math.abs(f3) >= f7 && Math.abs(f3) * 1.5f >= Math.abs(f) && (j32Var.r != (-j32Var.f) + j32Var.e || (mw0Var = j32Var.y) == null || (f3 < 0.0f && mw0Var.getScrollY() == 0))) {
                            j32Var.c = true;
                            MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                            while (i2 < j32Var.getChildCount()) {
                                j32Var.getChildAt(i2).dispatchTouchEvent(obtain);
                                i2++;
                            }
                            obtain.recycle();
                            return true;
                        }
                        mw0 mw0Var2 = j32Var.y;
                        if (mw0Var2 != null) {
                            break;
                        }
                        if (Math.abs(f) >= f7) {
                            break;
                        }
                    }
                }
                if (j32Var.c) {
                    if (f3 < 0.0f) {
                        float f8 = j32Var.r;
                        if (f8 > (-j32Var.f) + j32Var.e) {
                            j32Var.r = f8 - f3;
                        } else {
                            if (j32Var.y != null) {
                                float scrollY = r5.getScrollY() + f3;
                                j32Var.y.setScrollY((int) owe.a(scrollY, 0.0f, Math.max(r1.getContentHeight(), j32Var.y.getHeight()) - j32Var.e));
                                if (scrollY < 0.0f) {
                                    j32Var.r -= scrollY;
                                }
                            } else {
                                j32Var.r = f8 - f3;
                            }
                        }
                    } else if (f3 > 0.0f) {
                        float f9 = j32Var.r - f3;
                        j32Var.r = f9;
                        if (j32Var.y != null && f9 < (-j32Var.f) + j32Var.e) {
                            float scrollY2 = r1.getScrollY() - ((j32Var.r + j32Var.f) - j32Var.e);
                            j32Var.y.setScrollY((int) owe.a(scrollY2, 0.0f, Math.max(r3.getContentHeight(), j32Var.y.getHeight()) - j32Var.e));
                        }
                    }
                    float a = owe.a(j32Var.r, (-j32Var.f) + j32Var.e, (j32Var.getHeight() - j32Var.f) + j32Var.e);
                    j32Var.r = a;
                    if (j32Var.K && !j32Var.M) {
                        j32Var.r = Math.min(a, (-j32Var.f) + j32Var.e);
                    }
                    j32Var.c();
                }
                return true;
            case 1:
                r63 r63Var = (r63) viewGroup;
                if (r63Var.n || r63Var.f) {
                    float f10 = i;
                    if (Math.abs(f) >= f10 || Math.abs(f2) >= f10) {
                        r63Var.n = false;
                        r63Var.f = false;
                        r63Var.removeCallbacks(r63Var.r);
                        r63Var.removeCallbacks(r63Var.h);
                    }
                }
                return false;
            default:
                rl8 rl8Var = (rl8) viewGroup;
                if (rl8Var.e || rl8Var.h) {
                    motionEvent3 = motionEvent2;
                } else {
                    if (rl8Var.E || rl8Var.b != 1.0f || f > (-i) || Math.abs(f) < Math.abs(1.5f * f2)) {
                        motionEvent3 = motionEvent2;
                    } else {
                        motionEvent3 = motionEvent2;
                        if (!rl8Var.d(rl8Var.getChildAt(rl8Var.b > 0.5f ? 1 : 0), motionEvent3)) {
                            rl8Var.e = true;
                            MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                            while (i2 < rl8Var.getChildCount()) {
                                rl8Var.getChildAt(i2).dispatchTouchEvent(obtain2);
                                i2++;
                            }
                            obtain2.recycle();
                        }
                    }
                    rl8Var.h = true;
                }
                if (rl8Var.e) {
                    rl8Var.c = -1.0f;
                    rl8Var.b = 1.0f - Math.max(0.0f, Math.min(1.0f, (motionEvent3.getX() - motionEvent.getX()) / rl8Var.getWidth()));
                    rl8Var.c(true);
                }
                return rl8Var.e;
        }
    }
}
