// default package

import android.graphics.Bitmap;
import android.graphics.Point;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class m0c extends sl8 {
    public final /* synthetic */ uu6 a;
    public final /* synthetic */ n0c b;

    public m0c(n0c n0cVar, uu6 uu6Var) {
        this.b = n0cVar;
        this.a = uu6Var;
    }

    @Override // sl8, yl8
    public final void L(int i, zoc zocVar, boolean z, int i2, int i3, boolean z2) {
        y0c y0cVar = this.b.a;
        uu6 uu6Var = this.a;
        if (uu6Var.h != null) {
            File file = new File(xf4.A(4), Utilities.b.nextInt() + ".jpg");
            Point e1 = bm.e1();
            Bitmap H = st5.H(uu6Var.h, null, (float) e1.x, (float) e1.y, true);
            try {
                H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
            } catch (FileNotFoundException e) {
                e.printStackTrace();
            }
            File file2 = new File(uu6Var.h);
            y0cVar.D1 = new c7d(file2, file2, "");
            y0cVar.E1 = H;
            y0cVar.d2 = 0;
            y0cVar.z0.requestLayout();
            y0cVar.h1(false);
            y0cVar.y1 = null;
            y0cVar.o1();
        }
    }

    @Override // sl8, yl8
    public final boolean y() {
        return false;
    }
}
