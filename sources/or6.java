// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.VideoEncodingService;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class or6 implements Runnable {
    public final /* synthetic */ MediaController a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ rs6 d;
    public final /* synthetic */ File e;
    public final /* synthetic */ float f;
    public final /* synthetic */ long h;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ long r;

    public /* synthetic */ or6(MediaController mediaController, boolean z, boolean z2, rs6 rs6Var, File file, float f, long j, boolean z3, long j2) {
        this.a = mediaController;
        this.b = z;
        this.c = z2;
        this.d = rs6Var;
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
        rs6 rs6Var = this.d;
        File file = this.e;
        float f = this.f;
        long j = this.h;
        boolean z3 = this.n;
        long j2 = this.r;
        ConcurrentHashMap concurrentHashMap = MediaController.W1;
        if (z || z2) {
            boolean z4 = rs6Var.b.V;
            synchronized (mediaController.b) {
                rs6Var.b.V = false;
            }
            mediaController.c0.remove(rs6Var);
            mediaController.a0.remove(rs6Var);
            mediaController.f(z4 || z);
            if (rs6Var.d && (videoEncodingService = VideoEncodingService.e) != null && videoEncodingService.b == rs6Var) {
                rs6 rs6Var2 = MediaController.z().b0;
                VideoEncodingService videoEncodingService2 = VideoEncodingService.e;
                if (rs6Var2 != null) {
                    videoEncodingService2.a(rs6Var2);
                } else {
                    videoEncodingService2.stopSelf();
                }
            }
            mediaController.C0();
        }
        if (z) {
            es7.f(rs6Var.c).k(es7.c2, rs6Var.a, file.toString(), Float.valueOf(f), Long.valueOf(j));
            return;
        }
        if (z3) {
            c = 1;
            es7.f(rs6Var.c).k(es7.a2, rs6Var.a, file.toString(), Float.valueOf(f), Long.valueOf(j));
        } else {
            c = 1;
        }
        es7 f2 = es7.f(rs6Var.c);
        int i = es7.b2;
        u87 u87Var = rs6Var.a;
        String file2 = file.toString();
        Long valueOf = Long.valueOf(j2);
        Long valueOf2 = Long.valueOf(z2 ? file.length() : 0L);
        Float valueOf3 = Float.valueOf(f);
        Long valueOf4 = Long.valueOf(j);
        Object[] objArr = new Object[6];
        objArr[0] = u87Var;
        objArr[c] = file2;
        objArr[2] = valueOf;
        objArr[3] = valueOf2;
        objArr[4] = valueOf3;
        objArr[5] = valueOf4;
        f2.k(i, objArr);
    }
}
