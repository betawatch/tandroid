// default package

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class jk3 implements qg9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ an3 b;

    public /* synthetic */ jk3(an3 an3Var, byte b) {
        this.a = b;
        this.b = an3Var;
    }

    @Override // qg9
    public final void f(int i, View view) {
        byte b = this.a;
        an3 an3Var = this.b;
        switch (b) {
            case 0:
                Object obj = an3Var.G0.B0.G(i).H;
                if (!(obj instanceof dc7)) {
                    if (obj instanceof kfb) {
                        kfb kfbVar = (kfb) obj;
                        Bundle i2 = y69.i(3, TeXSymbolParser.TYPE_ATTR);
                        i2.putString("hashtag", kfbVar.C);
                        i2.putInt("storiesCount", kfbVar.J);
                        an3Var.presentFragment(new gu6(i2, null));
                        break;
                    }
                } else {
                    dc7 dc7Var = (dc7) obj;
                    Bundle bundle = new Bundle();
                    long E0 = dc7.E0(dc7Var.k);
                    TLRPC.Message message = dc7Var.k;
                    if (E0 >= 0) {
                        bundle.putLong("user_id", dc7.E0(message));
                    } else {
                        bundle.putLong("chat_id", -dc7.E0(message));
                    }
                    bundle.putInt("message_id", dc7Var.j1());
                    yv1 yv1Var = new yv1(bundle);
                    an3.J3(yv1Var, dc7Var);
                    an3Var.presentFragment(yv1Var);
                    break;
                }
                break;
            default:
                an3Var.f0.P0(true);
                ArrayList arrayList = an3Var.f0.i3;
                an3Var.I2(arrayList.isEmpty() ? nm4.n3[i] : (lm4) arrayList.get(i));
                break;
        }
    }
}
