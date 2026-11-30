// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class qh1 extends e68 {
    public final /* synthetic */ rh1 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qh1(rh1 rh1Var, Context context, int i, long j, kqb kqbVar) {
        super(i, j, kqbVar, context);
        this.H = rh1Var;
    }

    @Override // e68
    public final void b(int i, boolean z) {
        super.b(i, z);
        rh1 rh1Var = this.H;
        TextView textView = rh1Var.d;
        if (textView != null) {
            textView.setTextColor(rh1Var.b.h.getTextColor());
        }
    }
}
