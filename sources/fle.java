// default package

import android.graphics.Bitmap;
import android.graphics.Point;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class fle extends hl8 {
    public final /* synthetic */ uu6 a;
    public final /* synthetic */ uv8 b;

    public fle(uv8 uv8Var, uu6 uu6Var) {
        this.b = uv8Var;
        this.a = uu6Var;
    }

    @Override // hl8, nl8
    public final void L(int i, daf dafVar, boolean z, int i2, int i3, boolean z2) {
        ple pleVar = (ple) this.b.b;
        uu6 uu6Var = this.a;
        if (uu6Var.h != null) {
            File file = new File(og4.B(4), Utilities.b.nextInt() + ".jpg");
            Point f1 = nm.f1();
            Bitmap H = xt5.H(uu6Var.h, null, (float) f1.x, (float) f1.y, true);
            try {
                H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
            } catch (FileNotFoundException e) {
                e.printStackTrace();
            }
            File file2 = new File(uu6Var.h);
            pleVar.G1 = new rtf(file2, file2, "");
            pleVar.H1 = H;
            pleVar.g2 = 0;
            pleVar.C0.requestLayout();
            pleVar.o1(false);
            pleVar.B1 = null;
            pleVar.v1();
        }
    }

    @Override // hl8, nl8
    public final boolean y() {
        return false;
    }
}
