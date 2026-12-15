// default package

import android.text.TextUtils;
import org.telegram.messenger.voip.GroupCallMessage;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class tt4 implements qh3 {
    public final b6 a;
    public final hg5 b;

    public tt4(b6 b6Var, GroupCallMessage groupCallMessage) {
        hg5 hg5Var = new hg5(b6Var.getContext());
        this.b = hg5Var;
        hg5Var.setBackgroundColor(hp2.o(-16777216, 34));
        lza lzaVar = hg5Var.w;
        lzaVar.setMaxLines(1);
        lzaVar.setSingleLine(true);
        lzaVar.setEllipsize(TextUtils.TruncateAt.END);
        hg5Var.set(groupCallMessage);
        hg5Var.setAlpha(0.0f);
        this.a = b6Var;
        b6Var.addView(hg5Var);
    }

    @Override // qh3
    public final void a() {
        this.a.removeView(this.b);
    }
}
