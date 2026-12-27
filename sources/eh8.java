// default package

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eh8 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hh8 b;

    public /* synthetic */ eh8(hh8 hh8Var, byte b) {
        this.a = b;
        this.b = hh8Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 1;
        final hh8 hh8Var = this.b;
        switch (b) {
            case 0:
                an.h3(new Runnable() { // from class: gh8
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        int i2;
                        byte b3 = 4;
                        switch (b2) {
                            case 0:
                                hh8 hh8Var2 = hh8Var;
                                TLRPC.TL_error tL_error2 = tL_error;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    psc pscVar = new psc();
                                    i = ((e) hh8Var2.e).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(pscVar, new eh8(hh8Var2, (byte) 3), 8);
                                    break;
                                } else {
                                    Utilities.e.b(new m98(hh8Var2, hh8Var2.b, hh8Var2.d, b3));
                                    break;
                                }
                                break;
                            default:
                                hh8 hh8Var3 = hh8Var;
                                TLRPC.TL_error tL_error3 = tL_error;
                                rh8 rh8Var = hh8Var3.e;
                                if (tL_error3 != null && "SRP_ID_INVALID".equals(tL_error3.text)) {
                                    psc pscVar2 = new psc();
                                    i2 = ((e) rh8Var).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(pscVar2, new eh8(hh8Var3, b3), 8);
                                    break;
                                } else {
                                    if (rh8Var.H == null) {
                                        rh8Var.H = new TL_account.authorizationForm();
                                    }
                                    hh8Var3.a();
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 1:
                an.h3(new fh8(hh8Var, tLObject, tL_error));
                break;
            case 2:
                final byte b3 = 0;
                an.h3(new Runnable() { // from class: gh8
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        int i2;
                        byte b32 = 4;
                        switch (b3) {
                            case 0:
                                hh8 hh8Var2 = hh8Var;
                                TLRPC.TL_error tL_error2 = tL_error;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    psc pscVar = new psc();
                                    i = ((e) hh8Var2.e).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(pscVar, new eh8(hh8Var2, (byte) 3), 8);
                                    break;
                                } else {
                                    Utilities.e.b(new m98(hh8Var2, hh8Var2.b, hh8Var2.d, b32));
                                    break;
                                }
                                break;
                            default:
                                hh8 hh8Var3 = hh8Var;
                                TLRPC.TL_error tL_error3 = tL_error;
                                rh8 rh8Var = hh8Var3.e;
                                if (tL_error3 != null && "SRP_ID_INVALID".equals(tL_error3.text)) {
                                    psc pscVar2 = new psc();
                                    i2 = ((e) rh8Var).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(pscVar2, new eh8(hh8Var3, b32), 8);
                                    break;
                                } else {
                                    if (rh8Var.H == null) {
                                        rh8Var.H = new TL_account.authorizationForm();
                                    }
                                    hh8Var3.a();
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 3:
                an.h3(new fh8(hh8Var, tL_error, tLObject, b2));
                break;
            default:
                an.h3(new fh8(hh8Var, tL_error, tLObject, (byte) 2));
                break;
        }
    }
}
