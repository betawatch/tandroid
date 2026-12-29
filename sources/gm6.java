// default package

import android.os.Bundle;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class gm6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kp6 b;
    public final /* synthetic */ l8d c;
    public final /* synthetic */ Bundle d;
    public final /* synthetic */ boolean e;

    public /* synthetic */ gm6(byte b, kp6 kp6Var, l8d l8dVar, Bundle bundle, boolean z) {
        this.a = b;
        this.b = kp6Var;
        this.c = l8dVar;
        this.d = bundle;
        this.e = z;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        psb psbVar = psb.b;
        switch (b) {
            case 0:
                boolean d = mob.d(psbVar, tLObject);
                final kp6 kp6Var = this.b;
                final l8d l8dVar = this.c;
                final Bundle bundle = this.d;
                if (!d) {
                    kp6Var.getClass();
                    ug4.b("{PLAYINTEGRITY_REQUESTFIREBASESMS_FALSE} Resend firebase sms because auth.requestFirebaseSms = false");
                    kp6Var.Y1(bundle, l8dVar, "PLAYINTEGRITY_REQUESTFIREBASESMS_FALSE");
                    break;
                } else {
                    kp6Var.O1(false, true);
                    kp6Var.x0 = false;
                    l8dVar.type.verifiedFirebase = true;
                    final byte b2 = 1;
                    final boolean z = this.e;
                    nm.h3(new Runnable() { // from class: hm6
                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (b2) {
                                case 0:
                                    kp6Var.F1(bundle, l8dVar, z);
                                    break;
                                default:
                                    kp6Var.F1(bundle, l8dVar, z);
                                    break;
                            }
                        }
                    });
                    break;
                }
            default:
                boolean d2 = mob.d(psbVar, tLObject);
                final kp6 kp6Var2 = this.b;
                final l8d l8dVar2 = this.c;
                final Bundle bundle2 = this.d;
                if (!d2) {
                    kp6Var2.getClass();
                    ug4.b("{SAFETYNET_REQUESTFIREBASESMS_FALSE} Resend firebase sms because auth.requestFirebaseSms = false");
                    kp6Var2.Y1(bundle2, l8dVar2, "SAFETYNET_REQUESTFIREBASESMS_FALSE");
                    break;
                } else {
                    kp6Var2.O1(false, true);
                    kp6Var2.x0 = false;
                    l8dVar2.type.verifiedFirebase = true;
                    final byte b3 = 0;
                    final boolean z2 = this.e;
                    nm.h3(new Runnable() { // from class: hm6
                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (b3) {
                                case 0:
                                    kp6Var2.F1(bundle2, l8dVar2, z2);
                                    break;
                                default:
                                    kp6Var2.F1(bundle2, l8dVar2, z2);
                                    break;
                            }
                        }
                    });
                    break;
                }
        }
    }
}
