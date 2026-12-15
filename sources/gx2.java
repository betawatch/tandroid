// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class gx2 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ by2 b;

    public /* synthetic */ gx2(by2 by2Var, byte b) {
        this.a = b;
        this.b = by2Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 1;
        final by2 by2Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new Runnable() { // from class: jx2
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        by2 by2Var2 = by2Var;
                        switch (b3) {
                            case 0:
                                if (tL_error2 == null) {
                                    by2Var2.I = ((TLRPC.TL_accountDaysTTL) tLObject2).days;
                                    by2Var2.H = (byte) 2;
                                } else {
                                    by2Var2.H = (byte) 0;
                                }
                                by2Var2.getNotificationCenter().k(50, new Object[0]);
                                break;
                            default:
                                if (tL_error2 == null) {
                                    by2Var2.Y = (TLRPC.GlobalPrivacySettings) tLObject2;
                                    by2Var2.G = (byte) 2;
                                } else {
                                    by2Var2.G = (byte) 0;
                                }
                                by2Var2.getNotificationCenter().k(50, new Object[0]);
                                break;
                        }
                    }
                });
                break;
            case 1:
                if (tLObject != null) {
                    TLRPC.TL_help_inviteText tL_help_inviteText = (TLRPC.TL_help_inviteText) tLObject;
                    if (tL_help_inviteText.message.length() != 0) {
                        bm.f3(new ch2(by2Var, tL_help_inviteText, b2));
                        break;
                    }
                }
                break;
            default:
                final byte b3 = 0;
                bm.f3(new Runnable() { // from class: jx2
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        by2 by2Var2 = by2Var;
                        switch (b32) {
                            case 0:
                                if (tL_error2 == null) {
                                    by2Var2.I = ((TLRPC.TL_accountDaysTTL) tLObject2).days;
                                    by2Var2.H = (byte) 2;
                                } else {
                                    by2Var2.H = (byte) 0;
                                }
                                by2Var2.getNotificationCenter().k(50, new Object[0]);
                                break;
                            default:
                                if (tL_error2 == null) {
                                    by2Var2.Y = (TLRPC.GlobalPrivacySettings) tLObject2;
                                    by2Var2.G = (byte) 2;
                                } else {
                                    by2Var2.G = (byte) 0;
                                }
                                by2Var2.getNotificationCenter().k(50, new Object[0]);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
