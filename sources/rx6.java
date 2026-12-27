// default package

import java.security.MessageDigest;
import java.util.Arrays;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class rx6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ux6 b;
    public final /* synthetic */ sx6 c;
    public final /* synthetic */ byte[] d;

    public /* synthetic */ rx6(ux6 ux6Var, sx6 sx6Var, byte[] bArr, byte b) {
        this.a = b;
        this.b = ux6Var;
        this.c = sx6Var;
        this.d = bArr;
    }

    private final void a() {
        byte[] bArr;
        ux6 ux6Var = this.b;
        sx6 sx6Var = this.c;
        byte[] bArr2 = this.d;
        synchronized (ux6Var) {
            if (sx6Var.e) {
                byte[] bArr3 = (byte[]) ux6Var.p.get(Long.valueOf(sx6Var.c));
                try {
                    bArr = MessageDigest.getInstance("SHA-256").digest(bArr2);
                } catch (Exception unused) {
                    bArr = new byte[0];
                }
                if (Arrays.equals(bArr3, bArr)) {
                    ux6Var.m(sx6Var, bArr2);
                } else {
                    ux6Var.k = false;
                    ux6Var.d(sx6Var, "RETRY_CDN_HASH");
                }
            }
        }
    }

    private final void b() {
        ux6 ux6Var = this.b;
        sx6 sx6Var = this.c;
        byte[] bArr = this.d;
        synchronized (ux6Var) {
            if (sx6Var.e) {
                ux6Var.i(sx6Var, bArr, false);
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                a();
                return;
            case 1:
                b();
                return;
            default:
                ux6 ux6Var = this.b;
                sx6 sx6Var = this.c;
                byte[] bArr = this.d;
                synchronized (ux6Var) {
                    if (sx6Var.e) {
                        ux6Var.i(sx6Var, bArr, true);
                    }
                }
                return;
        }
    }
}
