// default package

import android.graphics.Bitmap;
import android.graphics.Point;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class k0c extends rl8 {
    public final /* synthetic */ tu6 a;
    public final /* synthetic */ l0c b;

    public k0c(l0c l0cVar, tu6 tu6Var) {
        this.b = l0cVar;
        this.a = tu6Var;
    }

    @Override // rl8, xl8
    public final void L(int i, xoc xocVar, boolean z, int i2, int i3, boolean z2) {
        w0c w0cVar = this.b.a;
        tu6 tu6Var = this.a;
        if (tu6Var.h != null) {
            File file = new File(wf4.A(4), Utilities.b.nextInt() + ".jpg");
            Point e1 = bm.e1();
            Bitmap H = rt5.H(tu6Var.h, null, (float) e1.x, (float) e1.y, true);
            try {
                H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
            } catch (FileNotFoundException e) {
                e.printStackTrace();
            }
            File file2 = new File(tu6Var.h);
            w0cVar.D1 = new a7d(file2, file2, "");
            w0cVar.E1 = H;
            w0cVar.d2 = 0;
            w0cVar.z0.requestLayout();
            w0cVar.h1(false);
            w0cVar.y1 = null;
            w0cVar.o1();
        }
    }

    @Override // rl8, xl8
    public final boolean y() {
        return false;
    }
}
