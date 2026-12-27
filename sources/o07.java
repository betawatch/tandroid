// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.VideoEncodingService;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class o07 implements Runnable {
    public final /* synthetic */ MediaController a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ k17 d;
    public final /* synthetic */ File e;
    public final /* synthetic */ float f;
    public final /* synthetic */ long h;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ long r;

    public /* synthetic */ o07(MediaController mediaController, boolean z, boolean z2, k17 k17Var, File file, float f, long j, boolean z3, long j2) {
        this.a = mediaController;
        this.b = z;
        this.c = z2;
        this.d = k17Var;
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
        k17 k17Var = this.d;
        File file = this.e;
        float f = this.f;
        long j = this.h;
        boolean z3 = this.n;
        long j2 = this.r;
        ConcurrentHashMap concurrentHashMap = MediaController.N1;
        if (z || z2) {
            boolean z4 = k17Var.b.W;
            synchronized (mediaController.b) {
                k17Var.b.W = false;
            }
            mediaController.f0.remove(k17Var);
            mediaController.d0.remove(k17Var);
            mediaController.e(z4 || z);
            if (k17Var.d && (videoEncodingService = VideoEncodingService.e) != null && videoEncodingService.b == k17Var) {
                k17 k17Var2 = MediaController.x().e0;
                VideoEncodingService videoEncodingService2 = VideoEncodingService.e;
                if (k17Var2 != null) {
                    videoEncodingService2.a(k17Var2);
                } else {
                    videoEncodingService2.stopSelf();
                }
            }
            mediaController.x0();
        }
        if (z) {
            q28.f(k17Var.c).k(q28.e2, k17Var.a, file.toString(), Float.valueOf(f), Long.valueOf(j));
            return;
        }
        if (z3) {
            c = 1;
            q28.f(k17Var.c).k(q28.c2, k17Var.a, file.toString(), Float.valueOf(f), Long.valueOf(j));
        } else {
            c = 1;
        }
        q28 f2 = q28.f(k17Var.c);
        int i = q28.d2;
        hh7 hh7Var = k17Var.a;
        String file2 = file.toString();
        Long valueOf = Long.valueOf(j2);
        Long valueOf2 = Long.valueOf(z2 ? file.length() : 0L);
        Float valueOf3 = Float.valueOf(f);
        Long valueOf4 = Long.valueOf(j);
        Object[] objArr = new Object[6];
        objArr[0] = hh7Var;
        objArr[c] = file2;
        objArr[2] = valueOf;
        objArr[3] = valueOf2;
        objArr[4] = valueOf3;
        objArr[5] = valueOf4;
        f2.k(i, objArr);
    }
}
