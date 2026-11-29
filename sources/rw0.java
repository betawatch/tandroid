// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.util.SparseIntArray;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class rw0 {
    public final SparseIntArray a = new SparseIntArray();
    public final SparseIntArray b = new SparseIntArray();
    public final int[] c = {brb.G6, brb.u8, brb.G8, brb.E8, brb.F8, brb.I5, brb.zj};
    public float d;

    public final int a(int i) {
        return co2.f(this.d, this.a.get(i), this.b.get(i));
    }

    public final void b(a aVar, float f) {
        this.d = f;
        int i = brb.G6;
        aVar.setTitleColor(a(i));
        aVar.setSubtitleColor(brb.p1(0.45f, a(i)));
        aVar.I(a(i), false);
        ImageView imageView = aVar.e;
        if (imageView != null) {
            imageView.setColorFilter(new PorterDuffColorFilter(a(i), PorterDuff.Mode.SRC_IN));
        }
        aVar.H(a(brb.u8), false);
    }

    public final void c(SparseIntArray sparseIntArray, int i, wqb wqbVar) {
        int i2;
        int[] iArr = this.c;
        int i3 = 0;
        if (i == 0) {
            while (i3 < iArr.length) {
                int i4 = iArr[i3];
                sparseIntArray.put(i4, brb.v0(i4, wqbVar));
                i3++;
            }
            return;
        }
        int i5 = co2.h(i) < 0.5d ? -1 : -16777216;
        int p = co2.p(i5, 60);
        while (i3 < iArr.length) {
            int i6 = iArr[i3];
            if (i6 == brb.G8 || i6 == brb.E8 || i6 == brb.F8 || i6 == (i2 = brb.I5)) {
                sparseIntArray.put(i6, brb.v0(i6, wqbVar));
            } else if (i6 == brb.zj) {
                sparseIntArray.put(i6, co2.f(0.5f, i, i5));
            } else if (i6 == brb.u8 || i6 == i2) {
                sparseIntArray.put(i6, p);
            } else {
                sparseIntArray.put(i6, i5);
            }
            i3++;
        }
    }
}
