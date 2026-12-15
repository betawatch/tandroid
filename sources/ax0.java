// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.util.SparseIntArray;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ax0 {
    public final SparseIntArray a = new SparseIntArray();
    public final SparseIntArray b = new SparseIntArray();
    public final int[] c = {cyb.A6, cyb.o8, cyb.A8, cyb.y8, cyb.z8, cyb.C5, cyb.rj};
    public float d;

    public final int a(int i) {
        return hp2.f(this.d, this.a.get(i), this.b.get(i));
    }

    public final void b(a aVar, float f) {
        this.d = f;
        int i = cyb.A6;
        aVar.setTitleColor(a(i));
        aVar.setSubtitleColor(cyb.p1(0.45f, a(i)));
        aVar.L(a(i), false);
        ImageView imageView = aVar.e;
        if (imageView != null) {
            imageView.setColorFilter(new PorterDuffColorFilter(a(i), PorterDuff.Mode.SRC_IN));
        }
        aVar.K(a(cyb.o8), false);
    }

    public final void c(SparseIntArray sparseIntArray, int i, yxb yxbVar) {
        int i2;
        int[] iArr = this.c;
        int i3 = 0;
        if (i == 0) {
            while (i3 < iArr.length) {
                int i4 = iArr[i3];
                sparseIntArray.put(i4, cyb.u0(i4, yxbVar));
                i3++;
            }
            return;
        }
        int i5 = hp2.h(i) < 0.5d ? -1 : -16777216;
        int o = hp2.o(i5, 60);
        while (i3 < iArr.length) {
            int i6 = iArr[i3];
            if (i6 == cyb.A8 || i6 == cyb.y8 || i6 == cyb.z8 || i6 == (i2 = cyb.C5)) {
                sparseIntArray.put(i6, cyb.u0(i6, yxbVar));
            } else if (i6 == cyb.rj) {
                sparseIntArray.put(i6, hp2.f(0.5f, i, i5));
            } else if (i6 == cyb.o8 || i6 == i2) {
                sparseIntArray.put(i6, o);
            } else {
                sparseIntArray.put(i6, i5);
            }
            i3++;
        }
    }
}
