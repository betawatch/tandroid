// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class nz2 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j03 b;

    public /* synthetic */ nz2(j03 j03Var, byte b) {
        this.a = b;
        this.b = j03Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 1;
        final j03 j03Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new Runnable() { // from class: qz2
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        j03 j03Var2 = j03Var;
                        switch (b3) {
                            case 0:
                                if (tL_error2 == null) {
                                    j03Var2.L = ((TLRPC.TL_accountDaysTTL) tLObject2).days;
                                    j03Var2.K = (byte) 2;
                                } else {
                                    j03Var2.K = (byte) 0;
                                }
                                j03Var2.getNotificationCenter().k(50, new Object[0]);
                                break;
                            default:
                                if (tL_error2 == null) {
                                    j03Var2.b0 = (TLRPC.GlobalPrivacySettings) tLObject2;
                                    j03Var2.J = (byte) 2;
                                } else {
                                    j03Var2.J = (byte) 0;
                                }
                                j03Var2.getNotificationCenter().k(50, new Object[0]);
                                break;
                        }
                    }
                });
                break;
            case 1:
                if (tLObject != null) {
                    TLRPC.TL_help_inviteText tL_help_inviteText = (TLRPC.TL_help_inviteText) tLObject;
                    if (tL_help_inviteText.message.length() != 0) {
                        cn.g3(new jj2(j03Var, tL_help_inviteText, b2));
                        break;
                    }
                }
                break;
            default:
                final byte b3 = 0;
                cn.g3(new Runnable() { // from class: qz2
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        j03 j03Var2 = j03Var;
                        switch (b32) {
                            case 0:
                                if (tL_error2 == null) {
                                    j03Var2.L = ((TLRPC.TL_accountDaysTTL) tLObject2).days;
                                    j03Var2.K = (byte) 2;
                                } else {
                                    j03Var2.K = (byte) 0;
                                }
                                j03Var2.getNotificationCenter().k(50, new Object[0]);
                                break;
                            default:
                                if (tL_error2 == null) {
                                    j03Var2.b0 = (TLRPC.GlobalPrivacySettings) tLObject2;
                                    j03Var2.J = (byte) 2;
                                } else {
                                    j03Var2.J = (byte) 0;
                                }
                                j03Var2.getNotificationCenter().k(50, new Object[0]);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
