// default package

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nn3 implements io9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gq3 b;

    public /* synthetic */ nn3(gq3 gq3Var, byte b) {
        this.a = b;
        this.b = gq3Var;
    }

    @Override // io9
    public final void d(int i, View view) {
        byte b = this.a;
        gq3 gq3Var = this.b;
        switch (b) {
            case 0:
                Object obj = gq3Var.G0.B0.G(i).H;
                if (!(obj instanceof fi7)) {
                    if (obj instanceof hpb) {
                        hpb hpbVar = (hpb) obj;
                        Bundle i2 = dg9.i(3, TeXSymbolParser.TYPE_ATTR);
                        i2.putString("hashtag", hpbVar.C);
                        i2.putInt("storiesCount", hpbVar.J);
                        gq3Var.presentFragment(new f07(i2, null));
                        break;
                    }
                } else {
                    fi7 fi7Var = (fi7) obj;
                    Bundle bundle = new Bundle();
                    long E0 = fi7.E0(fi7Var.k);
                    TLRPC.Message message = fi7Var.k;
                    if (E0 >= 0) {
                        bundle.putLong("user_id", fi7.E0(message));
                    } else {
                        bundle.putLong("chat_id", -fi7.E0(message));
                    }
                    bundle.putInt("message_id", fi7Var.i1());
                    yx1 yx1Var = new yx1(bundle);
                    gq3.J3(yx1Var, fi7Var);
                    gq3Var.presentFragment(yx1Var);
                    break;
                }
                break;
            default:
                gq3Var.f0.P0(true);
                ArrayList arrayList = gq3Var.f0.i3;
                gq3Var.I2(arrayList.isEmpty() ? pq4.n3[i] : (nq4) arrayList.get(i));
                break;
        }
    }
}
