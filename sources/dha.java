// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class dha extends rb9 {
    public final /* synthetic */ byte i3;
    public final /* synthetic */ bia j3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dha(bia biaVar, Context context, wue wueVar, byte b) {
        super(context, wueVar);
        this.i3 = b;
        this.j3 = biaVar;
    }

    @Override // rb9
    public final boolean L0(float f) {
        byte b = this.i3;
        float f2 = 58.0f;
        bia biaVar = this.j3;
        switch (b) {
            case 0:
                if (biaVar.b2 && biaVar.i2[1] != null) {
                    f2 = 111.0f;
                }
                if (f >= pm.M(f2) + biaVar.A2.b) {
                    break;
                }
                break;
            default:
                if (biaVar.b2 && biaVar.i2[1] != null) {
                    f2 = 111.0f;
                }
                if (f >= pm.M(f2) + biaVar.A2.b) {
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
        bia biaVar = this.j3;
        switch (b) {
            case 0:
                rb9 rb9Var = biaVar.y1;
                if (rb9Var.getVisibility() != 8) {
                    canvas.save();
                    int i = biaVar.j2;
                    if (biaVar.b2 && biaVar.i2[1] != null) {
                        f = 111.0f;
                    }
                    canvas.clipRect(0, pm.M(f) + i, getWidth(), getHeight());
                }
                super.draw(canvas);
                if (rb9Var.getVisibility() != 8) {
                    canvas.restore();
                    break;
                }
                break;
            default:
                rb9 rb9Var2 = biaVar.y1;
                if (rb9Var2.getVisibility() != 8) {
                    canvas.save();
                    int i2 = biaVar.j2;
                    if (biaVar.b2 && biaVar.i2[1] != null) {
                        f = 111.0f;
                    }
                    canvas.clipRect(0, pm.M(f) + i2, getWidth(), getHeight());
                }
                super.draw(canvas);
                if (rb9Var2.getVisibility() != 8) {
                    canvas.restore();
                    break;
                }
                break;
        }
    }
}
