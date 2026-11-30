// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.util.SparseIntArray;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class sv0 {
    public final SparseIntArray a = new SparseIntArray();
    public final SparseIntArray b = new SparseIntArray();
    public final int[] c = {pqb.G6, pqb.u8, pqb.G8, pqb.E8, pqb.F8, pqb.I5, pqb.zj};
    public float d;

    public final int a(int i) {
        return en2.f(this.d, this.a.get(i), this.b.get(i));
    }

    public final void b(a aVar, float f) {
        this.d = f;
        int i = pqb.G6;
        aVar.setTitleColor(a(i));
        aVar.setSubtitleColor(pqb.p1(0.45f, a(i)));
        aVar.H(a(i), false);
        ImageView imageView = aVar.e;
        if (imageView != null) {
            imageView.setColorFilter(new PorterDuffColorFilter(a(i), PorterDuff.Mode.SRC_IN));
        }
        aVar.G(a(pqb.u8), false);
    }

    public final void c(SparseIntArray sparseIntArray, int i, kqb kqbVar) {
        int i2;
        int[] iArr = this.c;
        int i3 = 0;
        if (i == 0) {
            while (i3 < iArr.length) {
                int i4 = iArr[i3];
                sparseIntArray.put(i4, pqb.v0(i4, kqbVar));
                i3++;
            }
            return;
        }
        int i5 = en2.h(i) < 0.5d ? -1 : -16777216;
        int o = en2.o(i5, 60);
        while (i3 < iArr.length) {
            int i6 = iArr[i3];
            if (i6 == pqb.G8 || i6 == pqb.E8 || i6 == pqb.F8 || i6 == (i2 = pqb.I5)) {
                sparseIntArray.put(i6, pqb.v0(i6, kqbVar));
            } else if (i6 == pqb.zj) {
                sparseIntArray.put(i6, en2.f(0.5f, i, i5));
            } else if (i6 == pqb.u8 || i6 == i2) {
                sparseIntArray.put(i6, o);
            } else {
                sparseIntArray.put(i6, i5);
            }
            i3++;
        }
    }
}
