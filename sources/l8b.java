// default package

import android.content.Context;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class l8b extends ce9 {
    public int g3;
    public final /* synthetic */ l9b h3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l8b(l9b l9bVar, Context context) {
        super(context, null);
        this.h3 = l9bVar;
    }

    @Override // ce9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        q8b q8bVar;
        super.onMeasure(i, i2);
        if (this.g3 != getMeasuredHeight() && (q8bVar = this.h3.X) != null) {
            q8bVar.f();
        }
        this.g3 = getMeasuredHeight();
    }
}
