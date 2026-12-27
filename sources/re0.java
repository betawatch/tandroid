// default package

import android.content.Intent;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class re0 implements m28 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ re0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // m28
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
                hs6 hs6Var = (hs6) obj;
                int intValue = ((Integer) objArr[0]).intValue();
                ((Integer) objArr[1]).getClass();
                Intent intent = (Intent) objArr[2];
                q28.e().n(this, q28.l5);
                if (intValue == 200) {
                    try {
                        hs6Var.J = (GoogleSignInAccount) kug.b(intent).getResult(aq.class);
                        hs6Var.h(null);
                        break;
                    } catch (aq e) {
                        lk4.g(e, true);
                        return;
                    }
                }
                break;
            default:
                kt6 kt6Var = (kt6) obj;
                int intValue2 = ((Integer) objArr[0]).intValue();
                ((Integer) objArr[1]).getClass();
                Intent intent2 = (Intent) objArr[2];
                q28.e().n(this, q28.l5);
                if (intValue2 == 200) {
                    try {
                        kt6Var.H = (GoogleSignInAccount) kug.b(intent2).getResult(aq.class);
                        kt6Var.h(null);
                        break;
                    } catch (aq e2) {
                        lk4.g(e2, true);
                    }
                }
                break;
        }
    }
}
