// default package

import android.app.Activity;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class lj extends FrameLayout {
    public final /* synthetic */ jl2[] a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lj(Activity activity, jl2[] jl2VarArr) {
        super(activity);
        this.a = jl2VarArr;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        jl2[] jl2VarArr = this.a;
        if (jl2VarArr[0] != null) {
            setMeasuredDimension(getMeasuredWidth(), cn.M(7.0f) + jl2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
        }
    }
}
