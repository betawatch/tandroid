// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class twa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uwa b;
    public final /* synthetic */ int c;

    public /* synthetic */ twa(uwa uwaVar, int i, byte b) {
        this.a = b;
        this.b = uwaVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        uwa uwaVar = this.b;
        switch (b) {
            case 0:
                int i2 = uwaVar.k;
                nm4[] nm4VarArr = uwaVar.c;
                if (nm4VarArr[i] == null) {
                    nm4VarArr[i] = new nm4(i2);
                }
                Bitmap bitmap = uwaVar.e;
                if (bitmap == null) {
                    uwaVar.e = Bitmap.createBitmap(i2, i2, Bitmap.Config.ALPHA_8);
                    uwaVar.f = new Canvas(uwaVar.e);
                } else {
                    bitmap.eraseColor(0);
                }
                uwaVar.a(uwaVar.f);
                Utilities.copyBitmaps(uwaVar.e, (Bitmap) nm4VarArr[i].b);
                pl.e3(new twa(uwaVar, i, (byte) 1));
                break;
            default:
                uwaVar.d = i;
                uwaVar.g.setShader((BitmapShader) uwaVar.c[i].c);
                uwaVar.j = false;
                break;
        }
    }
}
