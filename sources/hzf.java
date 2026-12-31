// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class hzf extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wzf b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hzf(wzf wzfVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = wzfVar;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        wzf wzfVar = this.b;
        switch (b) {
            case 0:
                int size = View.MeasureSpec.getSize(i);
                wzfVar.i0.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, size - pm.M(24.0f)), TLObject.FLAG_30), 0);
                setMeasuredDimension(size, pm.M(36.0f) + wzfVar.i0.getMeasuredHeight());
                break;
            default:
                wzfVar.e.measure(i, 0);
                setMeasuredDimension(View.MeasureSpec.getSize(i), wzfVar.e.getMeasuredHeight());
                break;
        }
    }
}
