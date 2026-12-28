// default package

import android.view.View;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.GroupCallMessage;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class dh5 extends qe3 {
    public final /* synthetic */ fh5 F;

    public dh5(fh5 fh5Var) {
        this.F = fh5Var;
    }

    @Override // qe3
    public final float A(View view) {
        return 0.6f;
    }

    @Override // fua
    public final void w(kg9 kg9Var) {
        id9 id9Var;
        eh5 eh5Var;
        fh5 fh5Var = this.F;
        ch5 ch5Var = fh5Var.W0;
        int b = kg9Var.b();
        List list = ch5Var.c;
        GroupCallMessage groupCallMessage = null;
        if (list != null && b >= 0 && b < list.size()) {
            groupCallMessage = (GroupCallMessage) ch5Var.c.get(b);
        }
        if (groupCallMessage == null || (id9Var = groupCallMessage.visibleReaction) == null) {
            return;
        }
        View view = kg9Var.a;
        if (!(view instanceof xg5) || (eh5Var = fh5Var.b1) == null) {
            return;
        }
        mg5 mg5Var = ((bf5) eh5Var).a;
        ed9 ed9Var = new ed9(mg5Var.getContext(), null, mg5Var.C1, (xg5) view, null, 0.0f, 0.0f, id9Var, mg5Var.a, 1, false);
        ed9.B = ed9Var;
        bd9 bd9Var = ed9Var.i;
        bd9Var.setTag(R.id.parent_tag, 1);
        mg5Var.c.addView(bd9Var);
        ed9Var.s = true;
        ed9Var.y = System.currentTimeMillis();
    }
}
