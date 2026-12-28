// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class nnf extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cof b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nnf(cof cofVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = cofVar;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        cof cofVar = this.b;
        switch (b) {
            case 0:
                int size = View.MeasureSpec.getSize(i);
                cofVar.i0.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, size - nm.M(24.0f)), TLObject.FLAG_30), 0);
                setMeasuredDimension(size, nm.M(36.0f) + cofVar.i0.getMeasuredHeight());
                break;
            default:
                cofVar.e.measure(i, 0);
                setMeasuredDimension(View.MeasureSpec.getSize(i), cofVar.e.getMeasuredHeight());
                break;
        }
    }
}
