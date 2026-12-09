// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class nla extends hf9 {
    public final /* synthetic */ byte g3;
    public final /* synthetic */ nma h3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nla(nma nmaVar, Context context, iwb iwbVar, byte b) {
        super(context, iwbVar);
        this.g3 = b;
        this.h3 = nmaVar;
    }

    @Override // hf9
    public final boolean J0(float f) {
        byte b = this.g3;
        float f2 = 58.0f;
        nma nmaVar = this.h3;
        switch (b) {
            case 0:
                if (nmaVar.Y1 && nmaVar.f2[1] != null) {
                    f2 = 111.0f;
                }
                if (f >= bm.M(f2) + nmaVar.x2.b) {
                    break;
                }
                break;
            default:
                if (nmaVar.Y1 && nmaVar.f2[1] != null) {
                    f2 = 111.0f;
                }
                if (f >= bm.M(f2) + nmaVar.x2.b) {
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
        nma nmaVar = this.h3;
        switch (b) {
            case 0:
                hf9 hf9Var = nmaVar.v1;
                if (hf9Var.getVisibility() != 8) {
                    canvas.save();
                    int i = nmaVar.g2;
                    if (nmaVar.Y1 && nmaVar.f2[1] != null) {
                        f = 111.0f;
                    }
                    canvas.clipRect(0, bm.M(f) + i, getWidth(), getHeight());
                }
                super.draw(canvas);
                if (hf9Var.getVisibility() != 8) {
                    canvas.restore();
                    break;
                }
                break;
            default:
                hf9 hf9Var2 = nmaVar.v1;
                if (hf9Var2.getVisibility() != 8) {
                    canvas.save();
                    int i2 = nmaVar.g2;
                    if (nmaVar.Y1 && nmaVar.f2[1] != null) {
                        f = 111.0f;
                    }
                    canvas.clipRect(0, bm.M(f) + i2, getWidth(), getHeight());
                }
                super.draw(canvas);
                if (hf9Var2.getVisibility() != 8) {
                    canvas.restore();
                    break;
                }
                break;
        }
    }
}
