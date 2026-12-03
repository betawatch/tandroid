// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class d9a extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f9a b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d9a(f9a f9aVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = f9aVar;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        f9a f9aVar = this.b;
        switch (b) {
            case 0:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ol.M(f9aVar.d.e), TLObject.FLAG_30));
                break;
            default:
                j9a j9aVar = f9aVar.d;
                int i3 = j9aVar.y.J;
                if (i3 >= j9aVar.r.getPaddingTop() && !j9aVar.S) {
                    i3 = 0;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30));
                break;
        }
    }
}
