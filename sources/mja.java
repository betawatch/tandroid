// default package

import android.content.Context;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class mja extends vja {
    public final /* synthetic */ nja O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mja(nja njaVar, Context context, f6c f6cVar) {
        super(context, f6cVar);
        this.O = njaVar;
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int M = cm.M(78.0f) + getMeasuredHeight();
        nja njaVar = this.O;
        njaVar.j2 = M;
        njaVar.i2.G();
    }
}
