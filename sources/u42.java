// default package

import android.graphics.Typeface;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewGroup;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class u42 extends GestureDetector.SimpleOnGestureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ ViewGroup c;

    public /* synthetic */ u42(ViewGroup viewGroup, int i, byte b) {
        this.a = b;
        this.c = viewGroup;
        this.b = i;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        switch (this.a) {
            case 1:
                i93 i93Var = (i93) this.c;
                f93 f93Var = i93Var.r;
                if (i93Var.n) {
                    i93Var.removeCallbacks(f93Var);
                }
                i93Var.n = true;
                i93Var.postDelayed(f93Var, 200L);
                i93Var.h.run();
                return true;
            case 2:
                return true;
            default:
                return super.onDown(motionEvent);
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        ix0 ix0Var;
        byte b = this.a;
        ViewGroup viewGroup = this.c;
        switch (b) {
            case 0:
                w42 w42Var = (w42) viewGroup;
                if (w42Var.d || !w42Var.Q) {
                    return false;
                }
                if (w42Var.N && !w42Var.P) {
                    return false;
                }
                if (w42Var.R && !w42Var.b(false)) {
                    return false;
                }
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                float x2 = motionEvent2.getX();
                float y2 = motionEvent2.getY();
                Typeface typeface = cm.a;
                float f3 = x2 - x;
                float f4 = y2 - y;
                float sqrt = (float) Math.sqrt((f4 * f4) + (f3 * f3));
                float eventTime = motionEvent2.getEventTime() - motionEvent.getEventTime();
                if (f2 >= cm.M(650.0f) && ((sqrt > cm.M(200.0f) || eventTime > 250.0f) && ((ix0Var = w42Var.y) == null || ix0Var.getScrollY() == 0))) {
                    w42Var.x = true;
                    float f5 = w42Var.r;
                    if (f5 < w42Var.L && !w42Var.N) {
                        w42Var.d(0.0f);
                    } else if (w42Var.N && w42Var.P && (w42Var.U == (-w42Var.f) + w42Var.e || (f5 <= (-r7) && f2 < cm.M(1200.0f)))) {
                        w42Var.d((-w42Var.f) + w42Var.e);
                    } else {
                        v42 v42Var = w42Var.J;
                        if (v42Var != null) {
                            v42Var.d(false);
                        }
                    }
                } else {
                    if (f2 > -700.0f) {
                        return false;
                    }
                    float f6 = w42Var.r;
                    float f7 = (-w42Var.f) + w42Var.e;
                    if (f6 <= f7) {
                        return false;
                    }
                    w42Var.x = true;
                    w42Var.d(f7);
                }
                return true;
            case 1:
            default:
                return super.onFling(motionEvent, motionEvent2, f, f2);
            case 2:
                uy8 uy8Var = (uy8) viewGroup;
                if (!uy8Var.f && !uy8Var.h && f >= 600.0f) {
                    uy8Var.e = false;
                    uy8Var.h = false;
                    uy8Var.a(0.0f, f / 6000.0f);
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
        ix0 ix0Var;
        MotionEvent motionEvent3;
        byte b = this.a;
        int i = this.b;
        ViewGroup viewGroup = this.c;
        int i2 = 0;
        switch (b) {
            case 0:
                w42 w42Var = (w42) viewGroup;
                if (w42Var.W) {
                    f3 = f2;
                } else {
                    float f4 = w42Var.V + f2;
                    w42Var.V = f4;
                    float abs = Math.abs(f4);
                    float f5 = w42Var.a0;
                    if (abs > f5) {
                        w42Var.W = true;
                        float f6 = w42Var.V;
                        f3 = f6 > 0.0f ? f6 - f5 : f6 + f5;
                    } else {
                        f3 = 0.0f;
                    }
                }
                if (!w42Var.c && !w42Var.d && w42Var.Q && (!w42Var.R || w42Var.r != (-w42Var.f) + w42Var.e || w42Var.b(false))) {
                    if (((Boolean) w42Var.M.m(null)).booleanValue() && w42Var.r == (-w42Var.f) + w42Var.e) {
                        w42Var.d = true;
                    } else {
                        float f7 = i;
                        if (Math.abs(f3) >= f7 && Math.abs(f3) * 1.5f >= Math.abs(f) && (w42Var.r != (-w42Var.f) + w42Var.e || (ix0Var = w42Var.y) == null || (f3 < 0.0f && ix0Var.getScrollY() == 0))) {
                            w42Var.c = true;
                            MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                            while (i2 < w42Var.getChildCount()) {
                                w42Var.getChildAt(i2).dispatchTouchEvent(obtain);
                                i2++;
                            }
                            obtain.recycle();
                            return true;
                        }
                        ix0 ix0Var2 = w42Var.y;
                        if (ix0Var2 != null) {
                            break;
                        }
                        if (Math.abs(f) >= f7) {
                            break;
                        }
                    }
                }
                if (w42Var.c) {
                    if (f3 < 0.0f) {
                        float f8 = w42Var.r;
                        if (f8 > (-w42Var.f) + w42Var.e) {
                            w42Var.r = f8 - f3;
                        } else {
                            if (w42Var.y != null) {
                                float scrollY = r5.getScrollY() + f3;
                                w42Var.y.setScrollY((int) dff.a(scrollY, 0.0f, Math.max(r1.getContentHeight(), w42Var.y.getHeight()) - w42Var.e));
                                if (scrollY < 0.0f) {
                                    w42Var.r -= scrollY;
                                }
                            } else {
                                w42Var.r = f8 - f3;
                            }
                        }
                    } else if (f3 > 0.0f) {
                        float f9 = w42Var.r - f3;
                        w42Var.r = f9;
                        if (w42Var.y != null && f9 < (-w42Var.f) + w42Var.e) {
                            float scrollY2 = r1.getScrollY() - ((w42Var.r + w42Var.f) - w42Var.e);
                            w42Var.y.setScrollY((int) dff.a(scrollY2, 0.0f, Math.max(r3.getContentHeight(), w42Var.y.getHeight()) - w42Var.e));
                        }
                    }
                    float a = dff.a(w42Var.r, (-w42Var.f) + w42Var.e, (w42Var.getHeight() - w42Var.f) + w42Var.e);
                    w42Var.r = a;
                    if (w42Var.N && !w42Var.P) {
                        w42Var.r = Math.min(a, (-w42Var.f) + w42Var.e);
                    }
                    w42Var.c();
                }
                return true;
            case 1:
                i93 i93Var = (i93) viewGroup;
                if (i93Var.n || i93Var.f) {
                    float f10 = i;
                    if (Math.abs(f) >= f10 || Math.abs(f2) >= f10) {
                        i93Var.n = false;
                        i93Var.f = false;
                        i93Var.removeCallbacks(i93Var.r);
                        i93Var.removeCallbacks(i93Var.h);
                    }
                }
                return false;
            default:
                uy8 uy8Var = (uy8) viewGroup;
                if (uy8Var.e || uy8Var.h) {
                    motionEvent3 = motionEvent2;
                } else {
                    if (uy8Var.H || uy8Var.b != 1.0f || f > (-i) || Math.abs(f) < Math.abs(1.5f * f2)) {
                        motionEvent3 = motionEvent2;
                    } else {
                        motionEvent3 = motionEvent2;
                        if (!uy8Var.d(uy8Var.getChildAt(uy8Var.b > 0.5f ? 1 : 0), motionEvent3)) {
                            uy8Var.e = true;
                            MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                            while (i2 < uy8Var.getChildCount()) {
                                uy8Var.getChildAt(i2).dispatchTouchEvent(obtain2);
                                i2++;
                            }
                            obtain2.recycle();
                        }
                    }
                    uy8Var.h = true;
                }
                if (uy8Var.e) {
                    uy8Var.c = -1.0f;
                    uy8Var.b = 1.0f - Math.max(0.0f, Math.min(1.0f, (motionEvent3.getX() - motionEvent.getX()) / uy8Var.getWidth()));
                    uy8Var.c(true);
                }
                return uy8Var.e;
        }
    }
}
