// default package

import android.graphics.Bitmap;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class ek8 {
    public static uq3 a;
    public static final iw4 b = new iw4(25165824, (byte) 3);
    public static final eu4 c = new eu4(16, 0.75f, true, (byte) 3);
    public static final HashMap d = new HashMap();
    public static final HashSet e = new HashSet();

    public static int a(Bitmap bitmap) {
        if (bitmap == null) {
            return 0;
        }
        return bitmap.getAllocationByteCount();
    }

    public static void b(final int i, final z77 z77Var, Runnable runnable) {
        TLRPC.Document I0 = z77Var.I0();
        if (I0 != null) {
            final long j = I0.id;
            if (gg7.w1(i).r4.M0.f || b.get(Long.valueOf(j)) != null || c.containsKey(Long.valueOf(j))) {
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
            final fac facVar = z77Var.k;
            final String language = rf6.D0().y.getLanguage();
            final float f = pm.p;
            uq3 uq3Var = a;
            if (uq3Var == null) {
                uq3Var = new uq3("pkpass", true);
                a = uq3Var;
            }
            uq3Var.postRunnable(new Runnable() { // from class: dk8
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
                    fac facVar2 = fac.this;
                    zj8 zj8Var = null;
                    if (facVar2 != null && !TextUtils.isEmpty(facVar2.attachPath)) {
                        file = new File(facVar2.attachPath);
                    }
                    file = null;
                    int i2 = i;
                    if (file == null) {
                        le4.I(i2);
                        File P = le4.P(facVar2, false, true);
                        if (P != null && P.exists()) {
                            file = P;
                        }
                    }
                    long j2 = j;
                    if (file == null) {
                        pm.h3(new gy1(i2, j2, z77Var));
                        return;
                    }
                    try {
                        zj8 e2 = gk8.e(file, str, f2);
                        Bitmap bitmap = e2.n;
                        if (bitmap != null && (copy = bitmap.copy(Bitmap.Config.ARGB_8888, true)) != null) {
                            Utilities.stackBlurBitmap(copy, Math.max(4, Math.max(copy.getWidth(), copy.getHeight()) / 24));
                            e2.n.recycle();
                            e2.n = copy;
                        }
                        zj8Var = e2;
                    } catch (fk8 e3) {
                        qe4.b("pkpass: " + e3.getMessage());
                    } catch (Throwable th) {
                        qe4.g(th, true);
                    }
                    pm.h3(new uu(zj8Var, j2, (byte) 27));
                }
            });
        }
    }
}
