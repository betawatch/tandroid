// default package

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hh3 implements z89 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dk3 b;

    public /* synthetic */ hh3(dk3 dk3Var, byte b) {
        this.a = b;
        this.b = dk3Var;
    }

    @Override // z89
    public final void e(int i, View view) {
        byte b = this.a;
        dk3 dk3Var = this.b;
        switch (b) {
            case 0:
                Object obj = dk3Var.D0.y0.G(i).H;
                if (!(obj instanceof y57)) {
                    if (obj instanceof g8b) {
                        g8b g8bVar = (g8b) obj;
                        Bundle j = uv6.j(3, TeXSymbolParser.TYPE_ATTR);
                        j.putString("hashtag", g8bVar.C);
                        j.putInt("storiesCount", g8bVar.J);
                        dk3Var.presentFragment(new jn6(j, null));
                        break;
                    }
                } else {
                    y57 y57Var = (y57) obj;
                    Bundle bundle = new Bundle();
                    long B0 = y57.B0(y57Var.k);
                    TLRPC.Message message = y57Var.k;
                    if (B0 >= 0) {
                        bundle.putLong("user_id", y57.B0(message));
                    } else {
                        bundle.putLong("chat_id", -y57.B0(message));
                    }
                    bundle.putInt("message_id", y57Var.e1());
                    cv1 cv1Var = new cv1(bundle);
                    dk3.B3(cv1Var, y57Var);
                    dk3Var.presentFragment(cv1Var);
                    break;
                }
                break;
            default:
                dk3Var.c0.L0(true);
                ArrayList arrayList = dk3Var.c0.f3;
                dk3Var.A2(arrayList.isEmpty() ? oi4.k3[i] : (mi4) arrayList.get(i));
                break;
        }
    }
}
