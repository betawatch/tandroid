// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final /* synthetic */ class sv2 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pw2 b;

    public /* synthetic */ sv2(pw2 pw2Var, byte b) {
        this.a = b;
        this.b = pw2Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 1;
        final pw2 pw2Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new Runnable() { // from class: vv2
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        pw2 pw2Var2 = pw2Var;
                        switch (b3) {
                            case 0:
                                if (tL_error2 == null) {
                                    pw2Var2.I = ((TLRPC.TL_accountDaysTTL) tLObject2).days;
                                    pw2Var2.H = (byte) 2;
                                } else {
                                    pw2Var2.H = (byte) 0;
                                }
                                pw2Var2.getNotificationCenter().k(48, new Object[0]);
                                break;
                            default:
                                if (tL_error2 == null) {
                                    pw2Var2.Y = (TLRPC.GlobalPrivacySettings) tLObject2;
                                    pw2Var2.G = (byte) 2;
                                } else {
                                    pw2Var2.G = (byte) 0;
                                }
                                pw2Var2.getNotificationCenter().k(48, new Object[0]);
                                break;
                        }
                    }
                });
                break;
            case 1:
                if (tLObject != null) {
                    TLRPC.TL_help_inviteText tL_help_inviteText = (TLRPC.TL_help_inviteText) tLObject;
                    if (tL_help_inviteText.message.length() != 0) {
                        gl.d3(new yf2(pw2Var, tL_help_inviteText, b2));
                        break;
                    }
                }
                break;
            default:
                final byte b3 = 0;
                gl.d3(new Runnable() { // from class: vv2
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        pw2 pw2Var2 = pw2Var;
                        switch (b32) {
                            case 0:
                                if (tL_error2 == null) {
                                    pw2Var2.I = ((TLRPC.TL_accountDaysTTL) tLObject2).days;
                                    pw2Var2.H = (byte) 2;
                                } else {
                                    pw2Var2.H = (byte) 0;
                                }
                                pw2Var2.getNotificationCenter().k(48, new Object[0]);
                                break;
                            default:
                                if (tL_error2 == null) {
                                    pw2Var2.Y = (TLRPC.GlobalPrivacySettings) tLObject2;
                                    pw2Var2.G = (byte) 2;
                                } else {
                                    pw2Var2.G = (byte) 0;
                                }
                                pw2Var2.getNotificationCenter().k(48, new Object[0]);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
