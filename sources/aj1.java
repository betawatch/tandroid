// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class aj1 extends wc8 {
    public final /* synthetic */ bj1 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aj1(bj1 bj1Var, Context context, int i, long j, ayb aybVar) {
        super(i, j, aybVar, context);
        this.H = bj1Var;
    }

    @Override // wc8
    public final void b(int i, boolean z) {
        super.b(i, z);
        bj1 bj1Var = this.H;
        TextView textView = bj1Var.d;
        if (textView != null) {
            textView.setTextColor(bj1Var.b.h.getTextColor());
        }
    }
}
