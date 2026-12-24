// default package

import android.content.Context;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class oda extends xda {
    public final /* synthetic */ pda L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oda(pda pdaVar, Context context, k0c k0cVar) {
        super(context, k0cVar);
        this.L = pdaVar;
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int M = bm.M(78.0f) + getMeasuredHeight();
        pda pdaVar = this.L;
        pdaVar.g2 = M;
        pdaVar.f2.G();
    }
}
