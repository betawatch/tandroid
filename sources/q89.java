// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class q89 extends mc9 {
    public final /* synthetic */ y89 f3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q89(y89 y89Var, Context context, stb stbVar) {
        super(context, stbVar);
        this.f3 = y89Var;
    }

    @Override // mc9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        y89 y89Var = this.f3;
        o77 o77Var = y89Var.K;
        if (o77Var != null) {
            o77Var.measure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0));
        }
        super.onMeasure(i, i2);
        y89Var.f();
    }
}
