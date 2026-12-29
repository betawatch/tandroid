// default package

import android.text.TextUtils;
import org.telegram.messenger.voip.GroupCallMessage;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ou4 implements hi3 {
    public final a6 a;
    public final zg5 b;

    public ou4(a6 a6Var, GroupCallMessage groupCallMessage) {
        zg5 zg5Var = new zg5(a6Var.getContext());
        this.b = zg5Var;
        zg5Var.setBackgroundColor(so2.p(-16777216, 34));
        qza qzaVar = zg5Var.w;
        qzaVar.setMaxLines(1);
        qzaVar.setSingleLine(true);
        qzaVar.setEllipsize(TextUtils.TruncateAt.END);
        zg5Var.set(groupCallMessage);
        zg5Var.setAlpha(0.0f);
        this.a = a6Var;
        a6Var.addView(zg5Var);
    }

    @Override // hi3
    public final void a() {
        this.a.removeView(this.b);
    }
}
