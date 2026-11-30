// default package

import android.content.Context;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class k3b extends l99 {
    public int f3;
    public final /* synthetic */ k4b g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k3b(k4b k4bVar, Context context) {
        super(context, null);
        this.g3 = k4bVar;
    }

    @Override // l99, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        p3b p3bVar;
        super.onMeasure(i, i2);
        if (this.f3 != getMeasuredHeight() && (p3bVar = this.g3.X) != null) {
            p3bVar.f();
        }
        this.f3 = getMeasuredHeight();
    }
}
