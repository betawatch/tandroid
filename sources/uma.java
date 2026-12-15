// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class uma extends eg9 {
    public final /* synthetic */ byte g3;
    public final /* synthetic */ una h3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uma(una unaVar, Context context, ayb aybVar, byte b) {
        super(context, aybVar);
        this.g3 = b;
        this.h3 = unaVar;
    }

    @Override // eg9
    public final boolean K0(float f) {
        byte b = this.g3;
        float f2 = 58.0f;
        una unaVar = this.h3;
        switch (b) {
            case 0:
                if (unaVar.Y1 && unaVar.f2[1] != null) {
                    f2 = 111.0f;
                }
                if (f >= bm.M(f2) + unaVar.x2.b) {
                    break;
                }
                break;
            default:
                if (unaVar.Y1 && unaVar.f2[1] != null) {
                    f2 = 111.0f;
                }
                if (f >= bm.M(f2) + unaVar.x2.b) {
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
        una unaVar = this.h3;
        switch (b) {
            case 0:
                eg9 eg9Var = unaVar.v1;
                if (eg9Var.getVisibility() != 8) {
                    canvas.save();
                    int i = unaVar.g2;
                    if (unaVar.Y1 && unaVar.f2[1] != null) {
                        f = 111.0f;
                    }
                    canvas.clipRect(0, bm.M(f) + i, getWidth(), getHeight());
                }
                super.draw(canvas);
                if (eg9Var.getVisibility() != 8) {
                    canvas.restore();
                    break;
                }
                break;
            default:
                eg9 eg9Var2 = unaVar.v1;
                if (eg9Var2.getVisibility() != 8) {
                    canvas.save();
                    int i2 = unaVar.g2;
                    if (unaVar.Y1 && unaVar.f2[1] != null) {
                        f = 111.0f;
                    }
                    canvas.clipRect(0, bm.M(f) + i2, getWidth(), getHeight());
                }
                super.draw(canvas);
                if (eg9Var2.getVisibility() != 8) {
                    canvas.restore();
                    break;
                }
                break;
        }
    }
}
