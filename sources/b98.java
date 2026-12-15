// default package

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b98 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e98 b;

    public /* synthetic */ b98(e98 e98Var, byte b) {
        this.a = b;
        this.b = e98Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 1;
        final e98 e98Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new Runnable() { // from class: d98
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        int i2;
                        switch (b2) {
                            case 0:
                                e98 e98Var2 = e98Var;
                                TLRPC.TL_error tL_error2 = tL_error;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) e98Var2.e).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new b98(e98Var2, (byte) 3), 8);
                                    break;
                                } else {
                                    Utilities.e.b(new cj7(e98Var2, e98Var2.b, e98Var2.d, (byte) 28));
                                    break;
                                }
                                break;
                            default:
                                e98 e98Var3 = e98Var;
                                TLRPC.TL_error tL_error3 = tL_error;
                                o98 o98Var = e98Var3.e;
                                if (tL_error3 != null && "SRP_ID_INVALID".equals(tL_error3.text)) {
                                    TL_account.getPassword getpassword2 = new TL_account.getPassword();
                                    i2 = ((e) o98Var).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(getpassword2, new b98(e98Var3, (byte) 4), 8);
                                    break;
                                } else {
                                    if (o98Var.E == null) {
                                        o98Var.E = new TL_account.authorizationForm();
                                    }
                                    e98Var3.a();
                                    break;
                                }
                        }
                    }
                });
                break;
            case 1:
                bm.f3(new c98(e98Var, tLObject, tL_error));
                break;
            case 2:
                final byte b3 = 0;
                bm.f3(new Runnable() { // from class: d98
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        int i2;
                        switch (b3) {
                            case 0:
                                e98 e98Var2 = e98Var;
                                TLRPC.TL_error tL_error2 = tL_error;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) e98Var2.e).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new b98(e98Var2, (byte) 3), 8);
                                    break;
                                } else {
                                    Utilities.e.b(new cj7(e98Var2, e98Var2.b, e98Var2.d, (byte) 28));
                                    break;
                                }
                                break;
                            default:
                                e98 e98Var3 = e98Var;
                                TLRPC.TL_error tL_error3 = tL_error;
                                o98 o98Var = e98Var3.e;
                                if (tL_error3 != null && "SRP_ID_INVALID".equals(tL_error3.text)) {
                                    TL_account.getPassword getpassword2 = new TL_account.getPassword();
                                    i2 = ((e) o98Var).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(getpassword2, new b98(e98Var3, (byte) 4), 8);
                                    break;
                                } else {
                                    if (o98Var.E == null) {
                                        o98Var.E = new TL_account.authorizationForm();
                                    }
                                    e98Var3.a();
                                    break;
                                }
                        }
                    }
                });
                break;
            case 3:
                bm.f3(new c98(e98Var, tL_error, tLObject, (byte) 1));
                break;
            default:
                bm.f3(new c98(e98Var, tL_error, tLObject, (byte) 2));
                break;
        }
    }
}
