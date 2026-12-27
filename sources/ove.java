// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class ove extends nwe {
    public final /* synthetic */ bwe q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ove(bwe bweVar, Context context) {
        super(context);
        this.q0 = bweVar;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, 0);
        bwe bweVar = this.q0;
        if (bweVar.r <= 0 || getMeasuredHeight() <= bweVar.r) {
            return;
        }
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(paddingRight + ((int) ((getMeasuredWidth() - paddingRight) * (Math.max(0, bweVar.r - paddingBottom) / Math.max(1, getMeasuredHeight() - paddingBottom)))), TLObject.FLAG_30), 0);
    }

    @Override // nwe
    public final void setStickerStyle(float[] fArr) {
        super.setStickerStyle(fArr);
        bwe bweVar = this.q0;
        bweVar.n1(bweVar.I0);
        bweVar.o1(fArr);
    }
}
