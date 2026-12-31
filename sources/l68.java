// default package

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class l68 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o68 b;

    public /* synthetic */ l68(o68 o68Var, byte b) {
        this.a = b;
        this.b = o68Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, final jxb jxbVar) {
        byte b = this.a;
        final byte b2 = 1;
        final o68 o68Var = this.b;
        switch (b) {
            case 0:
                pm.h3(new Runnable() { // from class: n68
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        int i2;
                        switch (b2) {
                            case 0:
                                o68 o68Var2 = o68Var;
                                jxb jxbVar2 = jxbVar;
                                if (jxbVar2 != null && "SRP_ID_INVALID".equals(jxbVar2.text)) {
                                    twd twdVar = new twd();
                                    i = ((e) o68Var2.e).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(twdVar, new l68(o68Var2, (byte) 3), 8);
                                    break;
                                } else {
                                    Utilities.e.b(new ky7((Object) o68Var2, (Object) o68Var2.b, (Object) o68Var2.d, (byte) 6));
                                    break;
                                }
                                break;
                            default:
                                o68 o68Var3 = o68Var;
                                jxb jxbVar3 = jxbVar;
                                x68 x68Var = o68Var3.e;
                                if (jxbVar3 != null && "SRP_ID_INVALID".equals(jxbVar3.text)) {
                                    twd twdVar2 = new twd();
                                    i2 = ((e) x68Var).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(twdVar2, new l68(o68Var3, (byte) 4), 8);
                                    break;
                                } else {
                                    if (x68Var.H == null) {
                                        x68Var.H = new tdd();
                                    }
                                    o68Var3.a();
                                    break;
                                }
                        }
                    }
                });
                break;
            case 1:
                pm.h3(new m68(o68Var, tLObject, jxbVar));
                break;
            case 2:
                final byte b3 = 0;
                pm.h3(new Runnable() { // from class: n68
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        int i2;
                        switch (b3) {
                            case 0:
                                o68 o68Var2 = o68Var;
                                jxb jxbVar2 = jxbVar;
                                if (jxbVar2 != null && "SRP_ID_INVALID".equals(jxbVar2.text)) {
                                    twd twdVar = new twd();
                                    i = ((e) o68Var2.e).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(twdVar, new l68(o68Var2, (byte) 3), 8);
                                    break;
                                } else {
                                    Utilities.e.b(new ky7((Object) o68Var2, (Object) o68Var2.b, (Object) o68Var2.d, (byte) 6));
                                    break;
                                }
                                break;
                            default:
                                o68 o68Var3 = o68Var;
                                jxb jxbVar3 = jxbVar;
                                x68 x68Var = o68Var3.e;
                                if (jxbVar3 != null && "SRP_ID_INVALID".equals(jxbVar3.text)) {
                                    twd twdVar2 = new twd();
                                    i2 = ((e) x68Var).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(twdVar2, new l68(o68Var3, (byte) 4), 8);
                                    break;
                                } else {
                                    if (x68Var.H == null) {
                                        x68Var.H = new tdd();
                                    }
                                    o68Var3.a();
                                    break;
                                }
                        }
                    }
                });
                break;
            case 3:
                pm.h3(new m68(o68Var, jxbVar, tLObject, b2));
                break;
            default:
                pm.h3(new m68(o68Var, jxbVar, tLObject, (byte) 2));
                break;
        }
    }
}
