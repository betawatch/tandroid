// default package

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m58 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p58 b;

    public /* synthetic */ m58(p58 p58Var, byte b) {
        this.a = b;
        this.b = p58Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 1;
        final p58 p58Var = this.b;
        switch (b) {
            case 0:
                ol.d3(new Runnable() { // from class: o58
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        int i2;
                        switch (b2) {
                            case 0:
                                p58 p58Var2 = p58Var;
                                TLRPC.TL_error tL_error2 = tL_error;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) p58Var2.e).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new m58(p58Var2, (byte) 3), 8);
                                    break;
                                } else {
                                    Utilities.e.c(new th7(p58Var2, p58Var2.b, p58Var2.d, (byte) 24));
                                    break;
                                }
                                break;
                            default:
                                p58 p58Var3 = p58Var;
                                TLRPC.TL_error tL_error3 = tL_error;
                                a68 a68Var = p58Var3.e;
                                if (tL_error3 != null && "SRP_ID_INVALID".equals(tL_error3.text)) {
                                    TL_account.getPassword getpassword2 = new TL_account.getPassword();
                                    i2 = ((e) a68Var).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(getpassword2, new m58(p58Var3, (byte) 4), 8);
                                    break;
                                } else {
                                    if (a68Var.E == null) {
                                        a68Var.E = new TL_account.authorizationForm();
                                    }
                                    p58Var3.a();
                                    break;
                                }
                        }
                    }
                });
                break;
            case 1:
                ol.d3(new n58(p58Var, tLObject, tL_error));
                break;
            case 2:
                final byte b3 = 0;
                ol.d3(new Runnable() { // from class: o58
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        int i2;
                        switch (b3) {
                            case 0:
                                p58 p58Var2 = p58Var;
                                TLRPC.TL_error tL_error2 = tL_error;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) p58Var2.e).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new m58(p58Var2, (byte) 3), 8);
                                    break;
                                } else {
                                    Utilities.e.c(new th7(p58Var2, p58Var2.b, p58Var2.d, (byte) 24));
                                    break;
                                }
                                break;
                            default:
                                p58 p58Var3 = p58Var;
                                TLRPC.TL_error tL_error3 = tL_error;
                                a68 a68Var = p58Var3.e;
                                if (tL_error3 != null && "SRP_ID_INVALID".equals(tL_error3.text)) {
                                    TL_account.getPassword getpassword2 = new TL_account.getPassword();
                                    i2 = ((e) a68Var).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(getpassword2, new m58(p58Var3, (byte) 4), 8);
                                    break;
                                } else {
                                    if (a68Var.E == null) {
                                        a68Var.E = new TL_account.authorizationForm();
                                    }
                                    p58Var3.a();
                                    break;
                                }
                        }
                    }
                });
                break;
            case 3:
                ol.d3(new n58(p58Var, tL_error, tLObject, b2));
                break;
            default:
                ol.d3(new n58(p58Var, tL_error, tLObject, (byte) 2));
                break;
        }
    }
}
