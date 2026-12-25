// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class kva extends un9 {
    public final /* synthetic */ byte i3;
    public final /* synthetic */ jwa j3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kva(jwa jwaVar, Context context, z6c z6cVar, byte b) {
        super(context, z6cVar);
        this.i3 = b;
        this.j3 = jwaVar;
    }

    @Override // un9
    public final boolean L0(float f) {
        byte b = this.i3;
        float f2 = 58.0f;
        jwa jwaVar = this.j3;
        switch (b) {
            case 0:
                if (jwaVar.b2 && jwaVar.i2[1] != null) {
                    f2 = 111.0f;
                }
                if (f >= cn.M(f2) + jwaVar.A2.b) {
                    break;
                }
                break;
            default:
                if (jwaVar.b2 && jwaVar.i2[1] != null) {
                    f2 = 111.0f;
                }
                if (f >= cn.M(f2) + jwaVar.A2.b) {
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
        jwa jwaVar = this.j3;
        switch (b) {
            case 0:
                un9 un9Var = jwaVar.y1;
                if (un9Var.getVisibility() != 8) {
                    canvas.save();
                    int i = jwaVar.j2;
                    if (jwaVar.b2 && jwaVar.i2[1] != null) {
                        f = 111.0f;
                    }
                    canvas.clipRect(0, cn.M(f) + i, getWidth(), getHeight());
                }
                super.draw(canvas);
                if (un9Var.getVisibility() != 8) {
                    canvas.restore();
                    break;
                }
                break;
            default:
                un9 un9Var2 = jwaVar.y1;
                if (un9Var2.getVisibility() != 8) {
                    canvas.save();
                    int i2 = jwaVar.j2;
                    if (jwaVar.b2 && jwaVar.i2[1] != null) {
                        f = 111.0f;
                    }
                    canvas.clipRect(0, cn.M(f) + i2, getWidth(), getHeight());
                }
                super.draw(canvas);
                if (un9Var2.getVisibility() != 8) {
                    canvas.restore();
                    break;
                }
                break;
        }
    }
}
