// default package

import android.text.TextUtils;
import org.telegram.messenger.voip.GroupCallMessage;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class ur4 implements bg3 {
    public final b6 a;
    public final vc5 b;

    public ur4(b6 b6Var, GroupCallMessage groupCallMessage) {
        vc5 vc5Var = new vc5(b6Var.getContext());
        this.b = vc5Var;
        vc5Var.setBackgroundColor(yn2.o(-16777216, 34));
        sua suaVar = vc5Var.w;
        suaVar.setMaxLines(1);
        suaVar.setSingleLine(true);
        suaVar.setEllipsize(TextUtils.TruncateAt.END);
        vc5Var.set(groupCallMessage);
        vc5Var.setAlpha(0.0f);
        this.a = b6Var;
        b6Var.addView(vc5Var);
    }

    @Override // bg3
    public final void a() {
        this.a.removeView(this.b);
    }
}
