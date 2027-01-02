// default package

import android.content.Intent;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ud0 implements fq7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ud0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        boolean z;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                sd0 sd0Var = (sd0) obj;
                if (sd0Var.g && i == sd0Var.e) {
                    switch (sd0Var.h) {
                        case 0:
                            nlb nlbVar = (nlb) objArr[0];
                            if (nlbVar != null && nlbVar.id == ((jlb) sd0Var.c).id && (z = sd0Var.g)) {
                                if (z) {
                                    sd0Var.g = false;
                                    sd0Var.b.n(sd0Var.a, sd0Var.e);
                                }
                                sd0Var.f.accept(nlbVar);
                                break;
                            }
                            break;
                        default:
                            if (((Long) objArr[0]).longValue() == ((w8d) sd0Var.c).id) {
                                x8d x8dVar = (x8d) objArr[1];
                                boolean z2 = sd0Var.g;
                                if (z2) {
                                    if (z2) {
                                        sd0Var.g = false;
                                        sd0Var.b.n(sd0Var.a, sd0Var.e);
                                    }
                                    sd0Var.f.accept(x8dVar);
                                    break;
                                }
                            }
                            break;
                    }
                }
                break;
            case 1:
                zg6 zg6Var = (zg6) obj;
                int intValue = ((Integer) objArr[0]).intValue();
                ((Integer) objArr[1]).getClass();
                Intent intent = (Intent) objArr[2];
                jq7.e().n(this, jq7.l5);
                if (intValue == 200) {
                    try {
                        zg6Var.J = (GoogleSignInAccount) pyh.b(intent).getResult(pp.class);
                        zg6Var.h(null);
                        break;
                    } catch (pp e) {
                        xc4.g(e, true);
                        return;
                    }
                }
                break;
            default:
                gi6 gi6Var = (gi6) obj;
                int intValue2 = ((Integer) objArr[0]).intValue();
                ((Integer) objArr[1]).getClass();
                Intent intent2 = (Intent) objArr[2];
                jq7.e().n(this, jq7.l5);
                if (intValue2 == 200) {
                    try {
                        gi6Var.H = (GoogleSignInAccount) pyh.b(intent2).getResult(pp.class);
                        gi6Var.h(null);
                        break;
                    } catch (pp e2) {
                        xc4.g(e2, true);
                    }
                }
                break;
        }
    }
}
