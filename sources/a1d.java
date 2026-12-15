// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class a1d extends y1d {
    public final /* synthetic */ m1d m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1d(m1d m1dVar, Context context) {
        super(context);
        this.m0 = m1dVar;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, 0);
        m1d m1dVar = this.m0;
        if (m1dVar.r <= 0 || getMeasuredHeight() <= m1dVar.r) {
            return;
        }
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(paddingRight + ((int) ((getMeasuredWidth() - paddingRight) * (Math.max(0, m1dVar.r - paddingBottom) / Math.max(1, getMeasuredHeight() - paddingBottom)))), TLObject.FLAG_30), 0);
    }

    @Override // y1d
    public final void setStickerStyle(float[] fArr) {
        super.setStickerStyle(fArr);
        m1d m1dVar = this.m0;
        m1dVar.d1(m1dVar.F0);
        m1dVar.e1(fArr);
    }
}
