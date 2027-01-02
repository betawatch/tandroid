// default package

import android.content.Context;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class d2a extends m2a {
    public final /* synthetic */ e2a O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d2a(e2a e2aVar, Context context, ave aveVar) {
        super(context, aveVar);
        this.O = e2aVar;
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int M = pm.M(78.0f) + getMeasuredHeight();
        e2a e2aVar = this.O;
        e2aVar.j2 = M;
        e2aVar.i2.G();
    }
}
