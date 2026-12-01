// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final class rvc extends pwc {
    public final /* synthetic */ dwc m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rvc(dwc dwcVar, Context context) {
        super(context);
        this.m0 = dwcVar;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, 0);
        dwc dwcVar = this.m0;
        if (dwcVar.r <= 0 || getMeasuredHeight() <= dwcVar.r) {
            return;
        }
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(paddingRight + ((int) ((getMeasuredWidth() - paddingRight) * (Math.max(0, dwcVar.r - paddingBottom) / Math.max(1, getMeasuredHeight() - paddingBottom)))), TLObject.FLAG_30), 0);
    }

    @Override // pwc
    public final void setStickerStyle(float[] fArr) {
        super.setStickerStyle(fArr);
        dwc dwcVar = this.m0;
        dwcVar.c1(dwcVar.F0);
        dwcVar.d1(fArr);
    }
}
