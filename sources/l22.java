// default package

import android.graphics.Typeface;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewGroup;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class l22 extends GestureDetector.SimpleOnGestureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ ViewGroup c;

    public /* synthetic */ l22(ViewGroup viewGroup, int i, byte b) {
        this.a = b;
        this.c = viewGroup;
        this.b = i;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        switch (this.a) {
            case 1:
                v53 v53Var = (v53) this.c;
                s53 s53Var = v53Var.r;
                if (v53Var.n) {
                    v53Var.removeCallbacks(s53Var);
                }
                v53Var.n = true;
                v53Var.postDelayed(s53Var, 200L);
                v53Var.h.run();
                return true;
            case 2:
                return true;
            default:
                return super.onDown(motionEvent);
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        nv0 nv0Var;
        byte b = this.a;
        ViewGroup viewGroup = this.c;
        switch (b) {
            case 0:
                n22 n22Var = (n22) viewGroup;
                if (n22Var.d || !n22Var.N) {
                    return false;
                }
                if (n22Var.K && !n22Var.M) {
                    return false;
                }
                if (n22Var.O && !n22Var.b(false)) {
                    return false;
                }
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                float x2 = motionEvent2.getX();
                float y2 = motionEvent2.getY();
                Typeface typeface = hl.a;
                float f3 = x2 - x;
                float f4 = y2 - y;
                float sqrt = (float) Math.sqrt((f4 * f4) + (f3 * f3));
                float eventTime = motionEvent2.getEventTime() - motionEvent.getEventTime();
                if (f2 >= hl.M(650.0f) && ((sqrt > hl.M(200.0f) || eventTime > 250.0f) && ((nv0Var = n22Var.y) == null || nv0Var.getScrollY() == 0))) {
                    n22Var.x = true;
                    float f5 = n22Var.r;
                    if (f5 < n22Var.I && !n22Var.K) {
                        n22Var.d(0.0f);
                    } else if (n22Var.K && n22Var.M && (n22Var.R == (-n22Var.f) + n22Var.e || (f5 <= (-r7) && f2 < hl.M(1200.0f)))) {
                        n22Var.d((-n22Var.f) + n22Var.e);
                    } else {
                        m22 m22Var = n22Var.G;
                        if (m22Var != null) {
                            m22Var.d(false);
                        }
                    }
                } else {
                    if (f2 > -700.0f) {
                        return false;
                    }
                    float f6 = n22Var.r;
                    float f7 = (-n22Var.f) + n22Var.e;
                    if (f6 <= f7) {
                        return false;
                    }
                    n22Var.x = true;
                    n22Var.d(f7);
                }
                return true;
            case 1:
            default:
                return super.onFling(motionEvent, motionEvent2, f, f2);
            case 2:
                rm8 rm8Var = (rm8) viewGroup;
                if (!rm8Var.f && !rm8Var.h && f >= 600.0f) {
                    rm8Var.e = false;
                    rm8Var.h = false;
                    rm8Var.a(0.0f, f / 6000.0f);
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
        nv0 nv0Var;
        MotionEvent motionEvent3;
        byte b = this.a;
        int i = this.b;
        ViewGroup viewGroup = this.c;
        int i2 = 0;
        switch (b) {
            case 0:
                n22 n22Var = (n22) viewGroup;
                if (n22Var.T) {
                    f3 = f2;
                } else {
                    float f4 = n22Var.S + f2;
                    n22Var.S = f4;
                    float abs = Math.abs(f4);
                    float f5 = n22Var.U;
                    if (abs > f5) {
                        n22Var.T = true;
                        float f6 = n22Var.S;
                        f3 = f6 > 0.0f ? f6 - f5 : f6 + f5;
                    } else {
                        f3 = 0.0f;
                    }
                }
                if (!n22Var.c && !n22Var.d && n22Var.N && (!n22Var.O || n22Var.r != (-n22Var.f) + n22Var.e || n22Var.b(false))) {
                    if (((Boolean) n22Var.J.k(null)).booleanValue() && n22Var.r == (-n22Var.f) + n22Var.e) {
                        n22Var.d = true;
                    } else {
                        float f7 = i;
                        if (Math.abs(f3) >= f7 && Math.abs(f3) * 1.5f >= Math.abs(f) && (n22Var.r != (-n22Var.f) + n22Var.e || (nv0Var = n22Var.y) == null || (f3 < 0.0f && nv0Var.getScrollY() == 0))) {
                            n22Var.c = true;
                            MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                            while (i2 < n22Var.getChildCount()) {
                                n22Var.getChildAt(i2).dispatchTouchEvent(obtain);
                                i2++;
                            }
                            obtain.recycle();
                            return true;
                        }
                        nv0 nv0Var2 = n22Var.y;
                        if (nv0Var2 != null) {
                            break;
                        }
                        if (Math.abs(f) >= f7) {
                            break;
                        }
                    }
                }
                if (n22Var.c) {
                    if (f3 < 0.0f) {
                        float f8 = n22Var.r;
                        if (f8 > (-n22Var.f) + n22Var.e) {
                            n22Var.r = f8 - f3;
                        } else {
                            if (n22Var.y != null) {
                                float scrollY = r5.getScrollY() + f3;
                                n22Var.y.setScrollY((int) xxe.a(scrollY, 0.0f, Math.max(r1.getContentHeight(), n22Var.y.getHeight()) - n22Var.e));
                                if (scrollY < 0.0f) {
                                    n22Var.r -= scrollY;
                                }
                            } else {
                                n22Var.r = f8 - f3;
                            }
                        }
                    } else if (f3 > 0.0f) {
                        float f9 = n22Var.r - f3;
                        n22Var.r = f9;
                        if (n22Var.y != null && f9 < (-n22Var.f) + n22Var.e) {
                            float scrollY2 = r1.getScrollY() - ((n22Var.r + n22Var.f) - n22Var.e);
                            n22Var.y.setScrollY((int) xxe.a(scrollY2, 0.0f, Math.max(r3.getContentHeight(), n22Var.y.getHeight()) - n22Var.e));
                        }
                    }
                    float a = xxe.a(n22Var.r, (-n22Var.f) + n22Var.e, (n22Var.getHeight() - n22Var.f) + n22Var.e);
                    n22Var.r = a;
                    if (n22Var.K && !n22Var.M) {
                        n22Var.r = Math.min(a, (-n22Var.f) + n22Var.e);
                    }
                    n22Var.c();
                }
                return true;
            case 1:
                v53 v53Var = (v53) viewGroup;
                if (v53Var.n || v53Var.f) {
                    float f10 = i;
                    if (Math.abs(f) >= f10 || Math.abs(f2) >= f10) {
                        v53Var.n = false;
                        v53Var.f = false;
                        v53Var.removeCallbacks(v53Var.r);
                        v53Var.removeCallbacks(v53Var.h);
                    }
                }
                return false;
            default:
                rm8 rm8Var = (rm8) viewGroup;
                if (rm8Var.e || rm8Var.h) {
                    motionEvent3 = motionEvent2;
                } else {
                    if (rm8Var.E || rm8Var.b != 1.0f || f > (-i) || Math.abs(f) < Math.abs(1.5f * f2)) {
                        motionEvent3 = motionEvent2;
                    } else {
                        motionEvent3 = motionEvent2;
                        if (!rm8Var.d(rm8Var.getChildAt(rm8Var.b > 0.5f ? 1 : 0), motionEvent3)) {
                            rm8Var.e = true;
                            MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                            while (i2 < rm8Var.getChildCount()) {
                                rm8Var.getChildAt(i2).dispatchTouchEvent(obtain2);
                                i2++;
                            }
                            obtain2.recycle();
                        }
                    }
                    rm8Var.h = true;
                }
                if (rm8Var.e) {
                    rm8Var.c = -1.0f;
                    rm8Var.b = 1.0f - Math.max(0.0f, Math.min(1.0f, (motionEvent3.getX() - motionEvent.getX()) / rm8Var.getWidth()));
                    rm8Var.c(true);
                }
                return rm8Var.e;
        }
    }
}
