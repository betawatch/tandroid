// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class qda extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sda b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qda(sda sdaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = sdaVar;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        sda sdaVar = this.b;
        switch (b) {
            case 0:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(sdaVar.d.e), TLObject.FLAG_30));
                break;
            default:
                wda wdaVar = sdaVar.d;
                int i3 = wdaVar.y.J;
                if (i3 >= wdaVar.r.getPaddingTop() && !wdaVar.V) {
                    i3 = 0;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30));
                break;
        }
    }
}
