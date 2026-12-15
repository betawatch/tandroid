// default package

import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class mia implements View.OnClickListener {
    public final /* synthetic */ dka a;
    public final /* synthetic */ TLRPC.TL_authorization b;
    public final /* synthetic */ SessionsActivity c;
    public final /* synthetic */ nia d;

    public mia(nia niaVar, dka dkaVar, TLRPC.TL_authorization tL_authorization, SessionsActivity sessionsActivity) {
        this.d = niaVar;
        this.a = dkaVar;
        this.b = tL_authorization;
        this.c = sessionsActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.d.i1.getParentActivity());
        String M0 = ki6.M0(2131743760, null);
        de deVar = alertDialog$Builder.a;
        deVar.U = M0;
        deVar.S = ki6.M0(2131754058, null);
        alertDialog$Builder.j(ki6.M0(2131743765, null), new hd8((Object) this, (Object) this.a, (Object) this.b, (byte) 12));
        alertDialog$Builder.g(ki6.M0(2131752564, null), null);
        this.c.showDialog(deVar);
        TextView textView = (TextView) deVar.d(-1);
        if (textView != null) {
            izb.X(textView, gyb.k7, null);
        }
    }
}
