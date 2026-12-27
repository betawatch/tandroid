// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ca9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ da9 b;

    public /* synthetic */ ca9(da9 da9Var, byte b) {
        this.a = b;
        this.b = da9Var;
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
        cc9[] cc9VarArr;
        byte b2 = this.a;
        da9 da9Var = this.b;
        switch (b2) {
            case 0:
                synchronized (da9Var.b) {
                    cc9[] cc9VarArr2 = da9Var.c;
                    cc9 cc9Var = cc9VarArr2[0];
                    cc9[] cc9VarArr3 = da9Var.d;
                    b = 2;
                    cc9VarArr = new cc9[]{cc9Var, cc9VarArr3[0], cc9VarArr2[1], cc9VarArr3[1], cc9VarArr2[2], cc9VarArr3[2]};
                }
                boolean z = false;
                for (int i = 0; i < 6; i += 2) {
                    cc9 cc9Var2 = cc9VarArr[i];
                    cc9 cc9Var3 = cc9VarArr[i + 1];
                    if (cc9Var2 != null && !cc9Var2.c && cc9Var2.f) {
                        cc9Var2.e = true;
                        if (cc9Var3 != null) {
                            Bitmap bitmap = cc9Var3.b;
                            if (!cc9Var3.d) {
                                if (bitmap.getWidth() == cc9Var2.b.getWidth()) {
                                    break;
                                }
                            }
                        }
                        if (cc9Var3 != null) {
                            cc9Var3.a();
                        }
                        cc9Var3 = new cc9();
                        Bitmap createBitmap = Bitmap.createBitmap(cc9Var2.b.getWidth(), cc9Var2.b.getHeight(), Bitmap.Config.ARGB_8888);
                        cc9Var3.b = createBitmap;
                        cc9Var3.a = new Canvas(createBitmap);
                        synchronized (da9Var.b) {
                            cc9[] cc9VarArr4 = da9Var.d;
                            int i2 = 0;
                            while (true) {
                                cc9[] cc9VarArr5 = da9Var.c;
                                if (i2 >= cc9VarArr5.length) {
                                    i2 = 0;
                                } else if (cc9VarArr5[i2] != cc9Var2) {
                                    i2++;
                                }
                            }
                            cc9VarArr4[i2] = cc9Var3;
                        }
                        Bitmap bitmap2 = cc9Var2.b;
                        Utilities.stackBlurBitmap(bitmap2, Math.max(10, bitmap2.getWidth() / e38.J2));
                        synchronized (da9Var.b) {
                            if (!cc9Var3.d) {
                                cc9Var3.f = false;
                                cc9Var3.b.eraseColor(0);
                            }
                            cc9Var3.a.drawBitmap(bitmap2, 0.0f, 0.0f, (Paint) null);
                            cc9Var3.f = true;
                            Bitmap bitmap3 = cc9Var3.b;
                            int i3 = 0;
                            while (true) {
                                cc9[] cc9VarArr6 = da9Var.c;
                                if (i3 >= cc9VarArr6.length) {
                                    i3 = 0;
                                } else if (cc9VarArr6[i3] != cc9Var2) {
                                    i3++;
                                }
                            }
                            da9Var.a(i3, bitmap3);
                        }
                        if (!cc9Var2.d) {
                            cc9Var2.f = false;
                            cc9Var2.b.eraseColor(0);
                        }
                        cc9Var2.e = false;
                        if (!cc9Var2.d && cc9Var2.c) {
                            cc9Var2.d = true;
                            cc9Var2.b.recycle();
                        }
                        z = true;
                    }
                }
                if (z && da9Var.e && da9Var.h != null) {
                    da9Var.postInvalidateOnAnimation();
                }
                if (da9Var.e && (da9Var.J || da9Var.L)) {
                    an.h3(new ca9(da9Var, b));
                    return;
                } else {
                    da9Var.e = false;
                    return;
                }
            case 1:
                da9Var.L = true;
                da9Var.postInvalidateOnAnimation();
                return;
            default:
                da9Var.b();
                dc9.a.postRunnable(da9Var.s);
                return;
        }
    }
}
