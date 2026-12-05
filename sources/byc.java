// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class byc extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pyc b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ byc(pyc pycVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = pycVar;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        pyc pycVar = this.b;
        switch (b) {
            case 0:
                int size = View.MeasureSpec.getSize(i);
                pycVar.f0.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, size - pl.M(24.0f)), TLObject.FLAG_30), 0);
                setMeasuredDimension(size, pl.M(36.0f) + pycVar.f0.getMeasuredHeight());
                break;
            default:
                pycVar.e.measure(i, 0);
                setMeasuredDimension(View.MeasureSpec.getSize(i), pycVar.e.getMeasuredHeight());
                break;
        }
    }
}
