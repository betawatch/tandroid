// default package

import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ux2 implements cr4, vu7 {
    public final /* synthetic */ zx2 a;

    public /* synthetic */ ux2(zx2 zx2Var) {
        this.a = zx2Var;
    }

    @Override // cr4
    public final void a(int i) {
        int min = Math.min(i, pm.M(144.0f));
        if (i > 0) {
            min -= pm.M(8.0f);
        }
        zx2 zx2Var = this.a;
        if (zx2Var.f2 != min) {
            zx2Var.f2 = min;
            zx2Var.R1.a(min);
            zx2Var.b2.postOnAnimation(new w82(zx2Var, (byte) 22));
        }
    }

    @Override // vu7
    public final mbg r2(View view, mbg mbgVar) {
        WindowInsets g = mbgVar.g();
        zx2 zx2Var = this.a;
        zx2Var.n0(g);
        zx2Var.S1.a(mbgVar.a.f(8).d > 0, true);
        return mbg.b;
    }
}
