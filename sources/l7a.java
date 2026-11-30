// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class l7a extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n7a b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l7a(n7a n7aVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = n7aVar;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        n7a n7aVar = this.b;
        switch (b) {
            case 0:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hl.M(n7aVar.d.e), TLObject.FLAG_30));
                break;
            default:
                r7a r7aVar = n7aVar.d;
                int i3 = r7aVar.y.J;
                if (i3 >= r7aVar.r.getPaddingTop() && !r7aVar.S) {
                    i3 = 0;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30));
                break;
        }
    }
}
