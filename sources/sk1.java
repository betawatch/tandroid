// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class sk1 extends bl8 {
    public final /* synthetic */ tk1 K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sk1(tk1 tk1Var, Context context, int i, long j, h8c h8cVar) {
        super(i, j, h8cVar, context);
        this.K = tk1Var;
    }

    @Override // bl8
    public final void b(int i, boolean z) {
        super.b(i, z);
        tk1 tk1Var = this.K;
        TextView textView = tk1Var.d;
        if (textView != null) {
            textView.setTextColor(tk1Var.b.h.getTextColor());
        }
    }
}
