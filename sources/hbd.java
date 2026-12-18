// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class hbd extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vbd b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hbd(vbd vbdVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = vbdVar;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        vbd vbdVar = this.b;
        switch (b) {
            case 0:
                int size = View.MeasureSpec.getSize(i);
                vbdVar.i0.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, size - cm.M(24.0f)), TLObject.FLAG_30), 0);
                setMeasuredDimension(size, cm.M(36.0f) + vbdVar.i0.getMeasuredHeight());
                break;
            default:
                vbdVar.e.measure(i, 0);
                setMeasuredDimension(View.MeasureSpec.getSize(i), vbdVar.e.getMeasuredHeight());
                break;
        }
    }
}
