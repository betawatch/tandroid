// default package

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class f39 implements gd4 {
    public static final Charset c = Charset.forName("UTF-8");
    public final File a;
    public e39 b;

    public f39(File file) {
        this.a = file;
    }

    @Override // gd4
    public final void a() {
        po2.b(this.b, "There was a problem closing the Crashlytics log file.");
        this.b = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0085 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0072  */
    @Override // gd4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String b() {
        dg0 dg0Var;
        byte[] bArr;
        File file = this.a;
        if (file.exists()) {
            if (this.b == null) {
                try {
                    this.b = new e39(file);
                } catch (IOException e) {
                    Log.e("FirebaseCrashlytics", "Could not open log file: " + file, e);
                }
            }
            e39 e39Var = this.b;
            if (e39Var != null) {
                int[] iArr = {0};
                int i = 16;
                if (e39Var.c != 0) {
                    b39 b39Var = e39Var.e;
                    int i2 = b39Var.b;
                    int i3 = e39Var.d.b;
                    int i4 = b39Var.c;
                    i = i2 >= i3 ? 16 + (i2 - i3) + 4 + i4 : (((i2 + 4) + i4) + e39Var.b) - i3;
                }
                byte[] bArr2 = new byte[i];
                try {
                    e39Var.a(new pk4(bArr2, iArr, (byte) 20));
                } catch (IOException e2) {
                    Log.e("FirebaseCrashlytics", "A problem occurred while reading the Crashlytics log file.", e2);
                }
                dg0Var = new dg0(iArr[0], bArr2);
                if (dg0Var != null) {
                    bArr = null;
                } else {
                    int i5 = dg0Var.b;
                    bArr = new byte[i5];
                    System.arraycopy(dg0Var.a, 0, bArr, 0, i5);
                }
                if (bArr == null) {
                    return new String(bArr, c);
                }
                return null;
            }
        }
        dg0Var = null;
        if (dg0Var != null) {
        }
        if (bArr == null) {
        }
    }
}
