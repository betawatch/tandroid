// default package

import android.view.View;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class c89 extends LinearLayout {
    public boolean a;

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        y79 y79Var = null;
        if (this.a) {
            i3 = 0;
        } else {
            i3 = 0;
            for (int i4 = 0; i4 < getChildCount(); i4++) {
                if (getChildAt(i4) instanceof g89) {
                    y79Var = ((g89) getChildAt(i4)).e;
                    if (y79Var.getAdapter().b() == y79Var.getChildCount()) {
                        int childCount = y79Var.getChildCount();
                        for (int i5 = 0; i5 < childCount; i5++) {
                            y79Var.getChildAt(i5).measure(View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), 0), i2);
                            if (y79Var.getChildAt(i5).getMeasuredWidth() > i3) {
                                i3 = y79Var.getChildAt(i5).getMeasuredWidth();
                            }
                        }
                        i3 += gl.M(16.0f);
                    }
                }
            }
        }
        int size = View.MeasureSpec.getSize(i);
        if (size < gl.M(240.0f)) {
            size = gl.M(240.0f);
        }
        if (size > gl.M(280.0f)) {
            size = gl.M(280.0f);
        }
        if (size < 0) {
            size = 0;
        }
        if (i3 == 0 || i3 >= size) {
            i3 = size;
        }
        if (y79Var != null) {
            for (int i6 = 0; i6 < y79Var.getChildCount(); i6++) {
                y79Var.getChildAt(i6).measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), i2);
            }
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), i2);
    }
}
