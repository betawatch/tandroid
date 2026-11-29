// default package

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hi3 implements i99 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bl3 b;

    public /* synthetic */ hi3(bl3 bl3Var, byte b) {
        this.a = b;
        this.b = bl3Var;
    }

    @Override // i99
    public final void d(int i, View view) {
        byte b = this.a;
        bl3 bl3Var = this.b;
        switch (b) {
            case 0:
                Object obj = bl3Var.D0.y0.G(i).H;
                if (!(obj instanceof s67)) {
                    if (obj instanceof n8b) {
                        n8b n8bVar = (n8b) obj;
                        Bundle j = ow6.j(3, TeXSymbolParser.TYPE_ATTR);
                        j.putString("hashtag", n8bVar.C);
                        j.putInt("storiesCount", n8bVar.J);
                        bl3Var.presentFragment(new co6(j, null));
                        break;
                    }
                } else {
                    s67 s67Var = (s67) obj;
                    Bundle bundle = new Bundle();
                    long B0 = s67.B0(s67Var.k);
                    TLRPC.Message message = s67Var.k;
                    if (B0 >= 0) {
                        bundle.putLong("user_id", s67.B0(message));
                    } else {
                        bundle.putLong("chat_id", -s67.B0(message));
                    }
                    bundle.putInt("message_id", s67Var.e1());
                    zv1 zv1Var = new zv1(bundle);
                    bl3.C3(zv1Var, s67Var);
                    bl3Var.presentFragment(zv1Var);
                    break;
                }
                break;
            default:
                bl3Var.c0.K0(true);
                ArrayList arrayList = bl3Var.c0.f3;
                bl3Var.B2(arrayList.isEmpty() ? xi4.k3[i] : (vi4) arrayList.get(i));
                break;
        }
    }
}
