// default package

import android.view.GestureDetector;
import android.view.MotionEvent;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class i31 extends GestureDetector.SimpleOnGestureListener {
    public final /* synthetic */ x21 a;
    public final /* synthetic */ j21 b;

    public i31(j21 j21Var, x21 x21Var) {
        this.b = j21Var;
        this.a = x21Var;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        j21 j21Var = this.b;
        if (j21Var.s) {
            return false;
        }
        nn4 nn4Var = x21.IN_OUT_OFFSET_Y;
        x21 x21Var = this.a;
        j21Var.w = x21Var.c(true);
        j21Var.x = x21Var.c(false);
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        final byte b = 0;
        if (Math.abs(f) <= 2000.0f) {
            return false;
        }
        final byte b2 = 1;
        j21 j21Var = this.b;
        boolean z = (f < 0.0f && j21Var.w) || (f > 0.0f && j21Var.x);
        float signum = Math.signum(f);
        x21 x21Var = this.a;
        nva nvaVar = new nva(x21Var, nva.o, signum * x21Var.getWidth() * 2.0f);
        if (!z) {
            nvaVar.a(new ru3(this) { // from class: g31
                public final /* synthetic */ i31 b;

                {
                    this.b = this;
                }

                @Override // ru3
                public final void a(nva nvaVar2, boolean z2, float f3, float f4) {
                    byte b3 = b;
                    i31 i31Var = this.b;
                    switch (b3) {
                        case 0:
                            i31Var.b.E.b();
                            break;
                        default:
                            i31Var.b.E.b();
                            break;
                    }
                }
            });
            nvaVar.b(new f20(x21Var, (byte) 2));
        }
        nvaVar.m.a(1.0f);
        nvaVar.m.b(100.0f);
        nvaVar.a = f;
        nvaVar.h();
        if (z) {
            nva nvaVar2 = new nva((Object) x21Var, (nn4) nva.v, 0.0f);
            nvaVar2.a(new ru3(this) { // from class: g31
                public final /* synthetic */ i31 b;

                {
                    this.b = this;
                }

                @Override // ru3
                public final void a(nva nvaVar22, boolean z2, float f3, float f4) {
                    byte b3 = b2;
                    i31 i31Var = this.b;
                    switch (b3) {
                        case 0:
                            i31Var.b.E.b();
                            break;
                        default:
                            i31Var.b.E.b();
                            break;
                    }
                }
            });
            nvaVar2.b(new h31());
            nvaVar.m.a(1.0f);
            nvaVar.m.b(10.0f);
            nvaVar.a = f;
            nvaVar2.h();
        }
        j21Var.s = true;
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        j21 j21Var = this.b;
        float f3 = j21Var.h + f;
        j21Var.h = f3;
        float f4 = j21Var.n + f2;
        j21Var.n = f4;
        if (Utilities.t(0.0f, 0.0f, f3, f4) > ol.e) {
            j21Var.r = true;
        }
        if (!j21Var.d) {
            return false;
        }
        float f5 = j21Var.f - f;
        j21Var.f = f5;
        x21 x21Var = this.a;
        x21Var.setTranslationX(f5);
        float f6 = j21Var.f;
        if (f6 != 0.0f && ((f6 >= 0.0f || !j21Var.w) && (f6 <= 0.0f || !j21Var.x))) {
            return true;
        }
        x21Var.setAlpha(1.0f - (Math.abs(f6) / x21Var.getWidth()));
        return true;
    }
}
