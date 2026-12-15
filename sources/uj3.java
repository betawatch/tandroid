// default package

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uj3 implements sf9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ om3 b;

    public /* synthetic */ uj3(om3 om3Var, byte b) {
        this.a = b;
        this.b = om3Var;
    }

    @Override // sf9
    public final void c(int i, View view) {
        byte b = this.a;
        om3 om3Var = this.b;
        switch (b) {
            case 0:
                Object obj = om3Var.D0.y0.G(i).H;
                if (!(obj instanceof bb7)) {
                    if (obj instanceof qfb) {
                        qfb qfbVar = (qfb) obj;
                        Bundle j = e37.j(3, TeXSymbolParser.TYPE_ATTR);
                        j.putString("hashtag", qfbVar.C);
                        j.putInt("storiesCount", qfbVar.J);
                        om3Var.presentFragment(new xs6(j, null));
                        break;
                    }
                } else {
                    bb7 bb7Var = (bb7) obj;
                    Bundle bundle = new Bundle();
                    long B0 = bb7.B0(bb7Var.k);
                    TLRPC.Message message = bb7Var.k;
                    if (B0 >= 0) {
                        bundle.putLong("user_id", bb7.B0(message));
                    } else {
                        bundle.putLong("chat_id", -bb7.B0(message));
                    }
                    bundle.putInt("message_id", bb7Var.f1());
                    gw1 gw1Var = new gw1(bundle);
                    om3.C3(gw1Var, bb7Var);
                    om3Var.presentFragment(gw1Var);
                    break;
                }
                break;
            default:
                om3Var.c0.O0(true);
                ArrayList arrayList = om3Var.c0.g3;
                om3Var.B2(arrayList.isEmpty() ? sl4.l3[i] : (ql4) arrayList.get(i));
                break;
        }
    }
}
