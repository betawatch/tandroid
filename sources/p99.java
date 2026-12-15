// default package

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class p99 implements ag4 {
    public static final Charset c = Charset.forName("UTF-8");
    public final File a;
    public o99 b;

    public p99(File file) {
        this.a = file;
    }

    @Override // ag4
    public final void a() {
        up2.b(this.b, "There was a problem closing the Crashlytics log file.");
        this.b = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0085 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0072  */
    @Override // ag4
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
                    this.b = new o99(file);
                } catch (IOException e) {
                    Log.e("FirebaseCrashlytics", "Could not open log file: " + file, e);
                }
            }
            o99 o99Var = this.b;
            if (o99Var != null) {
                int[] iArr = {0};
                int i = 16;
                if (o99Var.c != 0) {
                    l99 l99Var = o99Var.e;
                    int i2 = l99Var.b;
                    int i3 = o99Var.d.b;
                    int i4 = l99Var.c;
                    i = i2 >= i3 ? 16 + (i2 - i3) + 4 + i4 : (((i2 + 4) + i4) + o99Var.b) - i3;
                }
                byte[] bArr2 = new byte[i];
                try {
                    o99Var.a(new vt4(bArr2, iArr, (byte) 22));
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
