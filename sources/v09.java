// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class v09 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w09 b;

    public /* synthetic */ v09(w09 w09Var, byte b) {
        this.a = b;
        this.b = w09Var;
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
        q29[] q29VarArr;
        byte b2 = this.a;
        w09 w09Var = this.b;
        switch (b2) {
            case 0:
                synchronized (w09Var.b) {
                    q29[] q29VarArr2 = w09Var.c;
                    q29 q29Var = q29VarArr2[0];
                    q29[] q29VarArr3 = w09Var.d;
                    b = 2;
                    q29VarArr = new q29[]{q29Var, q29VarArr3[0], q29VarArr2[1], q29VarArr3[1], q29VarArr2[2], q29VarArr3[2]};
                }
                boolean z = false;
                for (int i = 0; i < 6; i += 2) {
                    q29 q29Var2 = q29VarArr[i];
                    q29 q29Var3 = q29VarArr[i + 1];
                    if (q29Var2 != null && !q29Var2.c && q29Var2.f) {
                        q29Var2.e = true;
                        if (q29Var3 != null) {
                            Bitmap bitmap = q29Var3.b;
                            if (!q29Var3.d) {
                                if (bitmap.getWidth() == q29Var2.b.getWidth()) {
                                    break;
                                }
                            }
                        }
                        if (q29Var3 != null) {
                            q29Var3.a();
                        }
                        q29Var3 = new q29();
                        Bitmap createBitmap = Bitmap.createBitmap(q29Var2.b.getWidth(), q29Var2.b.getHeight(), Bitmap.Config.ARGB_8888);
                        q29Var3.b = createBitmap;
                        q29Var3.a = new Canvas(createBitmap);
                        synchronized (w09Var.b) {
                            q29[] q29VarArr4 = w09Var.d;
                            int i2 = 0;
                            while (true) {
                                q29[] q29VarArr5 = w09Var.c;
                                if (i2 >= q29VarArr5.length) {
                                    i2 = 0;
                                } else if (q29VarArr5[i2] != q29Var2) {
                                    i2++;
                                }
                            }
                            q29VarArr4[i2] = q29Var3;
                        }
                        Bitmap bitmap2 = q29Var2.b;
                        Utilities.stackBlurBitmap(bitmap2, Math.max(10, bitmap2.getWidth() / ru7.J2));
                        synchronized (w09Var.b) {
                            if (!q29Var3.d) {
                                q29Var3.f = false;
                                q29Var3.b.eraseColor(0);
                            }
                            q29Var3.a.drawBitmap(bitmap2, 0.0f, 0.0f, (Paint) null);
                            q29Var3.f = true;
                            Bitmap bitmap3 = q29Var3.b;
                            int i3 = 0;
                            while (true) {
                                q29[] q29VarArr6 = w09Var.c;
                                if (i3 >= q29VarArr6.length) {
                                    i3 = 0;
                                } else if (q29VarArr6[i3] != q29Var2) {
                                    i3++;
                                }
                            }
                            w09Var.a(i3, bitmap3);
                        }
                        if (!q29Var2.d) {
                            q29Var2.f = false;
                            q29Var2.b.eraseColor(0);
                        }
                        q29Var2.e = false;
                        if (!q29Var2.d && q29Var2.c) {
                            q29Var2.d = true;
                            q29Var2.b.recycle();
                        }
                        z = true;
                    }
                }
                if (z && w09Var.e && w09Var.h != null) {
                    w09Var.postInvalidateOnAnimation();
                }
                if (w09Var.e && (w09Var.G || w09Var.I)) {
                    am.f3(new v09(w09Var, b));
                    return;
                } else {
                    w09Var.e = false;
                    return;
                }
            case 1:
                w09Var.I = true;
                w09Var.postInvalidateOnAnimation();
                return;
            default:
                w09Var.b();
                r29.a.postRunnable(w09Var.s);
                return;
        }
    }
}
