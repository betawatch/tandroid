// default package

import android.content.Context;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class k5a extends t5a {
    public final /* synthetic */ l5a L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k5a(l5a l5aVar, Context context, wqb wqbVar) {
        super(context, wqbVar);
        this.L = l5aVar;
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int L = hm.L(78.0f) + getMeasuredHeight();
        l5a l5aVar = this.L;
        l5aVar.k2 = L;
        l5aVar.j2.G();
    }
}
