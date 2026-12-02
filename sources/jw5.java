// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class jw5 extends mc9 {
    public int f3;
    public final /* synthetic */ xw5 g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jw5(xw5 xw5Var, Context context) {
        super(context, null);
        this.g3 = xw5Var;
    }

    @Override // mc9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        xw5 xw5Var = this.g3;
        jw5 jw5Var = xw5Var.L1;
        if (this.f3 != View.MeasureSpec.getSize(i2)) {
            this.f3 = View.MeasureSpec.getSize(i2);
            xw5Var.Q1 = true;
            jw5Var.setPadding(0, 0, 0, 0);
            xw5Var.Q1 = false;
            measure(i, View.MeasureSpec.makeMeasureSpec(i2, TLObject.FLAG_31));
            int measuredHeight = getMeasuredHeight();
            int i3 = this.f3;
            int i4 = (int) ((i3 / 5.0f) * 2.0f);
            if (i4 < ol.M(60.0f) + (i3 - measuredHeight)) {
                i4 = this.f3 - measuredHeight;
            }
            xw5Var.Q1 = true;
            jw5Var.setPadding(0, i4, 0, 0);
            xw5Var.Q1 = false;
            measure(i, View.MeasureSpec.makeMeasureSpec(i2, TLObject.FLAG_31));
        }
        super.onMeasure(i, i2);
    }

    @Override // mc9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.g3.Q1) {
            return;
        }
        super.requestLayout();
    }
}
