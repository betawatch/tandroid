// default package

import android.view.View;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class fl9 extends LinearLayout {
    public boolean a;

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        bl9 bl9Var = null;
        if (this.a) {
            i3 = 0;
        } else {
            i3 = 0;
            for (int i4 = 0; i4 < getChildCount(); i4++) {
                if (getChildAt(i4) instanceof jl9) {
                    bl9Var = ((jl9) getChildAt(i4)).e;
                    if (bl9Var.getAdapter().b() == bl9Var.getChildCount()) {
                        int childCount = bl9Var.getChildCount();
                        for (int i5 = 0; i5 < childCount; i5++) {
                            bl9Var.getChildAt(i5).measure(View.MeasureSpec.makeMeasureSpec(cn.M(1000.0f), 0), i2);
                            if (bl9Var.getChildAt(i5).getMeasuredWidth() > i3) {
                                i3 = bl9Var.getChildAt(i5).getMeasuredWidth();
                            }
                        }
                        i3 += cn.M(16.0f);
                    }
                }
            }
        }
        int size = View.MeasureSpec.getSize(i);
        if (size < cn.M(240.0f)) {
            size = cn.M(240.0f);
        }
        if (size > cn.M(280.0f)) {
            size = cn.M(280.0f);
        }
        if (size < 0) {
            size = 0;
        }
        if (i3 == 0 || i3 >= size) {
            i3 = size;
        }
        if (bl9Var != null) {
            for (int i6 = 0; i6 < bl9Var.getChildCount(); i6++) {
                bl9Var.getChildAt(i6).measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), i2);
            }
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), i2);
    }
}
