// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class cva extends pn9 {
    public final /* synthetic */ byte i3;
    public final /* synthetic */ bwa j3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cva(bwa bwaVar, Context context, bqd bqdVar, byte b) {
        super(context, bqdVar);
        this.i3 = b;
        this.j3 = bwaVar;
    }

    @Override // pn9
    public final boolean L0(float f) {
        byte b = this.i3;
        float f2 = 58.0f;
        bwa bwaVar = this.j3;
        switch (b) {
            case 0:
                if (bwaVar.b2 && bwaVar.i2[1] != null) {
                    f2 = 111.0f;
                }
                if (f >= an.M(f2) + bwaVar.A2.b) {
                    break;
                }
                break;
            default:
                if (bwaVar.b2 && bwaVar.i2[1] != null) {
                    f2 = 111.0f;
                }
                if (f >= an.M(f2) + bwaVar.A2.b) {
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
        bwa bwaVar = this.j3;
        switch (b) {
            case 0:
                pn9 pn9Var = bwaVar.y1;
                if (pn9Var.getVisibility() != 8) {
                    canvas.save();
                    int i = bwaVar.j2;
                    if (bwaVar.b2 && bwaVar.i2[1] != null) {
                        f = 111.0f;
                    }
                    canvas.clipRect(0, an.M(f) + i, getWidth(), getHeight());
                }
                super.draw(canvas);
                if (pn9Var.getVisibility() != 8) {
                    canvas.restore();
                    break;
                }
                break;
            default:
                pn9 pn9Var2 = bwaVar.y1;
                if (pn9Var2.getVisibility() != 8) {
                    canvas.save();
                    int i2 = bwaVar.j2;
                    if (bwaVar.b2 && bwaVar.i2[1] != null) {
                        f = 111.0f;
                    }
                    canvas.clipRect(0, an.M(f) + i2, getWidth(), getHeight());
                }
                super.draw(canvas);
                if (pn9Var2.getVisibility() != 8) {
                    canvas.restore();
                    break;
                }
                break;
        }
    }
}
