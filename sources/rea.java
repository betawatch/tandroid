// default package

import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class rea implements View.OnClickListener {
    public final /* synthetic */ hga a;
    public final /* synthetic */ TLRPC.TL_authorization b;
    public final /* synthetic */ SessionsActivity c;
    public final /* synthetic */ sea d;

    public rea(sea seaVar, hga hgaVar, TLRPC.TL_authorization tL_authorization, SessionsActivity sessionsActivity) {
        this.d = seaVar;
        this.a = hgaVar;
        this.b = tL_authorization;
        this.c = sessionsActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.d.i1.getParentActivity());
        String M0 = pf6.M0(2131743843, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.U = M0;
        pdVar.S = pf6.M0(2131754058, null);
        alertDialog$Builder.j(pf6.M0(2131743848, null), new o98((Object) this, (Object) this.a, (Object) this.b, (byte) 12));
        alertDialog$Builder.g(pf6.M0(2131752562, null), null);
        this.c.showDialog(pdVar);
        TextView textView = (TextView) pdVar.c(-1);
        if (textView != null) {
            vub.X(textView, xtb.q7, null);
        }
    }
}
