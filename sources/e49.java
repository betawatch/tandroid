// default package

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class e49 implements fd4 {
    public static final Charset c = Charset.forName("UTF-8");
    public final File a;
    public d49 b;

    public e49(File file) {
        this.a = file;
    }

    @Override // fd4
    public final void a() {
        tn2.b(this.b, "There was a problem closing the Crashlytics log file.");
        this.b = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0085 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0072  */
    @Override // fd4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String b() {
        df0 df0Var;
        byte[] bArr;
        File file = this.a;
        if (file.exists()) {
            if (this.b == null) {
                try {
                    this.b = new d49(file);
                } catch (IOException e) {
                    Log.e("FirebaseCrashlytics", "Could not open log file: " + file, e);
                }
            }
            d49 d49Var = this.b;
            if (d49Var != null) {
                int[] iArr = {0};
                int i = 16;
                if (d49Var.c != 0) {
                    a49 a49Var = d49Var.e;
                    int i2 = a49Var.b;
                    int i3 = d49Var.d.b;
                    int i4 = a49Var.c;
                    i = i2 >= i3 ? 16 + (i2 - i3) + 4 + i4 : (((i2 + 4) + i4) + d49Var.b) - i3;
                }
                byte[] bArr2 = new byte[i];
                try {
                    d49Var.a(new ao4(bArr2, iArr, (byte) 18));
                } catch (IOException e2) {
                    Log.e("FirebaseCrashlytics", "A problem occurred while reading the Crashlytics log file.", e2);
                }
                df0Var = new df0(iArr[0], bArr2);
                if (df0Var != null) {
                    bArr = null;
                } else {
                    int i5 = df0Var.b;
                    bArr = new byte[i5];
                    System.arraycopy(df0Var.a, 0, bArr, 0, i5);
                }
                if (bArr == null) {
                    return new String(bArr, c);
                }
                return null;
            }
        }
        df0Var = null;
        if (df0Var != null) {
        }
        if (bArr == null) {
        }
    }
}
