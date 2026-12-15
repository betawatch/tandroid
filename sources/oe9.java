// default package

import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class oe9 extends yjc {
    public final /* synthetic */ int o3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oe9(e eVar, ne9 ne9Var, int i) {
        super(eVar, ne9Var, null, null);
        this.o3 = i;
    }

    @Override // eg9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        int min = Math.min(bm.M(220.0f), View.MeasureSpec.getSize(i));
        View.MeasureSpec.getSize(i2);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(min, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(o4f.b(this.o3, 1, 5) * 48), TLObject.FLAG_30));
    }
}
