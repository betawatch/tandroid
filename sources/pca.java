// default package

import android.content.Context;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class pca extends yca {
    public final /* synthetic */ qca O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pca(qca qcaVar, Context context, ule uleVar) {
        super(context, uleVar);
        this.O = qcaVar;
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int M = nm.M(78.0f) + getMeasuredHeight();
        qca qcaVar = this.O;
        qcaVar.j2 = M;
        qcaVar.i2.G();
    }
}
