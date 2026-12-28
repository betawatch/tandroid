// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import org.telegram.ui.Components.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fq3 implements nq3, r25 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mq3 b;

    public /* synthetic */ fq3(mq3 mq3Var, byte b) {
        this.a = b;
        this.b = mq3Var;
    }

    public final int a(float f, float f2) {
        mq3 mq3Var = this.b;
        RectF rectF = mq3Var.y;
        if (mq3Var.n(rectF)) {
            return mq3Var.x.a(f, f2, rectF);
        }
        return 0;
    }

    @Override // r25
    public final void b(Canvas canvas) {
        byte b = this.a;
        mq3 mq3Var = this.b;
        switch (b) {
            case 3:
                e eVar = mq3Var.f;
                eVar.a.e2.getLocationInWindow(new int[2]);
                mq3Var.w.getLocationInWindow(new int[2]);
                canvas.save();
                canvas.translate(r0[0] - r3[0], r0[1] - r3[1]);
                eVar.a(canvas);
                canvas.restore();
                break;
            default:
                e eVar2 = mq3Var.f;
                eVar2.a.e2.getLocationInWindow(new int[2]);
                mq3Var.w.getLocationInWindow(new int[2]);
                canvas.save();
                canvas.translate(r0[0] - r3[0], r0[1] - r3[1]);
                eVar2.a(canvas);
                canvas.restore();
                break;
        }
    }
}
