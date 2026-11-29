// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class ktc extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ytc b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ktc(ytc ytcVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = ytcVar;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        ytc ytcVar = this.b;
        switch (b) {
            case 0:
                int size = View.MeasureSpec.getSize(i);
                ytcVar.a0.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, size - hm.L(24.0f)), TLObject.FLAG_30), 0);
                setMeasuredDimension(size, hm.L(36.0f) + ytcVar.a0.getMeasuredHeight());
                break;
            default:
                ytcVar.e.measure(i, 0);
                setMeasuredDimension(View.MeasureSpec.getSize(i), ytcVar.e.getMeasuredHeight());
                break;
        }
    }
}
