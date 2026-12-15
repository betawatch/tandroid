// default package

import android.graphics.Bitmap;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class mn8 {
    public static rr3 a;
    public static final tx4 b = new tx4(25165824, (byte) 2);
    public static final nv4 c = new nv4(16, 0.75f, true, (byte) 3);
    public static final HashMap d = new HashMap();
    public static final HashSet e = new HashSet();

    public static int a(Bitmap bitmap) {
        if (bitmap == null) {
            return 0;
        }
        return bitmap.getAllocationByteCount();
    }

    public static void b(final int i, final xa7 xa7Var, Runnable runnable) {
        TLRPC.Document F0 = xa7Var.F0();
        if (F0 != null) {
            final long j = F0.id;
            if (ij7.s1(i).n4.E0.f || b.get(Long.valueOf(j)) != null || c.containsKey(Long.valueOf(j))) {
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
            final TLRPC.Message message = xa7Var.k;
            final String language = fi6.D0().y.getLanguage();
            final float f = bm.p;
            rr3 rr3Var = a;
            if (rr3Var == null) {
                rr3Var = new rr3("pkpass", true);
                a = rr3Var;
            }
            rr3Var.postRunnable(new Runnable() { // from class: ln8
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
                    hn8 hn8Var = null;
                    if (message2 != null && !TextUtils.isEmpty(message2.attachPath)) {
                        file = new File(message2.attachPath);
                    }
                    file = null;
                    int i2 = i;
                    if (file == null) {
                        uf4.H(i2);
                        File O = uf4.O(message2, false, true);
                        if (O != null && O.exists()) {
                            file = O;
                        }
                    }
                    long j2 = j;
                    if (file == null) {
                        bm.f3(new ld2(j2, i2, xa7Var));
                        return;
                    }
                    try {
                        hn8 e2 = on8.e(file, str, f2);
                        Bitmap bitmap = e2.n;
                        if (bitmap != null && (copy = bitmap.copy(Bitmap.Config.ARGB_8888, true)) != null) {
                            Utilities.stackBlurBitmap(copy, Math.max(4, Math.max(copy.getWidth(), copy.getHeight()) / 24));
                            e2.n.recycle();
                            e2.n = copy;
                        }
                        hn8Var = e2;
                    } catch (nn8 e3) {
                        zf4.b("pkpass: " + e3.getMessage());
                    } catch (Throwable th) {
                        zf4.g(th, true);
                    }
                    bm.f3(new hu(hn8Var, j2, (byte) 26));
                }
            });
        }
    }
}
