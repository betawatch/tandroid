// default package

import android.content.Context;
import android.graphics.Bitmap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class sy5 implements nz {
    public final Context a;
    public final q14 b;
    public final oc3 c;
    public final mz d;
    public final boolean e;
    public final ScheduledExecutorService f;
    public uaa g;
    public byte h;
    public volatile byte i;

    public sy5(Context context, q14 q14Var, mz mzVar, oc3 oc3Var, boolean z) {
        alf.q(q14Var.d != -9223372036854775807L);
        alf.q(q14Var.e != -2147483647);
        this.a = context;
        this.b = q14Var;
        this.d = mzVar;
        this.c = oc3Var;
        this.e = z;
        this.f = Executors.newSingleThreadScheduledExecutor();
        this.h = (byte) 0;
    }

    public final void a(final Bitmap bitmap, final ix4 ix4Var) {
        try {
            uaa uaaVar = this.g;
            final byte b = 0;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            if (uaaVar == null) {
                this.g = this.d.d(ix4Var);
                this.f.schedule(new Runnable(this) { // from class: qy5
                    public final /* synthetic */ sy5 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        ix4 ix4Var2 = ix4Var;
                        Bitmap bitmap2 = bitmap;
                        sy5 sy5Var = this.b;
                        switch (b2) {
                            case 0:
                                sy5Var.a(bitmap2, ix4Var2);
                                break;
                            default:
                                sy5Var.a(bitmap2, ix4Var2);
                                break;
                        }
                    }
                }, 10L, timeUnit);
                return;
            }
            int e = uaaVar.e(bitmap, new jy2(r6.e, 0, this.b.d));
            final byte b2 = 1;
            if (e == 1) {
                this.i = (byte) 100;
                this.g.f();
            } else if (e == 2) {
                this.f.schedule(new Runnable(this) { // from class: qy5
                    public final /* synthetic */ sy5 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = b2;
                        ix4 ix4Var2 = ix4Var;
                        Bitmap bitmap2 = bitmap;
                        sy5 sy5Var = this.b;
                        switch (b22) {
                            case 0:
                                sy5Var.a(bitmap2, ix4Var2);
                                break;
                            default:
                                sy5Var.a(bitmap2, ix4Var2);
                                break;
                        }
                    }
                }, 10L, timeUnit);
            } else {
                if (e != 3) {
                    throw new IllegalStateException();
                }
                this.i = (byte) 100;
            }
        } catch (RuntimeException e2) {
            this.d.a(xe4.a(1000, e2));
        } catch (xe4 e3) {
            this.d.a(e3);
        }
    }

    @Override // nz
    public final int b(z50 z50Var) {
        if (this.h == 2) {
            z50Var.a = this.i;
        }
        return this.h;
    }

    @Override // nz
    public final f16 e() {
        return er9.h;
    }

    @Override // nz
    public final void release() {
        this.h = (byte) 0;
        this.f.shutdownNow();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0074, code lost:
    
        if (android.os.Build.VERSION.SDK_INT >= 26) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x007b, code lost:
    
        if (android.os.Build.VERSION.SDK_INT < 34) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0054, code lost:
    
        if (r3.equals("image/heif") == false) goto L27;
     */
    @Override // nz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void start() {
        dl6 b;
        char c = 2;
        this.h = (byte) 2;
        q14 q14Var = this.b;
        long j = q14Var.d;
        mz mzVar = this.d;
        mzVar.f(j);
        boolean z = true;
        mzVar.c(1);
        s67 s67Var = q14Var.a;
        String a = kqf.a(this.a, s67Var);
        byte b2 = 0;
        if (a != null) {
            String str = ayc.a;
            switch (a.hashCode()) {
                case -1487656890:
                    if (a.equals("image/avif")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case -1487464693:
                    if (a.equals("image/heic")) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case -1487464690:
                    break;
                case -1487394660:
                    if (a.equals("image/jpeg")) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case -1487018032:
                    if (a.equals("image/webp")) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                case -879272239:
                    if (a.equals("image/bmp")) {
                        c = 5;
                        break;
                    }
                    c = 65535;
                    break;
                case -879258763:
                    if (a.equals("image/png")) {
                        c = 6;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            switch (c) {
                case 0:
                    break;
                case 1:
                case 2:
                    break;
                case 3:
                case 4:
                case 5:
                case 6:
                    break;
                default:
                    z = false;
                    break;
            }
            if (z) {
                n67 n67Var = s67Var.b;
                n67Var.getClass();
                b = this.c.a(n67Var.a);
                b.b(new f25(b, new ry5(this), b2), this.f);
            }
        }
        b = ybf.b(bf8.d("Attempted to load a Bitmap from unsupported MIME type: " + a));
        b.b(new f25(b, new ry5(this), b2), this.f);
    }
}
