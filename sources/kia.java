// default package

import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class kia implements View.OnClickListener {
    public final /* synthetic */ bka a;
    public final /* synthetic */ TLRPC.TL_authorization b;
    public final /* synthetic */ SessionsActivity c;
    public final /* synthetic */ lia d;

    public kia(lia liaVar, bka bkaVar, TLRPC.TL_authorization tL_authorization, SessionsActivity sessionsActivity) {
        this.d = liaVar;
        this.a = bkaVar;
        this.b = tL_authorization;
        this.c = sessionsActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.d.i1.getParentActivity());
        String M0 = ii6.M0(2131743760, null);
        de deVar = alertDialog$Builder.a;
        deVar.U = M0;
        deVar.S = ii6.M0(2131754058, null);
        alertDialog$Builder.j(ii6.M0(2131743765, null), new fd8((Object) this, (Object) this.a, (Object) this.b, (byte) 12));
        alertDialog$Builder.g(ii6.M0(2131752564, null), null);
        this.c.showDialog(deVar);
        TextView textView = (TextView) deVar.d(-1);
        if (textView != null) {
            gzb.X(textView, eyb.k7, null);
        }
    }
}
