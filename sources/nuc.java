// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class nuc extends lvc {
    public final /* synthetic */ zuc m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nuc(zuc zucVar, Context context) {
        super(context);
        this.m0 = zucVar;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, 0);
        zuc zucVar = this.m0;
        if (zucVar.r <= 0 || getMeasuredHeight() <= zucVar.r) {
            return;
        }
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(paddingRight + ((int) ((getMeasuredWidth() - paddingRight) * (Math.max(0, zucVar.r - paddingBottom) / Math.max(1, getMeasuredHeight() - paddingBottom)))), TLObject.FLAG_30), 0);
    }

    @Override // lvc
    public final void setStickerStyle(float[] fArr) {
        super.setStickerStyle(fArr);
        zuc zucVar = this.m0;
        zucVar.b1(zucVar.F0);
        zucVar.c1(fArr);
    }
}
