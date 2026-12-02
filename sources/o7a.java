// default package

import android.content.Context;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class o7a extends x7a {
    public final /* synthetic */ p7a L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o7a(p7a p7aVar, Context context, atb atbVar) {
        super(context, atbVar);
        this.L = p7aVar;
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int M = gl.M(78.0f) + getMeasuredHeight();
        p7a p7aVar = this.L;
        p7aVar.g2 = M;
        p7aVar.f2.G();
    }
}
