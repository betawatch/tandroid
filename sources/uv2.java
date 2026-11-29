// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class uv2 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rw2 b;

    public /* synthetic */ uv2(rw2 rw2Var, byte b) {
        this.a = b;
        this.b = rw2Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 1;
        final rw2 rw2Var = this.b;
        switch (b) {
            case 0:
                hm.c3(new Runnable() { // from class: xv2
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        rw2 rw2Var2 = rw2Var;
                        switch (b3) {
                            case 0:
                                if (tL_error2 == null) {
                                    rw2Var2.I = ((TLRPC.TL_accountDaysTTL) tLObject2).days;
                                    rw2Var2.H = (byte) 2;
                                } else {
                                    rw2Var2.H = (byte) 0;
                                }
                                rw2Var2.getNotificationCenter().k(48, new Object[0]);
                                break;
                            default:
                                if (tL_error2 == null) {
                                    rw2Var2.Y = (TLRPC.GlobalPrivacySettings) tLObject2;
                                    rw2Var2.G = (byte) 2;
                                } else {
                                    rw2Var2.G = (byte) 0;
                                }
                                rw2Var2.getNotificationCenter().k(48, new Object[0]);
                                break;
                        }
                    }
                });
                break;
            case 1:
                if (tLObject != null) {
                    TLRPC.TL_help_inviteText tL_help_inviteText = (TLRPC.TL_help_inviteText) tLObject;
                    if (tL_help_inviteText.message.length() != 0) {
                        hm.c3(new bg2(rw2Var, tL_help_inviteText, b2));
                        break;
                    }
                }
                break;
            default:
                final byte b3 = 0;
                hm.c3(new Runnable() { // from class: xv2
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        rw2 rw2Var2 = rw2Var;
                        switch (b32) {
                            case 0:
                                if (tL_error2 == null) {
                                    rw2Var2.I = ((TLRPC.TL_accountDaysTTL) tLObject2).days;
                                    rw2Var2.H = (byte) 2;
                                } else {
                                    rw2Var2.H = (byte) 0;
                                }
                                rw2Var2.getNotificationCenter().k(48, new Object[0]);
                                break;
                            default:
                                if (tL_error2 == null) {
                                    rw2Var2.Y = (TLRPC.GlobalPrivacySettings) tLObject2;
                                    rw2Var2.G = (byte) 2;
                                } else {
                                    rw2Var2.G = (byte) 0;
                                }
                                rw2Var2.getNotificationCenter().k(48, new Object[0]);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
