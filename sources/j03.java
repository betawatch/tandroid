// default package

import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j03 implements tt4, ux7 {
    public final /* synthetic */ o03 a;

    public /* synthetic */ j03(o03 o03Var) {
        this.a = o03Var;
    }

    @Override // ux7
    public final tad A0(View view, tad tadVar) {
        WindowInsets g = tadVar.g();
        o03 o03Var = this.a;
        o03Var.m0(g);
        o03Var.P1.a(tadVar.a.f(8).d > 0, true);
        return tad.b;
    }

    @Override // tt4
    public final void a(int i) {
        int min = Math.min(i, pl.M(144.0f));
        if (i > 0) {
            min -= pl.M(8.0f);
        }
        o03 o03Var = this.a;
        if (o03Var.c2 != min) {
            o03Var.c2 = min;
            o03Var.O1.a(min);
            o03Var.Y1.postOnAnimation(new be2(o03Var, (byte) 20));
        }
    }
}
