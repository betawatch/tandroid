// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class hie implements re {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jie b;

    public /* synthetic */ hie(jie jieVar, byte b) {
        this.a = b;
        this.b = jieVar;
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        jie jieVar = this.b;
        switch (b) {
            case 0:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(jieVar.getContext());
                String M0 = fj6.M0(2131743391, null);
                ze zeVar2 = alertDialog$Builder.a;
                zeVar2.X = M0;
                zeVar2.V = fj6.M0(R.string.AppName, null);
                alertDialog$Builder.j(fj6.M0(2131751575, null), new hie(jieVar, (byte) 2));
                alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                alertDialog$Builder.o();
                break;
            case 1:
                jieVar.a();
                break;
            default:
                ze zeVar3 = new ze(3, null, jieVar.getContext());
                zeVar3.m0 = false;
                ymd ymdVar = new ymd();
                ymdVar.reason = "Decline ToS update";
                ConnectionsManager.getInstance(jieVar.e).sendRequest(ymdVar, new sua(jieVar, zeVar3, (byte) 16));
                zeVar3.show();
                break;
        }
    }
}
