// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gy8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hy8 b;

    public /* synthetic */ gy8(hy8 hy8Var, byte b) {
        this.a = b;
        this.b = hy8Var;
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
        c09[] c09VarArr;
        byte b2 = this.a;
        hy8 hy8Var = this.b;
        switch (b2) {
            case 0:
                synchronized (hy8Var.b) {
                    c09[] c09VarArr2 = hy8Var.c;
                    c09 c09Var = c09VarArr2[0];
                    c09[] c09VarArr3 = hy8Var.d;
                    b = 2;
                    c09VarArr = new c09[]{c09Var, c09VarArr3[0], c09VarArr2[1], c09VarArr3[1], c09VarArr2[2], c09VarArr3[2]};
                }
                boolean z = false;
                for (int i = 0; i < 6; i += 2) {
                    c09 c09Var2 = c09VarArr[i];
                    c09 c09Var3 = c09VarArr[i + 1];
                    if (c09Var2 != null && !c09Var2.c && c09Var2.f) {
                        c09Var2.e = true;
                        if (c09Var3 != null) {
                            Bitmap bitmap = c09Var3.b;
                            if (!c09Var3.d) {
                                if (bitmap.getWidth() == c09Var2.b.getWidth()) {
                                    break;
                                }
                            }
                        }
                        if (c09Var3 != null) {
                            c09Var3.a();
                        }
                        c09Var3 = new c09();
                        Bitmap createBitmap = Bitmap.createBitmap(c09Var2.b.getWidth(), c09Var2.b.getHeight(), Bitmap.Config.ARGB_8888);
                        c09Var3.b = createBitmap;
                        c09Var3.a = new Canvas(createBitmap);
                        synchronized (hy8Var.b) {
                            c09[] c09VarArr4 = hy8Var.d;
                            int i2 = 0;
                            while (true) {
                                c09[] c09VarArr5 = hy8Var.c;
                                if (i2 >= c09VarArr5.length) {
                                    i2 = 0;
                                } else if (c09VarArr5[i2] != c09Var2) {
                                    i2++;
                                }
                            }
                            c09VarArr4[i2] = c09Var3;
                        }
                        Bitmap bitmap2 = c09Var2.b;
                        Utilities.stackBlurBitmap(bitmap2, Math.max(10, bitmap2.getWidth() / es7.J2));
                        synchronized (hy8Var.b) {
                            if (!c09Var3.d) {
                                c09Var3.f = false;
                                c09Var3.b.eraseColor(0);
                            }
                            c09Var3.a.drawBitmap(bitmap2, 0.0f, 0.0f, (Paint) null);
                            c09Var3.f = true;
                            Bitmap bitmap3 = c09Var3.b;
                            int i3 = 0;
                            while (true) {
                                c09[] c09VarArr6 = hy8Var.c;
                                if (i3 >= c09VarArr6.length) {
                                    i3 = 0;
                                } else if (c09VarArr6[i3] != c09Var2) {
                                    i3++;
                                }
                            }
                            hy8Var.a(i3, bitmap3);
                        }
                        if (!c09Var2.d) {
                            c09Var2.f = false;
                            c09Var2.b.eraseColor(0);
                        }
                        c09Var2.e = false;
                        if (!c09Var2.d && c09Var2.c) {
                            c09Var2.d = true;
                            c09Var2.b.recycle();
                        }
                        z = true;
                    }
                }
                if (z && hy8Var.e && hy8Var.h != null) {
                    hy8Var.postInvalidateOnAnimation();
                }
                if (hy8Var.e && (hy8Var.G || hy8Var.I)) {
                    pl.e3(new gy8(hy8Var, b));
                    return;
                } else {
                    hy8Var.e = false;
                    return;
                }
            case 1:
                hy8Var.I = true;
                hy8Var.postInvalidateOnAnimation();
                return;
            default:
                hy8Var.b();
                d09.a.postRunnable(hy8Var.s);
                return;
        }
    }
}
