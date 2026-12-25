// default package

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class kh9 implements sk4 {
    public static final Charset c = Charset.forName("UTF-8");
    public final File a;
    public jh9 b;

    public kh9(File file) {
        this.a = file;
    }

    @Override // sk4
    public final void b() {
        zr2.b(this.b, "There was a problem closing the Crashlytics log file.");
        this.b = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0085 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0072  */
    @Override // sk4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String c() {
        yh0 yh0Var;
        byte[] bArr;
        File file = this.a;
        if (file.exists()) {
            if (this.b == null) {
                try {
                    this.b = new jh9(file);
                } catch (IOException e) {
                    Log.e("FirebaseCrashlytics", "Could not open log file: " + file, e);
                }
            }
            jh9 jh9Var = this.b;
            if (jh9Var != null) {
                int[] iArr = {0};
                int i = 16;
                if (jh9Var.c != 0) {
                    gh9 gh9Var = jh9Var.e;
                    int i2 = gh9Var.b;
                    int i3 = jh9Var.d.b;
                    int i4 = gh9Var.c;
                    i = i2 >= i3 ? 16 + (i2 - i3) + 4 + i4 : (((i2 + 4) + i4) + jh9Var.b) - i3;
                }
                byte[] bArr2 = new byte[i];
                try {
                    jh9Var.a(new yi4(bArr2, iArr, (byte) 23));
                } catch (IOException e2) {
                    Log.e("FirebaseCrashlytics", "A problem occurred while reading the Crashlytics log file.", e2);
                }
                yh0Var = new yh0(iArr[0], bArr2);
                if (yh0Var != null) {
                    bArr = null;
                } else {
                    int i5 = yh0Var.b;
                    bArr = new byte[i5];
                    System.arraycopy(yh0Var.a, 0, bArr, 0, i5);
                }
                if (bArr == null) {
                    return new String(bArr, c);
                }
                return null;
            }
        }
        yh0Var = null;
        if (yh0Var != null) {
        }
        if (bArr == null) {
        }
    }
}
