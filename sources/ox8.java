// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ox8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ px8 b;

    public /* synthetic */ ox8(px8 px8Var, byte b) {
        this.a = b;
        this.b = px8Var;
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
        kz8[] kz8VarArr;
        byte b2 = this.a;
        px8 px8Var = this.b;
        switch (b2) {
            case 0:
                synchronized (px8Var.b) {
                    kz8[] kz8VarArr2 = px8Var.c;
                    kz8 kz8Var = kz8VarArr2[0];
                    kz8[] kz8VarArr3 = px8Var.d;
                    b = 2;
                    kz8VarArr = new kz8[]{kz8Var, kz8VarArr3[0], kz8VarArr2[1], kz8VarArr3[1], kz8VarArr2[2], kz8VarArr3[2]};
                }
                boolean z = false;
                for (int i = 0; i < 6; i += 2) {
                    kz8 kz8Var2 = kz8VarArr[i];
                    kz8 kz8Var3 = kz8VarArr[i + 1];
                    if (kz8Var2 != null && !kz8Var2.c && kz8Var2.f) {
                        kz8Var2.e = true;
                        if (kz8Var3 != null) {
                            Bitmap bitmap = kz8Var3.b;
                            if (!kz8Var3.d) {
                                if (bitmap.getWidth() == kz8Var2.b.getWidth()) {
                                    break;
                                }
                            }
                        }
                        if (kz8Var3 != null) {
                            kz8Var3.a();
                        }
                        kz8Var3 = new kz8();
                        Bitmap createBitmap = Bitmap.createBitmap(kz8Var2.b.getWidth(), kz8Var2.b.getHeight(), Bitmap.Config.ARGB_8888);
                        kz8Var3.b = createBitmap;
                        kz8Var3.a = new Canvas(createBitmap);
                        synchronized (px8Var.b) {
                            kz8[] kz8VarArr4 = px8Var.d;
                            int i2 = 0;
                            while (true) {
                                kz8[] kz8VarArr5 = px8Var.c;
                                if (i2 >= kz8VarArr5.length) {
                                    i2 = 0;
                                } else if (kz8VarArr5[i2] != kz8Var2) {
                                    i2++;
                                }
                            }
                            kz8VarArr4[i2] = kz8Var3;
                        }
                        Bitmap bitmap2 = kz8Var2.b;
                        Utilities.stackBlurBitmap(bitmap2, Math.max(10, bitmap2.getWidth() / or7.J2));
                        synchronized (px8Var.b) {
                            if (!kz8Var3.d) {
                                kz8Var3.f = false;
                                kz8Var3.b.eraseColor(0);
                            }
                            kz8Var3.a.drawBitmap(bitmap2, 0.0f, 0.0f, (Paint) null);
                            kz8Var3.f = true;
                            Bitmap bitmap3 = kz8Var3.b;
                            int i3 = 0;
                            while (true) {
                                kz8[] kz8VarArr6 = px8Var.c;
                                if (i3 >= kz8VarArr6.length) {
                                    i3 = 0;
                                } else if (kz8VarArr6[i3] != kz8Var2) {
                                    i3++;
                                }
                            }
                            px8Var.a(i3, bitmap3);
                        }
                        if (!kz8Var2.d) {
                            kz8Var2.f = false;
                            kz8Var2.b.eraseColor(0);
                        }
                        kz8Var2.e = false;
                        if (!kz8Var2.d && kz8Var2.c) {
                            kz8Var2.d = true;
                            kz8Var2.b.recycle();
                        }
                        z = true;
                    }
                }
                if (z && px8Var.e && px8Var.h != null) {
                    px8Var.postInvalidateOnAnimation();
                }
                if (px8Var.e && (px8Var.G || px8Var.I)) {
                    gl.d3(new ox8(px8Var, b));
                    return;
                } else {
                    px8Var.e = false;
                    return;
                }
            case 1:
                px8Var.I = true;
                px8Var.postInvalidateOnAnimation();
                return;
            default:
                px8Var.b();
                lz8.a.postRunnable(px8Var.s);
                return;
        }
    }
}
