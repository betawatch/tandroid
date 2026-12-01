// default package

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ei3 implements hb9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yk3 b;

    public /* synthetic */ ei3(yk3 yk3Var, byte b) {
        this.a = b;
        this.b = yk3Var;
    }

    @Override // hb9
    public final void c(int i, View view) {
        byte b = this.a;
        yk3 yk3Var = this.b;
        switch (b) {
            case 0:
                Object obj = yk3Var.D0.y0.G(i).H;
                if (!(obj instanceof a87)) {
                    if (obj instanceof rab) {
                        rab rabVar = (rab) obj;
                        Bundle j = sw6.j(3, TeXSymbolParser.TYPE_ATTR);
                        j.putString("hashtag", rabVar.C);
                        j.putInt("storiesCount", rabVar.J);
                        yk3Var.presentFragment(new kp6(j, null));
                        break;
                    }
                } else {
                    a87 a87Var = (a87) obj;
                    Bundle bundle = new Bundle();
                    long B0 = a87.B0(a87Var.k);
                    TLRPC.Message message = a87Var.k;
                    if (B0 >= 0) {
                        bundle.putLong("user_id", a87.B0(message));
                    } else {
                        bundle.putLong("chat_id", -a87.B0(message));
                    }
                    bundle.putInt("message_id", a87Var.e1());
                    ov1 ov1Var = new ov1(bundle);
                    yk3.B3(ov1Var, a87Var);
                    yk3Var.presentFragment(ov1Var);
                    break;
                }
                break;
            default:
                yk3Var.c0.M0(true);
                ArrayList arrayList = yk3Var.c0.f3;
                yk3Var.A2(arrayList.isEmpty() ? sj4.k3[i] : (qj4) arrayList.get(i));
                break;
        }
    }
}
