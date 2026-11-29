// default package

import android.graphics.Bitmap;
import android.graphics.Point;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class gtb extends if8 {
    public final /* synthetic */ lq6 a;
    public final /* synthetic */ htb b;

    public gtb(htb htbVar, lq6 lq6Var) {
        this.b = htbVar;
        this.a = lq6Var;
    }

    @Override // if8, of8
    public final void L(int i, qhc qhcVar, boolean z, int i2, int i3, boolean z2) {
        stb stbVar = this.b.a;
        lq6 lq6Var = this.a;
        if (lq6Var.h != null) {
            File file = new File(ad4.z(4), Utilities.b.nextInt() + ".jpg");
            Point b1 = hm.b1();
            Bitmap G = dp5.G(lq6Var.h, null, (float) b1.x, (float) b1.y, true);
            try {
                G.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
            } catch (FileNotFoundException e) {
                e.printStackTrace();
            }
            File file2 = new File(lq6Var.h);
            stbVar.D1 = new fzc(file2, file2, "");
            stbVar.E1 = G;
            stbVar.d2 = 0;
            stbVar.z0.requestLayout();
            stbVar.g1(false);
            stbVar.y1 = null;
            stbVar.n1();
        }
    }

    @Override // if8, of8
    public final boolean y() {
        return false;
    }
}
