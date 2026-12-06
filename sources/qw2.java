// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class qw2 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nx2 b;

    public /* synthetic */ qw2(nx2 nx2Var, byte b) {
        this.a = b;
        this.b = nx2Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 1;
        final nx2 nx2Var = this.b;
        switch (b) {
            case 0:
                ul.e3(new Runnable() { // from class: tw2
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        nx2 nx2Var2 = nx2Var;
                        switch (b3) {
                            case 0:
                                if (tL_error2 == null) {
                                    nx2Var2.I = ((TLRPC.TL_accountDaysTTL) tLObject2).days;
                                    nx2Var2.H = (byte) 2;
                                } else {
                                    nx2Var2.H = (byte) 0;
                                }
                                nx2Var2.getNotificationCenter().k(50, new Object[0]);
                                break;
                            default:
                                if (tL_error2 == null) {
                                    nx2Var2.Y = (TLRPC.GlobalPrivacySettings) tLObject2;
                                    nx2Var2.G = (byte) 2;
                                } else {
                                    nx2Var2.G = (byte) 0;
                                }
                                nx2Var2.getNotificationCenter().k(50, new Object[0]);
                                break;
                        }
                    }
                });
                break;
            case 1:
                if (tLObject != null) {
                    TLRPC.TL_help_inviteText tL_help_inviteText = (TLRPC.TL_help_inviteText) tLObject;
                    if (tL_help_inviteText.message.length() != 0) {
                        ul.e3(new qg2(nx2Var, tL_help_inviteText, b2));
                        break;
                    }
                }
                break;
            default:
                final byte b3 = 0;
                ul.e3(new Runnable() { // from class: tw2
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        nx2 nx2Var2 = nx2Var;
                        switch (b32) {
                            case 0:
                                if (tL_error2 == null) {
                                    nx2Var2.I = ((TLRPC.TL_accountDaysTTL) tLObject2).days;
                                    nx2Var2.H = (byte) 2;
                                } else {
                                    nx2Var2.H = (byte) 0;
                                }
                                nx2Var2.getNotificationCenter().k(50, new Object[0]);
                                break;
                            default:
                                if (tL_error2 == null) {
                                    nx2Var2.Y = (TLRPC.GlobalPrivacySettings) tLObject2;
                                    nx2Var2.G = (byte) 2;
                                } else {
                                    nx2Var2.G = (byte) 0;
                                }
                                nx2Var2.getNotificationCenter().k(50, new Object[0]);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
