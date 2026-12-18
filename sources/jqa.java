// default package

import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class jqa implements View.OnClickListener {
    public final /* synthetic */ zra a;
    public final /* synthetic */ TLRPC.TL_authorization b;
    public final /* synthetic */ SessionsActivity c;
    public final /* synthetic */ kqa d;

    public jqa(kqa kqaVar, zra zraVar, TLRPC.TL_authorization tL_authorization, SessionsActivity sessionsActivity) {
        this.d = kqaVar;
        this.a = zraVar;
        this.b = tL_authorization;
        this.c = sessionsActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.d.l1.getParentActivity());
        String M0 = on6.M0(2131743724, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.X = M0;
        eeVar.V = on6.M0(2131754058, null);
        alertDialog$Builder.j(on6.M0(2131743729, null), new xj8((Object) this, (Object) this.a, (Object) this.b, (byte) 12));
        alertDialog$Builder.g(on6.M0(2131752564, null), null);
        this.c.showDialog(eeVar);
        TextView textView = (TextView) eeVar.d(-1);
        if (textView != null) {
            m7c.X(textView, j6c.k7, null);
        }
    }
}
