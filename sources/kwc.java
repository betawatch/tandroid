// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class kwc extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ywc b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kwc(ywc ywcVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = ywcVar;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        ywc ywcVar = this.b;
        switch (b) {
            case 0:
                int size = View.MeasureSpec.getSize(i);
                ywcVar.f0.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, size - pl.M(24.0f)), TLObject.FLAG_30), 0);
                setMeasuredDimension(size, pl.M(36.0f) + ywcVar.f0.getMeasuredHeight());
                break;
            default:
                ywcVar.e.measure(i, 0);
                setMeasuredDimension(View.MeasureSpec.getSize(i), ywcVar.e.getMeasuredHeight());
                break;
        }
    }
}
