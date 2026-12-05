// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class gka extends td9 {
    public final /* synthetic */ byte f3;
    public final /* synthetic */ fla g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gka(fla flaVar, Context context, hvb hvbVar, byte b) {
        super(context, hvbVar);
        this.f3 = b;
        this.g3 = flaVar;
    }

    @Override // td9
    public final boolean I0(float f) {
        byte b = this.f3;
        float f2 = 58.0f;
        fla flaVar = this.g3;
        switch (b) {
            case 0:
                if (flaVar.Y1 && flaVar.f2[1] != null) {
                    f2 = 111.0f;
                }
                if (f >= pl.M(f2) + flaVar.x2.b) {
                    break;
                }
                break;
            default:
                if (flaVar.Y1 && flaVar.f2[1] != null) {
                    f2 = 111.0f;
                }
                if (f >= pl.M(f2) + flaVar.x2.b) {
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
        fla flaVar = this.g3;
        switch (b) {
            case 0:
                td9 td9Var = flaVar.v1;
                if (td9Var.getVisibility() != 8) {
                    canvas.save();
                    int i = flaVar.g2;
                    if (flaVar.Y1 && flaVar.f2[1] != null) {
                        f = 111.0f;
                    }
                    canvas.clipRect(0, pl.M(f) + i, getWidth(), getHeight());
                }
                super.draw(canvas);
                if (td9Var.getVisibility() != 8) {
                    canvas.restore();
                    break;
                }
                break;
            default:
                td9 td9Var2 = flaVar.v1;
                if (td9Var2.getVisibility() != 8) {
                    canvas.save();
                    int i2 = flaVar.g2;
                    if (flaVar.Y1 && flaVar.f2[1] != null) {
                        f = 111.0f;
                    }
                    canvas.clipRect(0, pl.M(f) + i2, getWidth(), getHeight());
                }
                super.draw(canvas);
                if (td9Var2.getVisibility() != 8) {
                    canvas.restore();
                    break;
                }
                break;
        }
    }
}
