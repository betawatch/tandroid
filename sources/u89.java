// default package

import android.view.View;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class u89 extends LinearLayout {
    public boolean a;

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        q89 q89Var = null;
        if (this.a) {
            i3 = 0;
        } else {
            i3 = 0;
            for (int i4 = 0; i4 < getChildCount(); i4++) {
                if (getChildAt(i4) instanceof y89) {
                    q89Var = ((y89) getChildAt(i4)).e;
                    if (q89Var.getAdapter().b() == q89Var.getChildCount()) {
                        int childCount = q89Var.getChildCount();
                        for (int i5 = 0; i5 < childCount; i5++) {
                            q89Var.getChildAt(i5).measure(View.MeasureSpec.makeMeasureSpec(pl.M(1000.0f), 0), i2);
                            if (q89Var.getChildAt(i5).getMeasuredWidth() > i3) {
                                i3 = q89Var.getChildAt(i5).getMeasuredWidth();
                            }
                        }
                        i3 += pl.M(16.0f);
                    }
                }
            }
        }
        int size = View.MeasureSpec.getSize(i);
        if (size < pl.M(240.0f)) {
            size = pl.M(240.0f);
        }
        if (size > pl.M(280.0f)) {
            size = pl.M(280.0f);
        }
        if (size < 0) {
            size = 0;
        }
        if (i3 == 0 || i3 >= size) {
            i3 = size;
        }
        if (q89Var != null) {
            for (int i6 = 0; i6 < q89Var.getChildCount(); i6++) {
                q89Var.getChildAt(i6).measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), i2);
            }
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), i2);
    }
}
