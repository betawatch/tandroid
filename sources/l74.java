// default package

import android.view.MotionEvent;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class l74 extends grc {
    public final /* synthetic */ p94 b;

    public l74(p94 p94Var) {
        this.b = p94Var;
    }

    @Override // grc
    public final boolean a() {
        return this.b.x1.b();
    }

    @Override // grc
    public final String[] b() {
        return this.b.a1;
    }

    @Override // grc
    public final boolean c() {
        return this.b.x1.d();
    }

    @Override // grc
    public final boolean d(zqc zqcVar, MotionEvent motionEvent) {
        p13 e = p13.e();
        p94 p94Var = this.b;
        p94Var.getMeasuredHeight();
        return e.h(motionEvent, zqcVar, p94Var.j2, p94Var.d2);
    }

    @Override // grc
    public final boolean e(zqc zqcVar, ng9 ng9Var, MotionEvent motionEvent) {
        p13 e = p13.e();
        p94 p94Var = this.b;
        p94Var.getMeasuredHeight();
        return e.i(motionEvent, zqcVar, ng9Var, p94Var.j2, p94Var.d2);
    }

    @Override // grc
    public final void f(int i, Object obj, TLRPC.Document document, boolean z) {
        this.b.x1.x(null, document, null, obj, null, z, i);
    }

    @Override // grc
    public final void g(TLRPC.StickerSetCovered stickerSetCovered, boolean z) {
        p94 p94Var = this.b;
        p94Var.x1.q(stickerSetCovered);
        if (z) {
            p94Var.X(true);
        }
    }

    @Override // grc
    public final void h(TLRPC.StickerSetCovered stickerSetCovered) {
        this.b.x1.i(stickerSetCovered);
    }

    @Override // grc
    public final void i(String[] strArr) {
        this.b.a1 = strArr;
    }
}
