// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class o9b extends x7b {
    public final /* synthetic */ p9b P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o9b(p9b p9bVar, Context context, ysb ysbVar) {
        super(ysbVar, context, false);
        this.P = p9bVar;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        t9b t9bVar = this.P.r;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(t9bVar.E1, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(t9bVar.E1, TLObject.FLAG_30));
    }
}
