// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class ez2 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a03 b;

    public /* synthetic */ ez2(a03 a03Var, byte b) {
        this.a = b;
        this.b = a03Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 1;
        final a03 a03Var = this.b;
        switch (b) {
            case 0:
                an.h3(new Runnable() { // from class: hz2
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        a03 a03Var2 = a03Var;
                        switch (b3) {
                            case 0:
                                if (tL_error2 == null) {
                                    a03Var2.L = ((b0c) tLObject2).days;
                                    a03Var2.K = (byte) 2;
                                } else {
                                    a03Var2.K = (byte) 0;
                                }
                                a03Var2.getNotificationCenter().k(50, new Object[0]);
                                break;
                            default:
                                if (tL_error2 == null) {
                                    a03Var2.b0 = (TLRPC.GlobalPrivacySettings) tLObject2;
                                    a03Var2.J = (byte) 2;
                                } else {
                                    a03Var2.J = (byte) 0;
                                }
                                a03Var2.getNotificationCenter().k(50, new Object[0]);
                                break;
                        }
                    }
                });
                break;
            case 1:
                if (tLObject != null) {
                    wic wicVar = (wic) tLObject;
                    if (wicVar.message.length() != 0) {
                        an.h3(new zi2(a03Var, wicVar, b2));
                        break;
                    }
                }
                break;
            default:
                final byte b3 = 0;
                an.h3(new Runnable() { // from class: hz2
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        a03 a03Var2 = a03Var;
                        switch (b32) {
                            case 0:
                                if (tL_error2 == null) {
                                    a03Var2.L = ((b0c) tLObject2).days;
                                    a03Var2.K = (byte) 2;
                                } else {
                                    a03Var2.K = (byte) 0;
                                }
                                a03Var2.getNotificationCenter().k(50, new Object[0]);
                                break;
                            default:
                                if (tL_error2 == null) {
                                    a03Var2.b0 = (TLRPC.GlobalPrivacySettings) tLObject2;
                                    a03Var2.J = (byte) 2;
                                } else {
                                    a03Var2.J = (byte) 0;
                                }
                                a03Var2.getNotificationCenter().k(50, new Object[0]);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
