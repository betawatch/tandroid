// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class o59 extends l99 {
    public final /* synthetic */ w59 f3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o59(w59 w59Var, Context context, kqb kqbVar) {
        super(context, kqbVar);
        this.f3 = w59Var;
    }

    @Override // l99, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        w59 w59Var = this.f3;
        u47 u47Var = w59Var.K;
        if (u47Var != null) {
            u47Var.measure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0));
        }
        super.onMeasure(i, i2);
        w59Var.f();
    }
}
