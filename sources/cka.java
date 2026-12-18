// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class cka extends bn9 implements bob {
    public final /* synthetic */ uka j3;
    public final /* synthetic */ uka k3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cka(uka ukaVar, Context context, y93 y93Var) {
        super(context, y93Var);
        this.k3 = ukaVar;
        this.j3 = ukaVar;
    }

    @Override // bob
    public final void b(int[] iArr) {
        iArr[0] = cm.M(this.j3.e);
        iArr[1] = getMeasuredHeight();
    }

    @Override // bn9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        this.k3.n = View.MeasureSpec.getSize(i2);
        super.onMeasure(i, i2);
    }
}
