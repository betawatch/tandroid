// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class sca extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uca b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sca(uca ucaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = ucaVar;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        uca ucaVar = this.b;
        switch (b) {
            case 0:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(ucaVar.d.e), TLObject.FLAG_30));
                break;
            default:
                yca ycaVar = ucaVar.d;
                int i3 = ycaVar.y.J;
                if (i3 >= ycaVar.r.getPaddingTop() && !ycaVar.S) {
                    i3 = 0;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30));
                break;
        }
    }
}
