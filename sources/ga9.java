// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ga9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ha9 b;

    public /* synthetic */ ga9(ha9 ha9Var, byte b) {
        this.a = b;
        this.b = ha9Var;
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
        gc9[] gc9VarArr;
        byte b2 = this.a;
        ha9 ha9Var = this.b;
        switch (b2) {
            case 0:
                synchronized (ha9Var.b) {
                    gc9[] gc9VarArr2 = ha9Var.c;
                    gc9 gc9Var = gc9VarArr2[0];
                    gc9[] gc9VarArr3 = ha9Var.d;
                    b = 2;
                    gc9VarArr = new gc9[]{gc9Var, gc9VarArr3[0], gc9VarArr2[1], gc9VarArr3[1], gc9VarArr2[2], gc9VarArr3[2]};
                }
                boolean z = false;
                for (int i = 0; i < 6; i += 2) {
                    gc9 gc9Var2 = gc9VarArr[i];
                    gc9 gc9Var3 = gc9VarArr[i + 1];
                    if (gc9Var2 != null && !gc9Var2.c && gc9Var2.f) {
                        gc9Var2.e = true;
                        if (gc9Var3 != null) {
                            Bitmap bitmap = gc9Var3.b;
                            if (!gc9Var3.d) {
                                if (bitmap.getWidth() == gc9Var2.b.getWidth()) {
                                    break;
                                }
                            }
                        }
                        if (gc9Var3 != null) {
                            gc9Var3.a();
                        }
                        gc9Var3 = new gc9();
                        Bitmap createBitmap = Bitmap.createBitmap(gc9Var2.b.getWidth(), gc9Var2.b.getHeight(), Bitmap.Config.ARGB_8888);
                        gc9Var3.b = createBitmap;
                        gc9Var3.a = new Canvas(createBitmap);
                        synchronized (ha9Var.b) {
                            gc9[] gc9VarArr4 = ha9Var.d;
                            int i2 = 0;
                            while (true) {
                                gc9[] gc9VarArr5 = ha9Var.c;
                                if (i2 >= gc9VarArr5.length) {
                                    i2 = 0;
                                } else if (gc9VarArr5[i2] != gc9Var2) {
                                    i2++;
                                }
                            }
                            gc9VarArr4[i2] = gc9Var3;
                        }
                        Bitmap bitmap2 = gc9Var2.b;
                        Utilities.stackBlurBitmap(bitmap2, Math.max(10, bitmap2.getWidth() / j38.J2));
                        synchronized (ha9Var.b) {
                            if (!gc9Var3.d) {
                                gc9Var3.f = false;
                                gc9Var3.b.eraseColor(0);
                            }
                            gc9Var3.a.drawBitmap(bitmap2, 0.0f, 0.0f, (Paint) null);
                            gc9Var3.f = true;
                            Bitmap bitmap3 = gc9Var3.b;
                            int i3 = 0;
                            while (true) {
                                gc9[] gc9VarArr6 = ha9Var.c;
                                if (i3 >= gc9VarArr6.length) {
                                    i3 = 0;
                                } else if (gc9VarArr6[i3] != gc9Var2) {
                                    i3++;
                                }
                            }
                            ha9Var.a(i3, bitmap3);
                        }
                        if (!gc9Var2.d) {
                            gc9Var2.f = false;
                            gc9Var2.b.eraseColor(0);
                        }
                        gc9Var2.e = false;
                        if (!gc9Var2.d && gc9Var2.c) {
                            gc9Var2.d = true;
                            gc9Var2.b.recycle();
                        }
                        z = true;
                    }
                }
                if (z && ha9Var.e && ha9Var.h != null) {
                    ha9Var.postInvalidateOnAnimation();
                }
                if (ha9Var.e && (ha9Var.J || ha9Var.L)) {
                    cn.g3(new ga9(ha9Var, b));
                    return;
                } else {
                    ha9Var.e = false;
                    return;
                }
            case 1:
                ha9Var.L = true;
                ha9Var.postInvalidateOnAnimation();
                return;
            default:
                ha9Var.b();
                hc9.a.postRunnable(ha9Var.s);
                return;
        }
    }
}
