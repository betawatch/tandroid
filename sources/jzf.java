// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class jzf extends i0g {
    public final /* synthetic */ wzf q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jzf(wzf wzfVar, Context context) {
        super(context);
        this.q0 = wzfVar;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, 0);
        wzf wzfVar = this.q0;
        if (wzfVar.r <= 0 || getMeasuredHeight() <= wzfVar.r) {
            return;
        }
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(paddingRight + ((int) ((getMeasuredWidth() - paddingRight) * (Math.max(0, wzfVar.r - paddingBottom) / Math.max(1, getMeasuredHeight() - paddingBottom)))), TLObject.FLAG_30), 0);
    }

    @Override // i0g
    public final void setStickerStyle(float[] fArr) {
        super.setStickerStyle(fArr);
        wzf wzfVar = this.q0;
        wzfVar.n1(wzfVar.I0);
        wzfVar.o1(fArr);
    }
}
