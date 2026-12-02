// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
