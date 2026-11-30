// default package

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.VideoEncodingService;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class so6 implements Runnable {
    public final /* synthetic */ MediaController a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ wp6 d;
    public final /* synthetic */ File e;
    public final /* synthetic */ float f;
    public final /* synthetic */ long h;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ long r;

    public /* synthetic */ so6(MediaController mediaController, boolean z, boolean z2, wp6 wp6Var, File file, float f, long j, boolean z3, long j2) {
        this.a = mediaController;
        this.b = z;
        this.c = z2;
        this.d = wp6Var;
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
        wp6 wp6Var = this.d;
        File file = this.e;
        float f = this.f;
        long j = this.h;
        boolean z3 = this.n;
        long j2 = this.r;
        String[] strArr = MediaController.W1;
        if (z || z2) {
            boolean z4 = wp6Var.b.V;
            synchronized (mediaController.b) {
                wp6Var.b.V = false;
            }
            mediaController.c0.remove(wp6Var);
            mediaController.a0.remove(wp6Var);
            mediaController.f(z4 || z);
            if (wp6Var.d && (videoEncodingService = VideoEncodingService.e) != null && videoEncodingService.b == wp6Var) {
                wp6 wp6Var2 = MediaController.z().b0;
                VideoEncodingService videoEncodingService2 = VideoEncodingService.e;
                if (wp6Var2 != null) {
                    videoEncodingService2.a(wp6Var2);
                } else {
                    videoEncodingService2.stopSelf();
                }
            }
            mediaController.D0();
        }
        if (z) {
            ep7.f(wp6Var.c).k(ep7.c2, wp6Var.a, file.toString(), Float.valueOf(f), Long.valueOf(j));
            return;
        }
        if (z3) {
            c = 1;
            ep7.f(wp6Var.c).k(ep7.a2, wp6Var.a, file.toString(), Float.valueOf(f), Long.valueOf(j));
        } else {
            c = 1;
        }
        ep7 f2 = ep7.f(wp6Var.c);
        int i = ep7.b2;
        y57 y57Var = wp6Var.a;
        String file2 = file.toString();
        Long valueOf = Long.valueOf(j2);
        Long valueOf2 = Long.valueOf(z2 ? file.length() : 0L);
        Float valueOf3 = Float.valueOf(f);
        Long valueOf4 = Long.valueOf(j);
        Object[] objArr = new Object[6];
        objArr[0] = y57Var;
        objArr[c] = file2;
        objArr[2] = valueOf;
        objArr[3] = valueOf2;
        objArr[4] = valueOf3;
        objArr[5] = valueOf4;
        f2.k(i, objArr);
    }
}
