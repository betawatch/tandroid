// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class nu8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ou8 b;

    public /* synthetic */ nu8(ou8 ou8Var, byte b) {
        this.a = b;
        this.b = ou8Var;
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
        lw8[] lw8VarArr;
        byte b2 = this.a;
        ou8 ou8Var = this.b;
        switch (b2) {
            case 0:
                synchronized (ou8Var.b) {
                    lw8[] lw8VarArr2 = ou8Var.c;
                    lw8 lw8Var = lw8VarArr2[0];
                    lw8[] lw8VarArr3 = ou8Var.d;
                    b = 2;
                    lw8VarArr = new lw8[]{lw8Var, lw8VarArr3[0], lw8VarArr2[1], lw8VarArr3[1], lw8VarArr2[2], lw8VarArr3[2]};
                }
                boolean z = false;
                for (int i = 0; i < 6; i += 2) {
                    lw8 lw8Var2 = lw8VarArr[i];
                    lw8 lw8Var3 = lw8VarArr[i + 1];
                    if (lw8Var2 != null && !lw8Var2.c && lw8Var2.f) {
                        lw8Var2.e = true;
                        if (lw8Var3 != null) {
                            Bitmap bitmap = lw8Var3.b;
                            if (!lw8Var3.d) {
                                if (bitmap.getWidth() == lw8Var2.b.getWidth()) {
                                    break;
                                }
                            }
                        }
                        if (lw8Var3 != null) {
                            lw8Var3.a();
                        }
                        lw8Var3 = new lw8();
                        Bitmap createBitmap = Bitmap.createBitmap(lw8Var2.b.getWidth(), lw8Var2.b.getHeight(), Bitmap.Config.ARGB_8888);
                        lw8Var3.b = createBitmap;
                        lw8Var3.a = new Canvas(createBitmap);
                        synchronized (ou8Var.b) {
                            lw8[] lw8VarArr4 = ou8Var.d;
                            int i2 = 0;
                            while (true) {
                                lw8[] lw8VarArr5 = ou8Var.c;
                                if (i2 >= lw8VarArr5.length) {
                                    i2 = 0;
                                } else if (lw8VarArr5[i2] != lw8Var2) {
                                    i2++;
                                }
                            }
                            lw8VarArr4[i2] = lw8Var3;
                        }
                        Bitmap bitmap2 = lw8Var2.b;
                        Utilities.stackBlurBitmap(bitmap2, Math.max(10, bitmap2.getWidth() / jq7.J2));
                        synchronized (ou8Var.b) {
                            if (!lw8Var3.d) {
                                lw8Var3.f = false;
                                lw8Var3.b.eraseColor(0);
                            }
                            lw8Var3.a.drawBitmap(bitmap2, 0.0f, 0.0f, (Paint) null);
                            lw8Var3.f = true;
                            Bitmap bitmap3 = lw8Var3.b;
                            int i3 = 0;
                            while (true) {
                                lw8[] lw8VarArr6 = ou8Var.c;
                                if (i3 >= lw8VarArr6.length) {
                                    i3 = 0;
                                } else if (lw8VarArr6[i3] != lw8Var2) {
                                    i3++;
                                }
                            }
                            ou8Var.a(i3, bitmap3);
                        }
                        if (!lw8Var2.d) {
                            lw8Var2.f = false;
                            lw8Var2.b.eraseColor(0);
                        }
                        lw8Var2.e = false;
                        if (!lw8Var2.d && lw8Var2.c) {
                            lw8Var2.d = true;
                            lw8Var2.b.recycle();
                        }
                        z = true;
                    }
                }
                if (z && ou8Var.e && ou8Var.h != null) {
                    ou8Var.postInvalidateOnAnimation();
                }
                if (ou8Var.e && (ou8Var.J || ou8Var.L)) {
                    pm.h3(new nu8(ou8Var, b));
                    return;
                } else {
                    ou8Var.e = false;
                    return;
                }
            case 1:
                ou8Var.L = true;
                ou8Var.postInvalidateOnAnimation();
                return;
            default:
                ou8Var.b();
                mw8.a.postRunnable(ou8Var.s);
                return;
        }
    }
}
