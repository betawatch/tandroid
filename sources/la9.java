// default package

import android.view.View;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class la9 extends LinearLayout {
    public boolean a;

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        ha9 ha9Var = null;
        if (this.a) {
            i3 = 0;
        } else {
            i3 = 0;
            for (int i4 = 0; i4 < getChildCount(); i4++) {
                if (getChildAt(i4) instanceof pa9) {
                    ha9Var = ((pa9) getChildAt(i4)).e;
                    if (ha9Var.getAdapter().b() == ha9Var.getChildCount()) {
                        int childCount = ha9Var.getChildCount();
                        for (int i5 = 0; i5 < childCount; i5++) {
                            ha9Var.getChildAt(i5).measure(View.MeasureSpec.makeMeasureSpec(ul.M(1000.0f), 0), i2);
                            if (ha9Var.getChildAt(i5).getMeasuredWidth() > i3) {
                                i3 = ha9Var.getChildAt(i5).getMeasuredWidth();
                            }
                        }
                        i3 += ul.M(16.0f);
                    }
                }
            }
        }
        int size = View.MeasureSpec.getSize(i);
        if (size < ul.M(240.0f)) {
            size = ul.M(240.0f);
        }
        if (size > ul.M(280.0f)) {
            size = ul.M(280.0f);
        }
        if (size < 0) {
            size = 0;
        }
        if (i3 == 0 || i3 >= size) {
            i3 = size;
        }
        if (ha9Var != null) {
            for (int i6 = 0; i6 < ha9Var.getChildCount(); i6++) {
                ha9Var.getChildAt(i6).measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), i2);
            }
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), i2);
    }
}
