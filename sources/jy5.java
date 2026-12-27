// default package

import android.content.Context;
import android.graphics.Bitmap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class jy5 implements lz {
    public final Context a;
    public final l14 b;
    public final gc3 c;
    public final kz d;
    public final boolean e;
    public final ScheduledExecutorService f;
    public maa g;
    public byte h;
    public volatile byte i;

    public jy5(Context context, l14 l14Var, kz kzVar, gc3 gc3Var, boolean z) {
        i4h.q(l14Var.d != -9223372036854775807L);
        i4h.q(l14Var.e != -2147483647);
        this.a = context;
        this.b = l14Var;
        this.d = kzVar;
        this.c = gc3Var;
        this.e = z;
        this.f = Executors.newSingleThreadScheduledExecutor();
        this.h = (byte) 0;
    }

    public final void a(final Bitmap bitmap, final cx4 cx4Var) {
        try {
            maa maaVar = this.g;
            final byte b = 0;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            if (maaVar == null) {
                this.g = this.d.d(cx4Var);
                this.f.schedule(new Runnable(this) { // from class: hy5
                    public final /* synthetic */ jy5 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        cx4 cx4Var2 = cx4Var;
                        Bitmap bitmap2 = bitmap;
                        jy5 jy5Var = this.b;
                        switch (b2) {
                            case 0:
                                jy5Var.a(bitmap2, cx4Var2);
                                break;
                            default:
                                jy5Var.a(bitmap2, cx4Var2);
                                break;
                        }
                    }
                }, 10L, timeUnit);
                return;
            }
            int e = maaVar.e(bitmap, new by2(r6.e, 0, this.b.d));
            final byte b2 = 1;
            if (e == 1) {
                this.i = (byte) 100;
                this.g.f();
            } else if (e == 2) {
                this.f.schedule(new Runnable(this) { // from class: hy5
                    public final /* synthetic */ jy5 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = b2;
                        cx4 cx4Var2 = cx4Var;
                        Bitmap bitmap2 = bitmap;
                        jy5 jy5Var = this.b;
                        switch (b22) {
                            case 0:
                                jy5Var.a(bitmap2, cx4Var2);
                                break;
                            default:
                                jy5Var.a(bitmap2, cx4Var2);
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
            this.d.a(qe4.a(1000, e2));
        } catch (qe4 e3) {
            this.d.a(e3);
        }
    }

    @Override // lz
    public final int b(x50 x50Var) {
        if (this.h == 2) {
            x50Var.a = this.i;
        }
        return this.h;
    }

    @Override // lz
    public final x06 e() {
        return yq9.h;
    }

    @Override // lz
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
    @Override // lz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void start() {
        xk6 b;
        char c = 2;
        this.h = (byte) 2;
        l14 l14Var = this.b;
        long j = l14Var.d;
        kz kzVar = this.d;
        kzVar.f(j);
        boolean z = true;
        kzVar.c(1);
        l67 l67Var = l14Var.a;
        String a = x9h.a(this.a, l67Var);
        byte b2 = 0;
        if (a != null) {
            String str = ghe.a;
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
                g67 g67Var = l67Var.b;
                g67Var.getClass();
                b = this.c.a(g67Var.a);
                b.b(new z15(b, new iy5(this), b2), this.f);
            }
        }
        b = kvg.b(we8.d("Attempted to load a Bitmap from unsupported MIME type: " + a));
        b.b(new z15(b, new iy5(this), b2), this.f);
    }
}
