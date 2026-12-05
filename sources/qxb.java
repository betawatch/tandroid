// default package

import android.graphics.Bitmap;
import android.graphics.Point;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class qxb extends ij8 {
    public final /* synthetic */ ws6 a;
    public final /* synthetic */ rxb b;

    public qxb(rxb rxbVar, ws6 ws6Var) {
        this.b = rxbVar;
        this.a = ws6Var;
    }

    @Override // ij8, oj8
    public final void L(int i, emc emcVar, boolean z, int i2, int i3, boolean z2) {
        cyb cybVar = this.b.a;
        ws6 ws6Var = this.a;
        if (ws6Var.h != null) {
            File file = new File(ze4.A(4), Utilities.b.nextInt() + ".jpg");
            Point d1 = pl.d1();
            Bitmap H = kr5.H(ws6Var.h, null, (float) d1.x, (float) d1.y, true);
            try {
                H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
            } catch (FileNotFoundException e) {
                e.printStackTrace();
            }
            File file2 = new File(ws6Var.h);
            cybVar.D1 = new e4d(file2, file2, "");
            cybVar.E1 = H;
            cybVar.d2 = 0;
            cybVar.z0.requestLayout();
            cybVar.g1(false);
            cybVar.y1 = null;
            cybVar.n1();
        }
    }

    @Override // ij8, oj8
    public final boolean y() {
        return false;
    }
}
