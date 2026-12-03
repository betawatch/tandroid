// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kqb implements nd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mqb b;

    public /* synthetic */ kqb(mqb mqbVar, byte b) {
        this.a = b;
        this.b = mqbVar;
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        mqb mqbVar = this.b;
        switch (b) {
            case 0:
                mqbVar.a();
                break;
            case 1:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(mqbVar.getContext());
                String M0 = qf6.M0(2131743615, null);
                qd qdVar2 = alertDialog$Builder.a;
                qdVar2.U = M0;
                qdVar2.S = qf6.M0(R.string.AppName, null);
                alertDialog$Builder.j(qf6.M0(2131751609, null), new kqb(mqbVar, (byte) 2));
                alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                alertDialog$Builder.o();
                break;
            default:
                qd qdVar3 = new qd(3, null, mqbVar.getContext());
                qdVar3.j0 = false;
                TL_account.deleteAccount deleteaccount = new TL_account.deleteAccount();
                deleteaccount.reason = "Decline ToS update";
                ConnectionsManager.getInstance(mqbVar.d).sendRequest(deleteaccount, new zxa(mqbVar, qdVar3, (byte) 12));
                qdVar3.show();
                break;
        }
    }
}
