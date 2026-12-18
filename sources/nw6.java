// default package

import java.security.MessageDigest;
import java.util.Arrays;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class nw6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qw6 b;
    public final /* synthetic */ ow6 c;
    public final /* synthetic */ byte[] d;

    public /* synthetic */ nw6(qw6 qw6Var, ow6 ow6Var, byte[] bArr, byte b) {
        this.a = b;
        this.b = qw6Var;
        this.c = ow6Var;
        this.d = bArr;
    }

    private final void a() {
        byte[] bArr;
        qw6 qw6Var = this.b;
        ow6 ow6Var = this.c;
        byte[] bArr2 = this.d;
        synchronized (qw6Var) {
            if (ow6Var.e) {
                byte[] bArr3 = (byte[]) qw6Var.p.get(Long.valueOf(ow6Var.c));
                try {
                    bArr = MessageDigest.getInstance("SHA-256").digest(bArr2);
                } catch (Exception unused) {
                    bArr = new byte[0];
                }
                if (Arrays.equals(bArr3, bArr)) {
                    qw6Var.m(ow6Var, bArr2);
                } else {
                    qw6Var.k = false;
                    qw6Var.d(ow6Var, "RETRY_CDN_HASH");
                }
            }
        }
    }

    private final void b() {
        qw6 qw6Var = this.b;
        ow6 ow6Var = this.c;
        byte[] bArr = this.d;
        synchronized (qw6Var) {
            if (ow6Var.e) {
                qw6Var.i(ow6Var, bArr, false);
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
                qw6 qw6Var = this.b;
                ow6 ow6Var = this.c;
                byte[] bArr = this.d;
                synchronized (qw6Var) {
                    if (ow6Var.e) {
                        qw6Var.i(ow6Var, bArr, true);
                    }
                }
                return;
        }
    }
}
