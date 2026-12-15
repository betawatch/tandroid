// default package

import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ns7 implements zmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nt7 b;

    public /* synthetic */ ns7(nt7 nt7Var, byte b) {
        this.a = b;
        this.b = nt7Var;
    }

    @Override // zmc
    public final void a(Object obj) {
        it7 it7Var;
        byte b = this.a;
        byte b2 = 3;
        nt7 nt7Var = this.b;
        switch (b) {
            case 0:
                if (((Boolean) obj).booleanValue() && !nt7Var.h) {
                    bm.g3(new ms7(nt7Var, b2), 420L);
                    break;
                }
                break;
            case 1:
                if (((Boolean) obj).booleanValue() && !nt7Var.h) {
                    bm.g3(new ms7(nt7Var, b2), 420L);
                    nt7Var.t1(1, true);
                    break;
                }
                break;
            case 2:
                Integer num = (Integer) obj;
                num.getClass();
                HashSet hashSet = nt7Var.d;
                if (!nt7Var.f) {
                    if (!hashSet.remove(num)) {
                        hashSet.add(num);
                    }
                    nt7Var.Z1(nt7Var.b[0]);
                    nt7Var.a2(true);
                    break;
                }
                break;
            case 3:
                nt7Var.p1((String) obj);
                break;
            case 4:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (tL_error != null && "HIDDEN_CHANNELS_LIMIT".equals(tL_error.text) && !nt7Var.h) {
                    zu2.u(null, 2131747948, m41.b0(nt7Var), R.raw.error, 36);
                    break;
                }
                break;
            case 5:
                nt7Var.getClass();
                Integer z = Utilities.z((String) obj);
                HashSet hashSet2 = nt7Var.j0;
                if (!hashSet2.remove(z)) {
                    hashSet2.add(z);
                }
                nt7Var.Z1(nt7Var.b[1]);
                nt7Var.a2(true);
                break;
            case 6:
                TLRPC.Message message = (TLRPC.Message) obj;
                if (!nt7Var.h && (it7Var = nt7Var.b[0].g) != null) {
                    for (int i = 0; i < it7Var.getChildCount(); i++) {
                        View childAt = it7Var.getChildAt(i);
                        if (childAt instanceof fd4) {
                            fd4 fd4Var = (fd4) childAt;
                            if (fd4Var.getMessage() != null && fd4Var.getMessage().k == message) {
                                fd4Var.D(true);
                            }
                        }
                    }
                    break;
                }
                break;
            default:
                HashSet hashSet3 = nt7Var.r0;
                hashSet3.clear();
                hashSet3.addAll((HashSet) obj);
                nt7Var.Z1(nt7Var.b[0]);
                nt7Var.a2(true);
                break;
        }
    }
}
