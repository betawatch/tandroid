// default package

import android.view.GestureDetector;
import android.view.MotionEvent;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class e51 extends GestureDetector.SimpleOnGestureListener {
    public final /* synthetic */ t41 a;
    public final /* synthetic */ f41 b;

    public e51(f41 f41Var, t41 t41Var) {
        this.b = f41Var;
        this.a = t41Var;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        f41 f41Var = this.b;
        if (f41Var.s) {
            return false;
        }
        jt4 jt4Var = t41.IN_OUT_OFFSET_Y;
        t41 t41Var = this.a;
        f41Var.w = t41Var.c(true);
        f41Var.x = t41Var.c(false);
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        final byte b = 0;
        if (Math.abs(f) <= 2000.0f) {
            return false;
        }
        final byte b2 = 1;
        f41 f41Var = this.b;
        boolean z = (f < 0.0f && f41Var.w) || (f > 0.0f && f41Var.x);
        float signum = Math.signum(f);
        t41 t41Var = this.a;
        a8b a8bVar = new a8b(t41Var, a8b.o, signum * t41Var.getWidth() * 2.0f);
        if (!z) {
            a8bVar.a(new ez3(this) { // from class: c51
                public final /* synthetic */ e51 b;

                {
                    this.b = this;
                }

                @Override // ez3
                public final void a(a8b a8bVar2, boolean z2, float f3, float f4) {
                    byte b3 = b;
                    e51 e51Var = this.b;
                    switch (b3) {
                        case 0:
                            e51Var.b.H.b();
                            break;
                        default:
                            e51Var.b.H.b();
                            break;
                    }
                }
            });
            a8bVar.b(new y30(t41Var, (byte) 2));
        }
        a8bVar.m.a(1.0f);
        a8bVar.m.b(100.0f);
        a8bVar.a = f;
        a8bVar.h();
        if (z) {
            a8b a8bVar2 = new a8b((Object) t41Var, (jt4) a8b.v, 0.0f);
            a8bVar2.a(new ez3(this) { // from class: c51
                public final /* synthetic */ e51 b;

                {
                    this.b = this;
                }

                @Override // ez3
                public final void a(a8b a8bVar22, boolean z2, float f3, float f4) {
                    byte b3 = b2;
                    e51 e51Var = this.b;
                    switch (b3) {
                        case 0:
                            e51Var.b.H.b();
                            break;
                        default:
                            e51Var.b.H.b();
                            break;
                    }
                }
            });
            a8bVar2.b(new d51());
            a8bVar.m.a(1.0f);
            a8bVar.m.b(10.0f);
            a8bVar.a = f;
            a8bVar2.h();
        }
        f41Var.s = true;
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        f41 f41Var = this.b;
        float f3 = f41Var.h + f;
        f41Var.h = f3;
        float f4 = f41Var.n + f2;
        f41Var.n = f4;
        if (Utilities.t(0.0f, 0.0f, f3, f4) > an.e) {
            f41Var.r = true;
        }
        if (!f41Var.d) {
            return false;
        }
        float f5 = f41Var.f - f;
        f41Var.f = f5;
        t41 t41Var = this.a;
        t41Var.setTranslationX(f5);
        float f6 = f41Var.f;
        if (f6 != 0.0f && ((f6 >= 0.0f || !f41Var.w) && (f6 <= 0.0f || !f41Var.x))) {
            return true;
        }
        t41Var.setAlpha(1.0f - (Math.abs(f6) / t41Var.getWidth()));
        return true;
    }
}
