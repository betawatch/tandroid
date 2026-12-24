// default package

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class qb9 implements ag4 {
    public static final Charset c = Charset.forName("UTF-8");
    public final File a;
    public pb9 b;

    public qb9(File file) {
        this.a = file;
    }

    @Override // ag4
    public final void a() {
        sp2.b(this.b, "There was a problem closing the Crashlytics log file.");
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
                    this.b = new pb9(file);
                } catch (IOException e) {
                    Log.e("FirebaseCrashlytics", "Could not open log file: " + file, e);
                }
            }
            pb9 pb9Var = this.b;
            if (pb9Var != null) {
                int[] iArr = {0};
                int i = 16;
                if (pb9Var.c != 0) {
                    mb9 mb9Var = pb9Var.e;
                    int i2 = mb9Var.b;
                    int i3 = pb9Var.d.b;
                    int i4 = mb9Var.c;
                    i = i2 >= i3 ? 16 + (i2 - i3) + 4 + i4 : (((i2 + 4) + i4) + pb9Var.b) - i3;
                }
                byte[] bArr2 = new byte[i];
                try {
                    pb9Var.a(new fn4(bArr2, iArr, (byte) 20));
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
