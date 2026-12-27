// default package

import android.graphics.Bitmap;
import android.graphics.Point;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class osd extends ss8 {
    public final /* synthetic */ f17 a;
    public final /* synthetic */ psd b;

    public osd(psd psdVar, f17 f17Var) {
        this.b = psdVar;
        this.a = f17Var;
    }

    @Override // ss8, ys8
    public final void L(int i, die dieVar, boolean z, int i2, int i3, boolean z2) {
        atd atdVar = this.b.a;
        f17 f17Var = this.a;
        if (f17Var.h != null) {
            File file = new File(gk4.B(4), Utilities.b.nextInt() + ".jpg");
            Point f1 = an.f1();
            Bitmap H = lz5.H(f17Var.h, null, (float) f1.x, (float) f1.y, true);
            try {
                H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
            } catch (FileNotFoundException e) {
                e.printStackTrace();
            }
            File file2 = new File(f17Var.h);
            atdVar.G1 = new s1f(file2, file2, "");
            atdVar.H1 = H;
            atdVar.g2 = 0;
            atdVar.C0.requestLayout();
            atdVar.o1(false);
            atdVar.B1 = null;
            atdVar.v1();
        }
    }

    @Override // ss8, ys8
    public final boolean y() {
        return false;
    }
}
