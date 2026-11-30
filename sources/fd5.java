// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class fd5 extends FrameLayout {
    public final /* synthetic */ ia5 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fd5(ia5 ia5Var, Context context) {
        super(context);
        this.a = ia5Var;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.a.E0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z = View.MeasureSpec.getSize(i) > View.MeasureSpec.getSize(i2);
        ia5 ia5Var = this.a;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ia5Var.m1.getLayoutParams();
        if (z) {
            int M = hl.M(80.0f);
            marginLayoutParams.leftMargin = M;
            marginLayoutParams.rightMargin = M;
        } else {
            int M2 = hl.M(16.0f);
            marginLayoutParams.leftMargin = M2;
            marginLayoutParams.rightMargin = M2;
        }
        int D = tn8.D(200.0f, View.MeasureSpec.getSize(i), 2);
        ia5Var.l1.setPadding(D, 0, D, 0);
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hl.M(370.0f), TLObject.FLAG_30));
        measureChildWithMargins(ia5Var.n1, 0, 0, View.MeasureSpec.makeMeasureSpec(hl.M(64.0f), TLObject.FLAG_30), 0);
    }
}
