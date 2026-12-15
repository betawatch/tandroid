// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class tma extends dg9 {
    public final /* synthetic */ byte g3;
    public final /* synthetic */ tna h3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tma(tna tnaVar, Context context, yxb yxbVar, byte b) {
        super(context, yxbVar);
        this.g3 = b;
        this.h3 = tnaVar;
    }

    @Override // dg9
    public final boolean K0(float f) {
        byte b = this.g3;
        float f2 = 58.0f;
        tna tnaVar = this.h3;
        switch (b) {
            case 0:
                if (tnaVar.Y1 && tnaVar.f2[1] != null) {
                    f2 = 111.0f;
                }
                if (f >= bm.M(f2) + tnaVar.x2.b) {
                    break;
                }
                break;
            default:
                if (tnaVar.Y1 && tnaVar.f2[1] != null) {
                    f2 = 111.0f;
                }
                if (f >= bm.M(f2) + tnaVar.x2.b) {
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
        tna tnaVar = this.h3;
        switch (b) {
            case 0:
                dg9 dg9Var = tnaVar.v1;
                if (dg9Var.getVisibility() != 8) {
                    canvas.save();
                    int i = tnaVar.g2;
                    if (tnaVar.Y1 && tnaVar.f2[1] != null) {
                        f = 111.0f;
                    }
                    canvas.clipRect(0, bm.M(f) + i, getWidth(), getHeight());
                }
                super.draw(canvas);
                if (dg9Var.getVisibility() != 8) {
                    canvas.restore();
                    break;
                }
                break;
            default:
                dg9 dg9Var2 = tnaVar.v1;
                if (dg9Var2.getVisibility() != 8) {
                    canvas.save();
                    int i2 = tnaVar.g2;
                    if (tnaVar.Y1 && tnaVar.f2[1] != null) {
                        f = 111.0f;
                    }
                    canvas.clipRect(0, bm.M(f) + i2, getWidth(), getHeight());
                }
                super.draw(canvas);
                if (dg9Var2.getVisibility() != 8) {
                    canvas.restore();
                    break;
                }
                break;
        }
    }
}
