// default package

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fn3 implements dn9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yp3 b;

    public /* synthetic */ fn3(yp3 yp3Var, byte b) {
        this.a = b;
        this.b = yp3Var;
    }

    @Override // dn9
    public final void e(int i, View view) {
        byte b = this.a;
        yp3 yp3Var = this.b;
        switch (b) {
            case 0:
                Object obj = yp3Var.G0.B0.G(i).H;
                if (!(obj instanceof hh7)) {
                    if (obj instanceof bob) {
                        bob bobVar = (bob) obj;
                        Bundle i2 = dd9.i(3, TeXSymbolParser.TYPE_ATTR);
                        i2.putString("hashtag", bobVar.C);
                        i2.putInt("storiesCount", bobVar.J);
                        yp3Var.presentFragment(new jz6(i2, null));
                        break;
                    }
                } else {
                    hh7 hh7Var = (hh7) obj;
                    Bundle bundle = new Bundle();
                    long E0 = hh7.E0(hh7Var.k);
                    TLRPC.Message message = hh7Var.k;
                    if (E0 >= 0) {
                        bundle.putLong("user_id", hh7.E0(message));
                    } else {
                        bundle.putLong("chat_id", -hh7.E0(message));
                    }
                    bundle.putInt("message_id", hh7Var.i1());
                    qx1 qx1Var = new qx1(bundle);
                    yp3.J3(qx1Var, hh7Var);
                    yp3Var.presentFragment(qx1Var);
                    break;
                }
                break;
            default:
                yp3Var.f0.P0(true);
                ArrayList arrayList = yp3Var.f0.i3;
                yp3Var.I2(arrayList.isEmpty() ? fq4.n3[i] : (dq4) arrayList.get(i));
                break;
        }
    }
}
