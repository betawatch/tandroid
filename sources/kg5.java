// default package

import android.view.View;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.GroupCallMessage;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class kg5 extends ve3 {
    public final /* synthetic */ mg5 F;

    public kg5(mg5 mg5Var) {
        this.F = mg5Var;
    }

    @Override // ve3
    public final float A(View view) {
        return 0.6f;
    }

    @Override // qva
    public final void w(bh9 bh9Var) {
        ud9 ud9Var;
        lg5 lg5Var;
        mg5 mg5Var = this.F;
        jg5 jg5Var = mg5Var.T0;
        int b = bh9Var.b();
        List list = jg5Var.c;
        GroupCallMessage groupCallMessage = null;
        if (list != null && b >= 0 && b < list.size()) {
            groupCallMessage = (GroupCallMessage) jg5Var.c.get(b);
        }
        if (groupCallMessage == null || (ud9Var = groupCallMessage.visibleReaction) == null) {
            return;
        }
        View view = bh9Var.a;
        if (!(view instanceof eg5) || (lg5Var = mg5Var.Y0) == null) {
            return;
        }
        sf5 sf5Var = ((vd5) lg5Var).a;
        qd9 qd9Var = new qd9(sf5Var.getContext(), null, sf5Var.z1, (eg5) view, null, 0.0f, 0.0f, ud9Var, sf5Var.a, 1, false);
        qd9.B = qd9Var;
        nd9 nd9Var = qd9Var.i;
        nd9Var.setTag(R.id.parent_tag, 1);
        sf5Var.c.addView(nd9Var);
        qd9Var.s = true;
        qd9Var.y = System.currentTimeMillis();
    }
}
