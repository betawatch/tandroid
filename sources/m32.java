// default package

import android.graphics.Typeface;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewGroup;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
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
                h73 h73Var = (h73) this.c;
                e73 e73Var = h73Var.r;
                if (h73Var.n) {
                    h73Var.removeCallbacks(e73Var);
                }
                h73Var.n = true;
                h73Var.postDelayed(e73Var, 200L);
                h73Var.h.run();
                return true;
            case 2:
                return true;
            default:
                return super.onDown(motionEvent);
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        cx0 cx0Var;
        byte b = this.a;
        ViewGroup viewGroup = this.c;
        switch (b) {
            case 0:
                o32 o32Var = (o32) viewGroup;
                if (o32Var.d || !o32Var.Q) {
                    return false;
                }
                if (o32Var.N && !o32Var.P) {
                    return false;
                }
                if (o32Var.R && !o32Var.b(false)) {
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
                if (f2 >= nm.M(650.0f) && ((sqrt > nm.M(200.0f) || eventTime > 250.0f) && ((cx0Var = o32Var.y) == null || cx0Var.getScrollY() == 0))) {
                    o32Var.x = true;
                    float f5 = o32Var.r;
                    if (f5 < o32Var.L && !o32Var.N) {
                        o32Var.d(0.0f);
                    } else if (o32Var.N && o32Var.P && (o32Var.U == (-o32Var.f) + o32Var.e || (f5 <= (-r7) && f2 < nm.M(1200.0f)))) {
                        o32Var.d((-o32Var.f) + o32Var.e);
                    } else {
                        n32 n32Var = o32Var.J;
                        if (n32Var != null) {
                            n32Var.d(false);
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
                tr8 tr8Var = (tr8) viewGroup;
                if (!tr8Var.f && !tr8Var.h && f >= 600.0f) {
                    tr8Var.e = false;
                    tr8Var.h = false;
                    tr8Var.a(0.0f, f / 6000.0f);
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
        cx0 cx0Var;
        MotionEvent motionEvent3;
        byte b = this.a;
        int i = this.b;
        ViewGroup viewGroup = this.c;
        int i2 = 0;
        switch (b) {
            case 0:
                o32 o32Var = (o32) viewGroup;
                if (o32Var.W) {
                    f3 = f2;
                } else {
                    float f4 = o32Var.V + f2;
                    o32Var.V = f4;
                    float abs = Math.abs(f4);
                    float f5 = o32Var.a0;
                    if (abs > f5) {
                        o32Var.W = true;
                        float f6 = o32Var.V;
                        f3 = f6 > 0.0f ? f6 - f5 : f6 + f5;
                    } else {
                        f3 = 0.0f;
                    }
                }
                if (!o32Var.c && !o32Var.d && o32Var.Q && (!o32Var.R || o32Var.r != (-o32Var.f) + o32Var.e || o32Var.b(false))) {
                    if (((Boolean) o32Var.M.k(null)).booleanValue() && o32Var.r == (-o32Var.f) + o32Var.e) {
                        o32Var.d = true;
                    } else {
                        float f7 = i;
                        if (Math.abs(f3) >= f7 && Math.abs(f3) * 1.5f >= Math.abs(f) && (o32Var.r != (-o32Var.f) + o32Var.e || (cx0Var = o32Var.y) == null || (f3 < 0.0f && cx0Var.getScrollY() == 0))) {
                            o32Var.c = true;
                            MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                            while (i2 < o32Var.getChildCount()) {
                                o32Var.getChildAt(i2).dispatchTouchEvent(obtain);
                                i2++;
                            }
                            obtain.recycle();
                            return true;
                        }
                        cx0 cx0Var2 = o32Var.y;
                        if (cx0Var2 != null) {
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
                                o32Var.y.setScrollY((int) trh.a(scrollY, 0.0f, Math.max(r1.getContentHeight(), o32Var.y.getHeight()) - o32Var.e));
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
                            o32Var.y.setScrollY((int) trh.a(scrollY2, 0.0f, Math.max(r3.getContentHeight(), o32Var.y.getHeight()) - o32Var.e));
                        }
                    }
                    float a = trh.a(o32Var.r, (-o32Var.f) + o32Var.e, (o32Var.getHeight() - o32Var.f) + o32Var.e);
                    o32Var.r = a;
                    if (o32Var.N && !o32Var.P) {
                        o32Var.r = Math.min(a, (-o32Var.f) + o32Var.e);
                    }
                    o32Var.c();
                }
                return true;
            case 1:
                h73 h73Var = (h73) viewGroup;
                if (h73Var.n || h73Var.f) {
                    float f10 = i;
                    if (Math.abs(f) >= f10 || Math.abs(f2) >= f10) {
                        h73Var.n = false;
                        h73Var.f = false;
                        h73Var.removeCallbacks(h73Var.r);
                        h73Var.removeCallbacks(h73Var.h);
                    }
                }
                return false;
            default:
                tr8 tr8Var = (tr8) viewGroup;
                if (tr8Var.e || tr8Var.h) {
                    motionEvent3 = motionEvent2;
                } else {
                    if (tr8Var.H || tr8Var.b != 1.0f || f > (-i) || Math.abs(f) < Math.abs(1.5f * f2)) {
                        motionEvent3 = motionEvent2;
                    } else {
                        motionEvent3 = motionEvent2;
                        if (!tr8Var.d(tr8Var.getChildAt(tr8Var.b > 0.5f ? 1 : 0), motionEvent3)) {
                            tr8Var.e = true;
                            MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                            while (i2 < tr8Var.getChildCount()) {
                                tr8Var.getChildAt(i2).dispatchTouchEvent(obtain2);
                                i2++;
                            }
                            obtain2.recycle();
                        }
                    }
                    tr8Var.h = true;
                }
                if (tr8Var.e) {
                    tr8Var.c = -1.0f;
                    tr8Var.b = 1.0f - Math.max(0.0f, Math.min(1.0f, (motionEvent3.getX() - motionEvent.getX()) / tr8Var.getWidth()));
                    tr8Var.c(true);
                }
                return tr8Var.e;
        }
    }
}
