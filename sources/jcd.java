// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class jcd extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ycd b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jcd(ycd ycdVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = ycdVar;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        ycd ycdVar = this.b;
        switch (b) {
            case 0:
                int size = View.MeasureSpec.getSize(i);
                ycdVar.i0.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, size - cn.M(24.0f)), TLObject.FLAG_30), 0);
                setMeasuredDimension(size, cn.M(36.0f) + ycdVar.i0.getMeasuredHeight());
                break;
            default:
                ycdVar.e.measure(i, 0);
                setMeasuredDimension(View.MeasureSpec.getSize(i), ycdVar.e.getMeasuredHeight());
                break;
        }
    }
}
