// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final class p8a extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r8a b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p8a(r8a r8aVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = r8aVar;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        r8a r8aVar = this.b;
        switch (b) {
            case 0:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(r8aVar.d.e), TLObject.FLAG_30));
                break;
            default:
                v8a v8aVar = r8aVar.d;
                int i3 = v8aVar.y.J;
                if (i3 >= v8aVar.r.getPaddingTop() && !v8aVar.S) {
                    i3 = 0;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30));
                break;
        }
    }
}
