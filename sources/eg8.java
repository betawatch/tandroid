// default package

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eg8 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hg8 b;

    public /* synthetic */ eg8(hg8 hg8Var, byte b) {
        this.a = b;
        this.b = hg8Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 1;
        final hg8 hg8Var = this.b;
        switch (b) {
            case 0:
                an.h3(new Runnable() { // from class: gg8
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        int i2;
                        switch (b2) {
                            case 0:
                                hg8 hg8Var2 = hg8Var;
                                TLRPC.TL_error tL_error2 = tL_error;
                                byte b3 = 3;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    hrc hrcVar = new hrc();
                                    i = ((e) hg8Var2.e).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(hrcVar, new eg8(hg8Var2, b3), 8);
                                    break;
                                } else {
                                    Utilities.e.b(new h98(hg8Var2, hg8Var2.b, hg8Var2.d, b3));
                                    break;
                                }
                                break;
                            default:
                                hg8 hg8Var3 = hg8Var;
                                TLRPC.TL_error tL_error3 = tL_error;
                                rg8 rg8Var = hg8Var3.e;
                                if (tL_error3 != null && "SRP_ID_INVALID".equals(tL_error3.text)) {
                                    hrc hrcVar2 = new hrc();
                                    i2 = ((e) rg8Var).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(hrcVar2, new eg8(hg8Var3, (byte) 4), 8);
                                    break;
                                } else {
                                    if (rg8Var.H == null) {
                                        rg8Var.H = new TL_account.authorizationForm();
                                    }
                                    hg8Var3.a();
                                    break;
                                }
                        }
                    }
                });
                break;
            case 1:
                an.h3(new fg8(hg8Var, tLObject, tL_error));
                break;
            case 2:
                final byte b3 = 0;
                an.h3(new Runnable() { // from class: gg8
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        int i2;
                        switch (b3) {
                            case 0:
                                hg8 hg8Var2 = hg8Var;
                                TLRPC.TL_error tL_error2 = tL_error;
                                byte b32 = 3;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    hrc hrcVar = new hrc();
                                    i = ((e) hg8Var2.e).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(hrcVar, new eg8(hg8Var2, b32), 8);
                                    break;
                                } else {
                                    Utilities.e.b(new h98(hg8Var2, hg8Var2.b, hg8Var2.d, b32));
                                    break;
                                }
                                break;
                            default:
                                hg8 hg8Var3 = hg8Var;
                                TLRPC.TL_error tL_error3 = tL_error;
                                rg8 rg8Var = hg8Var3.e;
                                if (tL_error3 != null && "SRP_ID_INVALID".equals(tL_error3.text)) {
                                    hrc hrcVar2 = new hrc();
                                    i2 = ((e) rg8Var).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(hrcVar2, new eg8(hg8Var3, (byte) 4), 8);
                                    break;
                                } else {
                                    if (rg8Var.H == null) {
                                        rg8Var.H = new TL_account.authorizationForm();
                                    }
                                    hg8Var3.a();
                                    break;
                                }
                        }
                    }
                });
                break;
            case 3:
                an.h3(new fg8(hg8Var, tL_error, tLObject, b2));
                break;
            default:
                an.h3(new fg8(hg8Var, tL_error, tLObject, (byte) 2));
                break;
        }
    }
}
