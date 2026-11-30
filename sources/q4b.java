// default package

import android.content.Context;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class q4b extends ra9 {
    public int f3;
    public final /* synthetic */ q5b g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q4b(q5b q5bVar, Context context) {
        super(context, null);
        this.g3 = q5bVar;
    }

    @Override // ra9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        v4b v4bVar;
        super.onMeasure(i, i2);
        if (this.f3 != getMeasuredHeight() && (v4bVar = this.g3.X) != null) {
            v4bVar.f();
        }
        this.f3 = getMeasuredHeight();
    }
}
