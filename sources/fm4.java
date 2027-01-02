// default package

import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class fm4 extends cw4 {
    public float a;
    public float b;
    public final /* synthetic */ int c;
    public final /* synthetic */ jm4 d;

    public fm4(jm4 jm4Var, int i) {
        this.d = jm4Var;
        this.c = i;
    }

    @Override // cw4
    public final boolean a() {
        jm4 jm4Var = this.d;
        return (jm4Var.d || jm4Var.O || jm4Var.L || !jm4Var.c()) ? false : true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        jm4 jm4Var = this.d;
        imf imfVar = jm4Var.J;
        yg8 yg8Var = jm4Var.b;
        if (jm4Var.b() && jm4Var.c()) {
            boolean z = motionEvent.getX() >= ((float) jm4Var.B) * 0.5f;
            long duration = yg8Var.getDuration();
            long l = yg8Var.l();
            long j = (z ? 10000 : -10000) + l;
            if (j > duration) {
                j = duration;
            } else if (j < 0) {
                if (j >= -9000) {
                    j = 0;
                }
                return true;
            }
            if (l != j) {
                imfVar.c(true);
                imfVar.b(!z);
                long j2 = imfVar.o + 10000;
                imfVar.o = j2;
                imfVar.p = md6.G((int) (j2 / 1000), "Seconds", new Object[0]);
                yg8Var.f(j);
                imfVar.e(0L);
                jm4Var.M = j / duration;
                bd bdVar = jm4Var.r;
                if (bdVar != null) {
                    bdVar.invalidate();
                }
                bm4 bm4Var = jm4Var.p;
                if (bm4Var != null) {
                    bm4Var.invalidate();
                }
                if (!jm4Var.y) {
                    jm4Var.y = true;
                    jm4Var.q(true);
                    if (!jm4Var.A) {
                        jm4Var.A = true;
                        pm.i3(jm4Var.W, 2500L);
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        jm4 jm4Var = this.d;
        if (jm4Var.y) {
            for (int i = 1; i < jm4Var.l.getChildCount(); i++) {
                View childAt = jm4Var.l.getChildAt(i);
                if (childAt.dispatchTouchEvent(motionEvent)) {
                    jm4Var.x = childAt;
                    return true;
                }
            }
        }
        this.a = jm4Var.F;
        this.b = jm4Var.G;
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        jm4 jm4Var = this.d;
        if (jm4Var.d && jm4Var.v && jm4Var.h() > 0.0f && Math.abs(f) > pm.M(800.0f)) {
            if ((f < 0.0f) == ((((float) jm4Var.B) / 2.0f) + jm4Var.F < ((float) pm.q.x) / 2.0f)) {
                jm4Var.o();
                return true;
            }
        }
        if (!jm4Var.v || jm4Var.w) {
            return false;
        }
        eoa eoaVar = jm4Var.H;
        eoaVar.a = f;
        eoaVar.b = jm4Var.F;
        eoaVar.c = true;
        eoaVar.m.i = jm4.p((f / 7.0f) + r6, jm4Var.B);
        jm4Var.H.h();
        eoa eoaVar2 = jm4Var.I;
        eoaVar2.a = f2;
        eoaVar2.b = jm4Var.G;
        eoaVar2.c = true;
        eoaVar2.m.i = jm4.e((f2 / 10.0f) + r6, jm4Var.C);
        jm4Var.I.h();
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        jm4 jm4Var = this.d;
        WindowManager.LayoutParams layoutParams = jm4Var.g;
        if (!jm4Var.v && jm4Var.z == null && !jm4Var.w) {
            float abs = Math.abs(f);
            float f3 = this.c;
            if (abs >= f3 || Math.abs(f2) >= f3) {
                jm4Var.v = true;
                jm4Var.H.d();
                jm4Var.I.d();
                jm4Var.S = false;
                jm4Var.b.O();
                pm.r(jm4Var.U);
            }
        }
        if (jm4Var.v && motionEvent != null) {
            float rawX = (motionEvent2.getRawX() + this.a) - motionEvent.getRawX();
            float rawY = (motionEvent2.getRawY() + this.b) - motionEvent.getRawY();
            jm4Var.G = rawY;
            eoa eoaVar = jm4Var.H;
            if (eoaVar.f) {
                eoaVar.m.i = rawX;
            } else {
                jm4Var.F = rawX;
                layoutParams.x = (int) rawX;
            }
            layoutParams.y = (int) rawY;
            jm4Var.v();
            if (jm4Var.d) {
                jm4Var.k.setAlpha(1.0f - (s3i.a(jm4Var.h() / (jm4Var.B / 2.0f), 0.0f, 1.0f) * 0.5f));
            }
        }
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        jm4 jm4Var = this.d;
        cm4 cm4Var = jm4Var.W;
        if (jm4Var.d) {
            jm4Var.r();
            return true;
        }
        if (jm4Var.z == null) {
            if (jm4Var.A) {
                pm.r(cm4Var);
                jm4Var.A = false;
            }
            boolean z = !jm4Var.y;
            jm4Var.y = z;
            jm4Var.q(z);
            if (jm4Var.y) {
                pm.i3(cm4Var, 2500L);
                jm4Var.A = true;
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
