// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class lk1 extends vj8 {
    public final /* synthetic */ mk1 K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lk1(mk1 mk1Var, Context context, int i, long j, bqd bqdVar) {
        super(i, j, bqdVar, context);
        this.K = mk1Var;
    }

    @Override // vj8
    public final void b(int i, boolean z) {
        super.b(i, z);
        mk1 mk1Var = this.K;
        TextView textView = mk1Var.d;
        if (textView != null) {
            textView.setTextColor(mk1Var.b.h.getTextColor());
        }
    }
}
