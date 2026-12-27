// default package

import android.view.View;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ak9 extends LinearLayout {
    public boolean a;

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        wj9 wj9Var = null;
        if (this.a) {
            i3 = 0;
        } else {
            i3 = 0;
            for (int i4 = 0; i4 < getChildCount(); i4++) {
                if (getChildAt(i4) instanceof ek9) {
                    wj9Var = ((ek9) getChildAt(i4)).e;
                    if (wj9Var.getAdapter().b() == wj9Var.getChildCount()) {
                        int childCount = wj9Var.getChildCount();
                        for (int i5 = 0; i5 < childCount; i5++) {
                            wj9Var.getChildAt(i5).measure(View.MeasureSpec.makeMeasureSpec(an.M(1000.0f), 0), i2);
                            if (wj9Var.getChildAt(i5).getMeasuredWidth() > i3) {
                                i3 = wj9Var.getChildAt(i5).getMeasuredWidth();
                            }
                        }
                        i3 += an.M(16.0f);
                    }
                }
            }
        }
        int size = View.MeasureSpec.getSize(i);
        if (size < an.M(240.0f)) {
            size = an.M(240.0f);
        }
        if (size > an.M(280.0f)) {
            size = an.M(280.0f);
        }
        if (size < 0) {
            size = 0;
        }
        if (i3 == 0 || i3 >= size) {
            i3 = size;
        }
        if (wj9Var != null) {
            for (int i6 = 0; i6 < wj9Var.getChildCount(); i6++) {
                wj9Var.getChildAt(i6).measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), i2);
            }
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), i2);
    }
}
