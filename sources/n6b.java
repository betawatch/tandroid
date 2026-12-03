// default package

import android.content.Context;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class n6b extends lc9 {
    public int f3;
    public final /* synthetic */ o7b g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n6b(o7b o7bVar, Context context) {
        super(context, null);
        this.g3 = o7bVar;
    }

    @Override // lc9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        t6b t6bVar;
        super.onMeasure(i, i2);
        if (this.f3 != getMeasuredHeight() && (t6bVar = this.g3.X) != null) {
            t6bVar.f();
        }
        this.f3 = getMeasuredHeight();
    }
}
