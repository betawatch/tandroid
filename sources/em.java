// default package

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class em extends FrameLayout {
    public boolean a;
    public int b;
    public ko c;
    public ko d;

    public ko getSubtitleTextView() {
        return this.d;
    }

    public ko getTitle() {
        return this.c;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        ko koVar = this.d;
        ko koVar2 = this.c;
        int E = wz8.E(42.0f, a.getCurrentActionBarHeight(), 2) + (this.a ? cm.m : 0);
        int i5 = this.b;
        if (koVar.getVisibility() != 8) {
            koVar2.layout(i5, (cm.M(1.0f) + E) - koVar2.getPaddingTop(), koVar2.getMeasuredWidth() + i5, koVar2.getPaddingBottom() + ((cm.M(1.3f) + (koVar2.getTextHeight() + E)) - koVar2.getPaddingTop()));
        } else {
            koVar2.layout(i5, (cm.M(11.0f) + E) - koVar2.getPaddingTop(), koVar2.getMeasuredWidth() + i5, koVar2.getPaddingBottom() + ((cm.M(11.0f) + (koVar2.getTextHeight() + E)) - koVar2.getPaddingTop()));
        }
        koVar.layout(i5, cm.M(20.0f) + E, koVar.getMeasuredWidth() + i5, cm.M(24.0f) + koVar.getTextHeight() + E);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        ko koVar = this.c;
        int paddingRight = koVar.getPaddingRight() + size;
        int M = paddingRight - cm.M(16.0f);
        koVar.measure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(koVar.getPaddingRight() + cm.M(32.0f), TLObject.FLAG_31));
        this.d.measure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cm.M(20.0f), TLObject.FLAG_31));
        setMeasuredDimension(paddingRight, View.MeasureSpec.getSize(i2));
    }
}
