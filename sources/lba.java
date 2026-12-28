// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class lba extends kf9 implements jeb {
    public final /* synthetic */ cca i3;
    public final /* synthetic */ cca j3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lba(cca ccaVar, Context context, x73 x73Var) {
        super(context, x73Var);
        this.j3 = ccaVar;
        this.i3 = ccaVar;
    }

    @Override // jeb
    public final void b(int[] iArr) {
        iArr[0] = nm.M(this.i3.e);
        iArr[1] = getMeasuredHeight();
    }

    @Override // kf9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        this.j3.n = View.MeasureSpec.getSize(i2);
        super.onMeasure(i, i2);
    }
}
