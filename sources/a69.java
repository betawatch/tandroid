// default package

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class a69 implements we4 {
    public static final Charset c = Charset.forName("UTF-8");
    public final File a;
    public z59 b;

    public a69(File file) {
        this.a = file;
    }

    @Override // we4
    public final void a() {
        zo2.b(this.b, "There was a problem closing the Crashlytics log file.");
        this.b = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0085 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0072  */
    @Override // we4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String b() {
        bg0 bg0Var;
        byte[] bArr;
        File file = this.a;
        if (file.exists()) {
            if (this.b == null) {
                try {
                    this.b = new z59(file);
                } catch (IOException e) {
                    Log.e("FirebaseCrashlytics", "Could not open log file: " + file, e);
                }
            }
            z59 z59Var = this.b;
            if (z59Var != null) {
                int[] iArr = {0};
                int i = 16;
                if (z59Var.c != 0) {
                    w59 w59Var = z59Var.e;
                    int i2 = w59Var.b;
                    int i3 = z59Var.d.b;
                    int i4 = w59Var.c;
                    i = i2 >= i3 ? 16 + (i2 - i3) + 4 + i4 : (((i2 + 4) + i4) + z59Var.b) - i3;
                }
                byte[] bArr2 = new byte[i];
                try {
                    z59Var.a(new em4(bArr2, iArr, (byte) 20));
                } catch (IOException e2) {
                    Log.e("FirebaseCrashlytics", "A problem occurred while reading the Crashlytics log file.", e2);
                }
                bg0Var = new bg0(iArr[0], bArr2);
                if (bg0Var != null) {
                    bArr = null;
                } else {
                    int i5 = bg0Var.b;
                    bArr = new byte[i5];
                    System.arraycopy(bg0Var.a, 0, bArr, 0, i5);
                }
                if (bArr == null) {
                    return new String(bArr, c);
                }
                return null;
            }
        }
        bg0Var = null;
        if (bg0Var != null) {
        }
        if (bArr == null) {
        }
    }
}
