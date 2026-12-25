// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class lcd extends kdd {
    public final /* synthetic */ ycd q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lcd(ycd ycdVar, Context context) {
        super(context);
        this.q0 = ycdVar;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, 0);
        ycd ycdVar = this.q0;
        if (ycdVar.r <= 0 || getMeasuredHeight() <= ycdVar.r) {
            return;
        }
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(paddingRight + ((int) ((getMeasuredWidth() - paddingRight) * (Math.max(0, ycdVar.r - paddingBottom) / Math.max(1, getMeasuredHeight() - paddingBottom)))), TLObject.FLAG_30), 0);
    }

    @Override // kdd
    public final void setStickerStyle(float[] fArr) {
        super.setStickerStyle(fArr);
        ycd ycdVar = this.q0;
        ycdVar.n1(ycdVar.I0);
        ycdVar.o1(fArr);
    }
}
