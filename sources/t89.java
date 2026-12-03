// default package

import android.view.View;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class t89 extends LinearLayout {
    public boolean a;

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        p89 p89Var = null;
        if (this.a) {
            i3 = 0;
        } else {
            i3 = 0;
            for (int i4 = 0; i4 < getChildCount(); i4++) {
                if (getChildAt(i4) instanceof x89) {
                    p89Var = ((x89) getChildAt(i4)).e;
                    if (p89Var.getAdapter().b() == p89Var.getChildCount()) {
                        int childCount = p89Var.getChildCount();
                        for (int i5 = 0; i5 < childCount; i5++) {
                            p89Var.getChildAt(i5).measure(View.MeasureSpec.makeMeasureSpec(ol.M(1000.0f), 0), i2);
                            if (p89Var.getChildAt(i5).getMeasuredWidth() > i3) {
                                i3 = p89Var.getChildAt(i5).getMeasuredWidth();
                            }
                        }
                        i3 += ol.M(16.0f);
                    }
                }
            }
        }
        int size = View.MeasureSpec.getSize(i);
        if (size < ol.M(240.0f)) {
            size = ol.M(240.0f);
        }
        if (size > ol.M(280.0f)) {
            size = ol.M(280.0f);
        }
        if (size < 0) {
            size = 0;
        }
        if (i3 == 0 || i3 >= size) {
            i3 = size;
        }
        if (p89Var != null) {
            for (int i6 = 0; i6 < p89Var.getChildCount(); i6++) {
                p89Var.getChildAt(i6).measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), i2);
            }
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), i2);
    }
}
