// default package

import android.graphics.Bitmap;
import android.graphics.Point;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class o0c extends ul8 {
    public final /* synthetic */ wu6 a;
    public final /* synthetic */ p0c b;

    public o0c(p0c p0cVar, wu6 wu6Var) {
        this.b = p0cVar;
        this.a = wu6Var;
    }

    @Override // ul8, am8
    public final void L(int i, bpc bpcVar, boolean z, int i2, int i3, boolean z2) {
        a1c a1cVar = this.b.a;
        wu6 wu6Var = this.a;
        if (wu6Var.h != null) {
            File file = new File(xf4.A(4), Utilities.b.nextInt() + ".jpg");
            Point e1 = bm.e1();
            Bitmap H = ut5.H(wu6Var.h, null, (float) e1.x, (float) e1.y, true);
            try {
                H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
            } catch (FileNotFoundException e) {
                e.printStackTrace();
            }
            File file2 = new File(wu6Var.h);
            a1cVar.D1 = new e7d(file2, file2, "");
            a1cVar.E1 = H;
            a1cVar.d2 = 0;
            a1cVar.z0.requestLayout();
            a1cVar.h1(false);
            a1cVar.y1 = null;
            a1cVar.o1();
        }
    }

    @Override // ul8, am8
    public final boolean y() {
        return false;
    }
}
