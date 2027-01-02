// default package

import java.security.MessageDigest;
import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class cm6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fm6 b;
    public final /* synthetic */ dm6 c;
    public final /* synthetic */ byte[] d;

    public /* synthetic */ cm6(fm6 fm6Var, dm6 dm6Var, byte[] bArr, byte b) {
        this.a = b;
        this.b = fm6Var;
        this.c = dm6Var;
        this.d = bArr;
    }

    private final void a() {
        byte[] bArr;
        fm6 fm6Var = this.b;
        dm6 dm6Var = this.c;
        byte[] bArr2 = this.d;
        synchronized (fm6Var) {
            if (dm6Var.e) {
                byte[] bArr3 = (byte[]) fm6Var.p.get(Long.valueOf(dm6Var.c));
                try {
                    bArr = MessageDigest.getInstance("SHA-256").digest(bArr2);
                } catch (Exception unused) {
                    bArr = new byte[0];
                }
                if (Arrays.equals(bArr3, bArr)) {
                    fm6Var.m(dm6Var, bArr2);
                } else {
                    fm6Var.k = false;
                    fm6Var.d(dm6Var, "RETRY_CDN_HASH");
                }
            }
        }
    }

    private final void b() {
        fm6 fm6Var = this.b;
        dm6 dm6Var = this.c;
        byte[] bArr = this.d;
        synchronized (fm6Var) {
            if (dm6Var.e) {
                fm6Var.i(dm6Var, bArr, false);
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
                fm6 fm6Var = this.b;
                dm6 dm6Var = this.c;
                byte[] bArr = this.d;
                synchronized (fm6Var) {
                    if (dm6Var.e) {
                        fm6Var.i(dm6Var, bArr, true);
                    }
                }
                return;
        }
    }
}
