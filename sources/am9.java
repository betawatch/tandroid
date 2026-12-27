// default package

import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class am9 extends qce {
    public final /* synthetic */ int q3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public am9(e eVar, zl9 zl9Var, int i) {
        super(eVar, zl9Var, null, null);
        this.q3 = i;
    }

    @Override // pn9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        int min = Math.min(an.M(220.0f), View.MeasureSpec.getSize(i));
        View.MeasureSpec.getSize(i2);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(min, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(lzg.b(this.q3, 1, 5) * 48), TLObject.FLAG_30));
    }
}
