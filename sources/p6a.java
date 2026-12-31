// default package

import android.content.Context;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class p6a extends y6a {
    public final /* synthetic */ q6a O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p6a(q6a q6aVar, Context context, wue wueVar) {
        super(context, wueVar);
        this.O = q6aVar;
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int M = pm.M(78.0f) + getMeasuredHeight();
        q6a q6aVar = this.O;
        q6aVar.j2 = M;
        q6aVar.i2.G();
    }
}
