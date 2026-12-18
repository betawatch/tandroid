// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ky2 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gz2 b;

    public /* synthetic */ ky2(gz2 gz2Var, byte b) {
        this.a = b;
        this.b = gz2Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 1;
        final gz2 gz2Var = this.b;
        switch (b) {
            case 0:
                cm.f3(new Runnable() { // from class: ny2
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        gz2 gz2Var2 = gz2Var;
                        switch (b3) {
                            case 0:
                                if (tL_error2 == null) {
                                    gz2Var2.L = ((TLRPC.TL_accountDaysTTL) tLObject2).days;
                                    gz2Var2.K = (byte) 2;
                                } else {
                                    gz2Var2.K = (byte) 0;
                                }
                                gz2Var2.getNotificationCenter().k(50, new Object[0]);
                                break;
                            default:
                                if (tL_error2 == null) {
                                    gz2Var2.b0 = (TLRPC.GlobalPrivacySettings) tLObject2;
                                    gz2Var2.J = (byte) 2;
                                } else {
                                    gz2Var2.J = (byte) 0;
                                }
                                gz2Var2.getNotificationCenter().k(50, new Object[0]);
                                break;
                        }
                    }
                });
                break;
            case 1:
                if (tLObject != null) {
                    TLRPC.TL_help_inviteText tL_help_inviteText = (TLRPC.TL_help_inviteText) tLObject;
                    if (tL_help_inviteText.message.length() != 0) {
                        cm.f3(new fi2(gz2Var, tL_help_inviteText, b2));
                        break;
                    }
                }
                break;
            default:
                final byte b3 = 0;
                cm.f3(new Runnable() { // from class: ny2
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        gz2 gz2Var2 = gz2Var;
                        switch (b32) {
                            case 0:
                                if (tL_error2 == null) {
                                    gz2Var2.L = ((TLRPC.TL_accountDaysTTL) tLObject2).days;
                                    gz2Var2.K = (byte) 2;
                                } else {
                                    gz2Var2.K = (byte) 0;
                                }
                                gz2Var2.getNotificationCenter().k(50, new Object[0]);
                                break;
                            default:
                                if (tL_error2 == null) {
                                    gz2Var2.b0 = (TLRPC.GlobalPrivacySettings) tLObject2;
                                    gz2Var2.J = (byte) 2;
                                } else {
                                    gz2Var2.J = (byte) 0;
                                }
                                gz2Var2.getNotificationCenter().k(50, new Object[0]);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
