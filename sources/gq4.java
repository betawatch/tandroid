// default package

import android.text.TextUtils;
import org.telegram.messenger.voip.GroupCallMessage;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class gq4 implements mf3 {
    public final c6 a;
    public final gc5 b;

    public gq4(c6 c6Var, GroupCallMessage groupCallMessage) {
        gc5 gc5Var = new gc5(c6Var.getContext());
        this.b = gc5Var;
        gc5Var.setBackgroundColor(im2.p(-16777216, 34));
        coa coaVar = gc5Var.w;
        coaVar.setMaxLines(1);
        coaVar.setSingleLine(true);
        coaVar.setEllipsize(TextUtils.TruncateAt.END);
        gc5Var.set(groupCallMessage);
        gc5Var.setAlpha(0.0f);
        this.a = c6Var;
        c6Var.addView(gc5Var);
    }

    @Override // mf3
    public final void a() {
        this.a.removeView(this.b);
    }
}
