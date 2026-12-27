// default package

import android.view.View;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.GroupCallMessage;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class hm5 extends lh3 {
    public final /* synthetic */ jm5 F;

    public hm5(jm5 jm5Var) {
        this.F = jm5Var;
    }

    @Override // lh3
    public final float A(View view) {
        return 0.6f;
    }

    @Override // g5b
    public final void w(pp9 pp9Var) {
        jm9 jm9Var;
        im5 im5Var;
        jm5 jm5Var = this.F;
        gm5 gm5Var = jm5Var.W0;
        int b = pp9Var.b();
        List list = gm5Var.c;
        GroupCallMessage groupCallMessage = null;
        if (list != null && b >= 0 && b < list.size()) {
            groupCallMessage = (GroupCallMessage) gm5Var.c.get(b);
        }
        if (groupCallMessage == null || (jm9Var = groupCallMessage.visibleReaction) == null) {
            return;
        }
        View view = pp9Var.a;
        if (!(view instanceof bm5) || (im5Var = jm5Var.b1) == null) {
            return;
        }
        pl5 pl5Var = ((rj5) im5Var).a;
        fm9 fm9Var = new fm9(pl5Var.getContext(), null, pl5Var.C1, (bm5) view, null, 0.0f, 0.0f, jm9Var, pl5Var.a, 1, false);
        fm9.B = fm9Var;
        cm9 cm9Var = fm9Var.i;
        cm9Var.setTag(R.id.parent_tag, 1);
        pl5Var.c.addView(cm9Var);
        fm9Var.s = true;
        fm9Var.y = System.currentTimeMillis();
    }
}
