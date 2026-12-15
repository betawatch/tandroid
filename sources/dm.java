// default package

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class dm extends FrameLayout {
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
        int E = zs8.E(42.0f, a.getCurrentActionBarHeight(), 2) + (this.a ? bm.m : 0);
        int i5 = this.b;
        if (joVar.getVisibility() != 8) {
            joVar2.layout(i5, (bm.M(1.0f) + E) - joVar2.getPaddingTop(), joVar2.getMeasuredWidth() + i5, joVar2.getPaddingBottom() + ((bm.M(1.3f) + (joVar2.getTextHeight() + E)) - joVar2.getPaddingTop()));
        } else {
            joVar2.layout(i5, (bm.M(11.0f) + E) - joVar2.getPaddingTop(), joVar2.getMeasuredWidth() + i5, joVar2.getPaddingBottom() + ((bm.M(11.0f) + (joVar2.getTextHeight() + E)) - joVar2.getPaddingTop()));
        }
        joVar.layout(i5, bm.M(20.0f) + E, joVar.getMeasuredWidth() + i5, bm.M(24.0f) + joVar.getTextHeight() + E);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        jo joVar = this.c;
        int paddingRight = joVar.getPaddingRight() + size;
        int M = paddingRight - bm.M(16.0f);
        joVar.measure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(joVar.getPaddingRight() + bm.M(32.0f), TLObject.FLAG_31));
        this.d.measure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), TLObject.FLAG_31));
        setMeasuredDimension(paddingRight, View.MeasureSpec.getSize(i2));
    }
}
