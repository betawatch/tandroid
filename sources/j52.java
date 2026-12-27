// default package

import android.graphics.Typeface;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewGroup;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class j52 extends GestureDetector.SimpleOnGestureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ ViewGroup c;

    public /* synthetic */ j52(ViewGroup viewGroup, int i, byte b) {
        this.a = b;
        this.c = viewGroup;
        this.b = i;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        switch (this.a) {
            case 1:
                ca3 ca3Var = (ca3) this.c;
                z93 z93Var = ca3Var.r;
                if (ca3Var.n) {
                    ca3Var.removeCallbacks(z93Var);
                }
                ca3Var.n = true;
                ca3Var.postDelayed(z93Var, 200L);
                ca3Var.h.run();
                return true;
            case 2:
                return true;
            default:
                return super.onDown(motionEvent);
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        cy0 cy0Var;
        byte b = this.a;
        ViewGroup viewGroup = this.c;
        switch (b) {
            case 0:
                l52 l52Var = (l52) viewGroup;
                if (l52Var.d || !l52Var.Q) {
                    return false;
                }
                if (l52Var.N && !l52Var.P) {
                    return false;
                }
                if (l52Var.R && !l52Var.b(false)) {
                    return false;
                }
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                float x2 = motionEvent2.getX();
                float y2 = motionEvent2.getY();
                Typeface typeface = an.a;
                float f3 = x2 - x;
                float f4 = y2 - y;
                float sqrt = (float) Math.sqrt((f4 * f4) + (f3 * f3));
                float eventTime = motionEvent2.getEventTime() - motionEvent.getEventTime();
                if (f2 >= an.M(650.0f) && ((sqrt > an.M(200.0f) || eventTime > 250.0f) && ((cy0Var = l52Var.y) == null || cy0Var.getScrollY() == 0))) {
                    l52Var.x = true;
                    float f5 = l52Var.r;
                    if (f5 < l52Var.L && !l52Var.N) {
                        l52Var.d(0.0f);
                    } else if (l52Var.N && l52Var.P && (l52Var.U == (-l52Var.f) + l52Var.e || (f5 <= (-r7) && f2 < an.M(1200.0f)))) {
                        l52Var.d((-l52Var.f) + l52Var.e);
                    } else {
                        k52 k52Var = l52Var.J;
                        if (k52Var != null) {
                            k52Var.e(false);
                        }
                    }
                } else {
                    if (f2 > -700.0f) {
                        return false;
                    }
                    float f6 = l52Var.r;
                    float f7 = (-l52Var.f) + l52Var.e;
                    if (f6 <= f7) {
                        return false;
                    }
                    l52Var.x = true;
                    l52Var.d(f7);
                }
                return true;
            case 1:
            default:
                return super.onFling(motionEvent, motionEvent2, f, f2);
            case 2:
                dz8 dz8Var = (dz8) viewGroup;
                if (!dz8Var.f && !dz8Var.h && f >= 600.0f) {
                    dz8Var.e = false;
                    dz8Var.h = false;
                    dz8Var.a(0.0f, f / 6000.0f);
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
        cy0 cy0Var;
        MotionEvent motionEvent3;
        byte b = this.a;
        int i = this.b;
        ViewGroup viewGroup = this.c;
        int i2 = 0;
        switch (b) {
            case 0:
                l52 l52Var = (l52) viewGroup;
                if (l52Var.W) {
                    f3 = f2;
                } else {
                    float f4 = l52Var.V + f2;
                    l52Var.V = f4;
                    float abs = Math.abs(f4);
                    float f5 = l52Var.a0;
                    if (abs > f5) {
                        l52Var.W = true;
                        float f6 = l52Var.V;
                        f3 = f6 > 0.0f ? f6 - f5 : f6 + f5;
                    } else {
                        f3 = 0.0f;
                    }
                }
                if (!l52Var.c && !l52Var.d && l52Var.Q && (!l52Var.R || l52Var.r != (-l52Var.f) + l52Var.e || l52Var.b(false))) {
                    if (((Boolean) l52Var.M.k(null)).booleanValue() && l52Var.r == (-l52Var.f) + l52Var.e) {
                        l52Var.d = true;
                    } else {
                        float f7 = i;
                        if (Math.abs(f3) >= f7 && Math.abs(f3) * 1.5f >= Math.abs(f) && (l52Var.r != (-l52Var.f) + l52Var.e || (cy0Var = l52Var.y) == null || (f3 < 0.0f && cy0Var.getScrollY() == 0))) {
                            l52Var.c = true;
                            MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                            while (i2 < l52Var.getChildCount()) {
                                l52Var.getChildAt(i2).dispatchTouchEvent(obtain);
                                i2++;
                            }
                            obtain.recycle();
                            return true;
                        }
                        cy0 cy0Var2 = l52Var.y;
                        if (cy0Var2 != null) {
                            break;
                        }
                        if (Math.abs(f) >= f7) {
                            break;
                        }
                    }
                }
                if (l52Var.c) {
                    if (f3 < 0.0f) {
                        float f8 = l52Var.r;
                        if (f8 > (-l52Var.f) + l52Var.e) {
                            l52Var.r = f8 - f3;
                        } else {
                            if (l52Var.y != null) {
                                float scrollY = r5.getScrollY() + f3;
                                l52Var.y.setScrollY((int) lzg.a(scrollY, 0.0f, Math.max(r1.getContentHeight(), l52Var.y.getHeight()) - l52Var.e));
                                if (scrollY < 0.0f) {
                                    l52Var.r -= scrollY;
                                }
                            } else {
                                l52Var.r = f8 - f3;
                            }
                        }
                    } else if (f3 > 0.0f) {
                        float f9 = l52Var.r - f3;
                        l52Var.r = f9;
                        if (l52Var.y != null && f9 < (-l52Var.f) + l52Var.e) {
                            float scrollY2 = r1.getScrollY() - ((l52Var.r + l52Var.f) - l52Var.e);
                            l52Var.y.setScrollY((int) lzg.a(scrollY2, 0.0f, Math.max(r3.getContentHeight(), l52Var.y.getHeight()) - l52Var.e));
                        }
                    }
                    float a = lzg.a(l52Var.r, (-l52Var.f) + l52Var.e, (l52Var.getHeight() - l52Var.f) + l52Var.e);
                    l52Var.r = a;
                    if (l52Var.N && !l52Var.P) {
                        l52Var.r = Math.min(a, (-l52Var.f) + l52Var.e);
                    }
                    l52Var.c();
                }
                return true;
            case 1:
                ca3 ca3Var = (ca3) viewGroup;
                if (ca3Var.n || ca3Var.f) {
                    float f10 = i;
                    if (Math.abs(f) >= f10 || Math.abs(f2) >= f10) {
                        ca3Var.n = false;
                        ca3Var.f = false;
                        ca3Var.removeCallbacks(ca3Var.r);
                        ca3Var.removeCallbacks(ca3Var.h);
                    }
                }
                return false;
            default:
                dz8 dz8Var = (dz8) viewGroup;
                if (dz8Var.e || dz8Var.h) {
                    motionEvent3 = motionEvent2;
                } else {
                    if (dz8Var.H || dz8Var.b != 1.0f || f > (-i) || Math.abs(f) < Math.abs(1.5f * f2)) {
                        motionEvent3 = motionEvent2;
                    } else {
                        motionEvent3 = motionEvent2;
                        if (!dz8Var.d(dz8Var.getChildAt(dz8Var.b > 0.5f ? 1 : 0), motionEvent3)) {
                            dz8Var.e = true;
                            MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                            while (i2 < dz8Var.getChildCount()) {
                                dz8Var.getChildAt(i2).dispatchTouchEvent(obtain2);
                                i2++;
                            }
                            obtain2.recycle();
                        }
                    }
                    dz8Var.h = true;
                }
                if (dz8Var.e) {
                    dz8Var.c = -1.0f;
                    dz8Var.b = 1.0f - Math.max(0.0f, Math.min(1.0f, (motionEvent3.getX() - motionEvent.getX()) / dz8Var.getWidth()));
                    dz8Var.c(true);
                }
                return dz8Var.e;
        }
    }
}
