// default package

import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class sra implements View.OnClickListener {
    public final /* synthetic */ ita a;
    public final /* synthetic */ TLRPC.TL_authorization b;
    public final /* synthetic */ SessionsActivity c;
    public final /* synthetic */ tra d;

    public sra(tra traVar, ita itaVar, TLRPC.TL_authorization tL_authorization, SessionsActivity sessionsActivity) {
        this.d = traVar;
        this.a = itaVar;
        this.b = tL_authorization;
        this.c = sessionsActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.d.l1.getParentActivity());
        String M0 = qo6.M0(2131743653, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.X = M0;
        dfVar.V = qo6.M0(2131754026, null);
        alertDialog$Builder.j(qo6.M0(2131743658, null), new fl8((Object) this, (Object) this.a, (Object) this.b, (byte) 12));
        alertDialog$Builder.g(qo6.M0(2131752532, null), null);
        this.c.showDialog(dfVar);
        TextView textView = (TextView) dfVar.d(-1);
        if (textView != null) {
            qsd.X(textView, ord.k7, null);
        }
    }
}
