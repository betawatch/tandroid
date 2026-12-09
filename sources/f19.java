// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f19 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g19 b;

    public /* synthetic */ f19(g19 g19Var, byte b) {
        this.a = b;
        this.b = g19Var;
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
        b39[] b39VarArr;
        byte b2 = this.a;
        g19 g19Var = this.b;
        switch (b2) {
            case 0:
                synchronized (g19Var.b) {
                    b39[] b39VarArr2 = g19Var.c;
                    b39 b39Var = b39VarArr2[0];
                    b39[] b39VarArr3 = g19Var.d;
                    b = 2;
                    b39VarArr = new b39[]{b39Var, b39VarArr3[0], b39VarArr2[1], b39VarArr3[1], b39VarArr2[2], b39VarArr3[2]};
                }
                boolean z = false;
                for (int i = 0; i < 6; i += 2) {
                    b39 b39Var2 = b39VarArr[i];
                    b39 b39Var3 = b39VarArr[i + 1];
                    if (b39Var2 != null && !b39Var2.c && b39Var2.f) {
                        b39Var2.e = true;
                        if (b39Var3 != null) {
                            Bitmap bitmap = b39Var3.b;
                            if (!b39Var3.d) {
                                if (bitmap.getWidth() == b39Var2.b.getWidth()) {
                                    break;
                                }
                            }
                        }
                        if (b39Var3 != null) {
                            b39Var3.a();
                        }
                        b39Var3 = new b39();
                        Bitmap createBitmap = Bitmap.createBitmap(b39Var2.b.getWidth(), b39Var2.b.getHeight(), Bitmap.Config.ARGB_8888);
                        b39Var3.b = createBitmap;
                        b39Var3.a = new Canvas(createBitmap);
                        synchronized (g19Var.b) {
                            b39[] b39VarArr4 = g19Var.d;
                            int i2 = 0;
                            while (true) {
                                b39[] b39VarArr5 = g19Var.c;
                                if (i2 >= b39VarArr5.length) {
                                    i2 = 0;
                                } else if (b39VarArr5[i2] != b39Var2) {
                                    i2++;
                                }
                            }
                            b39VarArr4[i2] = b39Var3;
                        }
                        Bitmap bitmap2 = b39Var2.b;
                        Utilities.stackBlurBitmap(bitmap2, Math.max(10, bitmap2.getWidth() / dv7.J2));
                        synchronized (g19Var.b) {
                            if (!b39Var3.d) {
                                b39Var3.f = false;
                                b39Var3.b.eraseColor(0);
                            }
                            b39Var3.a.drawBitmap(bitmap2, 0.0f, 0.0f, (Paint) null);
                            b39Var3.f = true;
                            Bitmap bitmap3 = b39Var3.b;
                            int i3 = 0;
                            while (true) {
                                b39[] b39VarArr6 = g19Var.c;
                                if (i3 >= b39VarArr6.length) {
                                    i3 = 0;
                                } else if (b39VarArr6[i3] != b39Var2) {
                                    i3++;
                                }
                            }
                            g19Var.a(i3, bitmap3);
                        }
                        if (!b39Var2.d) {
                            b39Var2.f = false;
                            b39Var2.b.eraseColor(0);
                        }
                        b39Var2.e = false;
                        if (!b39Var2.d && b39Var2.c) {
                            b39Var2.d = true;
                            b39Var2.b.recycle();
                        }
                        z = true;
                    }
                }
                if (z && g19Var.e && g19Var.h != null) {
                    g19Var.postInvalidateOnAnimation();
                }
                if (g19Var.e && (g19Var.G || g19Var.I)) {
                    bm.f3(new f19(g19Var, b));
                    return;
                } else {
                    g19Var.e = false;
                    return;
                }
            case 1:
                g19Var.I = true;
                g19Var.postInvalidateOnAnimation();
                return;
            default:
                g19Var.b();
                c39.a.postRunnable(g19Var.s);
                return;
        }
    }
}
