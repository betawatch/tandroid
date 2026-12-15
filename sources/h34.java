// default package

import android.view.MotionEvent;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class h34 extends agc {
    public final /* synthetic */ m54 b;

    public h34(m54 m54Var) {
        this.b = m54Var;
    }

    @Override // agc
    public final boolean a() {
        return this.b.u1.b();
    }

    @Override // agc
    public final String[] b() {
        return this.b.X0;
    }

    @Override // agc
    public final boolean c() {
        return this.b.u1.c();
    }

    @Override // agc
    public final boolean d(tfc tfcVar, MotionEvent motionEvent) {
        iz2 e = iz2.e();
        m54 m54Var = this.b;
        m54Var.getMeasuredHeight();
        return e.h(motionEvent, tfcVar, m54Var.h2, m54Var.a2);
    }

    @Override // agc
    public final boolean e(tfc tfcVar, dc9 dc9Var, MotionEvent motionEvent) {
        iz2 e = iz2.e();
        m54 m54Var = this.b;
        m54Var.getMeasuredHeight();
        return e.i(motionEvent, tfcVar, dc9Var, m54Var.h2, m54Var.a2);
    }

    @Override // agc
    public final void f(int i, Object obj, TLRPC.Document document, boolean z) {
        this.b.u1.x(null, document, null, obj, null, z, i);
    }

    @Override // agc
    public final void g(TLRPC.StickerSetCovered stickerSetCovered, boolean z) {
        m54 m54Var = this.b;
        m54Var.u1.q(stickerSetCovered);
        if (z) {
            m54Var.Y(true);
        }
    }

    @Override // agc
    public final void h(TLRPC.StickerSetCovered stickerSetCovered) {
        this.b.u1.i(stickerSetCovered);
    }

    @Override // agc
    public final void i(String[] strArr) {
        this.b.X0 = strArr;
    }
}
