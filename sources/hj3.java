// default package

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class hj3 implements me9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ am3 b;

    public /* synthetic */ hj3(am3 am3Var, byte b) {
        this.a = b;
        this.b = am3Var;
    }

    @Override // me9
    public final void d(int i, View view) {
        byte b = this.a;
        am3 am3Var = this.b;
        switch (b) {
            case 0:
                Object obj = am3Var.D0.y0.G(i).H;
                if (!(obj instanceof ca7)) {
                    if (obj instanceof aeb) {
                        aeb aebVar = (aeb) obj;
                        Bundle j = xz6.j(3, TeXSymbolParser.TYPE_ATTR);
                        j.putString("hashtag", aebVar.C);
                        j.putInt("storiesCount", aebVar.J);
                        am3Var.presentFragment(new zr6(j, null));
                        break;
                    }
                } else {
                    ca7 ca7Var = (ca7) obj;
                    Bundle bundle = new Bundle();
                    long B0 = ca7.B0(ca7Var.k);
                    TLRPC.Message message = ca7Var.k;
                    if (B0 >= 0) {
                        bundle.putLong("user_id", ca7.B0(message));
                    } else {
                        bundle.putLong("chat_id", -ca7.B0(message));
                    }
                    bundle.putInt("message_id", ca7Var.f1());
                    hw1 hw1Var = new hw1(bundle);
                    am3.C3(hw1Var, ca7Var);
                    am3Var.presentFragment(hw1Var);
                    break;
                }
                break;
            default:
                am3Var.c0.N0(true);
                ArrayList arrayList = am3Var.c0.g3;
                am3Var.B2(arrayList.isEmpty() ? dl4.l3[i] : (bl4) arrayList.get(i));
                break;
        }
    }
}
