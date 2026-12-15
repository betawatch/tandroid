// default package

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tj3 implements of9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nm3 b;

    public /* synthetic */ tj3(nm3 nm3Var, byte b) {
        this.a = b;
        this.b = nm3Var;
    }

    @Override // of9
    public final void c(int i, View view) {
        byte b = this.a;
        nm3 nm3Var = this.b;
        switch (b) {
            case 0:
                Object obj = nm3Var.D0.y0.G(i).H;
                if (!(obj instanceof xa7)) {
                    if (obj instanceof mfb) {
                        mfb mfbVar = (mfb) obj;
                        Bundle j = a37.j(3, TeXSymbolParser.TYPE_ATTR);
                        j.putString("hashtag", mfbVar.C);
                        j.putInt("storiesCount", mfbVar.J);
                        nm3Var.presentFragment(new us6(j, null));
                        break;
                    }
                } else {
                    xa7 xa7Var = (xa7) obj;
                    Bundle bundle = new Bundle();
                    long B0 = xa7.B0(xa7Var.k);
                    TLRPC.Message message = xa7Var.k;
                    if (B0 >= 0) {
                        bundle.putLong("user_id", xa7.B0(message));
                    } else {
                        bundle.putLong("chat_id", -xa7.B0(message));
                    }
                    bundle.putInt("message_id", xa7Var.f1());
                    gw1 gw1Var = new gw1(bundle);
                    nm3.C3(gw1Var, xa7Var);
                    nm3Var.presentFragment(gw1Var);
                    break;
                }
                break;
            default:
                nm3Var.c0.O0(true);
                ArrayList arrayList = nm3Var.c0.g3;
                nm3Var.B2(arrayList.isEmpty() ? pl4.l3[i] : (nl4) arrayList.get(i));
                break;
        }
    }
}
