// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class qh1 extends l78 {
    public final /* synthetic */ rh1 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qh1(rh1 rh1Var, Context context, int i, long j, trb trbVar) {
        super(i, j, trbVar, context);
        this.H = rh1Var;
    }

    @Override // l78
    public final void b(int i, boolean z) {
        super.b(i, z);
        rh1 rh1Var = this.H;
        TextView textView = rh1Var.d;
        if (textView != null) {
            textView.setTextColor(rh1Var.b.h.getTextColor());
        }
    }
}
