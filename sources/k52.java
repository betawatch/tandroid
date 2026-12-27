// default package

import android.graphics.Typeface;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewGroup;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class k52 extends GestureDetector.SimpleOnGestureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ ViewGroup c;

    public /* synthetic */ k52(ViewGroup viewGroup, int i, byte b) {
        this.a = b;
        this.c = viewGroup;
        this.b = i;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        switch (this.a) {
            case 1:
                da3 da3Var = (da3) this.c;
                aa3 aa3Var = da3Var.r;
                if (da3Var.n) {
                    da3Var.removeCallbacks(aa3Var);
                }
                da3Var.n = true;
                da3Var.postDelayed(aa3Var, 200L);
                da3Var.h.run();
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
                m52 m52Var = (m52) viewGroup;
                if (m52Var.d || !m52Var.Q) {
                    return false;
                }
                if (m52Var.N && !m52Var.P) {
                    return false;
                }
                if (m52Var.R && !m52Var.b(false)) {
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
                if (f2 >= an.M(650.0f) && ((sqrt > an.M(200.0f) || eventTime > 250.0f) && ((cy0Var = m52Var.y) == null || cy0Var.getScrollY() == 0))) {
                    m52Var.x = true;
                    float f5 = m52Var.r;
                    if (f5 < m52Var.L && !m52Var.N) {
                        m52Var.d(0.0f);
                    } else if (m52Var.N && m52Var.P && (m52Var.U == (-m52Var.f) + m52Var.e || (f5 <= (-r7) && f2 < an.M(1200.0f)))) {
                        m52Var.d((-m52Var.f) + m52Var.e);
                    } else {
                        l52 l52Var = m52Var.J;
                        if (l52Var != null) {
                            l52Var.e(false);
                        }
                    }
                } else {
                    if (f2 > -700.0f) {
                        return false;
                    }
                    float f6 = m52Var.r;
                    float f7 = (-m52Var.f) + m52Var.e;
                    if (f6 <= f7) {
                        return false;
                    }
                    m52Var.x = true;
                    m52Var.d(f7);
                }
                return true;
            case 1:
            default:
                return super.onFling(motionEvent, motionEvent2, f, f2);
            case 2:
                d09 d09Var = (d09) viewGroup;
                if (!d09Var.f && !d09Var.h && f >= 600.0f) {
                    d09Var.e = false;
                    d09Var.h = false;
                    d09Var.a(0.0f, f / 6000.0f);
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
                m52 m52Var = (m52) viewGroup;
                if (m52Var.W) {
                    f3 = f2;
                } else {
                    float f4 = m52Var.V + f2;
                    m52Var.V = f4;
                    float abs = Math.abs(f4);
                    float f5 = m52Var.a0;
                    if (abs > f5) {
                        m52Var.W = true;
                        float f6 = m52Var.V;
                        f3 = f6 > 0.0f ? f6 - f5 : f6 + f5;
                    } else {
                        f3 = 0.0f;
                    }
                }
                if (!m52Var.c && !m52Var.d && m52Var.Q && (!m52Var.R || m52Var.r != (-m52Var.f) + m52Var.e || m52Var.b(false))) {
                    if (((Boolean) m52Var.M.k(null)).booleanValue() && m52Var.r == (-m52Var.f) + m52Var.e) {
                        m52Var.d = true;
                    } else {
                        float f7 = i;
                        if (Math.abs(f3) >= f7 && Math.abs(f3) * 1.5f >= Math.abs(f) && (m52Var.r != (-m52Var.f) + m52Var.e || (cy0Var = m52Var.y) == null || (f3 < 0.0f && cy0Var.getScrollY() == 0))) {
                            m52Var.c = true;
                            MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                            while (i2 < m52Var.getChildCount()) {
                                m52Var.getChildAt(i2).dispatchTouchEvent(obtain);
                                i2++;
                            }
                            obtain.recycle();
                            return true;
                        }
                        cy0 cy0Var2 = m52Var.y;
                        if (cy0Var2 != null) {
                            break;
                        }
                        if (Math.abs(f) >= f7) {
                            break;
                        }
                    }
                }
                if (m52Var.c) {
                    if (f3 < 0.0f) {
                        float f8 = m52Var.r;
                        if (f8 > (-m52Var.f) + m52Var.e) {
                            m52Var.r = f8 - f3;
                        } else {
                            if (m52Var.y != null) {
                                float scrollY = r5.getScrollY() + f3;
                                m52Var.y.setScrollY((int) x0h.a(scrollY, 0.0f, Math.max(r1.getContentHeight(), m52Var.y.getHeight()) - m52Var.e));
                                if (scrollY < 0.0f) {
                                    m52Var.r -= scrollY;
                                }
                            } else {
                                m52Var.r = f8 - f3;
                            }
                        }
                    } else if (f3 > 0.0f) {
                        float f9 = m52Var.r - f3;
                        m52Var.r = f9;
                        if (m52Var.y != null && f9 < (-m52Var.f) + m52Var.e) {
                            float scrollY2 = r1.getScrollY() - ((m52Var.r + m52Var.f) - m52Var.e);
                            m52Var.y.setScrollY((int) x0h.a(scrollY2, 0.0f, Math.max(r3.getContentHeight(), m52Var.y.getHeight()) - m52Var.e));
                        }
                    }
                    float a = x0h.a(m52Var.r, (-m52Var.f) + m52Var.e, (m52Var.getHeight() - m52Var.f) + m52Var.e);
                    m52Var.r = a;
                    if (m52Var.N && !m52Var.P) {
                        m52Var.r = Math.min(a, (-m52Var.f) + m52Var.e);
                    }
                    m52Var.c();
                }
                return true;
            case 1:
                da3 da3Var = (da3) viewGroup;
                if (da3Var.n || da3Var.f) {
                    float f10 = i;
                    if (Math.abs(f) >= f10 || Math.abs(f2) >= f10) {
                        da3Var.n = false;
                        da3Var.f = false;
                        da3Var.removeCallbacks(da3Var.r);
                        da3Var.removeCallbacks(da3Var.h);
                    }
                }
                return false;
            default:
                d09 d09Var = (d09) viewGroup;
                if (d09Var.e || d09Var.h) {
                    motionEvent3 = motionEvent2;
                } else {
                    if (d09Var.H || d09Var.b != 1.0f || f > (-i) || Math.abs(f) < Math.abs(1.5f * f2)) {
                        motionEvent3 = motionEvent2;
                    } else {
                        motionEvent3 = motionEvent2;
                        if (!d09Var.d(d09Var.getChildAt(d09Var.b > 0.5f ? 1 : 0), motionEvent3)) {
                            d09Var.e = true;
                            MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                            while (i2 < d09Var.getChildCount()) {
                                d09Var.getChildAt(i2).dispatchTouchEvent(obtain2);
                                i2++;
                            }
                            obtain2.recycle();
                        }
                    }
                    d09Var.h = true;
                }
                if (d09Var.e) {
                    d09Var.c = -1.0f;
                    d09Var.b = 1.0f - Math.max(0.0f, Math.min(1.0f, (motionEvent3.getX() - motionEvent.getX()) / d09Var.getWidth()));
                    d09Var.c(true);
                }
                return d09Var.e;
        }
    }
}
