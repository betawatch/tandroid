// default package

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class rl extends FrameLayout {
    public boolean a;
    public int b;
    public vn c;
    public vn d;

    public vn getSubtitleTextView() {
        return this.d;
    }

    public vn getTitle() {
        return this.c;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        vn vnVar = this.d;
        vn vnVar2 = this.c;
        int D = xq8.D(42.0f, a.getCurrentActionBarHeight(), 2) + (this.a ? pl.m : 0);
        int i5 = this.b;
        if (vnVar.getVisibility() != 8) {
            vnVar2.layout(i5, (pl.M(1.0f) + D) - vnVar2.getPaddingTop(), vnVar2.getMeasuredWidth() + i5, vnVar2.getPaddingBottom() + ((pl.M(1.3f) + (vnVar2.getTextHeight() + D)) - vnVar2.getPaddingTop()));
        } else {
            vnVar2.layout(i5, (pl.M(11.0f) + D) - vnVar2.getPaddingTop(), vnVar2.getMeasuredWidth() + i5, vnVar2.getPaddingBottom() + ((pl.M(11.0f) + (vnVar2.getTextHeight() + D)) - vnVar2.getPaddingTop()));
        }
        vnVar.layout(i5, pl.M(20.0f) + D, vnVar.getMeasuredWidth() + i5, pl.M(24.0f) + vnVar.getTextHeight() + D);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        vn vnVar = this.c;
        int paddingRight = vnVar.getPaddingRight() + size;
        int M = paddingRight - pl.M(16.0f);
        vnVar.measure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(vnVar.getPaddingRight() + pl.M(32.0f), TLObject.FLAG_31));
        this.d.measure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pl.M(20.0f), TLObject.FLAG_31));
        setMeasuredDimension(paddingRight, View.MeasureSpec.getSize(i2));
    }
}
