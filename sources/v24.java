// default package

import android.view.MotionEvent;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class v24 extends mec {
    public final /* synthetic */ a54 b;

    public v24(a54 a54Var) {
        this.b = a54Var;
    }

    @Override // mec
    public final boolean a() {
        return this.b.u1.b();
    }

    @Override // mec
    public final String[] b() {
        return this.b.X0;
    }

    @Override // mec
    public final boolean c() {
        return this.b.u1.c();
    }

    @Override // mec
    public final boolean d(fec fecVar, MotionEvent motionEvent) {
        yy2 e = yy2.e();
        a54 a54Var = this.b;
        a54Var.getMeasuredHeight();
        return e.h(motionEvent, fecVar, a54Var.h2, a54Var.a2);
    }

    @Override // mec
    public final boolean e(fec fecVar, lb9 lb9Var, MotionEvent motionEvent) {
        yy2 e = yy2.e();
        a54 a54Var = this.b;
        a54Var.getMeasuredHeight();
        return e.i(motionEvent, fecVar, lb9Var, a54Var.h2, a54Var.a2);
    }

    @Override // mec
    public final void f(int i, Object obj, TLRPC.Document document, boolean z) {
        this.b.u1.x(null, document, null, obj, null, z, i);
    }

    @Override // mec
    public final void g(TLRPC.StickerSetCovered stickerSetCovered, boolean z) {
        a54 a54Var = this.b;
        a54Var.u1.q(stickerSetCovered);
        if (z) {
            a54Var.Y(true);
        }
    }

    @Override // mec
    public final void h(TLRPC.StickerSetCovered stickerSetCovered) {
        this.b.u1.i(stickerSetCovered);
    }

    @Override // mec
    public final void i(String[] strArr) {
        this.b.X0 = strArr;
    }
}
