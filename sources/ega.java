// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ega extends u99 {
    public final /* synthetic */ byte f3;
    public final /* synthetic */ dha g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ega(dha dhaVar, Context context, wqb wqbVar, byte b) {
        super(context, wqbVar);
        this.f3 = b;
        this.g3 = dhaVar;
    }

    @Override // u99
    public final boolean G0(float f) {
        byte b = this.f3;
        float f2 = 58.0f;
        dha dhaVar = this.g3;
        switch (b) {
            case 0:
                if (dhaVar.c2 && dhaVar.j2[1] != null) {
                    f2 = 111.0f;
                }
                if (f >= hm.L(f2) + dhaVar.B2.b) {
                    break;
                }
                break;
            default:
                if (dhaVar.c2 && dhaVar.j2[1] != null) {
                    f2 = 111.0f;
                }
                if (f >= hm.L(f2) + dhaVar.B2.b) {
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
        dha dhaVar = this.g3;
        switch (b) {
            case 0:
                u99 u99Var = dhaVar.z1;
                if (u99Var.getVisibility() != 8) {
                    canvas.save();
                    int i = dhaVar.k2;
                    if (dhaVar.c2 && dhaVar.j2[1] != null) {
                        f = 111.0f;
                    }
                    canvas.clipRect(0, hm.L(f) + i, getWidth(), getHeight());
                }
                super.draw(canvas);
                if (u99Var.getVisibility() != 8) {
                    canvas.restore();
                    break;
                }
                break;
            default:
                u99 u99Var2 = dhaVar.z1;
                if (u99Var2.getVisibility() != 8) {
                    canvas.save();
                    int i2 = dhaVar.k2;
                    if (dhaVar.c2 && dhaVar.j2[1] != null) {
                        f = 111.0f;
                    }
                    canvas.clipRect(0, hm.L(f) + i2, getWidth(), getHeight());
                }
                super.draw(canvas);
                if (u99Var2.getVisibility() != 8) {
                    canvas.restore();
                    break;
                }
                break;
        }
    }
}
