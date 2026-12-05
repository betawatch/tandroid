// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class pi1 extends na8 {
    public final /* synthetic */ qi1 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pi1(qi1 qi1Var, Context context, int i, long j, hvb hvbVar) {
        super(i, j, hvbVar, context);
        this.H = qi1Var;
    }

    @Override // na8
    public final void b(int i, boolean z) {
        super.b(i, z);
        qi1 qi1Var = this.H;
        TextView textView = qi1Var.d;
        if (textView != null) {
            textView.setTextColor(qi1Var.b.h.getTextColor());
        }
    }
}
