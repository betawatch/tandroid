// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class bj1 extends rc8 {
    public final /* synthetic */ cj1 K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bj1(cj1 cj1Var, Context context, int i, long j, wie wieVar) {
        super(i, j, wieVar, context);
        this.K = cj1Var;
    }

    @Override // rc8
    public final void b(int i, boolean z) {
        super.b(i, z);
        cj1 cj1Var = this.K;
        TextView textView = cj1Var.d;
        if (textView != null) {
            textView.setTextColor(cj1Var.b.h.getTextColor());
        }
    }
}
