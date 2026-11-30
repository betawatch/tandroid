// default package

import android.graphics.Bitmap;
import android.graphics.Point;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class tsb extends ye8 {
    public final /* synthetic */ rp6 a;
    public final /* synthetic */ usb b;

    public tsb(usb usbVar, rp6 rp6Var) {
        this.b = usbVar;
        this.a = rp6Var;
    }

    @Override // ye8, ef8
    public final void L(int i, fhc fhcVar, boolean z, int i2, int i3, boolean z2) {
        ftb ftbVar = this.b.a;
        rp6 rp6Var = this.a;
        if (rp6Var.h != null) {
            File file = new File(tc4.A(4), Utilities.b.nextInt() + ".jpg");
            Point c1 = gl.c1();
            Bitmap G = ho5.G(rp6Var.h, null, (float) c1.x, (float) c1.y, true);
            try {
                G.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
            } catch (FileNotFoundException e) {
                e.printStackTrace();
            }
            File file2 = new File(rp6Var.h);
            ftbVar.D1 = new vyc(file2, file2, "");
            ftbVar.E1 = G;
            ftbVar.d2 = 0;
            ftbVar.z0.requestLayout();
            ftbVar.f1(false);
            ftbVar.y1 = null;
            ftbVar.m1();
        }
    }

    @Override // ye8, ef8
    public final boolean y() {
        return false;
    }
}
