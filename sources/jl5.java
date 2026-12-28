// default package

import android.view.View;
import java.io.Serializable;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jl5 implements b8f, c8f {
    public final /* synthetic */ kl5 a;

    public /* synthetic */ jl5(kl5 kl5Var) {
        this.a = kl5Var;
    }

    @Override // c8f
    public final Boolean f(d3f d3fVar, View view, Integer num, Float f, Float f2) {
        int i = d3fVar.d;
        boolean z = false;
        if (i != 0) {
            kl5 kl5Var = this.a;
            String str = (String) kl5Var.c.get(i - 1);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kl5Var.b, kl5Var.getContext());
            String M0 = ki6.M0(2131751977, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = ki6.a0(null, null, 2131751975, str);
            alertDialog$Builder.j(ki6.M0(2131751978, null), new ix3(kl5Var, str, (byte) 11));
            alertDialog$Builder.g(ki6.M0(2131752532, null), null);
            zeVar.show();
            z = true;
        }
        return Boolean.valueOf(z);
    }

    @Override // b8f
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        int i = ((d3f) obj).d;
        kl5 kl5Var = this.a;
        if (i == 0) {
            rl5 a = rl5.a(kl5Var.a);
            a.f.clear();
            a.d();
            kl5Var.f.O(true);
            return;
        }
        d8f d8fVar = kl5Var.h;
        if (d8fVar != null) {
            d8fVar.a((String) kl5Var.c.get(i - 1));
        }
    }
}
