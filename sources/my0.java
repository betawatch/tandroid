// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.util.SparseIntArray;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class my0 {
    public final SparseIntArray a = new SparseIntArray();
    public final SparseIntArray b = new SparseIntArray();
    public final int[] c = {d7c.A6, d7c.o8, d7c.A8, d7c.y8, d7c.z8, d7c.C5, d7c.rj};
    public float d;

    public final int a(int i) {
        return mr2.f(this.d, this.a.get(i), this.b.get(i));
    }

    public final void b(a aVar, float f) {
        this.d = f;
        int i = d7c.A6;
        aVar.setTitleColor(a(i));
        aVar.setSubtitleColor(d7c.q1(0.45f, a(i)));
        aVar.M(a(i), false);
        ImageView imageView = aVar.e;
        if (imageView != null) {
            imageView.setColorFilter(new PorterDuffColorFilter(a(i), PorterDuff.Mode.SRC_IN));
        }
        aVar.L(a(d7c.o8), false);
    }

    public final void c(SparseIntArray sparseIntArray, int i, z6c z6cVar) {
        int i2;
        int[] iArr = this.c;
        int i3 = 0;
        if (i == 0) {
            while (i3 < iArr.length) {
                int i4 = iArr[i3];
                sparseIntArray.put(i4, d7c.u0(i4, z6cVar));
                i3++;
            }
            return;
        }
        int i5 = mr2.h(i) < 0.5d ? -1 : -16777216;
        int p = mr2.p(i5, 60);
        while (i3 < iArr.length) {
            int i6 = iArr[i3];
            if (i6 == d7c.A8 || i6 == d7c.y8 || i6 == d7c.z8 || i6 == (i2 = d7c.C5)) {
                sparseIntArray.put(i6, d7c.u0(i6, z6cVar));
            } else if (i6 == d7c.rj) {
                sparseIntArray.put(i6, mr2.f(0.5f, i, i5));
            } else if (i6 == d7c.o8 || i6 == i2) {
                sparseIntArray.put(i6, p);
            } else {
                sparseIntArray.put(i6, i5);
            }
            i3++;
        }
    }
}
