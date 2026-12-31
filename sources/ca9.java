// default package

import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ca9 extends pgf {
    public final /* synthetic */ int q3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ca9(e eVar, ba9 ba9Var, int i) {
        super(eVar, ba9Var, null, null);
        this.q3 = i;
    }

    @Override // rb9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        int min = Math.min(pm.M(220.0f), View.MeasureSpec.getSize(i));
        View.MeasureSpec.getSize(i2);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(min, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(o3i.b(this.q3, 1, 5) * 48), TLObject.FLAG_30));
    }
}
