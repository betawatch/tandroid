// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class u69 extends ra9 {
    public final /* synthetic */ c79 f3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u69(c79 c79Var, Context context, trb trbVar) {
        super(context, trbVar);
        this.f3 = c79Var;
    }

    @Override // ra9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        c79 c79Var = this.f3;
        w57 w57Var = c79Var.K;
        if (w57Var != null) {
            w57Var.measure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0));
        }
        super.onMeasure(i, i2);
        c79Var.f();
    }
}
