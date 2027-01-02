// default package

import android.graphics.Bitmap;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class kh8 {
    public static lp3 a;
    public static final ou4 b = new ou4(25165824, (byte) 3);
    public static final ks4 c = new ks4(16, 0.75f, true, (byte) 3);
    public static final HashMap d = new HashMap();
    public static final HashSet e = new HashSet();

    public static int a(Bitmap bitmap) {
        if (bitmap == null) {
            return 0;
        }
        return bitmap.getAllocationByteCount();
    }

    public static void b(final int i, final n57 n57Var, Runnable runnable) {
        dsb I0 = n57Var.I0();
        if (I0 != null) {
            final long j = I0.id;
            if (rd7.w1(i).r4.M0.f || b.get(Long.valueOf(j)) != null || c.containsKey(Long.valueOf(j))) {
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
            final a9c a9cVar = n57Var.k;
            final String language = md6.D0().y.getLanguage();
            final float f = pm.p;
            lp3 lp3Var = a;
            if (lp3Var == null) {
                lp3Var = new lp3("pkpass", true);
                a = lp3Var;
            }
            lp3Var.postRunnable(new Runnable() { // from class: jh8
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
                    a9c a9cVar2 = a9c.this;
                    fh8 fh8Var = null;
                    if (a9cVar2 != null && !TextUtils.isEmpty(a9cVar2.attachPath)) {
                        file = new File(a9cVar2.attachPath);
                    }
                    file = null;
                    int i2 = i;
                    if (file == null) {
                        sc4.I(i2);
                        File P = sc4.P(a9cVar2, false, true);
                        if (P != null && P.exists()) {
                            file = P;
                        }
                    }
                    long j2 = j;
                    if (file == null) {
                        pm.h3(new tx1(i2, j2, n57Var));
                        return;
                    }
                    try {
                        fh8 e2 = mh8.e(file, str, f2);
                        Bitmap bitmap = e2.n;
                        if (bitmap != null && (copy = bitmap.copy(Bitmap.Config.ARGB_8888, true)) != null) {
                            Utilities.stackBlurBitmap(copy, Math.max(4, Math.max(copy.getWidth(), copy.getHeight()) / 24));
                            e2.n.recycle();
                            e2.n = copy;
                        }
                        fh8Var = e2;
                    } catch (lh8 e3) {
                        xc4.b("pkpass: " + e3.getMessage());
                    } catch (Throwable th) {
                        xc4.g(th, true);
                    }
                    pm.h3(new uu(fh8Var, j2, (byte) 27));
                }
            });
        }
    }
}
