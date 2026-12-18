// default package

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class qg9 implements qj4 {
    public static final Charset c = Charset.forName("UTF-8");
    public final File a;
    public pg9 b;

    public qg9(File file) {
        this.a = file;
    }

    @Override // qj4
    public final void b() {
        yq2.b(this.b, "There was a problem closing the Crashlytics log file.");
        this.b = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0085 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0072  */
    @Override // qj4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String c() {
        xg0 xg0Var;
        byte[] bArr;
        File file = this.a;
        if (file.exists()) {
            if (this.b == null) {
                try {
                    this.b = new pg9(file);
                } catch (IOException e) {
                    Log.e("FirebaseCrashlytics", "Could not open log file: " + file, e);
                }
            }
            pg9 pg9Var = this.b;
            if (pg9Var != null) {
                int[] iArr = {0};
                int i = 16;
                if (pg9Var.c != 0) {
                    mg9 mg9Var = pg9Var.e;
                    int i2 = mg9Var.b;
                    int i3 = pg9Var.d.b;
                    int i4 = mg9Var.c;
                    i = i2 >= i3 ? 16 + (i2 - i3) + 4 + i4 : (((i2 + 4) + i4) + pg9Var.b) - i3;
                }
                byte[] bArr2 = new byte[i];
                try {
                    pg9Var.a(new lu4(bArr2, iArr, (byte) 25));
                } catch (IOException e2) {
                    Log.e("FirebaseCrashlytics", "A problem occurred while reading the Crashlytics log file.", e2);
                }
                xg0Var = new xg0(iArr[0], bArr2);
                if (xg0Var != null) {
                    bArr = null;
                } else {
                    int i5 = xg0Var.b;
                    bArr = new byte[i5];
                    System.arraycopy(xg0Var.a, 0, bArr, 0, i5);
                }
                if (bArr == null) {
                    return new String(bArr, c);
                }
                return null;
            }
        }
        xg0Var = null;
        if (xg0Var != null) {
        }
        if (bArr == null) {
        }
    }
}
