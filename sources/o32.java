// default package

import android.graphics.Typeface;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewGroup;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class o32 extends GestureDetector.SimpleOnGestureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ ViewGroup c;

    public /* synthetic */ o32(ViewGroup viewGroup, int i, byte b) {
        this.a = b;
        this.c = viewGroup;
        this.b = i;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        switch (this.a) {
            case 1:
                j73 j73Var = (j73) this.c;
                g73 g73Var = j73Var.r;
                if (j73Var.n) {
                    j73Var.removeCallbacks(g73Var);
                }
                j73Var.n = true;
                j73Var.postDelayed(g73Var, 200L);
                j73Var.h.run();
                return true;
            case 2:
                return true;
            default:
                return super.onDown(motionEvent);
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        kw0 kw0Var;
        byte b = this.a;
        ViewGroup viewGroup = this.c;
        switch (b) {
            case 0:
                q32 q32Var = (q32) viewGroup;
                if (q32Var.d || !q32Var.N) {
                    return false;
                }
                if (q32Var.K && !q32Var.M) {
                    return false;
                }
                if (q32Var.O && !q32Var.b(false)) {
                    return false;
                }
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                float x2 = motionEvent2.getX();
                float y2 = motionEvent2.getY();
                Typeface typeface = ol.a;
                float f3 = x2 - x;
                float f4 = y2 - y;
                float sqrt = (float) Math.sqrt((f4 * f4) + (f3 * f3));
                float eventTime = motionEvent2.getEventTime() - motionEvent.getEventTime();
                if (f2 >= ol.M(650.0f) && ((sqrt > ol.M(200.0f) || eventTime > 250.0f) && ((kw0Var = q32Var.y) == null || kw0Var.getScrollY() == 0))) {
                    q32Var.x = true;
                    float f5 = q32Var.r;
                    if (f5 < q32Var.I && !q32Var.K) {
                        q32Var.d(0.0f);
                    } else if (q32Var.K && q32Var.M && (q32Var.R == (-q32Var.f) + q32Var.e || (f5 <= (-r7) && f2 < ol.M(1200.0f)))) {
                        q32Var.d((-q32Var.f) + q32Var.e);
                    } else {
                        p32 p32Var = q32Var.G;
                        if (p32Var != null) {
                            p32Var.c(false);
                        }
                    }
                } else {
                    if (f2 > -700.0f) {
                        return false;
                    }
                    float f6 = q32Var.r;
                    float f7 = (-q32Var.f) + q32Var.e;
                    if (f6 <= f7) {
                        return false;
                    }
                    q32Var.x = true;
                    q32Var.d(f7);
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
        kw0 kw0Var;
        MotionEvent motionEvent3;
        byte b = this.a;
        int i = this.b;
        ViewGroup viewGroup = this.c;
        int i2 = 0;
        switch (b) {
            case 0:
                q32 q32Var = (q32) viewGroup;
                if (q32Var.T) {
                    f3 = f2;
                } else {
                    float f4 = q32Var.S + f2;
                    q32Var.S = f4;
                    float abs = Math.abs(f4);
                    float f5 = q32Var.U;
                    if (abs > f5) {
                        q32Var.T = true;
                        float f6 = q32Var.S;
                        f3 = f6 > 0.0f ? f6 - f5 : f6 + f5;
                    } else {
                        f3 = 0.0f;
                    }
                }
                if (!q32Var.c && !q32Var.d && q32Var.N && (!q32Var.O || q32Var.r != (-q32Var.f) + q32Var.e || q32Var.b(false))) {
                    if (((Boolean) q32Var.J.j(null)).booleanValue() && q32Var.r == (-q32Var.f) + q32Var.e) {
                        q32Var.d = true;
                    } else {
                        float f7 = i;
                        if (Math.abs(f3) >= f7 && Math.abs(f3) * 1.5f >= Math.abs(f) && (q32Var.r != (-q32Var.f) + q32Var.e || (kw0Var = q32Var.y) == null || (f3 < 0.0f && kw0Var.getScrollY() == 0))) {
                            q32Var.c = true;
                            MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                            while (i2 < q32Var.getChildCount()) {
                                q32Var.getChildAt(i2).dispatchTouchEvent(obtain);
                                i2++;
                            }
                            obtain.recycle();
                            return true;
                        }
                        kw0 kw0Var2 = q32Var.y;
                        if (kw0Var2 != null) {
                            break;
                        }
                        if (Math.abs(f) >= f7) {
                            break;
                        }
                    }
                }
                if (q32Var.c) {
                    if (f3 < 0.0f) {
                        float f8 = q32Var.r;
                        if (f8 > (-q32Var.f) + q32Var.e) {
                            q32Var.r = f8 - f3;
                        } else {
                            if (q32Var.y != null) {
                                float scrollY = r5.getScrollY() + f3;
                                q32Var.y.setScrollY((int) zze.a(scrollY, 0.0f, Math.max(r1.getContentHeight(), q32Var.y.getHeight()) - q32Var.e));
                                if (scrollY < 0.0f) {
                                    q32Var.r -= scrollY;
                                }
                            } else {
                                q32Var.r = f8 - f3;
                            }
                        }
                    } else if (f3 > 0.0f) {
                        float f9 = q32Var.r - f3;
                        q32Var.r = f9;
                        if (q32Var.y != null && f9 < (-q32Var.f) + q32Var.e) {
                            float scrollY2 = r1.getScrollY() - ((q32Var.r + q32Var.f) - q32Var.e);
                            q32Var.y.setScrollY((int) zze.a(scrollY2, 0.0f, Math.max(r3.getContentHeight(), q32Var.y.getHeight()) - q32Var.e));
                        }
                    }
                    float a = zze.a(q32Var.r, (-q32Var.f) + q32Var.e, (q32Var.getHeight() - q32Var.f) + q32Var.e);
                    q32Var.r = a;
                    if (q32Var.K && !q32Var.M) {
                        q32Var.r = Math.min(a, (-q32Var.f) + q32Var.e);
                    }
                    q32Var.c();
                }
                return true;
            case 1:
                j73 j73Var = (j73) viewGroup;
                if (j73Var.n || j73Var.f) {
                    float f10 = i;
                    if (Math.abs(f) >= f10 || Math.abs(f2) >= f10) {
                        j73Var.n = false;
                        j73Var.f = false;
                        j73Var.removeCallbacks(j73Var.r);
                        j73Var.removeCallbacks(j73Var.h);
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
