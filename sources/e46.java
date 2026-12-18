// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class e46 extends bn9 {
    public int j3;
    public final /* synthetic */ r46 k3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e46(r46 r46Var, Context context) {
        super(context, null);
        this.k3 = r46Var;
    }

    @Override // bn9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        r46 r46Var = this.k3;
        e46 e46Var = r46Var.O1;
        if (this.j3 != View.MeasureSpec.getSize(i2)) {
            this.j3 = View.MeasureSpec.getSize(i2);
            r46Var.T1 = true;
            e46Var.setPadding(0, 0, 0, 0);
            r46Var.T1 = false;
            measure(i, View.MeasureSpec.makeMeasureSpec(i2, TLObject.FLAG_31));
            int measuredHeight = getMeasuredHeight();
            int i3 = this.j3;
            int i4 = (int) ((i3 / 5.0f) * 2.0f);
            if (i4 < cm.M(60.0f) + (i3 - measuredHeight)) {
                i4 = this.j3 - measuredHeight;
            }
            r46Var.T1 = true;
            e46Var.setPadding(0, i4, 0, 0);
            r46Var.T1 = false;
            measure(i, View.MeasureSpec.makeMeasureSpec(i2, TLObject.FLAG_31));
        }
        super.onMeasure(i, i2);
    }

    @Override // bn9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.k3.T1) {
            return;
        }
        super.requestLayout();
    }
}
