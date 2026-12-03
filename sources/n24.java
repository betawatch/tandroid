// default package

import android.view.MotionEvent;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class n24 extends ybc {
    public final /* synthetic */ s44 b;

    public n24(s44 s44Var) {
        this.b = s44Var;
    }

    @Override // ybc
    public final boolean a() {
        return this.b.u1.b();
    }

    @Override // ybc
    public final String[] b() {
        return this.b.X0;
    }

    @Override // ybc
    public final boolean c() {
        return this.b.u1.c();
    }

    @Override // ybc
    public final boolean d(rbc rbcVar, MotionEvent motionEvent) {
        py2 e = py2.e();
        s44 s44Var = this.b;
        s44Var.getMeasuredHeight();
        return e.h(motionEvent, rbcVar, s44Var.h2, s44Var.a2);
    }

    @Override // ybc
    public final boolean e(rbc rbcVar, d99 d99Var, MotionEvent motionEvent) {
        py2 e = py2.e();
        s44 s44Var = this.b;
        s44Var.getMeasuredHeight();
        return e.i(motionEvent, rbcVar, d99Var, s44Var.h2, s44Var.a2);
    }

    @Override // ybc
    public final void f(int i, Object obj, TLRPC.Document document, boolean z) {
        this.b.u1.x(null, document, null, obj, null, z, i);
    }

    @Override // ybc
    public final void g(TLRPC.StickerSetCovered stickerSetCovered, boolean z) {
        s44 s44Var = this.b;
        s44Var.u1.q(stickerSetCovered);
        if (z) {
            s44Var.Y(true);
        }
    }

    @Override // ybc
    public final void h(TLRPC.StickerSetCovered stickerSetCovered) {
        this.b.u1.i(stickerSetCovered);
    }

    @Override // ybc
    public final void i(String[] strArr) {
        this.b.X0 = strArr;
    }
}
