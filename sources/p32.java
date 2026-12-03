// default package

import android.graphics.Typeface;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewGroup;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class p32 extends GestureDetector.SimpleOnGestureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ ViewGroup c;

    public /* synthetic */ p32(ViewGroup viewGroup, int i, byte b) {
        this.a = b;
        this.c = viewGroup;
        this.b = i;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        switch (this.a) {
            case 1:
                k73 k73Var = (k73) this.c;
                h73 h73Var = k73Var.r;
                if (k73Var.n) {
                    k73Var.removeCallbacks(h73Var);
                }
                k73Var.n = true;
                k73Var.postDelayed(h73Var, 200L);
                k73Var.h.run();
                return true;
            case 2:
                return true;
            default:
                return super.onDown(motionEvent);
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        lw0 lw0Var;
        byte b = this.a;
        ViewGroup viewGroup = this.c;
        switch (b) {
            case 0:
                r32 r32Var = (r32) viewGroup;
                if (r32Var.d || !r32Var.N) {
                    return false;
                }
                if (r32Var.K && !r32Var.M) {
                    return false;
                }
                if (r32Var.O && !r32Var.b(false)) {
                    return false;
                }
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                float x2 = motionEvent2.getX();
                float y2 = motionEvent2.getY();
                Typeface typeface = pl.a;
                float f3 = x2 - x;
                float f4 = y2 - y;
                float sqrt = (float) Math.sqrt((f4 * f4) + (f3 * f3));
                float eventTime = motionEvent2.getEventTime() - motionEvent.getEventTime();
                if (f2 >= pl.M(650.0f) && ((sqrt > pl.M(200.0f) || eventTime > 250.0f) && ((lw0Var = r32Var.y) == null || lw0Var.getScrollY() == 0))) {
                    r32Var.x = true;
                    float f5 = r32Var.r;
                    if (f5 < r32Var.I && !r32Var.K) {
                        r32Var.d(0.0f);
                    } else if (r32Var.K && r32Var.M && (r32Var.R == (-r32Var.f) + r32Var.e || (f5 <= (-r7) && f2 < pl.M(1200.0f)))) {
                        r32Var.d((-r32Var.f) + r32Var.e);
                    } else {
                        q32 q32Var = r32Var.G;
                        if (q32Var != null) {
                            q32Var.c(false);
                        }
                    }
                } else {
                    if (f2 > -700.0f) {
                        return false;
                    }
                    float f6 = r32Var.r;
                    float f7 = (-r32Var.f) + r32Var.e;
                    if (f6 <= f7) {
                        return false;
                    }
                    r32Var.x = true;
                    r32Var.d(f7);
                }
                return true;
            case 1:
            default:
                return super.onFling(motionEvent, motionEvent2, f, f2);
            case 2:
                mo8 mo8Var = (mo8) viewGroup;
                if (!mo8Var.f && !mo8Var.h && f >= 600.0f) {
                    mo8Var.e = false;
                    mo8Var.h = false;
                    mo8Var.a(0.0f, f / 6000.0f);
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
        lw0 lw0Var;
        MotionEvent motionEvent3;
        byte b = this.a;
        int i = this.b;
        ViewGroup viewGroup = this.c;
        int i2 = 0;
        switch (b) {
            case 0:
                r32 r32Var = (r32) viewGroup;
                if (r32Var.T) {
                    f3 = f2;
                } else {
                    float f4 = r32Var.S + f2;
                    r32Var.S = f4;
                    float abs = Math.abs(f4);
                    float f5 = r32Var.U;
                    if (abs > f5) {
                        r32Var.T = true;
                        float f6 = r32Var.S;
                        f3 = f6 > 0.0f ? f6 - f5 : f6 + f5;
                    } else {
                        f3 = 0.0f;
                    }
                }
                if (!r32Var.c && !r32Var.d && r32Var.N && (!r32Var.O || r32Var.r != (-r32Var.f) + r32Var.e || r32Var.b(false))) {
                    if (((Boolean) r32Var.J.j(null)).booleanValue() && r32Var.r == (-r32Var.f) + r32Var.e) {
                        r32Var.d = true;
                    } else {
                        float f7 = i;
                        if (Math.abs(f3) >= f7 && Math.abs(f3) * 1.5f >= Math.abs(f) && (r32Var.r != (-r32Var.f) + r32Var.e || (lw0Var = r32Var.y) == null || (f3 < 0.0f && lw0Var.getScrollY() == 0))) {
                            r32Var.c = true;
                            MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                            while (i2 < r32Var.getChildCount()) {
                                r32Var.getChildAt(i2).dispatchTouchEvent(obtain);
                                i2++;
                            }
                            obtain.recycle();
                            return true;
                        }
                        lw0 lw0Var2 = r32Var.y;
                        if (lw0Var2 != null) {
                            break;
                        }
                        if (Math.abs(f) >= f7) {
                            break;
                        }
                    }
                }
                if (r32Var.c) {
                    if (f3 < 0.0f) {
                        float f8 = r32Var.r;
                        if (f8 > (-r32Var.f) + r32Var.e) {
                            r32Var.r = f8 - f3;
                        } else {
                            if (r32Var.y != null) {
                                float scrollY = r5.getScrollY() + f3;
                                r32Var.y.setScrollY((int) yze.a(scrollY, 0.0f, Math.max(r1.getContentHeight(), r32Var.y.getHeight()) - r32Var.e));
                                if (scrollY < 0.0f) {
                                    r32Var.r -= scrollY;
                                }
                            } else {
                                r32Var.r = f8 - f3;
                            }
                        }
                    } else if (f3 > 0.0f) {
                        float f9 = r32Var.r - f3;
                        r32Var.r = f9;
                        if (r32Var.y != null && f9 < (-r32Var.f) + r32Var.e) {
                            float scrollY2 = r1.getScrollY() - ((r32Var.r + r32Var.f) - r32Var.e);
                            r32Var.y.setScrollY((int) yze.a(scrollY2, 0.0f, Math.max(r3.getContentHeight(), r32Var.y.getHeight()) - r32Var.e));
                        }
                    }
                    float a = yze.a(r32Var.r, (-r32Var.f) + r32Var.e, (r32Var.getHeight() - r32Var.f) + r32Var.e);
                    r32Var.r = a;
                    if (r32Var.K && !r32Var.M) {
                        r32Var.r = Math.min(a, (-r32Var.f) + r32Var.e);
                    }
                    r32Var.c();
                }
                return true;
            case 1:
                k73 k73Var = (k73) viewGroup;
                if (k73Var.n || k73Var.f) {
                    float f10 = i;
                    if (Math.abs(f) >= f10 || Math.abs(f2) >= f10) {
                        k73Var.n = false;
                        k73Var.f = false;
                        k73Var.removeCallbacks(k73Var.r);
                        k73Var.removeCallbacks(k73Var.h);
                    }
                }
                return false;
            default:
                mo8 mo8Var = (mo8) viewGroup;
                if (mo8Var.e || mo8Var.h) {
                    motionEvent3 = motionEvent2;
                } else {
                    if (mo8Var.E || mo8Var.b != 1.0f || f > (-i) || Math.abs(f) < Math.abs(1.5f * f2)) {
                        motionEvent3 = motionEvent2;
                    } else {
                        motionEvent3 = motionEvent2;
                        if (!mo8Var.d(mo8Var.getChildAt(mo8Var.b > 0.5f ? 1 : 0), motionEvent3)) {
                            mo8Var.e = true;
                            MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                            while (i2 < mo8Var.getChildCount()) {
                                mo8Var.getChildAt(i2).dispatchTouchEvent(obtain2);
                                i2++;
                            }
                            obtain2.recycle();
                        }
                    }
                    mo8Var.h = true;
                }
                if (mo8Var.e) {
                    mo8Var.c = -1.0f;
                    mo8Var.b = 1.0f - Math.max(0.0f, Math.min(1.0f, (motionEvent3.getX() - motionEvent.getX()) / mo8Var.getWidth()));
                    mo8Var.c(true);
                }
                return mo8Var.e;
        }
    }
}
