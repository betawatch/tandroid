// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class uca extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wca b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uca(wca wcaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = wcaVar;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        wca wcaVar = this.b;
        switch (b) {
            case 0:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(wcaVar.d.e), TLObject.FLAG_30));
                break;
            default:
                ada adaVar = wcaVar.d;
                int i3 = adaVar.y.J;
                if (i3 >= adaVar.r.getPaddingTop() && !adaVar.S) {
                    i3 = 0;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30));
                break;
        }
    }
}
