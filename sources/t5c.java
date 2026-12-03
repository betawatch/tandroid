// default package

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class t5c implements zb9 {
    public final /* synthetic */ w5c a;

    public t5c(w5c w5cVar) {
        this.a = w5cVar;
    }

    @Override // zb9
    public final void c(int i, View view) {
        w5c w5cVar = this.a;
        ArrayList arrayList = w5cVar.d;
        if (((v5c) arrayList.get(i)).a == 1) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -w5cVar.c);
            bundle.putBoolean("for_select", true);
            q5c q5cVar = new q5c(bundle);
            q5cVar.B0 = w5cVar.e;
            q5cVar.w = new r5c(this);
            w5cVar.presentFragment(q5cVar);
        }
        if (((v5c) arrayList.get(i)).a == 2) {
            TLRPC.TL_forumTopic tL_forumTopic = ((v5c) arrayList.get(i)).c;
            Bundle bundle2 = new Bundle();
            bundle2.putLong("dialog_id", w5cVar.c);
            bundle2.putLong("topic_id", tL_forumTopic.id);
            bundle2.putBoolean("exception", false);
            i09 i09Var = new i09(bundle2, null);
            i09Var.s = new s5c(this, tL_forumTopic);
            w5cVar.presentFragment(i09Var);
        }
        if (((v5c) arrayList.get(i)).a == 4) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(w5cVar.getParentActivity());
            String M0 = of6.M0(2131747627, null);
            pd pdVar = alertDialog$Builder.a;
            pdVar.S = M0;
            pdVar.U = of6.M0(2131747628, null);
            alertDialog$Builder.j(of6.M0(2131751555, null), new r5c(this));
            alertDialog$Builder.g(of6.M0(2131752562, null), null);
            w5cVar.showDialog(pdVar);
            TextView textView = (TextView) pdVar.c(-1);
            if (textView != null) {
                uub.X(textView, wtb.q7, null);
            }
        }
    }
}
