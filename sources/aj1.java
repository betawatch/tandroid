// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class aj1 extends yc8 {
    public final /* synthetic */ bj1 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aj1(bj1 bj1Var, Context context, int i, long j, cyb cybVar) {
        super(i, j, cybVar, context);
        this.H = bj1Var;
    }

    @Override // yc8
    public final void b(int i, boolean z) {
        super.b(i, z);
        bj1 bj1Var = this.H;
        TextView textView = bj1Var.d;
        if (textView != null) {
            textView.setTextColor(bj1Var.b.h.getTextColor());
        }
    }
}
