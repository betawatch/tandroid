// default package

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uj3 implements rf9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ om3 b;

    public /* synthetic */ uj3(om3 om3Var, byte b) {
        this.a = b;
        this.b = om3Var;
    }

    @Override // rf9
    public final void c(int i, View view) {
        byte b = this.a;
        om3 om3Var = this.b;
        switch (b) {
            case 0:
                Object obj = om3Var.D0.y0.G(i).H;
                if (!(obj instanceof ab7)) {
                    if (obj instanceof pfb) {
                        pfb pfbVar = (pfb) obj;
                        Bundle j = d37.j(3, TeXSymbolParser.TYPE_ATTR);
                        j.putString("hashtag", pfbVar.C);
                        j.putInt("storiesCount", pfbVar.J);
                        om3Var.presentFragment(new ws6(j, null));
                        break;
                    }
                } else {
                    ab7 ab7Var = (ab7) obj;
                    Bundle bundle = new Bundle();
                    long B0 = ab7.B0(ab7Var.k);
                    TLRPC.Message message = ab7Var.k;
                    if (B0 >= 0) {
                        bundle.putLong("user_id", ab7.B0(message));
                    } else {
                        bundle.putLong("chat_id", -ab7.B0(message));
                    }
                    bundle.putInt("message_id", ab7Var.f1());
                    gw1 gw1Var = new gw1(bundle);
                    om3.C3(gw1Var, ab7Var);
                    om3Var.presentFragment(gw1Var);
                    break;
                }
                break;
            default:
                om3Var.c0.O0(true);
                ArrayList arrayList = om3Var.c0.g3;
                om3Var.B2(arrayList.isEmpty() ? rl4.l3[i] : (pl4) arrayList.get(i));
                break;
        }
    }
}
