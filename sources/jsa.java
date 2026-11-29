// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jsa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ksa b;
    public final /* synthetic */ int c;

    public /* synthetic */ jsa(ksa ksaVar, int i, byte b) {
        this.a = b;
        this.b = ksaVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        int i = this.c;
        ksa ksaVar = this.b;
        switch (b) {
            case 0:
                int i2 = ksaVar.k;
                pk4[] pk4VarArr = ksaVar.c;
                if (pk4VarArr[i] == null) {
                    pk4VarArr[i] = new pk4(i2);
                }
                Bitmap bitmap = ksaVar.e;
                if (bitmap == null) {
                    ksaVar.e = Bitmap.createBitmap(i2, i2, Bitmap.Config.ALPHA_8);
                    ksaVar.f = new Canvas(ksaVar.e);
                } else {
                    bitmap.eraseColor(0);
                }
                ksaVar.a(ksaVar.f, ksaVar.o);
                Utilities.copyBitmaps(ksaVar.e, (Bitmap) pk4VarArr[i].b);
                hm.c3(new jsa(ksaVar, i, b2));
                break;
            default:
                ksaVar.d = i;
                ksaVar.g.setShader((BitmapShader) ksaVar.c[i].c);
                ksaVar.j = false;
                ksaVar.p = true;
                break;
        }
    }
}
