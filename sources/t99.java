// default package

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class t99 implements dg4 {
    public static final Charset c = Charset.forName("UTF-8");
    public final File a;
    public s99 b;

    public t99(File file) {
        this.a = file;
    }

    @Override // dg4
    public final void a() {
        up2.b(this.b, "There was a problem closing the Crashlytics log file.");
        this.b = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0085 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0072  */
    @Override // dg4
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
                    this.b = new s99(file);
                } catch (IOException e) {
                    Log.e("FirebaseCrashlytics", "Could not open log file: " + file, e);
                }
            }
            s99 s99Var = this.b;
            if (s99Var != null) {
                int[] iArr = {0};
                int i = 16;
                if (s99Var.c != 0) {
                    p99 p99Var = s99Var.e;
                    int i2 = p99Var.b;
                    int i3 = s99Var.d.b;
                    int i4 = p99Var.c;
                    i = i2 >= i3 ? 16 + (i2 - i3) + 4 + i4 : (((i2 + 4) + i4) + s99Var.b) - i3;
                }
                byte[] bArr2 = new byte[i];
                try {
                    s99Var.a(new yt4(bArr2, iArr, (byte) 22));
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
