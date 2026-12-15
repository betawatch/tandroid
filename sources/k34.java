// default package

import android.view.MotionEvent;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class k34 extends lgc {
    public final /* synthetic */ p54 b;

    public k34(p54 p54Var) {
        this.b = p54Var;
    }

    @Override // lgc
    public final boolean a() {
        return this.b.u1.b();
    }

    @Override // lgc
    public final String[] b() {
        return this.b.X0;
    }

    @Override // lgc
    public final boolean c() {
        return this.b.u1.c();
    }

    @Override // lgc
    public final boolean d(egc egcVar, MotionEvent motionEvent) {
        iz2 e = iz2.e();
        p54 p54Var = this.b;
        p54Var.getMeasuredHeight();
        return e.h(motionEvent, egcVar, p54Var.h2, p54Var.a2);
    }

    @Override // lgc
    public final boolean e(egc egcVar, jc9 jc9Var, MotionEvent motionEvent) {
        iz2 e = iz2.e();
        p54 p54Var = this.b;
        p54Var.getMeasuredHeight();
        return e.i(motionEvent, egcVar, jc9Var, p54Var.h2, p54Var.a2);
    }

    @Override // lgc
    public final void f(int i, Object obj, TLRPC.Document document, boolean z) {
        this.b.u1.x(null, document, null, obj, null, z, i);
    }

    @Override // lgc
    public final void g(TLRPC.StickerSetCovered stickerSetCovered, boolean z) {
        p54 p54Var = this.b;
        p54Var.u1.q(stickerSetCovered);
        if (z) {
            p54Var.Y(true);
        }
    }

    @Override // lgc
    public final void h(TLRPC.StickerSetCovered stickerSetCovered) {
        this.b.u1.i(stickerSetCovered);
    }

    @Override // lgc
    public final void i(String[] strArr) {
        this.b.X0 = strArr;
    }
}
