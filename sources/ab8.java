// default package

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ab8 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ db8 b;

    public /* synthetic */ ab8(db8 db8Var, byte b) {
        this.a = b;
        this.b = db8Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 1;
        final db8 db8Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new Runnable() { // from class: cb8
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        int i2;
                        switch (b2) {
                            case 0:
                                db8 db8Var2 = db8Var;
                                TLRPC.TL_error tL_error2 = tL_error;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    rnd rndVar = new rnd();
                                    i = ((e) db8Var2.e).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(rndVar, new ab8(db8Var2, (byte) 3), 8);
                                    break;
                                } else {
                                    Utilities.e.b(new s28((Object) db8Var2, (Object) db8Var2.b, (Object) db8Var2.d, (byte) 6));
                                    break;
                                }
                                break;
                            default:
                                db8 db8Var3 = db8Var;
                                TLRPC.TL_error tL_error3 = tL_error;
                                mb8 mb8Var = db8Var3.e;
                                if (tL_error3 != null && "SRP_ID_INVALID".equals(tL_error3.text)) {
                                    rnd rndVar2 = new rnd();
                                    i2 = ((e) mb8Var).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(rndVar2, new ab8(db8Var3, (byte) 4), 8);
                                    break;
                                } else {
                                    if (mb8Var.H == null) {
                                        mb8Var.H = new r5d();
                                    }
                                    db8Var3.a();
                                    break;
                                }
                        }
                    }
                });
                break;
            case 1:
                nm.h3(new bb8(db8Var, tLObject, tL_error));
                break;
            case 2:
                final byte b3 = 0;
                nm.h3(new Runnable() { // from class: cb8
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        int i2;
                        switch (b3) {
                            case 0:
                                db8 db8Var2 = db8Var;
                                TLRPC.TL_error tL_error2 = tL_error;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    rnd rndVar = new rnd();
                                    i = ((e) db8Var2.e).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(rndVar, new ab8(db8Var2, (byte) 3), 8);
                                    break;
                                } else {
                                    Utilities.e.b(new s28((Object) db8Var2, (Object) db8Var2.b, (Object) db8Var2.d, (byte) 6));
                                    break;
                                }
                                break;
                            default:
                                db8 db8Var3 = db8Var;
                                TLRPC.TL_error tL_error3 = tL_error;
                                mb8 mb8Var = db8Var3.e;
                                if (tL_error3 != null && "SRP_ID_INVALID".equals(tL_error3.text)) {
                                    rnd rndVar2 = new rnd();
                                    i2 = ((e) mb8Var).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(rndVar2, new ab8(db8Var3, (byte) 4), 8);
                                    break;
                                } else {
                                    if (mb8Var.H == null) {
                                        mb8Var.H = new r5d();
                                    }
                                    db8Var3.a();
                                    break;
                                }
                        }
                    }
                });
                break;
            case 3:
                nm.h3(new bb8(db8Var, tL_error, tLObject, b2));
                break;
            default:
                nm.h3(new bb8(db8Var, tL_error, tLObject, (byte) 2));
                break;
        }
    }
}
