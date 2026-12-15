// default package

import android.content.Context;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class pab extends ag9 {
    public int g3;
    public final /* synthetic */ pbb h3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pab(pbb pbbVar, Context context) {
        super(context, null);
        this.h3 = pbbVar;
    }

    @Override // ag9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        uab uabVar;
        super.onMeasure(i, i2);
        if (this.g3 != getMeasuredHeight() && (uabVar = this.h3.X) != null) {
            uabVar.f();
        }
        this.g3 = getMeasuredHeight();
    }
}
