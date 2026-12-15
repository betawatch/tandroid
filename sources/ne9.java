// default package

import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ne9 extends wjc {
    public final /* synthetic */ int o3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ne9(e eVar, me9 me9Var, int i) {
        super(eVar, me9Var, null, null);
        this.o3 = i;
    }

    @Override // dg9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        int min = Math.min(bm.M(220.0f), View.MeasureSpec.getSize(i));
        View.MeasureSpec.getSize(i2);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(min, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(m4f.b(this.o3, 1, 5) * 48), TLObject.FLAG_30));
    }
}
