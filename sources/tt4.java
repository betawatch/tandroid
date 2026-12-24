// default package

import android.text.TextUtils;
import org.telegram.messenger.voip.GroupCallMessage;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class tt4 implements nh3 {
    public final b6 a;
    public final vg5 b;

    public tt4(b6 b6Var, GroupCallMessage groupCallMessage) {
        vg5 vg5Var = new vg5(b6Var.getContext());
        this.b = vg5Var;
        vg5Var.setBackgroundColor(fp2.p(-16777216, 34));
        j1b j1bVar = vg5Var.w;
        j1bVar.setMaxLines(1);
        j1bVar.setSingleLine(true);
        j1bVar.setEllipsize(TextUtils.TruncateAt.END);
        vg5Var.set(groupCallMessage);
        vg5Var.setAlpha(0.0f);
        this.a = b6Var;
        b6Var.addView(vg5Var);
    }

    @Override // nh3
    public final void a() {
        this.a.removeView(this.b);
    }
}
