// default package

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ei9 implements nk4 {
    public static final Charset c = Charset.forName("UTF-8");
    public final File a;
    public di9 b;

    public ei9(File file) {
        this.a = file;
    }

    @Override // nk4
    public final void b() {
        tr2.b(this.b, "There was a problem closing the Crashlytics log file.");
        this.b = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0085 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0072  */
    @Override // nk4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String c() {
        vh0 vh0Var;
        byte[] bArr;
        File file = this.a;
        if (file.exists()) {
            if (this.b == null) {
                try {
                    this.b = new di9(file);
                } catch (IOException e) {
                    Log.e("FirebaseCrashlytics", "Could not open log file: " + file, e);
                }
            }
            di9 di9Var = this.b;
            if (di9Var != null) {
                int[] iArr = {0};
                int i = 16;
                if (di9Var.c != 0) {
                    ai9 ai9Var = di9Var.e;
                    int i2 = ai9Var.b;
                    int i3 = di9Var.d.b;
                    int i4 = ai9Var.c;
                    i = i2 >= i3 ? 16 + (i2 - i3) + 4 + i4 : (((i2 + 4) + i4) + di9Var.b) - i3;
                }
                byte[] bArr2 = new byte[i];
                try {
                    di9Var.a(new ti4(bArr2, iArr, (byte) 23));
                } catch (IOException e2) {
                    Log.e("FirebaseCrashlytics", "A problem occurred while reading the Crashlytics log file.", e2);
                }
                vh0Var = new vh0(iArr[0], bArr2);
                if (vh0Var != null) {
                    bArr = null;
                } else {
                    int i5 = vh0Var.b;
                    bArr = new byte[i5];
                    System.arraycopy(vh0Var.a, 0, bArr, 0, i5);
                }
                if (bArr == null) {
                    return new String(bArr, c);
                }
                return null;
            }
        }
        vh0Var = null;
        if (vh0Var != null) {
        }
        if (bArr == null) {
        }
    }
}
