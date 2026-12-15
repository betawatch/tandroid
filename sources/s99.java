// default package

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class s99 implements cg4 {
    public static final Charset c = Charset.forName("UTF-8");
    public final File a;
    public r99 b;

    public s99(File file) {
        this.a = file;
    }

    @Override // cg4
    public final void a() {
        up2.b(this.b, "There was a problem closing the Crashlytics log file.");
        this.b = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0085 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0072  */
    @Override // cg4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String b() {
        mg0 mg0Var;
        byte[] bArr;
        File file = this.a;
        if (file.exists()) {
            if (this.b == null) {
                try {
                    this.b = new r99(file);
                } catch (IOException e) {
                    Log.e("FirebaseCrashlytics", "Could not open log file: " + file, e);
                }
            }
            r99 r99Var = this.b;
            if (r99Var != null) {
                int[] iArr = {0};
                int i = 16;
                if (r99Var.c != 0) {
                    o99 o99Var = r99Var.e;
                    int i2 = o99Var.b;
                    int i3 = r99Var.d.b;
                    int i4 = o99Var.c;
                    i = i2 >= i3 ? 16 + (i2 - i3) + 4 + i4 : (((i2 + 4) + i4) + r99Var.b) - i3;
                }
                byte[] bArr2 = new byte[i];
                try {
                    r99Var.a(new xt4(bArr2, iArr, (byte) 22));
                } catch (IOException e2) {
                    Log.e("FirebaseCrashlytics", "A problem occurred while reading the Crashlytics log file.", e2);
                }
                mg0Var = new mg0(iArr[0], bArr2);
                if (mg0Var != null) {
                    bArr = null;
                } else {
                    int i5 = mg0Var.b;
                    bArr = new byte[i5];
                    System.arraycopy(mg0Var.a, 0, bArr, 0, i5);
                }
                if (bArr == null) {
                    return new String(bArr, c);
                }
                return null;
            }
        }
        mg0Var = null;
        if (mg0Var != null) {
        }
        if (bArr == null) {
        }
    }
}
