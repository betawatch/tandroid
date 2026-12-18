// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class hj9 extends bn9 {
    public final /* synthetic */ pj9 j3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hj9(pj9 pj9Var, Context context, f6c f6cVar) {
        super(context, f6cVar);
        this.j3 = pj9Var;
    }

    @Override // bn9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        pj9 pj9Var = this.j3;
        of7 of7Var = pj9Var.N;
        if (of7Var != null) {
            of7Var.measure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0));
        }
        super.onMeasure(i, i2);
        pj9Var.f();
    }
}
