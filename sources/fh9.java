// default package

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class fh9 implements mk4 {
    public static final Charset c = Charset.forName("UTF-8");
    public final File a;
    public eh9 b;

    public fh9(File file) {
        this.a = file;
    }

    @Override // mk4
    public final void b() {
        sr2.b(this.b, "There was a problem closing the Crashlytics log file.");
        this.b = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0085 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0072  */
    @Override // mk4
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
                    this.b = new eh9(file);
                } catch (IOException e) {
                    Log.e("FirebaseCrashlytics", "Could not open log file: " + file, e);
                }
            }
            eh9 eh9Var = this.b;
            if (eh9Var != null) {
                int[] iArr = {0};
                int i = 16;
                if (eh9Var.c != 0) {
                    bh9 bh9Var = eh9Var.e;
                    int i2 = bh9Var.b;
                    int i3 = eh9Var.d.b;
                    int i4 = bh9Var.c;
                    i = i2 >= i3 ? 16 + (i2 - i3) + 4 + i4 : (((i2 + 4) + i4) + eh9Var.b) - i3;
                }
                byte[] bArr2 = new byte[i];
                try {
                    eh9Var.a(new si4(bArr2, iArr, (byte) 23));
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
