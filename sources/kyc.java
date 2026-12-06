// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class kyc extends jzc {
    public final /* synthetic */ wyc m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kyc(wyc wycVar, Context context) {
        super(context);
        this.m0 = wycVar;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, 0);
        wyc wycVar = this.m0;
        if (wycVar.r <= 0 || getMeasuredHeight() <= wycVar.r) {
            return;
        }
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(paddingRight + ((int) ((getMeasuredWidth() - paddingRight) * (Math.max(0, wycVar.r - paddingBottom) / Math.max(1, getMeasuredHeight() - paddingBottom)))), TLObject.FLAG_30), 0);
    }

    @Override // jzc
    public final void setStickerStyle(float[] fArr) {
        super.setStickerStyle(fArr);
        wyc wycVar = this.m0;
        wycVar.c1(wycVar.F0);
        wycVar.d1(fArr);
    }
}
