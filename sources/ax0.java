// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.util.SparseIntArray;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ax0 {
    public final SparseIntArray a = new SparseIntArray();
    public final SparseIntArray b = new SparseIntArray();
    public final int[] c = {nwb.G6, nwb.u8, nwb.G8, nwb.E8, nwb.F8, nwb.I5, nwb.xj};
    public float d;

    public final int a(int i) {
        return vo2.f(this.d, this.a.get(i), this.b.get(i));
    }

    public final void b(a aVar, float f) {
        this.d = f;
        int i = nwb.G6;
        aVar.setTitleColor(a(i));
        aVar.setSubtitleColor(nwb.r1(0.45f, a(i)));
        aVar.L(a(i), false);
        ImageView imageView = aVar.e;
        if (imageView != null) {
            imageView.setColorFilter(new PorterDuffColorFilter(a(i), PorterDuff.Mode.SRC_IN));
        }
        aVar.K(a(nwb.u8), false);
    }

    public final void c(SparseIntArray sparseIntArray, int i, iwb iwbVar) {
        int i2;
        int[] iArr = this.c;
        int i3 = 0;
        if (i == 0) {
            while (i3 < iArr.length) {
                int i4 = iArr[i3];
                sparseIntArray.put(i4, nwb.w0(i4, iwbVar));
                i3++;
            }
            return;
        }
        int i5 = vo2.h(i) < 0.5d ? -1 : -16777216;
        int o = vo2.o(i5, 60);
        while (i3 < iArr.length) {
            int i6 = iArr[i3];
            if (i6 == nwb.G8 || i6 == nwb.E8 || i6 == nwb.F8 || i6 == (i2 = nwb.I5)) {
                sparseIntArray.put(i6, nwb.w0(i6, iwbVar));
            } else if (i6 == nwb.xj) {
                sparseIntArray.put(i6, vo2.f(0.5f, i, i5));
            } else if (i6 == nwb.u8 || i6 == i2) {
                sparseIntArray.put(i6, o);
            } else {
                sparseIntArray.put(i6, i5);
            }
            i3++;
        }
    }
}
