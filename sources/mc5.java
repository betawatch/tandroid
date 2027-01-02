// default package

import android.view.View;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.GroupCallMessage;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class mc5 extends wb3 {
    public final /* synthetic */ oc5 F;

    public mc5(oc5 oc5Var) {
        this.F = oc5Var;
    }

    @Override // wb3
    public final float A(View view) {
        return 0.6f;
    }

    @Override // lka
    public final void w(z89 z89Var) {
        a69 a69Var;
        nc5 nc5Var;
        oc5 oc5Var = this.F;
        lc5 lc5Var = oc5Var.W0;
        int b = z89Var.b();
        List list = lc5Var.c;
        GroupCallMessage groupCallMessage = null;
        if (list != null && b >= 0 && b < list.size()) {
            groupCallMessage = (GroupCallMessage) lc5Var.c.get(b);
        }
        if (groupCallMessage == null || (a69Var = groupCallMessage.visibleReaction) == null) {
            return;
        }
        View view = z89Var.a;
        if (!(view instanceof gc5) || (nc5Var = oc5Var.b1) == null) {
            return;
        }
        vb5 vb5Var = ((ma5) nc5Var).a;
        w59 w59Var = new w59(vb5Var.getContext(), null, vb5Var.C1, (gc5) view, null, 0.0f, 0.0f, a69Var, vb5Var.a, 1, false);
        w59.B = w59Var;
        t59 t59Var = w59Var.i;
        t59Var.setTag(R.id.parent_tag, 1);
        vb5Var.c.addView(t59Var);
        w59Var.s = true;
        w59Var.y = System.currentTimeMillis();
    }
}
