// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nx8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ox8 b;

    public /* synthetic */ nx8(ox8 ox8Var, byte b) {
        this.a = b;
        this.b = ox8Var;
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
        jz8[] jz8VarArr;
        byte b2 = this.a;
        ox8 ox8Var = this.b;
        switch (b2) {
            case 0:
                synchronized (ox8Var.b) {
                    jz8[] jz8VarArr2 = ox8Var.c;
                    jz8 jz8Var = jz8VarArr2[0];
                    jz8[] jz8VarArr3 = ox8Var.d;
                    b = 2;
                    jz8VarArr = new jz8[]{jz8Var, jz8VarArr3[0], jz8VarArr2[1], jz8VarArr3[1], jz8VarArr2[2], jz8VarArr3[2]};
                }
                boolean z = false;
                for (int i = 0; i < 6; i += 2) {
                    jz8 jz8Var2 = jz8VarArr[i];
                    jz8 jz8Var3 = jz8VarArr[i + 1];
                    if (jz8Var2 != null && !jz8Var2.c && jz8Var2.f) {
                        jz8Var2.e = true;
                        if (jz8Var3 != null) {
                            Bitmap bitmap = jz8Var3.b;
                            if (!jz8Var3.d) {
                                if (bitmap.getWidth() == jz8Var2.b.getWidth()) {
                                    break;
                                }
                            }
                        }
                        if (jz8Var3 != null) {
                            jz8Var3.a();
                        }
                        jz8Var3 = new jz8();
                        Bitmap createBitmap = Bitmap.createBitmap(jz8Var2.b.getWidth(), jz8Var2.b.getHeight(), Bitmap.Config.ARGB_8888);
                        jz8Var3.b = createBitmap;
                        jz8Var3.a = new Canvas(createBitmap);
                        synchronized (ox8Var.b) {
                            jz8[] jz8VarArr4 = ox8Var.d;
                            int i2 = 0;
                            while (true) {
                                jz8[] jz8VarArr5 = ox8Var.c;
                                if (i2 >= jz8VarArr5.length) {
                                    i2 = 0;
                                } else if (jz8VarArr5[i2] != jz8Var2) {
                                    i2++;
                                }
                            }
                            jz8VarArr4[i2] = jz8Var3;
                        }
                        Bitmap bitmap2 = jz8Var2.b;
                        Utilities.stackBlurBitmap(bitmap2, Math.max(10, bitmap2.getWidth() / nr7.J2));
                        synchronized (ox8Var.b) {
                            if (!jz8Var3.d) {
                                jz8Var3.f = false;
                                jz8Var3.b.eraseColor(0);
                            }
                            jz8Var3.a.drawBitmap(bitmap2, 0.0f, 0.0f, (Paint) null);
                            jz8Var3.f = true;
                            Bitmap bitmap3 = jz8Var3.b;
                            int i3 = 0;
                            while (true) {
                                jz8[] jz8VarArr6 = ox8Var.c;
                                if (i3 >= jz8VarArr6.length) {
                                    i3 = 0;
                                } else if (jz8VarArr6[i3] != jz8Var2) {
                                    i3++;
                                }
                            }
                            ox8Var.a(i3, bitmap3);
                        }
                        if (!jz8Var2.d) {
                            jz8Var2.f = false;
                            jz8Var2.b.eraseColor(0);
                        }
                        jz8Var2.e = false;
                        if (!jz8Var2.d && jz8Var2.c) {
                            jz8Var2.d = true;
                            jz8Var2.b.recycle();
                        }
                        z = true;
                    }
                }
                if (z && ox8Var.e && ox8Var.h != null) {
                    ox8Var.postInvalidateOnAnimation();
                }
                if (ox8Var.e && (ox8Var.G || ox8Var.I)) {
                    gl.d3(new nx8(ox8Var, b));
                    return;
                } else {
                    ox8Var.e = false;
                    return;
                }
            case 1:
                ox8Var.I = true;
                ox8Var.postInvalidateOnAnimation();
                return;
            default:
                ox8Var.b();
                kz8.a.postRunnable(ox8Var.s);
                return;
        }
    }
}
