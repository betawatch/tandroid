// default package

import android.graphics.Typeface;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewGroup;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class m32 extends GestureDetector.SimpleOnGestureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ ViewGroup c;

    public /* synthetic */ m32(ViewGroup viewGroup, int i, byte b) {
        this.a = b;
        this.c = viewGroup;
        this.b = i;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        switch (this.a) {
            case 1:
                a83 a83Var = (a83) this.c;
                x73 x73Var = a83Var.r;
                if (a83Var.n) {
                    a83Var.removeCallbacks(x73Var);
                }
                a83Var.n = true;
                a83Var.postDelayed(x73Var, 200L);
                a83Var.h.run();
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
                o32 o32Var = (o32) viewGroup;
                if (o32Var.d || !o32Var.N) {
                    return false;
                }
                if (o32Var.K && !o32Var.M) {
                    return false;
                }
                if (o32Var.O && !o32Var.b(false)) {
                    return false;
                }
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                float x2 = motionEvent2.getX();
                float y2 = motionEvent2.getY();
                Typeface typeface = bm.a;
                float f3 = x2 - x;
                float f4 = y2 - y;
                float sqrt = (float) Math.sqrt((f4 * f4) + (f3 * f3));
                float eventTime = motionEvent2.getEventTime() - motionEvent.getEventTime();
                if (f2 >= bm.M(650.0f) && ((sqrt > bm.M(200.0f) || eventTime > 250.0f) && ((qw0Var = o32Var.y) == null || qw0Var.getScrollY() == 0))) {
                    o32Var.x = true;
                    float f5 = o32Var.r;
                    if (f5 < o32Var.I && !o32Var.K) {
                        o32Var.d(0.0f);
                    } else if (o32Var.K && o32Var.M && (o32Var.R == (-o32Var.f) + o32Var.e || (f5 <= (-r7) && f2 < bm.M(1200.0f)))) {
                        o32Var.d((-o32Var.f) + o32Var.e);
                    } else {
                        n32 n32Var = o32Var.G;
                        if (n32Var != null) {
                            n32Var.l(false);
                        }
                    }
                } else {
                    if (f2 > -700.0f) {
                        return false;
                    }
                    float f6 = o32Var.r;
                    float f7 = (-o32Var.f) + o32Var.e;
                    if (f6 <= f7) {
                        return false;
                    }
                    o32Var.x = true;
                    o32Var.d(f7);
                }
                return true;
            case 1:
            default:
                return super.onFling(motionEvent, motionEvent2, f, f2);
            case 2:
                tt8 tt8Var = (tt8) viewGroup;
                if (!tt8Var.f && !tt8Var.h && f >= 600.0f) {
                    tt8Var.e = false;
                    tt8Var.h = false;
                    tt8Var.a(0.0f, f / 6000.0f);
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
                o32 o32Var = (o32) viewGroup;
                if (o32Var.T) {
                    f3 = f2;
                } else {
                    float f4 = o32Var.S + f2;
                    o32Var.S = f4;
                    float abs = Math.abs(f4);
                    float f5 = o32Var.U;
                    if (abs > f5) {
                        o32Var.T = true;
                        float f6 = o32Var.S;
                        f3 = f6 > 0.0f ? f6 - f5 : f6 + f5;
                    } else {
                        f3 = 0.0f;
                    }
                }
                if (!o32Var.c && !o32Var.d && o32Var.N && (!o32Var.O || o32Var.r != (-o32Var.f) + o32Var.e || o32Var.b(false))) {
                    if (((Boolean) o32Var.J.k(null)).booleanValue() && o32Var.r == (-o32Var.f) + o32Var.e) {
                        o32Var.d = true;
                    } else {
                        float f7 = i;
                        if (Math.abs(f3) >= f7 && Math.abs(f3) * 1.5f >= Math.abs(f) && (o32Var.r != (-o32Var.f) + o32Var.e || (qw0Var = o32Var.y) == null || (f3 < 0.0f && qw0Var.getScrollY() == 0))) {
                            o32Var.c = true;
                            MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                            while (i2 < o32Var.getChildCount()) {
                                o32Var.getChildAt(i2).dispatchTouchEvent(obtain);
                                i2++;
                            }
                            obtain.recycle();
                            return true;
                        }
                        qw0 qw0Var2 = o32Var.y;
                        if (qw0Var2 != null) {
                            break;
                        }
                        if (Math.abs(f) >= f7) {
                            break;
                        }
                    }
                }
                if (o32Var.c) {
                    if (f3 < 0.0f) {
                        float f8 = o32Var.r;
                        if (f8 > (-o32Var.f) + o32Var.e) {
                            o32Var.r = f8 - f3;
                        } else {
                            if (o32Var.y != null) {
                                float scrollY = r5.getScrollY() + f3;
                                o32Var.y.setScrollY((int) t7f.a(scrollY, 0.0f, Math.max(r1.getContentHeight(), o32Var.y.getHeight()) - o32Var.e));
                                if (scrollY < 0.0f) {
                                    o32Var.r -= scrollY;
                                }
                            } else {
                                o32Var.r = f8 - f3;
                            }
                        }
                    } else if (f3 > 0.0f) {
                        float f9 = o32Var.r - f3;
                        o32Var.r = f9;
                        if (o32Var.y != null && f9 < (-o32Var.f) + o32Var.e) {
                            float scrollY2 = r1.getScrollY() - ((o32Var.r + o32Var.f) - o32Var.e);
                            o32Var.y.setScrollY((int) t7f.a(scrollY2, 0.0f, Math.max(r3.getContentHeight(), o32Var.y.getHeight()) - o32Var.e));
                        }
                    }
                    float a = t7f.a(o32Var.r, (-o32Var.f) + o32Var.e, (o32Var.getHeight() - o32Var.f) + o32Var.e);
                    o32Var.r = a;
                    if (o32Var.K && !o32Var.M) {
                        o32Var.r = Math.min(a, (-o32Var.f) + o32Var.e);
                    }
                    o32Var.c();
                }
                return true;
            case 1:
                a83 a83Var = (a83) viewGroup;
                if (a83Var.n || a83Var.f) {
                    float f10 = i;
                    if (Math.abs(f) >= f10 || Math.abs(f2) >= f10) {
                        a83Var.n = false;
                        a83Var.f = false;
                        a83Var.removeCallbacks(a83Var.r);
                        a83Var.removeCallbacks(a83Var.h);
                    }
                }
                return false;
            default:
                tt8 tt8Var = (tt8) viewGroup;
                if (tt8Var.e || tt8Var.h) {
                    motionEvent3 = motionEvent2;
                } else {
                    if (tt8Var.E || tt8Var.b != 1.0f || f > (-i) || Math.abs(f) < Math.abs(1.5f * f2)) {
                        motionEvent3 = motionEvent2;
                    } else {
                        motionEvent3 = motionEvent2;
                        if (!tt8Var.d(tt8Var.getChildAt(tt8Var.b > 0.5f ? 1 : 0), motionEvent3)) {
                            tt8Var.e = true;
                            MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                            while (i2 < tt8Var.getChildCount()) {
                                tt8Var.getChildAt(i2).dispatchTouchEvent(obtain2);
                                i2++;
                            }
                            obtain2.recycle();
                        }
                    }
                    tt8Var.h = true;
                }
                if (tt8Var.e) {
                    tt8Var.c = -1.0f;
                    tt8Var.b = 1.0f - Math.max(0.0f, Math.min(1.0f, (motionEvent3.getX() - motionEvent.getX()) / tt8Var.getWidth()));
                    tt8Var.c(true);
                }
                return tt8Var.e;
        }
    }
}
