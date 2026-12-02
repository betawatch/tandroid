// default package

import android.graphics.Bitmap;
import android.graphics.Point;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class ivb extends lh8 {
    public final /* synthetic */ rr6 a;
    public final /* synthetic */ jvb b;

    public ivb(jvb jvbVar, rr6 rr6Var) {
        this.b = jvbVar;
        this.a = rr6Var;
    }

    @Override // lh8, rh8
    public final void L(int i, vjc vjcVar, boolean z, int i2, int i3, boolean z2) {
        uvb uvbVar = this.b.a;
        rr6 rr6Var = this.a;
        if (rr6Var.h != null) {
            File file = new File(ud4.A(4), Utilities.b.nextInt() + ".jpg");
            Point c1 = gl.c1();
            Bitmap G = hq5.G(rr6Var.h, null, (float) c1.x, (float) c1.y, true);
            try {
                G.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
            } catch (FileNotFoundException e) {
                e.printStackTrace();
            }
            File file2 = new File(rr6Var.h);
            uvbVar.D1 = new q1d(file2, file2, "");
            uvbVar.E1 = G;
            uvbVar.d2 = 0;
            uvbVar.z0.requestLayout();
            uvbVar.g1(false);
            uvbVar.y1 = null;
            uvbVar.n1();
        }
    }

    @Override // lh8, rh8
    public final boolean y() {
        return false;
    }
}
