// default package

import android.view.GestureDetector;
import android.view.MotionEvent;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class f51 extends GestureDetector.SimpleOnGestureListener {
    public final /* synthetic */ u41 a;
    public final /* synthetic */ g41 b;

    public f51(g41 g41Var, u41 u41Var) {
        this.b = g41Var;
        this.a = u41Var;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        g41 g41Var = this.b;
        if (g41Var.s) {
            return false;
        }
        kt4 kt4Var = u41.IN_OUT_OFFSET_Y;
        u41 u41Var = this.a;
        g41Var.w = u41Var.c(true);
        g41Var.x = u41Var.c(false);
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        final byte b = 0;
        if (Math.abs(f) <= 2000.0f) {
            return false;
        }
        final byte b2 = 1;
        g41 g41Var = this.b;
        boolean z = (f < 0.0f && g41Var.w) || (f > 0.0f && g41Var.x);
        float signum = Math.signum(f);
        u41 u41Var = this.a;
        z8b z8bVar = new z8b(u41Var, z8b.o, signum * u41Var.getWidth() * 2.0f);
        if (!z) {
            z8bVar.a(new fz3(this) { // from class: d51
                public final /* synthetic */ f51 b;

                {
                    this.b = this;
                }

                @Override // fz3
                public final void a(z8b z8bVar2, boolean z2, float f3, float f4) {
                    byte b3 = b;
                    f51 f51Var = this.b;
                    switch (b3) {
                        case 0:
                            f51Var.b.H.b();
                            break;
                        default:
                            f51Var.b.H.b();
                            break;
                    }
                }
            });
            z8bVar.b(new y30(u41Var, (byte) 2));
        }
        z8bVar.m.a(1.0f);
        z8bVar.m.b(100.0f);
        z8bVar.a = f;
        z8bVar.h();
        if (z) {
            z8b z8bVar2 = new z8b((Object) u41Var, (kt4) z8b.v, 0.0f);
            z8bVar2.a(new fz3(this) { // from class: d51
                public final /* synthetic */ f51 b;

                {
                    this.b = this;
                }

                @Override // fz3
                public final void a(z8b z8bVar22, boolean z2, float f3, float f4) {
                    byte b3 = b2;
                    f51 f51Var = this.b;
                    switch (b3) {
                        case 0:
                            f51Var.b.H.b();
                            break;
                        default:
                            f51Var.b.H.b();
                            break;
                    }
                }
            });
            z8bVar2.b(new e51());
            z8bVar.m.a(1.0f);
            z8bVar.m.b(10.0f);
            z8bVar.a = f;
            z8bVar2.h();
        }
        g41Var.s = true;
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        g41 g41Var = this.b;
        float f3 = g41Var.h + f;
        g41Var.h = f3;
        float f4 = g41Var.n + f2;
        g41Var.n = f4;
        if (Utilities.t(0.0f, 0.0f, f3, f4) > an.e) {
            g41Var.r = true;
        }
        if (!g41Var.d) {
            return false;
        }
        float f5 = g41Var.f - f;
        g41Var.f = f5;
        u41 u41Var = this.a;
        u41Var.setTranslationX(f5);
        float f6 = g41Var.f;
        if (f6 != 0.0f && ((f6 >= 0.0f || !g41Var.w) && (f6 <= 0.0f || !g41Var.x))) {
            return true;
        }
        u41Var.setAlpha(1.0f - (Math.abs(f6) / u41Var.getWidth()));
        return true;
    }
}
