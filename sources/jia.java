// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class jia extends ub9 {
    public final /* synthetic */ byte f3;
    public final /* synthetic */ jja g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jia(jja jjaVar, Context context, atb atbVar, byte b) {
        super(context, atbVar);
        this.f3 = b;
        this.g3 = jjaVar;
    }

    @Override // ub9
    public final boolean I0(float f) {
        byte b = this.f3;
        float f2 = 58.0f;
        jja jjaVar = this.g3;
        switch (b) {
            case 0:
                if (jjaVar.Y1 && jjaVar.f2[1] != null) {
                    f2 = 111.0f;
                }
                if (f >= gl.M(f2) + jjaVar.x2.b) {
                    break;
                }
                break;
            default:
                if (jjaVar.Y1 && jjaVar.f2[1] != null) {
                    f2 = 111.0f;
                }
                if (f >= gl.M(f2) + jjaVar.x2.b) {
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
        jja jjaVar = this.g3;
        switch (b) {
            case 0:
                ub9 ub9Var = jjaVar.v1;
                if (ub9Var.getVisibility() != 8) {
                    canvas.save();
                    int i = jjaVar.g2;
                    if (jjaVar.Y1 && jjaVar.f2[1] != null) {
                        f = 111.0f;
                    }
                    canvas.clipRect(0, gl.M(f) + i, getWidth(), getHeight());
                }
                super.draw(canvas);
                if (ub9Var.getVisibility() != 8) {
                    canvas.restore();
                    break;
                }
                break;
            default:
                ub9 ub9Var2 = jjaVar.v1;
                if (ub9Var2.getVisibility() != 8) {
                    canvas.save();
                    int i2 = jjaVar.g2;
                    if (jjaVar.Y1 && jjaVar.f2[1] != null) {
                        f = 111.0f;
                    }
                    canvas.clipRect(0, gl.M(f) + i2, getWidth(), getHeight());
                }
                super.draw(canvas);
                if (ub9Var2.getVisibility() != 8) {
                    canvas.restore();
                    break;
                }
                break;
        }
    }
}
