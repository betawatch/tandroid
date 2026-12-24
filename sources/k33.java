// default package

import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k33 implements pz4, x78 {
    public final /* synthetic */ p33 a;

    public /* synthetic */ k33(p33 p33Var) {
        this.a = p33Var;
    }

    @Override // x78
    public final rqd A1(View view, rqd rqdVar) {
        WindowInsets g = rqdVar.g();
        p33 p33Var = this.a;
        p33Var.m0(g);
        p33Var.S1.a(rqdVar.a.f(8).d > 0, true);
        return rqd.b;
    }

    @Override // pz4
    public final void a(int i) {
        int min = Math.min(i, cn.M(144.0f));
        if (i > 0) {
            min -= cn.M(8.0f);
        }
        p33 p33Var = this.a;
        if (p33Var.f2 != min) {
            p33Var.f2 = min;
            p33Var.R1.a(min);
            p33Var.b2.postOnAnimation(new mg2(p33Var, (byte) 21));
        }
    }
}
