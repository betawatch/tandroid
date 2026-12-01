// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
