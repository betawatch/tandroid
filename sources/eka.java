// default package

import android.content.Context;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class eka extends nka {
    public final /* synthetic */ fka O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eka(fka fkaVar, Context context, z6c z6cVar) {
        super(context, z6cVar);
        this.O = fkaVar;
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int M = cn.M(78.0f) + getMeasuredHeight();
        fka fkaVar = this.O;
        fkaVar.j2 = M;
        fkaVar.i2.G();
    }
}
