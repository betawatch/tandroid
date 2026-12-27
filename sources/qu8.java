// default package

import android.graphics.Bitmap;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class qu8 {
    public static jv3 a;
    public static final w25 b = new w25(25165824, (byte) 2);
    public static final s05 c = new s05(16, 0.75f, true, (byte) 3);
    public static final HashMap d = new HashMap();
    public static final HashSet e = new HashSet();

    public static int a(Bitmap bitmap) {
        if (bitmap == null) {
            return 0;
        }
        return bitmap.getAllocationByteCount();
    }

    public static void b(final int i, final hh7 hh7Var, Runnable runnable) {
        TLRPC.Document I0 = hh7Var.I0();
        if (I0 != null) {
            final long j = I0.id;
            if (wp7.w1(i).r4.L0.f || b.get(Long.valueOf(j)) != null || c.containsKey(Long.valueOf(j))) {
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
            final TLRPC.Message message = hh7Var.k;
            final String language = oo6.D0().y.getLanguage();
            final float f = an.p;
            jv3 jv3Var = a;
            if (jv3Var == null) {
                jv3Var = new jv3("pkpass", true);
                a = jv3Var;
            }
            jv3Var.postRunnable(new Runnable() { // from class: pu8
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
                    lu8 lu8Var = null;
                    if (message2 != null && !TextUtils.isEmpty(message2.attachPath)) {
                        file = new File(message2.attachPath);
                    }
                    file = null;
                    int i2 = i;
                    if (file == null) {
                        gk4.I(i2);
                        File P = gk4.P(message2, false, true);
                        if (P != null && P.exists()) {
                            file = P;
                        }
                    }
                    long j2 = j;
                    if (file == null) {
                        an.h3(new a12(i2, j2, hh7Var));
                        return;
                    }
                    try {
                        lu8 e2 = su8.e(file, str, f2);
                        Bitmap bitmap = e2.n;
                        if (bitmap != null && (copy = bitmap.copy(Bitmap.Config.ARGB_8888, true)) != null) {
                            Utilities.stackBlurBitmap(copy, Math.max(4, Math.max(copy.getWidth(), copy.getHeight()) / 24));
                            e2.n.recycle();
                            e2.n = copy;
                        }
                        lu8Var = e2;
                    } catch (ru8 e3) {
                        lk4.b("pkpass: " + e3.getMessage());
                    } catch (Throwable th) {
                        lk4.g(th, true);
                    }
                    an.h3(new hv(lu8Var, j2, (byte) 26));
                }
            });
        }
    }
}
