// default package

import android.graphics.Bitmap;
import android.graphics.Point;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class hxe extends kf8 {
    public final /* synthetic */ vp6 a;
    public final /* synthetic */ yk8 b;

    public hxe(yk8 yk8Var, vp6 vp6Var) {
        this.b = yk8Var;
        this.a = vp6Var;
    }

    @Override // kf8, qf8
    public final void L(int i, bmf bmfVar, boolean z, int i2, int i3, boolean z2) {
        oxe oxeVar = (oxe) this.b.b;
        vp6 vp6Var = this.a;
        if (vp6Var.h != null) {
            File file = new File(sc4.B(4), Utilities.b.nextInt() + ".jpg");
            Point f1 = pm.f1();
            Bitmap H = uo5.H(vp6Var.h, null, (float) f1.x, (float) f1.y, true);
            try {
                H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
            } catch (FileNotFoundException e) {
                e.printStackTrace();
            }
            File file2 = new File(vp6Var.h);
            oxeVar.G1 = new c5g(file2, file2, "");
            oxeVar.H1 = H;
            oxeVar.g2 = 0;
            oxeVar.C0.requestLayout();
            oxeVar.o1(false);
            oxeVar.B1 = null;
            oxeVar.w1();
        }
    }

    @Override // kf8, qf8
    public final boolean y() {
        return false;
    }
}
