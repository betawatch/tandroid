// default package

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ph3 implements o79 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dk3 b;

    public /* synthetic */ ph3(dk3 dk3Var, byte b) {
        this.a = b;
        this.b = dk3Var;
    }

    @Override // o79
    public final void f(int i, View view) {
        byte b = this.a;
        dk3 dk3Var = this.b;
        switch (b) {
            case 0:
                Object obj = dk3Var.G0.B0.G(i).H;
                if (!(obj instanceof n57)) {
                    if (obj instanceof b3b) {
                        b3b b3bVar = (b3b) obj;
                        Bundle h = s98.h(3, TeXSymbolParser.TYPE_ATTR);
                        h.putString("hashtag", b3bVar.C);
                        h.putInt("storiesCount", b3bVar.J);
                        dk3Var.presentFragment(new do6(h, null));
                        break;
                    }
                } else {
                    n57 n57Var = (n57) obj;
                    Bundle bundle = new Bundle();
                    long E0 = n57.E0(n57Var.k);
                    a9c a9cVar = n57Var.k;
                    if (E0 >= 0) {
                        bundle.putLong("user_id", n57.E0(a9cVar));
                    } else {
                        bundle.putLong("chat_id", -n57.E0(a9cVar));
                    }
                    bundle.putInt("message_id", n57Var.j1());
                    ku1 ku1Var = new ku1(bundle);
                    dk3.J3(ku1Var, n57Var);
                    dk3Var.presentFragment(ku1Var);
                    break;
                }
                break;
            default:
                dk3Var.f0.P0(true);
                ArrayList arrayList = dk3Var.f0.i3;
                dk3Var.I2(arrayList.isEmpty() ? gi4.n3[i] : (ei4) arrayList.get(i));
                break;
        }
    }
}
