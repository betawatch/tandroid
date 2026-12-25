// default package

import android.graphics.Bitmap;
import android.graphics.Point;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class m9c extends ws8 {
    public final /* synthetic */ l17 a;
    public final /* synthetic */ n9c b;

    public m9c(n9c n9cVar, l17 l17Var) {
        this.b = n9cVar;
        this.a = l17Var;
    }

    @Override // ws8, ct8
    public final void L(int i, bzc bzcVar, boolean z, int i2, int i3, boolean z2) {
        y9c y9cVar = this.b.a;
        l17 l17Var = this.a;
        if (l17Var.h != null) {
            File file = new File(mk4.B(4), Utilities.b.nextInt() + ".jpg");
            Point f1 = cn.f1();
            Bitmap H = sz5.H(l17Var.h, null, (float) f1.x, (float) f1.y, true);
            try {
                H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
            } catch (FileNotFoundException e) {
                e.printStackTrace();
            }
            File file2 = new File(l17Var.h);
            y9cVar.G1 = new rid(file2, file2, "");
            y9cVar.H1 = H;
            y9cVar.g2 = 0;
            y9cVar.C0.requestLayout();
            y9cVar.o1(false);
            y9cVar.B1 = null;
            y9cVar.v1();
        }
    }

    @Override // ws8, ct8
    public final boolean y() {
        return false;
    }
}
