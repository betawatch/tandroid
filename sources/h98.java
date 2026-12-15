// default package

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h98 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k98 b;

    public /* synthetic */ h98(k98 k98Var, byte b) {
        this.a = b;
        this.b = k98Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 1;
        final k98 k98Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new Runnable() { // from class: j98
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        int i2;
                        switch (b2) {
                            case 0:
                                k98 k98Var2 = k98Var;
                                TLRPC.TL_error tL_error2 = tL_error;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) k98Var2.e).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new h98(k98Var2, (byte) 3), 8);
                                    break;
                                } else {
                                    Utilities.e.b(new ij7(k98Var2, k98Var2.b, k98Var2.d, (byte) 28));
                                    break;
                                }
                                break;
                            default:
                                k98 k98Var3 = k98Var;
                                TLRPC.TL_error tL_error3 = tL_error;
                                u98 u98Var = k98Var3.e;
                                if (tL_error3 != null && "SRP_ID_INVALID".equals(tL_error3.text)) {
                                    TL_account.getPassword getpassword2 = new TL_account.getPassword();
                                    i2 = ((e) u98Var).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(getpassword2, new h98(k98Var3, (byte) 4), 8);
                                    break;
                                } else {
                                    if (u98Var.E == null) {
                                        u98Var.E = new TL_account.authorizationForm();
                                    }
                                    k98Var3.a();
                                    break;
                                }
                        }
                    }
                });
                break;
            case 1:
                bm.f3(new i98(k98Var, tLObject, tL_error));
                break;
            case 2:
                final byte b3 = 0;
                bm.f3(new Runnable() { // from class: j98
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        int i2;
                        switch (b3) {
                            case 0:
                                k98 k98Var2 = k98Var;
                                TLRPC.TL_error tL_error2 = tL_error;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) k98Var2.e).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new h98(k98Var2, (byte) 3), 8);
                                    break;
                                } else {
                                    Utilities.e.b(new ij7(k98Var2, k98Var2.b, k98Var2.d, (byte) 28));
                                    break;
                                }
                                break;
                            default:
                                k98 k98Var3 = k98Var;
                                TLRPC.TL_error tL_error3 = tL_error;
                                u98 u98Var = k98Var3.e;
                                if (tL_error3 != null && "SRP_ID_INVALID".equals(tL_error3.text)) {
                                    TL_account.getPassword getpassword2 = new TL_account.getPassword();
                                    i2 = ((e) u98Var).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(getpassword2, new h98(k98Var3, (byte) 4), 8);
                                    break;
                                } else {
                                    if (u98Var.E == null) {
                                        u98Var.E = new TL_account.authorizationForm();
                                    }
                                    k98Var3.a();
                                    break;
                                }
                        }
                    }
                });
                break;
            case 3:
                bm.f3(new i98(k98Var, tL_error, tLObject, (byte) 1));
                break;
            default:
                bm.f3(new i98(k98Var, tL_error, tLObject, (byte) 2));
                break;
        }
    }
}
