// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class kba extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mba b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kba(mba mbaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = mbaVar;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        mba mbaVar = this.b;
        switch (b) {
            case 0:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(am.M(mbaVar.d.e), TLObject.FLAG_30));
                break;
            default:
                qba qbaVar = mbaVar.d;
                int i3 = qbaVar.y.J;
                if (i3 >= qbaVar.r.getPaddingTop() && !qbaVar.S) {
                    i3 = 0;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30));
                break;
        }
    }
}
