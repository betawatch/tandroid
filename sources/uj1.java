// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class uj1 extends oj8 {
    public final /* synthetic */ vj1 K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uj1(vj1 vj1Var, Context context, int i, long j, f6c f6cVar) {
        super(i, j, f6cVar, context);
        this.K = vj1Var;
    }

    @Override // oj8
    public final void b(int i, boolean z) {
        super.b(i, z);
        vj1 vj1Var = this.K;
        TextView textView = vj1Var.d;
        if (textView != null) {
            textView.setTextColor(vj1Var.b.h.getTextColor());
        }
    }
}
