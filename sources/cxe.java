// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class cxe extends cye {
    public final /* synthetic */ pxe q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cxe(pxe pxeVar, Context context) {
        super(context);
        this.q0 = pxeVar;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, 0);
        pxe pxeVar = this.q0;
        if (pxeVar.r <= 0 || getMeasuredHeight() <= pxeVar.r) {
            return;
        }
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(paddingRight + ((int) ((getMeasuredWidth() - paddingRight) * (Math.max(0, pxeVar.r - paddingBottom) / Math.max(1, getMeasuredHeight() - paddingBottom)))), TLObject.FLAG_30), 0);
    }

    @Override // cye
    public final void setStickerStyle(float[] fArr) {
        super.setStickerStyle(fArr);
        pxe pxeVar = this.q0;
        pxeVar.n1(pxeVar.I0);
        pxeVar.o1(fArr);
    }
}
