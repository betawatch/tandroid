// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import org.telegram.ui.Components.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class gq3 implements oq3, s25 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nq3 b;

    public /* synthetic */ gq3(nq3 nq3Var, byte b) {
        this.a = b;
        this.b = nq3Var;
    }

    public final int a(float f, float f2) {
        nq3 nq3Var = this.b;
        RectF rectF = nq3Var.y;
        if (nq3Var.n(rectF)) {
            return nq3Var.x.a(f, f2, rectF);
        }
        return 0;
    }

    @Override // s25
    public final void b(Canvas canvas) {
        byte b = this.a;
        nq3 nq3Var = this.b;
        switch (b) {
            case 3:
                e eVar = nq3Var.f;
                eVar.a.e2.getLocationInWindow(new int[2]);
                nq3Var.w.getLocationInWindow(new int[2]);
                canvas.save();
                canvas.translate(r0[0] - r3[0], r0[1] - r3[1]);
                eVar.a(canvas);
                canvas.restore();
                break;
            default:
                e eVar2 = nq3Var.f;
                eVar2.a.e2.getLocationInWindow(new int[2]);
                nq3Var.w.getLocationInWindow(new int[2]);
                canvas.save();
                canvas.translate(r0[0] - r3[0], r0[1] - r3[1]);
                eVar2.a(canvas);
                canvas.restore();
                break;
        }
    }
}
