// default package

import android.content.Context;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class d8a extends m8a {
    public final /* synthetic */ e8a L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d8a(e8a e8aVar, Context context, stb stbVar) {
        super(context, stbVar);
        this.L = e8aVar;
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int M = pl.M(78.0f) + getMeasuredHeight();
        e8a e8aVar = this.L;
        e8aVar.g2 = M;
        e8aVar.f2.G();
    }
}
