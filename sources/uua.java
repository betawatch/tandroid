// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class uua extends bn9 {
    public final /* synthetic */ byte j3;
    public final /* synthetic */ tva k3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uua(tva tvaVar, Context context, f6c f6cVar, byte b) {
        super(context, f6cVar);
        this.j3 = b;
        this.k3 = tvaVar;
    }

    @Override // bn9
    public final boolean K0(float f) {
        byte b = this.j3;
        float f2 = 58.0f;
        tva tvaVar = this.k3;
        switch (b) {
            case 0:
                if (tvaVar.b2 && tvaVar.i2[1] != null) {
                    f2 = 111.0f;
                }
                if (f >= cm.M(f2) + tvaVar.A2.b) {
                    break;
                }
                break;
            default:
                if (tvaVar.b2 && tvaVar.i2[1] != null) {
                    f2 = 111.0f;
                }
                if (f >= cm.M(f2) + tvaVar.A2.b) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void draw(Canvas canvas) {
        byte b = this.j3;
        float f = 58.0f;
        tva tvaVar = this.k3;
        switch (b) {
            case 0:
                bn9 bn9Var = tvaVar.y1;
                if (bn9Var.getVisibility() != 8) {
                    canvas.save();
                    int i = tvaVar.j2;
                    if (tvaVar.b2 && tvaVar.i2[1] != null) {
                        f = 111.0f;
                    }
                    canvas.clipRect(0, cm.M(f) + i, getWidth(), getHeight());
                }
                super.draw(canvas);
                if (bn9Var.getVisibility() != 8) {
                    canvas.restore();
                    break;
                }
                break;
            default:
                bn9 bn9Var2 = tvaVar.y1;
                if (bn9Var2.getVisibility() != 8) {
                    canvas.save();
                    int i2 = tvaVar.j2;
                    if (tvaVar.b2 && tvaVar.i2[1] != null) {
                        f = 111.0f;
                    }
                    canvas.clipRect(0, cm.M(f) + i2, getWidth(), getHeight());
                }
                super.draw(canvas);
                if (bn9Var2.getVisibility() != 8) {
                    canvas.restore();
                    break;
                }
                break;
        }
    }
}
