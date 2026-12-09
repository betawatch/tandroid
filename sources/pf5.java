// default package

import android.view.View;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.GroupCallMessage;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class pf5 extends je3 {
    public final /* synthetic */ rf5 F;

    public pf5(rf5 rf5Var) {
        this.F = rf5Var;
    }

    @Override // je3
    public final float A(View view) {
        return 0.6f;
    }

    @Override // oua
    public final void w(ig9 ig9Var) {
        bd9 bd9Var;
        qf5 qf5Var;
        rf5 rf5Var = this.F;
        of5 of5Var = rf5Var.T0;
        int b = ig9Var.b();
        List list = of5Var.c;
        GroupCallMessage groupCallMessage = null;
        if (list != null && b >= 0 && b < list.size()) {
            groupCallMessage = (GroupCallMessage) of5Var.c.get(b);
        }
        if (groupCallMessage == null || (bd9Var = groupCallMessage.visibleReaction) == null) {
            return;
        }
        View view = ig9Var.a;
        if (!(view instanceof jf5) || (qf5Var = rf5Var.Y0) == null) {
            return;
        }
        xe5 xe5Var = ((ad5) qf5Var).a;
        xc9 xc9Var = new xc9(xe5Var.getContext(), null, xe5Var.z1, (jf5) view, null, 0.0f, 0.0f, bd9Var, xe5Var.a, 1, false);
        xc9.B = xc9Var;
        uc9 uc9Var = xc9Var.i;
        uc9Var.setTag(R.id.parent_tag, 1);
        xe5Var.c.addView(uc9Var);
        xc9Var.s = true;
        xc9Var.y = System.currentTimeMillis();
    }
}
