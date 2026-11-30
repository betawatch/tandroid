// default package

import android.view.GestureDetector;
import android.view.MotionEvent;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class l21 extends GestureDetector.SimpleOnGestureListener {
    public final /* synthetic */ a21 a;
    public final /* synthetic */ m11 b;

    public l21(m11 m11Var, a21 a21Var) {
        this.b = m11Var;
        this.a = a21Var;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        m11 m11Var = this.b;
        if (m11Var.s) {
            return false;
        }
        wl4 wl4Var = a21.IN_OUT_OFFSET_Y;
        a21 a21Var = this.a;
        m11Var.w = a21Var.c(true);
        m11Var.x = a21Var.c(false);
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        final byte b = 0;
        if (Math.abs(f) <= 2000.0f) {
            return false;
        }
        final byte b2 = 1;
        m11 m11Var = this.b;
        boolean z = (f < 0.0f && m11Var.w) || (f > 0.0f && m11Var.x);
        float signum = Math.signum(f);
        a21 a21Var = this.a;
        pta ptaVar = new pta(a21Var, pta.o, signum * a21Var.getWidth() * 2.0f);
        if (!z) {
            ptaVar.a(new dt3(this) { // from class: j21
                public final /* synthetic */ l21 b;

                {
                    this.b = this;
                }

                @Override // dt3
                public final void a(pta ptaVar2, boolean z2, float f3, float f4) {
                    byte b3 = b;
                    l21 l21Var = this.b;
                    switch (b3) {
                        case 0:
                            l21Var.b.E.b();
                            break;
                        default:
                            l21Var.b.E.b();
                            break;
                    }
                }
            });
            ptaVar.b(new h10(a21Var, (byte) 2));
        }
        ptaVar.m.a(1.0f);
        ptaVar.m.b(100.0f);
        ptaVar.a = f;
        ptaVar.h();
        if (z) {
            pta ptaVar2 = new pta((Object) a21Var, (wl4) pta.v, 0.0f);
            ptaVar2.a(new dt3(this) { // from class: j21
                public final /* synthetic */ l21 b;

                {
                    this.b = this;
                }

                @Override // dt3
                public final void a(pta ptaVar22, boolean z2, float f3, float f4) {
                    byte b3 = b2;
                    l21 l21Var = this.b;
                    switch (b3) {
                        case 0:
                            l21Var.b.E.b();
                            break;
                        default:
                            l21Var.b.E.b();
                            break;
                    }
                }
            });
            ptaVar2.b(new k21());
            ptaVar.m.a(1.0f);
            ptaVar.m.b(10.0f);
            ptaVar.a = f;
            ptaVar2.h();
        }
        m11Var.s = true;
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        m11 m11Var = this.b;
        float f3 = m11Var.h + f;
        m11Var.h = f3;
        float f4 = m11Var.n + f2;
        m11Var.n = f4;
        if (Utilities.t(0.0f, 0.0f, f3, f4) > hl.e) {
            m11Var.r = true;
        }
        if (!m11Var.d) {
            return false;
        }
        float f5 = m11Var.f - f;
        m11Var.f = f5;
        a21 a21Var = this.a;
        a21Var.setTranslationX(f5);
        float f6 = m11Var.f;
        if (f6 != 0.0f && ((f6 >= 0.0f || !m11Var.w) && (f6 <= 0.0f || !m11Var.x))) {
            return true;
        }
        a21Var.setAlpha(1.0f - (Math.abs(f6) / a21Var.getWidth()));
        return true;
    }
}
