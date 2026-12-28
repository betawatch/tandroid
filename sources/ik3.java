// default package

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ik3 implements ye9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zm3 b;

    public /* synthetic */ ik3(zm3 zm3Var, byte b) {
        this.a = b;
        this.b = zm3Var;
    }

    @Override // ye9
    public final void f(int i, View view) {
        byte b = this.a;
        zm3 zm3Var = this.b;
        switch (b) {
            case 0:
                Object obj = zm3Var.G0.B0.G(i).H;
                if (!(obj instanceof xa7)) {
                    if (obj instanceof rdb) {
                        rdb rdbVar = (rdb) obj;
                        Bundle i2 = g59.i(3, TeXSymbolParser.TYPE_ATTR);
                        i2.putString("hashtag", rdbVar.C);
                        i2.putInt("storiesCount", rdbVar.J);
                        zm3Var.presentFragment(new zs6(i2, null));
                        break;
                    }
                } else {
                    xa7 xa7Var = (xa7) obj;
                    Bundle bundle = new Bundle();
                    long E0 = xa7.E0(xa7Var.k);
                    TLRPC.Message message = xa7Var.k;
                    if (E0 >= 0) {
                        bundle.putLong("user_id", xa7.E0(message));
                    } else {
                        bundle.putLong("chat_id", -xa7.E0(message));
                    }
                    bundle.putInt("message_id", xa7Var.j1());
                    yv1 yv1Var = new yv1(bundle);
                    zm3.J3(yv1Var, xa7Var);
                    zm3Var.presentFragment(yv1Var);
                    break;
                }
                break;
            default:
                zm3Var.f0.P0(true);
                ArrayList arrayList = zm3Var.f0.i3;
                zm3Var.I2(arrayList.isEmpty() ? mm4.n3[i] : (km4) arrayList.get(i));
                break;
        }
    }
}
