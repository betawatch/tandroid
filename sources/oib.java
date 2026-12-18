// default package

import android.content.Context;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class oib extends bn9 {
    public int j3;
    public final /* synthetic */ njb k3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oib(njb njbVar, Context context) {
        super(context, null);
        this.k3 = njbVar;
    }

    @Override // bn9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        tib tibVar;
        super.onMeasure(i, i2);
        if (this.j3 != getMeasuredHeight() && (tibVar = this.k3.a0) != null) {
            tibVar.f();
        }
        this.j3 = getMeasuredHeight();
    }
}
