// default package

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class k2e implements dn9 {
    public final /* synthetic */ n2e a;

    public k2e(n2e n2eVar) {
        this.a = n2eVar;
    }

    @Override // dn9
    public final void e(int i, View view) {
        n2e n2eVar = this.a;
        ArrayList arrayList = n2eVar.d;
        if (((m2e) arrayList.get(i)).a == 1) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -n2eVar.c);
            bundle.putBoolean("for_select", true);
            h2e h2eVar = new h2e(bundle);
            h2eVar.E0 = n2eVar.e;
            h2eVar.w = new i2e(this);
            n2eVar.presentFragment(h2eVar);
        }
        if (((m2e) arrayList.get(i)).a == 2) {
            TLRPC.TL_forumTopic tL_forumTopic = ((m2e) arrayList.get(i)).c;
            Bundle bundle2 = new Bundle();
            bundle2.putLong("dialog_id", n2eVar.c);
            bundle2.putLong("topic_id", tL_forumTopic.id);
            bundle2.putBoolean("exception", false);
            ob9 ob9Var = new ob9(bundle2, null);
            ob9Var.s = new j2e(this, tL_forumTopic);
            n2eVar.presentFragment(ob9Var);
        }
        if (((m2e) arrayList.get(i)).a == 4) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(n2eVar.getParentActivity());
            String M0 = oo6.M0(2131747478, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M0;
            dfVar.X = oo6.M0(2131747479, null);
            alertDialog$Builder.j(oo6.M0(2131751521, null), new i2e(this));
            alertDialog$Builder.g(oo6.M0(2131752532, null), null);
            n2eVar.showDialog(dfVar);
            TextView textView = (TextView) dfVar.d(-1);
            if (textView != null) {
                hrd.X(textView, fqd.k7, null);
            }
        }
    }
}
