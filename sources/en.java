// default package

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class en extends FrameLayout {
    public boolean a;
    public int b;
    public kp c;
    public kp d;

    public kp getSubtitleTextView() {
        return this.d;
    }

    public kp getTitle() {
        return this.c;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        kp kpVar = this.d;
        kp kpVar2 = this.c;
        int E = j19.E(42.0f, a.getCurrentActionBarHeight(), 2) + (this.a ? cn.m : 0);
        int i5 = this.b;
        if (kpVar.getVisibility() != 8) {
            kpVar2.layout(i5, (cn.M(1.0f) + E) - kpVar2.getPaddingTop(), kpVar2.getMeasuredWidth() + i5, kpVar2.getPaddingBottom() + ((cn.M(1.3f) + (kpVar2.getTextHeight() + E)) - kpVar2.getPaddingTop()));
        } else {
            kpVar2.layout(i5, (cn.M(11.0f) + E) - kpVar2.getPaddingTop(), kpVar2.getMeasuredWidth() + i5, kpVar2.getPaddingBottom() + ((cn.M(11.0f) + (kpVar2.getTextHeight() + E)) - kpVar2.getPaddingTop()));
        }
        kpVar.layout(i5, cn.M(20.0f) + E, kpVar.getMeasuredWidth() + i5, cn.M(24.0f) + kpVar.getTextHeight() + E);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        kp kpVar = this.c;
        int paddingRight = kpVar.getPaddingRight() + size;
        int M = paddingRight - cn.M(16.0f);
        kpVar.measure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(kpVar.getPaddingRight() + cn.M(32.0f), TLObject.FLAG_31));
        this.d.measure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cn.M(20.0f), TLObject.FLAG_31));
        setMeasuredDimension(paddingRight, View.MeasureSpec.getSize(i2));
    }
}
