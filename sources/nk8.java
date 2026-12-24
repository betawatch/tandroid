// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class nk8 extends uo9 {
    public final /* synthetic */ boolean i3;
    public final /* synthetic */ wk8 j3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public nk8(wk8 wk8Var, Context context, h8c h8cVar, int i) {
        super(context, h8cVar);
        this.j3 = wk8Var;
        this.i3 = i;
    }

    @Override // uo9
    public final Integer d1(int i) {
        wk8 wk8Var = this.j3;
        if ((i < wk8Var.f0 || i >= wk8Var.g0) && (i < wk8Var.h0 || i >= wk8Var.i0)) {
            return super.d1(i);
        }
        return 0;
    }

    @Override // uo9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        wk8 wk8Var = this.j3;
        cl8 cl8Var = wk8Var.I;
        if (!wk8Var.K || cl8Var == null || wk8Var.J == null) {
            return;
        }
        int save = canvas.save();
        canvas.translate(cl8Var.getLeft() + wk8Var.J.getLeft(), wk8Var.J.getTop());
        cl8Var.draw(canvas);
        canvas.restoreToCount(save);
    }

    @Override // uo9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        wk8 wk8Var = this.j3;
        wk8Var.h();
        if (wk8Var.O != null) {
            if (wk8Var.N == null || !wk8Var.b()) {
                return;
            }
            wk8Var.N.q(false);
            return;
        }
        dl8 dl8Var = wk8Var.t0;
        pgb pgbVar = this.i3 ? dl8Var.c : dl8Var.b;
        if (pgbVar == null || !wk8Var.b()) {
            return;
        }
        pgbVar.a();
    }
}
