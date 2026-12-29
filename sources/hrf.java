// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class hrf extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wrf b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hrf(wrf wrfVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = wrfVar;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        wrf wrfVar = this.b;
        switch (b) {
            case 0:
                int size = View.MeasureSpec.getSize(i);
                wrfVar.i0.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, size - nm.M(24.0f)), TLObject.FLAG_30), 0);
                setMeasuredDimension(size, nm.M(36.0f) + wrfVar.i0.getMeasuredHeight());
                break;
            default:
                wrfVar.e.measure(i, 0);
                setMeasuredDimension(View.MeasureSpec.getSize(i), wrfVar.e.getMeasuredHeight());
                break;
        }
    }
}
