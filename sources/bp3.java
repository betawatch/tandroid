// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import org.telegram.ui.Components.d;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class bp3 implements jp3, wz4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ip3 b;

    public /* synthetic */ bp3(ip3 ip3Var, byte b) {
        this.a = b;
        this.b = ip3Var;
    }

    @Override // wz4
    public final void a(Canvas canvas) {
        byte b = this.a;
        ip3 ip3Var = this.b;
        switch (b) {
            case 3:
                d dVar = ip3Var.f;
                dVar.a.b2.getLocationInWindow(new int[2]);
                ip3Var.w.getLocationInWindow(new int[2]);
                canvas.save();
                canvas.translate(r0[0] - r3[0], r0[1] - r3[1]);
                dVar.a(canvas);
                canvas.restore();
                break;
            default:
                d dVar2 = ip3Var.f;
                dVar2.a.b2.getLocationInWindow(new int[2]);
                ip3Var.w.getLocationInWindow(new int[2]);
                canvas.save();
                canvas.translate(r0[0] - r3[0], r0[1] - r3[1]);
                dVar2.a(canvas);
                canvas.restore();
                break;
        }
    }

    public final int b(float f, float f2) {
        ip3 ip3Var = this.b;
        RectF rectF = ip3Var.y;
        if (ip3Var.p(rectF)) {
            return ip3Var.x.a(f, f2, rectF);
        }
        return 0;
    }
}
