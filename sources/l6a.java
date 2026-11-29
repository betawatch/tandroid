// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class l6a extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n6a b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l6a(n6a n6aVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = n6aVar;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        n6a n6aVar = this.b;
        switch (b) {
            case 0:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hm.L(n6aVar.d.e), TLObject.FLAG_30));
                break;
            default:
                r6a r6aVar = n6aVar.d;
                int i3 = r6aVar.y.J;
                if (i3 >= r6aVar.r.getPaddingTop() && !r6aVar.S) {
                    i3 = 0;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30));
                break;
        }
    }
}
