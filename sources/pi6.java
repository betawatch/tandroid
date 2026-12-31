// default package

import android.os.Bundle;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class pi6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tl6 b;
    public final /* synthetic */ ngd c;
    public final /* synthetic */ Bundle d;
    public final /* synthetic */ boolean e;

    public /* synthetic */ pi6(byte b, tl6 tl6Var, ngd ngdVar, Bundle bundle, boolean z) {
        this.a = b;
        this.b = tl6Var;
        this.c = ngdVar;
        this.d = bundle;
        this.e = z;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        flb flbVar = flb.b;
        switch (b) {
            case 0:
                boolean d = loa.d(flbVar, tLObject);
                final tl6 tl6Var = this.b;
                final ngd ngdVar = this.c;
                final Bundle bundle = this.d;
                if (!d) {
                    tl6Var.getClass();
                    qe4.b("{PLAYINTEGRITY_REQUESTFIREBASESMS_FALSE} Resend firebase sms because auth.requestFirebaseSms = false");
                    tl6Var.Y1(bundle, ngdVar, "PLAYINTEGRITY_REQUESTFIREBASESMS_FALSE");
                    break;
                } else {
                    tl6Var.O1(false, true);
                    tl6Var.x0 = false;
                    ngdVar.type.verifiedFirebase = true;
                    final byte b2 = 0;
                    final boolean z = this.e;
                    pm.h3(new Runnable() { // from class: qi6
                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (b2) {
                                case 0:
                                    tl6Var.F1(bundle, ngdVar, z);
                                    break;
                                default:
                                    tl6Var.F1(bundle, ngdVar, z);
                                    break;
                            }
                        }
                    });
                    break;
                }
            default:
                boolean d2 = loa.d(flbVar, tLObject);
                final tl6 tl6Var2 = this.b;
                final ngd ngdVar2 = this.c;
                final Bundle bundle2 = this.d;
                if (!d2) {
                    tl6Var2.getClass();
                    qe4.b("{SAFETYNET_REQUESTFIREBASESMS_FALSE} Resend firebase sms because auth.requestFirebaseSms = false");
                    tl6Var2.Y1(bundle2, ngdVar2, "SAFETYNET_REQUESTFIREBASESMS_FALSE");
                    break;
                } else {
                    tl6Var2.O1(false, true);
                    tl6Var2.x0 = false;
                    ngdVar2.type.verifiedFirebase = true;
                    final byte b3 = 1;
                    final boolean z2 = this.e;
                    pm.h3(new Runnable() { // from class: qi6
                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (b3) {
                                case 0:
                                    tl6Var2.F1(bundle2, ngdVar2, z2);
                                    break;
                                default:
                                    tl6Var2.F1(bundle2, ngdVar2, z2);
                                    break;
                            }
                        }
                    });
                    break;
                }
        }
    }
}
