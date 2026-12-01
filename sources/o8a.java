// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class o8a extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q8a b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o8a(q8a q8aVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = q8aVar;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        q8a q8aVar = this.b;
        switch (b) {
            case 0:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(q8aVar.d.e), TLObject.FLAG_30));
                break;
            default:
                u8a u8aVar = q8aVar.d;
                int i3 = u8aVar.y.J;
                if (i3 >= u8aVar.r.getPaddingTop() && !u8aVar.S) {
                    i3 = 0;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30));
                break;
        }
    }
}
