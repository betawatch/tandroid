// default package

import android.content.Intent;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class jc0 implements kr7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jc0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                kc0 kc0Var = (kc0) obj;
                if (kc0Var.g && i == kc0Var.e) {
                    kc0Var.b(objArr);
                    break;
                }
                break;
            case 1:
                ki6 ki6Var = (ki6) obj;
                int intValue = ((Integer) objArr[0]).intValue();
                ((Integer) objArr[1]).getClass();
                Intent intent = (Intent) objArr[2];
                or7.e().n(this, or7.f5);
                if (intValue == 200) {
                    try {
                        ki6Var.G = (GoogleSignInAccount) tte.b(intent).getResult(zn.class);
                        ki6Var.h(null);
                        break;
                    } catch (zn e) {
                        zd4.g(e, true);
                        return;
                    }
                }
                break;
            default:
                mj6 mj6Var = (mj6) obj;
                int intValue2 = ((Integer) objArr[0]).intValue();
                ((Integer) objArr[1]).getClass();
                Intent intent2 = (Intent) objArr[2];
                or7.e().n(this, or7.f5);
                if (intValue2 == 200) {
                    try {
                        mj6Var.E = (GoogleSignInAccount) tte.b(intent2).getResult(zn.class);
                        mj6Var.h(null);
                        break;
                    } catch (zn e2) {
                        zd4.g(e2, true);
                    }
                }
                break;
        }
    }
}
