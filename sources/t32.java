// default package

import android.graphics.Typeface;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewGroup;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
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
                n73 n73Var = (n73) this.c;
                k73 k73Var = n73Var.r;
                if (n73Var.n) {
                    n73Var.removeCallbacks(k73Var);
                }
                n73Var.n = true;
                n73Var.postDelayed(k73Var, 200L);
                n73Var.h.run();
                return true;
            case 2:
                return true;
            default:
                return super.onDown(motionEvent);
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        qw0 qw0Var;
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
                Typeface typeface = ul.a;
                float f3 = x2 - x;
                float f4 = y2 - y;
                float sqrt = (float) Math.sqrt((f4 * f4) + (f3 * f3));
                float eventTime = motionEvent2.getEventTime() - motionEvent.getEventTime();
                if (f2 >= ul.M(650.0f) && ((sqrt > ul.M(200.0f) || eventTime > 250.0f) && ((qw0Var = v32Var.y) == null || qw0Var.getScrollY() == 0))) {
                    v32Var.x = true;
                    float f5 = v32Var.r;
                    if (f5 < v32Var.I && !v32Var.K) {
                        v32Var.d(0.0f);
                    } else if (v32Var.K && v32Var.M && (v32Var.R == (-v32Var.f) + v32Var.e || (f5 <= (-r7) && f2 < ul.M(1200.0f)))) {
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
                cq8 cq8Var = (cq8) viewGroup;
                if (!cq8Var.f && !cq8Var.h && f >= 600.0f) {
                    cq8Var.e = false;
                    cq8Var.h = false;
                    cq8Var.a(0.0f, f / 6000.0f);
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
        qw0 qw0Var;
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
                    if (((Boolean) v32Var.J.l(null)).booleanValue() && v32Var.r == (-v32Var.f) + v32Var.e) {
                        v32Var.d = true;
                    } else {
                        float f7 = i;
                        if (Math.abs(f3) >= f7 && Math.abs(f3) * 1.5f >= Math.abs(f) && (v32Var.r != (-v32Var.f) + v32Var.e || (qw0Var = v32Var.y) == null || (f3 < 0.0f && qw0Var.getScrollY() == 0))) {
                            v32Var.c = true;
                            MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                            while (i2 < v32Var.getChildCount()) {
                                v32Var.getChildAt(i2).dispatchTouchEvent(obtain);
                                i2++;
                            }
                            obtain.recycle();
                            return true;
                        }
                        qw0 qw0Var2 = v32Var.y;
                        if (qw0Var2 != null) {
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
                                v32Var.y.setScrollY((int) t1f.a(scrollY, 0.0f, Math.max(r1.getContentHeight(), v32Var.y.getHeight()) - v32Var.e));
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
                            v32Var.y.setScrollY((int) t1f.a(scrollY2, 0.0f, Math.max(r3.getContentHeight(), v32Var.y.getHeight()) - v32Var.e));
                        }
                    }
                    float a = t1f.a(v32Var.r, (-v32Var.f) + v32Var.e, (v32Var.getHeight() - v32Var.f) + v32Var.e);
                    v32Var.r = a;
                    if (v32Var.K && !v32Var.M) {
                        v32Var.r = Math.min(a, (-v32Var.f) + v32Var.e);
                    }
                    v32Var.c();
                }
                return true;
            case 1:
                n73 n73Var = (n73) viewGroup;
                if (n73Var.n || n73Var.f) {
                    float f10 = i;
                    if (Math.abs(f) >= f10 || Math.abs(f2) >= f10) {
                        n73Var.n = false;
                        n73Var.f = false;
                        n73Var.removeCallbacks(n73Var.r);
                        n73Var.removeCallbacks(n73Var.h);
                    }
                }
                return false;
            default:
                cq8 cq8Var = (cq8) viewGroup;
                if (cq8Var.e || cq8Var.h) {
                    motionEvent3 = motionEvent2;
                } else {
                    if (cq8Var.E || cq8Var.b != 1.0f || f > (-i) || Math.abs(f) < Math.abs(1.5f * f2)) {
                        motionEvent3 = motionEvent2;
                    } else {
                        motionEvent3 = motionEvent2;
                        if (!cq8Var.d(cq8Var.getChildAt(cq8Var.b > 0.5f ? 1 : 0), motionEvent3)) {
                            cq8Var.e = true;
                            MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                            while (i2 < cq8Var.getChildCount()) {
                                cq8Var.getChildAt(i2).dispatchTouchEvent(obtain2);
                                i2++;
                            }
                            obtain2.recycle();
                        }
                    }
                    cq8Var.h = true;
                }
                if (cq8Var.e) {
                    cq8Var.c = -1.0f;
                    cq8Var.b = 1.0f - Math.max(0.0f, Math.min(1.0f, (motionEvent3.getX() - motionEvent.getX()) / cq8Var.getWidth()));
                    cq8Var.c(true);
                }
                return cq8Var.e;
        }
    }
}
