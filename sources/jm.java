// default package

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class jm extends FrameLayout {
    public boolean a;
    public int b;
    public jo c;
    public jo d;

    public jo getSubtitleTextView() {
        return this.d;
    }

    public jo getTitle() {
        return this.c;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        jo joVar = this.d;
        jo joVar2 = this.c;
        int D = um8.D(42.0f, a.getCurrentActionBarHeight(), 2) + (this.a ? hm.m : 0);
        int i5 = this.b;
        if (joVar.getVisibility() != 8) {
            joVar2.layout(i5, (hm.L(1.0f) + D) - joVar2.getPaddingTop(), joVar2.getMeasuredWidth() + i5, joVar2.getPaddingBottom() + ((hm.L(1.3f) + (joVar2.getTextHeight() + D)) - joVar2.getPaddingTop()));
        } else {
            joVar2.layout(i5, (hm.L(11.0f) + D) - joVar2.getPaddingTop(), joVar2.getMeasuredWidth() + i5, joVar2.getPaddingBottom() + ((hm.L(11.0f) + (joVar2.getTextHeight() + D)) - joVar2.getPaddingTop()));
        }
        joVar.layout(i5, hm.L(20.0f) + D, joVar.getMeasuredWidth() + i5, hm.L(24.0f) + joVar.getTextHeight() + D);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        jo joVar = this.c;
        int paddingRight = joVar.getPaddingRight() + size;
        int L = paddingRight - hm.L(16.0f);
        joVar.measure(View.MeasureSpec.makeMeasureSpec(L, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(joVar.getPaddingRight() + hm.L(32.0f), TLObject.FLAG_31));
        this.d.measure(View.MeasureSpec.makeMeasureSpec(L, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hm.L(20.0f), TLObject.FLAG_31));
        setMeasuredDimension(paddingRight, View.MeasureSpec.getSize(i2));
    }
}
