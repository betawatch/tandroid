// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class n0d extends l1d {
    public final /* synthetic */ z0d m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0d(z0d z0dVar, Context context) {
        super(context);
        this.m0 = z0dVar;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, 0);
        z0d z0dVar = this.m0;
        if (z0dVar.r <= 0 || getMeasuredHeight() <= z0dVar.r) {
            return;
        }
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(paddingRight + ((int) ((getMeasuredWidth() - paddingRight) * (Math.max(0, z0dVar.r - paddingBottom) / Math.max(1, getMeasuredHeight() - paddingBottom)))), TLObject.FLAG_30), 0);
    }

    @Override // l1d
    public final void setStickerStyle(float[] fArr) {
        super.setStickerStyle(fArr);
        z0d z0dVar = this.m0;
        z0dVar.d1(z0dVar.F0);
        z0dVar.e1(fArr);
    }
}
