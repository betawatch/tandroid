// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class gla extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ila b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gla(ila ilaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = ilaVar;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        ila ilaVar = this.b;
        switch (b) {
            case 0:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(ilaVar.d.e), TLObject.FLAG_30));
                break;
            default:
                mla mlaVar = ilaVar.d;
                int i3 = mlaVar.y.J;
                if (i3 >= mlaVar.r.getPaddingTop() && !mlaVar.V) {
                    i3 = 0;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30));
                break;
        }
    }
}
