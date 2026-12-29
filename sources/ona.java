// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ona extends ch9 {
    public final /* synthetic */ byte i3;
    public final /* synthetic */ noa j3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ona(noa noaVar, Context context, ule uleVar, byte b) {
        super(context, uleVar);
        this.i3 = b;
        this.j3 = noaVar;
    }

    @Override // ch9
    public final boolean L0(float f) {
        byte b = this.i3;
        float f2 = 58.0f;
        noa noaVar = this.j3;
        switch (b) {
            case 0:
                if (noaVar.b2 && noaVar.i2[1] != null) {
                    f2 = 111.0f;
                }
                if (f >= nm.M(f2) + noaVar.A2.b) {
                    break;
                }
                break;
            default:
                if (noaVar.b2 && noaVar.i2[1] != null) {
                    f2 = 111.0f;
                }
                if (f >= nm.M(f2) + noaVar.A2.b) {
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
        noa noaVar = this.j3;
        switch (b) {
            case 0:
                ch9 ch9Var = noaVar.y1;
                if (ch9Var.getVisibility() != 8) {
                    canvas.save();
                    int i = noaVar.j2;
                    if (noaVar.b2 && noaVar.i2[1] != null) {
                        f = 111.0f;
                    }
                    canvas.clipRect(0, nm.M(f) + i, getWidth(), getHeight());
                }
                super.draw(canvas);
                if (ch9Var.getVisibility() != 8) {
                    canvas.restore();
                    break;
                }
                break;
            default:
                ch9 ch9Var2 = noaVar.y1;
                if (ch9Var2.getVisibility() != 8) {
                    canvas.save();
                    int i2 = noaVar.j2;
                    if (noaVar.b2 && noaVar.i2[1] != null) {
                        f = 111.0f;
                    }
                    canvas.clipRect(0, nm.M(f) + i2, getWidth(), getHeight());
                }
                super.draw(canvas);
                if (ch9Var2.getVisibility() != 8) {
                    canvas.restore();
                    break;
                }
                break;
        }
    }
}
