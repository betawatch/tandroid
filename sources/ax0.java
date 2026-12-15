// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.util.SparseIntArray;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ax0 {
    public final SparseIntArray a = new SparseIntArray();
    public final SparseIntArray b = new SparseIntArray();
    public final int[] c = {vxb.A6, vxb.o8, vxb.A8, vxb.y8, vxb.z8, vxb.C5, vxb.rj};
    public float d;

    public final int a(int i) {
        return hp2.f(this.d, this.a.get(i), this.b.get(i));
    }

    public final void b(a aVar, float f) {
        this.d = f;
        int i = vxb.A6;
        aVar.setTitleColor(a(i));
        aVar.setSubtitleColor(vxb.p1(0.45f, a(i)));
        aVar.L(a(i), false);
        ImageView imageView = aVar.e;
        if (imageView != null) {
            imageView.setColorFilter(new PorterDuffColorFilter(a(i), PorterDuff.Mode.SRC_IN));
        }
        aVar.K(a(vxb.o8), false);
    }

    public final void c(SparseIntArray sparseIntArray, int i, rxb rxbVar) {
        int i2;
        int[] iArr = this.c;
        int i3 = 0;
        if (i == 0) {
            while (i3 < iArr.length) {
                int i4 = iArr[i3];
                sparseIntArray.put(i4, vxb.u0(i4, rxbVar));
                i3++;
            }
            return;
        }
        int i5 = hp2.h(i) < 0.5d ? -1 : -16777216;
        int o = hp2.o(i5, 60);
        while (i3 < iArr.length) {
            int i6 = iArr[i3];
            if (i6 == vxb.A8 || i6 == vxb.y8 || i6 == vxb.z8 || i6 == (i2 = vxb.C5)) {
                sparseIntArray.put(i6, vxb.u0(i6, rxbVar));
            } else if (i6 == vxb.rj) {
                sparseIntArray.put(i6, hp2.f(0.5f, i, i5));
            } else if (i6 == vxb.o8 || i6 == i2) {
                sparseIntArray.put(i6, o);
            } else {
                sparseIntArray.put(i6, i5);
            }
            i3++;
        }
    }
}
