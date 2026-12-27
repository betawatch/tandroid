// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t7b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u7b b;
    public final /* synthetic */ int c;

    public /* synthetic */ t7b(u7b u7bVar, int i, byte b) {
        this.a = b;
        this.b = u7bVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        u7b u7bVar = this.b;
        switch (b) {
            case 0:
                int i2 = u7bVar.k;
                y4b[] y4bVarArr = u7bVar.c;
                if (y4bVarArr[i] == null) {
                    y4bVarArr[i] = new y4b(i2);
                }
                Bitmap bitmap = u7bVar.e;
                if (bitmap == null) {
                    u7bVar.e = Bitmap.createBitmap(i2, i2, Bitmap.Config.ALPHA_8);
                    u7bVar.f = new Canvas(u7bVar.e);
                } else {
                    bitmap.eraseColor(0);
                }
                u7bVar.a(u7bVar.f);
                Utilities.copyBitmaps(u7bVar.e, (Bitmap) y4bVarArr[i].b);
                an.h3(new t7b(u7bVar, i, (byte) 1));
                break;
            default:
                u7bVar.d = i;
                u7bVar.g.setShader((BitmapShader) u7bVar.c[i].c);
                u7bVar.j = false;
                break;
        }
    }
}
