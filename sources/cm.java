// default package

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class cm extends FrameLayout {
    public boolean a;
    public int b;
    public io c;
    public io d;

    public io getSubtitleTextView() {
        return this.d;
    }

    public io getTitle() {
        return this.c;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        io ioVar = this.d;
        io ioVar2 = this.c;
        int E = zr8.E(42.0f, a.getCurrentActionBarHeight(), 2) + (this.a ? am.m : 0);
        int i5 = this.b;
        if (ioVar.getVisibility() != 8) {
            ioVar2.layout(i5, (am.M(1.0f) + E) - ioVar2.getPaddingTop(), ioVar2.getMeasuredWidth() + i5, ioVar2.getPaddingBottom() + ((am.M(1.3f) + (ioVar2.getTextHeight() + E)) - ioVar2.getPaddingTop()));
        } else {
            ioVar2.layout(i5, (am.M(11.0f) + E) - ioVar2.getPaddingTop(), ioVar2.getMeasuredWidth() + i5, ioVar2.getPaddingBottom() + ((am.M(11.0f) + (ioVar2.getTextHeight() + E)) - ioVar2.getPaddingTop()));
        }
        ioVar.layout(i5, am.M(20.0f) + E, ioVar.getMeasuredWidth() + i5, am.M(24.0f) + ioVar.getTextHeight() + E);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        io ioVar = this.c;
        int paddingRight = ioVar.getPaddingRight() + size;
        int M = paddingRight - am.M(16.0f);
        ioVar.measure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ioVar.getPaddingRight() + am.M(32.0f), TLObject.FLAG_31));
        this.d.measure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(am.M(20.0f), TLObject.FLAG_31));
        setMeasuredDimension(paddingRight, View.MeasureSpec.getSize(i2));
    }
}
