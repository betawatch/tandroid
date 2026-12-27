// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class nka extends pn9 implements tob {
    public final /* synthetic */ ela i3;
    public final /* synthetic */ ela j3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nka(ela elaVar, Context context, ta3 ta3Var) {
        super(context, ta3Var);
        this.j3 = elaVar;
        this.i3 = elaVar;
    }

    @Override // tob
    public final void b(int[] iArr) {
        iArr[0] = an.M(this.i3.e);
        iArr[1] = getMeasuredHeight();
    }

    @Override // pn9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        this.j3.n = View.MeasureSpec.getSize(i2);
        super.onMeasure(i, i2);
    }
}
