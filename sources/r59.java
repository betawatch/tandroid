// default package

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class r59 implements re4 {
    public static final Charset c = Charset.forName("UTF-8");
    public final File a;
    public q59 b;

    public r59(File file) {
        this.a = file;
    }

    @Override // re4
    public final void b() {
        rn2.b(this.b, "There was a problem closing the Crashlytics log file.");
        this.b = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0084 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0071  */
    @Override // re4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String c() {
        wg0 wg0Var;
        byte[] bArr;
        File file = this.a;
        if (file.exists()) {
            if (this.b == null) {
                try {
                    this.b = new q59(file);
                } catch (IOException e) {
                    Log.e("FirebaseCrashlytics", "Could not open log file: " + file, e);
                }
            }
            q59 q59Var = this.b;
            if (q59Var != null) {
                int[] iArr = {0};
                int i = 16;
                if (q59Var.c != 0) {
                    n59 n59Var = q59Var.e;
                    int i2 = n59Var.b;
                    int i3 = q59Var.d.b;
                    int i4 = n59Var.c;
                    i = i2 >= i3 ? 16 + (i2 - i3) + 4 + i4 : (((i2 + 4) + i4) + q59Var.b) - i3;
                }
                byte[] bArr2 = new byte[i];
                try {
                    q59Var.a(new k49(bArr2, iArr, (byte) 1));
                } catch (IOException e2) {
                    Log.e("FirebaseCrashlytics", "A problem occurred while reading the Crashlytics log file.", e2);
                }
                wg0Var = new wg0(iArr[0], bArr2);
                if (wg0Var != null) {
                    bArr = null;
                } else {
                    int i5 = wg0Var.b;
                    bArr = new byte[i5];
                    System.arraycopy(wg0Var.a, 0, bArr, 0, i5);
                }
                if (bArr == null) {
                    return new String(bArr, c);
                }
                return null;
            }
        }
        wg0Var = null;
        if (wg0Var != null) {
        }
        if (bArr == null) {
        }
    }
}
