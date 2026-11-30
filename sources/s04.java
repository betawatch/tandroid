// default package

import android.view.MotionEvent;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class s04 extends q8c {
    public final /* synthetic */ x24 b;

    public s04(x24 x24Var) {
        this.b = x24Var;
    }

    @Override // q8c
    public final boolean a() {
        return this.b.u1.b();
    }

    @Override // q8c
    public final String[] b() {
        return this.b.X0;
    }

    @Override // q8c
    public final boolean c() {
        return this.b.u1.c();
    }

    @Override // q8c
    public final boolean d(j8c j8cVar, MotionEvent motionEvent) {
        ax2 e = ax2.e();
        x24 x24Var = this.b;
        x24Var.getMeasuredHeight();
        return e.h(motionEvent, j8cVar, x24Var.h2, x24Var.a2);
    }

    @Override // q8c
    public final boolean e(j8c j8cVar, b69 b69Var, MotionEvent motionEvent) {
        ax2 e = ax2.e();
        x24 x24Var = this.b;
        x24Var.getMeasuredHeight();
        return e.i(motionEvent, j8cVar, b69Var, x24Var.h2, x24Var.a2);
    }

    @Override // q8c
    public final void f(int i, Object obj, TLRPC.Document document, boolean z) {
        this.b.u1.x(null, document, null, obj, null, z, i);
    }

    @Override // q8c
    public final void g(TLRPC.StickerSetCovered stickerSetCovered, boolean z) {
        x24 x24Var = this.b;
        x24Var.u1.q(stickerSetCovered);
        if (z) {
            x24Var.X(true);
        }
    }

    @Override // q8c
    public final void h(TLRPC.StickerSetCovered stickerSetCovered) {
        this.b.u1.i(stickerSetCovered);
    }

    @Override // q8c
    public final void i(String[] strArr) {
        this.b.X0 = strArr;
    }
}
