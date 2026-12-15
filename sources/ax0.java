// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.util.SparseIntArray;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ax0 {
    public final SparseIntArray a = new SparseIntArray();
    public final SparseIntArray b = new SparseIntArray();
    public final int[] c = {gyb.A6, gyb.o8, gyb.A8, gyb.y8, gyb.z8, gyb.C5, gyb.rj};
    public float d;

    public final int a(int i) {
        return hp2.f(this.d, this.a.get(i), this.b.get(i));
    }

    public final void b(a aVar, float f) {
        this.d = f;
        int i = gyb.A6;
        aVar.setTitleColor(a(i));
        aVar.setSubtitleColor(gyb.p1(0.45f, a(i)));
        aVar.L(a(i), false);
        ImageView imageView = aVar.e;
        if (imageView != null) {
            imageView.setColorFilter(new PorterDuffColorFilter(a(i), PorterDuff.Mode.SRC_IN));
        }
        aVar.K(a(gyb.o8), false);
    }

    public final void c(SparseIntArray sparseIntArray, int i, cyb cybVar) {
        int i2;
        int[] iArr = this.c;
        int i3 = 0;
        if (i == 0) {
            while (i3 < iArr.length) {
                int i4 = iArr[i3];
                sparseIntArray.put(i4, gyb.u0(i4, cybVar));
                i3++;
            }
            return;
        }
        int i5 = hp2.h(i) < 0.5d ? -1 : -16777216;
        int o = hp2.o(i5, 60);
        while (i3 < iArr.length) {
            int i6 = iArr[i3];
            if (i6 == gyb.A8 || i6 == gyb.y8 || i6 == gyb.z8 || i6 == (i2 = gyb.C5)) {
                sparseIntArray.put(i6, gyb.u0(i6, cybVar));
            } else if (i6 == gyb.rj) {
                sparseIntArray.put(i6, hp2.f(0.5f, i, i5));
            } else if (i6 == gyb.o8 || i6 == i2) {
                sparseIntArray.put(i6, o);
            } else {
                sparseIntArray.put(i6, i5);
            }
            i3++;
        }
    }
}
