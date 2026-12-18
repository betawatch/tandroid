// default package

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class im3 implements pm9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bp3 b;

    public /* synthetic */ im3(bp3 bp3Var, byte b) {
        this.a = b;
        this.b = bp3Var;
    }

    @Override // pm9
    public final void d(int i, View view) {
        byte b = this.a;
        bp3 bp3Var = this.b;
        switch (b) {
            case 0:
                Object obj = bp3Var.G0.B0.G(i).H;
                if (!(obj instanceof ug7)) {
                    if (obj instanceof jnb) {
                        jnb jnbVar = (jnb) obj;
                        Bundle j = le9.j(3, TeXSymbolParser.TYPE_ATTR);
                        j.putString("hashtag", jnbVar.C);
                        j.putInt("storiesCount", jnbVar.J);
                        bp3Var.presentFragment(new uy6(j, null));
                        break;
                    }
                } else {
                    ug7 ug7Var = (ug7) obj;
                    Bundle bundle = new Bundle();
                    long B0 = ug7.B0(ug7Var.k);
                    TLRPC.Message message = ug7Var.k;
                    if (B0 >= 0) {
                        bundle.putLong("user_id", ug7.B0(message));
                    } else {
                        bundle.putLong("chat_id", -ug7.B0(message));
                    }
                    bundle.putInt("message_id", ug7Var.f1());
                    zw1 zw1Var = new zw1(bundle);
                    bp3.J3(zw1Var, ug7Var);
                    bp3Var.presentFragment(zw1Var);
                    break;
                }
                break;
            default:
                bp3Var.f0.O0(true);
                ArrayList arrayList = bp3Var.f0.j3;
                bp3Var.I2(arrayList.isEmpty() ? jp4.o3[i] : (hp4) arrayList.get(i));
                break;
        }
    }
}
