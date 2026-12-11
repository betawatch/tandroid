// default package

import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class id9 extends whc {
    public final /* synthetic */ int o3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public id9(e eVar, hd9 hd9Var, int i) {
        super(eVar, hd9Var, null, null);
        this.o3 = i;
    }

    @Override // ye9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        int min = Math.min(am.M(220.0f), View.MeasureSpec.getSize(i));
        View.MeasureSpec.getSize(i2);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(min, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(am.M(i2f.b(this.o3, 1, 5) * 48), TLObject.FLAG_30));
    }
}
