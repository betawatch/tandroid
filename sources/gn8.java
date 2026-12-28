// default package

import android.graphics.Bitmap;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class gn8 {
    public static js3 a;
    public static final xy4 b = new xy4(25165824, (byte) 2);
    public static final tw4 c = new tw4(16, 0.75f, true, (byte) 3);
    public static final HashMap d = new HashMap();
    public static final HashSet e = new HashSet();

    public static int a(Bitmap bitmap) {
        if (bitmap == null) {
            return 0;
        }
        return bitmap.getAllocationByteCount();
    }

    public static void b(final int i, final xa7 xa7Var, Runnable runnable) {
        TLRPC.Document I0 = xa7Var.I0();
        if (I0 != null) {
            final long j = I0.id;
            if (gj7.w1(i).r4.L0.f || b.get(Long.valueOf(j)) != null || c.containsKey(Long.valueOf(j))) {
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
            final String language = ki6.D0().y.getLanguage();
            final float f = nm.p;
            js3 js3Var = a;
            if (js3Var == null) {
                js3Var = new js3("pkpass", true);
                a = js3Var;
            }
            js3Var.postRunnable(new Runnable() { // from class: fn8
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
                    bn8 bn8Var = null;
                    if (message2 != null && !TextUtils.isEmpty(message2.attachPath)) {
                        file = new File(message2.attachPath);
                    }
                    file = null;
                    int i2 = i;
                    if (file == null) {
                        og4.I(i2);
                        File P = og4.P(message2, false, true);
                        if (P != null && P.exists()) {
                            file = P;
                        }
                    }
                    long j2 = j;
                    if (file == null) {
                        nm.h3(new gz1(i2, j2, xa7Var));
                        return;
                    }
                    try {
                        bn8 e2 = in8.e(file, str, f2);
                        Bitmap bitmap = e2.n;
                        if (bitmap != null && (copy = bitmap.copy(Bitmap.Config.ARGB_8888, true)) != null) {
                            Utilities.stackBlurBitmap(copy, Math.max(4, Math.max(copy.getWidth(), copy.getHeight()) / 24));
                            e2.n.recycle();
                            e2.n = copy;
                        }
                        bn8Var = e2;
                    } catch (hn8 e3) {
                        tg4.b("pkpass: " + e3.getMessage());
                    } catch (Throwable th) {
                        tg4.g(th, true);
                    }
                    nm.h3(new tu(bn8Var, j2, (byte) 26));
                }
            });
        }
    }
}
