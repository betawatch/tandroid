// default package

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class ln3 implements in9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eq3 b;

    public /* synthetic */ ln3(eq3 eq3Var, byte b) {
        this.a = b;
        this.b = eq3Var;
    }

    @Override // in9
    public final void d(int i, View view) {
        byte b = this.a;
        eq3 eq3Var = this.b;
        switch (b) {
            case 0:
                Object obj = eq3Var.G0.B0.G(i).H;
                if (!(obj instanceof qh7)) {
                    if (obj instanceof iob) {
                        iob iobVar = (iob) obj;
                        Bundle i2 = hd9.i(3, TeXSymbolParser.TYPE_ATTR);
                        i2.putString("hashtag", iobVar.C);
                        i2.putInt("storiesCount", iobVar.J);
                        eq3Var.presentFragment(new qz6(i2, null));
                        break;
                    }
                } else {
                    qh7 qh7Var = (qh7) obj;
                    Bundle bundle = new Bundle();
                    long E0 = qh7.E0(qh7Var.k);
                    TLRPC.Message message = qh7Var.k;
                    if (E0 >= 0) {
                        bundle.putLong("user_id", qh7.E0(message));
                    } else {
                        bundle.putLong("chat_id", -qh7.E0(message));
                    }
                    bundle.putInt("message_id", qh7Var.i1());
                    wx1 wx1Var = new wx1(bundle);
                    eq3.J3(wx1Var, qh7Var);
                    eq3Var.presentFragment(wx1Var);
                    break;
                }
                break;
            default:
                eq3Var.f0.P0(true);
                ArrayList arrayList = eq3Var.f0.i3;
                eq3Var.I2(arrayList.isEmpty() ? nq4.n3[i] : (lq4) arrayList.get(i));
                break;
        }
    }
}
