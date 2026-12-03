// default package

import android.content.Context;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class c8a extends l8a {
    public final /* synthetic */ d8a L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c8a(d8a d8aVar, Context context, rtb rtbVar) {
        super(context, rtbVar);
        this.L = d8aVar;
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int M = ol.M(78.0f) + getMeasuredHeight();
        d8a d8aVar = this.L;
        d8aVar.g2 = M;
        d8aVar.f2.G();
    }
}
