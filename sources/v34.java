// default package

import android.view.MotionEvent;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class v34 extends v4f {
    public final /* synthetic */ u54 b;

    public v34(u54 u54Var) {
        this.b = u54Var;
    }

    @Override // v4f
    public final boolean a() {
        return this.b.x1.b();
    }

    @Override // v4f
    public final String[] b() {
        return this.b.a1;
    }

    @Override // v4f
    public final boolean c() {
        return this.b.x1.e();
    }

    @Override // v4f
    public final boolean d(qx qxVar, MotionEvent motionEvent) {
        oy2 e = oy2.e();
        u54 u54Var = this.b;
        u54Var.getMeasuredHeight();
        return e.h(motionEvent, qxVar, u54Var.j2, u54Var.d2);
    }

    @Override // v4f
    public final boolean e(qx qxVar, c99 c99Var, MotionEvent motionEvent) {
        oy2 e = oy2.e();
        u54 u54Var = this.b;
        u54Var.getMeasuredHeight();
        return e.i(motionEvent, qxVar, c99Var, u54Var.j2, u54Var.d2);
    }

    @Override // v4f
    public final void f(int i, Object obj, TLRPC.Document document, boolean z) {
        this.b.x1.w(null, document, null, obj, null, z, i);
    }

    @Override // v4f
    public final void g(juc jucVar, boolean z) {
        u54 u54Var = this.b;
        u54Var.x1.m(jucVar);
        if (z) {
            u54Var.Y(true);
        }
    }

    @Override // v4f
    public final void h(juc jucVar) {
        this.b.x1.z(jucVar);
    }

    @Override // v4f
    public final void i(String[] strArr) {
        this.b.a1 = strArr;
    }
}
