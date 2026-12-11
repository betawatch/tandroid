// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.VideoEncodingService;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class bt6 implements Runnable {
    public final /* synthetic */ MediaController a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ au6 d;
    public final /* synthetic */ File e;
    public final /* synthetic */ float f;
    public final /* synthetic */ long h;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ long r;

    public /* synthetic */ bt6(MediaController mediaController, boolean z, boolean z2, au6 au6Var, File file, float f, long j, boolean z3, long j2) {
        this.a = mediaController;
        this.b = z;
        this.c = z2;
        this.d = au6Var;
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
        au6 au6Var = this.d;
        File file = this.e;
        float f = this.f;
        long j = this.h;
        boolean z3 = this.n;
        long j2 = this.r;
        ConcurrentHashMap concurrentHashMap = MediaController.J1;
        if (z || z2) {
            boolean z4 = au6Var.b.V;
            synchronized (mediaController.b) {
                au6Var.b.V = false;
            }
            mediaController.c0.remove(au6Var);
            mediaController.a0.remove(au6Var);
            mediaController.e(z4 || z);
            if (au6Var.d && (videoEncodingService = VideoEncodingService.e) != null && videoEncodingService.b == au6Var) {
                au6 au6Var2 = MediaController.y().b0;
                VideoEncodingService videoEncodingService2 = VideoEncodingService.e;
                if (au6Var2 != null) {
                    videoEncodingService2.a(au6Var2);
                } else {
                    videoEncodingService2.stopSelf();
                }
            }
            mediaController.y0();
        }
        if (z) {
            ru7.f(au6Var.c).k(ru7.e2, au6Var.a, file.toString(), Float.valueOf(f), Long.valueOf(j));
            return;
        }
        if (z3) {
            c = 1;
            ru7.f(au6Var.c).k(ru7.c2, au6Var.a, file.toString(), Float.valueOf(f), Long.valueOf(j));
        } else {
            c = 1;
        }
        ru7 f2 = ru7.f(au6Var.c);
        int i = ru7.d2;
        ca7 ca7Var = au6Var.a;
        String file2 = file.toString();
        Long valueOf = Long.valueOf(j2);
        Long valueOf2 = Long.valueOf(z2 ? file.length() : 0L);
        Float valueOf3 = Float.valueOf(f);
        Long valueOf4 = Long.valueOf(j);
        Object[] objArr = new Object[6];
        objArr[0] = ca7Var;
        objArr[c] = file2;
        objArr[2] = valueOf;
        objArr[3] = valueOf2;
        objArr[4] = valueOf3;
        objArr[5] = valueOf4;
        f2.k(i, objArr);
    }
}
