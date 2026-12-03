// default package

import android.app.Activity;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class ai extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ji2[] b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ai(Activity activity, ji2[] ji2VarArr, byte b) {
        super(activity);
        this.a = b;
        this.b = ji2VarArr;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        ji2[] ji2VarArr = this.b;
        switch (b) {
            case 0:
                super.onMeasure(i, i2);
                if (ji2VarArr[0] != null) {
                    setMeasuredDimension(getMeasuredWidth(), pl.M(7.0f) + ji2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
                    break;
                }
                break;
            default:
                super.onMeasure(i, i2);
                if (ji2VarArr[0] != null) {
                    setMeasuredDimension(getMeasuredWidth(), pl.M(7.0f) + ji2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
                    break;
                }
                break;
        }
    }
}
