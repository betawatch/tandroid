// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class kwa extends uo9 {
    public final /* synthetic */ byte i3;
    public final /* synthetic */ jxa j3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kwa(jxa jxaVar, Context context, h8c h8cVar, byte b) {
        super(context, h8cVar);
        this.i3 = b;
        this.j3 = jxaVar;
    }

    @Override // uo9
    public final boolean L0(float f) {
        byte b = this.i3;
        float f2 = 58.0f;
        jxa jxaVar = this.j3;
        switch (b) {
            case 0:
                if (jxaVar.b2 && jxaVar.i2[1] != null) {
                    f2 = 111.0f;
                }
                if (f >= cn.M(f2) + jxaVar.A2.b) {
                    break;
                }
                break;
            default:
                if (jxaVar.b2 && jxaVar.i2[1] != null) {
                    f2 = 111.0f;
                }
                if (f >= cn.M(f2) + jxaVar.A2.b) {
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
        jxa jxaVar = this.j3;
        switch (b) {
            case 0:
                uo9 uo9Var = jxaVar.y1;
                if (uo9Var.getVisibility() != 8) {
                    canvas.save();
                    int i = jxaVar.j2;
                    if (jxaVar.b2 && jxaVar.i2[1] != null) {
                        f = 111.0f;
                    }
                    canvas.clipRect(0, cn.M(f) + i, getWidth(), getHeight());
                }
                super.draw(canvas);
                if (uo9Var.getVisibility() != 8) {
                    canvas.restore();
                    break;
                }
                break;
            default:
                uo9 uo9Var2 = jxaVar.y1;
                if (uo9Var2.getVisibility() != 8) {
                    canvas.save();
                    int i2 = jxaVar.j2;
                    if (jxaVar.b2 && jxaVar.i2[1] != null) {
                        f = 111.0f;
                    }
                    canvas.clipRect(0, cn.M(f) + i2, getWidth(), getHeight());
                }
                super.draw(canvas);
                if (uo9Var2.getVisibility() != 8) {
                    canvas.restore();
                    break;
                }
                break;
        }
    }
}
