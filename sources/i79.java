// default package

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class i79 implements ff4 {
    public static final Charset c = Charset.forName("UTF-8");
    public final File a;
    public h79 b;

    public i79(File file) {
        this.a = file;
    }

    @Override // ff4
    public final void a() {
        zo2.b(this.b, "There was a problem closing the Crashlytics log file.");
        this.b = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0085 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0072  */
    @Override // ff4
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
                    this.b = new h79(file);
                } catch (IOException e) {
                    Log.e("FirebaseCrashlytics", "Could not open log file: " + file, e);
                }
            }
            h79 h79Var = this.b;
            if (h79Var != null) {
                int[] iArr = {0};
                int i = 16;
                if (h79Var.c != 0) {
                    e79 e79Var = h79Var.e;
                    int i2 = e79Var.b;
                    int i3 = h79Var.d.b;
                    int i4 = e79Var.c;
                    i = i2 >= i3 ? 16 + (i2 - i3) + 4 + i4 : (((i2 + 4) + i4) + h79Var.b) - i3;
                }
                byte[] bArr2 = new byte[i];
                try {
                    h79Var.a(new nm4(bArr2, iArr, (byte) 20));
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
