// default package

import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class j03 implements kv4, t18 {
    public final /* synthetic */ o03 a;

    public /* synthetic */ j03(o03 o03Var) {
        this.a = o03Var;
    }

    @Override // kv4
    public final void a(int i) {
        int min = Math.min(i, nm.M(144.0f));
        if (i > 0) {
            min -= nm.M(8.0f);
        }
        o03 o03Var = this.a;
        if (o03Var.f2 != min) {
            o03Var.f2 = min;
            o03Var.R1.a(min);
            o03Var.b2.postOnAnimation(new wa2(o03Var, (byte) 22));
        }
    }

    @Override // t18
    public final b4g w1(View view, b4g b4gVar) {
        WindowInsets g = b4gVar.g();
        o03 o03Var = this.a;
        o03Var.n0(g);
        o03Var.S1.a(b4gVar.a.f(8).d > 0, true);
        return b4g.b;
    }
}
