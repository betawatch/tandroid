// default package

import android.view.View;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class s49 extends LinearLayout {
    public boolean a;

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        b78 b78Var = null;
        if (this.a) {
            i3 = 0;
        } else {
            i3 = 0;
            for (int i4 = 0; i4 < getChildCount(); i4++) {
                if (getChildAt(i4) instanceof w49) {
                    b78Var = ((w49) getChildAt(i4)).e;
                    if (b78Var.getAdapter().b() == b78Var.getChildCount()) {
                        int childCount = b78Var.getChildCount();
                        for (int i5 = 0; i5 < childCount; i5++) {
                            b78Var.getChildAt(i5).measure(View.MeasureSpec.makeMeasureSpec(pm.M(1000.0f), 0), i2);
                            if (b78Var.getChildAt(i5).getMeasuredWidth() > i3) {
                                i3 = b78Var.getChildAt(i5).getMeasuredWidth();
                            }
                        }
                        i3 += pm.M(16.0f);
                    }
                }
            }
        }
        int size = View.MeasureSpec.getSize(i);
        if (size < pm.M(240.0f)) {
            size = pm.M(240.0f);
        }
        if (size > pm.M(280.0f)) {
            size = pm.M(280.0f);
        }
        if (size < 0) {
            size = 0;
        }
        if (i3 == 0 || i3 >= size) {
            i3 = size;
        }
        if (b78Var != null) {
            for (int i6 = 0; i6 < b78Var.getChildCount(); i6++) {
                b78Var.getChildAt(i6).measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), i2);
            }
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), i2);
    }
}
