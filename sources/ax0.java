// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.util.SparseIntArray;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ax0 {
    public final SparseIntArray a = new SparseIntArray();
    public final SparseIntArray b = new SparseIntArray();
    public final int[] c = {jwb.G6, jwb.u8, jwb.G8, jwb.E8, jwb.F8, jwb.I5, jwb.xj};
    public float d;

    public final int a(int i) {
        return vo2.f(this.d, this.a.get(i), this.b.get(i));
    }

    public final void b(a aVar, float f) {
        this.d = f;
        int i = jwb.G6;
        aVar.setTitleColor(a(i));
        aVar.setSubtitleColor(jwb.r1(0.45f, a(i)));
        aVar.L(a(i), false);
        ImageView imageView = aVar.e;
        if (imageView != null) {
            imageView.setColorFilter(new PorterDuffColorFilter(a(i), PorterDuff.Mode.SRC_IN));
        }
        aVar.K(a(jwb.u8), false);
    }

    public final void c(SparseIntArray sparseIntArray, int i, ewb ewbVar) {
        int i2;
        int[] iArr = this.c;
        int i3 = 0;
        if (i == 0) {
            while (i3 < iArr.length) {
                int i4 = iArr[i3];
                sparseIntArray.put(i4, jwb.w0(i4, ewbVar));
                i3++;
            }
            return;
        }
        int i5 = vo2.h(i) < 0.5d ? -1 : -16777216;
        int o = vo2.o(i5, 60);
        while (i3 < iArr.length) {
            int i6 = iArr[i3];
            if (i6 == jwb.G8 || i6 == jwb.E8 || i6 == jwb.F8 || i6 == (i2 = jwb.I5)) {
                sparseIntArray.put(i6, jwb.w0(i6, ewbVar));
            } else if (i6 == jwb.xj) {
                sparseIntArray.put(i6, vo2.f(0.5f, i, i5));
            } else if (i6 == jwb.u8 || i6 == i2) {
                sparseIntArray.put(i6, o);
            } else {
                sparseIntArray.put(i6, i5);
            }
            i3++;
        }
    }
}
