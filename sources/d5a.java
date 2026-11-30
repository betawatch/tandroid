// default package

import android.content.Context;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class d5a extends m5a {
    public final /* synthetic */ e5a L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d5a(e5a e5aVar, Context context, kqb kqbVar) {
        super(context, kqbVar);
        this.L = e5aVar;
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int M = gl.M(78.0f) + getMeasuredHeight();
        e5a e5aVar = this.L;
        e5aVar.k2 = M;
        e5aVar.j2.G();
    }
}
