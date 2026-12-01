// default package

import android.content.Context;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class n7a extends w7a {
    public final /* synthetic */ o7a L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n7a(o7a o7aVar, Context context, ysb ysbVar) {
        super(context, ysbVar);
        this.L = o7aVar;
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int M = gl.M(78.0f) + getMeasuredHeight();
        o7a o7aVar = this.L;
        o7aVar.g2 = M;
        o7aVar.f2.G();
    }
}
