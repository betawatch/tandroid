// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.VideoEncodingService;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class mr6 implements Runnable {
    public final /* synthetic */ MediaController a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ ps6 d;
    public final /* synthetic */ File e;
    public final /* synthetic */ float f;
    public final /* synthetic */ long h;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ long r;

    public /* synthetic */ mr6(MediaController mediaController, boolean z, boolean z2, ps6 ps6Var, File file, float f, long j, boolean z3, long j2) {
        this.a = mediaController;
        this.b = z;
        this.c = z2;
        this.d = ps6Var;
        this.e = file;
        this.f = f;
        this.h = j;
        this.n = z3;
        this.r = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        VideoEncodingService videoEncodingService;
        char c;
        MediaController mediaController = this.a;
        boolean z = this.b;
        boolean z2 = this.c;
        ps6 ps6Var = this.d;
        File file = this.e;
        float f = this.f;
        long j = this.h;
        boolean z3 = this.n;
        long j2 = this.r;
        ConcurrentHashMap concurrentHashMap = MediaController.W1;
        if (z || z2) {
            boolean z4 = ps6Var.b.V;
            synchronized (mediaController.b) {
                ps6Var.b.V = false;
            }
            mediaController.c0.remove(ps6Var);
            mediaController.a0.remove(ps6Var);
            mediaController.f(z4 || z);
            if (ps6Var.d && (videoEncodingService = VideoEncodingService.e) != null && videoEncodingService.b == ps6Var) {
                ps6 ps6Var2 = MediaController.y().b0;
                VideoEncodingService videoEncodingService2 = VideoEncodingService.e;
                if (ps6Var2 != null) {
                    videoEncodingService2.a(ps6Var2);
                } else {
                    videoEncodingService2.stopSelf();
                }
            }
            mediaController.B0();
        }
        if (z) {
            ds7.f(ps6Var.c).k(ds7.c2, ps6Var.a, file.toString(), Float.valueOf(f), Long.valueOf(j));
            return;
        }
        if (z3) {
            c = 1;
            ds7.f(ps6Var.c).k(ds7.a2, ps6Var.a, file.toString(), Float.valueOf(f), Long.valueOf(j));
        } else {
            c = 1;
        }
        ds7 f2 = ds7.f(ps6Var.c);
        int i = ds7.b2;
        s87 s87Var = ps6Var.a;
        String file2 = file.toString();
        Long valueOf = Long.valueOf(j2);
        Long valueOf2 = Long.valueOf(z2 ? file.length() : 0L);
        Float valueOf3 = Float.valueOf(f);
        Long valueOf4 = Long.valueOf(j);
        Object[] objArr = new Object[6];
        objArr[0] = s87Var;
        objArr[c] = file2;
        objArr[2] = valueOf;
        objArr[3] = valueOf2;
        objArr[4] = valueOf3;
        objArr[5] = valueOf4;
        f2.k(i, objArr);
    }
}
