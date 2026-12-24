// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class qn5 extends FrameLayout {
    public final /* synthetic */ vk5 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qn5(vk5 vk5Var, Context context) {
        super(context);
        this.a = vk5Var;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.a.z0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z = View.MeasureSpec.getSize(i) > View.MeasureSpec.getSize(i2);
        vk5 vk5Var = this.a;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) vk5Var.l1.getLayoutParams();
        if (z) {
            int M = cn.M(80.0f);
            marginLayoutParams.leftMargin = M;
            marginLayoutParams.rightMargin = M;
        } else {
            int M2 = cn.M(16.0f);
            marginLayoutParams.leftMargin = M2;
            marginLayoutParams.rightMargin = M2;
        }
        int E = j19.E(200.0f, View.MeasureSpec.getSize(i), 2);
        vk5Var.k1.setPadding(E, 0, E, 0);
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(370.0f), TLObject.FLAG_30));
        measureChildWithMargins(vk5Var.m1, 0, 0, View.MeasureSpec.makeMeasureSpec(cn.M(64.0f), TLObject.FLAG_30), 0);
    }
}
