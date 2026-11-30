// default package

import android.app.Activity;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class sh extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ch2[] b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sh(Activity activity, ch2[] ch2VarArr, byte b) {
        super(activity);
        this.a = b;
        this.b = ch2VarArr;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        ch2[] ch2VarArr = this.b;
        switch (b) {
            case 0:
                super.onMeasure(i, i2);
                if (ch2VarArr[0] != null) {
                    setMeasuredDimension(getMeasuredWidth(), hl.M(7.0f) + ch2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
                    break;
                }
                break;
            default:
                super.onMeasure(i, i2);
                if (ch2VarArr[0] != null) {
                    setMeasuredDimension(getMeasuredWidth(), hl.M(7.0f) + ch2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
                    break;
                }
                break;
        }
    }
}
