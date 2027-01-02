// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import org.telegram.ui.Components.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class gn3 implements pn3, hy4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ on3 b;

    public /* synthetic */ gn3(on3 on3Var, byte b) {
        this.a = b;
        this.b = on3Var;
    }

    public final int a(float f, float f2) {
        on3 on3Var = this.b;
        RectF rectF = on3Var.y;
        if (on3Var.o(rectF)) {
            return on3Var.x.a(f, f2, rectF);
        }
        return 0;
    }

    @Override // hy4
    public final void b(Canvas canvas) {
        byte b = this.a;
        on3 on3Var = this.b;
        switch (b) {
            case 3:
                e eVar = on3Var.f;
                eVar.a.e2.getLocationInWindow(new int[2]);
                on3Var.w.getLocationInWindow(new int[2]);
                canvas.save();
                canvas.translate(r0[0] - r3[0], r0[1] - r3[1]);
                eVar.a(canvas);
                canvas.restore();
                break;
            default:
                e eVar2 = on3Var.f;
                eVar2.a.e2.getLocationInWindow(new int[2]);
                on3Var.w.getLocationInWindow(new int[2]);
                canvas.save();
                canvas.translate(r0[0] - r3[0], r0[1] - r3[1]);
                eVar2.a(canvas);
                canvas.restore();
                break;
        }
    }
}
