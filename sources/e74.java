// default package

import android.view.MotionEvent;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class e74 extends y8e {
    public final /* synthetic */ i94 b;

    public e74(i94 i94Var) {
        this.b = i94Var;
    }

    @Override // y8e
    public final boolean a() {
        return this.b.x1.b();
    }

    @Override // y8e
    public final String[] b() {
        return this.b.a1;
    }

    @Override // y8e
    public final boolean c() {
        return this.b.x1.d();
    }

    @Override // y8e
    public final boolean d(r8e r8eVar, MotionEvent motionEvent) {
        g13 e = g13.e();
        i94 i94Var = this.b;
        i94Var.getMeasuredHeight();
        return e.h(motionEvent, r8eVar, i94Var.j2, i94Var.d2);
    }

    @Override // y8e
    public final boolean e(r8e r8eVar, if9 if9Var, MotionEvent motionEvent) {
        g13 e = g13.e();
        i94 i94Var = this.b;
        i94Var.getMeasuredHeight();
        return e.i(motionEvent, r8eVar, if9Var, i94Var.j2, i94Var.d2);
    }

    @Override // y8e
    public final void f(int i, Object obj, TLRPC.Document document, boolean z) {
        this.b.x1.x(null, document, null, obj, null, z, i);
    }

    @Override // y8e
    public final void g(TLRPC.StickerSetCovered stickerSetCovered, boolean z) {
        i94 i94Var = this.b;
        i94Var.x1.q(stickerSetCovered);
        if (z) {
            i94Var.X(true);
        }
    }

    @Override // y8e
    public final void h(TLRPC.StickerSetCovered stickerSetCovered) {
        this.b.x1.i(stickerSetCovered);
    }

    @Override // y8e
    public final void i(String[] strArr) {
        this.b.a1 = strArr;
    }
}
