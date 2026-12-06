// default package

import android.content.Intent;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class cd0 implements ut7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cd0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                dd0 dd0Var = (dd0) obj;
                if (dd0Var.g && i == dd0Var.e) {
                    dd0Var.b(objArr);
                    break;
                }
                break;
            case 1:
                vj6 vj6Var = (vj6) obj;
                int intValue = ((Integer) objArr[0]).intValue();
                ((Integer) objArr[1]).getClass();
                Intent intent = (Intent) objArr[2];
                yt7.e().n(this, yt7.h5);
                if (intValue == 200) {
                    try {
                        vj6Var.G = (GoogleSignInAccount) mwe.b(intent).getResult(to.class);
                        vj6Var.h(null);
                        break;
                    } catch (to e) {
                        if4.g(e, true);
                        return;
                    }
                }
                break;
            default:
                xk6 xk6Var = (xk6) obj;
                int intValue2 = ((Integer) objArr[0]).intValue();
                ((Integer) objArr[1]).getClass();
                Intent intent2 = (Intent) objArr[2];
                yt7.e().n(this, yt7.h5);
                if (intValue2 == 200) {
                    try {
                        xk6Var.E = (GoogleSignInAccount) mwe.b(intent2).getResult(to.class);
                        xk6Var.h(null);
                        break;
                    } catch (to e2) {
                        if4.g(e2, true);
                    }
                }
                break;
        }
    }
}
