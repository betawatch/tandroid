// default package

import android.view.View;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.GroupCallMessage;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class fm5 extends kh3 {
    public final /* synthetic */ hm5 F;

    public fm5(hm5 hm5Var) {
        this.F = hm5Var;
    }

    @Override // kh3
    public final float A(View view) {
        return 0.6f;
    }

    @Override // h4b
    public final void w(qo9 qo9Var) {
        kl9 kl9Var;
        gm5 gm5Var;
        hm5 hm5Var = this.F;
        em5 em5Var = hm5Var.W0;
        int b = qo9Var.b();
        List list = em5Var.c;
        GroupCallMessage groupCallMessage = null;
        if (list != null && b >= 0 && b < list.size()) {
            groupCallMessage = (GroupCallMessage) em5Var.c.get(b);
        }
        if (groupCallMessage == null || (kl9Var = groupCallMessage.visibleReaction) == null) {
            return;
        }
        View view = qo9Var.a;
        if (!(view instanceof zl5) || (gm5Var = hm5Var.b1) == null) {
            return;
        }
        nl5 nl5Var = ((pj5) gm5Var).a;
        gl9 gl9Var = new gl9(nl5Var.getContext(), null, nl5Var.C1, (zl5) view, null, 0.0f, 0.0f, kl9Var, nl5Var.a, 1, false);
        gl9.B = gl9Var;
        dl9 dl9Var = gl9Var.i;
        dl9Var.setTag(R.id.parent_tag, 1);
        nl5Var.c.addView(dl9Var);
        gl9Var.s = true;
        gl9Var.y = System.currentTimeMillis();
    }
}
