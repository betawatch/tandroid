// default package

import android.content.Intent;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class re0 implements a38 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ re0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                se0 se0Var = (se0) obj;
                if (se0Var.g && i == se0Var.e) {
                    se0Var.b(objArr);
                    break;
                }
                break;
            case 1:
                js6 js6Var = (js6) obj;
                int intValue = ((Integer) objArr[0]).intValue();
                ((Integer) objArr[1]).getClass();
                Intent intent = (Intent) objArr[2];
                e38.e().n(this, e38.l5);
                if (intValue == 200) {
                    try {
                        js6Var.J = (GoogleSignInAccount) yvg.b(intent).getResult(aq.class);
                        js6Var.h(null);
                        break;
                    } catch (aq e) {
                        mk4.g(e, true);
                        return;
                    }
                }
                break;
            default:
                mt6 mt6Var = (mt6) obj;
                int intValue2 = ((Integer) objArr[0]).intValue();
                ((Integer) objArr[1]).getClass();
                Intent intent2 = (Intent) objArr[2];
                e38.e().n(this, e38.l5);
                if (intValue2 == 200) {
                    try {
                        mt6Var.H = (GoogleSignInAccount) yvg.b(intent2).getResult(aq.class);
                        mt6Var.h(null);
                        break;
                    } catch (aq e2) {
                        mk4.g(e2, true);
                    }
                }
                break;
        }
    }
}
