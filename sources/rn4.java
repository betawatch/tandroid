// default package

import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final class rn4 extends hx4 {
    public float a;
    public float b;
    public final /* synthetic */ int c;
    public final /* synthetic */ wn4 d;

    public rn4(wn4 wn4Var, int i) {
        this.d = wn4Var;
        this.c = i;
    }

    @Override // hx4
    public final boolean a() {
        wn4 wn4Var = this.d;
        return (wn4Var.d || wn4Var.N || wn4Var.K || !wn4Var.c()) ? false : true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        wn4 wn4Var = this.d;
        yjc yjcVar = wn4Var.I;
        yi8 yi8Var = wn4Var.b;
        if (wn4Var.b() && wn4Var.c()) {
            boolean z = motionEvent.getX() >= ((float) wn4Var.A) * 0.5f;
            long duration = yi8Var.getDuration();
            long k = yi8Var.k();
            long j = (z ? 10000 : -10000) + k;
            if (j > duration) {
                j = duration;
            } else if (j < 0) {
                if (j >= -9000) {
                    j = 0;
                }
                return true;
            }
            if (k != j) {
                yjcVar.c(true);
                yjcVar.b(!z);
                long j2 = yjcVar.o + 10000;
                yjcVar.o = j2;
                yjcVar.p = ue6.G((int) (j2 / 1000), "Seconds", new Object[0]);
                yi8Var.d(j);
                yjcVar.e(0L);
                wn4Var.L = j / duration;
                un4 un4Var = wn4Var.q;
                if (un4Var != null) {
                    un4Var.invalidate();
                }
                nn4 nn4Var = wn4Var.o;
                if (nn4Var != null) {
                    nn4Var.invalidate();
                }
                if (!wn4Var.x) {
                    wn4Var.x = true;
                    wn4Var.q(true);
                    if (!wn4Var.z) {
                        wn4Var.z = true;
                        gl.e3(wn4Var.V, 2500L);
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        wn4 wn4Var = this.d;
        if (wn4Var.x) {
            for (int i = 1; i < wn4Var.k.getChildCount(); i++) {
                View childAt = wn4Var.k.getChildAt(i);
                if (childAt.dispatchTouchEvent(motionEvent)) {
                    wn4Var.w = childAt;
                    return true;
                }
            }
        }
        this.a = wn4Var.E;
        this.b = wn4Var.F;
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        wn4 wn4Var = this.d;
        if (wn4Var.d && wn4Var.u && wn4Var.h() > 0.0f && Math.abs(f) > gl.M(800.0f)) {
            if ((f < 0.0f) == ((((float) wn4Var.A) / 2.0f) + wn4Var.E < ((float) gl.q.x) / 2.0f)) {
                wn4Var.o();
                return true;
            }
        }
        if (!wn4Var.u || wn4Var.v) {
            return false;
        }
        uua uuaVar = wn4Var.G;
        uuaVar.a = f;
        uuaVar.b = wn4Var.E;
        uuaVar.c = true;
        uuaVar.m.i = wn4.p((f / 7.0f) + r6, wn4Var.A);
        wn4Var.G.h();
        uua uuaVar2 = wn4Var.H;
        uuaVar2.a = f2;
        uuaVar2.b = wn4Var.F;
        uuaVar2.c = true;
        uuaVar2.m.i = wn4.e((f2 / 10.0f) + r6, wn4Var.B);
        wn4Var.H.h();
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        wn4 wn4Var = this.d;
        WindowManager.LayoutParams layoutParams = wn4Var.f;
        if (!wn4Var.u && wn4Var.y == null && !wn4Var.v) {
            float abs = Math.abs(f);
            float f3 = this.c;
            if (abs >= f3 || Math.abs(f2) >= f3) {
                wn4Var.u = true;
                wn4Var.G.d();
                wn4Var.H.d();
                wn4Var.R = false;
                wn4Var.b.Q();
                gl.r(wn4Var.T);
            }
        }
        if (wn4Var.u && motionEvent != null) {
            float rawX = (motionEvent2.getRawX() + this.a) - motionEvent.getRawX();
            float rawY = (motionEvent2.getRawY() + this.b) - motionEvent.getRawY();
            wn4Var.F = rawY;
            uua uuaVar = wn4Var.G;
            if (uuaVar.f) {
                uuaVar.m.i = rawX;
            } else {
                wn4Var.E = rawX;
                layoutParams.x = (int) rawX;
            }
            layoutParams.y = (int) rawY;
            wn4Var.v();
            if (wn4Var.d) {
                wn4Var.j.setAlpha(1.0f - (bze.a(wn4Var.h() / (wn4Var.A / 2.0f), 0.0f, 1.0f) * 0.5f));
            }
        }
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        wn4 wn4Var = this.d;
        on4 on4Var = wn4Var.V;
        if (wn4Var.d) {
            wn4Var.r();
            return true;
        }
        if (wn4Var.y == null) {
            if (wn4Var.z) {
                gl.r(on4Var);
                wn4Var.z = false;
            }
            boolean z = !wn4Var.x;
            wn4Var.x = z;
            wn4Var.q(z);
            if (wn4Var.x) {
                gl.e3(on4Var, 2500L);
                wn4Var.z = true;
            }
        }
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        if (a()) {
            return super.onSingleTapUp(motionEvent);
        }
        onSingleTapConfirmed(motionEvent);
        return true;
    }
}
