// default package

import android.view.GestureDetector;
import android.view.MotionEvent;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class t31 extends GestureDetector.SimpleOnGestureListener {
    public final /* synthetic */ i31 a;
    public final /* synthetic */ u21 b;

    public t31(u21 u21Var, i31 i31Var) {
        this.b = u21Var;
        this.a = i31Var;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        u21 u21Var = this.b;
        if (u21Var.s) {
            return false;
        }
        qo4 qo4Var = i31.IN_OUT_OFFSET_Y;
        i31 i31Var = this.a;
        u21Var.w = i31Var.c(true);
        u21Var.x = i31Var.c(false);
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        final byte b = 0;
        if (Math.abs(f) <= 2000.0f) {
            return false;
        }
        final byte b2 = 1;
        u21 u21Var = this.b;
        boolean z = (f < 0.0f && u21Var.w) || (f > 0.0f && u21Var.x);
        float signum = Math.signum(f);
        i31 i31Var = this.a;
        jza jzaVar = new jza(i31Var, jza.o, signum * i31Var.getWidth() * 2.0f);
        if (!z) {
            jzaVar.a(new nv3(this) { // from class: r31
                public final /* synthetic */ t31 b;

                {
                    this.b = this;
                }

                @Override // nv3
                public final void a(jza jzaVar2, boolean z2, float f3, float f4) {
                    byte b3 = b;
                    t31 t31Var = this.b;
                    switch (b3) {
                        case 0:
                            t31Var.b.E.b();
                            break;
                        default:
                            t31Var.b.E.b();
                            break;
                    }
                }
            });
            jzaVar.b(new p20(i31Var, (byte) 2));
        }
        jzaVar.m.a(1.0f);
        jzaVar.m.b(100.0f);
        jzaVar.a = f;
        jzaVar.h();
        if (z) {
            jza jzaVar2 = new jza((Object) i31Var, (qo4) jza.v, 0.0f);
            jzaVar2.a(new nv3(this) { // from class: r31
                public final /* synthetic */ t31 b;

                {
                    this.b = this;
                }

                @Override // nv3
                public final void a(jza jzaVar22, boolean z2, float f3, float f4) {
                    byte b3 = b2;
                    t31 t31Var = this.b;
                    switch (b3) {
                        case 0:
                            t31Var.b.E.b();
                            break;
                        default:
                            t31Var.b.E.b();
                            break;
                    }
                }
            });
            jzaVar2.b(new s31());
            jzaVar.m.a(1.0f);
            jzaVar.m.b(10.0f);
            jzaVar.a = f;
            jzaVar2.h();
        }
        u21Var.s = true;
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        u21 u21Var = this.b;
        float f3 = u21Var.h + f;
        u21Var.h = f3;
        float f4 = u21Var.n + f2;
        u21Var.n = f4;
        if (Utilities.t(0.0f, 0.0f, f3, f4) > bm.e) {
            u21Var.r = true;
        }
        if (!u21Var.d) {
            return false;
        }
        float f5 = u21Var.f - f;
        u21Var.f = f5;
        i31 i31Var = this.a;
        i31Var.setTranslationX(f5);
        float f6 = u21Var.f;
        if (f6 != 0.0f && ((f6 >= 0.0f || !u21Var.w) && (f6 <= 0.0f || !u21Var.x))) {
            return true;
        }
        i31Var.setAlpha(1.0f - (Math.abs(f6) / i31Var.getWidth()));
        return true;
    }
}
