// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class l0d extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z0d b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l0d(z0d z0dVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = z0dVar;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        z0d z0dVar = this.b;
        switch (b) {
            case 0:
                int size = View.MeasureSpec.getSize(i);
                z0dVar.f0.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, size - bm.M(24.0f)), TLObject.FLAG_30), 0);
                setMeasuredDimension(size, bm.M(36.0f) + z0dVar.f0.getMeasuredHeight());
                break;
            default:
                z0dVar.e.measure(i, 0);
                setMeasuredDimension(View.MeasureSpec.getSize(i), z0dVar.e.getMeasuredHeight());
                break;
        }
    }
}
