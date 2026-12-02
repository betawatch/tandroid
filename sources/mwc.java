// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class mwc extends lxc {
    public final /* synthetic */ ywc m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mwc(ywc ywcVar, Context context) {
        super(context);
        this.m0 = ywcVar;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, 0);
        ywc ywcVar = this.m0;
        if (ywcVar.r <= 0 || getMeasuredHeight() <= ywcVar.r) {
            return;
        }
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(paddingRight + ((int) ((getMeasuredWidth() - paddingRight) * (Math.max(0, ywcVar.r - paddingBottom) / Math.max(1, getMeasuredHeight() - paddingBottom)))), TLObject.FLAG_30), 0);
    }

    @Override // lxc
    public final void setStickerStyle(float[] fArr) {
        super.setStickerStyle(fArr);
        ywc ywcVar = this.m0;
        ywcVar.c1(ywcVar.F0);
        ywcVar.d1(fArr);
    }
}
