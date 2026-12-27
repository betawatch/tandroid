// default package

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gn3 implements co9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zp3 b;

    public /* synthetic */ gn3(zp3 zp3Var, byte b) {
        this.a = b;
        this.b = zp3Var;
    }

    @Override // co9
    public final void e(int i, View view) {
        byte b = this.a;
        zp3 zp3Var = this.b;
        switch (b) {
            case 0:
                Object obj = zp3Var.G0.B0.G(i).H;
                if (!(obj instanceof vh7)) {
                    if (obj instanceof apb) {
                        apb apbVar = (apb) obj;
                        Bundle i2 = de9.i(3, TeXSymbolParser.TYPE_ATTR);
                        i2.putString("hashtag", apbVar.C);
                        i2.putInt("storiesCount", apbVar.J);
                        zp3Var.presentFragment(new xz6(i2, null));
                        break;
                    }
                } else {
                    vh7 vh7Var = (vh7) obj;
                    Bundle bundle = new Bundle();
                    long E0 = vh7.E0(vh7Var.k);
                    TLRPC.Message message = vh7Var.k;
                    if (E0 >= 0) {
                        bundle.putLong("user_id", vh7.E0(message));
                    } else {
                        bundle.putLong("chat_id", -vh7.E0(message));
                    }
                    bundle.putInt("message_id", vh7Var.i1());
                    rx1 rx1Var = new rx1(bundle);
                    zp3.J3(rx1Var, vh7Var);
                    zp3Var.presentFragment(rx1Var);
                    break;
                }
                break;
            default:
                zp3Var.f0.P0(true);
                ArrayList arrayList = zp3Var.f0.i3;
                zp3Var.I2(arrayList.isEmpty() ? gq4.n3[i] : (eq4) arrayList.get(i));
                break;
        }
    }
}
