// default package

import android.graphics.Bitmap;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class ip8 {
    public static xr3 a;
    public static final cy4 b = new cy4(25165824, (byte) 3);
    public static final xv4 c = new xv4(16, 0.75f, true, (byte) 3);
    public static final HashMap d = new HashMap();
    public static final HashSet e = new HashSet();

    public static int a(Bitmap bitmap) {
        if (bitmap == null) {
            return 0;
        }
        return bitmap.getAllocationByteCount();
    }

    public static void b(final int i, final fc7 fc7Var, Runnable runnable) {
        TLRPC.Document I0 = fc7Var.I0();
        if (I0 != null) {
            final long j = I0.id;
            if (pk7.u1(i).n4.K0.f || b.get(Long.valueOf(j)) != null || c.containsKey(Long.valueOf(j))) {
                return;
            }
            HashMap hashMap = d;
            ArrayList arrayList = (ArrayList) hashMap.get(Long.valueOf(j));
            if (arrayList != null) {
                if (runnable != null) {
                    arrayList.add(runnable);
                }
                e.add(Long.valueOf(j));
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            if (runnable != null) {
                arrayList2.add(runnable);
            }
            hashMap.put(Long.valueOf(j), arrayList2);
            final TLRPC.Message message = fc7Var.k;
            final String language = wi6.D0().y.getLanguage();
            final float f = bm.p;
            xr3 xr3Var = a;
            if (xr3Var == null) {
                xr3Var = new xr3("pkpass", true);
                a = xr3Var;
            }
            xr3Var.postRunnable(new Runnable() { // from class: hp8
                /* JADX WARN: Code restructure failed: missing block: B:6:0x001c, code lost:
                
                    if (r4.exists() == false) goto L8;
                 */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final void run() {
                    File file;
                    Bitmap copy;
                    String str = language;
                    float f2 = f;
                    TLRPC.Message message2 = TLRPC.Message.this;
                    dp8 dp8Var = null;
                    if (message2 != null && !TextUtils.isEmpty(message2.attachPath)) {
                        file = new File(message2.attachPath);
                    }
                    file = null;
                    int i2 = i;
                    if (file == null) {
                        uf4.I(i2);
                        File P = uf4.P(message2, false, true);
                        if (P != null && P.exists()) {
                            file = P;
                        }
                    }
                    long j2 = j;
                    if (file == null) {
                        bm.g3(new kd2(i2, j2, fc7Var));
                        return;
                    }
                    try {
                        dp8 e2 = kp8.e(file, str, f2);
                        Bitmap bitmap = e2.n;
                        if (bitmap != null && (copy = bitmap.copy(Bitmap.Config.ARGB_8888, true)) != null) {
                            Utilities.stackBlurBitmap(copy, Math.max(4, Math.max(copy.getWidth(), copy.getHeight()) / 24));
                            e2.n.recycle();
                            e2.n = copy;
                        }
                        dp8Var = e2;
                    } catch (jp8 e3) {
                        zf4.b("pkpass: " + e3.getMessage());
                    } catch (Throwable th) {
                        zf4.g(th, true);
                    }
                    bm.g3(new hu(dp8Var, j2, (byte) 28));
                }
            });
        }
    }
}
