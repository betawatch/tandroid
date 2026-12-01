// default package

import android.view.MotionEvent;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class r14 extends fbc {
    public final /* synthetic */ w34 b;

    public r14(w34 w34Var) {
        this.b = w34Var;
    }

    @Override // fbc
    public final boolean a() {
        return this.b.u1.b();
    }

    @Override // fbc
    public final String[] b() {
        return this.b.X0;
    }

    @Override // fbc
    public final boolean c() {
        return this.b.u1.c();
    }

    @Override // fbc
    public final boolean d(yac yacVar, MotionEvent motionEvent) {
        vx2 e = vx2.e();
        w34 w34Var = this.b;
        w34Var.getMeasuredHeight();
        return e.h(motionEvent, yacVar, w34Var.h2, w34Var.a2);
    }

    @Override // fbc
    public final boolean e(yac yacVar, l89 l89Var, MotionEvent motionEvent) {
        vx2 e = vx2.e();
        w34 w34Var = this.b;
        w34Var.getMeasuredHeight();
        return e.i(motionEvent, yacVar, l89Var, w34Var.h2, w34Var.a2);
    }

    @Override // fbc
    public final void f(int i, Object obj, TLRPC.Document document, boolean z) {
        this.b.u1.x(null, document, null, obj, null, z, i);
    }

    @Override // fbc
    public final void g(TLRPC.StickerSetCovered stickerSetCovered, boolean z) {
        w34 w34Var = this.b;
        w34Var.u1.q(stickerSetCovered);
        if (z) {
            w34Var.Y(true);
        }
    }

    @Override // fbc
    public final void h(TLRPC.StickerSetCovered stickerSetCovered) {
        this.b.u1.i(stickerSetCovered);
    }

    @Override // fbc
    public final void i(String[] strArr) {
        this.b.X0 = strArr;
    }
}
