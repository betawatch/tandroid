// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class d56 extends pn9 {
    public int i3;
    public final /* synthetic */ q56 j3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d56(q56 q56Var, Context context) {
        super(context, null);
        this.j3 = q56Var;
    }

    @Override // pn9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        q56 q56Var = this.j3;
        d56 d56Var = q56Var.O1;
        if (this.i3 != View.MeasureSpec.getSize(i2)) {
            this.i3 = View.MeasureSpec.getSize(i2);
            q56Var.T1 = true;
            d56Var.setPadding(0, 0, 0, 0);
            q56Var.T1 = false;
            measure(i, View.MeasureSpec.makeMeasureSpec(i2, TLObject.FLAG_31));
            int measuredHeight = getMeasuredHeight();
            int i3 = this.i3;
            int i4 = (int) ((i3 / 5.0f) * 2.0f);
            if (i4 < an.M(60.0f) + (i3 - measuredHeight)) {
                i4 = this.i3 - measuredHeight;
            }
            q56Var.T1 = true;
            d56Var.setPadding(0, i4, 0, 0);
            q56Var.T1 = false;
            measure(i, View.MeasureSpec.makeMeasureSpec(i2, TLObject.FLAG_31));
        }
        super.onMeasure(i, i2);
    }

    @Override // pn9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.j3.T1) {
            return;
        }
        super.requestLayout();
    }
}
