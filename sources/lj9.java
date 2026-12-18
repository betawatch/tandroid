// default package

import android.view.View;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class lj9 extends LinearLayout {
    public boolean a;

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        hj9 hj9Var = null;
        if (this.a) {
            i3 = 0;
        } else {
            i3 = 0;
            for (int i4 = 0; i4 < getChildCount(); i4++) {
                if (getChildAt(i4) instanceof pj9) {
                    hj9Var = ((pj9) getChildAt(i4)).e;
                    if (hj9Var.getAdapter().b() == hj9Var.getChildCount()) {
                        int childCount = hj9Var.getChildCount();
                        for (int i5 = 0; i5 < childCount; i5++) {
                            hj9Var.getChildAt(i5).measure(View.MeasureSpec.makeMeasureSpec(cm.M(1000.0f), 0), i2);
                            if (hj9Var.getChildAt(i5).getMeasuredWidth() > i3) {
                                i3 = hj9Var.getChildAt(i5).getMeasuredWidth();
                            }
                        }
                        i3 += cm.M(16.0f);
                    }
                }
            }
        }
        int size = View.MeasureSpec.getSize(i);
        if (size < cm.M(240.0f)) {
            size = cm.M(240.0f);
        }
        if (size > cm.M(280.0f)) {
            size = cm.M(280.0f);
        }
        if (size < 0) {
            size = 0;
        }
        if (i3 == 0 || i3 >= size) {
            i3 = size;
        }
        if (hj9Var != null) {
            for (int i6 = 0; i6 < hj9Var.getChildCount(); i6++) {
                hj9Var.getChildAt(i6).measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), i2);
            }
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), i2);
    }
}
