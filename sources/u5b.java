// default package

import android.content.Context;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class u5b extends tb9 {
    public int f3;
    public final /* synthetic */ v6b g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u5b(v6b v6bVar, Context context) {
        super(context, null);
        this.g3 = v6bVar;
    }

    @Override // tb9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        a6b a6bVar;
        super.onMeasure(i, i2);
        if (this.f3 != getMeasuredHeight() && (a6bVar = this.g3.X) != null) {
            a6bVar.f();
        }
        this.f3 = getMeasuredHeight();
    }
}
