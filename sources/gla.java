// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class gla extends ye9 {
    public final /* synthetic */ byte g3;
    public final /* synthetic */ gma h3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gla(gma gmaVar, Context context, ewb ewbVar, byte b) {
        super(context, ewbVar);
        this.g3 = b;
        this.h3 = gmaVar;
    }

    @Override // ye9
    public final boolean J0(float f) {
        byte b = this.g3;
        float f2 = 58.0f;
        gma gmaVar = this.h3;
        switch (b) {
            case 0:
                if (gmaVar.Y1 && gmaVar.f2[1] != null) {
                    f2 = 111.0f;
                }
                if (f >= am.M(f2) + gmaVar.x2.b) {
                    break;
                }
                break;
            default:
                if (gmaVar.Y1 && gmaVar.f2[1] != null) {
                    f2 = 111.0f;
                }
                if (f >= am.M(f2) + gmaVar.x2.b) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void draw(Canvas canvas) {
        byte b = this.g3;
        float f = 58.0f;
        gma gmaVar = this.h3;
        switch (b) {
            case 0:
                ye9 ye9Var = gmaVar.v1;
                if (ye9Var.getVisibility() != 8) {
                    canvas.save();
                    int i = gmaVar.g2;
                    if (gmaVar.Y1 && gmaVar.f2[1] != null) {
                        f = 111.0f;
                    }
                    canvas.clipRect(0, am.M(f) + i, getWidth(), getHeight());
                }
                super.draw(canvas);
                if (ye9Var.getVisibility() != 8) {
                    canvas.restore();
                    break;
                }
                break;
            default:
                ye9 ye9Var2 = gmaVar.v1;
                if (ye9Var2.getVisibility() != 8) {
                    canvas.save();
                    int i2 = gmaVar.g2;
                    if (gmaVar.Y1 && gmaVar.f2[1] != null) {
                        f = 111.0f;
                    }
                    canvas.clipRect(0, am.M(f) + i2, getWidth(), getHeight());
                }
                super.draw(canvas);
                if (ye9Var2.getVisibility() != 8) {
                    canvas.restore();
                    break;
                }
                break;
        }
    }
}
