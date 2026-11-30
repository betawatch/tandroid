// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class job implements fd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lob b;

    public /* synthetic */ job(lob lobVar, byte b) {
        this.a = b;
        this.b = lobVar;
    }

    @Override // fd
    public final void u(id idVar, int i) {
        byte b = this.a;
        lob lobVar = this.b;
        switch (b) {
            case 0:
                lobVar.a();
                break;
            case 1:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(lobVar.getContext());
                String M0 = xd6.M0(2131743623, null);
                id idVar2 = alertDialog$Builder.a;
                idVar2.U = M0;
                idVar2.S = xd6.M0(R.string.AppName, null);
                alertDialog$Builder.j(xd6.M0(2131751609, null), new job(lobVar, (byte) 2));
                alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                alertDialog$Builder.o();
                break;
            default:
                id idVar3 = new id(3, null, lobVar.getContext());
                idVar3.j0 = false;
                TL_account.deleteAccount deleteaccount = new TL_account.deleteAccount();
                deleteaccount.reason = "Decline ToS update";
                ConnectionsManager.getInstance(lobVar.d).sendRequest(deleteaccount, new bwa(lobVar, idVar3, (byte) 12));
                idVar3.show();
                break;
        }
    }
}
