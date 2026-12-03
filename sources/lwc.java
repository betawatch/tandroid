// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class lwc extends kxc {
    public final /* synthetic */ xwc m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lwc(xwc xwcVar, Context context) {
        super(context);
        this.m0 = xwcVar;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, 0);
        xwc xwcVar = this.m0;
        if (xwcVar.r <= 0 || getMeasuredHeight() <= xwcVar.r) {
            return;
        }
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(paddingRight + ((int) ((getMeasuredWidth() - paddingRight) * (Math.max(0, xwcVar.r - paddingBottom) / Math.max(1, getMeasuredHeight() - paddingBottom)))), TLObject.FLAG_30), 0);
    }

    @Override // kxc
    public final void setStickerStyle(float[] fArr) {
        super.setStickerStyle(fArr);
        xwc xwcVar = this.m0;
        xwcVar.c1(xwcVar.F0);
        xwcVar.d1(fArr);
    }
}
