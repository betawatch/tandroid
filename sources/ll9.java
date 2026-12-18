// default package

import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ll9 extends qsc {
    public final /* synthetic */ int r3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ll9(e eVar, kl9 kl9Var, int i) {
        super(eVar, kl9Var, null, null);
        this.r3 = i;
    }

    @Override // bn9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        int min = Math.min(cm.M(220.0f), View.MeasureSpec.getSize(i));
        View.MeasureSpec.getSize(i2);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(min, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(dff.b(this.r3, 1, 5) * 48), TLObject.FLAG_30));
    }
}
