// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
        p77 p77Var = y89Var.K;
        if (p77Var != null) {
            p77Var.measure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0));
        }
        super.onMeasure(i, i2);
        y89Var.f();
    }
}
