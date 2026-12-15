// default package

import android.view.MotionEvent;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class j34 extends hgc {
    public final /* synthetic */ o54 b;

    public j34(o54 o54Var) {
        this.b = o54Var;
    }

    @Override // hgc
    public final boolean a() {
        return this.b.u1.b();
    }

    @Override // hgc
    public final String[] b() {
        return this.b.X0;
    }

    @Override // hgc
    public final boolean c() {
        return this.b.u1.c();
    }

    @Override // hgc
    public final boolean d(agc agcVar, MotionEvent motionEvent) {
        iz2 e = iz2.e();
        o54 o54Var = this.b;
        o54Var.getMeasuredHeight();
        return e.h(motionEvent, agcVar, o54Var.h2, o54Var.a2);
    }

    @Override // hgc
    public final boolean e(agc agcVar, gc9 gc9Var, MotionEvent motionEvent) {
        iz2 e = iz2.e();
        o54 o54Var = this.b;
        o54Var.getMeasuredHeight();
        return e.i(motionEvent, agcVar, gc9Var, o54Var.h2, o54Var.a2);
    }

    @Override // hgc
    public final void f(int i, Object obj, TLRPC.Document document, boolean z) {
        this.b.u1.x(null, document, null, obj, null, z, i);
    }

    @Override // hgc
    public final void g(TLRPC.StickerSetCovered stickerSetCovered, boolean z) {
        o54 o54Var = this.b;
        o54Var.u1.q(stickerSetCovered);
        if (z) {
            o54Var.Y(true);
        }
    }

    @Override // hgc
    public final void h(TLRPC.StickerSetCovered stickerSetCovered) {
        this.b.u1.i(stickerSetCovered);
    }

    @Override // hgc
    public final void i(String[] strArr) {
        this.b.X0 = strArr;
    }
}
