// default package

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class f99 implements ug4 {
    public static final Charset c = Charset.forName("UTF-8");
    public final File a;
    public e99 b;

    public f99(File file) {
        this.a = file;
    }

    @Override // ug4
    public final void a() {
        ep2.b(this.b, "There was a problem closing the Crashlytics log file.");
        this.b = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0085 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0072  */
    @Override // ug4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String b() {
        ch0 ch0Var;
        byte[] bArr;
        File file = this.a;
        if (file.exists()) {
            if (this.b == null) {
                try {
                    this.b = new e99(file);
                } catch (IOException e) {
                    Log.e("FirebaseCrashlytics", "Could not open log file: " + file, e);
                }
            }
            e99 e99Var = this.b;
            if (e99Var != null) {
                int[] iArr = {0};
                int i = 16;
                if (e99Var.c != 0) {
                    b99 b99Var = e99Var.e;
                    int i2 = b99Var.b;
                    int i3 = e99Var.d.b;
                    int i4 = b99Var.c;
                    i = i2 >= i3 ? 16 + (i2 - i3) + 4 + i4 : (((i2 + 4) + i4) + e99Var.b) - i3;
                }
                byte[] bArr2 = new byte[i];
                try {
                    e99Var.a(new jf4(bArr2, iArr, (byte) 28));
                } catch (IOException e2) {
                    Log.e("FirebaseCrashlytics", "A problem occurred while reading the Crashlytics log file.", e2);
                }
                ch0Var = new ch0(iArr[0], bArr2);
                if (ch0Var != null) {
                    bArr = null;
                } else {
                    int i5 = ch0Var.b;
                    bArr = new byte[i5];
                    System.arraycopy(ch0Var.a, 0, bArr, 0, i5);
                }
                if (bArr == null) {
                    return new String(bArr, c);
                }
                return null;
            }
        }
        ch0Var = null;
        if (ch0Var != null) {
        }
        if (bArr == null) {
        }
    }
}
