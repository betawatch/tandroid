// default package

import android.view.View;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.GroupCallMessage;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class jl5 extends pg3 {
    public final /* synthetic */ ll5 F;

    public jl5(ll5 ll5Var) {
        this.F = ll5Var;
    }

    @Override // pg3
    public final float A(View view) {
        return 0.6f;
    }

    @Override // r3b
    public final void w(co9 co9Var) {
        vk9 vk9Var;
        kl5 kl5Var;
        ll5 ll5Var = this.F;
        il5 il5Var = ll5Var.W0;
        int b = co9Var.b();
        List list = il5Var.c;
        GroupCallMessage groupCallMessage = null;
        if (list != null && b >= 0 && b < list.size()) {
            groupCallMessage = (GroupCallMessage) il5Var.c.get(b);
        }
        if (groupCallMessage == null || (vk9Var = groupCallMessage.visibleReaction) == null) {
            return;
        }
        View view = co9Var.a;
        if (!(view instanceof dl5) || (kl5Var = ll5Var.b1) == null) {
            return;
        }
        rk5 rk5Var = ((ti5) kl5Var).a;
        rk9 rk9Var = new rk9(rk5Var.getContext(), null, rk5Var.C1, (dl5) view, null, 0.0f, 0.0f, vk9Var, rk5Var.a, 1, false);
        rk9.B = rk9Var;
        ok9 ok9Var = rk9Var.i;
        ok9Var.setTag(R.id.parent_tag, 1);
        rk5Var.c.addView(ok9Var);
        rk9Var.s = true;
        rk9Var.y = System.currentTimeMillis();
    }
}
