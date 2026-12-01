// default package

import android.content.Intent;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class jc0 implements jr7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jc0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // jr7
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
                li6 li6Var = (li6) obj;
                int intValue = ((Integer) objArr[0]).intValue();
                ((Integer) objArr[1]).getClass();
                Intent intent = (Intent) objArr[2];
                nr7.e().n(this, nr7.f5);
                if (intValue == 200) {
                    try {
                        li6Var.G = (GoogleSignInAccount) ste.b(intent).getResult(zn.class);
                        li6Var.h(null);
                        break;
                    } catch (zn e) {
                        ae4.g(e, true);
                        return;
                    }
                }
                break;
            default:
                nj6 nj6Var = (nj6) obj;
                int intValue2 = ((Integer) objArr[0]).intValue();
                ((Integer) objArr[1]).getClass();
                Intent intent2 = (Intent) objArr[2];
                nr7.e().n(this, nr7.f5);
                if (intValue2 == 200) {
                    try {
                        nj6Var.E = (GoogleSignInAccount) ste.b(intent2).getResult(zn.class);
                        nj6Var.h(null);
                        break;
                    } catch (zn e2) {
                        ae4.g(e2, true);
                    }
                }
                break;
        }
    }
}
