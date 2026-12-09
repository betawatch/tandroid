// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class czc extends b0d {
    public final /* synthetic */ ozc m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public czc(ozc ozcVar, Context context) {
        super(context);
        this.m0 = ozcVar;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, 0);
        ozc ozcVar = this.m0;
        if (ozcVar.r <= 0 || getMeasuredHeight() <= ozcVar.r) {
            return;
        }
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(paddingRight + ((int) ((getMeasuredWidth() - paddingRight) * (Math.max(0, ozcVar.r - paddingBottom) / Math.max(1, getMeasuredHeight() - paddingBottom)))), TLObject.FLAG_30), 0);
    }

    @Override // b0d
    public final void setStickerStyle(float[] fArr) {
        super.setStickerStyle(fArr);
        ozc ozcVar = this.m0;
        ozcVar.c1(ozcVar.F0);
        ozcVar.d1(fArr);
    }
}
