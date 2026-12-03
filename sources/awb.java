// default package

import android.graphics.Bitmap;
import android.graphics.Point;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class awb extends ai8 {
    public final /* synthetic */ ks6 a;
    public final /* synthetic */ bwb b;

    public awb(bwb bwbVar, ks6 ks6Var) {
        this.b = bwbVar;
        this.a = ks6Var;
    }

    @Override // ai8, gi8
    public final void L(int i, okc okcVar, boolean z, int i2, int i3, boolean z2) {
        mwb mwbVar = this.b.a;
        ks6 ks6Var = this.a;
        if (ks6Var.h != null) {
            File file = new File(pe4.A(4), Utilities.b.nextInt() + ".jpg");
            Point c1 = ol.c1();
            Bitmap H = br5.H(ks6Var.h, null, (float) c1.x, (float) c1.y, true);
            try {
                H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
            } catch (FileNotFoundException e) {
                e.printStackTrace();
            }
            File file2 = new File(ks6Var.h);
            mwbVar.D1 = new o2d(file2, file2, "");
            mwbVar.E1 = H;
            mwbVar.d2 = 0;
            mwbVar.z0.requestLayout();
            mwbVar.g1(false);
            mwbVar.y1 = null;
            mwbVar.n1();
        }
    }

    @Override // ai8, gi8
    public final boolean y() {
        return false;
    }
}
