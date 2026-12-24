// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class uoa extends bi9 {
    public final /* synthetic */ byte f3;
    public final /* synthetic */ tpa g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uoa(tpa tpaVar, Context context, k0c k0cVar, byte b) {
        super(context, k0cVar);
        this.f3 = b;
        this.g3 = tpaVar;
    }

    @Override // bi9
    public final boolean L0(float f) {
        byte b = this.f3;
        float f2 = 58.0f;
        tpa tpaVar = this.g3;
        switch (b) {
            case 0:
                if (tpaVar.Y1 && tpaVar.f2[1] != null) {
                    f2 = 111.0f;
                }
                if (f >= bm.M(f2) + tpaVar.x2.b) {
                    break;
                }
                break;
            default:
                if (tpaVar.Y1 && tpaVar.f2[1] != null) {
                    f2 = 111.0f;
                }
                if (f >= bm.M(f2) + tpaVar.x2.b) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void draw(Canvas canvas) {
        byte b = this.f3;
        float f = 58.0f;
        tpa tpaVar = this.g3;
        switch (b) {
            case 0:
                bi9 bi9Var = tpaVar.v1;
                if (bi9Var.getVisibility() != 8) {
                    canvas.save();
                    int i = tpaVar.g2;
                    if (tpaVar.Y1 && tpaVar.f2[1] != null) {
                        f = 111.0f;
                    }
                    canvas.clipRect(0, bm.M(f) + i, getWidth(), getHeight());
                }
                super.draw(canvas);
                if (bi9Var.getVisibility() != 8) {
                    canvas.restore();
                    break;
                }
                break;
            default:
                bi9 bi9Var2 = tpaVar.v1;
                if (bi9Var2.getVisibility() != 8) {
                    canvas.save();
                    int i2 = tpaVar.g2;
                    if (tpaVar.Y1 && tpaVar.f2[1] != null) {
                        f = 111.0f;
                    }
                    canvas.clipRect(0, bm.M(f) + i2, getWidth(), getHeight());
                }
                super.draw(canvas);
                if (bi9Var2.getVisibility() != 8) {
                    canvas.restore();
                    break;
                }
                break;
        }
    }
}
