// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class oka extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qka b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ oka(qka qkaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = qkaVar;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        qka qkaVar = this.b;
        switch (b) {
            case 0:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cm.M(qkaVar.d.e), TLObject.FLAG_30));
                break;
            default:
                uka ukaVar = qkaVar.d;
                int i3 = ukaVar.y.J;
                if (i3 >= ukaVar.r.getPaddingTop() && !ukaVar.V) {
                    i3 = 0;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30));
                break;
        }
    }
}
