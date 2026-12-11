// default package

import android.content.Context;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class c9b extends ye9 {
    public int g3;
    public final /* synthetic */ cab h3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c9b(cab cabVar, Context context) {
        super(context, null);
        this.h3 = cabVar;
    }

    @Override // ye9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        h9b h9bVar;
        super.onMeasure(i, i2);
        if (this.g3 != getMeasuredHeight() && (h9bVar = this.h3.X) != null) {
            h9bVar.f();
        }
        this.g3 = getMeasuredHeight();
    }
}
