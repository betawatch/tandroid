// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class c25 extends fgc {
    public static final /* synthetic */ int b = 0;

    static {
        fgc.h(new c25());
    }

    @Override // fgc
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        vaa vaaVar = (vaa) view;
        vaaVar.setUser((TLRPC.User) ggcVar.H);
        CharSequence charSequence = ggcVar.n;
        if (charSequence != null) {
            vaaVar.setSubtitle(charSequence);
            vaaVar.setSubtitleColorKey(jwb.r5);
        }
        vaaVar.setOptions(ggcVar.E);
        vaaVar.setDivider(z);
    }

    @Override // fgc
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        vaa vaaVar = new vaa(context, false, false, ewbVar, false);
        vaaVar.setCellBackgroundVisible(false);
        return vaaVar;
    }
}
