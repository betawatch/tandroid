// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a29 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b29 b;

    public /* synthetic */ a29(b29 b29Var, byte b) {
        this.a = b;
        this.b = b29Var;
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
        w39[] w39VarArr;
        byte b2 = this.a;
        b29 b29Var = this.b;
        switch (b2) {
            case 0:
                synchronized (b29Var.b) {
                    w39[] w39VarArr2 = b29Var.c;
                    w39 w39Var = w39VarArr2[0];
                    w39[] w39VarArr3 = b29Var.d;
                    b = 2;
                    w39VarArr = new w39[]{w39Var, w39VarArr3[0], w39VarArr2[1], w39VarArr3[1], w39VarArr2[2], w39VarArr3[2]};
                }
                boolean z = false;
                for (int i = 0; i < 6; i += 2) {
                    w39 w39Var2 = w39VarArr[i];
                    w39 w39Var3 = w39VarArr[i + 1];
                    if (w39Var2 != null && !w39Var2.c && w39Var2.f) {
                        w39Var2.e = true;
                        if (w39Var3 != null) {
                            Bitmap bitmap = w39Var3.b;
                            if (!w39Var3.d) {
                                if (bitmap.getWidth() == w39Var2.b.getWidth()) {
                                    break;
                                }
                            }
                        }
                        if (w39Var3 != null) {
                            w39Var3.a();
                        }
                        w39Var3 = new w39();
                        Bitmap createBitmap = Bitmap.createBitmap(w39Var2.b.getWidth(), w39Var2.b.getHeight(), Bitmap.Config.ARGB_8888);
                        w39Var3.b = createBitmap;
                        w39Var3.a = new Canvas(createBitmap);
                        synchronized (b29Var.b) {
                            w39[] w39VarArr4 = b29Var.d;
                            int i2 = 0;
                            while (true) {
                                w39[] w39VarArr5 = b29Var.c;
                                if (i2 >= w39VarArr5.length) {
                                    i2 = 0;
                                } else if (w39VarArr5[i2] != w39Var2) {
                                    i2++;
                                }
                            }
                            w39VarArr4[i2] = w39Var3;
                        }
                        Bitmap bitmap2 = w39Var2.b;
                        Utilities.stackBlurBitmap(bitmap2, Math.max(10, bitmap2.getWidth() / rv7.J2));
                        synchronized (b29Var.b) {
                            if (!w39Var3.d) {
                                w39Var3.f = false;
                                w39Var3.b.eraseColor(0);
                            }
                            w39Var3.a.drawBitmap(bitmap2, 0.0f, 0.0f, (Paint) null);
                            w39Var3.f = true;
                            Bitmap bitmap3 = w39Var3.b;
                            int i3 = 0;
                            while (true) {
                                w39[] w39VarArr6 = b29Var.c;
                                if (i3 >= w39VarArr6.length) {
                                    i3 = 0;
                                } else if (w39VarArr6[i3] != w39Var2) {
                                    i3++;
                                }
                            }
                            b29Var.a(i3, bitmap3);
                        }
                        if (!w39Var2.d) {
                            w39Var2.f = false;
                            w39Var2.b.eraseColor(0);
                        }
                        w39Var2.e = false;
                        if (!w39Var2.d && w39Var2.c) {
                            w39Var2.d = true;
                            w39Var2.b.recycle();
                        }
                        z = true;
                    }
                }
                if (z && b29Var.e && b29Var.h != null) {
                    b29Var.postInvalidateOnAnimation();
                }
                if (b29Var.e && (b29Var.G || b29Var.I)) {
                    bm.f3(new a29(b29Var, b));
                    return;
                } else {
                    b29Var.e = false;
                    return;
                }
            case 1:
                b29Var.I = true;
                b29Var.postInvalidateOnAnimation();
                return;
            default:
                b29Var.b();
                x39.a.postRunnable(b29Var.s);
                return;
        }
    }
}
