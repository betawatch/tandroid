// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class dj extends FrameLayout {
    public final /* synthetic */ bh2[] a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dj(Context context, bh2[] bh2VarArr) {
        super(context);
        this.a = bh2VarArr;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        bh2[] bh2VarArr = this.a;
        if (bh2VarArr[0] != null) {
            setMeasuredDimension(getMeasuredWidth(), gl.M(7.0f) + bh2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
        }
    }
}
