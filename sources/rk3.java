// default package

import android.graphics.Point;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class rk3 implements h1a, us4 {
    public final /* synthetic */ jl3 a;

    public /* synthetic */ rk3(jl3 jl3Var) {
        this.a = jl3Var;
    }

    @Override // h1a
    public final void C(hh3 hh3Var) {
        this.a.l5(hh3Var);
    }

    public final void a(yj4 yj4Var) {
        jl3 jl3Var = this.a;
        if (jl3Var.v3) {
            sk3 sk3Var = jl3Var.G0;
            if (sk3Var != null) {
                sk3Var.G0.remove(yj4Var);
                sk3 sk3Var2 = jl3Var.G0;
                String obj = jl3Var.n0.getSearchField().getText().toString();
                View currentView = sk3Var2.getCurrentView();
                boolean z = TextUtils.isEmpty(sk3Var2.Q0) ? true : !sk3Var2.k0;
                sk3Var2.Q0 = obj;
                sk3Var2.O(currentView, sk3Var2.getCurrentPosition(), obj, z);
            }
            jl3Var.D5(true, null, null, false, true);
            jl3Var.c0.a.l(jl3Var.b0.r);
        }
    }

    @Override // h1a
    public final void finish() {
        Point point = pm.q;
        if (point.x > point.y) {
            this.a.finishPreviewFragment();
        }
    }

    @Override // h1a
    public final void v(float f) {
        Point point = pm.q;
        if (point.x > point.y) {
            this.a.movePreviewFragment(f);
        }
    }
}
