// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class ctc extends auc {
    public final /* synthetic */ otc m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ctc(otc otcVar, Context context) {
        super(context);
        this.m0 = otcVar;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, 0);
        otc otcVar = this.m0;
        if (otcVar.r <= 0 || getMeasuredHeight() <= otcVar.r) {
            return;
        }
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(paddingRight + ((int) ((getMeasuredWidth() - paddingRight) * (Math.max(0, otcVar.r - paddingBottom) / Math.max(1, getMeasuredHeight() - paddingBottom)))), TLObject.FLAG_30), 0);
    }

    @Override // auc
    public final void setStickerStyle(float[] fArr) {
        super.setStickerStyle(fArr);
        otc otcVar = this.m0;
        otcVar.X0(otcVar.A0);
        otcVar.Y0(fArr);
    }
}
