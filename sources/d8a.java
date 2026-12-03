// default package

import android.content.Context;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
        int M = ol.M(78.0f) + getMeasuredHeight();
        e8a e8aVar = this.L;
        e8aVar.g2 = M;
        e8aVar.f2.G();
    }
}
