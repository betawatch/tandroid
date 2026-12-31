// default package

import android.content.Context;
import android.graphics.Bitmap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class pp5 implements sy {
    public final Context a;
    public final tw3 b;
    public final v73 c;
    public final ry d;
    public final boolean e;
    public final ScheduledExecutorService f;
    public sw9 g;
    public byte h;
    public volatile byte i;

    public pp5(Context context, tw3 tw3Var, ry ryVar, v73 v73Var, boolean z) {
        a7i.q(tw3Var.d != -9223372036854775807L);
        a7i.q(tw3Var.e != -2147483647);
        this.a = context;
        this.b = tw3Var;
        this.d = ryVar;
        this.c = v73Var;
        this.e = z;
        this.f = Executors.newSingleThreadScheduledExecutor();
        this.h = (byte) 0;
    }

    public final void a(final Bitmap bitmap, final qq4 qq4Var) {
        try {
            sw9 sw9Var = this.g;
            final byte b = 0;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            if (sw9Var == null) {
                this.g = this.d.d(qq4Var);
                this.f.schedule(new Runnable(this) { // from class: np5
                    public final /* synthetic */ pp5 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        qq4 qq4Var2 = qq4Var;
                        Bitmap bitmap2 = bitmap;
                        pp5 pp5Var = this.b;
                        switch (b2) {
                            case 0:
                                pp5Var.a(bitmap2, qq4Var2);
                                break;
                            default:
                                pp5Var.a(bitmap2, qq4Var2);
                                break;
                        }
                    }
                }, 10L, timeUnit);
                return;
            }
            int e = sw9Var.e(bitmap, new vt2(r6.e, 0, this.b.d));
            final byte b2 = 1;
            if (e == 1) {
                this.i = (byte) 100;
                this.g.f();
            } else if (e == 2) {
                this.f.schedule(new Runnable(this) { // from class: np5
                    public final /* synthetic */ pp5 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = b2;
                        qq4 qq4Var2 = qq4Var;
                        Bitmap bitmap2 = bitmap;
                        pp5 pp5Var = this.b;
                        switch (b22) {
                            case 0:
                                pp5Var.a(bitmap2, qq4Var2);
                                break;
                            default:
                                pp5Var.a(bitmap2, qq4Var2);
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
        } catch (b94 e2) {
            this.d.a(e2);
        } catch (RuntimeException e3) {
            this.d.a(b94.a(1000, e3));
        }
    }

    @Override // sy
    public final int b(d50 d50Var) {
        if (this.h == 2) {
            d50Var.a = this.i;
        }
        return this.h;
    }

    @Override // sy
    public final zr5 e() {
        return be9.h;
    }

    @Override // sy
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
    @Override // sy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void start() {
        ib6 b;
        char c = 2;
        this.h = (byte) 2;
        tw3 tw3Var = this.b;
        long j = tw3Var.d;
        ry ryVar = this.d;
        ryVar.f(j);
        boolean z = true;
        ryVar.c(1);
        ww6 ww6Var = tw3Var.a;
        String a = qdi.a(this.a, ww6Var);
        byte b2 = 0;
        if (a != null) {
            String str = pjf.a;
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
                sw6 sw6Var = ww6Var.b;
                sw6Var.getClass();
                b = this.c.a(sw6Var.a);
                b.b(new kv4(b, new op5(this), b2), this.f);
            }
        }
        b = hyh.b(k48.d("Attempted to load a Bitmap from unsupported MIME type: " + a));
        b.b(new kv4(b, new op5(this), b2), this.f);
    }
}
