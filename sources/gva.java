// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class gva implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hva b;
    public final /* synthetic */ int c;

    public /* synthetic */ gva(hva hvaVar, int i, byte b) {
        this.a = b;
        this.b = hvaVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        int i = this.c;
        hva hvaVar = this.b;
        switch (b) {
            case 0:
                int i2 = hvaVar.k;
                em4[] em4VarArr = hvaVar.c;
                if (em4VarArr[i] == null) {
                    em4VarArr[i] = new em4(i2);
                }
                Bitmap bitmap = hvaVar.e;
                if (bitmap == null) {
                    hvaVar.e = Bitmap.createBitmap(i2, i2, Bitmap.Config.ALPHA_8);
                    hvaVar.f = new Canvas(hvaVar.e);
                } else {
                    bitmap.eraseColor(0);
                }
                hvaVar.a(hvaVar.f, hvaVar.o);
                Utilities.copyBitmaps(hvaVar.e, (Bitmap) em4VarArr[i].b);
                ol.d3(new gva(hvaVar, i, b2));
                break;
            default:
                hvaVar.d = i;
                hvaVar.g.setShader((BitmapShader) hvaVar.c[i].c);
                hvaVar.j = false;
                hvaVar.p = true;
                break;
        }
    }
}
