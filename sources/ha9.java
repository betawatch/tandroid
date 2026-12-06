// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ha9 extends ce9 {
    public final /* synthetic */ pa9 g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ha9(pa9 pa9Var, Context context, nvb nvbVar) {
        super(context, nvbVar);
        this.g3 = pa9Var;
    }

    @Override // ce9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        pa9 pa9Var = this.g3;
        f87 f87Var = pa9Var.K;
        if (f87Var != null) {
            f87Var.measure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0));
        }
        super.onMeasure(i, i2);
        pa9Var.f();
    }
}
