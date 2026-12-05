// default package

import android.view.MotionEvent;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class n24 extends ndc {
    public final /* synthetic */ s44 b;

    public n24(s44 s44Var) {
        this.b = s44Var;
    }

    @Override // ndc
    public final boolean a() {
        return this.b.u1.b();
    }

    @Override // ndc
    public final String[] b() {
        return this.b.X0;
    }

    @Override // ndc
    public final boolean c() {
        return this.b.u1.c();
    }

    @Override // ndc
    public final boolean d(gdc gdcVar, MotionEvent motionEvent) {
        oy2 e = oy2.e();
        s44 s44Var = this.b;
        s44Var.getMeasuredHeight();
        return e.h(motionEvent, gdcVar, s44Var.h2, s44Var.a2);
    }

    @Override // ndc
    public final boolean e(gdc gdcVar, la9 la9Var, MotionEvent motionEvent) {
        oy2 e = oy2.e();
        s44 s44Var = this.b;
        s44Var.getMeasuredHeight();
        return e.i(motionEvent, gdcVar, la9Var, s44Var.h2, s44Var.a2);
    }

    @Override // ndc
    public final void f(int i, Object obj, TLRPC.Document document, boolean z) {
        this.b.u1.x(null, document, null, obj, null, z, i);
    }

    @Override // ndc
    public final void g(TLRPC.StickerSetCovered stickerSetCovered, boolean z) {
        s44 s44Var = this.b;
        s44Var.u1.q(stickerSetCovered);
        if (z) {
            s44Var.Y(true);
        }
    }

    @Override // ndc
    public final void h(TLRPC.StickerSetCovered stickerSetCovered) {
        this.b.u1.i(stickerSetCovered);
    }

    @Override // ndc
    public final void i(String[] strArr) {
        this.b.X0 = strArr;
    }
}
