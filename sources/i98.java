// default package

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i98 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l98 b;

    public /* synthetic */ i98(l98 l98Var, byte b) {
        this.a = b;
        this.b = l98Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 1;
        final l98 l98Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new Runnable() { // from class: k98
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        int i2;
                        switch (b2) {
                            case 0:
                                l98 l98Var2 = l98Var;
                                TLRPC.TL_error tL_error2 = tL_error;
                                byte b3 = 3;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    wkd wkdVar = new wkd();
                                    i = ((e) l98Var2.e).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(wkdVar, new i98(l98Var2, b3), 8);
                                    break;
                                } else {
                                    Utilities.e.b(new o28(l98Var2, l98Var2.b, l98Var2.d, b3));
                                    break;
                                }
                                break;
                            default:
                                l98 l98Var3 = l98Var;
                                TLRPC.TL_error tL_error3 = tL_error;
                                u98 u98Var = l98Var3.e;
                                if (tL_error3 != null && "SRP_ID_INVALID".equals(tL_error3.text)) {
                                    wkd wkdVar2 = new wkd();
                                    i2 = ((e) u98Var).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(wkdVar2, new i98(l98Var3, (byte) 4), 8);
                                    break;
                                } else {
                                    if (u98Var.H == null) {
                                        u98Var.H = new x2d();
                                    }
                                    l98Var3.a();
                                    break;
                                }
                        }
                    }
                });
                break;
            case 1:
                nm.h3(new j98(l98Var, tLObject, tL_error));
                break;
            case 2:
                final byte b3 = 0;
                nm.h3(new Runnable() { // from class: k98
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        int i2;
                        switch (b3) {
                            case 0:
                                l98 l98Var2 = l98Var;
                                TLRPC.TL_error tL_error2 = tL_error;
                                byte b32 = 3;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    wkd wkdVar = new wkd();
                                    i = ((e) l98Var2.e).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(wkdVar, new i98(l98Var2, b32), 8);
                                    break;
                                } else {
                                    Utilities.e.b(new o28(l98Var2, l98Var2.b, l98Var2.d, b32));
                                    break;
                                }
                                break;
                            default:
                                l98 l98Var3 = l98Var;
                                TLRPC.TL_error tL_error3 = tL_error;
                                u98 u98Var = l98Var3.e;
                                if (tL_error3 != null && "SRP_ID_INVALID".equals(tL_error3.text)) {
                                    wkd wkdVar2 = new wkd();
                                    i2 = ((e) u98Var).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(wkdVar2, new i98(l98Var3, (byte) 4), 8);
                                    break;
                                } else {
                                    if (u98Var.H == null) {
                                        u98Var.H = new x2d();
                                    }
                                    l98Var3.a();
                                    break;
                                }
                        }
                    }
                });
                break;
            case 3:
                nm.h3(new j98(l98Var, tL_error, tLObject, b2));
                break;
            default:
                nm.h3(new j98(l98Var, tL_error, tLObject, (byte) 2));
                break;
        }
    }
}
