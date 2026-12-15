// default package

import android.graphics.Bitmap;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class sn8 {
    public static ur3 a;
    public static final yx4 b = new yx4(25165824, (byte) 2);
    public static final sv4 c = new sv4(16, 0.75f, true, (byte) 3);
    public static final HashMap d = new HashMap();
    public static final HashSet e = new HashSet();

    public static int a(Bitmap bitmap) {
        if (bitmap == null) {
            return 0;
        }
        return bitmap.getAllocationByteCount();
    }

    public static void b(final int i, final db7 db7Var, Runnable runnable) {
        TLRPC.Document F0 = db7Var.F0();
        if (F0 != null) {
            final long j = F0.id;
            if (oj7.s1(i).n4.E0.f || b.get(Long.valueOf(j)) != null || c.containsKey(Long.valueOf(j))) {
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
            final TLRPC.Message message = db7Var.k;
            final String language = ki6.D0().y.getLanguage();
            final float f = bm.p;
            ur3 ur3Var = a;
            if (ur3Var == null) {
                ur3Var = new ur3("pkpass", true);
                a = ur3Var;
            }
            ur3Var.postRunnable(new Runnable() { // from class: rn8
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
                    nn8 nn8Var = null;
                    if (message2 != null && !TextUtils.isEmpty(message2.attachPath)) {
                        file = new File(message2.attachPath);
                    }
                    file = null;
                    int i2 = i;
                    if (file == null) {
                        xf4.H(i2);
                        File O = xf4.O(message2, false, true);
                        if (O != null && O.exists()) {
                            file = O;
                        }
                    }
                    long j2 = j;
                    if (file == null) {
                        bm.f3(new ld2(i2, j2, db7Var));
                        return;
                    }
                    try {
                        nn8 e2 = un8.e(file, str, f2);
                        Bitmap bitmap = e2.n;
                        if (bitmap != null && (copy = bitmap.copy(Bitmap.Config.ARGB_8888, true)) != null) {
                            Utilities.stackBlurBitmap(copy, Math.max(4, Math.max(copy.getWidth(), copy.getHeight()) / 24));
                            e2.n.recycle();
                            e2.n = copy;
                        }
                        nn8Var = e2;
                    } catch (tn8 e3) {
                        cg4.b("pkpass: " + e3.getMessage());
                    } catch (Throwable th) {
                        cg4.g(th, true);
                    }
                    bm.f3(new hu(nn8Var, j2, (byte) 26));
                }
            });
        }
    }
}
