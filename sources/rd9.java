// default package

import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class rd9 extends gic {
    public final /* synthetic */ int o3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rd9(e eVar, qd9 qd9Var, int i) {
        super(eVar, qd9Var, null, null);
        this.o3 = i;
    }

    @Override // hf9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        int min = Math.min(bm.M(220.0f), View.MeasureSpec.getSize(i));
        View.MeasureSpec.getSize(i2);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(min, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(r2f.b(this.o3, 1, 5) * 48), TLObject.FLAG_30));
    }
}
