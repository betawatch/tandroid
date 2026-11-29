// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class oi1 extends n68 {
    public final /* synthetic */ pi1 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oi1(pi1 pi1Var, Context context, int i, long j, wqb wqbVar) {
        super(i, j, wqbVar, context);
        this.H = pi1Var;
    }

    @Override // n68
    public final void b(int i, boolean z) {
        super.b(i, z);
        pi1 pi1Var = this.H;
        TextView textView = pi1Var.d;
        if (textView != null) {
            textView.setTextColor(pi1Var.b.h.getTextColor());
        }
    }
}
