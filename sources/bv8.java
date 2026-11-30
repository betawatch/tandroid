// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bv8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cv8 b;

    public /* synthetic */ bv8(cv8 cv8Var, byte b) {
        this.a = b;
        this.b = cv8Var;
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
        xw8[] xw8VarArr;
        byte b2 = this.a;
        cv8 cv8Var = this.b;
        switch (b2) {
            case 0:
                synchronized (cv8Var.b) {
                    xw8[] xw8VarArr2 = cv8Var.c;
                    xw8 xw8Var = xw8VarArr2[0];
                    xw8[] xw8VarArr3 = cv8Var.d;
                    b = 2;
                    xw8VarArr = new xw8[]{xw8Var, xw8VarArr3[0], xw8VarArr2[1], xw8VarArr3[1], xw8VarArr2[2], xw8VarArr3[2]};
                }
                boolean z = false;
                for (int i = 0; i < 6; i += 2) {
                    xw8 xw8Var2 = xw8VarArr[i];
                    xw8 xw8Var3 = xw8VarArr[i + 1];
                    if (xw8Var2 != null && !xw8Var2.c && xw8Var2.f) {
                        xw8Var2.e = true;
                        if (xw8Var3 != null) {
                            Bitmap bitmap = xw8Var3.b;
                            if (!xw8Var3.d) {
                                if (bitmap.getWidth() == xw8Var2.b.getWidth()) {
                                    break;
                                }
                            }
                        }
                        if (xw8Var3 != null) {
                            xw8Var3.a();
                        }
                        xw8Var3 = new xw8();
                        Bitmap createBitmap = Bitmap.createBitmap(xw8Var2.b.getWidth(), xw8Var2.b.getHeight(), Bitmap.Config.ARGB_8888);
                        xw8Var3.b = createBitmap;
                        xw8Var3.a = new Canvas(createBitmap);
                        synchronized (cv8Var.b) {
                            xw8[] xw8VarArr4 = cv8Var.d;
                            int i2 = 0;
                            while (true) {
                                xw8[] xw8VarArr5 = cv8Var.c;
                                if (i2 >= xw8VarArr5.length) {
                                    i2 = 0;
                                } else if (xw8VarArr5[i2] != xw8Var2) {
                                    i2++;
                                }
                            }
                            xw8VarArr4[i2] = xw8Var3;
                        }
                        Bitmap bitmap2 = xw8Var2.b;
                        Utilities.stackBlurBitmap(bitmap2, Math.max(10, bitmap2.getWidth() / ep7.J2));
                        synchronized (cv8Var.b) {
                            if (!xw8Var3.d) {
                                xw8Var3.f = false;
                                xw8Var3.b.eraseColor(0);
                            }
                            xw8Var3.a.drawBitmap(bitmap2, 0.0f, 0.0f, (Paint) null);
                            xw8Var3.f = true;
                            Bitmap bitmap3 = xw8Var3.b;
                            int i3 = 0;
                            while (true) {
                                xw8[] xw8VarArr6 = cv8Var.c;
                                if (i3 >= xw8VarArr6.length) {
                                    i3 = 0;
                                } else if (xw8VarArr6[i3] != xw8Var2) {
                                    i3++;
                                }
                            }
                            cv8Var.a(i3, bitmap3);
                        }
                        if (!xw8Var2.d) {
                            xw8Var2.f = false;
                            xw8Var2.b.eraseColor(0);
                        }
                        xw8Var2.e = false;
                        if (!xw8Var2.d && xw8Var2.c) {
                            xw8Var2.d = true;
                            xw8Var2.b.recycle();
                        }
                        z = true;
                    }
                }
                if (z && cv8Var.e && cv8Var.h != null) {
                    cv8Var.postInvalidateOnAnimation();
                }
                if (cv8Var.e && (cv8Var.G || cv8Var.I)) {
                    gl.d3(new bv8(cv8Var, b));
                    return;
                } else {
                    cv8Var.e = false;
                    return;
                }
            case 1:
                cv8Var.I = true;
                cv8Var.postInvalidateOnAnimation();
                return;
            default:
                cv8Var.b();
                yw8.a.postRunnable(cv8Var.s);
                return;
        }
    }
}
