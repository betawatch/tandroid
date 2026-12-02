// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.util.SparseIntArray;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class dw0 {
    public final SparseIntArray a = new SparseIntArray();
    public final SparseIntArray b = new SparseIntArray();
    public final int[] c = {etb.G6, etb.u8, etb.G8, etb.E8, etb.F8, etb.I5, etb.zj};
    public float d;

    public final int a(int i) {
        return yn2.f(this.d, this.a.get(i), this.b.get(i));
    }

    public final void b(a aVar, float f) {
        this.d = f;
        int i = etb.G6;
        aVar.setTitleColor(a(i));
        aVar.setSubtitleColor(etb.p1(0.45f, a(i)));
        aVar.L(a(i), false);
        ImageView imageView = aVar.e;
        if (imageView != null) {
            imageView.setColorFilter(new PorterDuffColorFilter(a(i), PorterDuff.Mode.SRC_IN));
        }
        aVar.K(a(etb.u8), false);
    }

    public final void c(SparseIntArray sparseIntArray, int i, atb atbVar) {
        int i2;
        int[] iArr = this.c;
        int i3 = 0;
        if (i == 0) {
            while (i3 < iArr.length) {
                int i4 = iArr[i3];
                sparseIntArray.put(i4, etb.v0(i4, atbVar));
                i3++;
            }
            return;
        }
        int i5 = yn2.h(i) < 0.5d ? -1 : -16777216;
        int o = yn2.o(i5, 60);
        while (i3 < iArr.length) {
            int i6 = iArr[i3];
            if (i6 == etb.G8 || i6 == etb.E8 || i6 == etb.F8 || i6 == (i2 = etb.I5)) {
                sparseIntArray.put(i6, etb.v0(i6, atbVar));
            } else if (i6 == etb.zj) {
                sparseIntArray.put(i6, yn2.f(0.5f, i, i5));
            } else if (i6 == etb.u8 || i6 == i2) {
                sparseIntArray.put(i6, o);
            } else {
                sparseIntArray.put(i6, i5);
            }
            i3++;
        }
    }
}
