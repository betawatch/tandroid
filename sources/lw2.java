// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class lw2 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ix2 b;

    public /* synthetic */ lw2(ix2 ix2Var, byte b) {
        this.a = b;
        this.b = ix2Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 1;
        final ix2 ix2Var = this.b;
        switch (b) {
            case 0:
                ol.d3(new Runnable() { // from class: ow2
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        ix2 ix2Var2 = ix2Var;
                        switch (b3) {
                            case 0:
                                if (tL_error2 == null) {
                                    ix2Var2.I = ((TLRPC.TL_accountDaysTTL) tLObject2).days;
                                    ix2Var2.H = (byte) 2;
                                } else {
                                    ix2Var2.H = (byte) 0;
                                }
                                ix2Var2.getNotificationCenter().k(48, new Object[0]);
                                break;
                            default:
                                if (tL_error2 == null) {
                                    ix2Var2.Y = (TLRPC.GlobalPrivacySettings) tLObject2;
                                    ix2Var2.G = (byte) 2;
                                } else {
                                    ix2Var2.G = (byte) 0;
                                }
                                ix2Var2.getNotificationCenter().k(48, new Object[0]);
                                break;
                        }
                    }
                });
                break;
            case 1:
                if (tLObject != null) {
                    TLRPC.TL_help_inviteText tL_help_inviteText = (TLRPC.TL_help_inviteText) tLObject;
                    if (tL_help_inviteText.message.length() != 0) {
                        ol.d3(new lg2(ix2Var, tL_help_inviteText, b2));
                        break;
                    }
                }
                break;
            default:
                final byte b3 = 0;
                ol.d3(new Runnable() { // from class: ow2
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        ix2 ix2Var2 = ix2Var;
                        switch (b32) {
                            case 0:
                                if (tL_error2 == null) {
                                    ix2Var2.I = ((TLRPC.TL_accountDaysTTL) tLObject2).days;
                                    ix2Var2.H = (byte) 2;
                                } else {
                                    ix2Var2.H = (byte) 0;
                                }
                                ix2Var2.getNotificationCenter().k(48, new Object[0]);
                                break;
                            default:
                                if (tL_error2 == null) {
                                    ix2Var2.Y = (TLRPC.GlobalPrivacySettings) tLObject2;
                                    ix2Var2.G = (byte) 2;
                                } else {
                                    ix2Var2.G = (byte) 0;
                                }
                                ix2Var2.getNotificationCenter().k(48, new Object[0]);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
