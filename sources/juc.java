// default package

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import androidx.core.widget.NestedScrollView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class juc extends NestedScrollView {
    public boolean c0;
    public final /* synthetic */ kuc d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public juc(kuc kucVar, Context context) {
        super(context);
        this.d0 = kucVar;
    }

    @Override // androidx.core.widget.NestedScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.d0.A0();
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x002b, code lost:
    
        if (r8 < (cn.M(90.0f) + (r0 / 2))) goto L6;
     */
    @Override // androidx.core.widget.NestedScrollView, android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        LinearLayout linearLayout = this.d0.o1;
        measureChildWithMargins(linearLayout, i, 0, i2, 0);
        int measuredHeight = linearLayout.getMeasuredHeight();
        int i3 = (size / 5) << 1;
        if (measuredHeight - (size - i3) >= cn.M(90.0f)) {
        }
        i3 = size - measuredHeight;
        if (i3 < 0) {
            i3 = 0;
        }
        if (getPaddingTop() != i3) {
            this.c0 = true;
            setPadding(0, i3, 0, 0);
            this.c0 = false;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        this.d0.A0();
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.c0) {
            return;
        }
        super.requestLayout();
    }
}
