// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final class pvc extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dwc b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pvc(dwc dwcVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = dwcVar;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        dwc dwcVar = this.b;
        switch (b) {
            case 0:
                int size = View.MeasureSpec.getSize(i);
                dwcVar.f0.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, size - gl.M(24.0f)), TLObject.FLAG_30), 0);
                setMeasuredDimension(size, gl.M(36.0f) + dwcVar.f0.getMeasuredHeight());
                break;
            default:
                dwcVar.e.measure(i, 0);
                setMeasuredDimension(View.MeasureSpec.getSize(i), dwcVar.e.getMeasuredHeight());
                break;
        }
    }
}
