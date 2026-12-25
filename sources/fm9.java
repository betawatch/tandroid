// default package

import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class fm9 extends ptc {
    public final /* synthetic */ int q3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fm9(e eVar, em9 em9Var, int i) {
        super(eVar, em9Var, null, null);
        this.q3 = i;
    }

    @Override // un9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        int min = Math.min(cn.M(220.0f), View.MeasureSpec.getSize(i));
        View.MeasureSpec.getSize(i2);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(min, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(igf.b(this.q3, 1, 5) * 48), TLObject.FLAG_30));
    }
}
