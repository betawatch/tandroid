// default package

import android.content.Context;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class iaa extends saa {
    public final /* synthetic */ jaa L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iaa(jaa jaaVar, Context context, ewb ewbVar) {
        super(context, ewbVar);
        this.L = jaaVar;
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int M = am.M(78.0f) + getMeasuredHeight();
        jaa jaaVar = this.L;
        jaaVar.g2 = M;
        jaaVar.f2.G();
    }
}
