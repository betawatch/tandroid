// default package

import android.graphics.Bitmap;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class pl8 {
    public static br3 a;
    public static final cx4 b = new cx4(25165824, (byte) 2);
    public static final wu4 c = new wu4(16, 0.75f, true, (byte) 3);
    public static final HashMap d = new HashMap();
    public static final HashSet e = new HashSet();

    public static int a(Bitmap bitmap) {
        if (bitmap == null) {
            return 0;
        }
        return bitmap.getAllocationByteCount();
    }

    public static void b(final int i, final k97 k97Var, Runnable runnable) {
        TLRPC.Document F0 = k97Var.F0();
        if (F0 != null) {
            final long j = F0.id;
            if (qh7.s1(i).n4.G0.f || b.get(Long.valueOf(j)) != null || c.containsKey(Long.valueOf(j))) {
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
            final TLRPC.Message message = k97Var.k;
            final String language = fg6.D0().y.getLanguage();
            final float f = ul.p;
            br3 br3Var = a;
            if (br3Var == null) {
                br3Var = new br3("pkpass", true);
                a = br3Var;
            }
            br3Var.postRunnable(new Runnable() { // from class: ol8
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
                    kl8 kl8Var = null;
                    if (message2 != null && !TextUtils.isEmpty(message2.attachPath)) {
                        file = new File(message2.attachPath);
                    }
                    file = null;
                    int i2 = i;
                    if (file == null) {
                        df4.H(i2);
                        File O = df4.O(message2, false, true);
                        if (O != null && O.exists()) {
                            file = O;
                        }
                    }
                    long j2 = j;
                    if (file == null) {
                        ul.e3(new dd2(j2, i2, k97Var));
                        return;
                    }
                    try {
                        kl8 e2 = rl8.e(file, str, f2);
                        Bitmap bitmap = e2.n;
                        if (bitmap != null && (copy = bitmap.copy(Bitmap.Config.ARGB_8888, true)) != null) {
                            Utilities.stackBlurBitmap(copy, Math.max(4, Math.max(copy.getWidth(), copy.getHeight()) / 24));
                            e2.n.recycle();
                            e2.n = copy;
                        }
                        kl8Var = e2;
                    } catch (ql8 e3) {
                        if4.b("pkpass: " + e3.getMessage());
                    } catch (Throwable th) {
                        if4.g(th, true);
                    }
                    ul.e3(new bu(kl8Var, j2, (byte) 26));
                }
            });
        }
    }
}
