// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class jwc extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xwc b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jwc(xwc xwcVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = xwcVar;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        xwc xwcVar = this.b;
        switch (b) {
            case 0:
                int size = View.MeasureSpec.getSize(i);
                xwcVar.f0.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, size - ol.M(24.0f)), TLObject.FLAG_30), 0);
                setMeasuredDimension(size, ol.M(36.0f) + xwcVar.f0.getMeasuredHeight());
                break;
            default:
                xwcVar.e.measure(i, 0);
                setMeasuredDimension(View.MeasureSpec.getSize(i), xwcVar.e.getMeasuredHeight());
                break;
        }
    }
}
