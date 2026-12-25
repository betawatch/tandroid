// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class qk1 extends ak8 {
    public final /* synthetic */ rk1 K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qk1(rk1 rk1Var, Context context, int i, long j, z6c z6cVar) {
        super(i, j, z6cVar, context);
        this.K = rk1Var;
    }

    @Override // ak8
    public final void b(int i, boolean z) {
        super.b(i, z);
        rk1 rk1Var = this.K;
        TextView textView = rk1Var.d;
        if (textView != null) {
            textView.setTextColor(rk1Var.b.h.getTextColor());
        }
    }
}
