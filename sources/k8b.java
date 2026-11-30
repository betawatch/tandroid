// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class k8b extends s6b {
    public final /* synthetic */ l8b P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k8b(l8b l8bVar, Context context, trb trbVar) {
        super(trbVar, context, false);
        this.P = l8bVar;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        p8b p8bVar = this.P.r;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(p8bVar.I1, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(p8bVar.I1, TLObject.FLAG_30));
    }
}
