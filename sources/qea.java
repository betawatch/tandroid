// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class qea extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sea b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qea(sea seaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = seaVar;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        sea seaVar = this.b;
        switch (b) {
            case 0:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(seaVar.d.e), TLObject.FLAG_30));
                break;
            default:
                wea weaVar = seaVar.d;
                int i3 = weaVar.y.J;
                if (i3 >= weaVar.r.getPaddingTop() && !weaVar.S) {
                    i3 = 0;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30));
                break;
        }
    }
}
