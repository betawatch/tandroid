// default package

import android.view.View;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.GroupCallMessage;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class bh5 extends qe3 {
    public final /* synthetic */ dh5 F;

    public bh5(dh5 dh5Var) {
        this.F = dh5Var;
    }

    @Override // qe3
    public final float A(View view) {
        return 0.6f;
    }

    @Override // vxa
    public final void w(cj9 cj9Var) {
        vf9 vf9Var;
        ch5 ch5Var;
        dh5 dh5Var = this.F;
        ah5 ah5Var = dh5Var.T0;
        int b = cj9Var.b();
        List list = ah5Var.c;
        GroupCallMessage groupCallMessage = null;
        if (list != null && b >= 0 && b < list.size()) {
            groupCallMessage = (GroupCallMessage) ah5Var.c.get(b);
        }
        if (groupCallMessage == null || (vf9Var = groupCallMessage.visibleReaction) == null) {
            return;
        }
        View view = cj9Var.a;
        if (!(view instanceof vg5) || (ch5Var = dh5Var.Y0) == null) {
            return;
        }
        jg5 jg5Var = ((ke5) ch5Var).a;
        rf9 rf9Var = new rf9(jg5Var.getContext(), null, jg5Var.z1, (vg5) view, null, 0.0f, 0.0f, vf9Var, jg5Var.a, 1, false);
        rf9.B = rf9Var;
        of9 of9Var = rf9Var.i;
        of9Var.setTag(R.id.parent_tag, 1);
        jg5Var.c.addView(of9Var);
        rf9Var.s = true;
        rf9Var.y = System.currentTimeMillis();
    }
}
