// default package

import android.content.Context;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class rba extends aca {
    public final /* synthetic */ sba L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rba(sba sbaVar, Context context, ayb aybVar) {
        super(context, aybVar);
        this.L = sbaVar;
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int M = bm.M(78.0f) + getMeasuredHeight();
        sba sbaVar = this.L;
        sbaVar.g2 = M;
        sbaVar.f2.G();
    }
}
