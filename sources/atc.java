// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class atc extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ otc b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ atc(otc otcVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = otcVar;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        otc otcVar = this.b;
        switch (b) {
            case 0:
                int size = View.MeasureSpec.getSize(i);
                otcVar.a0.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, size - gl.M(24.0f)), TLObject.FLAG_30), 0);
                setMeasuredDimension(size, gl.M(36.0f) + otcVar.a0.getMeasuredHeight());
                break;
            default:
                otcVar.e.measure(i, 0);
                setMeasuredDimension(View.MeasureSpec.getSize(i), otcVar.e.getMeasuredHeight());
                break;
        }
    }
}
