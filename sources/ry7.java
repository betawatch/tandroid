// default package

import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ry7 implements yvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pz7 b;

    public /* synthetic */ ry7(pz7 pz7Var, byte b) {
        this.a = b;
        this.b = pz7Var;
    }

    @Override // yvc
    public final void a(Object obj) {
        kz7 kz7Var;
        byte b = this.a;
        byte b2 = 3;
        pz7 pz7Var = this.b;
        switch (b) {
            case 0:
                if (((Boolean) obj).booleanValue() && !pz7Var.h) {
                    cm.g3(new qy7(pz7Var, b2), 420L);
                    break;
                }
                break;
            case 1:
                if (((Boolean) obj).booleanValue() && !pz7Var.h) {
                    cm.g3(new qy7(pz7Var, b2), 420L);
                    pz7Var.A1(1, true);
                    break;
                }
                break;
            case 2:
                Integer num = (Integer) obj;
                num.getClass();
                HashSet hashSet = pz7Var.d;
                if (!pz7Var.f) {
                    if (!hashSet.remove(num)) {
                        hashSet.add(num);
                    }
                    pz7Var.g2(pz7Var.b[0]);
                    pz7Var.h2(true);
                    break;
                }
                break;
            case 3:
                pz7Var.w1((String) obj);
                break;
            case 4:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (tL_error != null && "HIDDEN_CHANNELS_LIMIT".equals(tL_error.text) && !pz7Var.h) {
                    xv2.v(null, 2131747912, d51.b0(pz7Var), R.raw.error, 36);
                    break;
                }
                break;
            case 5:
                pz7Var.getClass();
                Integer z = Utilities.z((String) obj);
                HashSet hashSet2 = pz7Var.m0;
                if (!hashSet2.remove(z)) {
                    hashSet2.add(z);
                }
                pz7Var.g2(pz7Var.b[1]);
                pz7Var.h2(true);
                break;
            case 6:
                TLRPC.Message message = (TLRPC.Message) obj;
                if (!pz7Var.h && (kz7Var = pz7Var.b[0].g) != null) {
                    for (int i = 0; i < kz7Var.getChildCount(); i++) {
                        View childAt = kz7Var.getChildAt(i);
                        if (childAt instanceof tg4) {
                            tg4 tg4Var = (tg4) childAt;
                            if (tg4Var.getMessage() != null && tg4Var.getMessage().k == message) {
                                tg4Var.D(true);
                            }
                        }
                    }
                    break;
                }
                break;
            default:
                HashSet hashSet3 = pz7Var.u0;
                hashSet3.clear();
                hashSet3.addAll((HashSet) obj);
                pz7Var.g2(pz7Var.b[0]);
                pz7Var.h2(true);
                break;
        }
    }
}
