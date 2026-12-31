// default package

import android.graphics.Typeface;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewGroup;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class j22 extends GestureDetector.SimpleOnGestureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ ViewGroup c;

    public /* synthetic */ j22(ViewGroup viewGroup, int i, byte b) {
        this.a = b;
        this.c = viewGroup;
        this.b = i;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        switch (this.a) {
            case 1:
                s53 s53Var = (s53) this.c;
                p53 p53Var = s53Var.r;
                if (s53Var.n) {
                    s53Var.removeCallbacks(p53Var);
                }
                s53Var.n = true;
                s53Var.postDelayed(p53Var, 200L);
                s53Var.h.run();
                return true;
            case 2:
                return true;
            default:
                return super.onDown(motionEvent);
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        sw0 sw0Var;
        byte b = this.a;
        ViewGroup viewGroup = this.c;
        switch (b) {
            case 0:
                l22 l22Var = (l22) viewGroup;
                if (l22Var.d || !l22Var.Q) {
                    return false;
                }
                if (l22Var.N && !l22Var.P) {
                    return false;
                }
                if (l22Var.R && !l22Var.b(false)) {
                    return false;
                }
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                float x2 = motionEvent2.getX();
                float y2 = motionEvent2.getY();
                Typeface typeface = pm.a;
                float f3 = x2 - x;
                float f4 = y2 - y;
                float sqrt = (float) Math.sqrt((f4 * f4) + (f3 * f3));
                float eventTime = motionEvent2.getEventTime() - motionEvent.getEventTime();
                if (f2 >= pm.M(650.0f) && ((sqrt > pm.M(200.0f) || eventTime > 250.0f) && ((sw0Var = l22Var.y) == null || sw0Var.getScrollY() == 0))) {
                    l22Var.x = true;
                    float f5 = l22Var.r;
                    if (f5 < l22Var.L && !l22Var.N) {
                        l22Var.d(0.0f);
                    } else if (l22Var.N && l22Var.P && (l22Var.U == (-l22Var.f) + l22Var.e || (f5 <= (-r7) && f2 < pm.M(1200.0f)))) {
                        l22Var.d((-l22Var.f) + l22Var.e);
                    } else {
                        k22 k22Var = l22Var.J;
                        if (k22Var != null) {
                            k22Var.d(false);
                        }
                    }
                } else {
                    if (f2 > -700.0f) {
                        return false;
                    }
                    float f6 = l22Var.r;
                    float f7 = (-l22Var.f) + l22Var.e;
                    if (f6 <= f7) {
                        return false;
                    }
                    l22Var.x = true;
                    l22Var.d(f7);
                }
                return true;
            case 1:
            default:
                return super.onFling(motionEvent, motionEvent2, f, f2);
            case 2:
                no8 no8Var = (no8) viewGroup;
                if (!no8Var.f && !no8Var.h && f >= 600.0f) {
                    no8Var.e = false;
                    no8Var.h = false;
                    no8Var.a(0.0f, f / 6000.0f);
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
        sw0 sw0Var;
        MotionEvent motionEvent3;
        byte b = this.a;
        int i = this.b;
        ViewGroup viewGroup = this.c;
        int i2 = 0;
        switch (b) {
            case 0:
                l22 l22Var = (l22) viewGroup;
                if (l22Var.W) {
                    f3 = f2;
                } else {
                    float f4 = l22Var.V + f2;
                    l22Var.V = f4;
                    float abs = Math.abs(f4);
                    float f5 = l22Var.a0;
                    if (abs > f5) {
                        l22Var.W = true;
                        float f6 = l22Var.V;
                        f3 = f6 > 0.0f ? f6 - f5 : f6 + f5;
                    } else {
                        f3 = 0.0f;
                    }
                }
                if (!l22Var.c && !l22Var.d && l22Var.Q && (!l22Var.R || l22Var.r != (-l22Var.f) + l22Var.e || l22Var.b(false))) {
                    if (((Boolean) l22Var.M.k(null)).booleanValue() && l22Var.r == (-l22Var.f) + l22Var.e) {
                        l22Var.d = true;
                    } else {
                        float f7 = i;
                        if (Math.abs(f3) >= f7 && Math.abs(f3) * 1.5f >= Math.abs(f) && (l22Var.r != (-l22Var.f) + l22Var.e || (sw0Var = l22Var.y) == null || (f3 < 0.0f && sw0Var.getScrollY() == 0))) {
                            l22Var.c = true;
                            MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                            while (i2 < l22Var.getChildCount()) {
                                l22Var.getChildAt(i2).dispatchTouchEvent(obtain);
                                i2++;
                            }
                            obtain.recycle();
                            return true;
                        }
                        sw0 sw0Var2 = l22Var.y;
                        if (sw0Var2 != null) {
                            break;
                        }
                        if (Math.abs(f) >= f7) {
                            break;
                        }
                    }
                }
                if (l22Var.c) {
                    if (f3 < 0.0f) {
                        float f8 = l22Var.r;
                        if (f8 > (-l22Var.f) + l22Var.e) {
                            l22Var.r = f8 - f3;
                        } else {
                            if (l22Var.y != null) {
                                float scrollY = r5.getScrollY() + f3;
                                l22Var.y.setScrollY((int) o3i.a(scrollY, 0.0f, Math.max(r1.getContentHeight(), l22Var.y.getHeight()) - l22Var.e));
                                if (scrollY < 0.0f) {
                                    l22Var.r -= scrollY;
                                }
                            } else {
                                l22Var.r = f8 - f3;
                            }
                        }
                    } else if (f3 > 0.0f) {
                        float f9 = l22Var.r - f3;
                        l22Var.r = f9;
                        if (l22Var.y != null && f9 < (-l22Var.f) + l22Var.e) {
                            float scrollY2 = r1.getScrollY() - ((l22Var.r + l22Var.f) - l22Var.e);
                            l22Var.y.setScrollY((int) o3i.a(scrollY2, 0.0f, Math.max(r3.getContentHeight(), l22Var.y.getHeight()) - l22Var.e));
                        }
                    }
                    float a = o3i.a(l22Var.r, (-l22Var.f) + l22Var.e, (l22Var.getHeight() - l22Var.f) + l22Var.e);
                    l22Var.r = a;
                    if (l22Var.N && !l22Var.P) {
                        l22Var.r = Math.min(a, (-l22Var.f) + l22Var.e);
                    }
                    l22Var.c();
                }
                return true;
            case 1:
                s53 s53Var = (s53) viewGroup;
                if (s53Var.n || s53Var.f) {
                    float f10 = i;
                    if (Math.abs(f) >= f10 || Math.abs(f2) >= f10) {
                        s53Var.n = false;
                        s53Var.f = false;
                        s53Var.removeCallbacks(s53Var.r);
                        s53Var.removeCallbacks(s53Var.h);
                    }
                }
                return false;
            default:
                no8 no8Var = (no8) viewGroup;
                if (no8Var.e || no8Var.h) {
                    motionEvent3 = motionEvent2;
                } else {
                    if (no8Var.H || no8Var.b != 1.0f || f > (-i) || Math.abs(f) < Math.abs(1.5f * f2)) {
                        motionEvent3 = motionEvent2;
                    } else {
                        motionEvent3 = motionEvent2;
                        if (!no8Var.d(no8Var.getChildAt(no8Var.b > 0.5f ? 1 : 0), motionEvent3)) {
                            no8Var.e = true;
                            MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                            while (i2 < no8Var.getChildCount()) {
                                no8Var.getChildAt(i2).dispatchTouchEvent(obtain2);
                                i2++;
                            }
                            obtain2.recycle();
                        }
                    }
                    no8Var.h = true;
                }
                if (no8Var.e) {
                    no8Var.c = -1.0f;
                    no8Var.b = 1.0f - Math.max(0.0f, Math.min(1.0f, (motionEvent3.getX() - motionEvent.getX()) / no8Var.getWidth()));
                    no8Var.c(true);
                }
                return no8Var.e;
        }
    }
}
