// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class nd9 extends ch9 {
    public final /* synthetic */ vd9 i3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nd9(vd9 vd9Var, Context context, ule uleVar) {
        super(context, uleVar);
        this.i3 = vd9Var;
    }

    @Override // ch9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        vd9 vd9Var = this.i3;
        za7 za7Var = vd9Var.N;
        if (za7Var != null) {
            za7Var.measure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0));
        }
        super.onMeasure(i, i2);
        vd9Var.f();
    }
}
