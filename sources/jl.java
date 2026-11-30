// default package

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class jl extends FrameLayout {
    public boolean a;
    public int b;
    public in c;
    public in d;

    public in getSubtitleTextView() {
        return this.d;
    }

    public in getTitle() {
        return this.c;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        in inVar = this.d;
        in inVar2 = this.c;
        int D = tn8.D(42.0f, a.getCurrentActionBarHeight(), 2) + (this.a ? hl.m : 0);
        int i5 = this.b;
        if (inVar.getVisibility() != 8) {
            inVar2.layout(i5, (hl.M(1.0f) + D) - inVar2.getPaddingTop(), inVar2.getMeasuredWidth() + i5, inVar2.getPaddingBottom() + ((hl.M(1.3f) + (inVar2.getTextHeight() + D)) - inVar2.getPaddingTop()));
        } else {
            inVar2.layout(i5, (hl.M(11.0f) + D) - inVar2.getPaddingTop(), inVar2.getMeasuredWidth() + i5, inVar2.getPaddingBottom() + ((hl.M(11.0f) + (inVar2.getTextHeight() + D)) - inVar2.getPaddingTop()));
        }
        inVar.layout(i5, hl.M(20.0f) + D, inVar.getMeasuredWidth() + i5, hl.M(24.0f) + inVar.getTextHeight() + D);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        in inVar = this.c;
        int paddingRight = inVar.getPaddingRight() + size;
        int M = paddingRight - hl.M(16.0f);
        inVar.measure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(inVar.getPaddingRight() + hl.M(32.0f), TLObject.FLAG_31));
        this.d.measure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hl.M(20.0f), TLObject.FLAG_31));
        setMeasuredDimension(paddingRight, View.MeasureSpec.getSize(i2));
    }
}
