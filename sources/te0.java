// default package

import android.content.Intent;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class te0 implements r28 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ te0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ue0 ue0Var = (ue0) obj;
                if (ue0Var.g && i == ue0Var.e) {
                    ue0Var.b(objArr);
                    break;
                }
                break;
            case 1:
                ns6 ns6Var = (ns6) obj;
                int intValue = ((Integer) objArr[0]).intValue();
                ((Integer) objArr[1]).getClass();
                Intent intent = (Intent) objArr[2];
                v28.e().n(this, v28.l5);
                if (intValue == 200) {
                    try {
                        ns6Var.J = (GoogleSignInAccount) jbf.b(intent).getResult(cq.class);
                        ns6Var.h(null);
                        break;
                    } catch (cq e) {
                        rk4.g(e, true);
                        return;
                    }
                }
                break;
            default:
                qt6 qt6Var = (qt6) obj;
                int intValue2 = ((Integer) objArr[0]).intValue();
                ((Integer) objArr[1]).getClass();
                Intent intent2 = (Intent) objArr[2];
                v28.e().n(this, v28.l5);
                if (intValue2 == 200) {
                    try {
                        qt6Var.H = (GoogleSignInAccount) jbf.b(intent2).getResult(cq.class);
                        qt6Var.h(null);
                        break;
                    } catch (cq e2) {
                        rk4.g(e2, true);
                    }
                }
                break;
        }
    }
}
