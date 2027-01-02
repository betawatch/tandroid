// default package

import android.os.Bundle;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class kg6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pj6 b;
    public final /* synthetic */ vgd c;
    public final /* synthetic */ Bundle d;
    public final /* synthetic */ qgd e;
    public final /* synthetic */ boolean f;

    public /* synthetic */ kg6(pj6 pj6Var, vgd vgdVar, Bundle bundle, qgd qgdVar, boolean z, byte b) {
        this.a = b;
        this.b = pj6Var;
        this.c = vgdVar;
        this.d = bundle;
        this.e = qgdVar;
        this.f = z;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, bvb bvbVar) {
        byte b = this.a;
        xfb xfbVar = xfb.b;
        vgd vgdVar = this.c;
        switch (b) {
            case 0:
                boolean b2 = dja.b(xfbVar, tLObject);
                final pj6 pj6Var = this.b;
                final Bundle bundle = this.d;
                final qgd qgdVar = this.e;
                if (!b2) {
                    pj6Var.getClass();
                    xc4.b("{SAFETYNET_REQUESTFIREBASESMS_FALSE} Resend firebase sms because auth.requestFirebaseSms = false");
                    pj6Var.Y1(bundle, qgdVar, "SAFETYNET_REQUESTFIREBASESMS_FALSE");
                    break;
                } else {
                    pj6Var.O1(false, true);
                    pj6Var.x0 = false;
                    vgdVar.verifiedFirebase = true;
                    final byte b3 = 1;
                    final boolean z = this.f;
                    pm.h3(new Runnable() { // from class: lg6
                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (b3) {
                                case 0:
                                    pj6Var.F1(bundle, qgdVar, z);
                                    break;
                                default:
                                    pj6Var.F1(bundle, qgdVar, z);
                                    break;
                            }
                        }
                    });
                    break;
                }
            default:
                boolean b4 = dja.b(xfbVar, tLObject);
                final pj6 pj6Var2 = this.b;
                final Bundle bundle2 = this.d;
                final qgd qgdVar2 = this.e;
                if (!b4) {
                    pj6Var2.getClass();
                    xc4.b("{PLAYINTEGRITY_REQUESTFIREBASESMS_FALSE} Resend firebase sms because auth.requestFirebaseSms = false");
                    pj6Var2.Y1(bundle2, qgdVar2, "PLAYINTEGRITY_REQUESTFIREBASESMS_FALSE");
                    break;
                } else {
                    pj6Var2.O1(false, true);
                    pj6Var2.x0 = false;
                    vgdVar.verifiedFirebase = true;
                    final byte b5 = 0;
                    final boolean z2 = this.f;
                    pm.h3(new Runnable() { // from class: lg6
                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (b5) {
                                case 0:
                                    pj6Var2.F1(bundle2, qgdVar2, z2);
                                    break;
                                default:
                                    pj6Var2.F1(bundle2, qgdVar2, z2);
                                    break;
                            }
                        }
                    });
                    break;
                }
        }
    }
}
