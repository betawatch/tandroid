// default package

import android.view.View;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.GroupCallMessage;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ie5 extends ad3 {
    public final /* synthetic */ ke5 F;

    public ie5(ke5 ke5Var) {
        this.F = ke5Var;
    }

    @Override // ad3
    public final float A(View view) {
        return 0.6f;
    }

    @Override // ipa
    public final void w(rc9 rc9Var) {
        p99 p99Var;
        je5 je5Var;
        ke5 ke5Var = this.F;
        he5 he5Var = ke5Var.W0;
        int b = rc9Var.b();
        List list = he5Var.c;
        GroupCallMessage groupCallMessage = null;
        if (list != null && b >= 0 && b < list.size()) {
            groupCallMessage = (GroupCallMessage) he5Var.c.get(b);
        }
        if (groupCallMessage == null || (p99Var = groupCallMessage.visibleReaction) == null) {
            return;
        }
        View view = rc9Var.a;
        if (!(view instanceof ce5) || (je5Var = ke5Var.b1) == null) {
            return;
        }
        rd5 rd5Var = ((ic5) je5Var).a;
        l99 l99Var = new l99(rd5Var.getContext(), null, rd5Var.C1, (ce5) view, null, 0.0f, 0.0f, p99Var, rd5Var.a, 1, false);
        l99.B = l99Var;
        i99 i99Var = l99Var.i;
        i99Var.setTag(R.id.parent_tag, 1);
        rd5Var.c.addView(i99Var);
        l99Var.s = true;
        l99Var.y = System.currentTimeMillis();
    }
}
