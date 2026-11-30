// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kw8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lw8 b;

    public /* synthetic */ kw8(lw8 lw8Var, byte b) {
        this.a = b;
        this.b = lw8Var;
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
        gy8[] gy8VarArr;
        byte b2 = this.a;
        lw8 lw8Var = this.b;
        switch (b2) {
            case 0:
                synchronized (lw8Var.b) {
                    gy8[] gy8VarArr2 = lw8Var.c;
                    gy8 gy8Var = gy8VarArr2[0];
                    gy8[] gy8VarArr3 = lw8Var.d;
                    b = 2;
                    gy8VarArr = new gy8[]{gy8Var, gy8VarArr3[0], gy8VarArr2[1], gy8VarArr3[1], gy8VarArr2[2], gy8VarArr3[2]};
                }
                boolean z = false;
                for (int i = 0; i < 6; i += 2) {
                    gy8 gy8Var2 = gy8VarArr[i];
                    gy8 gy8Var3 = gy8VarArr[i + 1];
                    if (gy8Var2 != null && !gy8Var2.c && gy8Var2.f) {
                        gy8Var2.e = true;
                        if (gy8Var3 != null) {
                            Bitmap bitmap = gy8Var3.b;
                            if (!gy8Var3.d) {
                                if (bitmap.getWidth() == gy8Var2.b.getWidth()) {
                                    break;
                                }
                            }
                        }
                        if (gy8Var3 != null) {
                            gy8Var3.a();
                        }
                        gy8Var3 = new gy8();
                        Bitmap createBitmap = Bitmap.createBitmap(gy8Var2.b.getWidth(), gy8Var2.b.getHeight(), Bitmap.Config.ARGB_8888);
                        gy8Var3.b = createBitmap;
                        gy8Var3.a = new Canvas(createBitmap);
                        synchronized (lw8Var.b) {
                            gy8[] gy8VarArr4 = lw8Var.d;
                            int i2 = 0;
                            while (true) {
                                gy8[] gy8VarArr5 = lw8Var.c;
                                if (i2 >= gy8VarArr5.length) {
                                    i2 = 0;
                                } else if (gy8VarArr5[i2] != gy8Var2) {
                                    i2++;
                                }
                            }
                            gy8VarArr4[i2] = gy8Var3;
                        }
                        Bitmap bitmap2 = gy8Var2.b;
                        Utilities.stackBlurBitmap(bitmap2, Math.max(10, bitmap2.getWidth() / lq7.J2));
                        synchronized (lw8Var.b) {
                            if (!gy8Var3.d) {
                                gy8Var3.f = false;
                                gy8Var3.b.eraseColor(0);
                            }
                            gy8Var3.a.drawBitmap(bitmap2, 0.0f, 0.0f, (Paint) null);
                            gy8Var3.f = true;
                            Bitmap bitmap3 = gy8Var3.b;
                            int i3 = 0;
                            while (true) {
                                gy8[] gy8VarArr6 = lw8Var.c;
                                if (i3 >= gy8VarArr6.length) {
                                    i3 = 0;
                                } else if (gy8VarArr6[i3] != gy8Var2) {
                                    i3++;
                                }
                            }
                            lw8Var.a(i3, bitmap3);
                        }
                        if (!gy8Var2.d) {
                            gy8Var2.f = false;
                            gy8Var2.b.eraseColor(0);
                        }
                        gy8Var2.e = false;
                        if (!gy8Var2.d && gy8Var2.c) {
                            gy8Var2.d = true;
                            gy8Var2.b.recycle();
                        }
                        z = true;
                    }
                }
                if (z && lw8Var.e && lw8Var.h != null) {
                    lw8Var.postInvalidateOnAnimation();
                }
                if (lw8Var.e && (lw8Var.G || lw8Var.I)) {
                    hl.d3(new kw8(lw8Var, b));
                    return;
                } else {
                    lw8Var.e = false;
                    return;
                }
            case 1:
                lw8Var.I = true;
                lw8Var.postInvalidateOnAnimation();
                return;
            default:
                lw8Var.b();
                hy8.a.postRunnable(lw8Var.s);
                return;
        }
    }
}
