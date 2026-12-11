// default package

import android.graphics.Bitmap;
import android.graphics.Point;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class nyb extends nk8 {
    public final /* synthetic */ vt6 a;
    public final /* synthetic */ oyb b;

    public nyb(oyb oybVar, vt6 vt6Var) {
        this.b = oybVar;
        this.a = vt6Var;
    }

    @Override // nk8, uk8
    public final void L(int i, wmc wmcVar, boolean z, int i2, int i3, boolean z2) {
        zyb zybVar = this.b.a;
        vt6 vt6Var = this.a;
        if (vt6Var.h != null) {
            File file = new File(gf4.A(4), Utilities.b.nextInt() + ".jpg");
            Point e1 = am.e1();
            Bitmap H = us5.H(vt6Var.h, null, (float) e1.x, (float) e1.y, true);
            try {
                H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
            } catch (FileNotFoundException e) {
                e.printStackTrace();
            }
            File file2 = new File(vt6Var.h);
            zybVar.D1 = new x4d(file2, file2, "");
            zybVar.E1 = H;
            zybVar.d2 = 0;
            zybVar.z0.requestLayout();
            zybVar.h1(false);
            zybVar.y1 = null;
            zybVar.o1();
        }
    }

    @Override // nk8, uk8
    public final boolean y() {
        return false;
    }
}
