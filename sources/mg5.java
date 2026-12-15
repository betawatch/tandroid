// default package

import android.view.View;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.GroupCallMessage;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class mg5 extends ve3 {
    public final /* synthetic */ og5 F;

    public mg5(og5 og5Var) {
        this.F = og5Var;
    }

    @Override // ve3
    public final float A(View view) {
        return 0.6f;
    }

    @Override // tva
    public final void w(eh9 eh9Var) {
        xd9 xd9Var;
        ng5 ng5Var;
        og5 og5Var = this.F;
        lg5 lg5Var = og5Var.T0;
        int b = eh9Var.b();
        List list = lg5Var.c;
        GroupCallMessage groupCallMessage = null;
        if (list != null && b >= 0 && b < list.size()) {
            groupCallMessage = (GroupCallMessage) lg5Var.c.get(b);
        }
        if (groupCallMessage == null || (xd9Var = groupCallMessage.visibleReaction) == null) {
            return;
        }
        View view = eh9Var.a;
        if (!(view instanceof gg5) || (ng5Var = og5Var.Y0) == null) {
            return;
        }
        uf5 uf5Var = ((xd5) ng5Var).a;
        td9 td9Var = new td9(uf5Var.getContext(), null, uf5Var.z1, (gg5) view, null, 0.0f, 0.0f, xd9Var, uf5Var.a, 1, false);
        td9.B = td9Var;
        qd9 qd9Var = td9Var.i;
        qd9Var.setTag(R.id.parent_tag, 1);
        uf5Var.c.addView(qd9Var);
        td9Var.s = true;
        td9Var.y = System.currentTimeMillis();
    }
}
