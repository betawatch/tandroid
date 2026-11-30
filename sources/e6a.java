// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class e6a extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g6a b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e6a(g6a g6aVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = g6aVar;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        g6a g6aVar = this.b;
        switch (b) {
            case 0:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(g6aVar.d.e), TLObject.FLAG_30));
                break;
            default:
                k6a k6aVar = g6aVar.d;
                int i3 = k6aVar.y.J;
                if (i3 >= k6aVar.r.getPaddingTop() && !k6aVar.S) {
                    i3 = 0;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30));
                break;
        }
    }
}
