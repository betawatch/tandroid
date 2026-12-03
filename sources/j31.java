// default package

import android.view.GestureDetector;
import android.view.MotionEvent;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class j31 extends GestureDetector.SimpleOnGestureListener {
    public final /* synthetic */ y21 a;
    public final /* synthetic */ k21 b;

    public j31(k21 k21Var, y21 y21Var) {
        this.b = k21Var;
        this.a = y21Var;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        k21 k21Var = this.b;
        if (k21Var.s) {
            return false;
        }
        on4 on4Var = y21.IN_OUT_OFFSET_Y;
        y21 y21Var = this.a;
        k21Var.w = y21Var.c(true);
        k21Var.x = y21Var.c(false);
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        final byte b = 0;
        if (Math.abs(f) <= 2000.0f) {
            return false;
        }
        final byte b2 = 1;
        k21 k21Var = this.b;
        boolean z = (f < 0.0f && k21Var.w) || (f > 0.0f && k21Var.x);
        float signum = Math.signum(f);
        y21 y21Var = this.a;
        nva nvaVar = new nva(y21Var, nva.o, signum * y21Var.getWidth() * 2.0f);
        if (!z) {
            nvaVar.a(new su3(this) { // from class: h31
                public final /* synthetic */ j31 b;

                {
                    this.b = this;
                }

                @Override // su3
                public final void a(nva nvaVar2, boolean z2, float f3, float f4) {
                    byte b3 = b;
                    j31 j31Var = this.b;
                    switch (b3) {
                        case 0:
                            j31Var.b.E.b();
                            break;
                        default:
                            j31Var.b.E.b();
                            break;
                    }
                }
            });
            nvaVar.b(new g20(y21Var, (byte) 2));
        }
        nvaVar.m.a(1.0f);
        nvaVar.m.b(100.0f);
        nvaVar.a = f;
        nvaVar.h();
        if (z) {
            nva nvaVar2 = new nva((Object) y21Var, (on4) nva.v, 0.0f);
            nvaVar2.a(new su3(this) { // from class: h31
                public final /* synthetic */ j31 b;

                {
                    this.b = this;
                }

                @Override // su3
                public final void a(nva nvaVar22, boolean z2, float f3, float f4) {
                    byte b3 = b2;
                    j31 j31Var = this.b;
                    switch (b3) {
                        case 0:
                            j31Var.b.E.b();
                            break;
                        default:
                            j31Var.b.E.b();
                            break;
                    }
                }
            });
            nvaVar2.b(new i31());
            nvaVar.m.a(1.0f);
            nvaVar.m.b(10.0f);
            nvaVar.a = f;
            nvaVar2.h();
        }
        k21Var.s = true;
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        k21 k21Var = this.b;
        float f3 = k21Var.h + f;
        k21Var.h = f3;
        float f4 = k21Var.n + f2;
        k21Var.n = f4;
        if (Utilities.t(0.0f, 0.0f, f3, f4) > pl.e) {
            k21Var.r = true;
        }
        if (!k21Var.d) {
            return false;
        }
        float f5 = k21Var.f - f;
        k21Var.f = f5;
        y21 y21Var = this.a;
        y21Var.setTranslationX(f5);
        float f6 = k21Var.f;
        if (f6 != 0.0f && ((f6 >= 0.0f || !k21Var.w) && (f6 <= 0.0f || !k21Var.x))) {
            return true;
        }
        y21Var.setAlpha(1.0f - (Math.abs(f6) / y21Var.getWidth()));
        return true;
    }
}
