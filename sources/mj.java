// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class mj extends FrameLayout {
    public final /* synthetic */ ji2[] a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mj(Context context, ji2[] ji2VarArr) {
        super(context);
        this.a = ji2VarArr;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ji2[] ji2VarArr = this.a;
        if (ji2VarArr[0] != null) {
            setMeasuredDimension(getMeasuredWidth(), pl.M(7.0f) + ji2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
        }
    }
}
