// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class sla extends kf9 {
    public final /* synthetic */ byte i3;
    public final /* synthetic */ rma j3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sla(rma rmaVar, Context context, wie wieVar, byte b) {
        super(context, wieVar);
        this.i3 = b;
        this.j3 = rmaVar;
    }

    @Override // kf9
    public final boolean L0(float f) {
        byte b = this.i3;
        float f2 = 58.0f;
        rma rmaVar = this.j3;
        switch (b) {
            case 0:
                if (rmaVar.b2 && rmaVar.i2[1] != null) {
                    f2 = 111.0f;
                }
                if (f >= nm.M(f2) + rmaVar.A2.b) {
                    break;
                }
                break;
            default:
                if (rmaVar.b2 && rmaVar.i2[1] != null) {
                    f2 = 111.0f;
                }
                if (f >= nm.M(f2) + rmaVar.A2.b) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void draw(Canvas canvas) {
        byte b = this.i3;
        float f = 58.0f;
        rma rmaVar = this.j3;
        switch (b) {
            case 0:
                kf9 kf9Var = rmaVar.y1;
                if (kf9Var.getVisibility() != 8) {
                    canvas.save();
                    int i = rmaVar.j2;
                    if (rmaVar.b2 && rmaVar.i2[1] != null) {
                        f = 111.0f;
                    }
                    canvas.clipRect(0, nm.M(f) + i, getWidth(), getHeight());
                }
                super.draw(canvas);
                if (kf9Var.getVisibility() != 8) {
                    canvas.restore();
                    break;
                }
                break;
            default:
                kf9 kf9Var2 = rmaVar.y1;
                if (kf9Var2.getVisibility() != 8) {
                    canvas.save();
                    int i2 = rmaVar.j2;
                    if (rmaVar.b2 && rmaVar.i2[1] != null) {
                        f = 111.0f;
                    }
                    canvas.clipRect(0, nm.M(f) + i2, getWidth(), getHeight());
                }
                super.draw(canvas);
                if (kf9Var2.getVisibility() != 8) {
                    canvas.restore();
                    break;
                }
                break;
        }
    }
}
