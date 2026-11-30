// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class asa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bsa b;
    public final /* synthetic */ int c;

    public /* synthetic */ asa(bsa bsaVar, int i, byte b) {
        this.a = b;
        this.b = bsaVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        int i = this.c;
        bsa bsaVar = this.b;
        switch (b) {
            case 0:
                int i2 = bsaVar.k;
                vn4[] vn4VarArr = bsaVar.c;
                if (vn4VarArr[i] == null) {
                    vn4VarArr[i] = new vn4(i2);
                }
                Bitmap bitmap = bsaVar.e;
                if (bitmap == null) {
                    bsaVar.e = Bitmap.createBitmap(i2, i2, Bitmap.Config.ALPHA_8);
                    bsaVar.f = new Canvas(bsaVar.e);
                } else {
                    bitmap.eraseColor(0);
                }
                bsaVar.a(bsaVar.f, bsaVar.o);
                Utilities.copyBitmaps(bsaVar.e, (Bitmap) vn4VarArr[i].b);
                gl.d3(new asa(bsaVar, i, b2));
                break;
            default:
                bsaVar.d = i;
                bsaVar.g.setShader((BitmapShader) bsaVar.c[i].c);
                bsaVar.j = false;
                bsaVar.p = true;
                break;
        }
    }
}
