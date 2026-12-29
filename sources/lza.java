// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class lza implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mza b;
    public final /* synthetic */ int c;

    public /* synthetic */ lza(mza mzaVar, int i, byte b) {
        this.a = b;
        this.b = mzaVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        mza mzaVar = this.b;
        switch (b) {
            case 0:
                int i2 = mzaVar.k;
                uk9[] uk9VarArr = mzaVar.c;
                if (uk9VarArr[i] == null) {
                    uk9VarArr[i] = new uk9(i2);
                }
                Bitmap bitmap = mzaVar.e;
                if (bitmap == null) {
                    mzaVar.e = Bitmap.createBitmap(i2, i2, Bitmap.Config.ALPHA_8);
                    mzaVar.f = new Canvas(mzaVar.e);
                } else {
                    bitmap.eraseColor(0);
                }
                mzaVar.a(mzaVar.f);
                Utilities.copyBitmaps(mzaVar.e, (Bitmap) uk9VarArr[i].b);
                nm.h3(new lza(mzaVar, i, (byte) 1));
                break;
            default:
                mzaVar.d = i;
                mzaVar.g.setShader((BitmapShader) mzaVar.c[i].c);
                mzaVar.j = false;
                break;
        }
    }
}
