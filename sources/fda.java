// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class fda extends ch9 implements dgb {
    public final /* synthetic */ wda i3;
    public final /* synthetic */ wda j3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fda(wda wdaVar, Context context, y73 y73Var) {
        super(context, y73Var);
        this.j3 = wdaVar;
        this.i3 = wdaVar;
    }

    @Override // dgb
    public final void b(int[] iArr) {
        iArr[0] = nm.M(this.i3.e);
        iArr[1] = getMeasuredHeight();
    }

    @Override // ch9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        this.j3.n = View.MeasureSpec.getSize(i2);
        super.onMeasure(i, i2);
    }
}
