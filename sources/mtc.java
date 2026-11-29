// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class mtc extends kuc {
    public final /* synthetic */ ytc m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mtc(ytc ytcVar, Context context) {
        super(context);
        this.m0 = ytcVar;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, 0);
        ytc ytcVar = this.m0;
        if (ytcVar.r <= 0 || getMeasuredHeight() <= ytcVar.r) {
            return;
        }
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(paddingRight + ((int) ((getMeasuredWidth() - paddingRight) * (Math.max(0, ytcVar.r - paddingBottom) / Math.max(1, getMeasuredHeight() - paddingBottom)))), TLObject.FLAG_30), 0);
    }

    @Override // kuc
    public final void setStickerStyle(float[] fArr) {
        super.setStickerStyle(fArr);
        ytc ytcVar = this.m0;
        ytcVar.Y0(ytcVar.A0);
        ytcVar.Z0(fArr);
    }
}
