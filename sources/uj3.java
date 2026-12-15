// default package

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uj3 implements uf9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ om3 b;

    public /* synthetic */ uj3(om3 om3Var, byte b) {
        this.a = b;
        this.b = om3Var;
    }

    @Override // uf9
    public final void c(int i, View view) {
        byte b = this.a;
        om3 om3Var = this.b;
        switch (b) {
            case 0:
                Object obj = om3Var.D0.y0.G(i).H;
                if (!(obj instanceof db7)) {
                    if (obj instanceof sfb) {
                        sfb sfbVar = (sfb) obj;
                        Bundle j = g37.j(3, TeXSymbolParser.TYPE_ATTR);
                        j.putString("hashtag", sfbVar.C);
                        j.putInt("storiesCount", sfbVar.J);
                        om3Var.presentFragment(new zs6(j, null));
                        break;
                    }
                } else {
                    db7 db7Var = (db7) obj;
                    Bundle bundle = new Bundle();
                    long B0 = db7.B0(db7Var.k);
                    TLRPC.Message message = db7Var.k;
                    if (B0 >= 0) {
                        bundle.putLong("user_id", db7.B0(message));
                    } else {
                        bundle.putLong("chat_id", -db7.B0(message));
                    }
                    bundle.putInt("message_id", db7Var.f1());
                    gw1 gw1Var = new gw1(bundle);
                    om3.C3(gw1Var, db7Var);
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
