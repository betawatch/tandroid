// default package

import android.view.MotionEvent;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class j74 extends xpc {
    public final /* synthetic */ n94 b;

    public j74(n94 n94Var) {
        this.b = n94Var;
    }

    @Override // xpc
    public final boolean a() {
        return this.b.x1.b();
    }

    @Override // xpc
    public final String[] b() {
        return this.b.a1;
    }

    @Override // xpc
    public final boolean c() {
        return this.b.x1.d();
    }

    @Override // xpc
    public final boolean d(qpc qpcVar, MotionEvent motionEvent) {
        n13 e = n13.e();
        n94 n94Var = this.b;
        n94Var.getMeasuredHeight();
        return e.h(motionEvent, qpcVar, n94Var.j2, n94Var.d2);
    }

    @Override // xpc
    public final boolean e(qpc qpcVar, nf9 nf9Var, MotionEvent motionEvent) {
        n13 e = n13.e();
        n94 n94Var = this.b;
        n94Var.getMeasuredHeight();
        return e.i(motionEvent, qpcVar, nf9Var, n94Var.j2, n94Var.d2);
    }

    @Override // xpc
    public final void f(int i, Object obj, TLRPC.Document document, boolean z) {
        this.b.x1.x(null, document, null, obj, null, z, i);
    }

    @Override // xpc
    public final void g(TLRPC.StickerSetCovered stickerSetCovered, boolean z) {
        n94 n94Var = this.b;
        n94Var.x1.q(stickerSetCovered);
        if (z) {
            n94Var.X(true);
        }
    }

    @Override // xpc
    public final void h(TLRPC.StickerSetCovered stickerSetCovered) {
        this.b.x1.i(stickerSetCovered);
    }

    @Override // xpc
    public final void i(String[] strArr) {
        this.b.a1 = strArr;
    }
}
