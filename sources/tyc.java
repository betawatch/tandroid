// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class tyc extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hzc b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tyc(hzc hzcVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = hzcVar;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        hzc hzcVar = this.b;
        switch (b) {
            case 0:
                int size = View.MeasureSpec.getSize(i);
                hzcVar.f0.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, size - am.M(24.0f)), TLObject.FLAG_30), 0);
                setMeasuredDimension(size, am.M(36.0f) + hzcVar.f0.getMeasuredHeight());
                break;
            default:
                hzcVar.e.measure(i, 0);
                setMeasuredDimension(View.MeasureSpec.getSize(i), hzcVar.e.getMeasuredHeight());
                break;
        }
    }
}
