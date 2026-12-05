// default package

import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mq7 implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lr7 b;

    public /* synthetic */ mq7(lr7 lr7Var, byte b) {
        this.a = b;
        this.b = lr7Var;
    }

    @Override // fkc
    public final void a(Object obj) {
        gr7 gr7Var;
        byte b = this.a;
        byte b2 = 5;
        lr7 lr7Var = this.b;
        switch (b) {
            case 0:
                if (((Boolean) obj).booleanValue() && !lr7Var.h) {
                    pl.f3(new lq7(lr7Var, b2), 420L);
                    break;
                }
                break;
            case 1:
                if (((Boolean) obj).booleanValue() && !lr7Var.h) {
                    pl.f3(new lq7(lr7Var, b2), 420L);
                    lr7Var.n1(1, true);
                    break;
                }
                break;
            case 2:
                Integer num = (Integer) obj;
                num.getClass();
                HashSet hashSet = lr7Var.d;
                if (!lr7Var.f) {
                    if (!hashSet.remove(num)) {
                        hashSet.add(num);
                    }
                    lr7Var.T1(lr7Var.b[0]);
                    lr7Var.U1(true);
                    break;
                }
                break;
            case 3:
                lr7Var.j1((String) obj);
                break;
            case 4:
                TLRPC.Message message = (TLRPC.Message) obj;
                if (!lr7Var.h && (gr7Var = lr7Var.b[0].g) != null) {
                    for (int i = 0; i < gr7Var.getChildCount(); i++) {
                        View childAt = gr7Var.getChildAt(i);
                        if (childAt instanceof ic4) {
                            ic4 ic4Var = (ic4) childAt;
                            if (ic4Var.getMessage() != null && ic4Var.getMessage().k == message) {
                                ic4Var.D(true);
                            }
                        }
                    }
                    break;
                }
                break;
            case 5:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (tL_error != null && "HIDDEN_CHANNELS_LIMIT".equals(tL_error.text) && !lr7Var.h) {
                    zt2.u(null, 2131747980, c41.b0(lr7Var), R.raw.error, 36);
                    break;
                }
                break;
            case 6:
                lr7Var.getClass();
                Integer z = Utilities.z((String) obj);
                HashSet hashSet2 = lr7Var.j0;
                if (!hashSet2.remove(z)) {
                    hashSet2.add(z);
                }
                lr7Var.T1(lr7Var.b[1]);
                lr7Var.U1(true);
                break;
            default:
                HashSet hashSet3 = lr7Var.r0;
                hashSet3.clear();
                hashSet3.addAll((HashSet) obj);
                lr7Var.T1(lr7Var.b[0]);
                lr7Var.U1(true);
                break;
        }
    }
}
