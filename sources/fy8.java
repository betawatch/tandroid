// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fy8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gy8 b;

    public /* synthetic */ fy8(gy8 gy8Var, byte b) {
        this.a = b;
        this.b = gy8Var;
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
        b09[] b09VarArr;
        byte b2 = this.a;
        gy8 gy8Var = this.b;
        switch (b2) {
            case 0:
                synchronized (gy8Var.b) {
                    b09[] b09VarArr2 = gy8Var.c;
                    b09 b09Var = b09VarArr2[0];
                    b09[] b09VarArr3 = gy8Var.d;
                    b = 2;
                    b09VarArr = new b09[]{b09Var, b09VarArr3[0], b09VarArr2[1], b09VarArr3[1], b09VarArr2[2], b09VarArr3[2]};
                }
                boolean z = false;
                for (int i = 0; i < 6; i += 2) {
                    b09 b09Var2 = b09VarArr[i];
                    b09 b09Var3 = b09VarArr[i + 1];
                    if (b09Var2 != null && !b09Var2.c && b09Var2.f) {
                        b09Var2.e = true;
                        if (b09Var3 != null) {
                            Bitmap bitmap = b09Var3.b;
                            if (!b09Var3.d) {
                                if (bitmap.getWidth() == b09Var2.b.getWidth()) {
                                    break;
                                }
                            }
                        }
                        if (b09Var3 != null) {
                            b09Var3.a();
                        }
                        b09Var3 = new b09();
                        Bitmap createBitmap = Bitmap.createBitmap(b09Var2.b.getWidth(), b09Var2.b.getHeight(), Bitmap.Config.ARGB_8888);
                        b09Var3.b = createBitmap;
                        b09Var3.a = new Canvas(createBitmap);
                        synchronized (gy8Var.b) {
                            b09[] b09VarArr4 = gy8Var.d;
                            int i2 = 0;
                            while (true) {
                                b09[] b09VarArr5 = gy8Var.c;
                                if (i2 >= b09VarArr5.length) {
                                    i2 = 0;
                                } else if (b09VarArr5[i2] != b09Var2) {
                                    i2++;
                                }
                            }
                            b09VarArr4[i2] = b09Var3;
                        }
                        Bitmap bitmap2 = b09Var2.b;
                        Utilities.stackBlurBitmap(bitmap2, Math.max(10, bitmap2.getWidth() / es7.J2));
                        synchronized (gy8Var.b) {
                            if (!b09Var3.d) {
                                b09Var3.f = false;
                                b09Var3.b.eraseColor(0);
                            }
                            b09Var3.a.drawBitmap(bitmap2, 0.0f, 0.0f, (Paint) null);
                            b09Var3.f = true;
                            Bitmap bitmap3 = b09Var3.b;
                            int i3 = 0;
                            while (true) {
                                b09[] b09VarArr6 = gy8Var.c;
                                if (i3 >= b09VarArr6.length) {
                                    i3 = 0;
                                } else if (b09VarArr6[i3] != b09Var2) {
                                    i3++;
                                }
                            }
                            gy8Var.a(i3, bitmap3);
                        }
                        if (!b09Var2.d) {
                            b09Var2.f = false;
                            b09Var2.b.eraseColor(0);
                        }
                        b09Var2.e = false;
                        if (!b09Var2.d && b09Var2.c) {
                            b09Var2.d = true;
                            b09Var2.b.recycle();
                        }
                        z = true;
                    }
                }
                if (z && gy8Var.e && gy8Var.h != null) {
                    gy8Var.postInvalidateOnAnimation();
                }
                if (gy8Var.e && (gy8Var.G || gy8Var.I)) {
                    ol.d3(new fy8(gy8Var, b));
                    return;
                } else {
                    gy8Var.e = false;
                    return;
                }
            case 1:
                gy8Var.I = true;
                gy8Var.postInvalidateOnAnimation();
                return;
            default:
                gy8Var.b();
                c09.a.postRunnable(gy8Var.s);
                return;
        }
    }
}
