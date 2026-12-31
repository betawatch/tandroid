// default package

import java.security.MessageDigest;
import java.util.Arrays;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class ho6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ko6 b;
    public final /* synthetic */ io6 c;
    public final /* synthetic */ byte[] d;

    public /* synthetic */ ho6(ko6 ko6Var, io6 io6Var, byte[] bArr, byte b) {
        this.a = b;
        this.b = ko6Var;
        this.c = io6Var;
        this.d = bArr;
    }

    private final void a() {
        byte[] bArr;
        ko6 ko6Var = this.b;
        io6 io6Var = this.c;
        byte[] bArr2 = this.d;
        synchronized (ko6Var) {
            if (io6Var.e) {
                byte[] bArr3 = (byte[]) ko6Var.p.get(Long.valueOf(io6Var.c));
                try {
                    bArr = MessageDigest.getInstance("SHA-256").digest(bArr2);
                } catch (Exception unused) {
                    bArr = new byte[0];
                }
                if (Arrays.equals(bArr3, bArr)) {
                    ko6Var.m(io6Var, bArr2);
                } else {
                    ko6Var.k = false;
                    ko6Var.d(io6Var, "RETRY_CDN_HASH");
                }
            }
        }
    }

    private final void b() {
        ko6 ko6Var = this.b;
        io6 io6Var = this.c;
        byte[] bArr = this.d;
        synchronized (ko6Var) {
            if (io6Var.e) {
                ko6Var.i(io6Var, bArr, false);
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
                ko6 ko6Var = this.b;
                io6 io6Var = this.c;
                byte[] bArr = this.d;
                synchronized (ko6Var) {
                    if (io6Var.e) {
                        ko6Var.i(io6Var, bArr, true);
                    }
                }
                return;
        }
    }
}
