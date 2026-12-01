// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.util.SparseIntArray;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class dw0 {
    public final SparseIntArray a = new SparseIntArray();
    public final SparseIntArray b = new SparseIntArray();
    public final int[] c = {ctb.G6, ctb.u8, ctb.G8, ctb.E8, ctb.F8, ctb.I5, ctb.zj};
    public float d;

    public final int a(int i) {
        return yn2.f(this.d, this.a.get(i), this.b.get(i));
    }

    public final void b(a aVar, float f) {
        this.d = f;
        int i = ctb.G6;
        aVar.setTitleColor(a(i));
        aVar.setSubtitleColor(ctb.p1(0.45f, a(i)));
        aVar.L(a(i), false);
        ImageView imageView = aVar.e;
        if (imageView != null) {
            imageView.setColorFilter(new PorterDuffColorFilter(a(i), PorterDuff.Mode.SRC_IN));
        }
        aVar.K(a(ctb.u8), false);
    }

    public final void c(SparseIntArray sparseIntArray, int i, ysb ysbVar) {
        int i2;
        int[] iArr = this.c;
        int i3 = 0;
        if (i == 0) {
            while (i3 < iArr.length) {
                int i4 = iArr[i3];
                sparseIntArray.put(i4, ctb.v0(i4, ysbVar));
                i3++;
            }
            return;
        }
        int i5 = yn2.h(i) < 0.5d ? -1 : -16777216;
        int o = yn2.o(i5, 60);
        while (i3 < iArr.length) {
            int i6 = iArr[i3];
            if (i6 == ctb.G8 || i6 == ctb.E8 || i6 == ctb.F8 || i6 == (i2 = ctb.I5)) {
                sparseIntArray.put(i6, ctb.v0(i6, ysbVar));
            } else if (i6 == ctb.zj) {
                sparseIntArray.put(i6, yn2.f(0.5f, i, i5));
            } else if (i6 == ctb.u8 || i6 == i2) {
                sparseIntArray.put(i6, o);
            } else {
                sparseIntArray.put(i6, i5);
            }
            i3++;
        }
    }
}
