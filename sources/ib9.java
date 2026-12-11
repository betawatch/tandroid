// default package

import android.view.View;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ib9 extends LinearLayout {
    public boolean a;

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        eb9 eb9Var = null;
        if (this.a) {
            i3 = 0;
        } else {
            i3 = 0;
            for (int i4 = 0; i4 < getChildCount(); i4++) {
                if (getChildAt(i4) instanceof mb9) {
                    eb9Var = ((mb9) getChildAt(i4)).e;
                    if (eb9Var.getAdapter().b() == eb9Var.getChildCount()) {
                        int childCount = eb9Var.getChildCount();
                        for (int i5 = 0; i5 < childCount; i5++) {
                            eb9Var.getChildAt(i5).measure(View.MeasureSpec.makeMeasureSpec(am.M(1000.0f), 0), i2);
                            if (eb9Var.getChildAt(i5).getMeasuredWidth() > i3) {
                                i3 = eb9Var.getChildAt(i5).getMeasuredWidth();
                            }
                        }
                        i3 += am.M(16.0f);
                    }
                }
            }
        }
        int size = View.MeasureSpec.getSize(i);
        if (size < am.M(240.0f)) {
            size = am.M(240.0f);
        }
        if (size > am.M(280.0f)) {
            size = am.M(280.0f);
        }
        if (size < 0) {
            size = 0;
        }
        if (i3 == 0 || i3 >= size) {
            i3 = size;
        }
        if (eb9Var != null) {
            for (int i6 = 0; i6 < eb9Var.getChildCount(); i6++) {
                eb9Var.getChildAt(i6).measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), i2);
            }
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), i2);
    }
}
