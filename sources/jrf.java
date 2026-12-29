// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class jrf extends isf {
    public final /* synthetic */ wrf q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jrf(wrf wrfVar, Context context) {
        super(context);
        this.q0 = wrfVar;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, 0);
        wrf wrfVar = this.q0;
        if (wrfVar.r <= 0 || getMeasuredHeight() <= wrfVar.r) {
            return;
        }
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(paddingRight + ((int) ((getMeasuredWidth() - paddingRight) * (Math.max(0, wrfVar.r - paddingBottom) / Math.max(1, getMeasuredHeight() - paddingBottom)))), TLObject.FLAG_30), 0);
    }

    @Override // isf
    public final void setStickerStyle(float[] fArr) {
        super.setStickerStyle(fArr);
        wrf wrfVar = this.q0;
        wrfVar.n1(wrfVar.I0);
        wrfVar.o1(fArr);
    }
}
