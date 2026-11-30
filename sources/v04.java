// default package

import android.view.MotionEvent;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class v04 extends x9c {
    public final /* synthetic */ a34 b;

    public v04(a34 a34Var) {
        this.b = a34Var;
    }

    @Override // x9c
    public final boolean a() {
        return this.b.u1.b();
    }

    @Override // x9c
    public final String[] b() {
        return this.b.X0;
    }

    @Override // x9c
    public final boolean c() {
        return this.b.u1.c();
    }

    @Override // x9c
    public final boolean d(q9c q9cVar, MotionEvent motionEvent) {
        cx2 e = cx2.e();
        a34 a34Var = this.b;
        a34Var.getMeasuredHeight();
        return e.h(motionEvent, q9cVar, a34Var.h2, a34Var.a2);
    }

    @Override // x9c
    public final boolean e(q9c q9cVar, h79 h79Var, MotionEvent motionEvent) {
        cx2 e = cx2.e();
        a34 a34Var = this.b;
        a34Var.getMeasuredHeight();
        return e.i(motionEvent, q9cVar, h79Var, a34Var.h2, a34Var.a2);
    }

    @Override // x9c
    public final void f(int i, Object obj, TLRPC.Document document, boolean z) {
        this.b.u1.x(null, document, null, obj, null, z, i);
    }

    @Override // x9c
    public final void g(TLRPC.StickerSetCovered stickerSetCovered, boolean z) {
        a34 a34Var = this.b;
        a34Var.u1.q(stickerSetCovered);
        if (z) {
            a34Var.Y(true);
        }
    }

    @Override // x9c
    public final void h(TLRPC.StickerSetCovered stickerSetCovered) {
        this.b.u1.i(stickerSetCovered);
    }

    @Override // x9c
    public final void i(String[] strArr) {
        this.b.X0 = strArr;
    }
}
