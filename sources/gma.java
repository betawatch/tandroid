// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class gma extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ima b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gma(ima imaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = imaVar;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        ima imaVar = this.b;
        switch (b) {
            case 0:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(imaVar.d.e), TLObject.FLAG_30));
                break;
            default:
                mma mmaVar = imaVar.d;
                int i3 = mmaVar.y.J;
                if (i3 >= mmaVar.r.getPaddingTop() && !mmaVar.V) {
                    i3 = 0;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30));
                break;
        }
    }
}
