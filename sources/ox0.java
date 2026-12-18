// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.util.SparseIntArray;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ox0 {
    public final SparseIntArray a = new SparseIntArray();
    public final SparseIntArray b = new SparseIntArray();
    public final int[] c = {j6c.A6, j6c.o8, j6c.A8, j6c.y8, j6c.z8, j6c.C5, j6c.rj};
    public float d;

    public final int a(int i) {
        return lq2.f(this.d, this.a.get(i), this.b.get(i));
    }

    public final void b(a aVar, float f) {
        this.d = f;
        int i = j6c.A6;
        aVar.setTitleColor(a(i));
        aVar.setSubtitleColor(j6c.p1(0.45f, a(i)));
        aVar.J(a(i), false);
        ImageView imageView = aVar.e;
        if (imageView != null) {
            imageView.setColorFilter(new PorterDuffColorFilter(a(i), PorterDuff.Mode.SRC_IN));
        }
        aVar.I(a(j6c.o8), false);
    }

    public final void c(SparseIntArray sparseIntArray, int i, f6c f6cVar) {
        int i2;
        int[] iArr = this.c;
        int i3 = 0;
        if (i == 0) {
            while (i3 < iArr.length) {
                int i4 = iArr[i3];
                sparseIntArray.put(i4, j6c.u0(i4, f6cVar));
                i3++;
            }
            return;
        }
        int i5 = lq2.h(i) < 0.5d ? -1 : -16777216;
        int o = lq2.o(i5, 60);
        while (i3 < iArr.length) {
            int i6 = iArr[i3];
            if (i6 == j6c.A8 || i6 == j6c.y8 || i6 == j6c.z8 || i6 == (i2 = j6c.C5)) {
                sparseIntArray.put(i6, j6c.u0(i6, f6cVar));
            } else if (i6 == j6c.rj) {
                sparseIntArray.put(i6, lq2.f(0.5f, i, i5));
            } else if (i6 == j6c.o8 || i6 == i2) {
                sparseIntArray.put(i6, o);
            } else {
                sparseIntArray.put(i6, i5);
            }
            i3++;
        }
    }
}
