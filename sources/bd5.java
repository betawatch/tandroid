// default package

import android.view.View;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.GroupCallMessage;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class bd5 extends fd3 {
    public final /* synthetic */ dd5 F;

    public bd5(dd5 dd5Var) {
        this.F = dd5Var;
    }

    @Override // fd3
    public final float A(View view) {
        return 0.6f;
    }

    @Override // cra
    public final void w(zc9 zc9Var) {
        o99 o99Var;
        cd5 cd5Var;
        dd5 dd5Var = this.F;
        ad5 ad5Var = dd5Var.T0;
        int b = zc9Var.b();
        List list = ad5Var.c;
        GroupCallMessage groupCallMessage = null;
        if (list != null && b >= 0 && b < list.size()) {
            groupCallMessage = (GroupCallMessage) ad5Var.c.get(b);
        }
        if (groupCallMessage == null || (o99Var = groupCallMessage.visibleReaction) == null) {
            return;
        }
        View view = zc9Var.a;
        if (!(view instanceof vc5) || (cd5Var = dd5Var.Y0) == null) {
            return;
        }
        jc5 jc5Var = ((la5) cd5Var).a;
        k99 k99Var = new k99(jc5Var.getContext(), null, jc5Var.z1, (vc5) view, null, 0.0f, 0.0f, o99Var, jc5Var.a, 1, false);
        k99.B = k99Var;
        h99 h99Var = k99Var.i;
        h99Var.setTag(R.id.parent_tag, 1);
        jc5Var.c.addView(h99Var);
        k99Var.s = true;
        k99Var.y = System.currentTimeMillis();
    }
}
