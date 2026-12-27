// default package

import android.view.MotionEvent;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class f74 extends kae {
    public final /* synthetic */ j94 b;

    public f74(j94 j94Var) {
        this.b = j94Var;
    }

    @Override // kae
    public final boolean a() {
        return this.b.x1.b();
    }

    @Override // kae
    public final String[] b() {
        return this.b.a1;
    }

    @Override // kae
    public final boolean c() {
        return this.b.x1.d();
    }

    @Override // kae
    public final boolean d(dae daeVar, MotionEvent motionEvent) {
        h13 e = h13.e();
        j94 j94Var = this.b;
        j94Var.getMeasuredHeight();
        return e.h(motionEvent, daeVar, j94Var.j2, j94Var.d2);
    }

    @Override // kae
    public final boolean e(dae daeVar, ig9 ig9Var, MotionEvent motionEvent) {
        h13 e = h13.e();
        j94 j94Var = this.b;
        j94Var.getMeasuredHeight();
        return e.i(motionEvent, daeVar, ig9Var, j94Var.j2, j94Var.d2);
    }

    @Override // kae
    public final void f(int i, Object obj, TLRPC.Document document, boolean z) {
        this.b.x1.x(null, document, null, obj, null, z, i);
    }

    @Override // kae
    public final void g(TLRPC.StickerSetCovered stickerSetCovered, boolean z) {
        j94 j94Var = this.b;
        j94Var.x1.q(stickerSetCovered);
        if (z) {
            j94Var.X(true);
        }
    }

    @Override // kae
    public final void h(TLRPC.StickerSetCovered stickerSetCovered) {
        this.b.x1.i(stickerSetCovered);
    }

    @Override // kae
    public final void i(String[] strArr) {
        this.b.a1 = strArr;
    }
}
