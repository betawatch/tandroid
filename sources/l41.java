// default package

import android.view.GestureDetector;
import android.view.MotionEvent;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class l41 extends GestureDetector.SimpleOnGestureListener {
    public final /* synthetic */ a41 a;
    public final /* synthetic */ m31 b;

    public l41(m31 m31Var, a41 a41Var) {
        this.b = m31Var;
        this.a = a41Var;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        m31 m31Var = this.b;
        if (m31Var.s) {
            return false;
        }
        ls4 ls4Var = a41.IN_OUT_OFFSET_Y;
        a41 a41Var = this.a;
        m31Var.w = a41Var.c(true);
        m31Var.x = a41Var.c(false);
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        final byte b = 0;
        if (Math.abs(f) <= 2000.0f) {
            return false;
        }
        final byte b2 = 1;
        m31 m31Var = this.b;
        boolean z = (f < 0.0f && m31Var.w) || (f > 0.0f && m31Var.x);
        float signum = Math.signum(f);
        a41 a41Var = this.a;
        j7b j7bVar = new j7b(a41Var, j7b.o, signum * a41Var.getWidth() * 2.0f);
        if (!z) {
            j7bVar.a(new dy3(this) { // from class: j41
                public final /* synthetic */ l41 b;

                {
                    this.b = this;
                }

                @Override // dy3
                public final void a(j7b j7bVar2, boolean z2, float f3, float f4) {
                    byte b3 = b;
                    l41 l41Var = this.b;
                    switch (b3) {
                        case 0:
                            l41Var.b.H.b();
                            break;
                        default:
                            l41Var.b.H.b();
                            break;
                    }
                }
            });
            j7bVar.b(new z20(a41Var, (byte) 2));
        }
        j7bVar.m.a(1.0f);
        j7bVar.m.b(100.0f);
        j7bVar.a = f;
        j7bVar.h();
        if (z) {
            j7b j7bVar2 = new j7b((Object) a41Var, (ls4) j7b.v, 0.0f);
            j7bVar2.a(new dy3(this) { // from class: j41
                public final /* synthetic */ l41 b;

                {
                    this.b = this;
                }

                @Override // dy3
                public final void a(j7b j7bVar22, boolean z2, float f3, float f4) {
                    byte b3 = b2;
                    l41 l41Var = this.b;
                    switch (b3) {
                        case 0:
                            l41Var.b.H.b();
                            break;
                        default:
                            l41Var.b.H.b();
                            break;
                    }
                }
            });
            j7bVar2.b(new k41());
            j7bVar.m.a(1.0f);
            j7bVar.m.b(10.0f);
            j7bVar.a = f;
            j7bVar2.h();
        }
        m31Var.s = true;
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        m31 m31Var = this.b;
        float f3 = m31Var.h + f;
        m31Var.h = f3;
        float f4 = m31Var.n + f2;
        m31Var.n = f4;
        if (Utilities.t(0.0f, 0.0f, f3, f4) > cm.e) {
            m31Var.r = true;
        }
        if (!m31Var.d) {
            return false;
        }
        float f5 = m31Var.f - f;
        m31Var.f = f5;
        a41 a41Var = this.a;
        a41Var.setTranslationX(f5);
        float f6 = m31Var.f;
        if (f6 != 0.0f && ((f6 >= 0.0f || !m31Var.w) && (f6 <= 0.0f || !m31Var.x))) {
            return true;
        }
        a41Var.setAlpha(1.0f - (Math.abs(f6) / a41Var.getWidth()));
        return true;
    }
}
