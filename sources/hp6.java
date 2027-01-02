// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.VideoEncodingService;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class hp6 implements Runnable {
    public final /* synthetic */ MediaController a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ aq6 d;
    public final /* synthetic */ File e;
    public final /* synthetic */ float f;
    public final /* synthetic */ long h;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ long r;

    public /* synthetic */ hp6(MediaController mediaController, boolean z, boolean z2, aq6 aq6Var, File file, float f, long j, boolean z3, long j2) {
        this.a = mediaController;
        this.b = z;
        this.c = z2;
        this.d = aq6Var;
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
        aq6 aq6Var = this.d;
        File file = this.e;
        float f = this.f;
        long j = this.h;
        boolean z3 = this.n;
        long j2 = this.r;
        ConcurrentHashMap concurrentHashMap = MediaController.N1;
        if (z || z2) {
            boolean z4 = aq6Var.b.W;
            synchronized (mediaController.b) {
                aq6Var.b.W = false;
            }
            mediaController.f0.remove(aq6Var);
            mediaController.d0.remove(aq6Var);
            mediaController.e(z4 || z);
            if (aq6Var.d && (videoEncodingService = VideoEncodingService.e) != null && videoEncodingService.b == aq6Var) {
                aq6 aq6Var2 = MediaController.x().e0;
                VideoEncodingService videoEncodingService2 = VideoEncodingService.e;
                if (aq6Var2 != null) {
                    videoEncodingService2.a(aq6Var2);
                } else {
                    videoEncodingService2.stopSelf();
                }
            }
            mediaController.x0();
        }
        if (z) {
            jq7.f(aq6Var.c).k(jq7.e2, aq6Var.a, file.toString(), Float.valueOf(f), Long.valueOf(j));
            return;
        }
        if (z3) {
            c = 1;
            jq7.f(aq6Var.c).k(jq7.c2, aq6Var.a, file.toString(), Float.valueOf(f), Long.valueOf(j));
        } else {
            c = 1;
        }
        jq7 f2 = jq7.f(aq6Var.c);
        int i = jq7.d2;
        n57 n57Var = aq6Var.a;
        String file2 = file.toString();
        Long valueOf = Long.valueOf(j2);
        Long valueOf2 = Long.valueOf(z2 ? file.length() : 0L);
        Float valueOf3 = Float.valueOf(f);
        Long valueOf4 = Long.valueOf(j);
        Object[] objArr = new Object[6];
        objArr[0] = n57Var;
        objArr[c] = file2;
        objArr[2] = valueOf;
        objArr[3] = valueOf2;
        objArr[4] = valueOf3;
        objArr[5] = valueOf4;
        f2.k(i, objArr);
    }
}
