// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class udd extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ied b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ udd(ied iedVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = iedVar;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        ied iedVar = this.b;
        switch (b) {
            case 0:
                int size = View.MeasureSpec.getSize(i);
                iedVar.i0.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, size - cn.M(24.0f)), TLObject.FLAG_30), 0);
                setMeasuredDimension(size, cn.M(36.0f) + iedVar.i0.getMeasuredHeight());
                break;
            default:
                iedVar.e.measure(i, 0);
                setMeasuredDimension(View.MeasureSpec.getSize(i), iedVar.e.getMeasuredHeight());
                break;
        }
    }
}
