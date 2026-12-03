// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ey8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fy8 b;

    public /* synthetic */ ey8(fy8 fy8Var, byte b) {
        this.a = b;
        this.b = fy8Var;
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
        a09[] a09VarArr;
        byte b2 = this.a;
        fy8 fy8Var = this.b;
        switch (b2) {
            case 0:
                synchronized (fy8Var.b) {
                    a09[] a09VarArr2 = fy8Var.c;
                    a09 a09Var = a09VarArr2[0];
                    a09[] a09VarArr3 = fy8Var.d;
                    b = 2;
                    a09VarArr = new a09[]{a09Var, a09VarArr3[0], a09VarArr2[1], a09VarArr3[1], a09VarArr2[2], a09VarArr3[2]};
                }
                boolean z = false;
                for (int i = 0; i < 6; i += 2) {
                    a09 a09Var2 = a09VarArr[i];
                    a09 a09Var3 = a09VarArr[i + 1];
                    if (a09Var2 != null && !a09Var2.c && a09Var2.f) {
                        a09Var2.e = true;
                        if (a09Var3 != null) {
                            Bitmap bitmap = a09Var3.b;
                            if (!a09Var3.d) {
                                if (bitmap.getWidth() == a09Var2.b.getWidth()) {
                                    break;
                                }
                            }
                        }
                        if (a09Var3 != null) {
                            a09Var3.a();
                        }
                        a09Var3 = new a09();
                        Bitmap createBitmap = Bitmap.createBitmap(a09Var2.b.getWidth(), a09Var2.b.getHeight(), Bitmap.Config.ARGB_8888);
                        a09Var3.b = createBitmap;
                        a09Var3.a = new Canvas(createBitmap);
                        synchronized (fy8Var.b) {
                            a09[] a09VarArr4 = fy8Var.d;
                            int i2 = 0;
                            while (true) {
                                a09[] a09VarArr5 = fy8Var.c;
                                if (i2 >= a09VarArr5.length) {
                                    i2 = 0;
                                } else if (a09VarArr5[i2] != a09Var2) {
                                    i2++;
                                }
                            }
                            a09VarArr4[i2] = a09Var3;
                        }
                        Bitmap bitmap2 = a09Var2.b;
                        Utilities.stackBlurBitmap(bitmap2, Math.max(10, bitmap2.getWidth() / ds7.J2));
                        synchronized (fy8Var.b) {
                            if (!a09Var3.d) {
                                a09Var3.f = false;
                                a09Var3.b.eraseColor(0);
                            }
                            a09Var3.a.drawBitmap(bitmap2, 0.0f, 0.0f, (Paint) null);
                            a09Var3.f = true;
                            Bitmap bitmap3 = a09Var3.b;
                            int i3 = 0;
                            while (true) {
                                a09[] a09VarArr6 = fy8Var.c;
                                if (i3 >= a09VarArr6.length) {
                                    i3 = 0;
                                } else if (a09VarArr6[i3] != a09Var2) {
                                    i3++;
                                }
                            }
                            fy8Var.a(i3, bitmap3);
                        }
                        if (!a09Var2.d) {
                            a09Var2.f = false;
                            a09Var2.b.eraseColor(0);
                        }
                        a09Var2.e = false;
                        if (!a09Var2.d && a09Var2.c) {
                            a09Var2.d = true;
                            a09Var2.b.recycle();
                        }
                        z = true;
                    }
                }
                if (z && fy8Var.e && fy8Var.h != null) {
                    fy8Var.postInvalidateOnAnimation();
                }
                if (fy8Var.e && (fy8Var.G || fy8Var.I)) {
                    ol.d3(new ey8(fy8Var, b));
                    return;
                } else {
                    fy8Var.e = false;
                    return;
                }
            case 1:
                fy8Var.I = true;
                fy8Var.postInvalidateOnAnimation();
                return;
            default:
                fy8Var.b();
                b09.a.postRunnable(fy8Var.s);
                return;
        }
    }
}
