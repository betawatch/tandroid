// default package

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class r79 implements jf4 {
    public static final Charset c = Charset.forName("UTF-8");
    public final File a;
    public q79 b;

    public r79(File file) {
        this.a = file;
    }

    @Override // jf4
    public final void a() {
        dp2.b(this.b, "There was a problem closing the Crashlytics log file.");
        this.b = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0085 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0072  */
    @Override // jf4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String b() {
        gg0 gg0Var;
        byte[] bArr;
        File file = this.a;
        if (file.exists()) {
            if (this.b == null) {
                try {
                    this.b = new q79(file);
                } catch (IOException e) {
                    Log.e("FirebaseCrashlytics", "Could not open log file: " + file, e);
                }
            }
            q79 q79Var = this.b;
            if (q79Var != null) {
                int[] iArr = {0};
                int i = 16;
                if (q79Var.c != 0) {
                    n79 n79Var = q79Var.e;
                    int i2 = n79Var.b;
                    int i3 = q79Var.d.b;
                    int i4 = n79Var.c;
                    i = i2 >= i3 ? 16 + (i2 - i3) + 4 + i4 : (((i2 + 4) + i4) + q79Var.b) - i3;
                }
                byte[] bArr2 = new byte[i];
                try {
                    q79Var.a(new et4(bArr2, iArr, (byte) 22));
                } catch (IOException e2) {
                    Log.e("FirebaseCrashlytics", "A problem occurred while reading the Crashlytics log file.", e2);
                }
                gg0Var = new gg0(iArr[0], bArr2);
                if (gg0Var != null) {
                    bArr = null;
                } else {
                    int i5 = gg0Var.b;
                    bArr = new byte[i5];
                    System.arraycopy(gg0Var.a, 0, bArr, 0, i5);
                }
                if (bArr == null) {
                    return new String(bArr, c);
                }
                return null;
            }
        }
        gg0Var = null;
        if (gg0Var != null) {
        }
        if (bArr == null) {
        }
    }
}
