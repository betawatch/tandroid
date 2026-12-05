// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class dyc extends czc {
    public final /* synthetic */ pyc m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dyc(pyc pycVar, Context context) {
        super(context);
        this.m0 = pycVar;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, 0);
        pyc pycVar = this.m0;
        if (pycVar.r <= 0 || getMeasuredHeight() <= pycVar.r) {
            return;
        }
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(paddingRight + ((int) ((getMeasuredWidth() - paddingRight) * (Math.max(0, pycVar.r - paddingBottom) / Math.max(1, getMeasuredHeight() - paddingBottom)))), TLObject.FLAG_30), 0);
    }

    @Override // czc
    public final void setStickerStyle(float[] fArr) {
        super.setStickerStyle(fArr);
        pyc pycVar = this.m0;
        pycVar.c1(pycVar.F0);
        pycVar.d1(fArr);
    }
}
