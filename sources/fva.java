// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fva implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gva b;
    public final /* synthetic */ int c;

    public /* synthetic */ fva(gva gvaVar, int i, byte b) {
        this.a = b;
        this.b = gvaVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        int i = this.c;
        gva gvaVar = this.b;
        switch (b) {
            case 0:
                int i2 = gvaVar.k;
                dm4[] dm4VarArr = gvaVar.c;
                if (dm4VarArr[i] == null) {
                    dm4VarArr[i] = new dm4(i2);
                }
                Bitmap bitmap = gvaVar.e;
                if (bitmap == null) {
                    gvaVar.e = Bitmap.createBitmap(i2, i2, Bitmap.Config.ALPHA_8);
                    gvaVar.f = new Canvas(gvaVar.e);
                } else {
                    bitmap.eraseColor(0);
                }
                gvaVar.a(gvaVar.f, gvaVar.o);
                Utilities.copyBitmaps(gvaVar.e, (Bitmap) dm4VarArr[i].b);
                ol.d3(new fva(gvaVar, i, b2));
                break;
            default:
                gvaVar.d = i;
                gvaVar.g.setShader((BitmapShader) gvaVar.c[i].c);
                gvaVar.j = false;
                gvaVar.p = true;
                break;
        }
    }
}
