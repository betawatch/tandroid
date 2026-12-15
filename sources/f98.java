// default package

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f98 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i98 b;

    public /* synthetic */ f98(i98 i98Var, byte b) {
        this.a = b;
        this.b = i98Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 1;
        final i98 i98Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new Runnable() { // from class: h98
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        int i2;
                        switch (b2) {
                            case 0:
                                i98 i98Var2 = i98Var;
                                TLRPC.TL_error tL_error2 = tL_error;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) i98Var2.e).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new f98(i98Var2, (byte) 3), 8);
                                    break;
                                } else {
                                    Utilities.e.b(new gj7(i98Var2, i98Var2.b, i98Var2.d, (byte) 28));
                                    break;
                                }
                                break;
                            default:
                                i98 i98Var3 = i98Var;
                                TLRPC.TL_error tL_error3 = tL_error;
                                s98 s98Var = i98Var3.e;
                                if (tL_error3 != null && "SRP_ID_INVALID".equals(tL_error3.text)) {
                                    TL_account.getPassword getpassword2 = new TL_account.getPassword();
                                    i2 = ((e) s98Var).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(getpassword2, new f98(i98Var3, (byte) 4), 8);
                                    break;
                                } else {
                                    if (s98Var.E == null) {
                                        s98Var.E = new TL_account.authorizationForm();
                                    }
                                    i98Var3.a();
                                    break;
                                }
                        }
                    }
                });
                break;
            case 1:
                bm.f3(new g98(i98Var, tLObject, tL_error));
                break;
            case 2:
                final byte b3 = 0;
                bm.f3(new Runnable() { // from class: h98
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        int i2;
                        switch (b3) {
                            case 0:
                                i98 i98Var2 = i98Var;
                                TLRPC.TL_error tL_error2 = tL_error;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) i98Var2.e).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new f98(i98Var2, (byte) 3), 8);
                                    break;
                                } else {
                                    Utilities.e.b(new gj7(i98Var2, i98Var2.b, i98Var2.d, (byte) 28));
                                    break;
                                }
                                break;
                            default:
                                i98 i98Var3 = i98Var;
                                TLRPC.TL_error tL_error3 = tL_error;
                                s98 s98Var = i98Var3.e;
                                if (tL_error3 != null && "SRP_ID_INVALID".equals(tL_error3.text)) {
                                    TL_account.getPassword getpassword2 = new TL_account.getPassword();
                                    i2 = ((e) s98Var).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(getpassword2, new f98(i98Var3, (byte) 4), 8);
                                    break;
                                } else {
                                    if (s98Var.E == null) {
                                        s98Var.E = new TL_account.authorizationForm();
                                    }
                                    i98Var3.a();
                                    break;
                                }
                        }
                    }
                });
                break;
            case 3:
                bm.f3(new g98(i98Var, tL_error, tLObject, (byte) 1));
                break;
            default:
                bm.f3(new g98(i98Var, tL_error, tLObject, (byte) 2));
                break;
        }
    }
}
