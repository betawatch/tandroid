// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class aza implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cza b;
    public final /* synthetic */ int c;

    public /* synthetic */ aza(cza czaVar, int i, byte b) {
        this.a = b;
        this.b = czaVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        cza czaVar = this.b;
        switch (b) {
            case 0:
                int i2 = czaVar.k;
                bza[] bzaVarArr = czaVar.c;
                if (bzaVarArr[i] == null) {
                    bzaVarArr[i] = new bza(i2);
                }
                Bitmap bitmap = czaVar.e;
                if (bitmap == null) {
                    czaVar.e = Bitmap.createBitmap(i2, i2, Bitmap.Config.ALPHA_8);
                    czaVar.f = new Canvas(czaVar.e);
                } else {
                    bitmap.eraseColor(0);
                }
                czaVar.a(czaVar.f);
                Utilities.copyBitmaps(czaVar.e, (Bitmap) bzaVarArr[i].b);
                bm.f3(new aza(czaVar, i, (byte) 1));
                break;
            default:
                czaVar.d = i;
                czaVar.g.setShader((BitmapShader) czaVar.c[i].c);
                czaVar.j = false;
                break;
        }
    }
}
