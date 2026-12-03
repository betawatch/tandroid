// default package

import android.view.MotionEvent;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class m24 extends ybc {
    public final /* synthetic */ r44 b;

    public m24(r44 r44Var) {
        this.b = r44Var;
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
        oy2 e = oy2.e();
        r44 r44Var = this.b;
        r44Var.getMeasuredHeight();
        return e.h(motionEvent, rbcVar, r44Var.h2, r44Var.a2);
    }

    @Override // ybc
    public final boolean e(rbc rbcVar, d99 d99Var, MotionEvent motionEvent) {
        oy2 e = oy2.e();
        r44 r44Var = this.b;
        r44Var.getMeasuredHeight();
        return e.i(motionEvent, rbcVar, d99Var, r44Var.h2, r44Var.a2);
    }

    @Override // ybc
    public final void f(int i, Object obj, TLRPC.Document document, boolean z) {
        this.b.u1.x(null, document, null, obj, null, z, i);
    }

    @Override // ybc
    public final void g(TLRPC.StickerSetCovered stickerSetCovered, boolean z) {
        r44 r44Var = this.b;
        r44Var.u1.q(stickerSetCovered);
        if (z) {
            r44Var.Y(true);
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
