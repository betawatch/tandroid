// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import org.telegram.ui.Components.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nt3 implements vt3, y65 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ut3 b;

    public /* synthetic */ nt3(ut3 ut3Var, byte b) {
        this.a = b;
        this.b = ut3Var;
    }

    public final int a(float f, float f2) {
        ut3 ut3Var = this.b;
        RectF rectF = ut3Var.y;
        if (ut3Var.p(rectF)) {
            return ut3Var.x.a(f, f2, rectF);
        }
        return 0;
    }

    @Override // y65
    public final void b(Canvas canvas) {
        byte b = this.a;
        ut3 ut3Var = this.b;
        switch (b) {
            case 3:
                e eVar = ut3Var.f;
                eVar.a.e2.getLocationInWindow(new int[2]);
                ut3Var.w.getLocationInWindow(new int[2]);
                canvas.save();
                canvas.translate(r0[0] - r3[0], r0[1] - r3[1]);
                eVar.a(canvas);
                canvas.restore();
                break;
            default:
                e eVar2 = ut3Var.f;
                eVar2.a.e2.getLocationInWindow(new int[2]);
                ut3Var.w.getLocationInWindow(new int[2]);
                canvas.save();
                canvas.translate(r0[0] - r3[0], r0[1] - r3[1]);
                eVar2.a(canvas);
                canvas.restore();
                break;
        }
    }
}
