// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.util.SparseIntArray;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class sv0 {
    public final SparseIntArray a = new SparseIntArray();
    public final SparseIntArray b = new SparseIntArray();
    public final int[] c = {xrb.G6, xrb.u8, xrb.G8, xrb.E8, xrb.F8, xrb.I5, xrb.zj};
    public float d;

    public final int a(int i) {
        return fn2.f(this.d, this.a.get(i), this.b.get(i));
    }

    public final void b(a aVar, float f) {
        this.d = f;
        int i = xrb.G6;
        aVar.setTitleColor(a(i));
        aVar.setSubtitleColor(xrb.p1(0.45f, a(i)));
        aVar.H(a(i), false);
        ImageView imageView = aVar.e;
        if (imageView != null) {
            imageView.setColorFilter(new PorterDuffColorFilter(a(i), PorterDuff.Mode.SRC_IN));
        }
        aVar.G(a(xrb.u8), false);
    }

    public final void c(SparseIntArray sparseIntArray, int i, trb trbVar) {
        int i2;
        int[] iArr = this.c;
        int i3 = 0;
        if (i == 0) {
            while (i3 < iArr.length) {
                int i4 = iArr[i3];
                sparseIntArray.put(i4, xrb.v0(i4, trbVar));
                i3++;
            }
            return;
        }
        int i5 = fn2.h(i) < 0.5d ? -1 : -16777216;
        int o = fn2.o(i5, 60);
        while (i3 < iArr.length) {
            int i6 = iArr[i3];
            if (i6 == xrb.G8 || i6 == xrb.E8 || i6 == xrb.F8 || i6 == (i2 = xrb.I5)) {
                sparseIntArray.put(i6, xrb.v0(i6, trbVar));
            } else if (i6 == xrb.zj) {
                sparseIntArray.put(i6, fn2.f(0.5f, i, i5));
            } else if (i6 == xrb.u8 || i6 == i2) {
                sparseIntArray.put(i6, o);
            } else {
                sparseIntArray.put(i6, i5);
            }
            i3++;
        }
    }
}
