// default package

import android.content.Context;
import android.graphics.Bitmap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class rn5 implements ry {
    public final Context a;
    public final iv3 b;
    public final r63 c;
    public final qy d;
    public final boolean e;
    public final ScheduledExecutorService f;
    public ks9 g;
    public byte h;
    public volatile byte i;

    public rn5(Context context, iv3 iv3Var, qy qyVar, r63 r63Var, boolean z) {
        d7i.q(iv3Var.d != -9223372036854775807L);
        d7i.q(iv3Var.e != -2147483647);
        this.a = context;
        this.b = iv3Var;
        this.d = qyVar;
        this.c = r63Var;
        this.e = z;
        this.f = Executors.newSingleThreadScheduledExecutor();
        this.h = (byte) 0;
    }

    public final void a(final Bitmap bitmap, final wo4 wo4Var) {
        try {
            ks9 ks9Var = this.g;
            final byte b = 0;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            if (ks9Var == null) {
                this.g = this.d.d(wo4Var);
                this.f.schedule(new Runnable(this) { // from class: pn5
                    public final /* synthetic */ rn5 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        wo4 wo4Var2 = wo4Var;
                        Bitmap bitmap2 = bitmap;
                        rn5 rn5Var = this.b;
                        switch (b2) {
                            case 0:
                                rn5Var.a(bitmap2, wo4Var2);
                                break;
                            default:
                                rn5Var.a(bitmap2, wo4Var2);
                                break;
                        }
                    }
                }, 10L, timeUnit);
                return;
            }
            int e = ks9Var.e(bitmap, new ys2(r6.e, 0, this.b.d));
            final byte b2 = 1;
            if (e == 1) {
                this.i = (byte) 100;
                this.g.f();
            } else if (e == 2) {
                this.f.schedule(new Runnable(this) { // from class: pn5
                    public final /* synthetic */ rn5 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = b2;
                        wo4 wo4Var2 = wo4Var;
                        Bitmap bitmap2 = bitmap;
                        rn5 rn5Var = this.b;
                        switch (b22) {
                            case 0:
                                rn5Var.a(bitmap2, wo4Var2);
                                break;
                            default:
                                rn5Var.a(bitmap2, wo4Var2);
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
        } catch (j74 e2) {
            this.d.a(e2);
        } catch (RuntimeException e3) {
            this.d.a(j74.a(1000, e3));
        }
    }

    @Override // ry
    public final int b(c50 c50Var) {
        if (this.h == 2) {
            c50Var.a = this.i;
        }
        return this.h;
    }

    @Override // ry
    public final bq5 e() {
        return ia9.h;
    }

    @Override // ry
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
    @Override // ry
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void start() {
        f96 b;
        char c = 2;
        this.h = (byte) 2;
        iv3 iv3Var = this.b;
        long j = iv3Var.d;
        qy qyVar = this.d;
        qyVar.f(j);
        boolean z = true;
        qyVar.c(1);
        pu6 pu6Var = iv3Var.a;
        String a = nei.a(this.a, pu6Var);
        byte b2 = 0;
        if (a != null) {
            String str = ojf.a;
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
                ku6 ku6Var = pu6Var.b;
                ku6Var.getClass();
                b = this.c.a(ku6Var.a);
                b.b(new qt4(b, new qn5(this), b2), this.f);
            }
        }
        b = fyh.b(u18.d("Attempted to load a Bitmap from unsupported MIME type: " + a));
        b.b(new qt4(b, new qn5(this), b2), this.f);
    }
}
