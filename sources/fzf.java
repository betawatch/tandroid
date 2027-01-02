// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class fzf extends e0g {
    public final /* synthetic */ szf q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fzf(szf szfVar, Context context) {
        super(context);
        this.q0 = szfVar;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, 0);
        szf szfVar = this.q0;
        if (szfVar.r <= 0 || getMeasuredHeight() <= szfVar.r) {
            return;
        }
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(paddingRight + ((int) ((getMeasuredWidth() - paddingRight) * (Math.max(0, szfVar.r - paddingBottom) / Math.max(1, getMeasuredHeight() - paddingBottom)))), TLObject.FLAG_30), 0);
    }

    @Override // e0g
    public final void setStickerStyle(float[] fArr) {
        super.setStickerStyle(fArr);
        szf szfVar = this.q0;
        szfVar.n1(szfVar.I0);
        szfVar.o1(fArr);
    }
}
