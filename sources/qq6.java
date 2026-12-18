// default package

import android.os.Bundle;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qq6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ut6 b;
    public final /* synthetic */ TLRPC.auth_SentCode c;
    public final /* synthetic */ Bundle d;
    public final /* synthetic */ boolean e;

    public /* synthetic */ qq6(byte b, ut6 ut6Var, Bundle bundle, TLRPC.auth_SentCode auth_sentcode, boolean z) {
        this.a = b;
        this.b = ut6Var;
        this.c = auth_sentcode;
        this.d = bundle;
        this.e = z;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                boolean z = tLObject instanceof TLRPC.TL_boolTrue;
                final ut6 ut6Var = this.b;
                final TLRPC.auth_SentCode auth_sentcode = this.c;
                final Bundle bundle = this.d;
                if (!z) {
                    ut6Var.getClass();
                    pj4.b("{SAFETYNET_REQUESTFIREBASESMS_FALSE} Resend firebase sms because auth.requestFirebaseSms = false");
                    ut6Var.Q1(bundle, auth_sentcode, "SAFETYNET_REQUESTFIREBASESMS_FALSE");
                    break;
                } else {
                    ut6Var.G1(false, true);
                    ut6Var.w0 = false;
                    auth_sentcode.type.verifiedFirebase = true;
                    final byte b = 0;
                    final boolean z2 = this.e;
                    cm.f3(new Runnable() { // from class: rq6
                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (b) {
                                case 0:
                                    ut6Var.y1(bundle, auth_sentcode, z2);
                                    break;
                                default:
                                    ut6Var.y1(bundle, auth_sentcode, z2);
                                    break;
                            }
                        }
                    });
                    break;
                }
            default:
                boolean z3 = tLObject instanceof TLRPC.TL_boolTrue;
                final ut6 ut6Var2 = this.b;
                final TLRPC.auth_SentCode auth_sentcode2 = this.c;
                final Bundle bundle2 = this.d;
                if (!z3) {
                    ut6Var2.getClass();
                    pj4.b("{PLAYINTEGRITY_REQUESTFIREBASESMS_FALSE} Resend firebase sms because auth.requestFirebaseSms = false");
                    ut6Var2.Q1(bundle2, auth_sentcode2, "PLAYINTEGRITY_REQUESTFIREBASESMS_FALSE");
                    break;
                } else {
                    ut6Var2.G1(false, true);
                    ut6Var2.w0 = false;
                    auth_sentcode2.type.verifiedFirebase = true;
                    final byte b2 = 1;
                    final boolean z4 = this.e;
                    cm.f3(new Runnable() { // from class: rq6
                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (b2) {
                                case 0:
                                    ut6Var2.y1(bundle2, auth_sentcode2, z4);
                                    break;
                                default:
                                    ut6Var2.y1(bundle2, auth_sentcode2, z4);
                                    break;
                            }
                        }
                    });
                    break;
                }
        }
    }
}
