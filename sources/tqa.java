// default package

import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class tqa implements View.OnClickListener {
    public final /* synthetic */ jsa a;
    public final /* synthetic */ TLRPC.TL_authorization b;
    public final /* synthetic */ SessionsActivity c;
    public final /* synthetic */ uqa d;

    public tqa(uqa uqaVar, jsa jsaVar, TLRPC.TL_authorization tL_authorization, SessionsActivity sessionsActivity) {
        this.d = uqaVar;
        this.a = jsaVar;
        this.b = tL_authorization;
        this.c = sessionsActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.d.l1.getParentActivity());
        String M0 = oo6.M0(2131743653, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.X = M0;
        dfVar.V = oo6.M0(2131754026, null);
        alertDialog$Builder.j(oo6.M0(2131743658, null), new ek8((Object) this, (Object) this.a, (Object) this.b, (byte) 12));
        alertDialog$Builder.g(oo6.M0(2131752532, null), null);
        this.c.showDialog(dfVar);
        TextView textView = (TextView) dfVar.d(-1);
        if (textView != null) {
            hrd.X(textView, fqd.k7, null);
        }
    }
}
