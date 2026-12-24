// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o39 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p39 b;

    public /* synthetic */ o39(p39 p39Var, byte b) {
        this.a = b;
        this.b = p39Var;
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
        q59[] q59VarArr;
        byte b2 = this.a;
        p39 p39Var = this.b;
        switch (b2) {
            case 0:
                synchronized (p39Var.b) {
                    q59[] q59VarArr2 = p39Var.c;
                    q59 q59Var = q59VarArr2[0];
                    q59[] q59VarArr3 = p39Var.d;
                    b = 2;
                    q59VarArr = new q59[]{q59Var, q59VarArr3[0], q59VarArr2[1], q59VarArr3[1], q59VarArr2[2], q59VarArr3[2]};
                }
                boolean z = false;
                for (int i = 0; i < 6; i += 2) {
                    q59 q59Var2 = q59VarArr[i];
                    q59 q59Var3 = q59VarArr[i + 1];
                    if (q59Var2 != null && !q59Var2.c && q59Var2.f) {
                        q59Var2.e = true;
                        if (q59Var3 != null) {
                            Bitmap bitmap = q59Var3.b;
                            if (!q59Var3.d) {
                                if (bitmap.getWidth() == q59Var2.b.getWidth()) {
                                    break;
                                }
                            }
                        }
                        if (q59Var3 != null) {
                            q59Var3.a();
                        }
                        q59Var3 = new q59();
                        Bitmap createBitmap = Bitmap.createBitmap(q59Var2.b.getWidth(), q59Var2.b.getHeight(), Bitmap.Config.ARGB_8888);
                        q59Var3.b = createBitmap;
                        q59Var3.a = new Canvas(createBitmap);
                        synchronized (p39Var.b) {
                            q59[] q59VarArr4 = p39Var.d;
                            int i2 = 0;
                            while (true) {
                                q59[] q59VarArr5 = p39Var.c;
                                if (i2 >= q59VarArr5.length) {
                                    i2 = 0;
                                } else if (q59VarArr5[i2] != q59Var2) {
                                    i2++;
                                }
                            }
                            q59VarArr4[i2] = q59Var3;
                        }
                        Bitmap bitmap2 = q59Var2.b;
                        Utilities.stackBlurBitmap(bitmap2, Math.max(10, bitmap2.getWidth() / xw7.J2));
                        synchronized (p39Var.b) {
                            if (!q59Var3.d) {
                                q59Var3.f = false;
                                q59Var3.b.eraseColor(0);
                            }
                            q59Var3.a.drawBitmap(bitmap2, 0.0f, 0.0f, (Paint) null);
                            q59Var3.f = true;
                            Bitmap bitmap3 = q59Var3.b;
                            int i3 = 0;
                            while (true) {
                                q59[] q59VarArr6 = p39Var.c;
                                if (i3 >= q59VarArr6.length) {
                                    i3 = 0;
                                } else if (q59VarArr6[i3] != q59Var2) {
                                    i3++;
                                }
                            }
                            p39Var.a(i3, bitmap3);
                        }
                        if (!q59Var2.d) {
                            q59Var2.f = false;
                            q59Var2.b.eraseColor(0);
                        }
                        q59Var2.e = false;
                        if (!q59Var2.d && q59Var2.c) {
                            q59Var2.d = true;
                            q59Var2.b.recycle();
                        }
                        z = true;
                    }
                }
                if (z && p39Var.e && p39Var.h != null) {
                    p39Var.postInvalidateOnAnimation();
                }
                if (p39Var.e && (p39Var.G || p39Var.I)) {
                    bm.g3(new o39(p39Var, b));
                    return;
                } else {
                    p39Var.e = false;
                    return;
                }
            case 1:
                p39Var.I = true;
                p39Var.postInvalidateOnAnimation();
                return;
            default:
                p39Var.b();
                r59.a.postRunnable(p39Var.s);
                return;
        }
    }
}
