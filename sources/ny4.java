// default package

import android.text.TextUtils;
import org.telegram.messenger.voip.GroupCallMessage;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ny4 implements dl3 {
    public final b6 a;
    public final bm5 b;

    public ny4(b6 b6Var, GroupCallMessage groupCallMessage) {
        bm5 bm5Var = new bm5(b6Var.getContext());
        this.b = bm5Var;
        bm5Var.setBackgroundColor(gr2.p(-16777216, 34));
        x8b x8bVar = bm5Var.w;
        x8bVar.setMaxLines(1);
        x8bVar.setSingleLine(true);
        x8bVar.setEllipsize(TextUtils.TruncateAt.END);
        bm5Var.set(groupCallMessage);
        bm5Var.setAlpha(0.0f);
        this.a = b6Var;
        b6Var.addView(bm5Var);
    }

    @Override // dl3
    public final void a() {
        this.a.removeView(this.b);
    }
}
