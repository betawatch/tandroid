// default package

import android.graphics.Bitmap;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class pn8 {
    public static tr3 a;
    public static final vx4 b = new vx4(25165824, (byte) 2);
    public static final pv4 c = new pv4(16, 0.75f, true, (byte) 3);
    public static final HashMap d = new HashMap();
    public static final HashSet e = new HashSet();

    public static int a(Bitmap bitmap) {
        if (bitmap == null) {
            return 0;
        }
        return bitmap.getAllocationByteCount();
    }

    public static void b(final int i, final ab7 ab7Var, Runnable runnable) {
        TLRPC.Document F0 = ab7Var.F0();
        if (F0 != null) {
            final long j = F0.id;
            if (lj7.s1(i).n4.E0.f || b.get(Long.valueOf(j)) != null || c.containsKey(Long.valueOf(j))) {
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
            final TLRPC.Message message = ab7Var.k;
            final String language = hi6.D0().y.getLanguage();
            final float f = bm.p;
            tr3 tr3Var = a;
            if (tr3Var == null) {
                tr3Var = new tr3("pkpass", true);
                a = tr3Var;
            }
            tr3Var.postRunnable(new Runnable() { // from class: on8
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
                    kn8 kn8Var = null;
                    if (message2 != null && !TextUtils.isEmpty(message2.attachPath)) {
                        file = new File(message2.attachPath);
                    }
                    file = null;
                    int i2 = i;
                    if (file == null) {
                        wf4.H(i2);
                        File O = wf4.O(message2, false, true);
                        if (O != null && O.exists()) {
                            file = O;
                        }
                    }
                    long j2 = j;
                    if (file == null) {
                        bm.f3(new ld2(i2, j2, ab7Var));
                        return;
                    }
                    try {
                        kn8 e2 = rn8.e(file, str, f2);
                        Bitmap bitmap = e2.n;
                        if (bitmap != null && (copy = bitmap.copy(Bitmap.Config.ARGB_8888, true)) != null) {
                            Utilities.stackBlurBitmap(copy, Math.max(4, Math.max(copy.getWidth(), copy.getHeight()) / 24));
                            e2.n.recycle();
                            e2.n = copy;
                        }
                        kn8Var = e2;
                    } catch (qn8 e3) {
                        bg4.b("pkpass: " + e3.getMessage());
                    } catch (Throwable th) {
                        bg4.g(th, true);
                    }
                    bm.f3(new hu(kn8Var, j2, (byte) 26));
                }
            });
        }
    }
}
