// default package

import android.view.View;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class pc9 extends LinearLayout {
    public boolean a;

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        lc9 lc9Var = null;
        if (this.a) {
            i3 = 0;
        } else {
            i3 = 0;
            for (int i4 = 0; i4 < getChildCount(); i4++) {
                if (getChildAt(i4) instanceof tc9) {
                    lc9Var = ((tc9) getChildAt(i4)).e;
                    if (lc9Var.getAdapter().b() == lc9Var.getChildCount()) {
                        int childCount = lc9Var.getChildCount();
                        for (int i5 = 0; i5 < childCount; i5++) {
                            lc9Var.getChildAt(i5).measure(View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), 0), i2);
                            if (lc9Var.getChildAt(i5).getMeasuredWidth() > i3) {
                                i3 = lc9Var.getChildAt(i5).getMeasuredWidth();
                            }
                        }
                        i3 += bm.M(16.0f);
                    }
                }
            }
        }
        int size = View.MeasureSpec.getSize(i);
        if (size < bm.M(240.0f)) {
            size = bm.M(240.0f);
        }
        if (size > bm.M(280.0f)) {
            size = bm.M(280.0f);
        }
        if (size < 0) {
            size = 0;
        }
        if (i3 == 0 || i3 >= size) {
            i3 = size;
        }
        if (lc9Var != null) {
            for (int i6 = 0; i6 < lc9Var.getChildCount(); i6++) {
                lc9Var.getChildAt(i6).measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), i2);
            }
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), i2);
    }
}
