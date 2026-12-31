// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class jre implements te {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lre b;

    public /* synthetic */ jre(lre lreVar, byte b) {
        this.a = b;
        this.b = lreVar;
    }

    @Override // te
    public final void q(bf bfVar, int i) {
        byte b = this.a;
        lre lreVar = this.b;
        switch (b) {
            case 0:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(lreVar.getContext());
                String M0 = rf6.M0(2131743389, null);
                bf bfVar2 = alertDialog$Builder.a;
                bfVar2.X = M0;
                bfVar2.V = rf6.M0(R.string.AppName, null);
                alertDialog$Builder.j(rf6.M0(2131751575, null), new jre(lreVar, (byte) 2));
                alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                alertDialog$Builder.o();
                break;
            case 1:
                lreVar.a();
                break;
            default:
                bf bfVar3 = new bf(3, null, lreVar.getContext());
                bfVar3.m0 = false;
                awd awdVar = new awd();
                awdVar.reason = "Decline ToS update";
                ConnectionsManager.getInstance(lreVar.e).sendRequest(awdVar, new boa(lreVar, bfVar3, (byte) 16));
                bfVar3.show();
                break;
        }
    }
}
