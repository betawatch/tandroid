// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class dzf extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ szf b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dzf(szf szfVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = szfVar;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        szf szfVar = this.b;
        switch (b) {
            case 0:
                int size = View.MeasureSpec.getSize(i);
                szfVar.i0.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, size - pm.M(24.0f)), TLObject.FLAG_30), 0);
                setMeasuredDimension(size, pm.M(36.0f) + szfVar.i0.getMeasuredHeight());
                break;
            default:
                szfVar.e.measure(i, 0);
                setMeasuredDimension(View.MeasureSpec.getSize(i), szfVar.e.getMeasuredHeight());
                break;
        }
    }
}
