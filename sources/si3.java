// default package

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class si3 implements fb9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jl3 b;

    public /* synthetic */ si3(jl3 jl3Var, byte b) {
        this.a = b;
        this.b = jl3Var;
    }

    @Override // fb9
    public final void f(int i, View view) {
        byte b = this.a;
        jl3 jl3Var = this.b;
        switch (b) {
            case 0:
                Object obj = jl3Var.G0.B0.G(i).H;
                if (!(obj instanceof z77)) {
                    if (obj instanceof g8b) {
                        g8b g8bVar = (g8b) obj;
                        Bundle h = dd8.h(3, TeXSymbolParser.TYPE_ATTR);
                        h.putString("hashtag", g8bVar.C);
                        h.putInt("storiesCount", g8bVar.J);
                        jl3Var.presentFragment(new jq6(h, null));
                        break;
                    }
                } else {
                    z77 z77Var = (z77) obj;
                    Bundle bundle = new Bundle();
                    long E0 = z77.E0(z77Var.k);
                    fac facVar = z77Var.k;
                    if (E0 >= 0) {
                        bundle.putLong("user_id", z77.E0(facVar));
                    } else {
                        bundle.putLong("chat_id", -z77.E0(facVar));
                    }
                    bundle.putInt("message_id", z77Var.j1());
                    wu1 wu1Var = new wu1(bundle);
                    jl3.J3(wu1Var, z77Var);
                    jl3Var.presentFragment(wu1Var);
                    break;
                }
                break;
            default:
                jl3Var.f0.P0(true);
                ArrayList arrayList = jl3Var.f0.i3;
                jl3Var.I2(arrayList.isEmpty() ? ak4.n3[i] : (yj4) arrayList.get(i));
                break;
        }
    }
}
