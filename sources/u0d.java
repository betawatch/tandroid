// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class u0d extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i1d b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u0d(i1d i1dVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = i1dVar;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        i1d i1dVar = this.b;
        switch (b) {
            case 0:
                int size = View.MeasureSpec.getSize(i);
                i1dVar.f0.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, size - bm.M(24.0f)), TLObject.FLAG_30), 0);
                setMeasuredDimension(size, bm.M(36.0f) + i1dVar.f0.getMeasuredHeight());
                break;
            default:
                i1dVar.e.measure(i, 0);
                setMeasuredDimension(View.MeasureSpec.getSize(i), i1dVar.e.getMeasuredHeight());
                break;
        }
    }
}
