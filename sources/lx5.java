// default package

import android.content.Context;
import android.graphics.Bitmap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class lx5 implements ny {
    public final Context a;
    public final j04 b;
    public final kb3 c;
    public final my d;
    public final boolean e;
    public final ScheduledExecutorService f;
    public g9a g;
    public byte h;
    public volatile byte i;

    public lx5(Context context, j04 j04Var, my myVar, kb3 kb3Var, boolean z) {
        nif.q(j04Var.d != -9223372036854775807L);
        nif.q(j04Var.e != -2147483647);
        this.a = context;
        this.b = j04Var;
        this.d = myVar;
        this.c = kb3Var;
        this.e = z;
        this.f = Executors.newSingleThreadScheduledExecutor();
        this.h = (byte) 0;
    }

    public final void a(final Bitmap bitmap, final ew4 ew4Var) {
        try {
            g9a g9aVar = this.g;
            final byte b = 0;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            if (g9aVar == null) {
                this.g = this.d.d(ew4Var);
                this.f.schedule(new Runnable(this) { // from class: jx5
                    public final /* synthetic */ lx5 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        ew4 ew4Var2 = ew4Var;
                        Bitmap bitmap2 = bitmap;
                        lx5 lx5Var = this.b;
                        switch (b2) {
                            case 0:
                                lx5Var.a(bitmap2, ew4Var2);
                                break;
                            default:
                                lx5Var.a(bitmap2, ew4Var2);
                                break;
                        }
                    }
                }, 10L, timeUnit);
                return;
            }
            int e = g9aVar.e(bitmap, new gx2(r6.e, 0, this.b.d));
            final byte b2 = 1;
            if (e == 1) {
                this.i = (byte) 100;
                this.g.f();
            } else if (e == 2) {
                this.f.schedule(new Runnable(this) { // from class: jx5
                    public final /* synthetic */ lx5 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = b2;
                        ew4 ew4Var2 = ew4Var;
                        Bitmap bitmap2 = bitmap;
                        lx5 lx5Var = this.b;
                        switch (b22) {
                            case 0:
                                lx5Var.a(bitmap2, ew4Var2);
                                break;
                            default:
                                lx5Var.a(bitmap2, ew4Var2);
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
            this.d.a(td4.a(1000, e2));
        } catch (td4 e3) {
            this.d.a(e3);
        }
    }

    @Override // ny
    public final int b(z40 z40Var) {
        if (this.h == 2) {
            z40Var.a = this.i;
        }
        return this.h;
    }

    @Override // ny
    public final yz5 e() {
        return mp9.h;
    }

    @Override // ny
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
    @Override // ny
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void start() {
        uj6 b;
        char c = 2;
        this.h = (byte) 2;
        j04 j04Var = this.b;
        long j = j04Var.d;
        my myVar = this.d;
        myVar.f(j);
        boolean z = true;
        myVar.c(1);
        g57 g57Var = j04Var.a;
        String a = xnf.a(this.a, g57Var);
        byte b2 = 0;
        if (a != null) {
            String str = ovc.a;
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
                b57 b57Var = g57Var.b;
                b57Var.getClass();
                b = this.c.a(b57Var.a);
                b.b(new a15(b, new kx5(this), b2), this.f);
            }
        }
        b = l9f.b(md8.d("Attempted to load a Bitmap from unsupported MIME type: " + a));
        b.b(new a15(b, new kx5(this), b2), this.f);
    }
}
