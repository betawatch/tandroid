// default package

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class e29 implements yc4 {
    public static final Charset c = Charset.forName("UTF-8");
    public final File a;
    public d29 b;

    public e29(File file) {
        this.a = file;
    }

    @Override // yc4
    public final void b() {
        vm2.b(this.b, "There was a problem closing the Crashlytics log file.");
        this.b = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0085 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0072  */
    @Override // yc4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String c() {
        vg0 vg0Var;
        byte[] bArr;
        File file = this.a;
        if (file.exists()) {
            if (this.b == null) {
                try {
                    this.b = new d29(file);
                } catch (IOException e) {
                    Log.e("FirebaseCrashlytics", "Could not open log file: " + file, e);
                }
            }
            d29 d29Var = this.b;
            if (d29Var != null) {
                int[] iArr = {0};
                int i = 16;
                if (d29Var.c != 0) {
                    a29 a29Var = d29Var.e;
                    int i2 = a29Var.b;
                    int i3 = d29Var.d.b;
                    int i4 = a29Var.c;
                    i = i2 >= i3 ? 16 + (i2 - i3) + 4 + i4 : (((i2 + 4) + i4) + d29Var.b) - i3;
                }
                byte[] bArr2 = new byte[i];
                try {
                    d29Var.a(new u38(bArr2, iArr, false, (byte) 8));
                } catch (IOException e2) {
                    Log.e("FirebaseCrashlytics", "A problem occurred while reading the Crashlytics log file.", e2);
                }
                vg0Var = new vg0(iArr[0], bArr2);
                if (vg0Var != null) {
                    bArr = null;
                } else {
                    int i5 = vg0Var.b;
                    bArr = new byte[i5];
                    System.arraycopy(vg0Var.a, 0, bArr, 0, i5);
                }
                if (bArr == null) {
                    return new String(bArr, c);
                }
                return null;
            }
        }
        vg0Var = null;
        if (vg0Var != null) {
        }
        if (bArr == null) {
        }
    }
}
