// default package

import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class nr7 implements xkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ms7 b;

    public /* synthetic */ nr7(ms7 ms7Var, byte b) {
        this.a = b;
        this.b = ms7Var;
    }

    @Override // xkc
    public final void a(Object obj) {
        hs7 hs7Var;
        byte b = this.a;
        byte b2 = 3;
        ms7 ms7Var = this.b;
        switch (b) {
            case 0:
                if (((Boolean) obj).booleanValue() && !ms7Var.h) {
                    am.g3(new mr7(ms7Var, b2), 420L);
                    break;
                }
                break;
            case 1:
                if (((Boolean) obj).booleanValue() && !ms7Var.h) {
                    am.g3(new mr7(ms7Var, b2), 420L);
                    ms7Var.u1(1, true);
                    break;
                }
                break;
            case 2:
                Integer num = (Integer) obj;
                num.getClass();
                HashSet hashSet = ms7Var.d;
                if (!ms7Var.f) {
                    if (!hashSet.remove(num)) {
                        hashSet.add(num);
                    }
                    ms7Var.a2(ms7Var.b[0]);
                    ms7Var.b2(true);
                    break;
                }
                break;
            case 3:
                ms7Var.q1((String) obj);
                break;
            case 4:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (tL_error != null && "HIDDEN_CHANNELS_LIMIT".equals(tL_error.text) && !ms7Var.h) {
                    ku2.u(null, 2131747964, m41.b0(ms7Var), R.raw.error, 36);
                    break;
                }
                break;
            case 5:
                ms7Var.getClass();
                Integer z = Utilities.z((String) obj);
                HashSet hashSet2 = ms7Var.j0;
                if (!hashSet2.remove(z)) {
                    hashSet2.add(z);
                }
                ms7Var.a2(ms7Var.b[1]);
                ms7Var.b2(true);
                break;
            case 6:
                TLRPC.Message message = (TLRPC.Message) obj;
                if (!ms7Var.h && (hs7Var = ms7Var.b[0].g) != null) {
                    for (int i = 0; i < hs7Var.getChildCount(); i++) {
                        View childAt = hs7Var.getChildAt(i);
                        if (childAt instanceof oc4) {
                            oc4 oc4Var = (oc4) childAt;
                            if (oc4Var.getMessage() != null && oc4Var.getMessage().k == message) {
                                oc4Var.D(true);
                            }
                        }
                    }
                    break;
                }
                break;
            default:
                HashSet hashSet3 = ms7Var.r0;
                hashSet3.clear();
                hashSet3.addAll((HashSet) obj);
                ms7Var.a2(ms7Var.b[0]);
                ms7Var.b2(true);
                break;
        }
    }
}
