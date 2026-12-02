// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.util.SparseIntArray;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class pw0 {
    public final SparseIntArray a = new SparseIntArray();
    public final SparseIntArray b = new SparseIntArray();
    public final int[] c = {xtb.G6, xtb.u8, xtb.G8, xtb.E8, xtb.F8, xtb.I5, xtb.zj};
    public float d;

    public final int a(int i) {
        return lo2.f(this.d, this.a.get(i), this.b.get(i));
    }

    public final void b(a aVar, float f) {
        this.d = f;
        int i = xtb.G6;
        aVar.setTitleColor(a(i));
        aVar.setSubtitleColor(xtb.p1(0.45f, a(i)));
        aVar.L(a(i), false);
        ImageView imageView = aVar.e;
        if (imageView != null) {
            imageView.setColorFilter(new PorterDuffColorFilter(a(i), PorterDuff.Mode.SRC_IN));
        }
        aVar.K(a(xtb.u8), false);
    }

    public final void c(SparseIntArray sparseIntArray, int i, stb stbVar) {
        int i2;
        int[] iArr = this.c;
        int i3 = 0;
        if (i == 0) {
            while (i3 < iArr.length) {
                int i4 = iArr[i3];
                sparseIntArray.put(i4, xtb.v0(i4, stbVar));
                i3++;
            }
            return;
        }
        int i5 = lo2.h(i) < 0.5d ? -1 : -16777216;
        int o = lo2.o(i5, 60);
        while (i3 < iArr.length) {
            int i6 = iArr[i3];
            if (i6 == xtb.G8 || i6 == xtb.E8 || i6 == xtb.F8 || i6 == (i2 = xtb.I5)) {
                sparseIntArray.put(i6, xtb.v0(i6, stbVar));
            } else if (i6 == xtb.zj) {
                sparseIntArray.put(i6, lo2.f(0.5f, i, i5));
            } else if (i6 == xtb.u8 || i6 == i2) {
                sparseIntArray.put(i6, o);
            } else {
                sparseIntArray.put(i6, i5);
            }
            i3++;
        }
    }
}
