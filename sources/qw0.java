// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.util.SparseIntArray;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class qw0 {
    public final SparseIntArray a = new SparseIntArray();
    public final SparseIntArray b = new SparseIntArray();
    public final int[] c = {lvb.G6, lvb.u8, lvb.G8, lvb.E8, lvb.F8, lvb.I5, lvb.zj};
    public float d;

    public final int a(int i) {
        return mo2.f(this.d, this.a.get(i), this.b.get(i));
    }

    public final void b(a aVar, float f) {
        this.d = f;
        int i = lvb.G6;
        aVar.setTitleColor(a(i));
        aVar.setSubtitleColor(lvb.p1(0.45f, a(i)));
        aVar.L(a(i), false);
        ImageView imageView = aVar.e;
        if (imageView != null) {
            imageView.setColorFilter(new PorterDuffColorFilter(a(i), PorterDuff.Mode.SRC_IN));
        }
        aVar.K(a(lvb.u8), false);
    }

    public final void c(SparseIntArray sparseIntArray, int i, hvb hvbVar) {
        int i2;
        int[] iArr = this.c;
        int i3 = 0;
        if (i == 0) {
            while (i3 < iArr.length) {
                int i4 = iArr[i3];
                sparseIntArray.put(i4, lvb.v0(i4, hvbVar));
                i3++;
            }
            return;
        }
        int i5 = mo2.h(i) < 0.5d ? -1 : -16777216;
        int o = mo2.o(i5, 60);
        while (i3 < iArr.length) {
            int i6 = iArr[i3];
            if (i6 == lvb.G8 || i6 == lvb.E8 || i6 == lvb.F8 || i6 == (i2 = lvb.I5)) {
                sparseIntArray.put(i6, lvb.v0(i6, hvbVar));
            } else if (i6 == lvb.zj) {
                sparseIntArray.put(i6, mo2.f(0.5f, i, i5));
            } else if (i6 == lvb.u8 || i6 == i2) {
                sparseIntArray.put(i6, o);
            } else {
                sparseIntArray.put(i6, i5);
            }
            i3++;
        }
    }
}
