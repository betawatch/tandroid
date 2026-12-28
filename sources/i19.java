// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i19 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j19 b;

    public /* synthetic */ i19(j19 j19Var, byte b) {
        this.a = b;
        this.b = j19Var;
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
        h39[] h39VarArr;
        byte b2 = this.a;
        j19 j19Var = this.b;
        switch (b2) {
            case 0:
                synchronized (j19Var.b) {
                    h39[] h39VarArr2 = j19Var.c;
                    h39 h39Var = h39VarArr2[0];
                    h39[] h39VarArr3 = j19Var.d;
                    b = 2;
                    h39VarArr = new h39[]{h39Var, h39VarArr3[0], h39VarArr2[1], h39VarArr3[1], h39VarArr2[2], h39VarArr3[2]};
                }
                boolean z = false;
                for (int i = 0; i < 6; i += 2) {
                    h39 h39Var2 = h39VarArr[i];
                    h39 h39Var3 = h39VarArr[i + 1];
                    if (h39Var2 != null && !h39Var2.c && h39Var2.f) {
                        h39Var2.e = true;
                        if (h39Var3 != null) {
                            Bitmap bitmap = h39Var3.b;
                            if (!h39Var3.d) {
                                if (bitmap.getWidth() == h39Var2.b.getWidth()) {
                                    break;
                                }
                            }
                        }
                        if (h39Var3 != null) {
                            h39Var3.a();
                        }
                        h39Var3 = new h39();
                        Bitmap createBitmap = Bitmap.createBitmap(h39Var2.b.getWidth(), h39Var2.b.getHeight(), Bitmap.Config.ARGB_8888);
                        h39Var3.b = createBitmap;
                        h39Var3.a = new Canvas(createBitmap);
                        synchronized (j19Var.b) {
                            h39[] h39VarArr4 = j19Var.d;
                            int i2 = 0;
                            while (true) {
                                h39[] h39VarArr5 = j19Var.c;
                                if (i2 >= h39VarArr5.length) {
                                    i2 = 0;
                                } else if (h39VarArr5[i2] != h39Var2) {
                                    i2++;
                                }
                            }
                            h39VarArr4[i2] = h39Var3;
                        }
                        Bitmap bitmap2 = h39Var2.b;
                        Utilities.stackBlurBitmap(bitmap2, Math.max(10, bitmap2.getWidth() / yv7.J2));
                        synchronized (j19Var.b) {
                            if (!h39Var3.d) {
                                h39Var3.f = false;
                                h39Var3.b.eraseColor(0);
                            }
                            h39Var3.a.drawBitmap(bitmap2, 0.0f, 0.0f, (Paint) null);
                            h39Var3.f = true;
                            Bitmap bitmap3 = h39Var3.b;
                            int i3 = 0;
                            while (true) {
                                h39[] h39VarArr6 = j19Var.c;
                                if (i3 >= h39VarArr6.length) {
                                    i3 = 0;
                                } else if (h39VarArr6[i3] != h39Var2) {
                                    i3++;
                                }
                            }
                            j19Var.a(i3, bitmap3);
                        }
                        if (!h39Var2.d) {
                            h39Var2.f = false;
                            h39Var2.b.eraseColor(0);
                        }
                        h39Var2.e = false;
                        if (!h39Var2.d && h39Var2.c) {
                            h39Var2.d = true;
                            h39Var2.b.recycle();
                        }
                        z = true;
                    }
                }
                if (z && j19Var.e && j19Var.h != null) {
                    j19Var.postInvalidateOnAnimation();
                }
                if (j19Var.e && (j19Var.J || j19Var.L)) {
                    nm.h3(new i19(j19Var, b));
                    return;
                } else {
                    j19Var.e = false;
                    return;
                }
            case 1:
                j19Var.L = true;
                j19Var.postInvalidateOnAnimation();
                return;
            default:
                j19Var.b();
                i39.a.postRunnable(j19Var.s);
                return;
        }
    }
}
