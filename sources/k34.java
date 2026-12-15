// default package

import android.view.MotionEvent;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class k34 extends jgc {
    public final /* synthetic */ p54 b;

    public k34(p54 p54Var) {
        this.b = p54Var;
    }

    @Override // jgc
    public final boolean a() {
        return this.b.u1.b();
    }

    @Override // jgc
    public final String[] b() {
        return this.b.X0;
    }

    @Override // jgc
    public final boolean c() {
        return this.b.u1.c();
    }

    @Override // jgc
    public final boolean d(cgc cgcVar, MotionEvent motionEvent) {
        iz2 e = iz2.e();
        p54 p54Var = this.b;
        p54Var.getMeasuredHeight();
        return e.h(motionEvent, cgcVar, p54Var.h2, p54Var.a2);
    }

    @Override // jgc
    public final boolean e(cgc cgcVar, hc9 hc9Var, MotionEvent motionEvent) {
        iz2 e = iz2.e();
        p54 p54Var = this.b;
        p54Var.getMeasuredHeight();
        return e.i(motionEvent, cgcVar, hc9Var, p54Var.h2, p54Var.a2);
    }

    @Override // jgc
    public final void f(int i, Object obj, TLRPC.Document document, boolean z) {
        this.b.u1.x(null, document, null, obj, null, z, i);
    }

    @Override // jgc
    public final void g(TLRPC.StickerSetCovered stickerSetCovered, boolean z) {
        p54 p54Var = this.b;
        p54Var.u1.q(stickerSetCovered);
        if (z) {
            p54Var.Y(true);
        }
    }

    @Override // jgc
    public final void h(TLRPC.StickerSetCovered stickerSetCovered) {
        this.b.u1.i(stickerSetCovered);
    }

    @Override // jgc
    public final void i(String[] strArr) {
        this.b.X0 = strArr;
    }
}
