// default package

import android.view.View;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.GroupCallMessage;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class cd5 extends fd3 {
    public final /* synthetic */ ed5 F;

    public cd5(ed5 ed5Var) {
        this.F = ed5Var;
    }

    @Override // fd3
    public final float A(View view) {
        return 0.6f;
    }

    @Override // bra
    public final void w(yc9 yc9Var) {
        m99 m99Var;
        dd5 dd5Var;
        ed5 ed5Var = this.F;
        bd5 bd5Var = ed5Var.T0;
        int b = yc9Var.b();
        List list = bd5Var.c;
        GroupCallMessage groupCallMessage = null;
        if (list != null && b >= 0 && b < list.size()) {
            groupCallMessage = (GroupCallMessage) bd5Var.c.get(b);
        }
        if (groupCallMessage == null || (m99Var = groupCallMessage.visibleReaction) == null) {
            return;
        }
        View view = yc9Var.a;
        if (!(view instanceof wc5) || (dd5Var = ed5Var.Y0) == null) {
            return;
        }
        jc5 jc5Var = ((ma5) dd5Var).a;
        i99 i99Var = new i99(jc5Var.getContext(), null, jc5Var.z1, (wc5) view, null, 0.0f, 0.0f, m99Var, jc5Var.a, 1, false);
        i99.B = i99Var;
        f99 f99Var = i99Var.i;
        f99Var.setTag(R.id.parent_tag, 1);
        jc5Var.c.addView(f99Var);
        i99Var.s = true;
        i99Var.y = System.currentTimeMillis();
    }
}
