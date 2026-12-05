// default package

import android.os.Bundle;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bj6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dm6 b;
    public final /* synthetic */ TLRPC.auth_SentCode c;
    public final /* synthetic */ Bundle d;
    public final /* synthetic */ boolean e;

    public /* synthetic */ bj6(byte b, dm6 dm6Var, Bundle bundle, TLRPC.auth_SentCode auth_sentcode, boolean z) {
        this.a = b;
        this.b = dm6Var;
        this.c = auth_sentcode;
        this.d = bundle;
        this.e = z;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                boolean z = tLObject instanceof TLRPC.TL_boolTrue;
                final dm6 dm6Var = this.b;
                final TLRPC.auth_SentCode auth_sentcode = this.c;
                final Bundle bundle = this.d;
                if (!z) {
                    dm6Var.getClass();
                    ef4.b("{SAFETYNET_REQUESTFIREBASESMS_FALSE} Resend firebase sms because auth.requestFirebaseSms = false");
                    dm6Var.H1(bundle, auth_sentcode, "SAFETYNET_REQUESTFIREBASESMS_FALSE");
                    break;
                } else {
                    dm6Var.y1(false, true);
                    dm6Var.r0 = false;
                    auth_sentcode.type.verifiedFirebase = true;
                    final byte b = 0;
                    final boolean z2 = this.e;
                    pl.e3(new Runnable() { // from class: cj6
                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (b) {
                                case 0:
                                    dm6Var.q1(bundle, auth_sentcode, z2);
                                    break;
                                default:
                                    dm6Var.q1(bundle, auth_sentcode, z2);
                                    break;
                            }
                        }
                    });
                    break;
                }
            default:
                boolean z3 = tLObject instanceof TLRPC.TL_boolTrue;
                final dm6 dm6Var2 = this.b;
                final TLRPC.auth_SentCode auth_sentcode2 = this.c;
                final Bundle bundle2 = this.d;
                if (!z3) {
                    dm6Var2.getClass();
                    ef4.b("{PLAYINTEGRITY_REQUESTFIREBASESMS_FALSE} Resend firebase sms because auth.requestFirebaseSms = false");
                    dm6Var2.H1(bundle2, auth_sentcode2, "PLAYINTEGRITY_REQUESTFIREBASESMS_FALSE");
                    break;
                } else {
                    dm6Var2.y1(false, true);
                    dm6Var2.r0 = false;
                    auth_sentcode2.type.verifiedFirebase = true;
                    final byte b2 = 1;
                    final boolean z4 = this.e;
                    pl.e3(new Runnable() { // from class: cj6
                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (b2) {
                                case 0:
                                    dm6Var2.q1(bundle2, auth_sentcode2, z4);
                                    break;
                                default:
                                    dm6Var2.q1(bundle2, auth_sentcode2, z4);
                                    break;
                            }
                        }
                    });
                    break;
                }
        }
    }
}
