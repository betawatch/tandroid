// default package

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ij3 implements ve9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bm3 b;

    public /* synthetic */ ij3(bm3 bm3Var, byte b) {
        this.a = b;
        this.b = bm3Var;
    }

    @Override // ve9
    public final void d(int i, View view) {
        byte b = this.a;
        bm3 bm3Var = this.b;
        switch (b) {
            case 0:
                Object obj = bm3Var.D0.y0.G(i).H;
                if (!(obj instanceof pa7)) {
                    if (obj instanceof feb) {
                        feb febVar = (feb) obj;
                        Bundle j = j07.j(3, TeXSymbolParser.TYPE_ATTR);
                        j.putString("hashtag", febVar.C);
                        j.putInt("storiesCount", febVar.J);
                        bm3Var.presentFragment(new as6(j, null));
                        break;
                    }
                } else {
                    pa7 pa7Var = (pa7) obj;
                    Bundle bundle = new Bundle();
                    long B0 = pa7.B0(pa7Var.k);
                    TLRPC.Message message = pa7Var.k;
                    if (B0 >= 0) {
                        bundle.putLong("user_id", pa7.B0(message));
                    } else {
                        bundle.putLong("chat_id", -pa7.B0(message));
                    }
                    bundle.putInt("message_id", pa7Var.f1());
                    kw1 kw1Var = new kw1(bundle);
                    bm3.B3(kw1Var, pa7Var);
                    bm3Var.presentFragment(kw1Var);
                    break;
                }
                break;
            default:
                bm3Var.c0.N0(true);
                ArrayList arrayList = bm3Var.c0.g3;
                bm3Var.A2(arrayList.isEmpty() ? dl4.l3[i] : (bl4) arrayList.get(i));
                break;
        }
    }
}
