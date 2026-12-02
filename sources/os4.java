// default package

import android.text.TextUtils;
import org.telegram.messenger.voip.GroupCallMessage;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class os4 implements ug3 {
    public final b6 a;
    public final qd5 b;

    public os4(b6 b6Var, GroupCallMessage groupCallMessage) {
        qd5 qd5Var = new qd5(b6Var.getContext());
        this.b = qd5Var;
        qd5Var.setBackgroundColor(lo2.o(-16777216, 34));
        lva lvaVar = qd5Var.w;
        lvaVar.setMaxLines(1);
        lvaVar.setSingleLine(true);
        lvaVar.setEllipsize(TextUtils.TruncateAt.END);
        qd5Var.set(groupCallMessage);
        qd5Var.setAlpha(0.0f);
        this.a = b6Var;
        b6Var.addView(qd5Var);
    }

    @Override // ug3
    public final void a() {
        this.a.removeView(this.b);
    }
}
