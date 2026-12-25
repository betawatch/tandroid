// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import org.telegram.ui.Components.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class lt3 implements tt3, v65 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ st3 b;

    public /* synthetic */ lt3(st3 st3Var, byte b) {
        this.a = b;
        this.b = st3Var;
    }

    public final int a(float f, float f2) {
        st3 st3Var = this.b;
        RectF rectF = st3Var.y;
        if (st3Var.p(rectF)) {
            return st3Var.x.a(f, f2, rectF);
        }
        return 0;
    }

    @Override // v65
    public final void b(Canvas canvas) {
        byte b = this.a;
        st3 st3Var = this.b;
        switch (b) {
            case 3:
                e eVar = st3Var.f;
                eVar.a.e2.getLocationInWindow(new int[2]);
                st3Var.w.getLocationInWindow(new int[2]);
                canvas.save();
                canvas.translate(r0[0] - r3[0], r0[1] - r3[1]);
                eVar.a(canvas);
                canvas.restore();
                break;
            default:
                e eVar2 = st3Var.f;
                eVar2.a.e2.getLocationInWindow(new int[2]);
                st3Var.w.getLocationInWindow(new int[2]);
                canvas.save();
                canvas.translate(r0[0] - r3[0], r0[1] - r3[1]);
                eVar2.a(canvas);
                canvas.restore();
                break;
        }
    }
}
