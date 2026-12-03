// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class mw2 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jx2 b;

    public /* synthetic */ mw2(jx2 jx2Var, byte b) {
        this.a = b;
        this.b = jx2Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 1;
        final jx2 jx2Var = this.b;
        switch (b) {
            case 0:
                pl.e3(new Runnable() { // from class: pw2
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        jx2 jx2Var2 = jx2Var;
                        switch (b3) {
                            case 0:
                                if (tL_error2 == null) {
                                    jx2Var2.I = ((TLRPC.TL_accountDaysTTL) tLObject2).days;
                                    jx2Var2.H = (byte) 2;
                                } else {
                                    jx2Var2.H = (byte) 0;
                                }
                                jx2Var2.getNotificationCenter().k(48, new Object[0]);
                                break;
                            default:
                                if (tL_error2 == null) {
                                    jx2Var2.Y = (TLRPC.GlobalPrivacySettings) tLObject2;
                                    jx2Var2.G = (byte) 2;
                                } else {
                                    jx2Var2.G = (byte) 0;
                                }
                                jx2Var2.getNotificationCenter().k(48, new Object[0]);
                                break;
                        }
                    }
                });
                break;
            case 1:
                if (tLObject != null) {
                    TLRPC.TL_help_inviteText tL_help_inviteText = (TLRPC.TL_help_inviteText) tLObject;
                    if (tL_help_inviteText.message.length() != 0) {
                        pl.e3(new mg2(jx2Var, tL_help_inviteText, b2));
                        break;
                    }
                }
                break;
            default:
                final byte b3 = 0;
                pl.e3(new Runnable() { // from class: pw2
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        jx2 jx2Var2 = jx2Var;
                        switch (b32) {
                            case 0:
                                if (tL_error2 == null) {
                                    jx2Var2.I = ((TLRPC.TL_accountDaysTTL) tLObject2).days;
                                    jx2Var2.H = (byte) 2;
                                } else {
                                    jx2Var2.H = (byte) 0;
                                }
                                jx2Var2.getNotificationCenter().k(48, new Object[0]);
                                break;
                            default:
                                if (tL_error2 == null) {
                                    jx2Var2.Y = (TLRPC.GlobalPrivacySettings) tLObject2;
                                    jx2Var2.G = (byte) 2;
                                } else {
                                    jx2Var2.G = (byte) 0;
                                }
                                jx2Var2.getNotificationCenter().k(48, new Object[0]);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
