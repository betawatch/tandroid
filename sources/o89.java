// default package

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class o89 implements mf4 {
    public static final Charset c = Charset.forName("UTF-8");
    public final File a;
    public n89 b;

    public o89(File file) {
        this.a = file;
    }

    @Override // mf4
    public final void a() {
        ip2.b(this.b, "There was a problem closing the Crashlytics log file.");
        this.b = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0085 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0072  */
    @Override // mf4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String b() {
        lg0 lg0Var;
        byte[] bArr;
        File file = this.a;
        if (file.exists()) {
            if (this.b == null) {
                try {
                    this.b = new n89(file);
                } catch (IOException e) {
                    Log.e("FirebaseCrashlytics", "Could not open log file: " + file, e);
                }
            }
            n89 n89Var = this.b;
            if (n89Var != null) {
                int[] iArr = {0};
                int i = 16;
                if (n89Var.c != 0) {
                    k89 k89Var = n89Var.e;
                    int i2 = k89Var.b;
                    int i3 = n89Var.d.b;
                    int i4 = k89Var.c;
                    i = i2 >= i3 ? 16 + (i2 - i3) + 4 + i4 : (((i2 + 4) + i4) + n89Var.b) - i3;
                }
                byte[] bArr2 = new byte[i];
                try {
                    n89Var.a(new it4(bArr2, iArr, (byte) 22));
                } catch (IOException e2) {
                    Log.e("FirebaseCrashlytics", "A problem occurred while reading the Crashlytics log file.", e2);
                }
                lg0Var = new lg0(iArr[0], bArr2);
                if (lg0Var != null) {
                    bArr = null;
                } else {
                    int i5 = lg0Var.b;
                    bArr = new byte[i5];
                    System.arraycopy(lg0Var.a, 0, bArr, 0, i5);
                }
                if (bArr == null) {
                    return new String(bArr, c);
                }
                return null;
            }
        }
        lg0Var = null;
        if (lg0Var != null) {
        }
        if (bArr == null) {
        }
    }
}
