// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class k05 extends vhf {
    public final kx2 f0;
    public dpc g0;

    public k05(Context context) {
        super(context, 0, 0, false);
        this.f0 = new kx2(context);
    }

    public dpc getPrepaidGiveaway() {
        return this.g0;
    }

    @Override // vhf, android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.W) {
            canvas.drawLine(md6.a0 ? 0.0f : pm.M(70.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (md6.a0 ? pm.M(70.0f) : 0), getMeasuredHeight() - 1, eve.h0);
        }
    }

    public void setImage(dpc dpcVar) {
        this.g0 = dpcVar;
        boolean z = dpcVar instanceof fpc;
        kx2 kx2Var = this.f0;
        md0 md0Var = this.I;
        if (z) {
            md0Var.f(26);
            String valueOf = String.valueOf(((fpc) dpcVar).stars / 500);
            kx2Var.c = valueOf;
            kx2Var.e = kx2Var.b.measureText(valueOf);
            kx2Var.invalidateSelf();
        } else if (dpcVar instanceof epc) {
            md0Var.f(16);
            int i = ((epc) dpcVar).months;
            if (i == 12) {
                md0Var.h(-31392, -2796986);
            } else if (i == 6) {
                md0Var.h(-10703110, -12481584);
            } else {
                md0Var.h(-6631068, -11945404);
            }
            String valueOf2 = String.valueOf(cp0.h() * dpcVar.quantity);
            kx2Var.c = valueOf2;
            kx2Var.e = kx2Var.b.measureText(valueOf2);
            kx2Var.invalidateSelf();
        }
        this.b.i(kx2Var);
    }
}
