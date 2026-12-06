// default package

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class dj3 implements qd9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xl3 b;

    public /* synthetic */ dj3(xl3 xl3Var, byte b) {
        this.a = b;
        this.b = xl3Var;
    }

    @Override // qd9
    public final void d(int i, View view) {
        byte b = this.a;
        xl3 xl3Var = this.b;
        switch (b) {
            case 0:
                Object obj = xl3Var.D0.y0.G(i).H;
                if (!(obj instanceof k97)) {
                    if (obj instanceof jdb) {
                        jdb jdbVar = (jdb) obj;
                        Bundle j = ez6.j(3, TeXSymbolParser.TYPE_ATTR);
                        j.putString("hashtag", jdbVar.C);
                        j.putInt("storiesCount", jdbVar.J);
                        xl3Var.presentFragment(new vq6(j, null));
                        break;
                    }
                } else {
                    k97 k97Var = (k97) obj;
                    Bundle bundle = new Bundle();
                    long B0 = k97.B0(k97Var.k);
                    TLRPC.Message message = k97Var.k;
                    if (B0 >= 0) {
                        bundle.putLong("user_id", k97.B0(message));
                    } else {
                        bundle.putLong("chat_id", -k97.B0(message));
                    }
                    bundle.putInt("message_id", k97Var.f1());
                    gw1 gw1Var = new gw1(bundle);
                    xl3.B3(gw1Var, k97Var);
                    xl3Var.presentFragment(gw1Var);
                    break;
                }
                break;
            default:
                xl3Var.c0.N0(true);
                ArrayList arrayList = xl3Var.c0.g3;
                xl3Var.A2(arrayList.isEmpty() ? zk4.l3[i] : (xk4) arrayList.get(i));
                break;
        }
    }
}
