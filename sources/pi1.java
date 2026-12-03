// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class pi1 extends e98 {
    public final /* synthetic */ qi1 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pi1(qi1 qi1Var, Context context, int i, long j, rtb rtbVar) {
        super(i, j, rtbVar, context);
        this.H = qi1Var;
    }

    @Override // e98
    public final void b(int i, boolean z) {
        super.b(i, z);
        qi1 qi1Var = this.H;
        TextView textView = qi1Var.d;
        if (textView != null) {
            textView.setTextColor(qi1Var.b.h.getTextColor());
        }
    }
}
