// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class q88 extends mc9 {
    public final /* synthetic */ boolean f3;
    public final /* synthetic */ a98 g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public q88(a98 a98Var, Context context, stb stbVar, int i) {
        super(context, stbVar);
        this.g3 = a98Var;
        this.f3 = i;
    }

    @Override // mc9
    public final Integer a1(int i) {
        a98 a98Var = this.g3;
        if ((i < a98Var.c0 || i >= a98Var.d0) && (i < a98Var.e0 || i >= a98Var.f0)) {
            return super.a1(i);
        }
        return 0;
    }

    @Override // mc9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        a98 a98Var = this.g3;
        g98 g98Var = a98Var.F;
        if (!a98Var.H || g98Var == null || a98Var.G == null) {
            return;
        }
        int save = canvas.save();
        canvas.translate(g98Var.getLeft() + a98Var.G.getLeft(), a98Var.G.getTop());
        g98Var.draw(canvas);
        canvas.restoreToCount(save);
    }

    @Override // mc9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        a98 a98Var = this.g3;
        a98Var.h();
        if (a98Var.L != null) {
            if (a98Var.K == null || !a98Var.b()) {
                return;
            }
            a98Var.K.o(false);
            return;
        }
        h98 h98Var = a98Var.q0;
        t2b t2bVar = this.f3 ? h98Var.c : h98Var.b;
        if (t2bVar == null || !a98Var.b()) {
            return;
        }
        t2bVar.a();
    }
}
