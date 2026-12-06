// default package

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class e78 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h78 b;

    public /* synthetic */ e78(h78 h78Var, byte b) {
        this.a = b;
        this.b = h78Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 1;
        final h78 h78Var = this.b;
        switch (b) {
            case 0:
                ul.e3(new Runnable() { // from class: g78
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        int i2;
                        switch (b2) {
                            case 0:
                                h78 h78Var2 = h78Var;
                                TLRPC.TL_error tL_error2 = tL_error;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) h78Var2.e).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new e78(h78Var2, (byte) 3), 8);
                                    break;
                                } else {
                                    Utilities.e.b(new ci7((Object) h78Var2, (Object) h78Var2.b, (Object) h78Var2.d, (byte) 25));
                                    break;
                                }
                                break;
                            default:
                                h78 h78Var3 = h78Var;
                                TLRPC.TL_error tL_error3 = tL_error;
                                r78 r78Var = h78Var3.e;
                                if (tL_error3 != null && "SRP_ID_INVALID".equals(tL_error3.text)) {
                                    TL_account.getPassword getpassword2 = new TL_account.getPassword();
                                    i2 = ((e) r78Var).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(getpassword2, new e78(h78Var3, (byte) 4), 8);
                                    break;
                                } else {
                                    if (r78Var.E == null) {
                                        r78Var.E = new TL_account.authorizationForm();
                                    }
                                    h78Var3.a();
                                    break;
                                }
                        }
                    }
                });
                break;
            case 1:
                ul.e3(new f78(h78Var, tLObject, tL_error));
                break;
            case 2:
                final byte b3 = 0;
                ul.e3(new Runnable() { // from class: g78
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        int i2;
                        switch (b3) {
                            case 0:
                                h78 h78Var2 = h78Var;
                                TLRPC.TL_error tL_error2 = tL_error;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) h78Var2.e).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new e78(h78Var2, (byte) 3), 8);
                                    break;
                                } else {
                                    Utilities.e.b(new ci7((Object) h78Var2, (Object) h78Var2.b, (Object) h78Var2.d, (byte) 25));
                                    break;
                                }
                                break;
                            default:
                                h78 h78Var3 = h78Var;
                                TLRPC.TL_error tL_error3 = tL_error;
                                r78 r78Var = h78Var3.e;
                                if (tL_error3 != null && "SRP_ID_INVALID".equals(tL_error3.text)) {
                                    TL_account.getPassword getpassword2 = new TL_account.getPassword();
                                    i2 = ((e) r78Var).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(getpassword2, new e78(h78Var3, (byte) 4), 8);
                                    break;
                                } else {
                                    if (r78Var.E == null) {
                                        r78Var.E = new TL_account.authorizationForm();
                                    }
                                    h78Var3.a();
                                    break;
                                }
                        }
                    }
                });
                break;
            case 3:
                ul.e3(new f78(h78Var, tL_error, tLObject, b2));
                break;
            default:
                ul.e3(new f78(h78Var, tL_error, tLObject, (byte) 2));
                break;
        }
    }
}
