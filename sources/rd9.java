// default package

import android.view.View;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class rd9 extends LinearLayout {
    public boolean a;

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        nd9 nd9Var = null;
        if (this.a) {
            i3 = 0;
        } else {
            i3 = 0;
            for (int i4 = 0; i4 < getChildCount(); i4++) {
                if (getChildAt(i4) instanceof vd9) {
                    nd9Var = ((vd9) getChildAt(i4)).e;
                    if (nd9Var.getAdapter().b() == nd9Var.getChildCount()) {
                        int childCount = nd9Var.getChildCount();
                        for (int i5 = 0; i5 < childCount; i5++) {
                            nd9Var.getChildAt(i5).measure(View.MeasureSpec.makeMeasureSpec(nm.M(1000.0f), 0), i2);
                            if (nd9Var.getChildAt(i5).getMeasuredWidth() > i3) {
                                i3 = nd9Var.getChildAt(i5).getMeasuredWidth();
                            }
                        }
                        i3 += nm.M(16.0f);
                    }
                }
            }
        }
        int size = View.MeasureSpec.getSize(i);
        if (size < nm.M(240.0f)) {
            size = nm.M(240.0f);
        }
        if (size > nm.M(280.0f)) {
            size = nm.M(280.0f);
        }
        if (size < 0) {
            size = 0;
        }
        if (i3 == 0 || i3 >= size) {
            i3 = size;
        }
        if (nd9Var != null) {
            for (int i6 = 0; i6 < nd9Var.getChildCount(); i6++) {
                nd9Var.getChildAt(i6).measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), i2);
            }
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), i2);
    }
}
