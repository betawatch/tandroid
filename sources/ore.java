// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ore implements te {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qre b;

    public /* synthetic */ ore(qre qreVar, byte b) {
        this.a = b;
        this.b = qreVar;
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        byte b = this.a;
        qre qreVar = this.b;
        switch (b) {
            case 0:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(qreVar.getContext());
                String M0 = md6.M0(2131743327, null);
                bf bfVar2 = alertDialog$Builder.a;
                bfVar2.X = M0;
                bfVar2.V = md6.M0(R.string.AppName, null);
                alertDialog$Builder.j(md6.M0(2131751575, null), new ore(qreVar, (byte) 2));
                alertDialog$Builder.g(md6.M0(2131752532, null), null);
                alertDialog$Builder.o();
                break;
            case 1:
                qreVar.a();
                break;
            default:
                bf bfVar3 = new bf(3, null, qreVar.getContext());
                bfVar3.m0 = false;
                fwd fwdVar = new fwd();
                fwdVar.reason = "Decline ToS update";
                ConnectionsManager.getInstance(qreVar.e).sendRequest(fwdVar, new fja(qreVar, bfVar3, (byte) 16));
                bfVar3.show();
                break;
        }
    }
}
