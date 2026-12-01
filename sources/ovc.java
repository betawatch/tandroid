// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class ovc extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cwc b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ovc(cwc cwcVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = cwcVar;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        cwc cwcVar = this.b;
        switch (b) {
            case 0:
                int size = View.MeasureSpec.getSize(i);
                cwcVar.f0.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, size - gl.M(24.0f)), TLObject.FLAG_30), 0);
                setMeasuredDimension(size, gl.M(36.0f) + cwcVar.f0.getMeasuredHeight());
                break;
            default:
                cwcVar.e.measure(i, 0);
                setMeasuredDimension(View.MeasureSpec.getSize(i), cwcVar.e.getMeasuredHeight());
                break;
        }
    }
}
