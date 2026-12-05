// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nz8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oz8 b;

    public /* synthetic */ nz8(oz8 oz8Var, byte b) {
        this.a = b;
        this.b = oz8Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0075, code lost:
    
        if (r2.getHeight() == r4.b.getHeight()) goto L41;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        byte b;
        j19[] j19VarArr;
        byte b2 = this.a;
        oz8 oz8Var = this.b;
        switch (b2) {
            case 0:
                synchronized (oz8Var.b) {
                    j19[] j19VarArr2 = oz8Var.c;
                    j19 j19Var = j19VarArr2[0];
                    j19[] j19VarArr3 = oz8Var.d;
                    b = 2;
                    j19VarArr = new j19[]{j19Var, j19VarArr3[0], j19VarArr2[1], j19VarArr3[1], j19VarArr2[2], j19VarArr3[2]};
                }
                boolean z = false;
                for (int i = 0; i < 6; i += 2) {
                    j19 j19Var2 = j19VarArr[i];
                    j19 j19Var3 = j19VarArr[i + 1];
                    if (j19Var2 != null && !j19Var2.c && j19Var2.f) {
                        j19Var2.e = true;
                        if (j19Var3 != null) {
                            Bitmap bitmap = j19Var3.b;
                            if (!j19Var3.d) {
                                if (bitmap.getWidth() == j19Var2.b.getWidth()) {
                                    break;
                                }
                            }
                        }
                        if (j19Var3 != null) {
                            j19Var3.a();
                        }
                        j19Var3 = new j19();
                        Bitmap createBitmap = Bitmap.createBitmap(j19Var2.b.getWidth(), j19Var2.b.getHeight(), Bitmap.Config.ARGB_8888);
                        j19Var3.b = createBitmap;
                        j19Var3.a = new Canvas(createBitmap);
                        synchronized (oz8Var.b) {
                            j19[] j19VarArr4 = oz8Var.d;
                            int i2 = 0;
                            while (true) {
                                j19[] j19VarArr5 = oz8Var.c;
                                if (i2 >= j19VarArr5.length) {
                                    i2 = 0;
                                } else if (j19VarArr5[i2] != j19Var2) {
                                    i2++;
                                }
                            }
                            j19VarArr4[i2] = j19Var3;
                        }
                        Bitmap bitmap2 = j19Var2.b;
                        Utilities.stackBlurBitmap(bitmap2, Math.max(10, bitmap2.getWidth() / rt7.J2));
                        synchronized (oz8Var.b) {
                            if (!j19Var3.d) {
                                j19Var3.f = false;
                                j19Var3.b.eraseColor(0);
                            }
                            j19Var3.a.drawBitmap(bitmap2, 0.0f, 0.0f, (Paint) null);
                            j19Var3.f = true;
                            Bitmap bitmap3 = j19Var3.b;
                            int i3 = 0;
                            while (true) {
                                j19[] j19VarArr6 = oz8Var.c;
                                if (i3 >= j19VarArr6.length) {
                                    i3 = 0;
                                } else if (j19VarArr6[i3] != j19Var2) {
                                    i3++;
                                }
                            }
                            oz8Var.a(i3, bitmap3);
                        }
                        if (!j19Var2.d) {
                            j19Var2.f = false;
                            j19Var2.b.eraseColor(0);
                        }
                        j19Var2.e = false;
                        if (!j19Var2.d && j19Var2.c) {
                            j19Var2.d = true;
                            j19Var2.b.recycle();
                        }
                        z = true;
                    }
                }
                if (z && oz8Var.e && oz8Var.h != null) {
                    oz8Var.postInvalidateOnAnimation();
                }
                if (oz8Var.e && (oz8Var.G || oz8Var.I)) {
                    pl.e3(new nz8(oz8Var, b));
                    return;
                } else {
                    oz8Var.e = false;
                    return;
                }
            case 1:
                oz8Var.I = true;
                oz8Var.postInvalidateOnAnimation();
                return;
            default:
                oz8Var.b();
                k19.a.postRunnable(oz8Var.s);
                return;
        }
    }
}
