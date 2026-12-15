// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class aj1 extends sc8 {
    public final /* synthetic */ bj1 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aj1(bj1 bj1Var, Context context, int i, long j, rxb rxbVar) {
        super(i, j, rxbVar, context);
        this.H = bj1Var;
    }

    @Override // sc8
    public final void b(int i, boolean z) {
        super.b(i, z);
        bj1 bj1Var = this.H;
        TextView textView = bj1Var.d;
        if (textView != null) {
            textView.setTextColor(bj1Var.b.h.getTextColor());
        }
    }
}
