// default package

import android.graphics.Bitmap;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class uv8 {
    public static qv3 a;
    public static final d35 b = new d35(25165824, (byte) 3);
    public static final z05 c = new z05(16, 0.75f, true, (byte) 3);
    public static final HashMap d = new HashMap();
    public static final HashSet e = new HashSet();

    public static int a(Bitmap bitmap) {
        if (bitmap == null) {
            return 0;
        }
        return bitmap.getAllocationByteCount();
    }

    public static void b(final int i, final fi7 fi7Var, Runnable runnable) {
        TLRPC.Document I0 = fi7Var.I0();
        if (I0 != null) {
            final long j = I0.id;
            if (pq7.v1(i).r4.K0.f || b.get(Long.valueOf(j)) != null || c.containsKey(Long.valueOf(j))) {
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
            final TLRPC.Message message = fi7Var.k;
            final String language = xo6.D0().y.getLanguage();
            final float f = cn.p;
            qv3 qv3Var = a;
            if (qv3Var == null) {
                qv3Var = new qv3("pkpass", true);
                a = qv3Var;
            }
            qv3Var.postRunnable(new Runnable() { // from class: tv8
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
                    pv8 pv8Var = null;
                    if (message2 != null && !TextUtils.isEmpty(message2.attachPath)) {
                        file = new File(message2.attachPath);
                    }
                    file = null;
                    int i2 = i;
                    if (file == null) {
                        ok4.I(i2);
                        File P = ok4.P(message2, false, true);
                        if (P != null && P.exists()) {
                            file = P;
                        }
                    }
                    long j2 = j;
                    if (file == null) {
                        cn.g3(new i12(i2, j2, fi7Var));
                        return;
                    }
                    try {
                        pv8 e2 = wv8.e(file, str, f2);
                        Bitmap bitmap = e2.n;
                        if (bitmap != null && (copy = bitmap.copy(Bitmap.Config.ARGB_8888, true)) != null) {
                            Utilities.stackBlurBitmap(copy, Math.max(4, Math.max(copy.getWidth(), copy.getHeight()) / 24));
                            e2.n.recycle();
                            e2.n = copy;
                        }
                        pv8Var = e2;
                    } catch (vv8 e3) {
                        tk4.b("pkpass: " + e3.getMessage());
                    } catch (Throwable th) {
                        tk4.g(th, true);
                    }
                    cn.g3(new jv(pv8Var, j2, (byte) 28));
                }
            });
        }
    }
}
