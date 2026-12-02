// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kqb implements md {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mqb b;

    public /* synthetic */ kqb(mqb mqbVar, byte b) {
        this.a = b;
        this.b = mqbVar;
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        mqb mqbVar = this.b;
        switch (b) {
            case 0:
                mqbVar.a();
                break;
            case 1:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(mqbVar.getContext());
                String M0 = pf6.M0(2131743617, null);
                pd pdVar2 = alertDialog$Builder.a;
                pdVar2.U = M0;
                pdVar2.S = pf6.M0(R.string.AppName, null);
                alertDialog$Builder.j(pf6.M0(2131751609, null), new kqb(mqbVar, (byte) 2));
                alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                alertDialog$Builder.o();
                break;
            default:
                pd pdVar3 = new pd(3, null, mqbVar.getContext());
                pdVar3.j0 = false;
                TL_account.deleteAccount deleteaccount = new TL_account.deleteAccount();
                deleteaccount.reason = "Decline ToS update";
                ConnectionsManager.getInstance(mqbVar.d).sendRequest(deleteaccount, new zxa(mqbVar, pdVar3, (byte) 12));
                pdVar3.show();
                break;
        }
    }
}
