// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class luc extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zuc b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ luc(zuc zucVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = zucVar;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        zuc zucVar = this.b;
        switch (b) {
            case 0:
                int size = View.MeasureSpec.getSize(i);
                zucVar.f0.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, size - hl.M(24.0f)), TLObject.FLAG_30), 0);
                setMeasuredDimension(size, hl.M(36.0f) + zucVar.f0.getMeasuredHeight());
                break;
            default:
                zucVar.e.measure(i, 0);
                setMeasuredDimension(View.MeasureSpec.getSize(i), zucVar.e.getMeasuredHeight());
                break;
        }
    }
}
