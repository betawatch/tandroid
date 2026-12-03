// default package

import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
        String M0 = qf6.M0(2131743840, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.U = M0;
        qdVar.S = qf6.M0(2131754058, null);
        alertDialog$Builder.j(qf6.M0(2131743845, null), new o98((Object) this, (Object) this.a, (Object) this.b, (byte) 12));
        alertDialog$Builder.g(qf6.M0(2131752562, null), null);
        this.c.showDialog(qdVar);
        TextView textView = (TextView) qdVar.c(-1);
        if (textView != null) {
            uub.X(textView, wtb.q7, null);
        }
    }
}
