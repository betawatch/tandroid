// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ci1 extends o88 {
    public final /* synthetic */ di1 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ci1(di1 di1Var, Context context, int i, long j, ysb ysbVar) {
        super(i, j, ysbVar, context);
        this.H = di1Var;
    }

    @Override // o88
    public final void b(int i, boolean z) {
        super.b(i, z);
        di1 di1Var = this.H;
        TextView textView = di1Var.d;
        if (textView != null) {
            textView.setTextColor(di1Var.b.h.getTextColor());
        }
    }
}
