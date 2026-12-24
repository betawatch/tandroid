// default package

import android.content.Context;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class fla extends ola {
    public final /* synthetic */ gla O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fla(gla glaVar, Context context, h8c h8cVar) {
        super(context, h8cVar);
        this.O = glaVar;
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int M = cn.M(78.0f) + getMeasuredHeight();
        gla glaVar = this.O;
        glaVar.j2 = M;
        glaVar.i2.G();
    }
}
