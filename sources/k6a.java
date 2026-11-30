// default package

import android.content.Context;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class k6a extends t6a {
    public final /* synthetic */ l6a L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k6a(l6a l6aVar, Context context, trb trbVar) {
        super(context, trbVar);
        this.L = l6aVar;
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int M = hl.M(78.0f) + getMeasuredHeight();
        l6a l6aVar = this.L;
        l6aVar.k2 = M;
        l6aVar.j2.G();
    }
}
