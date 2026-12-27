// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class fz2 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b03 b;

    public /* synthetic */ fz2(b03 b03Var, byte b) {
        this.a = b;
        this.b = b03Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 1;
        final b03 b03Var = this.b;
        switch (b) {
            case 0:
                an.h3(new Runnable() { // from class: iz2
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        b03 b03Var2 = b03Var;
                        switch (b3) {
                            case 0:
                                if (tL_error2 == null) {
                                    b03Var2.L = ((i1c) tLObject2).days;
                                    b03Var2.K = (byte) 2;
                                } else {
                                    b03Var2.K = (byte) 0;
                                }
                                b03Var2.getNotificationCenter().k(50, new Object[0]);
                                break;
                            default:
                                if (tL_error2 == null) {
                                    b03Var2.b0 = (TLRPC.GlobalPrivacySettings) tLObject2;
                                    b03Var2.J = (byte) 2;
                                } else {
                                    b03Var2.J = (byte) 0;
                                }
                                b03Var2.getNotificationCenter().k(50, new Object[0]);
                                break;
                        }
                    }
                });
                break;
            case 1:
                if (tLObject != null) {
                    ekc ekcVar = (ekc) tLObject;
                    if (ekcVar.message.length() != 0) {
                        an.h3(new aj2(b03Var, ekcVar, b2));
                        break;
                    }
                }
                break;
            default:
                final byte b3 = 0;
                an.h3(new Runnable() { // from class: iz2
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        b03 b03Var2 = b03Var;
                        switch (b32) {
                            case 0:
                                if (tL_error2 == null) {
                                    b03Var2.L = ((i1c) tLObject2).days;
                                    b03Var2.K = (byte) 2;
                                } else {
                                    b03Var2.K = (byte) 0;
                                }
                                b03Var2.getNotificationCenter().k(50, new Object[0]);
                                break;
                            default:
                                if (tL_error2 == null) {
                                    b03Var2.b0 = (TLRPC.GlobalPrivacySettings) tLObject2;
                                    b03Var2.J = (byte) 2;
                                } else {
                                    b03Var2.J = (byte) 0;
                                }
                                b03Var2.getNotificationCenter().k(50, new Object[0]);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
