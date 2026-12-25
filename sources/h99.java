// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class h99 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i99 b;

    public /* synthetic */ h99(i99 i99Var, byte b) {
        this.a = b;
        this.b = i99Var;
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
        hb9[] hb9VarArr;
        byte b2 = this.a;
        i99 i99Var = this.b;
        switch (b2) {
            case 0:
                synchronized (i99Var.b) {
                    hb9[] hb9VarArr2 = i99Var.c;
                    hb9 hb9Var = hb9VarArr2[0];
                    hb9[] hb9VarArr3 = i99Var.d;
                    b = 2;
                    hb9VarArr = new hb9[]{hb9Var, hb9VarArr3[0], hb9VarArr2[1], hb9VarArr3[1], hb9VarArr2[2], hb9VarArr3[2]};
                }
                boolean z = false;
                for (int i = 0; i < 6; i += 2) {
                    hb9 hb9Var2 = hb9VarArr[i];
                    hb9 hb9Var3 = hb9VarArr[i + 1];
                    if (hb9Var2 != null && !hb9Var2.c && hb9Var2.f) {
                        hb9Var2.e = true;
                        if (hb9Var3 != null) {
                            Bitmap bitmap = hb9Var3.b;
                            if (!hb9Var3.d) {
                                if (bitmap.getWidth() == hb9Var2.b.getWidth()) {
                                    break;
                                }
                            }
                        }
                        if (hb9Var3 != null) {
                            hb9Var3.a();
                        }
                        hb9Var3 = new hb9();
                        Bitmap createBitmap = Bitmap.createBitmap(hb9Var2.b.getWidth(), hb9Var2.b.getHeight(), Bitmap.Config.ARGB_8888);
                        hb9Var3.b = createBitmap;
                        hb9Var3.a = new Canvas(createBitmap);
                        synchronized (i99Var.b) {
                            hb9[] hb9VarArr4 = i99Var.d;
                            int i2 = 0;
                            while (true) {
                                hb9[] hb9VarArr5 = i99Var.c;
                                if (i2 >= hb9VarArr5.length) {
                                    i2 = 0;
                                } else if (hb9VarArr5[i2] != hb9Var2) {
                                    i2++;
                                }
                            }
                            hb9VarArr4[i2] = hb9Var3;
                        }
                        Bitmap bitmap2 = hb9Var2.b;
                        Utilities.stackBlurBitmap(bitmap2, Math.max(10, bitmap2.getWidth() / v28.J2));
                        synchronized (i99Var.b) {
                            if (!hb9Var3.d) {
                                hb9Var3.f = false;
                                hb9Var3.b.eraseColor(0);
                            }
                            hb9Var3.a.drawBitmap(bitmap2, 0.0f, 0.0f, (Paint) null);
                            hb9Var3.f = true;
                            Bitmap bitmap3 = hb9Var3.b;
                            int i3 = 0;
                            while (true) {
                                hb9[] hb9VarArr6 = i99Var.c;
                                if (i3 >= hb9VarArr6.length) {
                                    i3 = 0;
                                } else if (hb9VarArr6[i3] != hb9Var2) {
                                    i3++;
                                }
                            }
                            i99Var.a(i3, bitmap3);
                        }
                        if (!hb9Var2.d) {
                            hb9Var2.f = false;
                            hb9Var2.b.eraseColor(0);
                        }
                        hb9Var2.e = false;
                        if (!hb9Var2.d && hb9Var2.c) {
                            hb9Var2.d = true;
                            hb9Var2.b.recycle();
                        }
                        z = true;
                    }
                }
                if (z && i99Var.e && i99Var.h != null) {
                    i99Var.postInvalidateOnAnimation();
                }
                if (i99Var.e && (i99Var.J || i99Var.L)) {
                    cn.g3(new h99(i99Var, b));
                    return;
                } else {
                    i99Var.e = false;
                    return;
                }
            case 1:
                i99Var.L = true;
                i99Var.postInvalidateOnAnimation();
                return;
            default:
                i99Var.b();
                ib9.a.postRunnable(i99Var.s);
                return;
        }
    }
}
