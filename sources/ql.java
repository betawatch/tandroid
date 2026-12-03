// default package

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class ql extends FrameLayout {
    public boolean a;
    public int b;
    public un c;
    public un d;

    public un getSubtitleTextView() {
        return this.d;
    }

    public un getTitle() {
        return this.c;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        un unVar = this.d;
        un unVar2 = this.c;
        int D = op8.D(42.0f, a.getCurrentActionBarHeight(), 2) + (this.a ? ol.m : 0);
        int i5 = this.b;
        if (unVar.getVisibility() != 8) {
            unVar2.layout(i5, (ol.M(1.0f) + D) - unVar2.getPaddingTop(), unVar2.getMeasuredWidth() + i5, unVar2.getPaddingBottom() + ((ol.M(1.3f) + (unVar2.getTextHeight() + D)) - unVar2.getPaddingTop()));
        } else {
            unVar2.layout(i5, (ol.M(11.0f) + D) - unVar2.getPaddingTop(), unVar2.getMeasuredWidth() + i5, unVar2.getPaddingBottom() + ((ol.M(11.0f) + (unVar2.getTextHeight() + D)) - unVar2.getPaddingTop()));
        }
        unVar.layout(i5, ol.M(20.0f) + D, unVar.getMeasuredWidth() + i5, ol.M(24.0f) + unVar.getTextHeight() + D);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        un unVar = this.c;
        int paddingRight = unVar.getPaddingRight() + size;
        int M = paddingRight - ol.M(16.0f);
        unVar.measure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(unVar.getPaddingRight() + ol.M(32.0f), TLObject.FLAG_31));
        this.d.measure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ol.M(20.0f), TLObject.FLAG_31));
        setMeasuredDimension(paddingRight, View.MeasureSpec.getSize(i2));
    }
}
