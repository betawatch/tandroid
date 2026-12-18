// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class jbd extends hcd {
    public final /* synthetic */ vbd q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jbd(vbd vbdVar, Context context) {
        super(context);
        this.q0 = vbdVar;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, 0);
        vbd vbdVar = this.q0;
        if (vbdVar.r <= 0 || getMeasuredHeight() <= vbdVar.r) {
            return;
        }
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(paddingRight + ((int) ((getMeasuredWidth() - paddingRight) * (Math.max(0, vbdVar.r - paddingBottom) / Math.max(1, getMeasuredHeight() - paddingBottom)))), TLObject.FLAG_30), 0);
    }

    @Override // hcd
    public final void setStickerStyle(float[] fArr) {
        super.setStickerStyle(fArr);
        vbd vbdVar = this.q0;
        vbdVar.k1(vbdVar.I0);
        vbdVar.l1(fArr);
    }
}
