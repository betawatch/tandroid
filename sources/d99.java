// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d99 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e99 b;

    public /* synthetic */ d99(e99 e99Var, byte b) {
        this.a = b;
        this.b = e99Var;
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
        db9[] db9VarArr;
        byte b2 = this.a;
        e99 e99Var = this.b;
        switch (b2) {
            case 0:
                synchronized (e99Var.b) {
                    db9[] db9VarArr2 = e99Var.c;
                    db9 db9Var = db9VarArr2[0];
                    db9[] db9VarArr3 = e99Var.d;
                    b = 2;
                    db9VarArr = new db9[]{db9Var, db9VarArr3[0], db9VarArr2[1], db9VarArr3[1], db9VarArr2[2], db9VarArr3[2]};
                }
                boolean z = false;
                for (int i = 0; i < 6; i += 2) {
                    db9 db9Var2 = db9VarArr[i];
                    db9 db9Var3 = db9VarArr[i + 1];
                    if (db9Var2 != null && !db9Var2.c && db9Var2.f) {
                        db9Var2.e = true;
                        if (db9Var3 != null) {
                            Bitmap bitmap = db9Var3.b;
                            if (!db9Var3.d) {
                                if (bitmap.getWidth() == db9Var2.b.getWidth()) {
                                    break;
                                }
                            }
                        }
                        if (db9Var3 != null) {
                            db9Var3.a();
                        }
                        db9Var3 = new db9();
                        Bitmap createBitmap = Bitmap.createBitmap(db9Var2.b.getWidth(), db9Var2.b.getHeight(), Bitmap.Config.ARGB_8888);
                        db9Var3.b = createBitmap;
                        db9Var3.a = new Canvas(createBitmap);
                        synchronized (e99Var.b) {
                            db9[] db9VarArr4 = e99Var.d;
                            int i2 = 0;
                            while (true) {
                                db9[] db9VarArr5 = e99Var.c;
                                if (i2 >= db9VarArr5.length) {
                                    i2 = 0;
                                } else if (db9VarArr5[i2] != db9Var2) {
                                    i2++;
                                }
                            }
                            db9VarArr4[i2] = db9Var3;
                        }
                        Bitmap bitmap2 = db9Var2.b;
                        Utilities.stackBlurBitmap(bitmap2, Math.max(10, bitmap2.getWidth() / q28.J2));
                        synchronized (e99Var.b) {
                            if (!db9Var3.d) {
                                db9Var3.f = false;
                                db9Var3.b.eraseColor(0);
                            }
                            db9Var3.a.drawBitmap(bitmap2, 0.0f, 0.0f, (Paint) null);
                            db9Var3.f = true;
                            Bitmap bitmap3 = db9Var3.b;
                            int i3 = 0;
                            while (true) {
                                db9[] db9VarArr6 = e99Var.c;
                                if (i3 >= db9VarArr6.length) {
                                    i3 = 0;
                                } else if (db9VarArr6[i3] != db9Var2) {
                                    i3++;
                                }
                            }
                            e99Var.a(i3, bitmap3);
                        }
                        if (!db9Var2.d) {
                            db9Var2.f = false;
                            db9Var2.b.eraseColor(0);
                        }
                        db9Var2.e = false;
                        if (!db9Var2.d && db9Var2.c) {
                            db9Var2.d = true;
                            db9Var2.b.recycle();
                        }
                        z = true;
                    }
                }
                if (z && e99Var.e && e99Var.h != null) {
                    e99Var.postInvalidateOnAnimation();
                }
                if (e99Var.e && (e99Var.J || e99Var.L)) {
                    an.h3(new d99(e99Var, b));
                    return;
                } else {
                    e99Var.e = false;
                    return;
                }
            case 1:
                e99Var.L = true;
                e99Var.postInvalidateOnAnimation();
                return;
            default:
                e99Var.b();
                eb9.a.postRunnable(e99Var.s);
                return;
        }
    }
}
