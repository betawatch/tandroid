// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class bl9 extends uo9 {
    public final /* synthetic */ jl9 i3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bl9(jl9 jl9Var, Context context, h8c h8cVar) {
        super(context, h8cVar);
        this.i3 = jl9Var;
    }

    @Override // uo9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        jl9 jl9Var = this.i3;
        bh7 bh7Var = jl9Var.N;
        if (bh7Var != null) {
            bh7Var.measure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0));
        }
        super.onMeasure(i, i2);
        jl9Var.f();
    }
}
