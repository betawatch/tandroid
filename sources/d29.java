// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d29 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e29 b;

    public /* synthetic */ d29(e29 e29Var, byte b) {
        this.a = b;
        this.b = e29Var;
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
        z39[] z39VarArr;
        byte b2 = this.a;
        e29 e29Var = this.b;
        switch (b2) {
            case 0:
                synchronized (e29Var.b) {
                    z39[] z39VarArr2 = e29Var.c;
                    z39 z39Var = z39VarArr2[0];
                    z39[] z39VarArr3 = e29Var.d;
                    b = 2;
                    z39VarArr = new z39[]{z39Var, z39VarArr3[0], z39VarArr2[1], z39VarArr3[1], z39VarArr2[2], z39VarArr3[2]};
                }
                boolean z = false;
                for (int i = 0; i < 6; i += 2) {
                    z39 z39Var2 = z39VarArr[i];
                    z39 z39Var3 = z39VarArr[i + 1];
                    if (z39Var2 != null && !z39Var2.c && z39Var2.f) {
                        z39Var2.e = true;
                        if (z39Var3 != null) {
                            Bitmap bitmap = z39Var3.b;
                            if (!z39Var3.d) {
                                if (bitmap.getWidth() == z39Var2.b.getWidth()) {
                                    break;
                                }
                            }
                        }
                        if (z39Var3 != null) {
                            z39Var3.a();
                        }
                        z39Var3 = new z39();
                        Bitmap createBitmap = Bitmap.createBitmap(z39Var2.b.getWidth(), z39Var2.b.getHeight(), Bitmap.Config.ARGB_8888);
                        z39Var3.b = createBitmap;
                        z39Var3.a = new Canvas(createBitmap);
                        synchronized (e29Var.b) {
                            z39[] z39VarArr4 = e29Var.d;
                            int i2 = 0;
                            while (true) {
                                z39[] z39VarArr5 = e29Var.c;
                                if (i2 >= z39VarArr5.length) {
                                    i2 = 0;
                                } else if (z39VarArr5[i2] != z39Var2) {
                                    i2++;
                                }
                            }
                            z39VarArr4[i2] = z39Var3;
                        }
                        Bitmap bitmap2 = z39Var2.b;
                        Utilities.stackBlurBitmap(bitmap2, Math.max(10, bitmap2.getWidth() / uv7.J2));
                        synchronized (e29Var.b) {
                            if (!z39Var3.d) {
                                z39Var3.f = false;
                                z39Var3.b.eraseColor(0);
                            }
                            z39Var3.a.drawBitmap(bitmap2, 0.0f, 0.0f, (Paint) null);
                            z39Var3.f = true;
                            Bitmap bitmap3 = z39Var3.b;
                            int i3 = 0;
                            while (true) {
                                z39[] z39VarArr6 = e29Var.c;
                                if (i3 >= z39VarArr6.length) {
                                    i3 = 0;
                                } else if (z39VarArr6[i3] != z39Var2) {
                                    i3++;
                                }
                            }
                            e29Var.a(i3, bitmap3);
                        }
                        if (!z39Var2.d) {
                            z39Var2.f = false;
                            z39Var2.b.eraseColor(0);
                        }
                        z39Var2.e = false;
                        if (!z39Var2.d && z39Var2.c) {
                            z39Var2.d = true;
                            z39Var2.b.recycle();
                        }
                        z = true;
                    }
                }
                if (z && e29Var.e && e29Var.h != null) {
                    e29Var.postInvalidateOnAnimation();
                }
                if (e29Var.e && (e29Var.G || e29Var.I)) {
                    bm.f3(new d29(e29Var, b));
                    return;
                } else {
                    e29Var.e = false;
                    return;
                }
            case 1:
                e29Var.I = true;
                e29Var.postInvalidateOnAnimation();
                return;
            default:
                e29Var.b();
                a49.a.postRunnable(e29Var.s);
                return;
        }
    }
}
