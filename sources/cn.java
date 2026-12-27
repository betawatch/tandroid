// default package

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class cn extends FrameLayout {
    public boolean a;
    public int b;
    public ip c;
    public ip d;

    public ip getSubtitleTextView() {
        return this.d;
    }

    public ip getTitle() {
        return this.c;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        ip ipVar = this.d;
        ip ipVar2 = this.c;
        int E = g09.E(42.0f, a.getCurrentActionBarHeight(), 2) + (this.a ? an.m : 0);
        int i5 = this.b;
        if (ipVar.getVisibility() != 8) {
            ipVar2.layout(i5, (an.M(1.0f) + E) - ipVar2.getPaddingTop(), ipVar2.getMeasuredWidth() + i5, ipVar2.getPaddingBottom() + ((an.M(1.3f) + (ipVar2.getTextHeight() + E)) - ipVar2.getPaddingTop()));
        } else {
            ipVar2.layout(i5, (an.M(11.0f) + E) - ipVar2.getPaddingTop(), ipVar2.getMeasuredWidth() + i5, ipVar2.getPaddingBottom() + ((an.M(11.0f) + (ipVar2.getTextHeight() + E)) - ipVar2.getPaddingTop()));
        }
        ipVar.layout(i5, an.M(20.0f) + E, ipVar.getMeasuredWidth() + i5, an.M(24.0f) + ipVar.getTextHeight() + E);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        ip ipVar = this.c;
        int paddingRight = ipVar.getPaddingRight() + size;
        int M = paddingRight - an.M(16.0f);
        ipVar.measure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ipVar.getPaddingRight() + an.M(32.0f), TLObject.FLAG_31));
        this.d.measure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(an.M(20.0f), TLObject.FLAG_31));
        setMeasuredDimension(paddingRight, View.MeasureSpec.getSize(i2));
    }
}
