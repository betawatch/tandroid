// default package

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_account_getPassword;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class jg8 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mg8 b;

    public /* synthetic */ jg8(mg8 mg8Var, byte b) {
        this.a = b;
        this.b = mg8Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 1;
        final mg8 mg8Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new Runnable() { // from class: lg8
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        int i2;
                        switch (b2) {
                            case 0:
                                mg8 mg8Var2 = mg8Var;
                                TLRPC.TL_error tL_error2 = tL_error;
                                byte b3 = 3;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TLMethod_account_getPassword tLMethod_account_getPassword = new TLMethod_account_getPassword();
                                    i = ((e) mg8Var2.e).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(tLMethod_account_getPassword, new jg8(mg8Var2, b3), 8);
                                    break;
                                } else {
                                    Utilities.e.b(new m98(mg8Var2, mg8Var2.b, mg8Var2.d, b3));
                                    break;
                                }
                                break;
                            default:
                                mg8 mg8Var3 = mg8Var;
                                TLRPC.TL_error tL_error3 = tL_error;
                                wg8 wg8Var = mg8Var3.e;
                                if (tL_error3 != null && "SRP_ID_INVALID".equals(tL_error3.text)) {
                                    TLMethod_account_getPassword tLMethod_account_getPassword2 = new TLMethod_account_getPassword();
                                    i2 = ((e) wg8Var).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(tLMethod_account_getPassword2, new jg8(mg8Var3, (byte) 4), 8);
                                    break;
                                } else {
                                    if (wg8Var.H == null) {
                                        wg8Var.H = new TL_account.authorizationForm();
                                    }
                                    mg8Var3.a();
                                    break;
                                }
                        }
                    }
                });
                break;
            case 1:
                cn.g3(new kg8(mg8Var, tLObject, tL_error));
                break;
            case 2:
                final byte b3 = 0;
                cn.g3(new Runnable() { // from class: lg8
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        int i2;
                        switch (b3) {
                            case 0:
                                mg8 mg8Var2 = mg8Var;
                                TLRPC.TL_error tL_error2 = tL_error;
                                byte b32 = 3;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TLMethod_account_getPassword tLMethod_account_getPassword = new TLMethod_account_getPassword();
                                    i = ((e) mg8Var2.e).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(tLMethod_account_getPassword, new jg8(mg8Var2, b32), 8);
                                    break;
                                } else {
                                    Utilities.e.b(new m98(mg8Var2, mg8Var2.b, mg8Var2.d, b32));
                                    break;
                                }
                                break;
                            default:
                                mg8 mg8Var3 = mg8Var;
                                TLRPC.TL_error tL_error3 = tL_error;
                                wg8 wg8Var = mg8Var3.e;
                                if (tL_error3 != null && "SRP_ID_INVALID".equals(tL_error3.text)) {
                                    TLMethod_account_getPassword tLMethod_account_getPassword2 = new TLMethod_account_getPassword();
                                    i2 = ((e) wg8Var).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(tLMethod_account_getPassword2, new jg8(mg8Var3, (byte) 4), 8);
                                    break;
                                } else {
                                    if (wg8Var.H == null) {
                                        wg8Var.H = new TL_account.authorizationForm();
                                    }
                                    mg8Var3.a();
                                    break;
                                }
                        }
                    }
                });
                break;
            case 3:
                cn.g3(new kg8(mg8Var, tL_error, tLObject, b2));
                break;
            default:
                cn.g3(new kg8(mg8Var, tL_error, tLObject, (byte) 2));
                break;
        }
    }
}
