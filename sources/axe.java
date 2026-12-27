// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class axe extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pxe b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ axe(pxe pxeVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = pxeVar;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        pxe pxeVar = this.b;
        switch (b) {
            case 0:
                int size = View.MeasureSpec.getSize(i);
                pxeVar.i0.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, size - an.M(24.0f)), TLObject.FLAG_30), 0);
                setMeasuredDimension(size, an.M(36.0f) + pxeVar.i0.getMeasuredHeight());
                break;
            default:
                pxeVar.e.measure(i, 0);
                setMeasuredDimension(View.MeasureSpec.getSize(i), pxeVar.e.getMeasuredHeight());
                break;
        }
    }
}
