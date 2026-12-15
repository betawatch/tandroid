// default package

import android.text.TextUtils;
import org.telegram.messenger.voip.GroupCallMessage;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class st4 implements qh3 {
    public final b6 a;
    public final gg5 b;

    public st4(b6 b6Var, GroupCallMessage groupCallMessage) {
        gg5 gg5Var = new gg5(b6Var.getContext());
        this.b = gg5Var;
        gg5Var.setBackgroundColor(hp2.o(-16777216, 34));
        kza kzaVar = gg5Var.w;
        kzaVar.setMaxLines(1);
        kzaVar.setSingleLine(true);
        kzaVar.setEllipsize(TextUtils.TruncateAt.END);
        gg5Var.set(groupCallMessage);
        gg5Var.setAlpha(0.0f);
        this.a = b6Var;
        b6Var.addView(gg5Var);
    }

    @Override // qh3
    public final void a() {
        this.a.removeView(this.b);
    }
}
