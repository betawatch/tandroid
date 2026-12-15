// default package

import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class gia implements View.OnClickListener {
    public final /* synthetic */ xja a;
    public final /* synthetic */ TLRPC.TL_authorization b;
    public final /* synthetic */ SessionsActivity c;
    public final /* synthetic */ hia d;

    public gia(hia hiaVar, xja xjaVar, TLRPC.TL_authorization tL_authorization, SessionsActivity sessionsActivity) {
        this.d = hiaVar;
        this.a = xjaVar;
        this.b = tL_authorization;
        this.c = sessionsActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.d.i1.getParentActivity());
        String M0 = fi6.M0(2131743760, null);
        de deVar = alertDialog$Builder.a;
        deVar.U = M0;
        deVar.S = fi6.M0(2131754058, null);
        alertDialog$Builder.j(fi6.M0(2131743765, null), new bd8((Object) this, (Object) this.a, (Object) this.b, (byte) 12));
        alertDialog$Builder.g(fi6.M0(2131752564, null), null);
        this.c.showDialog(deVar);
        TextView textView = (TextView) deVar.d(-1);
        if (textView != null) {
            xyb.X(textView, vxb.k7, null);
        }
    }
}
