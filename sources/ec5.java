// default package

import android.view.View;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.GroupCallMessage;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ec5 extends lc3 {
    public final /* synthetic */ gc5 F;

    public ec5(gc5 gc5Var) {
        this.F = gc5Var;
    }

    @Override // lc3
    public final float A(View view) {
        return 0.6f;
    }

    @Override // vpa
    public final void w(ub9 ub9Var) {
        k89 k89Var;
        fc5 fc5Var;
        gc5 gc5Var = this.F;
        dc5 dc5Var = gc5Var.T0;
        int b = ub9Var.b();
        List list = dc5Var.c;
        GroupCallMessage groupCallMessage = null;
        if (list != null && b >= 0 && b < list.size()) {
            groupCallMessage = (GroupCallMessage) dc5Var.c.get(b);
        }
        if (groupCallMessage == null || (k89Var = groupCallMessage.visibleReaction) == null) {
            return;
        }
        View view = ub9Var.a;
        if (!(view instanceof yb5) || (fc5Var = gc5Var.Y0) == null) {
            return;
        }
        lb5 lb5Var = ((o95) fc5Var).a;
        g89 g89Var = new g89(lb5Var.getContext(), null, lb5Var.D1, (yb5) view, null, 0.0f, 0.0f, k89Var, lb5Var.a, 1, false);
        g89.B = g89Var;
        d89 d89Var = g89Var.i;
        d89Var.setTag(R.id.parent_tag, 1);
        lb5Var.c.addView(d89Var);
        g89Var.s = true;
        g89Var.y = System.currentTimeMillis();
    }
}
