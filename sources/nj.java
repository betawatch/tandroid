// default package

import android.app.Activity;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class nj extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jl2[] b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nj(Activity activity, jl2[] jl2VarArr, byte b) {
        super(activity);
        this.a = b;
        this.b = jl2VarArr;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        jl2[] jl2VarArr = this.b;
        switch (b) {
            case 0:
                super.onMeasure(i, i2);
                if (jl2VarArr[0] != null) {
                    setMeasuredDimension(getMeasuredWidth(), cn.M(7.0f) + jl2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
                    break;
                }
                break;
            default:
                super.onMeasure(i, i2);
                if (jl2VarArr[0] != null) {
                    setMeasuredDimension(getMeasuredWidth(), cn.M(7.0f) + jl2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
                    break;
                }
                break;
        }
    }
}
