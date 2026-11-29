// default package

import android.view.GestureDetector;
import android.view.MotionEvent;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class k31 extends GestureDetector.SimpleOnGestureListener {
    public final /* synthetic */ z21 a;
    public final /* synthetic */ l21 b;

    public k31(l21 l21Var, z21 z21Var) {
        this.b = l21Var;
        this.a = z21Var;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        l21 l21Var = this.b;
        if (l21Var.s) {
            return false;
        }
        zl4 zl4Var = z21.IN_OUT_OFFSET_Y;
        z21 z21Var = this.a;
        l21Var.w = z21Var.c(true);
        l21Var.x = z21Var.c(false);
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        final byte b = 0;
        if (Math.abs(f) <= 2000.0f) {
            return false;
        }
        final byte b2 = 1;
        l21 l21Var = this.b;
        boolean z = (f < 0.0f && l21Var.w) || (f > 0.0f && l21Var.x);
        float signum = Math.signum(f);
        z21 z21Var = this.a;
        qsa qsaVar = new qsa(z21Var, qsa.o, signum * z21Var.getWidth() * 2.0f);
        if (!z) {
            qsaVar.a(new yt3(this) { // from class: i31
                public final /* synthetic */ k31 b;

                {
                    this.b = this;
                }

                @Override // yt3
                public final void a(qsa qsaVar2, boolean z2, float f3, float f4) {
                    byte b3 = b;
                    k31 k31Var = this.b;
                    switch (b3) {
                        case 0:
                            k31Var.b.E.b();
                            break;
                        default:
                            k31Var.b.E.b();
                            break;
                    }
                }
            });
            qsaVar.b(new h20(z21Var, (byte) 2));
        }
        qsaVar.m.a(1.0f);
        qsaVar.m.b(100.0f);
        qsaVar.a = f;
        qsaVar.h();
        if (z) {
            qsa qsaVar2 = new qsa((Object) z21Var, (zl4) qsa.v, 0.0f);
            qsaVar2.a(new yt3(this) { // from class: i31
                public final /* synthetic */ k31 b;

                {
                    this.b = this;
                }

                @Override // yt3
                public final void a(qsa qsaVar22, boolean z2, float f3, float f4) {
                    byte b3 = b2;
                    k31 k31Var = this.b;
                    switch (b3) {
                        case 0:
                            k31Var.b.E.b();
                            break;
                        default:
                            k31Var.b.E.b();
                            break;
                    }
                }
            });
            qsaVar2.b(new j31());
            qsaVar.m.a(1.0f);
            qsaVar.m.b(10.0f);
            qsaVar.a = f;
            qsaVar2.h();
        }
        l21Var.s = true;
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        l21 l21Var = this.b;
        float f3 = l21Var.h + f;
        l21Var.h = f3;
        float f4 = l21Var.n + f2;
        l21Var.n = f4;
        if (Utilities.t(0.0f, 0.0f, f3, f4) > hm.e) {
            l21Var.r = true;
        }
        if (!l21Var.d) {
            return false;
        }
        float f5 = l21Var.f - f;
        l21Var.f = f5;
        z21 z21Var = this.a;
        z21Var.setTranslationX(f5);
        float f6 = l21Var.f;
        if (f6 != 0.0f && ((f6 >= 0.0f || !l21Var.w) && (f6 <= 0.0f || !l21Var.x))) {
            return true;
        }
        z21Var.setAlpha(1.0f - (Math.abs(f6) / z21Var.getWidth()));
        return true;
    }
}
