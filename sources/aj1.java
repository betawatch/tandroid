// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class aj1 extends vc8 {
    public final /* synthetic */ bj1 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aj1(bj1 bj1Var, Context context, int i, long j, yxb yxbVar) {
        super(i, j, yxbVar, context);
        this.H = bj1Var;
    }

    @Override // vc8
    public final void b(int i, boolean z) {
        super.b(i, z);
        bj1 bj1Var = this.H;
        TextView textView = bj1Var.d;
        if (textView != null) {
            textView.setTextColor(bj1Var.b.h.getTextColor());
        }
    }
}
