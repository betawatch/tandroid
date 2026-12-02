// default package

import android.text.TextUtils;
import org.telegram.messenger.voip.GroupCallMessage;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
