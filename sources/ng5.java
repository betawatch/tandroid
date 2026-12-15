// default package

import android.view.View;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.GroupCallMessage;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ng5 extends ve3 {
    public final /* synthetic */ pg5 F;

    public ng5(pg5 pg5Var) {
        this.F = pg5Var;
    }

    @Override // ve3
    public final float A(View view) {
        return 0.6f;
    }

    @Override // uva
    public final void w(fh9 fh9Var) {
        yd9 yd9Var;
        og5 og5Var;
        pg5 pg5Var = this.F;
        mg5 mg5Var = pg5Var.T0;
        int b = fh9Var.b();
        List list = mg5Var.c;
        GroupCallMessage groupCallMessage = null;
        if (list != null && b >= 0 && b < list.size()) {
            groupCallMessage = (GroupCallMessage) mg5Var.c.get(b);
        }
        if (groupCallMessage == null || (yd9Var = groupCallMessage.visibleReaction) == null) {
            return;
        }
        View view = fh9Var.a;
        if (!(view instanceof hg5) || (og5Var = pg5Var.Y0) == null) {
            return;
        }
        vf5 vf5Var = ((yd5) og5Var).a;
        ud9 ud9Var = new ud9(vf5Var.getContext(), null, vf5Var.z1, (hg5) view, null, 0.0f, 0.0f, yd9Var, vf5Var.a, 1, false);
        ud9.B = ud9Var;
        rd9 rd9Var = ud9Var.i;
        rd9Var.setTag(R.id.parent_tag, 1);
        vf5Var.c.addView(rd9Var);
        ud9Var.s = true;
        ud9Var.y = System.currentTimeMillis();
    }
}
