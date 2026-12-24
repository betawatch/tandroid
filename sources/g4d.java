// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class g4d extends f5d {
    public final /* synthetic */ s4d n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g4d(s4d s4dVar, Context context) {
        super(context);
        this.n0 = s4dVar;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, 0);
        s4d s4dVar = this.n0;
        if (s4dVar.r <= 0 || getMeasuredHeight() <= s4dVar.r) {
            return;
        }
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(paddingRight + ((int) ((getMeasuredWidth() - paddingRight) * (Math.max(0, s4dVar.r - paddingBottom) / Math.max(1, getMeasuredHeight() - paddingBottom)))), TLObject.FLAG_30), 0);
    }

    @Override // f5d
    public final void setStickerStyle(float[] fArr) {
        super.setStickerStyle(fArr);
        s4d s4dVar = this.n0;
        s4dVar.d1(s4dVar.F0);
        s4dVar.e1(fArr);
    }
}
