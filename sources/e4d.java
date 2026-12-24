// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class e4d extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s4d b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e4d(s4d s4dVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = s4dVar;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        s4d s4dVar = this.b;
        switch (b) {
            case 0:
                int size = View.MeasureSpec.getSize(i);
                s4dVar.f0.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, size - bm.M(24.0f)), TLObject.FLAG_30), 0);
                setMeasuredDimension(size, bm.M(36.0f) + s4dVar.f0.getMeasuredHeight());
                break;
            default:
                s4dVar.e.measure(i, 0);
                setMeasuredDimension(View.MeasureSpec.getSize(i), s4dVar.e.getMeasuredHeight());
                break;
        }
    }
}
