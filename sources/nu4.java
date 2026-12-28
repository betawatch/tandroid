// default package

import android.text.TextUtils;
import org.telegram.messenger.voip.GroupCallMessage;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class nu4 implements gi3 {
    public final a6 a;
    public final xg5 b;

    public nu4(a6 a6Var, GroupCallMessage groupCallMessage) {
        xg5 xg5Var = new xg5(a6Var.getContext());
        this.b = xg5Var;
        xg5Var.setBackgroundColor(ro2.p(-16777216, 34));
        vxa vxaVar = xg5Var.w;
        vxaVar.setMaxLines(1);
        vxaVar.setSingleLine(true);
        vxaVar.setEllipsize(TextUtils.TruncateAt.END);
        xg5Var.set(groupCallMessage);
        xg5Var.setAlpha(0.0f);
        this.a = a6Var;
        a6Var.addView(xg5Var);
    }

    @Override // gi3
    public final void a() {
        this.a.removeView(this.b);
    }
}
