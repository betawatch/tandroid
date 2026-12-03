// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class e9a extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g9a b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e9a(g9a g9aVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = g9aVar;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        g9a g9aVar = this.b;
        switch (b) {
            case 0:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pl.M(g9aVar.d.e), TLObject.FLAG_30));
                break;
            default:
                k9a k9aVar = g9aVar.d;
                int i3 = k9aVar.y.J;
                if (i3 >= k9aVar.r.getPaddingTop() && !k9aVar.S) {
                    i3 = 0;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30));
                break;
        }
    }
}
