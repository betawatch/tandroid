// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import org.telegram.ui.Components.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class gs3 implements os3, r55 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ns3 b;

    public /* synthetic */ gs3(ns3 ns3Var, byte b) {
        this.a = b;
        this.b = ns3Var;
    }

    public final int a(float f, float f2) {
        ns3 ns3Var = this.b;
        RectF rectF = ns3Var.y;
        if (ns3Var.p(rectF)) {
            return ns3Var.x.a(f, f2, rectF);
        }
        return 0;
    }

    @Override // r55
    public final void b(Canvas canvas) {
        byte b = this.a;
        ns3 ns3Var = this.b;
        switch (b) {
            case 3:
                e eVar = ns3Var.f;
                eVar.a.e2.getLocationInWindow(new int[2]);
                ns3Var.w.getLocationInWindow(new int[2]);
                canvas.save();
                canvas.translate(r0[0] - r3[0], r0[1] - r3[1]);
                eVar.a(canvas);
                canvas.restore();
                break;
            default:
                e eVar2 = ns3Var.f;
                eVar2.a.e2.getLocationInWindow(new int[2]);
                ns3Var.w.getLocationInWindow(new int[2]);
                canvas.save();
                canvas.translate(r0[0] - r3[0], r0[1] - r3[1]);
                eVar2.a(canvas);
                canvas.restore();
                break;
        }
    }
}
