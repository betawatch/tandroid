// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class dx2 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yx2 b;

    public /* synthetic */ dx2(yx2 yx2Var, byte b) {
        this.a = b;
        this.b = yx2Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 1;
        final yx2 yx2Var = this.b;
        switch (b) {
            case 0:
                bm.g3(new Runnable() { // from class: gx2
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        yx2 yx2Var2 = yx2Var;
                        switch (b3) {
                            case 0:
                                if (tL_error2 == null) {
                                    yx2Var2.I = ((TLRPC.TL_accountDaysTTL) tLObject2).days;
                                    yx2Var2.H = (byte) 2;
                                } else {
                                    yx2Var2.H = (byte) 0;
                                }
                                yx2Var2.getNotificationCenter().k(50, new Object[0]);
                                break;
                            default:
                                if (tL_error2 == null) {
                                    yx2Var2.Y = (TLRPC.GlobalPrivacySettings) tLObject2;
                                    yx2Var2.G = (byte) 2;
                                } else {
                                    yx2Var2.G = (byte) 0;
                                }
                                yx2Var2.getNotificationCenter().k(50, new Object[0]);
                                break;
                        }
                    }
                });
                break;
            case 1:
                if (tLObject != null) {
                    TLRPC.TL_help_inviteText tL_help_inviteText = (TLRPC.TL_help_inviteText) tLObject;
                    if (tL_help_inviteText.message.length() != 0) {
                        bm.g3(new ch2(yx2Var, tL_help_inviteText, b2));
                        break;
                    }
                }
                break;
            default:
                final byte b3 = 0;
                bm.g3(new Runnable() { // from class: gx2
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        yx2 yx2Var2 = yx2Var;
                        switch (b32) {
                            case 0:
                                if (tL_error2 == null) {
                                    yx2Var2.I = ((TLRPC.TL_accountDaysTTL) tLObject2).days;
                                    yx2Var2.H = (byte) 2;
                                } else {
                                    yx2Var2.H = (byte) 0;
                                }
                                yx2Var2.getNotificationCenter().k(50, new Object[0]);
                                break;
                            default:
                                if (tL_error2 == null) {
                                    yx2Var2.Y = (TLRPC.GlobalPrivacySettings) tLObject2;
                                    yx2Var2.G = (byte) 2;
                                } else {
                                    yx2Var2.G = (byte) 0;
                                }
                                yx2Var2.getNotificationCenter().k(50, new Object[0]);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
