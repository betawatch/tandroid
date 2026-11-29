// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kv8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lv8 b;

    public /* synthetic */ kv8(lv8 lv8Var, byte b) {
        this.a = b;
        this.b = lv8Var;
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
        hx8[] hx8VarArr;
        byte b2 = this.a;
        lv8 lv8Var = this.b;
        switch (b2) {
            case 0:
                synchronized (lv8Var.b) {
                    hx8[] hx8VarArr2 = lv8Var.c;
                    hx8 hx8Var = hx8VarArr2[0];
                    hx8[] hx8VarArr3 = lv8Var.d;
                    b = 2;
                    hx8VarArr = new hx8[]{hx8Var, hx8VarArr3[0], hx8VarArr2[1], hx8VarArr3[1], hx8VarArr2[2], hx8VarArr3[2]};
                }
                boolean z = false;
                for (int i = 0; i < 6; i += 2) {
                    hx8 hx8Var2 = hx8VarArr[i];
                    hx8 hx8Var3 = hx8VarArr[i + 1];
                    if (hx8Var2 != null && !hx8Var2.c && hx8Var2.f) {
                        hx8Var2.e = true;
                        if (hx8Var3 != null) {
                            Bitmap bitmap = hx8Var3.b;
                            if (!hx8Var3.d) {
                                if (bitmap.getWidth() == hx8Var2.b.getWidth()) {
                                    break;
                                }
                            }
                        }
                        if (hx8Var3 != null) {
                            hx8Var3.a();
                        }
                        hx8Var3 = new hx8();
                        Bitmap createBitmap = Bitmap.createBitmap(hx8Var2.b.getWidth(), hx8Var2.b.getHeight(), Bitmap.Config.ARGB_8888);
                        hx8Var3.b = createBitmap;
                        hx8Var3.a = new Canvas(createBitmap);
                        synchronized (lv8Var.b) {
                            hx8[] hx8VarArr4 = lv8Var.d;
                            int i2 = 0;
                            while (true) {
                                hx8[] hx8VarArr5 = lv8Var.c;
                                if (i2 >= hx8VarArr5.length) {
                                    i2 = 0;
                                } else if (hx8VarArr5[i2] != hx8Var2) {
                                    i2++;
                                }
                            }
                            hx8VarArr4[i2] = hx8Var3;
                        }
                        Bitmap bitmap2 = hx8Var2.b;
                        Utilities.stackBlurBitmap(bitmap2, Math.max(10, bitmap2.getWidth() / op7.J2));
                        synchronized (lv8Var.b) {
                            if (!hx8Var3.d) {
                                hx8Var3.f = false;
                                hx8Var3.b.eraseColor(0);
                            }
                            hx8Var3.a.drawBitmap(bitmap2, 0.0f, 0.0f, (Paint) null);
                            hx8Var3.f = true;
                            Bitmap bitmap3 = hx8Var3.b;
                            int i3 = 0;
                            while (true) {
                                hx8[] hx8VarArr6 = lv8Var.c;
                                if (i3 >= hx8VarArr6.length) {
                                    i3 = 0;
                                } else if (hx8VarArr6[i3] != hx8Var2) {
                                    i3++;
                                }
                            }
                            lv8Var.a(i3, bitmap3);
                        }
                        if (!hx8Var2.d) {
                            hx8Var2.f = false;
                            hx8Var2.b.eraseColor(0);
                        }
                        hx8Var2.e = false;
                        if (!hx8Var2.d && hx8Var2.c) {
                            hx8Var2.d = true;
                            hx8Var2.b.recycle();
                        }
                        z = true;
                    }
                }
                if (z && lv8Var.e && lv8Var.h != null) {
                    lv8Var.postInvalidateOnAnimation();
                }
                if (lv8Var.e && (lv8Var.G || lv8Var.I)) {
                    hm.c3(new kv8(lv8Var, b));
                    return;
                } else {
                    lv8Var.e = false;
                    return;
                }
            case 1:
                lv8Var.I = true;
                lv8Var.postInvalidateOnAnimation();
                return;
            default:
                lv8Var.b();
                ix8.a.postRunnable(lv8Var.s);
                return;
        }
    }
}
