// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class mk1 extends wk8 {
    public final /* synthetic */ nk1 K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mk1(nk1 nk1Var, Context context, int i, long j, krd krdVar) {
        super(i, j, krdVar, context);
        this.K = nk1Var;
    }

    @Override // wk8
    public final void b(int i, boolean z) {
        super.b(i, z);
        nk1 nk1Var = this.K;
        TextView textView = nk1Var.d;
        if (textView != null) {
            textView.setTextColor(nk1Var.b.h.getTextColor());
        }
    }
}
