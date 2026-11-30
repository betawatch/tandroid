// default package

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kh3 implements fa9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gk3 b;

    public /* synthetic */ kh3(gk3 gk3Var, byte b) {
        this.a = b;
        this.b = gk3Var;
    }

    @Override // fa9
    public final void d(int i, View view) {
        byte b = this.a;
        gk3 gk3Var = this.b;
        switch (b) {
            case 0:
                Object obj = gk3Var.D0.y0.G(i).H;
                if (!(obj instanceof a77)) {
                    if (obj instanceof n9b) {
                        n9b n9bVar = (n9b) obj;
                        Bundle j = uv6.j(3, TeXSymbolParser.TYPE_ATTR);
                        j.putString("hashtag", n9bVar.C);
                        j.putInt("storiesCount", n9bVar.J);
                        gk3Var.presentFragment(new lo6(j, null));
                        break;
                    }
                } else {
                    a77 a77Var = (a77) obj;
                    Bundle bundle = new Bundle();
                    long B0 = a77.B0(a77Var.k);
                    TLRPC.Message message = a77Var.k;
                    if (B0 >= 0) {
                        bundle.putLong("user_id", a77.B0(message));
                    } else {
                        bundle.putLong("chat_id", -a77.B0(message));
                    }
                    bundle.putInt("message_id", a77Var.e1());
                    cv1 cv1Var = new cv1(bundle);
                    gk3.B3(cv1Var, a77Var);
                    gk3Var.presentFragment(cv1Var);
                    break;
                }
                break;
            default:
                gk3Var.c0.L0(true);
                ArrayList arrayList = gk3Var.c0.f3;
                gk3Var.A2(arrayList.isEmpty() ? vi4.k3[i] : (ti4) arrayList.get(i));
                break;
        }
    }
}
