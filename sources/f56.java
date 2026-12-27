// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class f56 extends oo9 {
    public int i3;
    public final /* synthetic */ s56 j3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f56(s56 s56Var, Context context) {
        super(context, null);
        this.j3 = s56Var;
    }

    @Override // oo9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        s56 s56Var = this.j3;
        f56 f56Var = s56Var.O1;
        if (this.i3 != View.MeasureSpec.getSize(i2)) {
            this.i3 = View.MeasureSpec.getSize(i2);
            s56Var.T1 = true;
            f56Var.setPadding(0, 0, 0, 0);
            s56Var.T1 = false;
            measure(i, View.MeasureSpec.makeMeasureSpec(i2, TLObject.FLAG_31));
            int measuredHeight = getMeasuredHeight();
            int i3 = this.i3;
            int i4 = (int) ((i3 / 5.0f) * 2.0f);
            if (i4 < an.M(60.0f) + (i3 - measuredHeight)) {
                i4 = this.i3 - measuredHeight;
            }
            s56Var.T1 = true;
            f56Var.setPadding(0, i4, 0, 0);
            s56Var.T1 = false;
            measure(i, View.MeasureSpec.makeMeasureSpec(i2, TLObject.FLAG_31));
        }
        super.onMeasure(i, i2);
    }

    @Override // oo9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.j3.T1) {
            return;
        }
        super.requestLayout();
    }
}
