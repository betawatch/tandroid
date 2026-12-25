// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class bk9 extends un9 {
    public final /* synthetic */ jk9 i3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bk9(jk9 jk9Var, Context context, z6c z6cVar) {
        super(context, z6cVar);
        this.i3 = jk9Var;
    }

    @Override // un9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        jk9 jk9Var = this.i3;
        mg7 mg7Var = jk9Var.N;
        if (mg7Var != null) {
            mg7Var.measure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0));
        }
        super.onMeasure(i, i2);
        jk9Var.f();
    }
}
