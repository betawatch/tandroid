// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class tw2 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ px2 b;

    public /* synthetic */ tw2(px2 px2Var, byte b) {
        this.a = b;
        this.b = px2Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 1;
        final px2 px2Var = this.b;
        switch (b) {
            case 0:
                am.f3(new Runnable() { // from class: ww2
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        px2 px2Var2 = px2Var;
                        switch (b3) {
                            case 0:
                                if (tL_error2 == null) {
                                    px2Var2.I = ((TLRPC.TL_accountDaysTTL) tLObject2).days;
                                    px2Var2.H = (byte) 2;
                                } else {
                                    px2Var2.H = (byte) 0;
                                }
                                px2Var2.getNotificationCenter().k(50, new Object[0]);
                                break;
                            default:
                                if (tL_error2 == null) {
                                    px2Var2.Y = (TLRPC.GlobalPrivacySettings) tLObject2;
                                    px2Var2.G = (byte) 2;
                                } else {
                                    px2Var2.G = (byte) 0;
                                }
                                px2Var2.getNotificationCenter().k(50, new Object[0]);
                                break;
                        }
                    }
                });
                break;
            case 1:
                if (tLObject != null) {
                    TLRPC.TL_help_inviteText tL_help_inviteText = (TLRPC.TL_help_inviteText) tLObject;
                    if (tL_help_inviteText.message.length() != 0) {
                        am.f3(new tg2(px2Var, tL_help_inviteText, b2));
                        break;
                    }
                }
                break;
            default:
                final byte b3 = 0;
                am.f3(new Runnable() { // from class: ww2
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        px2 px2Var2 = px2Var;
                        switch (b32) {
                            case 0:
                                if (tL_error2 == null) {
                                    px2Var2.I = ((TLRPC.TL_accountDaysTTL) tLObject2).days;
                                    px2Var2.H = (byte) 2;
                                } else {
                                    px2Var2.H = (byte) 0;
                                }
                                px2Var2.getNotificationCenter().k(50, new Object[0]);
                                break;
                            default:
                                if (tL_error2 == null) {
                                    px2Var2.Y = (TLRPC.GlobalPrivacySettings) tLObject2;
                                    px2Var2.G = (byte) 2;
                                } else {
                                    px2Var2.G = (byte) 0;
                                }
                                px2Var2.getNotificationCenter().k(50, new Object[0]);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
