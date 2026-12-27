// default package

import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class hu4 extends l45 {
    public float a;
    public float b;
    public final /* synthetic */ int c;
    public final /* synthetic */ lu4 d;

    public hu4(lu4 lu4Var, int i) {
        this.d = lu4Var;
        this.c = i;
    }

    @Override // l45
    public final boolean a() {
        lu4 lu4Var = this.d;
        return (lu4Var.d || lu4Var.O || lu4Var.L || !lu4Var.c()) ? false : true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        lu4 lu4Var = this.d;
        jie jieVar = lu4Var.J;
        eu8 eu8Var = lu4Var.b;
        if (lu4Var.b() && lu4Var.c()) {
            boolean z = motionEvent.getX() >= ((float) lu4Var.B) * 0.5f;
            long duration = eu8Var.getDuration();
            long j = eu8Var.j();
            long j2 = (z ? 10000 : -10000) + j;
            if (j2 > duration) {
                j2 = duration;
            } else if (j2 < 0) {
                if (j2 >= -9000) {
                    j2 = 0;
                }
                return true;
            }
            if (j != j2) {
                jieVar.c(true);
                jieVar.b(!z);
                long j3 = jieVar.o + 10000;
                jieVar.o = j3;
                jieVar.p = oo6.G((int) (j3 / 1000), "Seconds", new Object[0]);
                eu8Var.c(j2);
                jieVar.e(0L);
                lu4Var.M = j2 / duration;
                dd ddVar = lu4Var.r;
                if (ddVar != null) {
                    ddVar.invalidate();
                }
                du4 du4Var = lu4Var.p;
                if (du4Var != null) {
                    du4Var.invalidate();
                }
                if (!lu4Var.y) {
                    lu4Var.y = true;
                    lu4Var.q(true);
                    if (!lu4Var.A) {
                        lu4Var.A = true;
                        an.i3(lu4Var.W, 2500L);
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        lu4 lu4Var = this.d;
        if (lu4Var.y) {
            for (int i = 1; i < lu4Var.l.getChildCount(); i++) {
                View childAt = lu4Var.l.getChildAt(i);
                if (childAt.dispatchTouchEvent(motionEvent)) {
                    lu4Var.x = childAt;
                    return true;
                }
            }
        }
        this.a = lu4Var.F;
        this.b = lu4Var.G;
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        lu4 lu4Var = this.d;
        if (lu4Var.d && lu4Var.v && lu4Var.h() > 0.0f && Math.abs(f) > an.M(800.0f)) {
            if ((f < 0.0f) == ((((float) lu4Var.B) / 2.0f) + lu4Var.F < ((float) an.q.x) / 2.0f)) {
                lu4Var.o();
                return true;
            }
        }
        if (!lu4Var.v || lu4Var.w) {
            return false;
        }
        a8b a8bVar = lu4Var.H;
        a8bVar.a = f;
        a8bVar.b = lu4Var.F;
        a8bVar.c = true;
        a8bVar.m.i = lu4.p((f / 7.0f) + r6, lu4Var.B);
        lu4Var.H.h();
        a8b a8bVar2 = lu4Var.I;
        a8bVar2.a = f2;
        a8bVar2.b = lu4Var.G;
        a8bVar2.c = true;
        a8bVar2.m.i = lu4.e((f2 / 10.0f) + r6, lu4Var.C);
        lu4Var.I.h();
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        lu4 lu4Var = this.d;
        WindowManager.LayoutParams layoutParams = lu4Var.g;
        if (!lu4Var.v && lu4Var.z == null && !lu4Var.w) {
            float abs = Math.abs(f);
            float f3 = this.c;
            if (abs >= f3 || Math.abs(f2) >= f3) {
                lu4Var.v = true;
                lu4Var.H.d();
                lu4Var.I.d();
                lu4Var.S = false;
                lu4Var.b.P();
                an.r(lu4Var.U);
            }
        }
        if (lu4Var.v && motionEvent != null) {
            float rawX = (motionEvent2.getRawX() + this.a) - motionEvent.getRawX();
            float rawY = (motionEvent2.getRawY() + this.b) - motionEvent.getRawY();
            lu4Var.G = rawY;
            a8b a8bVar = lu4Var.H;
            if (a8bVar.f) {
                a8bVar.m.i = rawX;
            } else {
                lu4Var.F = rawX;
                layoutParams.x = (int) rawX;
            }
            layoutParams.y = (int) rawY;
            lu4Var.v();
            if (lu4Var.d) {
                lu4Var.k.setAlpha(1.0f - (lzg.a(lu4Var.h() / (lu4Var.B / 2.0f), 0.0f, 1.0f) * 0.5f));
            }
        }
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        lu4 lu4Var = this.d;
        eu4 eu4Var = lu4Var.W;
        if (lu4Var.d) {
            lu4Var.r();
            return true;
        }
        if (lu4Var.z == null) {
            if (lu4Var.A) {
                an.r(eu4Var);
                lu4Var.A = false;
            }
            boolean z = !lu4Var.y;
            lu4Var.y = z;
            lu4Var.q(z);
            if (lu4Var.y) {
                an.i3(eu4Var, 2500L);
                lu4Var.A = true;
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
