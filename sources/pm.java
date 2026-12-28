// default package

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class pm extends FrameLayout {
    public boolean a;
    public int b;
    public vo c;
    public vo d;

    public vo getSubtitleTextView() {
        return this.d;
    }

    public vo getTitle() {
        return this.c;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        vo voVar = this.d;
        vo voVar2 = this.c;
        int E = vs8.E(42.0f, a.getCurrentActionBarHeight(), 2) + (this.a ? nm.m : 0);
        int i5 = this.b;
        if (voVar.getVisibility() != 8) {
            voVar2.layout(i5, (nm.M(1.0f) + E) - voVar2.getPaddingTop(), voVar2.getMeasuredWidth() + i5, voVar2.getPaddingBottom() + ((nm.M(1.3f) + (voVar2.getTextHeight() + E)) - voVar2.getPaddingTop()));
        } else {
            voVar2.layout(i5, (nm.M(11.0f) + E) - voVar2.getPaddingTop(), voVar2.getMeasuredWidth() + i5, voVar2.getPaddingBottom() + ((nm.M(11.0f) + (voVar2.getTextHeight() + E)) - voVar2.getPaddingTop()));
        }
        voVar.layout(i5, nm.M(20.0f) + E, voVar.getMeasuredWidth() + i5, nm.M(24.0f) + voVar.getTextHeight() + E);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        vo voVar = this.c;
        int paddingRight = voVar.getPaddingRight() + size;
        int M = paddingRight - nm.M(16.0f);
        voVar.measure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(voVar.getPaddingRight() + nm.M(32.0f), TLObject.FLAG_31));
        this.d.measure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(nm.M(20.0f), TLObject.FLAG_31));
        setMeasuredDimension(paddingRight, View.MeasureSpec.getSize(i2));
    }
}
