// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.util.SparseIntArray;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class iy0 {
    public final SparseIntArray a = new SparseIntArray();
    public final SparseIntArray b = new SparseIntArray();
    public final int[] c = {ord.A6, ord.o8, ord.A8, ord.y8, ord.z8, ord.C5, ord.rj};
    public float d;

    public final int a(int i) {
        return gr2.f(this.d, this.a.get(i), this.b.get(i));
    }

    public final void b(a aVar, float f) {
        this.d = f;
        int i = ord.A6;
        aVar.setTitleColor(a(i));
        aVar.setSubtitleColor(ord.q1(0.45f, a(i)));
        aVar.L(a(i), false);
        ImageView imageView = aVar.e;
        if (imageView != null) {
            imageView.setColorFilter(new PorterDuffColorFilter(a(i), PorterDuff.Mode.SRC_IN));
        }
        aVar.K(a(ord.o8), false);
    }

    public final void c(SparseIntArray sparseIntArray, int i, krd krdVar) {
        int i2;
        int[] iArr = this.c;
        int i3 = 0;
        if (i == 0) {
            while (i3 < iArr.length) {
                int i4 = iArr[i3];
                sparseIntArray.put(i4, ord.u0(i4, krdVar));
                i3++;
            }
            return;
        }
        int i5 = gr2.h(i) < 0.5d ? -1 : -16777216;
        int p = gr2.p(i5, 60);
        while (i3 < iArr.length) {
            int i6 = iArr[i3];
            if (i6 == ord.A8 || i6 == ord.y8 || i6 == ord.z8 || i6 == (i2 = ord.C5)) {
                sparseIntArray.put(i6, ord.u0(i6, krdVar));
            } else if (i6 == ord.rj) {
                sparseIntArray.put(i6, gr2.f(0.5f, i, i5));
            } else if (i6 == ord.o8 || i6 == i2) {
                sparseIntArray.put(i6, p);
            } else {
                sparseIntArray.put(i6, i5);
            }
            i3++;
        }
    }
}
