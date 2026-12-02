// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class ci1 extends p88 {
    public final /* synthetic */ di1 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ci1(di1 di1Var, Context context, int i, long j, atb atbVar) {
        super(i, j, atbVar, context);
        this.H = di1Var;
    }

    @Override // p88
    public final void b(int i, boolean z) {
        super.b(i, z);
        di1 di1Var = this.H;
        TextView textView = di1Var.d;
        if (textView != null) {
            textView.setTextColor(di1Var.b.h.getTextColor());
        }
    }
}
