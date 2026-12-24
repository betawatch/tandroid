// default package

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tj3 implements ph9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ om3 b;

    public /* synthetic */ tj3(om3 om3Var, byte b) {
        this.a = b;
        this.b = om3Var;
    }

    @Override // ph9
    public final void e(int i, View view) {
        byte b = this.a;
        om3 om3Var = this.b;
        switch (b) {
            case 0:
                Object obj = om3Var.D0.y0.G(i).H;
                if (!(obj instanceof fc7)) {
                    if (obj instanceof mhb) {
                        mhb mhbVar = (mhb) obj;
                        Bundle j = j47.j(3, TeXSymbolParser.TYPE_ATTR);
                        j.putString("hashtag", mhbVar.C);
                        j.putInt("storiesCount", mhbVar.J);
                        om3Var.presentFragment(new bu6(j, null));
                        break;
                    }
                } else {
                    fc7 fc7Var = (fc7) obj;
                    Bundle bundle = new Bundle();
                    long E0 = fc7.E0(fc7Var.k);
                    TLRPC.Message message = fc7Var.k;
                    if (E0 >= 0) {
                        bundle.putLong("user_id", fc7.E0(message));
                    } else {
                        bundle.putLong("chat_id", -fc7.E0(message));
                    }
                    bundle.putInt("message_id", fc7Var.i1());
                    zv1 zv1Var = new zv1(bundle);
                    om3.C3(zv1Var, fc7Var);
                    om3Var.presentFragment(zv1Var);
                    break;
                }
                break;
            default:
                om3Var.c0.P0(true);
                ArrayList arrayList = om3Var.c0.f3;
                om3Var.B2(arrayList.isEmpty() ? ol4.k3[i] : (ml4) arrayList.get(i));
                break;
        }
    }
}
