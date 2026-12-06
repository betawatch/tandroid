// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class iyc extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wyc b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ iyc(wyc wycVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = wycVar;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        wyc wycVar = this.b;
        switch (b) {
            case 0:
                int size = View.MeasureSpec.getSize(i);
                wycVar.f0.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, size - ul.M(24.0f)), TLObject.FLAG_30), 0);
                setMeasuredDimension(size, ul.M(36.0f) + wycVar.f0.getMeasuredHeight());
                break;
            default:
                wycVar.e.measure(i, 0);
                setMeasuredDimension(View.MeasureSpec.getSize(i), wycVar.e.getMeasuredHeight());
                break;
        }
    }
}
