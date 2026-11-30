// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ita implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jta b;
    public final /* synthetic */ int c;

    public /* synthetic */ ita(jta jtaVar, int i, byte b) {
        this.a = b;
        this.b = jtaVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        int i = this.c;
        jta jtaVar = this.b;
        switch (b) {
            case 0:
                int i2 = jtaVar.k;
                ao4[] ao4VarArr = jtaVar.c;
                if (ao4VarArr[i] == null) {
                    ao4VarArr[i] = new ao4(i2);
                }
                Bitmap bitmap = jtaVar.e;
                if (bitmap == null) {
                    jtaVar.e = Bitmap.createBitmap(i2, i2, Bitmap.Config.ALPHA_8);
                    jtaVar.f = new Canvas(jtaVar.e);
                } else {
                    bitmap.eraseColor(0);
                }
                jtaVar.a(jtaVar.f, jtaVar.o);
                Utilities.copyBitmaps(jtaVar.e, (Bitmap) ao4VarArr[i].b);
                hl.d3(new ita(jtaVar, i, b2));
                break;
            default:
                jtaVar.d = i;
                jtaVar.g.setShader((BitmapShader) jtaVar.c[i].c);
                jtaVar.j = false;
                jtaVar.p = true;
                break;
        }
    }
}
