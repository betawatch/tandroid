// default package

import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class jia implements View.OnClickListener {
    public final /* synthetic */ aka a;
    public final /* synthetic */ TLRPC.TL_authorization b;
    public final /* synthetic */ SessionsActivity c;
    public final /* synthetic */ kia d;

    public jia(kia kiaVar, aka akaVar, TLRPC.TL_authorization tL_authorization, SessionsActivity sessionsActivity) {
        this.d = kiaVar;
        this.a = akaVar;
        this.b = tL_authorization;
        this.c = sessionsActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.d.i1.getParentActivity());
        String M0 = hi6.M0(2131743760, null);
        de deVar = alertDialog$Builder.a;
        deVar.U = M0;
        deVar.S = hi6.M0(2131754058, null);
        alertDialog$Builder.j(hi6.M0(2131743765, null), new ed8((Object) this, (Object) this.a, (Object) this.b, (byte) 12));
        alertDialog$Builder.g(hi6.M0(2131752564, null), null);
        this.c.showDialog(deVar);
        TextView textView = (TextView) deVar.d(-1);
        if (textView != null) {
            ezb.X(textView, cyb.k7, null);
        }
    }
}
