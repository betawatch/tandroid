// default package

import android.graphics.Bitmap;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public abstract class uu8 {
    public static ov3 a;
    public static final b35 b = new b35(25165824, (byte) 2);
    public static final x05 c = new x05(16, 0.75f, true, (byte) 3);
    public static final HashMap d = new HashMap();
    public static final HashSet e = new HashSet();

    public static int a(Bitmap bitmap) {
        if (bitmap == null) {
            return 0;
        }
        return bitmap.getAllocationByteCount();
    }

    public static void b(final int i, final qh7 qh7Var, Runnable runnable) {
        TLRPC.Document I0 = qh7Var.I0();
        if (I0 != null) {
            final long j = I0.id;
            if (cq7.w1(i).r4.K0.f || b.get(Long.valueOf(j)) != null || c.containsKey(Long.valueOf(j))) {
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
            final TLRPC.Message message = qh7Var.k;
            final String language = uo6.D0().y.getLanguage();
            final float f = cn.p;
            ov3 ov3Var = a;
            if (ov3Var == null) {
                ov3Var = new ov3("pkpass", true);
                a = ov3Var;
            }
            ov3Var.postRunnable(new Runnable() { // from class: tu8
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
                    pu8 pu8Var = null;
                    if (message2 != null && !TextUtils.isEmpty(message2.attachPath)) {
                        file = new File(message2.attachPath);
                    }
                    file = null;
                    int i2 = i;
                    if (file == null) {
                        mk4.I(i2);
                        File P = mk4.P(message2, false, true);
                        if (P != null && P.exists()) {
                            file = P;
                        }
                    }
                    long j2 = j;
                    if (file == null) {
                        cn.g3(new g12(i2, j2, qh7Var));
                        return;
                    }
                    try {
                        pu8 e2 = wu8.e(file, str, f2);
                        Bitmap bitmap = e2.n;
                        if (bitmap != null && (copy = bitmap.copy(Bitmap.Config.ARGB_8888, true)) != null) {
                            Utilities.stackBlurBitmap(copy, Math.max(4, Math.max(copy.getWidth(), copy.getHeight()) / 24));
                            e2.n.recycle();
                            e2.n = copy;
                        }
                        pu8Var = e2;
                    } catch (vu8 e3) {
                        rk4.b("pkpass: " + e3.getMessage());
                    } catch (Throwable th) {
                        rk4.g(th, true);
                    }
                    cn.g3(new jv(pu8Var, j2, (byte) 27));
                }
            });
        }
    }
}
