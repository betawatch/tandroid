// default package

import android.text.TextUtils;
import org.telegram.messenger.voip.GroupCallMessage;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class my4 implements cl3 {
    public final b6 a;
    public final zl5 b;

    public my4(b6 b6Var, GroupCallMessage groupCallMessage) {
        zl5 zl5Var = new zl5(b6Var.getContext());
        this.b = zl5Var;
        zl5Var.setBackgroundColor(fr2.p(-16777216, 34));
        y7b y7bVar = zl5Var.w;
        y7bVar.setMaxLines(1);
        y7bVar.setSingleLine(true);
        y7bVar.setEllipsize(TextUtils.TruncateAt.END);
        zl5Var.set(groupCallMessage);
        zl5Var.setAlpha(0.0f);
        this.a = b6Var;
        b6Var.addView(zl5Var);
    }

    @Override // cl3
    public final void a() {
        this.a.removeView(this.b);
    }
}
