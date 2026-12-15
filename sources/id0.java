// default package

import android.content.Intent;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class id0 implements qv7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ id0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // qv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                jd0 jd0Var = (jd0) obj;
                if (jd0Var.g && i == jd0Var.e) {
                    jd0Var.b(objArr);
                    break;
                }
                break;
            case 1:
                am6 am6Var = (am6) obj;
                int intValue = ((Integer) objArr[0]).intValue();
                ((Integer) objArr[1]).getClass();
                Intent intent = (Intent) objArr[2];
                uv7.e().n(this, uv7.h5);
                if (intValue == 200) {
                    try {
                        am6Var.G = (GoogleSignInAccount) lze.b(intent).getResult(bp.class);
                        am6Var.h(null);
                        break;
                    } catch (bp e) {
                        cg4.g(e, true);
                        return;
                    }
                }
                break;
            default:
                dn6 dn6Var = (dn6) obj;
                int intValue2 = ((Integer) objArr[0]).intValue();
                ((Integer) objArr[1]).getClass();
                Intent intent2 = (Intent) objArr[2];
                uv7.e().n(this, uv7.h5);
                if (intValue2 == 200) {
                    try {
                        dn6Var.E = (GoogleSignInAccount) lze.b(intent2).getResult(bp.class);
                        dn6Var.h(null);
                        break;
                    } catch (bp e2) {
                        cg4.g(e2, true);
                    }
                }
                break;
        }
    }
}
