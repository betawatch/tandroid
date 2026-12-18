// default package

import android.content.Intent;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class td0 implements r18 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ td0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ud0 ud0Var = (ud0) obj;
                if (ud0Var.g && i == ud0Var.e) {
                    ud0Var.b(objArr);
                    break;
                }
                break;
            case 1:
                fr6 fr6Var = (fr6) obj;
                int intValue = ((Integer) objArr[0]).intValue();
                ((Integer) objArr[1]).getClass();
                Intent intent = (Intent) objArr[2];
                v18.e().n(this, v18.h5);
                if (intValue == 200) {
                    try {
                        fr6Var.J = (GoogleSignInAccount) baf.b(intent).getResult(cp.class);
                        fr6Var.h(null);
                        break;
                    } catch (cp e) {
                        pj4.g(e, true);
                        return;
                    }
                }
                break;
            default:
                is6 is6Var = (is6) obj;
                int intValue2 = ((Integer) objArr[0]).intValue();
                ((Integer) objArr[1]).getClass();
                Intent intent2 = (Intent) objArr[2];
                v18.e().n(this, v18.h5);
                if (intValue2 == 200) {
                    try {
                        is6Var.H = (GoogleSignInAccount) baf.b(intent2).getResult(cp.class);
                        is6Var.h(null);
                        break;
                    } catch (cp e2) {
                        pj4.g(e2, true);
                    }
                }
                break;
        }
    }
}
