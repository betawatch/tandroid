// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qmd implements ve {
    public final /* synthetic */ byte a;
    public final /* synthetic */ smd b;

    public /* synthetic */ qmd(smd smdVar, byte b) {
        this.a = b;
        this.b = smdVar;
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        byte b = this.a;
        smd smdVar = this.b;
        switch (b) {
            case 0:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(smdVar.getContext());
                String M0 = oo6.M0(2131743425, null);
                df dfVar2 = alertDialog$Builder.a;
                dfVar2.X = M0;
                dfVar2.V = oo6.M0(R.string.AppName, null);
                alertDialog$Builder.j(oo6.M0(2131751575, null), new qmd(smdVar, (byte) 2));
                alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                alertDialog$Builder.o();
                break;
            case 1:
                smdVar.a();
                break;
            default:
                df dfVar3 = new df(3, null, smdVar.getContext());
                dfVar3.m0 = false;
                lqc lqcVar = new lqc();
                lqcVar.reason = "Decline ToS update";
                ConnectionsManager.getInstance(smdVar.e).sendRequest(lqcVar, new z2b(smdVar, dfVar3, (byte) 15));
                dfVar3.show();
                break;
        }
    }
}
