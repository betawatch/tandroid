// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b29 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c29 b;

    public /* synthetic */ b29(c29 c29Var, byte b) {
        this.a = b;
        this.b = c29Var;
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
        x39[] x39VarArr;
        byte b2 = this.a;
        c29 c29Var = this.b;
        switch (b2) {
            case 0:
                synchronized (c29Var.b) {
                    x39[] x39VarArr2 = c29Var.c;
                    x39 x39Var = x39VarArr2[0];
                    x39[] x39VarArr3 = c29Var.d;
                    b = 2;
                    x39VarArr = new x39[]{x39Var, x39VarArr3[0], x39VarArr2[1], x39VarArr3[1], x39VarArr2[2], x39VarArr3[2]};
                }
                boolean z = false;
                for (int i = 0; i < 6; i += 2) {
                    x39 x39Var2 = x39VarArr[i];
                    x39 x39Var3 = x39VarArr[i + 1];
                    if (x39Var2 != null && !x39Var2.c && x39Var2.f) {
                        x39Var2.e = true;
                        if (x39Var3 != null) {
                            Bitmap bitmap = x39Var3.b;
                            if (!x39Var3.d) {
                                if (bitmap.getWidth() == x39Var2.b.getWidth()) {
                                    break;
                                }
                            }
                        }
                        if (x39Var3 != null) {
                            x39Var3.a();
                        }
                        x39Var3 = new x39();
                        Bitmap createBitmap = Bitmap.createBitmap(x39Var2.b.getWidth(), x39Var2.b.getHeight(), Bitmap.Config.ARGB_8888);
                        x39Var3.b = createBitmap;
                        x39Var3.a = new Canvas(createBitmap);
                        synchronized (c29Var.b) {
                            x39[] x39VarArr4 = c29Var.d;
                            int i2 = 0;
                            while (true) {
                                x39[] x39VarArr5 = c29Var.c;
                                if (i2 >= x39VarArr5.length) {
                                    i2 = 0;
                                } else if (x39VarArr5[i2] != x39Var2) {
                                    i2++;
                                }
                            }
                            x39VarArr4[i2] = x39Var3;
                        }
                        Bitmap bitmap2 = x39Var2.b;
                        Utilities.stackBlurBitmap(bitmap2, Math.max(10, bitmap2.getWidth() / sv7.J2));
                        synchronized (c29Var.b) {
                            if (!x39Var3.d) {
                                x39Var3.f = false;
                                x39Var3.b.eraseColor(0);
                            }
                            x39Var3.a.drawBitmap(bitmap2, 0.0f, 0.0f, (Paint) null);
                            x39Var3.f = true;
                            Bitmap bitmap3 = x39Var3.b;
                            int i3 = 0;
                            while (true) {
                                x39[] x39VarArr6 = c29Var.c;
                                if (i3 >= x39VarArr6.length) {
                                    i3 = 0;
                                } else if (x39VarArr6[i3] != x39Var2) {
                                    i3++;
                                }
                            }
                            c29Var.a(i3, bitmap3);
                        }
                        if (!x39Var2.d) {
                            x39Var2.f = false;
                            x39Var2.b.eraseColor(0);
                        }
                        x39Var2.e = false;
                        if (!x39Var2.d && x39Var2.c) {
                            x39Var2.d = true;
                            x39Var2.b.recycle();
                        }
                        z = true;
                    }
                }
                if (z && c29Var.e && c29Var.h != null) {
                    c29Var.postInvalidateOnAnimation();
                }
                if (c29Var.e && (c29Var.G || c29Var.I)) {
                    bm.f3(new b29(c29Var, b));
                    return;
                } else {
                    c29Var.e = false;
                    return;
                }
            case 1:
                c29Var.I = true;
                c29Var.postInvalidateOnAnimation();
                return;
            default:
                c29Var.b();
                y39.a.postRunnable(c29Var.s);
                return;
        }
    }
}
