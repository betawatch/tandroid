// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.util.SparseIntArray;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class iy0 {
    public final SparseIntArray a = new SparseIntArray();
    public final SparseIntArray b = new SparseIntArray();
    public final int[] c = {fqd.A6, fqd.o8, fqd.A8, fqd.y8, fqd.z8, fqd.C5, fqd.rj};
    public float d;

    public final int a(int i) {
        return fr2.f(this.d, this.a.get(i), this.b.get(i));
    }

    public final void b(a aVar, float f) {
        this.d = f;
        int i = fqd.A6;
        aVar.setTitleColor(a(i));
        aVar.setSubtitleColor(fqd.q1(0.45f, a(i)));
        aVar.L(a(i), false);
        ImageView imageView = aVar.e;
        if (imageView != null) {
            imageView.setColorFilter(new PorterDuffColorFilter(a(i), PorterDuff.Mode.SRC_IN));
        }
        aVar.K(a(fqd.o8), false);
    }

    public final void c(SparseIntArray sparseIntArray, int i, bqd bqdVar) {
        int i2;
        int[] iArr = this.c;
        int i3 = 0;
        if (i == 0) {
            while (i3 < iArr.length) {
                int i4 = iArr[i3];
                sparseIntArray.put(i4, fqd.u0(i4, bqdVar));
                i3++;
            }
            return;
        }
        int i5 = fr2.h(i) < 0.5d ? -1 : -16777216;
        int p = fr2.p(i5, 60);
        while (i3 < iArr.length) {
            int i6 = iArr[i3];
            if (i6 == fqd.A8 || i6 == fqd.y8 || i6 == fqd.z8 || i6 == (i2 = fqd.C5)) {
                sparseIntArray.put(i6, fqd.u0(i6, bqdVar));
            } else if (i6 == fqd.rj) {
                sparseIntArray.put(i6, fr2.f(0.5f, i, i5));
            } else if (i6 == fqd.o8 || i6 == i2) {
                sparseIntArray.put(i6, p);
            } else {
                sparseIntArray.put(i6, i5);
            }
            i3++;
        }
    }
}
