// default package

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class i59 implements ae4 {
    public static final Charset c = Charset.forName("UTF-8");
    public final File a;
    public h59 b;

    public i59(File file) {
        this.a = file;
    }

    @Override // ae4
    public final void a() {
        lo2.b(this.b, "There was a problem closing the Crashlytics log file.");
        this.b = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0085 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0072  */
    @Override // ae4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String b() {
        nf0 nf0Var;
        byte[] bArr;
        File file = this.a;
        if (file.exists()) {
            if (this.b == null) {
                try {
                    this.b = new h59(file);
                } catch (IOException e) {
                    Log.e("FirebaseCrashlytics", "Could not open log file: " + file, e);
                }
            }
            h59 h59Var = this.b;
            if (h59Var != null) {
                int[] iArr = {0};
                int i = 16;
                if (h59Var.c != 0) {
                    e59 e59Var = h59Var.e;
                    int i2 = e59Var.b;
                    int i3 = h59Var.d.b;
                    int i4 = e59Var.c;
                    i = i2 >= i3 ? 16 + (i2 - i3) + 4 + i4 : (((i2 + 4) + i4) + h59Var.b) - i3;
                }
                byte[] bArr2 = new byte[i];
                try {
                    h59Var.a(new jl4(bArr2, iArr, (byte) 20));
                } catch (IOException e2) {
                    Log.e("FirebaseCrashlytics", "A problem occurred while reading the Crashlytics log file.", e2);
                }
                nf0Var = new nf0(iArr[0], bArr2);
                if (nf0Var != null) {
                    bArr = null;
                } else {
                    int i5 = nf0Var.b;
                    bArr = new byte[i5];
                    System.arraycopy(nf0Var.a, 0, bArr, 0, i5);
                }
                if (bArr == null) {
                    return new String(bArr, c);
                }
                return null;
            }
        }
        nf0Var = null;
        if (nf0Var != null) {
        }
        if (bArr == null) {
        }
    }
}
