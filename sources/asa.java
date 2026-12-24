// default package

import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class asa implements View.OnClickListener {
    public final /* synthetic */ qta a;
    public final /* synthetic */ TLRPC.TL_authorization b;
    public final /* synthetic */ SessionsActivity c;
    public final /* synthetic */ bsa d;

    public asa(bsa bsaVar, qta qtaVar, TLRPC.TL_authorization tL_authorization, SessionsActivity sessionsActivity) {
        this.d = bsaVar;
        this.a = qtaVar;
        this.b = tL_authorization;
        this.c = sessionsActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.d.l1.getParentActivity());
        String M0 = xo6.M0(2131743650, null);
        ef efVar = alertDialog$Builder.a;
        efVar.X = M0;
        efVar.V = xo6.M0(2131754026, null);
        alertDialog$Builder.j(xo6.M0(2131743655, null), new kl8((Object) this, (Object) this.a, (Object) this.b, (byte) 12));
        alertDialog$Builder.g(xo6.M0(2131752532, null), null);
        this.c.showDialog(efVar);
        TextView textView = (TextView) efVar.d(-1);
        if (textView != null) {
            n9c.X(textView, l8c.k7, null);
        }
    }
}
