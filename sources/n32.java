// default package

import android.graphics.Typeface;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewGroup;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class n32 extends GestureDetector.SimpleOnGestureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ ViewGroup c;

    public /* synthetic */ n32(ViewGroup viewGroup, int i, byte b) {
        this.a = b;
        this.c = viewGroup;
        this.b = i;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        switch (this.a) {
            case 1:
                i73 i73Var = (i73) this.c;
                f73 f73Var = i73Var.r;
                if (i73Var.n) {
                    i73Var.removeCallbacks(f73Var);
                }
                i73Var.n = true;
                i73Var.postDelayed(f73Var, 200L);
                i73Var.h.run();
                return true;
            case 2:
                return true;
            default:
                return super.onDown(motionEvent);
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        dx0 dx0Var;
        byte b = this.a;
        ViewGroup viewGroup = this.c;
        switch (b) {
            case 0:
                p32 p32Var = (p32) viewGroup;
                if (p32Var.d || !p32Var.Q) {
                    return false;
                }
                if (p32Var.N && !p32Var.P) {
                    return false;
                }
                if (p32Var.R && !p32Var.b(false)) {
                    return false;
                }
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                float x2 = motionEvent2.getX();
                float y2 = motionEvent2.getY();
                Typeface typeface = nm.a;
                float f3 = x2 - x;
                float f4 = y2 - y;
                float sqrt = (float) Math.sqrt((f4 * f4) + (f3 * f3));
                float eventTime = motionEvent2.getEventTime() - motionEvent.getEventTime();
                if (f2 >= nm.M(650.0f) && ((sqrt > nm.M(200.0f) || eventTime > 250.0f) && ((dx0Var = p32Var.y) == null || dx0Var.getScrollY() == 0))) {
                    p32Var.x = true;
                    float f5 = p32Var.r;
                    if (f5 < p32Var.L && !p32Var.N) {
                        p32Var.d(0.0f);
                    } else if (p32Var.N && p32Var.P && (p32Var.U == (-p32Var.f) + p32Var.e || (f5 <= (-r7) && f2 < nm.M(1200.0f)))) {
                        p32Var.d((-p32Var.f) + p32Var.e);
                    } else {
                        o32 o32Var = p32Var.J;
                        if (o32Var != null) {
                            o32Var.d(false);
                        }
                    }
                } else {
                    if (f2 > -700.0f) {
                        return false;
                    }
                    float f6 = p32Var.r;
                    float f7 = (-p32Var.f) + p32Var.e;
                    if (f6 <= f7) {
                        return false;
                    }
                    p32Var.x = true;
                    p32Var.d(f7);
                }
                return true;
            case 1:
            default:
                return super.onFling(motionEvent, motionEvent2, f, f2);
            case 2:
                lt8 lt8Var = (lt8) viewGroup;
                if (!lt8Var.f && !lt8Var.h && f >= 600.0f) {
                    lt8Var.e = false;
                    lt8Var.h = false;
                    lt8Var.a(0.0f, f / 6000.0f);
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
        dx0 dx0Var;
        MotionEvent motionEvent3;
        byte b = this.a;
        int i = this.b;
        ViewGroup viewGroup = this.c;
        int i2 = 0;
        switch (b) {
            case 0:
                p32 p32Var = (p32) viewGroup;
                if (p32Var.W) {
                    f3 = f2;
                } else {
                    float f4 = p32Var.V + f2;
                    p32Var.V = f4;
                    float abs = Math.abs(f4);
                    float f5 = p32Var.a0;
                    if (abs > f5) {
                        p32Var.W = true;
                        float f6 = p32Var.V;
                        f3 = f6 > 0.0f ? f6 - f5 : f6 + f5;
                    } else {
                        f3 = 0.0f;
                    }
                }
                if (!p32Var.c && !p32Var.d && p32Var.Q && (!p32Var.R || p32Var.r != (-p32Var.f) + p32Var.e || p32Var.b(false))) {
                    if (((Boolean) p32Var.M.k(null)).booleanValue() && p32Var.r == (-p32Var.f) + p32Var.e) {
                        p32Var.d = true;
                    } else {
                        float f7 = i;
                        if (Math.abs(f3) >= f7 && Math.abs(f3) * 1.5f >= Math.abs(f) && (p32Var.r != (-p32Var.f) + p32Var.e || (dx0Var = p32Var.y) == null || (f3 < 0.0f && dx0Var.getScrollY() == 0))) {
                            p32Var.c = true;
                            MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                            while (i2 < p32Var.getChildCount()) {
                                p32Var.getChildAt(i2).dispatchTouchEvent(obtain);
                                i2++;
                            }
                            obtain.recycle();
                            return true;
                        }
                        dx0 dx0Var2 = p32Var.y;
                        if (dx0Var2 != null) {
                            break;
                        }
                        if (Math.abs(f) >= f7) {
                            break;
                        }
                    }
                }
                if (p32Var.c) {
                    if (f3 < 0.0f) {
                        float f8 = p32Var.r;
                        if (f8 > (-p32Var.f) + p32Var.e) {
                            p32Var.r = f8 - f3;
                        } else {
                            if (p32Var.y != null) {
                                float scrollY = r5.getScrollY() + f3;
                                p32Var.y.setScrollY((int) mvh.a(scrollY, 0.0f, Math.max(r1.getContentHeight(), p32Var.y.getHeight()) - p32Var.e));
                                if (scrollY < 0.0f) {
                                    p32Var.r -= scrollY;
                                }
                            } else {
                                p32Var.r = f8 - f3;
                            }
                        }
                    } else if (f3 > 0.0f) {
                        float f9 = p32Var.r - f3;
                        p32Var.r = f9;
                        if (p32Var.y != null && f9 < (-p32Var.f) + p32Var.e) {
                            float scrollY2 = r1.getScrollY() - ((p32Var.r + p32Var.f) - p32Var.e);
                            p32Var.y.setScrollY((int) mvh.a(scrollY2, 0.0f, Math.max(r3.getContentHeight(), p32Var.y.getHeight()) - p32Var.e));
                        }
                    }
                    float a = mvh.a(p32Var.r, (-p32Var.f) + p32Var.e, (p32Var.getHeight() - p32Var.f) + p32Var.e);
                    p32Var.r = a;
                    if (p32Var.N && !p32Var.P) {
                        p32Var.r = Math.min(a, (-p32Var.f) + p32Var.e);
                    }
                    p32Var.c();
                }
                return true;
            case 1:
                i73 i73Var = (i73) viewGroup;
                if (i73Var.n || i73Var.f) {
                    float f10 = i;
                    if (Math.abs(f) >= f10 || Math.abs(f2) >= f10) {
                        i73Var.n = false;
                        i73Var.f = false;
                        i73Var.removeCallbacks(i73Var.r);
                        i73Var.removeCallbacks(i73Var.h);
                    }
                }
                return false;
            default:
                lt8 lt8Var = (lt8) viewGroup;
                if (lt8Var.e || lt8Var.h) {
                    motionEvent3 = motionEvent2;
                } else {
                    if (lt8Var.H || lt8Var.b != 1.0f || f > (-i) || Math.abs(f) < Math.abs(1.5f * f2)) {
                        motionEvent3 = motionEvent2;
                    } else {
                        motionEvent3 = motionEvent2;
                        if (!lt8Var.d(lt8Var.getChildAt(lt8Var.b > 0.5f ? 1 : 0), motionEvent3)) {
                            lt8Var.e = true;
                            MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                            while (i2 < lt8Var.getChildCount()) {
                                lt8Var.getChildAt(i2).dispatchTouchEvent(obtain2);
                                i2++;
                            }
                            obtain2.recycle();
                        }
                    }
                    lt8Var.h = true;
                }
                if (lt8Var.e) {
                    lt8Var.c = -1.0f;
                    lt8Var.b = 1.0f - Math.max(0.0f, Math.min(1.0f, (motionEvent3.getX() - motionEvent.getX()) / lt8Var.getWidth()));
                    lt8Var.c(true);
                }
                return lt8Var.e;
        }
    }
}
