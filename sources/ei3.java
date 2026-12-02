// default package

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ei3 implements ib9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yk3 b;

    public /* synthetic */ ei3(yk3 yk3Var, byte b) {
        this.a = b;
        this.b = yk3Var;
    }

    @Override // ib9
    public final void c(int i, View view) {
        byte b = this.a;
        yk3 yk3Var = this.b;
        switch (b) {
            case 0:
                Object obj = yk3Var.D0.y0.G(i).H;
                if (!(obj instanceof z77)) {
                    if (obj instanceof sab) {
                        sab sabVar = (sab) obj;
                        Bundle j = rw6.j(3, TeXSymbolParser.TYPE_ATTR);
                        j.putString("hashtag", sabVar.C);
                        j.putInt("storiesCount", sabVar.J);
                        yk3Var.presentFragment(new jp6(j, null));
                        break;
                    }
                } else {
                    z77 z77Var = (z77) obj;
                    Bundle bundle = new Bundle();
                    long B0 = z77.B0(z77Var.k);
                    TLRPC.Message message = z77Var.k;
                    if (B0 >= 0) {
                        bundle.putLong("user_id", z77.B0(message));
                    } else {
                        bundle.putLong("chat_id", -z77.B0(message));
                    }
                    bundle.putInt("message_id", z77Var.e1());
                    ov1 ov1Var = new ov1(bundle);
                    yk3.C3(ov1Var, z77Var);
                    yk3Var.presentFragment(ov1Var);
                    break;
                }
                break;
            default:
                yk3Var.c0.M0(true);
                ArrayList arrayList = yk3Var.c0.f3;
                yk3Var.B2(arrayList.isEmpty() ? sj4.k3[i] : (qj4) arrayList.get(i));
                break;
        }
    }
}
