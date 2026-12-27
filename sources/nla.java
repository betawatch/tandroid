// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class nla extends oo9 implements tpb {
    public final /* synthetic */ ema i3;
    public final /* synthetic */ ema j3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nla(ema emaVar, Context context, ua3 ua3Var) {
        super(context, ua3Var);
        this.j3 = emaVar;
        this.i3 = emaVar;
    }

    @Override // tpb
    public final void b(int[] iArr) {
        iArr[0] = an.M(this.i3.e);
        iArr[1] = getMeasuredHeight();
    }

    @Override // oo9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        this.j3.n = View.MeasureSpec.getSize(i2);
        super.onMeasure(i, i2);
    }
}
