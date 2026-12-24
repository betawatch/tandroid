// default package

import android.view.GestureDetector;
import android.view.MotionEvent;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class q31 extends GestureDetector.SimpleOnGestureListener {
    public final /* synthetic */ f31 a;
    public final /* synthetic */ r21 b;

    public q31(r21 r21Var, f31 f31Var) {
        this.b = r21Var;
        this.a = f31Var;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        r21 r21Var = this.b;
        if (r21Var.s) {
            return false;
        }
        ro4 ro4Var = f31.IN_OUT_OFFSET_Y;
        f31 f31Var = this.a;
        r21Var.w = f31Var.c(true);
        r21Var.x = f31Var.c(false);
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        final byte b = 0;
        if (Math.abs(f) <= 2000.0f) {
            return false;
        }
        final byte b2 = 1;
        r21 r21Var = this.b;
        boolean z = (f < 0.0f && r21Var.w) || (f > 0.0f && r21Var.x);
        float signum = Math.signum(f);
        f31 f31Var = this.a;
        l1b l1bVar = new l1b(f31Var, l1b.o, signum * f31Var.getWidth() * 2.0f);
        if (!z) {
            l1bVar.a(new rv3(this) { // from class: o31
                public final /* synthetic */ q31 b;

                {
                    this.b = this;
                }

                @Override // rv3
                public final void a(l1b l1bVar2, boolean z2, float f3, float f4) {
                    byte b3 = b;
                    q31 q31Var = this.b;
                    switch (b3) {
                        case 0:
                            q31Var.b.E.b();
                            break;
                        default:
                            q31Var.b.E.b();
                            break;
                    }
                }
            });
            l1bVar.b(new p20(f31Var, (byte) 2));
        }
        l1bVar.m.a(1.0f);
        l1bVar.m.b(100.0f);
        l1bVar.a = f;
        l1bVar.h();
        if (z) {
            l1b l1bVar2 = new l1b((Object) f31Var, (ro4) l1b.v, 0.0f);
            l1bVar2.a(new rv3(this) { // from class: o31
                public final /* synthetic */ q31 b;

                {
                    this.b = this;
                }

                @Override // rv3
                public final void a(l1b l1bVar22, boolean z2, float f3, float f4) {
                    byte b3 = b2;
                    q31 q31Var = this.b;
                    switch (b3) {
                        case 0:
                            q31Var.b.E.b();
                            break;
                        default:
                            q31Var.b.E.b();
                            break;
                    }
                }
            });
            l1bVar2.b(new p31());
            l1bVar.m.a(1.0f);
            l1bVar.m.b(10.0f);
            l1bVar.a = f;
            l1bVar2.h();
        }
        r21Var.s = true;
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        r21 r21Var = this.b;
        float f3 = r21Var.h + f;
        r21Var.h = f3;
        float f4 = r21Var.n + f2;
        r21Var.n = f4;
        if (Utilities.t(0.0f, 0.0f, f3, f4) > bm.e) {
            r21Var.r = true;
        }
        if (!r21Var.d) {
            return false;
        }
        float f5 = r21Var.f - f;
        r21Var.f = f5;
        f31 f31Var = this.a;
        f31Var.setTranslationX(f5);
        float f6 = r21Var.f;
        if (f6 != 0.0f && ((f6 >= 0.0f || !r21Var.w) && (f6 <= 0.0f || !r21Var.x))) {
            return true;
        }
        f31Var.setAlpha(1.0f - (Math.abs(f6) / f31Var.getWidth()));
        return true;
    }
}
