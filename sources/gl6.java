// default package

import android.os.Bundle;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gl6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ io6 b;
    public final /* synthetic */ TLRPC.auth_SentCode c;
    public final /* synthetic */ Bundle d;
    public final /* synthetic */ boolean e;

    public /* synthetic */ gl6(byte b, io6 io6Var, Bundle bundle, TLRPC.auth_SentCode auth_sentcode, boolean z) {
        this.a = b;
        this.b = io6Var;
        this.c = auth_sentcode;
        this.d = bundle;
        this.e = z;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                boolean z = tLObject instanceof TLRPC.TL_boolTrue;
                final io6 io6Var = this.b;
                final TLRPC.auth_SentCode auth_sentcode = this.c;
                final Bundle bundle = this.d;
                if (!z) {
                    io6Var.getClass();
                    zf4.b("{SAFETYNET_REQUESTFIREBASESMS_FALSE} Resend firebase sms because auth.requestFirebaseSms = false");
                    io6Var.J1(bundle, auth_sentcode, "SAFETYNET_REQUESTFIREBASESMS_FALSE");
                    break;
                } else {
                    io6Var.z1(false, true);
                    io6Var.t0 = false;
                    auth_sentcode.type.verifiedFirebase = true;
                    final byte b = 0;
                    final boolean z2 = this.e;
                    bm.f3(new Runnable() { // from class: hl6
                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (b) {
                                case 0:
                                    io6Var.r1(bundle, auth_sentcode, z2);
                                    break;
                                default:
                                    io6Var.r1(bundle, auth_sentcode, z2);
                                    break;
                            }
                        }
                    });
                    break;
                }
            default:
                boolean z3 = tLObject instanceof TLRPC.TL_boolTrue;
                final io6 io6Var2 = this.b;
                final TLRPC.auth_SentCode auth_sentcode2 = this.c;
                final Bundle bundle2 = this.d;
                if (!z3) {
                    io6Var2.getClass();
                    zf4.b("{PLAYINTEGRITY_REQUESTFIREBASESMS_FALSE} Resend firebase sms because auth.requestFirebaseSms = false");
                    io6Var2.J1(bundle2, auth_sentcode2, "PLAYINTEGRITY_REQUESTFIREBASESMS_FALSE");
                    break;
                } else {
                    io6Var2.z1(false, true);
                    io6Var2.t0 = false;
                    auth_sentcode2.type.verifiedFirebase = true;
                    final byte b2 = 1;
                    final boolean z4 = this.e;
                    bm.f3(new Runnable() { // from class: hl6
                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (b2) {
                                case 0:
                                    io6Var2.r1(bundle2, auth_sentcode2, z4);
                                    break;
                                default:
                                    io6Var2.r1(bundle2, auth_sentcode2, z4);
                                    break;
                            }
                        }
                    });
                    break;
                }
        }
    }
}
