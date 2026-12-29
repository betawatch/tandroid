// default package

import java.security.MessageDigest;
import java.util.Arrays;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class as6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ds6 b;
    public final /* synthetic */ bs6 c;
    public final /* synthetic */ byte[] d;

    public /* synthetic */ as6(ds6 ds6Var, bs6 bs6Var, byte[] bArr, byte b) {
        this.a = b;
        this.b = ds6Var;
        this.c = bs6Var;
        this.d = bArr;
    }

    private final void a() {
        byte[] bArr;
        ds6 ds6Var = this.b;
        bs6 bs6Var = this.c;
        byte[] bArr2 = this.d;
        synchronized (ds6Var) {
            if (bs6Var.e) {
                byte[] bArr3 = (byte[]) ds6Var.p.get(Long.valueOf(bs6Var.c));
                try {
                    bArr = MessageDigest.getInstance("SHA-256").digest(bArr2);
                } catch (Exception unused) {
                    bArr = new byte[0];
                }
                if (Arrays.equals(bArr3, bArr)) {
                    ds6Var.m(bs6Var, bArr2);
                } else {
                    ds6Var.k = false;
                    ds6Var.d(bs6Var, "RETRY_CDN_HASH");
                }
            }
        }
    }

    private final void b() {
        ds6 ds6Var = this.b;
        bs6 bs6Var = this.c;
        byte[] bArr = this.d;
        synchronized (ds6Var) {
            if (bs6Var.e) {
                ds6Var.i(bs6Var, bArr, false);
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
                ds6 ds6Var = this.b;
                bs6 bs6Var = this.c;
                byte[] bArr = this.d;
                synchronized (ds6Var) {
                    if (bs6Var.e) {
                        ds6Var.i(bs6Var, bArr, true);
                    }
                }
                return;
        }
    }
}
