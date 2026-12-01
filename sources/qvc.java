// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class qvc extends owc {
    public final /* synthetic */ cwc m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qvc(cwc cwcVar, Context context) {
        super(context);
        this.m0 = cwcVar;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, 0);
        cwc cwcVar = this.m0;
        if (cwcVar.r <= 0 || getMeasuredHeight() <= cwcVar.r) {
            return;
        }
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(paddingRight + ((int) ((getMeasuredWidth() - paddingRight) * (Math.max(0, cwcVar.r - paddingBottom) / Math.max(1, getMeasuredHeight() - paddingBottom)))), TLObject.FLAG_30), 0);
    }

    @Override // owc
    public final void setStickerStyle(float[] fArr) {
        super.setStickerStyle(fArr);
        cwc cwcVar = this.m0;
        cwcVar.b1(cwcVar.F0);
        cwcVar.c1(fArr);
    }
}
