// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class pnf extends oof {
    public final /* synthetic */ cof q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pnf(cof cofVar, Context context) {
        super(context);
        this.q0 = cofVar;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, 0);
        cof cofVar = this.q0;
        if (cofVar.r <= 0 || getMeasuredHeight() <= cofVar.r) {
            return;
        }
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(paddingRight + ((int) ((getMeasuredWidth() - paddingRight) * (Math.max(0, cofVar.r - paddingBottom) / Math.max(1, getMeasuredHeight() - paddingBottom)))), TLObject.FLAG_30), 0);
    }

    @Override // oof
    public final void setStickerStyle(float[] fArr) {
        super.setStickerStyle(fArr);
        cof cofVar = this.q0;
        cofVar.n1(cofVar.I0);
        cofVar.o1(fArr);
    }
}
