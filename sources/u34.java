// default package

import android.view.MotionEvent;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class u34 extends d1f {
    public final /* synthetic */ t54 b;

    public u34(t54 t54Var) {
        this.b = t54Var;
    }

    @Override // d1f
    public final boolean a() {
        return this.b.x1.b();
    }

    @Override // d1f
    public final String[] b() {
        return this.b.a1;
    }

    @Override // d1f
    public final boolean c() {
        return this.b.x1.e();
    }

    @Override // d1f
    public final boolean d(qx qxVar, MotionEvent motionEvent) {
        my2 e = my2.e();
        t54 t54Var = this.b;
        t54Var.getMeasuredHeight();
        return e.h(motionEvent, qxVar, t54Var.j2, t54Var.d2);
    }

    @Override // d1f
    public final boolean e(qx qxVar, i79 i79Var, MotionEvent motionEvent) {
        my2 e = my2.e();
        t54 t54Var = this.b;
        t54Var.getMeasuredHeight();
        return e.i(motionEvent, qxVar, i79Var, t54Var.j2, t54Var.d2);
    }

    @Override // d1f
    public final void f(int i, Object obj, TLRPC.Document document, boolean z) {
        this.b.x1.w(null, document, null, obj, null, z, i);
    }

    @Override // d1f
    public final void g(rrc rrcVar, boolean z) {
        t54 t54Var = this.b;
        t54Var.x1.m(rrcVar);
        if (z) {
            t54Var.X(true);
        }
    }

    @Override // d1f
    public final void h(rrc rrcVar) {
        this.b.x1.z(rrcVar);
    }

    @Override // d1f
    public final void i(String[] strArr) {
        this.b.a1 = strArr;
    }
}
