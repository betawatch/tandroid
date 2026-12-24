// default package

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_account_getPassword;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jh8 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mh8 b;

    public /* synthetic */ jh8(mh8 mh8Var, byte b) {
        this.a = b;
        this.b = mh8Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 1;
        final mh8 mh8Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new Runnable() { // from class: lh8
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        int i2;
                        byte b3 = 4;
                        switch (b2) {
                            case 0:
                                mh8 mh8Var2 = mh8Var;
                                TLRPC.TL_error tL_error2 = tL_error;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TLMethod_account_getPassword tLMethod_account_getPassword = new TLMethod_account_getPassword();
                                    i = ((e) mh8Var2.e).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(tLMethod_account_getPassword, new jh8(mh8Var2, (byte) 3), 8);
                                    break;
                                } else {
                                    Utilities.e.b(new r98(mh8Var2, mh8Var2.b, mh8Var2.d, b3));
                                    break;
                                }
                                break;
                            default:
                                mh8 mh8Var3 = mh8Var;
                                TLRPC.TL_error tL_error3 = tL_error;
                                wh8 wh8Var = mh8Var3.e;
                                if (tL_error3 != null && "SRP_ID_INVALID".equals(tL_error3.text)) {
                                    TLMethod_account_getPassword tLMethod_account_getPassword2 = new TLMethod_account_getPassword();
                                    i2 = ((e) wh8Var).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(tLMethod_account_getPassword2, new jh8(mh8Var3, b3), 8);
                                    break;
                                } else {
                                    if (wh8Var.H == null) {
                                        wh8Var.H = new TL_account.authorizationForm();
                                    }
                                    mh8Var3.a();
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 1:
                cn.g3(new kh8(mh8Var, tLObject, tL_error));
                break;
            case 2:
                final byte b3 = 0;
                cn.g3(new Runnable() { // from class: lh8
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        int i2;
                        byte b32 = 4;
                        switch (b3) {
                            case 0:
                                mh8 mh8Var2 = mh8Var;
                                TLRPC.TL_error tL_error2 = tL_error;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TLMethod_account_getPassword tLMethod_account_getPassword = new TLMethod_account_getPassword();
                                    i = ((e) mh8Var2.e).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(tLMethod_account_getPassword, new jh8(mh8Var2, (byte) 3), 8);
                                    break;
                                } else {
                                    Utilities.e.b(new r98(mh8Var2, mh8Var2.b, mh8Var2.d, b32));
                                    break;
                                }
                                break;
                            default:
                                mh8 mh8Var3 = mh8Var;
                                TLRPC.TL_error tL_error3 = tL_error;
                                wh8 wh8Var = mh8Var3.e;
                                if (tL_error3 != null && "SRP_ID_INVALID".equals(tL_error3.text)) {
                                    TLMethod_account_getPassword tLMethod_account_getPassword2 = new TLMethod_account_getPassword();
                                    i2 = ((e) wh8Var).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(tLMethod_account_getPassword2, new jh8(mh8Var3, b32), 8);
                                    break;
                                } else {
                                    if (wh8Var.H == null) {
                                        wh8Var.H = new TL_account.authorizationForm();
                                    }
                                    mh8Var3.a();
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 3:
                cn.g3(new kh8(mh8Var, tL_error, tLObject, b2));
                break;
            default:
                cn.g3(new kh8(mh8Var, tL_error, tLObject, (byte) 2));
                break;
        }
    }
}
