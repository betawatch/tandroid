// default package

import android.view.GestureDetector;
import android.view.MotionEvent;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class j51 extends GestureDetector.SimpleOnGestureListener {
    public final /* synthetic */ y41 a;
    public final /* synthetic */ k41 b;

    public j51(k41 k41Var, y41 y41Var) {
        this.b = k41Var;
        this.a = y41Var;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        k41 k41Var = this.b;
        if (k41Var.s) {
            return false;
        }
        pt4 pt4Var = y41.IN_OUT_OFFSET_Y;
        y41 y41Var = this.a;
        k41Var.w = y41Var.c(true);
        k41Var.x = y41Var.c(false);
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        final byte b = 0;
        if (Math.abs(f) <= 2000.0f) {
            return false;
        }
        final byte b2 = 1;
        k41 k41Var = this.b;
        boolean z = (f < 0.0f && k41Var.w) || (f > 0.0f && k41Var.x);
        float signum = Math.signum(f);
        y41 y41Var = this.a;
        h8b h8bVar = new h8b(y41Var, h8b.o, signum * y41Var.getWidth() * 2.0f);
        if (!z) {
            h8bVar.a(new jz3(this) { // from class: h51
                public final /* synthetic */ j51 b;

                {
                    this.b = this;
                }

                @Override // jz3
                public final void a(h8b h8bVar2, boolean z2, float f3, float f4) {
                    byte b3 = b;
                    j51 j51Var = this.b;
                    switch (b3) {
                        case 0:
                            j51Var.b.H.b();
                            break;
                        default:
                            j51Var.b.H.b();
                            break;
                    }
                }
            });
            h8bVar.b(new a40(y41Var, (byte) 2));
        }
        h8bVar.m.a(1.0f);
        h8bVar.m.b(100.0f);
        h8bVar.a = f;
        h8bVar.h();
        if (z) {
            h8b h8bVar2 = new h8b((Object) y41Var, (pt4) h8b.v, 0.0f);
            h8bVar2.a(new jz3(this) { // from class: h51
                public final /* synthetic */ j51 b;

                {
                    this.b = this;
                }

                @Override // jz3
                public final void a(h8b h8bVar22, boolean z2, float f3, float f4) {
                    byte b3 = b2;
                    j51 j51Var = this.b;
                    switch (b3) {
                        case 0:
                            j51Var.b.H.b();
                            break;
                        default:
                            j51Var.b.H.b();
                            break;
                    }
                }
            });
            h8bVar2.b(new i51());
            h8bVar.m.a(1.0f);
            h8bVar.m.b(10.0f);
            h8bVar.a = f;
            h8bVar2.h();
        }
        k41Var.s = true;
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        k41 k41Var = this.b;
        float f3 = k41Var.h + f;
        k41Var.h = f3;
        float f4 = k41Var.n + f2;
        k41Var.n = f4;
        if (Utilities.t(0.0f, 0.0f, f3, f4) > cn.e) {
            k41Var.r = true;
        }
        if (!k41Var.d) {
            return false;
        }
        float f5 = k41Var.f - f;
        k41Var.f = f5;
        y41 y41Var = this.a;
        y41Var.setTranslationX(f5);
        float f6 = k41Var.f;
        if (f6 != 0.0f && ((f6 >= 0.0f || !k41Var.w) && (f6 <= 0.0f || !k41Var.x))) {
            return true;
        }
        y41Var.setAlpha(1.0f - (Math.abs(f6) / y41Var.getWidth()));
        return true;
    }
}
