// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class d7b extends m5b {
    public final /* synthetic */ e7b P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d7b(e7b e7bVar, Context context, kqb kqbVar) {
        super(kqbVar, context, false);
        this.P = e7bVar;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        i7b i7bVar = this.P.r;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(i7bVar.I1, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i7bVar.I1, TLObject.FLAG_30));
    }
}
