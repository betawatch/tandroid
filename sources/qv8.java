// default package

import android.graphics.Bitmap;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class qv8 {
    public static kv3 a;
    public static final x25 b = new x25(25165824, (byte) 3);
    public static final t05 c = new t05(16, 0.75f, true, (byte) 3);
    public static final HashMap d = new HashMap();
    public static final HashSet e = new HashSet();

    public static int a(Bitmap bitmap) {
        if (bitmap == null) {
            return 0;
        }
        return bitmap.getAllocationByteCount();
    }

    public static void b(final int i, final vh7 vh7Var, Runnable runnable) {
        TLRPC.Document I0 = vh7Var.I0();
        if (I0 != null) {
            final long j = I0.id;
            if (kq7.w1(i).r4.M0.f || b.get(Long.valueOf(j)) != null || c.containsKey(Long.valueOf(j))) {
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
            final TLRPC.Message message = vh7Var.k;
            final String language = qo6.D0().y.getLanguage();
            final float f = an.p;
            kv3 kv3Var = a;
            if (kv3Var == null) {
                kv3Var = new kv3("pkpass", true);
                a = kv3Var;
            }
            kv3Var.postRunnable(new Runnable() { // from class: pv8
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
                    lv8 lv8Var = null;
                    if (message2 != null && !TextUtils.isEmpty(message2.attachPath)) {
                        file = new File(message2.attachPath);
                    }
                    file = null;
                    int i2 = i;
                    if (file == null) {
                        hk4.I(i2);
                        File P = hk4.P(message2, false, true);
                        if (P != null && P.exists()) {
                            file = P;
                        }
                    }
                    long j2 = j;
                    if (file == null) {
                        an.h3(new b12(i2, j2, vh7Var));
                        return;
                    }
                    try {
                        lv8 e2 = sv8.e(file, str, f2);
                        Bitmap bitmap = e2.n;
                        if (bitmap != null && (copy = bitmap.copy(Bitmap.Config.ARGB_8888, true)) != null) {
                            Utilities.stackBlurBitmap(copy, Math.max(4, Math.max(copy.getWidth(), copy.getHeight()) / 24));
                            e2.n.recycle();
                            e2.n = copy;
                        }
                        lv8Var = e2;
                    } catch (rv8 e3) {
                        mk4.b("pkpass: " + e3.getMessage());
                    } catch (Throwable th) {
                        mk4.g(th, true);
                    }
                    an.h3(new hv(lv8Var, j2, (byte) 27));
                }
            });
        }
    }
}
