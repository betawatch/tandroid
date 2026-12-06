// default package

import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class jga implements View.OnClickListener {
    public final /* synthetic */ zha a;
    public final /* synthetic */ TLRPC.TL_authorization b;
    public final /* synthetic */ SessionsActivity c;
    public final /* synthetic */ kga d;

    public jga(kga kgaVar, zha zhaVar, TLRPC.TL_authorization tL_authorization, SessionsActivity sessionsActivity) {
        this.d = kgaVar;
        this.a = zhaVar;
        this.b = tL_authorization;
        this.c = sessionsActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.d.i1.getParentActivity());
        String M0 = fg6.M0(2131743799, null);
        wd wdVar = alertDialog$Builder.a;
        wdVar.U = M0;
        wdVar.S = fg6.M0(2131754058, null);
        alertDialog$Builder.j(fg6.M0(2131743804, null), new db8((Object) this, (Object) this.a, (Object) this.b, (byte) 12));
        alertDialog$Builder.g(fg6.M0(2131752563, null), null);
        this.c.showDialog(wdVar);
        TextView textView = (TextView) wdVar.f(-1);
        if (textView != null) {
            qwb.X(textView, svb.q7, null);
        }
    }
}
