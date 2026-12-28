// default package

import android.os.Bundle;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ll6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ po6 b;
    public final /* synthetic */ r5d c;
    public final /* synthetic */ Bundle d;
    public final /* synthetic */ boolean e;

    public /* synthetic */ ll6(byte b, po6 po6Var, r5d r5dVar, Bundle bundle, boolean z) {
        this.a = b;
        this.b = po6Var;
        this.c = r5dVar;
        this.d = bundle;
        this.e = z;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        hqb hqbVar = hqb.b;
        switch (b) {
            case 0:
                boolean d = emb.d(hqbVar, tLObject);
                final po6 po6Var = this.b;
                final r5d r5dVar = this.c;
                final Bundle bundle = this.d;
                if (!d) {
                    po6Var.getClass();
                    tg4.b("{PLAYINTEGRITY_REQUESTFIREBASESMS_FALSE} Resend firebase sms because auth.requestFirebaseSms = false");
                    po6Var.Y1(bundle, r5dVar, "PLAYINTEGRITY_REQUESTFIREBASESMS_FALSE");
                    break;
                } else {
                    po6Var.O1(false, true);
                    po6Var.x0 = false;
                    r5dVar.type.verifiedFirebase = true;
                    final byte b2 = 1;
                    final boolean z = this.e;
                    nm.h3(new Runnable() { // from class: ml6
                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (b2) {
                                case 0:
                                    po6Var.F1(bundle, r5dVar, z);
                                    break;
                                default:
                                    po6Var.F1(bundle, r5dVar, z);
                                    break;
                            }
                        }
                    });
                    break;
                }
            default:
                boolean d2 = emb.d(hqbVar, tLObject);
                final po6 po6Var2 = this.b;
                final r5d r5dVar2 = this.c;
                final Bundle bundle2 = this.d;
                if (!d2) {
                    po6Var2.getClass();
                    tg4.b("{SAFETYNET_REQUESTFIREBASESMS_FALSE} Resend firebase sms because auth.requestFirebaseSms = false");
                    po6Var2.Y1(bundle2, r5dVar2, "SAFETYNET_REQUESTFIREBASESMS_FALSE");
                    break;
                } else {
                    po6Var2.O1(false, true);
                    po6Var2.x0 = false;
                    r5dVar2.type.verifiedFirebase = true;
                    final byte b3 = 0;
                    final boolean z2 = this.e;
                    nm.h3(new Runnable() { // from class: ml6
                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (b3) {
                                case 0:
                                    po6Var2.F1(bundle2, r5dVar2, z2);
                                    break;
                                default:
                                    po6Var2.F1(bundle2, r5dVar2, z2);
                                    break;
                            }
                        }
                    });
                    break;
                }
        }
    }
}
