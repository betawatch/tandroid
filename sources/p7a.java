// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class p7a extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ st b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p7a(st stVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = stVar;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        st stVar = this.b;
        switch (b) {
            case 0:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(((u7a) stVar.e).e), TLObject.FLAG_30));
                break;
            default:
                u7a u7aVar = (u7a) stVar.e;
                int i3 = u7aVar.y.J;
                if (i3 >= u7aVar.r.getPaddingTop() && !u7aVar.V) {
                    i3 = 0;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30));
                break;
        }
    }
}
