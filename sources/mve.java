// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class mve extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bwe b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mve(bwe bweVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = bweVar;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        bwe bweVar = this.b;
        switch (b) {
            case 0:
                int size = View.MeasureSpec.getSize(i);
                bweVar.i0.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, size - an.M(24.0f)), TLObject.FLAG_30), 0);
                setMeasuredDimension(size, an.M(36.0f) + bweVar.i0.getMeasuredHeight());
                break;
            default:
                bweVar.e.measure(i, 0);
                setMeasuredDimension(View.MeasureSpec.getSize(i), bweVar.e.getMeasuredHeight());
                break;
        }
    }
}
